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
public final class pn8 extends e {
    public Bitmap a;
    public BitmapDrawable b;
    public fz5 c;
    public on8 d;
    public boolean e;
    public boolean f;

    @Override
    public final View createView(Context context) {
        this.actionBar.setBackgroundColor(-13421773);
        this.actionBar.I(-12763843, false);
        this.actionBar.setTitleColor(-1);
        this.actionBar.J(-1, false);
        this.actionBar.setBackButtonImage(2131231248);
        this.actionBar.setAllowOverlayTitle(true);
        this.actionBar.setTitle(on6.M0(2131751657, null));
        this.actionBar.setActionBarMenuOnItemClick(new t36(this, (byte) 20));
        this.actionBar.w().g(1, 2131231250, cm.M(56.0f), on6.M0(2131751313, null));
        on8 on8Var = new on8(this, context);
        this.d = on8Var;
        this.fragmentView = on8Var;
        on8Var.K = getArguments().getBoolean("freeform", false);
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
            } else if (!fr1.t(string)) {
                return false;
            }
            if (cm.R1()) {
                max = cm.M(520.0f);
            } else {
                Point point = cm.q;
                max = Math.max(point.x, point.y);
            }
            float f = max;
            Bitmap H = py5.H(string, uri, f, f, true);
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
