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
public final class ve8 extends e {
    public Bitmap a;
    public BitmapDrawable b;
    public is5 c;
    public ue8 d;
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
        this.actionBar.setTitle(fg6.M0(2131751656, null));
        this.actionBar.setActionBarMenuOnItemClick(new mw5(this, (byte) 19));
        this.actionBar.x().h(1, 2131231248, ul.M(56.0f), fg6.M0(2131751312, null));
        ue8 ue8Var = new ue8(this, context);
        this.d = ue8Var;
        this.fragmentView = ue8Var;
        ue8Var.H = getArguments().getBoolean("freeform", false);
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
            } else if (!iq1.u(string)) {
                return false;
            }
            if (ul.Q1()) {
                max = ul.M(520.0f);
            } else {
                Point point = ul.q;
                max = Math.max(point.x, point.y);
            }
            float f = max;
            Bitmap H = rr5.H(string, uri, f, f, true);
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
