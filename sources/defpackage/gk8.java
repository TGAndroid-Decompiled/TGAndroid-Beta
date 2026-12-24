package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.widget.ImageView;
public final class gk8 extends ik8 {
    public int K;
    public final dl8 L;

    public gk8(dl8 dl8Var, Context context, h8c h8cVar) {
        super(context, h8cVar);
        this.L = dl8Var;
        this.K = 0;
    }

    @Override
    public final void a() {
        dl8 dl8Var = this.L;
        if (dl8Var.getParentActivity() != null) {
            cn.o3(dl8Var.getParentActivity(), dl8Var.isLightStatusBar());
        }
        int actionBarButtonColor = getActionBarButtonColor();
        if (this.K != actionBarButtonColor) {
            ImageView imageView = dl8Var.N;
            if (imageView != null) {
                this.K = actionBarButtonColor;
                imageView.setColorFilter(new PorterDuffColorFilter(actionBarButtonColor, PorterDuff.Mode.SRC_IN));
            }
            ImageView imageView2 = dl8Var.O;
            if (imageView2 != null) {
                this.K = actionBarButtonColor;
                imageView2.setColorFilter(new PorterDuffColorFilter(actionBarButtonColor, PorterDuff.Mode.SRC_IN));
            }
        }
        dl8Var.S0();
        dl8Var.L0();
    }
}
