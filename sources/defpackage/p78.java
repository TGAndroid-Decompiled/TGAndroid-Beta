package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.widget.ImageView;
public final class p78 extends r78 {
    public int H;
    public final n88 I;

    public p78(n88 n88Var, Context context, vsb vsbVar) {
        super(context, vsbVar);
        this.I = n88Var;
        this.H = 0;
    }

    @Override
    public final void a() {
        n88 n88Var = this.I;
        if (n88Var.getParentActivity() != null) {
            gl.l3(n88Var.getParentActivity(), n88Var.isLightStatusBar());
        }
        int actionBarButtonColor = getActionBarButtonColor();
        if (this.H != actionBarButtonColor) {
            ImageView imageView = n88Var.K;
            if (imageView != null) {
                this.H = actionBarButtonColor;
                imageView.setColorFilter(new PorterDuffColorFilter(actionBarButtonColor, PorterDuff.Mode.SRC_IN));
            }
            ImageView imageView2 = n88Var.L;
            if (imageView2 != null) {
                this.H = actionBarButtonColor;
                imageView2.setColorFilter(new PorterDuffColorFilter(actionBarButtonColor, PorterDuff.Mode.SRC_IN));
            }
        }
        n88Var.J0();
        n88Var.C0();
    }
}
