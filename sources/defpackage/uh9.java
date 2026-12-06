package defpackage;

import android.app.Activity;
import android.widget.ImageView;
public final class uh9 extends r31 {
    public final vh9 c;

    public uh9(Activity activity, String str) {
        super(activity, null);
        this.b.setText(str);
        this.b.setTranslationY(-1.0f);
        ImageView imageView = this.a;
        vh9 vh9Var = new vh9();
        this.c = vh9Var;
        imageView.setImageDrawable(vh9Var);
    }

    @Override
    public final void onEnterTransitionEnd() {
        super.onEnterTransitionEnd();
        vh9 vh9Var = this.c;
        vh9Var.getClass();
        vh9Var.g = System.currentTimeMillis();
        vh9Var.invalidateSelf();
    }

    @Override
    public final void onExitTransitionEnd() {
        super.onExitTransitionEnd();
        vh9 vh9Var = this.c;
        vh9Var.g = -1L;
        vh9Var.invalidateSelf();
    }
}
