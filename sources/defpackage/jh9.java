package defpackage;

import android.app.Activity;
import android.widget.ImageView;
public final class jh9 extends m31 {
    public final kh9 c;

    public jh9(Activity activity, String str) {
        super(activity, null);
        this.b.setText(str);
        this.b.setTranslationY(-1.0f);
        ImageView imageView = this.a;
        kh9 kh9Var = new kh9();
        this.c = kh9Var;
        imageView.setImageDrawable(kh9Var);
    }

    @Override
    public final void onEnterTransitionEnd() {
        super.onEnterTransitionEnd();
        kh9 kh9Var = this.c;
        kh9Var.getClass();
        kh9Var.g = System.currentTimeMillis();
        kh9Var.invalidateSelf();
    }

    @Override
    public final void onExitTransitionEnd() {
        super.onExitTransitionEnd();
        kh9 kh9Var = this.c;
        kh9Var.g = -1L;
        kh9Var.invalidateSelf();
    }
}
