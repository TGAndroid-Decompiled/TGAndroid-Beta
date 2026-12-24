package defpackage;

import android.animation.AnimatorSet;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.ui.PhotoViewer;
public final class pr8 implements Runnable {
    public final PhotoViewer a;
    public final View b;
    public final ss8 c;
    public final float d;
    public final float e;
    public final AnimatorSet f;

    public pr8(PhotoViewer photoViewer, View view, ss8 ss8Var, float f, float f2, AnimatorSet animatorSet) {
        this.a = photoViewer;
        this.b = view;
        this.c = ss8Var;
        this.d = f;
        this.e = f2;
        this.f = animatorSet;
    }

    @Override
    public final void run() {
        Drawable[] drawableArr = PhotoViewer.i9;
        View view = this.b;
        ss8 ss8Var = this.c;
        view.setOutlineProvider(ss8Var);
        view.setClipToOutline(true);
        PhotoViewer photoViewer = this.a;
        photoViewer.A3.setOutlineProvider(ss8Var);
        photoViewer.A3.setClipToOutline(true);
        xt8 xt8Var = photoViewer.I2;
        if (xt8Var != null) {
            xt8Var.setOutlineProvider(ss8Var);
            photoViewer.I2.setClipToOutline(true);
        }
        photoViewer.A3.setTranslationY(this.d);
        float f = this.e;
        view.setTranslationY(f);
        xt8 xt8Var2 = photoViewer.I2;
        if (xt8Var2 != null) {
            xt8Var2.setTranslationY(f);
        }
        photoViewer.a6 = 0.0f;
        photoViewer.i0.invalidate();
        this.f.start();
    }
}
