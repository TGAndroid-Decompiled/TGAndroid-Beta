package defpackage;

import android.animation.AnimatorSet;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.ui.PhotoViewer;
public final class tk8 implements Runnable {
    public final PhotoViewer a;
    public final View b;
    public final wl8 c;
    public final float d;
    public final float e;
    public final AnimatorSet f;

    public tk8(PhotoViewer photoViewer, View view, wl8 wl8Var, float f, float f2, AnimatorSet animatorSet) {
        this.a = photoViewer;
        this.b = view;
        this.c = wl8Var;
        this.d = f;
        this.e = f2;
        this.f = animatorSet;
    }

    @Override
    public final void run() {
        Drawable[] drawableArr = PhotoViewer.m9;
        View view = this.b;
        wl8 wl8Var = this.c;
        view.setOutlineProvider(wl8Var);
        view.setClipToOutline(true);
        PhotoViewer photoViewer = this.a;
        photoViewer.A3.setOutlineProvider(wl8Var);
        photoViewer.A3.setClipToOutline(true);
        an8 an8Var = photoViewer.I2;
        if (an8Var != null) {
            an8Var.setOutlineProvider(wl8Var);
            photoViewer.I2.setClipToOutline(true);
        }
        photoViewer.A3.setTranslationY(this.d);
        float f = this.e;
        view.setTranslationY(f);
        an8 an8Var2 = photoViewer.I2;
        if (an8Var2 != null) {
            an8Var2.setTranslationY(f);
        }
        photoViewer.a6 = 0.0f;
        photoViewer.i0.invalidate();
        this.f.start();
    }
}
