package defpackage;

import android.animation.AnimatorSet;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.ui.PhotoViewer;
public final class tf8 implements Runnable {
    public final PhotoViewer a;
    public final View b;
    public final xg8 c;
    public final float d;
    public final float e;
    public final AnimatorSet f;

    public tf8(PhotoViewer photoViewer, View view, xg8 xg8Var, float f, float f2, AnimatorSet animatorSet) {
        this.a = photoViewer;
        this.b = view;
        this.c = xg8Var;
        this.d = f;
        this.e = f2;
        this.f = animatorSet;
    }

    @Override
    public final void run() {
        Drawable[] drawableArr = PhotoViewer.e9;
        View view = this.b;
        xg8 xg8Var = this.c;
        view.setOutlineProvider(xg8Var);
        view.setClipToOutline(true);
        PhotoViewer photoViewer = this.a;
        photoViewer.x3.setOutlineProvider(xg8Var);
        photoViewer.x3.setClipToOutline(true);
        ci8 ci8Var = photoViewer.F2;
        if (ci8Var != null) {
            ci8Var.setOutlineProvider(xg8Var);
            photoViewer.F2.setClipToOutline(true);
        }
        photoViewer.x3.setTranslationY(this.d);
        float f = this.e;
        view.setTranslationY(f);
        ci8 ci8Var2 = photoViewer.F2;
        if (ci8Var2 != null) {
            ci8Var2.setTranslationY(f);
        }
        photoViewer.X5 = 0.0f;
        photoViewer.f0.invalidate();
        this.f.start();
    }
}
