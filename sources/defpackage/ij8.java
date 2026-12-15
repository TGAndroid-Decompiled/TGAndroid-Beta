package defpackage;

import android.animation.AnimatorSet;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.ui.PhotoViewer;
public final class ij8 implements Runnable {
    public final PhotoViewer a;
    public final View b;
    public final lk8 c;
    public final float d;
    public final float e;
    public final AnimatorSet f;

    public ij8(PhotoViewer photoViewer, View view, lk8 lk8Var, float f, float f2, AnimatorSet animatorSet) {
        this.a = photoViewer;
        this.b = view;
        this.c = lk8Var;
        this.d = f;
        this.e = f2;
        this.f = animatorSet;
    }

    @Override
    public final void run() {
        Drawable[] drawableArr = PhotoViewer.f9;
        View view = this.b;
        lk8 lk8Var = this.c;
        view.setOutlineProvider(lk8Var);
        view.setClipToOutline(true);
        PhotoViewer photoViewer = this.a;
        photoViewer.x3.setOutlineProvider(lk8Var);
        photoViewer.x3.setClipToOutline(true);
        sl8 sl8Var = photoViewer.F2;
        if (sl8Var != null) {
            sl8Var.setOutlineProvider(lk8Var);
            photoViewer.F2.setClipToOutline(true);
        }
        photoViewer.x3.setTranslationY(this.d);
        float f = this.e;
        view.setTranslationY(f);
        sl8 sl8Var2 = photoViewer.F2;
        if (sl8Var2 != null) {
            sl8Var2.setTranslationY(f);
        }
        photoViewer.X5 = 0.0f;
        photoViewer.f0.invalidate();
        this.f.start();
    }
}
