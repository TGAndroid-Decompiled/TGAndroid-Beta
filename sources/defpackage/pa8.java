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
public final class pa8 extends e {
    public Bitmap a;
    public BitmapDrawable b;
    public up5 c;
    public oa8 d;
    public boolean e;
    public boolean f;

    @Override
    public final View createView(Context context) {
        this.actionBar.setBackgroundColor(-13421773);
        this.actionBar.H(-12763843, false);
        this.actionBar.setTitleColor(-1);
        this.actionBar.I(-1, false);
        this.actionBar.setBackButtonImage(2131231244);
        this.actionBar.setAllowOverlayTitle(true);
        this.actionBar.setTitle(nd6.M0(2131751631, null));
        this.actionBar.setActionBarMenuOnItemClick(new tn5(this, (byte) 20));
        this.actionBar.u().h(1, 2131231246, hm.L(56.0f), nd6.M0(2131751287, null));
        oa8 oa8Var = new oa8(this, context);
        this.d = oa8Var;
        this.fragmentView = oa8Var;
        oa8Var.H = getArguments().getBoolean("freeform", false);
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
            } else if (!bq1.t(string)) {
                return false;
            }
            if (hm.O1()) {
                max = hm.L(520.0f);
            } else {
                Point point = hm.q;
                max = Math.max(point.x, point.y);
            }
            float f = max;
            Bitmap G = dp5.G(string, uri, f, f, true);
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
