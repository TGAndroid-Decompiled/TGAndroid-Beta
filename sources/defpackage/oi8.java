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
public final class oi8 extends e {
    public Bitmap a;
    public BitmapDrawable b;
    public vu5 c;
    public ni8 d;
    public boolean e;
    public boolean f;

    @Override
    public final View createView(Context context) {
        this.actionBar.setBackgroundColor(-13421773);
        this.actionBar.J(-12763843, false);
        this.actionBar.setTitleColor(-1);
        this.actionBar.K(-1, false);
        this.actionBar.setBackButtonImage(2131231248);
        this.actionBar.setAllowOverlayTitle(true);
        this.actionBar.setTitle(wi6.M0(2131751654, null));
        this.actionBar.setActionBarMenuOnItemClick(new bz5(this, (byte) 20));
        this.actionBar.w().g(1, 2131231250, bm.M(56.0f), wi6.M0(2131751310, null));
        ni8 ni8Var = new ni8(this, context);
        this.d = ni8Var;
        this.fragmentView = ni8Var;
        ni8Var.H = getArguments().getBoolean("freeform", false);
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
            } else if (!xr1.u(string)) {
                return false;
            }
            if (bm.S1()) {
                max = bm.M(520.0f);
            } else {
                Point point = bm.q;
                max = Math.max(point.x, point.y);
            }
            float f = max;
            Bitmap H = fu5.H(string, uri, f, f, true);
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
