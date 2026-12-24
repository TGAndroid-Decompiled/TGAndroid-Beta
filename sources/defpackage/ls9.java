package defpackage;

import android.app.Activity;
import android.widget.ImageView;
public final class ls9 extends o51 {
    public final ms9 c;

    public ls9(Activity activity, String str) {
        super(activity, null);
        this.b.setText(str);
        this.b.setTranslationY(-1.0f);
        ImageView imageView = this.a;
        ms9 ms9Var = new ms9();
        this.c = ms9Var;
        imageView.setImageDrawable(ms9Var);
    }

    @Override
    public final void onEnterTransitionEnd() {
        super.onEnterTransitionEnd();
        ms9 ms9Var = this.c;
        ms9Var.getClass();
        ms9Var.g = System.currentTimeMillis();
        ms9Var.invalidateSelf();
    }

    @Override
    public final void onExitTransitionEnd() {
        super.onExitTransitionEnd();
        ms9 ms9Var = this.c;
        ms9Var.g = -1L;
        ms9Var.invalidateSelf();
    }
}
