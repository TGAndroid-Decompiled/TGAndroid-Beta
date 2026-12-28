package defpackage;

import android.animation.AnimatorSet;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.ui.PhotoViewer;
public final class bj8 implements Runnable {
    public final PhotoViewer a;
    public final View b;
    public final ek8 c;
    public final float d;
    public final float e;
    public final AnimatorSet f;

    public bj8(PhotoViewer photoViewer, View view, ek8 ek8Var, float f, float f2, AnimatorSet animatorSet) {
        this.a = photoViewer;
        this.b = view;
        this.c = ek8Var;
        this.d = f;
        this.e = f2;
        this.f = animatorSet;
    }

    @Override
    public final void run() {
        Drawable[] drawableArr = PhotoViewer.i9;
        View view = this.b;
        ek8 ek8Var = this.c;
        view.setOutlineProvider(ek8Var);
        view.setClipToOutline(true);
        PhotoViewer photoViewer = this.a;
        photoViewer.A3.setOutlineProvider(ek8Var);
        photoViewer.A3.setClipToOutline(true);
        il8 il8Var = photoViewer.I2;
        if (il8Var != null) {
            il8Var.setOutlineProvider(ek8Var);
            photoViewer.I2.setClipToOutline(true);
        }
        photoViewer.A3.setTranslationY(this.d);
        float f = this.e;
        view.setTranslationY(f);
        il8 il8Var2 = photoViewer.I2;
        if (il8Var2 != null) {
            il8Var2.setTranslationY(f);
        }
        photoViewer.a6 = 0.0f;
        photoViewer.i0.invalidate();
        this.f.start();
    }
}
