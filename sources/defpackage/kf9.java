package defpackage;

import android.app.Activity;
import android.widget.ImageView;
public final class kf9 extends z21 {
    public final lf9 c;

    public kf9(Activity activity, String str) {
        super(activity, null);
        this.b.setText(str);
        this.b.setTranslationY(-1.0f);
        ImageView imageView = this.a;
        lf9 lf9Var = new lf9();
        this.c = lf9Var;
        imageView.setImageDrawable(lf9Var);
    }

    @Override
    public final void onEnterTransitionEnd() {
        super.onEnterTransitionEnd();
        lf9 lf9Var = this.c;
        lf9Var.getClass();
        lf9Var.g = System.currentTimeMillis();
        lf9Var.invalidateSelf();
    }

    @Override
    public final void onExitTransitionEnd() {
        super.onExitTransitionEnd();
        lf9 lf9Var = this.c;
        lf9Var.g = -1L;
        lf9Var.invalidateSelf();
    }
}
