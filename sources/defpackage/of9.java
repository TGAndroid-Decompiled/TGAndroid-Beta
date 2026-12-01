package defpackage;

import android.app.Activity;
import android.widget.ImageView;
public final class of9 extends z21 {
    public final pf9 c;

    public of9(Activity activity, String str) {
        super(activity, null);
        this.b.setText(str);
        this.b.setTranslationY(-1.0f);
        ImageView imageView = this.a;
        pf9 pf9Var = new pf9();
        this.c = pf9Var;
        imageView.setImageDrawable(pf9Var);
    }

    @Override
    public final void onEnterTransitionEnd() {
        super.onEnterTransitionEnd();
        pf9 pf9Var = this.c;
        pf9Var.getClass();
        pf9Var.g = System.currentTimeMillis();
        pf9Var.invalidateSelf();
    }

    @Override
    public final void onExitTransitionEnd() {
        super.onExitTransitionEnd();
        pf9 pf9Var = this.c;
        pf9Var.g = -1L;
        pf9Var.invalidateSelf();
    }
}
