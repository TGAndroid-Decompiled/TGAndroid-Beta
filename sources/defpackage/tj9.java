package defpackage;

import android.app.Activity;
import android.widget.ImageView;
public final class tj9 extends w31 {
    public final uj9 c;

    public tj9(Activity activity, String str) {
        super(activity, null);
        this.b.setText(str);
        this.b.setTranslationY(-1.0f);
        ImageView imageView = this.a;
        uj9 uj9Var = new uj9();
        this.c = uj9Var;
        imageView.setImageDrawable(uj9Var);
    }

    @Override
    public final void onEnterTransitionEnd() {
        super.onEnterTransitionEnd();
        uj9 uj9Var = this.c;
        uj9Var.getClass();
        uj9Var.g = System.currentTimeMillis();
        uj9Var.invalidateSelf();
    }

    @Override
    public final void onExitTransitionEnd() {
        super.onExitTransitionEnd();
        uj9 uj9Var = this.c;
        uj9Var.g = -1L;
        uj9Var.invalidateSelf();
    }
}
