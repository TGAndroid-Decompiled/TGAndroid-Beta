package defpackage;

import android.app.Activity;
import android.widget.ImageView;
public final class cd9 extends o21 {
    public final dd9 c;

    public cd9(Activity activity, String str) {
        super(activity, null);
        this.b.setText(str);
        this.b.setTranslationY(-1.0f);
        ImageView imageView = this.a;
        dd9 dd9Var = new dd9();
        this.c = dd9Var;
        imageView.setImageDrawable(dd9Var);
    }

    @Override
    public final void onEnterTransitionEnd() {
        super.onEnterTransitionEnd();
        dd9 dd9Var = this.c;
        dd9Var.getClass();
        dd9Var.g = System.currentTimeMillis();
        dd9Var.invalidateSelf();
    }

    @Override
    public final void onExitTransitionEnd() {
        super.onExitTransitionEnd();
        dd9 dd9Var = this.c;
        dd9Var.g = -1L;
        dd9Var.invalidateSelf();
    }
}
