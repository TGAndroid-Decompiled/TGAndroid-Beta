package defpackage;

import android.animation.AnimatorSet;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.ui.PhotoViewer;
public final class kr8 implements Runnable {
    public final PhotoViewer a;
    public final View b;
    public final ns8 c;
    public final float d;
    public final float e;
    public final AnimatorSet f;

    public kr8(PhotoViewer photoViewer, View view, ns8 ns8Var, float f, float f2, AnimatorSet animatorSet) {
        this.a = photoViewer;
        this.b = view;
        this.c = ns8Var;
        this.d = f;
        this.e = f2;
        this.f = animatorSet;
    }

    @Override
    public final void run() {
        Drawable[] drawableArr = PhotoViewer.i9;
        View view = this.b;
        ns8 ns8Var = this.c;
        view.setOutlineProvider(ns8Var);
        view.setClipToOutline(true);
        PhotoViewer photoViewer = this.a;
        photoViewer.A3.setOutlineProvider(ns8Var);
        photoViewer.A3.setClipToOutline(true);
        tt8 tt8Var = photoViewer.I2;
        if (tt8Var != null) {
            tt8Var.setOutlineProvider(ns8Var);
            photoViewer.I2.setClipToOutline(true);
        }
        photoViewer.A3.setTranslationY(this.d);
        float f = this.e;
        view.setTranslationY(f);
        tt8 tt8Var2 = photoViewer.I2;
        if (tt8Var2 != null) {
            tt8Var2.setTranslationY(f);
        }
        photoViewer.a6 = 0.0f;
        photoViewer.i0.invalidate();
        this.f.start();
    }
}
