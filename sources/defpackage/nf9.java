package defpackage;

import android.app.Activity;
import android.widget.ImageView;
public final class nf9 extends z21 {
    public final of9 c;

    public nf9(Activity activity, String str) {
        super(activity, null);
        this.b.setText(str);
        this.b.setTranslationY(-1.0f);
        ImageView imageView = this.a;
        of9 of9Var = new of9();
        this.c = of9Var;
        imageView.setImageDrawable(of9Var);
    }

    @Override
    public final void onEnterTransitionEnd() {
        super.onEnterTransitionEnd();
        of9 of9Var = this.c;
        of9Var.getClass();
        of9Var.g = System.currentTimeMillis();
        of9Var.invalidateSelf();
    }

    @Override
    public final void onExitTransitionEnd() {
        super.onExitTransitionEnd();
        of9 of9Var = this.c;
        of9Var.g = -1L;
        of9Var.invalidateSelf();
    }
}
