package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.widget.ImageView;
public final class rd8 extends td8 {
    public int H;
    public final oe8 I;

    public rd8(oe8 oe8Var, Context context, k0c k0cVar) {
        super(context, k0cVar);
        this.I = oe8Var;
        this.H = 0;
    }

    @Override
    public final void a() {
        oe8 oe8Var = this.I;
        if (oe8Var.getParentActivity() != null) {
            bm.o3(oe8Var.getParentActivity(), oe8Var.isLightStatusBar());
        }
        int actionBarButtonColor = getActionBarButtonColor();
        if (this.H != actionBarButtonColor) {
            ImageView imageView = oe8Var.K;
            if (imageView != null) {
                this.H = actionBarButtonColor;
                imageView.setColorFilter(new PorterDuffColorFilter(actionBarButtonColor, PorterDuff.Mode.SRC_IN));
            }
            ImageView imageView2 = oe8Var.L;
            if (imageView2 != null) {
                this.H = actionBarButtonColor;
                imageView2.setColorFilter(new PorterDuffColorFilter(actionBarButtonColor, PorterDuff.Mode.SRC_IN));
            }
        }
        oe8Var.L0();
        oe8Var.E0();
    }
}
