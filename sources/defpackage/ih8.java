package defpackage;

import android.animation.AnimatorSet;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.ui.PhotoViewer;
public final class ih8 implements Runnable {
    public final PhotoViewer a;
    public final View b;
    public final mi8 c;
    public final float d;
    public final float e;
    public final AnimatorSet f;

    public ih8(PhotoViewer photoViewer, View view, mi8 mi8Var, float f, float f2, AnimatorSet animatorSet) {
        this.a = photoViewer;
        this.b = view;
        this.c = mi8Var;
        this.d = f;
        this.e = f2;
        this.f = animatorSet;
    }

    @Override
    public final void run() {
        Drawable[] drawableArr = PhotoViewer.e9;
        View view = this.b;
        mi8 mi8Var = this.c;
        view.setOutlineProvider(mi8Var);
        view.setClipToOutline(true);
        PhotoViewer photoViewer = this.a;
        photoViewer.x3.setOutlineProvider(mi8Var);
        photoViewer.x3.setClipToOutline(true);
        rj8 rj8Var = photoViewer.F2;
        if (rj8Var != null) {
            rj8Var.setOutlineProvider(mi8Var);
            photoViewer.F2.setClipToOutline(true);
        }
        photoViewer.x3.setTranslationY(this.d);
        float f = this.e;
        view.setTranslationY(f);
        rj8 rj8Var2 = photoViewer.F2;
        if (rj8Var2 != null) {
            rj8Var2.setTranslationY(f);
        }
        photoViewer.X5 = 0.0f;
        photoViewer.f0.invalidate();
        this.f.start();
    }
}
