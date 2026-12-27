package defpackage;

import android.app.Activity;
import android.widget.ImageView;
public final class fs9 extends i51 {
    public final gs9 c;

    public fs9(Activity activity, String str) {
        super(activity, null);
        this.b.setText(str);
        this.b.setTranslationY(-1.0f);
        ImageView imageView = this.a;
        gs9 gs9Var = new gs9();
        this.c = gs9Var;
        imageView.setImageDrawable(gs9Var);
    }

    @Override
    public final void onEnterTransitionEnd() {
        super.onEnterTransitionEnd();
        gs9 gs9Var = this.c;
        gs9Var.getClass();
        gs9Var.g = System.currentTimeMillis();
        gs9Var.invalidateSelf();
    }

    @Override
    public final void onExitTransitionEnd() {
        super.onExitTransitionEnd();
        gs9 gs9Var = this.c;
        gs9Var.g = -1L;
        gs9Var.invalidateSelf();
    }
}
