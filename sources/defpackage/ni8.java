package defpackage;

import android.animation.AnimatorSet;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.ui.PhotoViewer;
public final class ni8 implements Runnable {
    public final PhotoViewer a;
    public final View b;
    public final rj8 c;
    public final float d;
    public final float e;
    public final AnimatorSet f;

    public ni8(PhotoViewer photoViewer, View view, rj8 rj8Var, float f, float f2, AnimatorSet animatorSet) {
        this.a = photoViewer;
        this.b = view;
        this.c = rj8Var;
        this.d = f;
        this.e = f2;
        this.f = animatorSet;
    }

    @Override
    public final void run() {
        Drawable[] drawableArr = PhotoViewer.f9;
        View view = this.b;
        rj8 rj8Var = this.c;
        view.setOutlineProvider(rj8Var);
        view.setClipToOutline(true);
        PhotoViewer photoViewer = this.a;
        photoViewer.x3.setOutlineProvider(rj8Var);
        photoViewer.x3.setClipToOutline(true);
        yk8 yk8Var = photoViewer.F2;
        if (yk8Var != null) {
            yk8Var.setOutlineProvider(rj8Var);
            photoViewer.F2.setClipToOutline(true);
        }
        photoViewer.x3.setTranslationY(this.d);
        float f = this.e;
        view.setTranslationY(f);
        yk8 yk8Var2 = photoViewer.F2;
        if (yk8Var2 != null) {
            yk8Var2.setTranslationY(f);
        }
        photoViewer.X5 = 0.0f;
        photoViewer.f0.invalidate();
        this.f.start();
    }
}
