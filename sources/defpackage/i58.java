package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.widget.ImageView;
public final class i58 extends k58 {
    public int H;
    public final g68 I;

    public i58(g68 g68Var, Context context, kqb kqbVar) {
        super(context, kqbVar);
        this.I = g68Var;
        this.H = 0;
    }

    @Override
    public final void a() {
        g68 g68Var = this.I;
        if (g68Var.getParentActivity() != null) {
            gl.l3(g68Var.getParentActivity(), g68Var.isLightStatusBar());
        }
        int actionBarButtonColor = getActionBarButtonColor();
        if (this.H != actionBarButtonColor) {
            ImageView imageView = g68Var.K;
            if (imageView != null) {
                this.H = actionBarButtonColor;
                imageView.setColorFilter(new PorterDuffColorFilter(actionBarButtonColor, PorterDuff.Mode.SRC_IN));
            }
            ImageView imageView2 = g68Var.L;
            if (imageView2 != null) {
                this.H = actionBarButtonColor;
                imageView2.setColorFilter(new PorterDuffColorFilter(actionBarButtonColor, PorterDuff.Mode.SRC_IN));
            }
        }
        g68Var.J0();
        g68Var.C0();
    }
}
