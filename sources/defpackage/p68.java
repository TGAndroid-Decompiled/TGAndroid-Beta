package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.widget.ImageView;
public final class p68 extends r68 {
    public int H;
    public final n78 I;

    public p68(n78 n78Var, Context context, trb trbVar) {
        super(context, trbVar);
        this.I = n78Var;
        this.H = 0;
    }

    @Override
    public final void a() {
        n78 n78Var = this.I;
        if (n78Var.getParentActivity() != null) {
            hl.l3(n78Var.getParentActivity(), n78Var.isLightStatusBar());
        }
        int actionBarButtonColor = getActionBarButtonColor();
        if (this.H != actionBarButtonColor) {
            ImageView imageView = n78Var.K;
            if (imageView != null) {
                this.H = actionBarButtonColor;
                imageView.setColorFilter(new PorterDuffColorFilter(actionBarButtonColor, PorterDuff.Mode.SRC_IN));
            }
            ImageView imageView2 = n78Var.L;
            if (imageView2 != null) {
                this.H = actionBarButtonColor;
                imageView2.setColorFilter(new PorterDuffColorFilter(actionBarButtonColor, PorterDuff.Mode.SRC_IN));
            }
        }
        n78Var.J0();
        n78Var.C0();
    }
}
