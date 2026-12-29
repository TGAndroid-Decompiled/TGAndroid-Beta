package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.widget.ImageView;
public final class pd8 extends rd8 {
    public int K;
    public final ne8 L;

    public pd8(ne8 ne8Var, Context context, ule uleVar) {
        super(context, uleVar);
        this.L = ne8Var;
        this.K = 0;
    }

    @Override
    public final void a() {
        ne8 ne8Var = this.L;
        if (ne8Var.getParentActivity() != null) {
            nm.p3(ne8Var.getParentActivity(), ne8Var.isLightStatusBar());
        }
        int actionBarButtonColor = getActionBarButtonColor();
        if (this.K != actionBarButtonColor) {
            ImageView imageView = ne8Var.N;
            if (imageView != null) {
                this.K = actionBarButtonColor;
                imageView.setColorFilter(new PorterDuffColorFilter(actionBarButtonColor, PorterDuff.Mode.SRC_IN));
            }
            ImageView imageView2 = ne8Var.O;
            if (imageView2 != null) {
                this.K = actionBarButtonColor;
                imageView2.setColorFilter(new PorterDuffColorFilter(actionBarButtonColor, PorterDuff.Mode.SRC_IN));
            }
        }
        ne8Var.S0();
        ne8Var.L0();
    }
}
