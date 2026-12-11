package defpackage;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
public final class p79 extends ViewOutlineProvider {
    public final byte a;
    public final r79 b;

    public p79(r79 r79Var, byte b) {
        this.a = b;
        this.b = r79Var;
    }

    @Override
    public final void getOutline(View view, Outline outline) {
        byte b = this.a;
        r79 r79Var = this.b;
        switch (b) {
            case 0:
                float translationY = view.getTranslationY() + view.getTop();
                float translationX = view.getTranslationX() + view.getLeft();
                outline.setRoundRect(Math.round(r79Var.n - translationX), Math.round(r79Var.r - translationY), Math.round(r79Var.s - translationX), Math.round(r79Var.w - translationY), r79Var.x);
                return;
            default:
                int height = view.getHeight();
                int i = r79Var.c0;
                outline.setRoundRect(r79Var.b0, i, view.getWidth() - r79Var.b0, view.getHeight() - r79Var.d0, ((height - i) - r79Var.d0) / 2.0f);
                return;
        }
    }
}
