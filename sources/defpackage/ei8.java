package defpackage;

import android.animation.AnimatorSet;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.ui.PhotoViewer;
public final class ei8 implements Runnable {
    public final PhotoViewer a;
    public final View b;
    public final ij8 c;
    public final float d;
    public final float e;
    public final AnimatorSet f;

    public ei8(PhotoViewer photoViewer, View view, ij8 ij8Var, float f, float f2, AnimatorSet animatorSet) {
        this.a = photoViewer;
        this.b = view;
        this.c = ij8Var;
        this.d = f;
        this.e = f2;
        this.f = animatorSet;
    }

    @Override
    public final void run() {
        Drawable[] drawableArr = PhotoViewer.f9;
        View view = this.b;
        ij8 ij8Var = this.c;
        view.setOutlineProvider(ij8Var);
        view.setClipToOutline(true);
        PhotoViewer photoViewer = this.a;
        photoViewer.x3.setOutlineProvider(ij8Var);
        photoViewer.x3.setClipToOutline(true);
        pk8 pk8Var = photoViewer.F2;
        if (pk8Var != null) {
            pk8Var.setOutlineProvider(ij8Var);
            photoViewer.F2.setClipToOutline(true);
        }
        photoViewer.x3.setTranslationY(this.d);
        float f = this.e;
        view.setTranslationY(f);
        pk8 pk8Var2 = photoViewer.F2;
        if (pk8Var2 != null) {
            pk8Var2.setTranslationY(f);
        }
        photoViewer.X5 = 0.0f;
        photoViewer.f0.invalidate();
        this.f.start();
    }
}
