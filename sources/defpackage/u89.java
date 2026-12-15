package defpackage;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
public final class u89 extends ViewOutlineProvider {
    public final byte a;
    public final v89 b;

    public u89(v89 v89Var, byte b) {
        this.a = b;
        this.b = v89Var;
    }

    @Override
    public final void getOutline(View view, Outline outline) {
        byte b = this.a;
        v89 v89Var = this.b;
        switch (b) {
            case 0:
                float translationY = view.getTranslationY() + view.getTop();
                float translationX = view.getTranslationX() + view.getLeft();
                outline.setRoundRect(Math.round(v89Var.n - translationX), Math.round(v89Var.r - translationY), Math.round(v89Var.s - translationX), Math.round(v89Var.w - translationY), v89Var.x);
                return;
            default:
                int height = view.getHeight();
                int i = v89Var.c0;
                outline.setRoundRect(v89Var.b0, i, view.getWidth() - v89Var.b0, view.getHeight() - v89Var.d0, ((height - i) - v89Var.d0) / 2.0f);
                return;
        }
    }
}
