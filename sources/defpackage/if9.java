package defpackage;

import android.app.Activity;
import android.widget.ImageView;
public final class if9 extends u31 {
    public final jf9 c;

    public if9(Activity activity, String str) {
        super(activity, null);
        this.b.setText(str);
        this.b.setTranslationY(-1.0f);
        ImageView imageView = this.a;
        jf9 jf9Var = new jf9();
        this.c = jf9Var;
        imageView.setImageDrawable(jf9Var);
    }

    @Override
    public final void onEnterTransitionEnd() {
        super.onEnterTransitionEnd();
        jf9 jf9Var = this.c;
        jf9Var.getClass();
        jf9Var.g = System.currentTimeMillis();
        jf9Var.invalidateSelf();
    }

    @Override
    public final void onExitTransitionEnd() {
        super.onExitTransitionEnd();
        jf9 jf9Var = this.c;
        jf9Var.g = -1L;
        jf9Var.invalidateSelf();
    }
}
