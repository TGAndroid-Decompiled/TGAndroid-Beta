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
public final class pc8 extends e {
    public Bitmap a;
    public BitmapDrawable b;
    public zq5 c;
    public oc8 d;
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
        this.actionBar.setTitle(ve6.M0(2131751655, null));
        this.actionBar.setActionBarMenuOnItemClick(new ev5(this, (byte) 19));
        this.actionBar.x().h(1, 2131231248, gl.M(56.0f), ve6.M0(2131751311, null));
        oc8 oc8Var = new oc8(this, context);
        this.d = oc8Var;
        this.fragmentView = oc8Var;
        oc8Var.H = getArguments().getBoolean("freeform", false);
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
            } else if (!pp1.t(string)) {
                return false;
            }
            if (gl.P1()) {
                max = gl.M(520.0f);
            } else {
                Point point = gl.q;
                max = Math.max(point.x, point.y);
            }
            float f = max;
            Bitmap G = iq5.G(string, uri, f, f, true);
            this.a = G;
            if (G == null) {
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
