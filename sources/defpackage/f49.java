package defpackage;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
public final class f49 extends ViewOutlineProvider {
    public final byte a;
    public final g49 b;

    public f49(g49 g49Var, byte b) {
        this.a = b;
        this.b = g49Var;
    }

    @Override
    public final void getOutline(View view, Outline outline) {
        byte b = this.a;
        g49 g49Var = this.b;
        switch (b) {
            case 0:
                float translationY = view.getTranslationY() + view.getTop();
                float translationX = view.getTranslationX() + view.getLeft();
                outline.setRoundRect(Math.round(g49Var.n - translationX), Math.round(g49Var.r - translationY), Math.round(g49Var.s - translationX), Math.round(g49Var.w - translationY), g49Var.x);
                return;
            default:
                int height = view.getHeight();
                int i = g49Var.c0;
                outline.setRoundRect(g49Var.b0, i, view.getWidth() - g49Var.b0, view.getHeight() - g49Var.d0, ((height - i) - g49Var.d0) / 2.0f);
                return;
        }
    }
}
