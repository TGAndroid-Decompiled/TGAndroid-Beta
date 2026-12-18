package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.widget.ImageView;
public final class ti8 extends vi8 {
    public int K;
    public final qj8 L;

    public ti8(qj8 qj8Var, Context context, f6c f6cVar) {
        super(context, f6cVar);
        this.L = qj8Var;
        this.K = 0;
    }

    @Override
    public final void a() {
        qj8 qj8Var = this.L;
        if (qj8Var.getParentActivity() != null) {
            cm.n3(qj8Var.getParentActivity(), qj8Var.isLightStatusBar());
        }
        int actionBarButtonColor = getActionBarButtonColor();
        if (this.K != actionBarButtonColor) {
            ImageView imageView = qj8Var.N;
            if (imageView != null) {
                this.K = actionBarButtonColor;
                imageView.setColorFilter(new PorterDuffColorFilter(actionBarButtonColor, PorterDuff.Mode.SRC_IN));
            }
            ImageView imageView2 = qj8Var.O;
            if (imageView2 != null) {
                this.K = actionBarButtonColor;
                imageView2.setColorFilter(new PorterDuffColorFilter(actionBarButtonColor, PorterDuff.Mode.SRC_IN));
            }
        }
        qj8Var.S0();
        qj8Var.L0();
    }
}
