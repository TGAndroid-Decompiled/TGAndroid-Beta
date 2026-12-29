package defpackage;

import android.app.Activity;
import android.widget.ImageView;
public final class sk9 extends g41 {
    public final tk9 c;

    public sk9(Activity activity, String str) {
        super(activity, null);
        this.b.setText(str);
        this.b.setTranslationY(-1.0f);
        ImageView imageView = this.a;
        tk9 tk9Var = new tk9();
        this.c = tk9Var;
        imageView.setImageDrawable(tk9Var);
    }

    @Override
    public final void onEnterTransitionEnd() {
        super.onEnterTransitionEnd();
        tk9 tk9Var = this.c;
        tk9Var.getClass();
        tk9Var.g = System.currentTimeMillis();
        tk9Var.invalidateSelf();
    }

    @Override
    public final void onExitTransitionEnd() {
        super.onExitTransitionEnd();
        tk9 tk9Var = this.c;
        tk9Var.g = -1L;
        tk9Var.invalidateSelf();
    }
}
