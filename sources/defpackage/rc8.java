package defpackage;

import android.animation.AnimatorSet;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.ui.PhotoViewer;
public final class rc8 implements Runnable {
    public final PhotoViewer a;
    public final View b;
    public final ud8 c;
    public final float d;
    public final float e;
    public final AnimatorSet f;

    public rc8(PhotoViewer photoViewer, View view, ud8 ud8Var, float f, float f2, AnimatorSet animatorSet) {
        this.a = photoViewer;
        this.b = view;
        this.c = ud8Var;
        this.d = f;
        this.e = f2;
        this.f = animatorSet;
    }

    @Override
    public final void run() {
        Drawable[] drawableArr = PhotoViewer.d9;
        View view = this.b;
        ud8 ud8Var = this.c;
        view.setOutlineProvider(ud8Var);
        view.setClipToOutline(true);
        PhotoViewer photoViewer = this.a;
        photoViewer.x3.setOutlineProvider(ud8Var);
        photoViewer.x3.setClipToOutline(true);
        ze8 ze8Var = photoViewer.F2;
        if (ze8Var != null) {
            ze8Var.setOutlineProvider(ud8Var);
            photoViewer.F2.setClipToOutline(true);
        }
        photoViewer.x3.setTranslationY(this.d);
        float f = this.e;
        view.setTranslationY(f);
        ze8 ze8Var2 = photoViewer.F2;
        if (ze8Var2 != null) {
            ze8Var2.setTranslationY(f);
        }
        photoViewer.X5 = 0.0f;
        photoViewer.f0.invalidate();
        this.f.start();
    }
}
