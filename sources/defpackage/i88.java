package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.widget.ImageView;
public final class i88 extends k88 {
    public int H;
    public final g98 I;

    public i88(g98 g98Var, Context context, rtb rtbVar) {
        super(context, rtbVar);
        this.I = g98Var;
        this.H = 0;
    }

    @Override
    public final void a() {
        g98 g98Var = this.I;
        if (g98Var.getParentActivity() != null) {
            ol.l3(g98Var.getParentActivity(), g98Var.isLightStatusBar());
        }
        int actionBarButtonColor = getActionBarButtonColor();
        if (this.H != actionBarButtonColor) {
            ImageView imageView = g98Var.K;
            if (imageView != null) {
                this.H = actionBarButtonColor;
                imageView.setColorFilter(new PorterDuffColorFilter(actionBarButtonColor, PorterDuff.Mode.SRC_IN));
            }
            ImageView imageView2 = g98Var.L;
            if (imageView2 != null) {
                this.H = actionBarButtonColor;
                imageView2.setColorFilter(new PorterDuffColorFilter(actionBarButtonColor, PorterDuff.Mode.SRC_IN));
            }
        }
        g98Var.K0();
        g98Var.D0();
    }
}
