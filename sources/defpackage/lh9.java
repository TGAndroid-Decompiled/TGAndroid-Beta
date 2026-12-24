package defpackage;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
public final class lh9 extends ViewOutlineProvider {
    public final byte a;
    public final mh9 b;

    public lh9(mh9 mh9Var, byte b) {
        this.a = b;
        this.b = mh9Var;
    }

    @Override
    public final void getOutline(View view, Outline outline) {
        byte b = this.a;
        mh9 mh9Var = this.b;
        switch (b) {
            case 0:
                float translationY = view.getTranslationY() + view.getTop();
                float translationX = view.getTranslationX() + view.getLeft();
                outline.setRoundRect(Math.round(mh9Var.n - translationX), Math.round(mh9Var.r - translationY), Math.round(mh9Var.s - translationX), Math.round(mh9Var.w - translationY), mh9Var.x);
                return;
            default:
                int height = view.getHeight();
                int i = mh9Var.f0;
                outline.setRoundRect(mh9Var.e0, i, view.getWidth() - mh9Var.e0, view.getHeight() - mh9Var.g0, ((height - i) - mh9Var.g0) / 2.0f);
                return;
        }
    }
}
