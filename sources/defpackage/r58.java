package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.widget.ImageView;
public final class r58 extends t58 {
    public int H;
    public final p68 I;

    public r58(p68 p68Var, Context context, wqb wqbVar) {
        super(context, wqbVar);
        this.I = p68Var;
        this.H = 0;
    }

    @Override
    public final void a() {
        p68 p68Var = this.I;
        if (p68Var.getParentActivity() != null) {
            hm.k3(p68Var.getParentActivity(), p68Var.isLightStatusBar());
        }
        int actionBarButtonColor = getActionBarButtonColor();
        if (this.H != actionBarButtonColor) {
            ImageView imageView = p68Var.K;
            if (imageView != null) {
                this.H = actionBarButtonColor;
                imageView.setColorFilter(new PorterDuffColorFilter(actionBarButtonColor, PorterDuff.Mode.SRC_IN));
            }
            ImageView imageView2 = p68Var.L;
            if (imageView2 != null) {
                this.H = actionBarButtonColor;
                imageView2.setColorFilter(new PorterDuffColorFilter(actionBarButtonColor, PorterDuff.Mode.SRC_IN));
            }
        }
        p68Var.K0();
        p68Var.D0();
    }
}
