package defpackage;

import android.animation.AnimatorSet;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.ui.PhotoViewer;
public final class jj8 implements Runnable {
    public final PhotoViewer a;
    public final View b;
    public final mk8 c;
    public final float d;
    public final float e;
    public final AnimatorSet f;

    public jj8(PhotoViewer photoViewer, View view, mk8 mk8Var, float f, float f2, AnimatorSet animatorSet) {
        this.a = photoViewer;
        this.b = view;
        this.c = mk8Var;
        this.d = f;
        this.e = f2;
        this.f = animatorSet;
    }

    @Override
    public final void run() {
        Drawable[] drawableArr = PhotoViewer.f9;
        View view = this.b;
        mk8 mk8Var = this.c;
        view.setOutlineProvider(mk8Var);
        view.setClipToOutline(true);
        PhotoViewer photoViewer = this.a;
        photoViewer.x3.setOutlineProvider(mk8Var);
        photoViewer.x3.setClipToOutline(true);
        tl8 tl8Var = photoViewer.F2;
        if (tl8Var != null) {
            tl8Var.setOutlineProvider(mk8Var);
            photoViewer.F2.setClipToOutline(true);
        }
        photoViewer.x3.setTranslationY(this.d);
        float f = this.e;
        view.setTranslationY(f);
        tl8 tl8Var2 = photoViewer.F2;
        if (tl8Var2 != null) {
            tl8Var2.setTranslationY(f);
        }
        photoViewer.X5 = 0.0f;
        photoViewer.f0.invalidate();
        this.f.start();
    }
}
