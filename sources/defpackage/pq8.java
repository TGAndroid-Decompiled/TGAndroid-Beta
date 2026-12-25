package defpackage;

import android.animation.AnimatorSet;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.ui.PhotoViewer;
public final class pq8 implements Runnable {
    public final PhotoViewer a;
    public final View b;
    public final sr8 c;
    public final float d;
    public final float e;
    public final AnimatorSet f;

    public pq8(PhotoViewer photoViewer, View view, sr8 sr8Var, float f, float f2, AnimatorSet animatorSet) {
        this.a = photoViewer;
        this.b = view;
        this.c = sr8Var;
        this.d = f;
        this.e = f2;
        this.f = animatorSet;
    }

    @Override
    public final void run() {
        Drawable[] drawableArr = PhotoViewer.i9;
        View view = this.b;
        sr8 sr8Var = this.c;
        view.setOutlineProvider(sr8Var);
        view.setClipToOutline(true);
        PhotoViewer photoViewer = this.a;
        photoViewer.A3.setOutlineProvider(sr8Var);
        photoViewer.A3.setClipToOutline(true);
        xs8 xs8Var = photoViewer.I2;
        if (xs8Var != null) {
            xs8Var.setOutlineProvider(sr8Var);
            photoViewer.I2.setClipToOutline(true);
        }
        photoViewer.A3.setTranslationY(this.d);
        float f = this.e;
        view.setTranslationY(f);
        xs8 xs8Var2 = photoViewer.I2;
        if (xs8Var2 != null) {
            xs8Var2.setTranslationY(f);
        }
        photoViewer.a6 = 0.0f;
        photoViewer.i0.invalidate();
        this.f.start();
    }
}
