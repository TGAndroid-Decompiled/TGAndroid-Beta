package defpackage;

import android.app.Activity;
import android.widget.ImageView;
public final class rl9 extends t31 {
    public final sl9 c;

    public rl9(Activity activity, String str) {
        super(activity, null);
        this.b.setText(str);
        this.b.setTranslationY(-1.0f);
        ImageView imageView = this.a;
        sl9 sl9Var = new sl9();
        this.c = sl9Var;
        imageView.setImageDrawable(sl9Var);
    }

    @Override
    public final void onEnterTransitionEnd() {
        super.onEnterTransitionEnd();
        sl9 sl9Var = this.c;
        sl9Var.getClass();
        sl9Var.g = System.currentTimeMillis();
        sl9Var.invalidateSelf();
    }

    @Override
    public final void onExitTransitionEnd() {
        super.onExitTransitionEnd();
        sl9 sl9Var = this.c;
        sl9Var.g = -1L;
        sl9Var.invalidateSelf();
    }
}
