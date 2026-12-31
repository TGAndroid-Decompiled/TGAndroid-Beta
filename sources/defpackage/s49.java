package defpackage;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
public final class s49 extends ViewOutlineProvider {
    public final byte a;
    public final t49 b;

    public s49(t49 t49Var, byte b) {
        this.a = b;
        this.b = t49Var;
    }

    @Override
    public final void getOutline(View view, Outline outline) {
        byte b = this.a;
        t49 t49Var = this.b;
        switch (b) {
            case 0:
                float translationY = view.getTranslationY() + view.getTop();
                float translationX = view.getTranslationX() + view.getLeft();
                outline.setRoundRect(Math.round(t49Var.n - translationX), Math.round(t49Var.r - translationY), Math.round(t49Var.s - translationX), Math.round(t49Var.w - translationY), t49Var.x);
                return;
            default:
                int height = view.getHeight();
                int i = t49Var.f0;
                outline.setRoundRect(t49Var.e0, i, view.getWidth() - t49Var.e0, view.getHeight() - t49Var.g0, ((height - i) - t49Var.g0) / 2.0f);
                return;
        }
    }
}
