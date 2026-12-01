package defpackage;

import android.animation.AnimatorSet;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.ui.PhotoViewer;
public final class ef8 implements Runnable {
    public final PhotoViewer a;
    public final View b;
    public final hg8 c;
    public final float d;
    public final float e;
    public final AnimatorSet f;

    public ef8(PhotoViewer photoViewer, View view, hg8 hg8Var, float f, float f2, AnimatorSet animatorSet) {
        this.a = photoViewer;
        this.b = view;
        this.c = hg8Var;
        this.d = f;
        this.e = f2;
        this.f = animatorSet;
    }

    @Override
    public final void run() {
        Drawable[] drawableArr = PhotoViewer.e9;
        View view = this.b;
        hg8 hg8Var = this.c;
        view.setOutlineProvider(hg8Var);
        view.setClipToOutline(true);
        PhotoViewer photoViewer = this.a;
        photoViewer.x3.setOutlineProvider(hg8Var);
        photoViewer.x3.setClipToOutline(true);
        mh8 mh8Var = photoViewer.F2;
        if (mh8Var != null) {
            mh8Var.setOutlineProvider(hg8Var);
            photoViewer.F2.setClipToOutline(true);
        }
        photoViewer.x3.setTranslationY(this.d);
        float f = this.e;
        view.setTranslationY(f);
        mh8 mh8Var2 = photoViewer.F2;
        if (mh8Var2 != null) {
            mh8Var2.setTranslationY(f);
        }
        photoViewer.X5 = 0.0f;
        photoViewer.f0.invalidate();
        this.f.start();
    }
}
