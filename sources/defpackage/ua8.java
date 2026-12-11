package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.widget.ImageView;
public final class ua8 extends wa8 {
    public int H;
    public final sb8 I;

    public ua8(sb8 sb8Var, Context context, ewb ewbVar) {
        super(context, ewbVar);
        this.I = sb8Var;
        this.H = 0;
    }

    @Override
    public final void a() {
        sb8 sb8Var = this.I;
        if (sb8Var.getParentActivity() != null) {
            am.n3(sb8Var.getParentActivity(), sb8Var.isLightStatusBar());
        }
        int actionBarButtonColor = getActionBarButtonColor();
        if (this.H != actionBarButtonColor) {
            ImageView imageView = sb8Var.K;
            if (imageView != null) {
                this.H = actionBarButtonColor;
                imageView.setColorFilter(new PorterDuffColorFilter(actionBarButtonColor, PorterDuff.Mode.SRC_IN));
            }
            ImageView imageView2 = sb8Var.L;
            if (imageView2 != null) {
                this.H = actionBarButtonColor;
                imageView2.setColorFilter(new PorterDuffColorFilter(actionBarButtonColor, PorterDuff.Mode.SRC_IN));
            }
        }
        sb8Var.L0();
        sb8Var.E0();
    }
}
