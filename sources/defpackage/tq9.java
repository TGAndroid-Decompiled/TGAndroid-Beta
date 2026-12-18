package defpackage;

import android.app.Activity;
import android.widget.ImageView;
public final class tq9 extends o41 {
    public final uq9 c;

    public tq9(Activity activity, String str) {
        super(activity, null);
        this.b.setText(str);
        this.b.setTranslationY(-1.0f);
        ImageView imageView = this.a;
        uq9 uq9Var = new uq9();
        this.c = uq9Var;
        imageView.setImageDrawable(uq9Var);
    }

    @Override
    public final void onEnterTransitionEnd() {
        super.onEnterTransitionEnd();
        uq9 uq9Var = this.c;
        uq9Var.getClass();
        uq9Var.g = System.currentTimeMillis();
        uq9Var.invalidateSelf();
    }

    @Override
    public final void onExitTransitionEnd() {
        super.onExitTransitionEnd();
        uq9 uq9Var = this.c;
        uq9Var.g = -1L;
        uq9Var.invalidateSelf();
    }
}
