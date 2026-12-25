package defpackage;

import android.app.Activity;
import android.widget.ImageView;
public final class lr9 extends m51 {
    public final mr9 c;

    public lr9(Activity activity, String str) {
        super(activity, null);
        this.b.setText(str);
        this.b.setTranslationY(-1.0f);
        ImageView imageView = this.a;
        mr9 mr9Var = new mr9();
        this.c = mr9Var;
        imageView.setImageDrawable(mr9Var);
    }

    @Override
    public final void onEnterTransitionEnd() {
        super.onEnterTransitionEnd();
        mr9 mr9Var = this.c;
        mr9Var.getClass();
        mr9Var.g = System.currentTimeMillis();
        mr9Var.invalidateSelf();
    }

    @Override
    public final void onExitTransitionEnd() {
        super.onExitTransitionEnd();
        mr9 mr9Var = this.c;
        mr9Var.g = -1L;
        mr9Var.invalidateSelf();
    }
}
