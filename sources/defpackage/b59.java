package defpackage;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
public final class b59 extends ViewOutlineProvider {
    public final byte a;
    public final c59 b;

    public b59(c59 c59Var, byte b) {
        this.a = b;
        this.b = c59Var;
    }

    @Override
    public final void getOutline(View view, Outline outline) {
        byte b = this.a;
        c59 c59Var = this.b;
        switch (b) {
            case 0:
                float translationY = view.getTranslationY() + view.getTop();
                float translationX = view.getTranslationX() + view.getLeft();
                outline.setRoundRect(Math.round(c59Var.n - translationX), Math.round(c59Var.r - translationY), Math.round(c59Var.s - translationX), Math.round(c59Var.w - translationY), c59Var.x);
                return;
            default:
                int height = view.getHeight();
                int i = c59Var.c0;
                outline.setRoundRect(c59Var.b0, i, view.getWidth() - c59Var.b0, view.getHeight() - c59Var.d0, ((height - i) - c59Var.d0) / 2.0f);
                return;
        }
    }
}
