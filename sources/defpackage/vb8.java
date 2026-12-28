package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.widget.ImageView;
public final class vb8 extends xb8 {
    public int K;
    public final uc8 L;

    public vb8(uc8 uc8Var, Context context, wie wieVar) {
        super(context, wieVar);
        this.L = uc8Var;
        this.K = 0;
    }

    @Override
    public final void a() {
        uc8 uc8Var = this.L;
        if (uc8Var.getParentActivity() != null) {
            nm.p3(uc8Var.getParentActivity(), uc8Var.isLightStatusBar());
        }
        int actionBarButtonColor = getActionBarButtonColor();
        if (this.K != actionBarButtonColor) {
            ImageView imageView = uc8Var.N;
            if (imageView != null) {
                this.K = actionBarButtonColor;
                imageView.setColorFilter(new PorterDuffColorFilter(actionBarButtonColor, PorterDuff.Mode.SRC_IN));
            }
            ImageView imageView2 = uc8Var.O;
            if (imageView2 != null) {
                this.K = actionBarButtonColor;
                imageView2.setColorFilter(new PorterDuffColorFilter(actionBarButtonColor, PorterDuff.Mode.SRC_IN));
            }
        }
        uc8Var.S0();
        uc8Var.L0();
    }
}
