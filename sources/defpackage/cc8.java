package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.widget.ImageView;
public final class cc8 extends ec8 {
    public int H;
    public final ad8 I;

    public cc8(ad8 ad8Var, Context context, cyb cybVar) {
        super(context, cybVar);
        this.I = ad8Var;
        this.H = 0;
    }

    @Override
    public final void a() {
        ad8 ad8Var = this.I;
        if (ad8Var.getParentActivity() != null) {
            bm.n3(ad8Var.getParentActivity(), ad8Var.isLightStatusBar());
        }
        int actionBarButtonColor = getActionBarButtonColor();
        if (this.H != actionBarButtonColor) {
            ImageView imageView = ad8Var.K;
            if (imageView != null) {
                this.H = actionBarButtonColor;
                imageView.setColorFilter(new PorterDuffColorFilter(actionBarButtonColor, PorterDuff.Mode.SRC_IN));
            }
            ImageView imageView2 = ad8Var.L;
            if (imageView2 != null) {
                this.H = actionBarButtonColor;
                imageView2.setColorFilter(new PorterDuffColorFilter(actionBarButtonColor, PorterDuff.Mode.SRC_IN));
            }
        }
        ad8Var.L0();
        ad8Var.E0();
    }
}
