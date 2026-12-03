package defpackage;

import android.animation.AnimatorSet;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.ui.PhotoViewer;
public final class sf8 implements Runnable {
    public final PhotoViewer a;
    public final View b;
    public final wg8 c;
    public final float d;
    public final float e;
    public final AnimatorSet f;

    public sf8(PhotoViewer photoViewer, View view, wg8 wg8Var, float f, float f2, AnimatorSet animatorSet) {
        this.a = photoViewer;
        this.b = view;
        this.c = wg8Var;
        this.d = f;
        this.e = f2;
        this.f = animatorSet;
    }

    @Override
    public final void run() {
        Drawable[] drawableArr = PhotoViewer.e9;
        View view = this.b;
        wg8 wg8Var = this.c;
        view.setOutlineProvider(wg8Var);
        view.setClipToOutline(true);
        PhotoViewer photoViewer = this.a;
        photoViewer.x3.setOutlineProvider(wg8Var);
        photoViewer.x3.setClipToOutline(true);
        bi8 bi8Var = photoViewer.F2;
        if (bi8Var != null) {
            bi8Var.setOutlineProvider(wg8Var);
            photoViewer.F2.setClipToOutline(true);
        }
        photoViewer.x3.setTranslationY(this.d);
        float f = this.e;
        view.setTranslationY(f);
        bi8 bi8Var2 = photoViewer.F2;
        if (bi8Var2 != null) {
            bi8Var2.setTranslationY(f);
        }
        photoViewer.X5 = 0.0f;
        photoViewer.f0.invalidate();
        this.f.start();
    }
}
