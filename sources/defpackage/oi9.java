package defpackage;

import android.app.Activity;
import android.widget.ImageView;
public final class oi9 extends w31 {
    public final pi9 c;

    public oi9(Activity activity, String str) {
        super(activity, null);
        this.b.setText(str);
        this.b.setTranslationY(-1.0f);
        ImageView imageView = this.a;
        pi9 pi9Var = new pi9();
        this.c = pi9Var;
        imageView.setImageDrawable(pi9Var);
    }

    @Override
    public final void onEnterTransitionEnd() {
        super.onEnterTransitionEnd();
        pi9 pi9Var = this.c;
        pi9Var.getClass();
        pi9Var.g = System.currentTimeMillis();
        pi9Var.invalidateSelf();
    }

    @Override
    public final void onExitTransitionEnd() {
        super.onExitTransitionEnd();
        pi9 pi9Var = this.c;
        pi9Var.g = -1L;
        pi9Var.invalidateSelf();
    }
}
