package defpackage;

import android.animation.AnimatorSet;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.ui.PhotoViewer;
public final class df8 implements Runnable {
    public final PhotoViewer a;
    public final View b;
    public final gg8 c;
    public final float d;
    public final float e;
    public final AnimatorSet f;

    public df8(PhotoViewer photoViewer, View view, gg8 gg8Var, float f, float f2, AnimatorSet animatorSet) {
        this.a = photoViewer;
        this.b = view;
        this.c = gg8Var;
        this.d = f;
        this.e = f2;
        this.f = animatorSet;
    }

    @Override
    public final void run() {
        Drawable[] drawableArr = PhotoViewer.e9;
        View view = this.b;
        gg8 gg8Var = this.c;
        view.setOutlineProvider(gg8Var);
        view.setClipToOutline(true);
        PhotoViewer photoViewer = this.a;
        photoViewer.x3.setOutlineProvider(gg8Var);
        photoViewer.x3.setClipToOutline(true);
        lh8 lh8Var = photoViewer.F2;
        if (lh8Var != null) {
            lh8Var.setOutlineProvider(gg8Var);
            photoViewer.F2.setClipToOutline(true);
        }
        photoViewer.x3.setTranslationY(this.d);
        float f = this.e;
        view.setTranslationY(f);
        lh8 lh8Var2 = photoViewer.F2;
        if (lh8Var2 != null) {
            lh8Var2.setTranslationY(f);
        }
        photoViewer.X5 = 0.0f;
        photoViewer.f0.invalidate();
        this.f.start();
    }
}
