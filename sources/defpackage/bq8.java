package defpackage;

import android.animation.AnimatorSet;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.ui.PhotoViewer;
public final class bq8 implements Runnable {
    public final PhotoViewer a;
    public final View b;
    public final er8 c;
    public final float d;
    public final float e;
    public final AnimatorSet f;

    public bq8(PhotoViewer photoViewer, View view, er8 er8Var, float f, float f2, AnimatorSet animatorSet) {
        this.a = photoViewer;
        this.b = view;
        this.c = er8Var;
        this.d = f;
        this.e = f2;
        this.f = animatorSet;
    }

    @Override
    public final void run() {
        Drawable[] drawableArr = PhotoViewer.i9;
        View view = this.b;
        er8 er8Var = this.c;
        view.setOutlineProvider(er8Var);
        view.setClipToOutline(true);
        PhotoViewer photoViewer = this.a;
        photoViewer.A3.setOutlineProvider(er8Var);
        photoViewer.A3.setClipToOutline(true);
        ks8 ks8Var = photoViewer.I2;
        if (ks8Var != null) {
            ks8Var.setOutlineProvider(er8Var);
            photoViewer.I2.setClipToOutline(true);
        }
        photoViewer.A3.setTranslationY(this.d);
        float f = this.e;
        view.setTranslationY(f);
        ks8 ks8Var2 = photoViewer.I2;
        if (ks8Var2 != null) {
            ks8Var2.setTranslationY(f);
        }
        photoViewer.a6 = 0.0f;
        photoViewer.i0.invalidate();
        this.f.start();
    }
}
