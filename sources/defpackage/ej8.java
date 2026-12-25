package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.widget.ImageView;
public final class ej8 extends gj8 {
    public int K;
    public final ck8 L;

    public ej8(ck8 ck8Var, Context context, z6c z6cVar) {
        super(context, z6cVar);
        this.L = ck8Var;
        this.K = 0;
    }

    @Override
    public final void a() {
        ck8 ck8Var = this.L;
        if (ck8Var.getParentActivity() != null) {
            cn.o3(ck8Var.getParentActivity(), ck8Var.isLightStatusBar());
        }
        int actionBarButtonColor = getActionBarButtonColor();
        if (this.K != actionBarButtonColor) {
            ImageView imageView = ck8Var.N;
            if (imageView != null) {
                this.K = actionBarButtonColor;
                imageView.setColorFilter(new PorterDuffColorFilter(actionBarButtonColor, PorterDuff.Mode.SRC_IN));
            }
            ImageView imageView2 = ck8Var.O;
            if (imageView2 != null) {
                this.K = actionBarButtonColor;
                imageView2.setColorFilter(new PorterDuffColorFilter(actionBarButtonColor, PorterDuff.Mode.SRC_IN));
            }
        }
        ck8Var.S0();
        ck8Var.L0();
    }
}
