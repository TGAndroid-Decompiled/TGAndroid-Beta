package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.widget.ImageView;
public final class bk8 extends dk8 {
    public int K;
    public final yk8 L;

    public bk8(yk8 yk8Var, Context context, krd krdVar) {
        super(context, krdVar);
        this.L = yk8Var;
        this.K = 0;
    }

    @Override
    public final void a() {
        yk8 yk8Var = this.L;
        if (yk8Var.getParentActivity() != null) {
            an.p3(yk8Var.getParentActivity(), yk8Var.isLightStatusBar());
        }
        int actionBarButtonColor = getActionBarButtonColor();
        if (this.K != actionBarButtonColor) {
            ImageView imageView = yk8Var.N;
            if (imageView != null) {
                this.K = actionBarButtonColor;
                imageView.setColorFilter(new PorterDuffColorFilter(actionBarButtonColor, PorterDuff.Mode.SRC_IN));
            }
            ImageView imageView2 = yk8Var.O;
            if (imageView2 != null) {
                this.K = actionBarButtonColor;
                imageView2.setColorFilter(new PorterDuffColorFilter(actionBarButtonColor, PorterDuff.Mode.SRC_IN));
            }
        }
        yk8Var.S0();
        yk8Var.L0();
    }
}
