package defpackage;

import android.animation.AnimatorSet;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.ui.PhotoViewer;
public final class bl8 implements Runnable {
    public final PhotoViewer a;
    public final View b;
    public final em8 c;
    public final float d;
    public final float e;
    public final AnimatorSet f;

    public bl8(PhotoViewer photoViewer, View view, em8 em8Var, float f, float f2, AnimatorSet animatorSet) {
        this.a = photoViewer;
        this.b = view;
        this.c = em8Var;
        this.d = f;
        this.e = f2;
        this.f = animatorSet;
    }

    @Override
    public final void run() {
        Drawable[] drawableArr = PhotoViewer.f9;
        View view = this.b;
        em8 em8Var = this.c;
        view.setOutlineProvider(em8Var);
        view.setClipToOutline(true);
        PhotoViewer photoViewer = this.a;
        photoViewer.x3.setOutlineProvider(em8Var);
        photoViewer.x3.setClipToOutline(true);
        ln8 ln8Var = photoViewer.F2;
        if (ln8Var != null) {
            ln8Var.setOutlineProvider(em8Var);
            photoViewer.F2.setClipToOutline(true);
        }
        photoViewer.x3.setTranslationY(this.d);
        float f = this.e;
        view.setTranslationY(f);
        ln8 ln8Var2 = photoViewer.F2;
        if (ln8Var2 != null) {
            ln8Var2.setTranslationY(f);
        }
        photoViewer.X5 = 0.0f;
        photoViewer.f0.invalidate();
        this.f.start();
    }
}
