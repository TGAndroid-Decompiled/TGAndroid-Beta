package defpackage;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
public final class a59 extends ViewOutlineProvider {
    public final byte a;
    public final b59 b;

    public a59(b59 b59Var, byte b) {
        this.a = b;
        this.b = b59Var;
    }

    @Override
    public final void getOutline(View view, Outline outline) {
        byte b = this.a;
        b59 b59Var = this.b;
        switch (b) {
            case 0:
                float translationY = view.getTranslationY() + view.getTop();
                float translationX = view.getTranslationX() + view.getLeft();
                outline.setRoundRect(Math.round(b59Var.n - translationX), Math.round(b59Var.r - translationY), Math.round(b59Var.s - translationX), Math.round(b59Var.w - translationY), b59Var.x);
                return;
            default:
                int height = view.getHeight();
                int i = b59Var.c0;
                outline.setRoundRect(b59Var.b0, i, view.getWidth() - b59Var.b0, view.getHeight() - b59Var.d0, ((height - i) - b59Var.d0) / 2.0f);
                return;
        }
    }
}
