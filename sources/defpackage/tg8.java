package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.drawable.BitmapDrawable;
import android.net.Uri;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
public final class tg8 extends e {
    public Bitmap a;
    public BitmapDrawable b;
    public gu5 c;
    public sg8 d;
    public boolean e;
    public boolean f;

    @Override
    public final View createView(Context context) {
        this.actionBar.setBackgroundColor(-13421773);
        this.actionBar.K(-12763843, false);
        this.actionBar.setTitleColor(-1);
        this.actionBar.L(-1, false);
        this.actionBar.setBackButtonImage(2131231246);
        this.actionBar.setAllowOverlayTitle(true);
        this.actionBar.setTitle(fi6.M0(2131751657, null));
        this.actionBar.setActionBarMenuOnItemClick(new ly5(this, (byte) 19));
        this.actionBar.x().g(1, 2131231248, bm.M(56.0f), fi6.M0(2131751313, null));
        sg8 sg8Var = new sg8(this, context);
        this.d = sg8Var;
        this.fragmentView = sg8Var;
        sg8Var.H = getArguments().getBoolean("freeform", false);
        this.fragmentView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        return this.fragmentView;
    }

    @Override
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        return false;
    }

    @Override
    public final boolean onFragmentCreate() {
        int max;
        if (this.a == null) {
            String string = getArguments().getString("photoPath");
            Uri uri = (Uri) getArguments().getParcelable("photoUri");
            if (string == null) {
                if (uri == null) {
                    return false;
                }
            } else if (!ds1.u(string)) {
                return false;
            }
            if (bm.R1()) {
                max = bm.M(520.0f);
            } else {
                Point point = bm.q;
                max = Math.max(point.x, point.y);
            }
            float f = max;
            Bitmap H = pt5.H(string, uri, f, f, true);
            this.a = H;
            if (H == null) {
                return false;
            }
        }
        this.b = new BitmapDrawable(this.a);
        super.onFragmentCreate();
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        Bitmap bitmap = this.a;
        if (bitmap != null && !this.e) {
            bitmap.recycle();
            this.a = null;
        }
        this.b = null;
    }
}
