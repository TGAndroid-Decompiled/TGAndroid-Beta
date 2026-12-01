package defpackage;

import android.animation.AnimatorSet;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.ui.PhotoViewer;
public final class af8 implements Runnable {
    public final PhotoViewer a;
    public final View b;
    public final dg8 c;
    public final float d;
    public final float e;
    public final AnimatorSet f;

    public af8(PhotoViewer photoViewer, View view, dg8 dg8Var, float f, float f2, AnimatorSet animatorSet) {
        this.a = photoViewer;
        this.b = view;
        this.c = dg8Var;
        this.d = f;
        this.e = f2;
        this.f = animatorSet;
    }

    @Override
    public final void run() {
        Drawable[] drawableArr = PhotoViewer.e9;
        View view = this.b;
        dg8 dg8Var = this.c;
        view.setOutlineProvider(dg8Var);
        view.setClipToOutline(true);
        PhotoViewer photoViewer = this.a;
        photoViewer.x3.setOutlineProvider(dg8Var);
        photoViewer.x3.setClipToOutline(true);
        ih8 ih8Var = photoViewer.F2;
        if (ih8Var != null) {
            ih8Var.setOutlineProvider(dg8Var);
            photoViewer.F2.setClipToOutline(true);
        }
        photoViewer.x3.setTranslationY(this.d);
        float f = this.e;
        view.setTranslationY(f);
        ih8 ih8Var2 = photoViewer.F2;
        if (ih8Var2 != null) {
            ih8Var2.setTranslationY(f);
        }
        photoViewer.X5 = 0.0f;
        photoViewer.f0.invalidate();
        this.f.start();
    }
}
