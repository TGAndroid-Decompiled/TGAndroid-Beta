package defpackage;

import android.animation.AnimatorSet;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.ui.PhotoViewer;
public final class fj8 implements Runnable {
    public final PhotoViewer a;
    public final View b;
    public final ik8 c;
    public final float d;
    public final float e;
    public final AnimatorSet f;

    public fj8(PhotoViewer photoViewer, View view, ik8 ik8Var, float f, float f2, AnimatorSet animatorSet) {
        this.a = photoViewer;
        this.b = view;
        this.c = ik8Var;
        this.d = f;
        this.e = f2;
        this.f = animatorSet;
    }

    @Override
    public final void run() {
        Drawable[] drawableArr = PhotoViewer.f9;
        View view = this.b;
        ik8 ik8Var = this.c;
        view.setOutlineProvider(ik8Var);
        view.setClipToOutline(true);
        PhotoViewer photoViewer = this.a;
        photoViewer.x3.setOutlineProvider(ik8Var);
        photoViewer.x3.setClipToOutline(true);
        pl8 pl8Var = photoViewer.F2;
        if (pl8Var != null) {
            pl8Var.setOutlineProvider(ik8Var);
            photoViewer.F2.setClipToOutline(true);
        }
        photoViewer.x3.setTranslationY(this.d);
        float f = this.e;
        view.setTranslationY(f);
        pl8 pl8Var2 = photoViewer.F2;
        if (pl8Var2 != null) {
            pl8Var2.setTranslationY(f);
        }
        photoViewer.X5 = 0.0f;
        photoViewer.f0.invalidate();
        this.f.start();
    }
}
