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
public final class og8 extends e {
    public Bitmap a;
    public BitmapDrawable b;
    public ou5 c;
    public ng8 d;
    public boolean e;
    public boolean f;

    @Override
    public final View createView(Context context) {
        this.actionBar.setBackgroundColor(-13421773);
        this.actionBar.L(-12763843, false);
        this.actionBar.setTitleColor(-1);
        this.actionBar.M(-1, false);
        this.actionBar.setBackButtonImage(2131231249);
        this.actionBar.setAllowOverlayTitle(true);
        this.actionBar.setTitle(ki6.M0(2131751621, null));
        this.actionBar.setActionBarMenuOnItemClick(new fz5(this, (byte) 21));
        this.actionBar.y().g(1, 2131231251, nm.M(56.0f), ki6.M0(2131751277, null));
        ng8 ng8Var = new ng8(this, context);
        this.d = ng8Var;
        this.fragmentView = ng8Var;
        ng8Var.K = getArguments().getBoolean("freeform", false);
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
            } else if (!mq1.u(string)) {
                return false;
            }
            if (nm.S1()) {
                max = nm.M(520.0f);
            } else {
                Point point = nm.q;
                max = Math.max(point.x, point.y);
            }
            float f = max;
            Bitmap H = xt5.H(string, uri, f, f, true);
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
