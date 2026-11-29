package defpackage;

import android.animation.AnimatorSet;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.ui.PhotoViewer;
public final class ad8 implements Runnable {
    public final PhotoViewer a;
    public final View b;
    public final ee8 c;
    public final float d;
    public final float e;
    public final AnimatorSet f;

    public ad8(PhotoViewer photoViewer, View view, ee8 ee8Var, float f, float f2, AnimatorSet animatorSet) {
        this.a = photoViewer;
        this.b = view;
        this.c = ee8Var;
        this.d = f;
        this.e = f2;
        this.f = animatorSet;
    }

    @Override
    public final void run() {
        Drawable[] drawableArr = PhotoViewer.e9;
        View view = this.b;
        ee8 ee8Var = this.c;
        view.setOutlineProvider(ee8Var);
        view.setClipToOutline(true);
        PhotoViewer photoViewer = this.a;
        photoViewer.x3.setOutlineProvider(ee8Var);
        photoViewer.x3.setClipToOutline(true);
        jf8 jf8Var = photoViewer.F2;
        if (jf8Var != null) {
            jf8Var.setOutlineProvider(ee8Var);
            photoViewer.F2.setClipToOutline(true);
        }
        photoViewer.x3.setTranslationY(this.d);
        float f = this.e;
        view.setTranslationY(f);
        jf8 jf8Var2 = photoViewer.F2;
        if (jf8Var2 != null) {
            jf8Var2.setTranslationY(f);
        }
        photoViewer.X5 = 0.0f;
        photoViewer.f0.invalidate();
        this.f.start();
    }
}
