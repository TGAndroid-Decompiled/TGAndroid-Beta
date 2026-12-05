package defpackage;

import android.animation.AnimatorSet;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.ui.PhotoViewer;
public final class bh8 implements Runnable {
    public final PhotoViewer a;
    public final View b;
    public final ei8 c;
    public final float d;
    public final float e;
    public final AnimatorSet f;

    public bh8(PhotoViewer photoViewer, View view, ei8 ei8Var, float f, float f2, AnimatorSet animatorSet) {
        this.a = photoViewer;
        this.b = view;
        this.c = ei8Var;
        this.d = f;
        this.e = f2;
        this.f = animatorSet;
    }

    @Override
    public final void run() {
        Drawable[] drawableArr = PhotoViewer.e9;
        View view = this.b;
        ei8 ei8Var = this.c;
        view.setOutlineProvider(ei8Var);
        view.setClipToOutline(true);
        PhotoViewer photoViewer = this.a;
        photoViewer.x3.setOutlineProvider(ei8Var);
        photoViewer.x3.setClipToOutline(true);
        jj8 jj8Var = photoViewer.F2;
        if (jj8Var != null) {
            jj8Var.setOutlineProvider(ei8Var);
            photoViewer.F2.setClipToOutline(true);
        }
        photoViewer.x3.setTranslationY(this.d);
        float f = this.e;
        view.setTranslationY(f);
        jj8 jj8Var2 = photoViewer.F2;
        if (jj8Var2 != null) {
            jj8Var2.setTranslationY(f);
        }
        photoViewer.X5 = 0.0f;
        photoViewer.f0.invalidate();
        this.f.start();
    }
}
