package defpackage;

import android.app.Activity;
import android.widget.ImageView;
public final class qj9 extends w31 {
    public final rj9 c;

    public qj9(Activity activity, String str) {
        super(activity, null);
        this.b.setText(str);
        this.b.setTranslationY(-1.0f);
        ImageView imageView = this.a;
        rj9 rj9Var = new rj9();
        this.c = rj9Var;
        imageView.setImageDrawable(rj9Var);
    }

    @Override
    public final void onEnterTransitionEnd() {
        super.onEnterTransitionEnd();
        rj9 rj9Var = this.c;
        rj9Var.getClass();
        rj9Var.g = System.currentTimeMillis();
        rj9Var.invalidateSelf();
    }

    @Override
    public final void onExitTransitionEnd() {
        super.onExitTransitionEnd();
        rj9 rj9Var = this.c;
        rj9Var.g = -1L;
        rj9Var.invalidateSelf();
    }
}
