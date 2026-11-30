package defpackage;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
public final class g39 extends ViewOutlineProvider {
    public final byte a;
    public final h39 b;

    public g39(h39 h39Var, byte b) {
        this.a = b;
        this.b = h39Var;
    }

    @Override
    public final void getOutline(View view, Outline outline) {
        byte b = this.a;
        h39 h39Var = this.b;
        switch (b) {
            case 0:
                float translationY = view.getTranslationY() + view.getTop();
                float translationX = view.getTranslationX() + view.getLeft();
                outline.setRoundRect(Math.round(h39Var.n - translationX), Math.round(h39Var.r - translationY), Math.round(h39Var.s - translationX), Math.round(h39Var.w - translationY), h39Var.x);
                return;
            default:
                int height = view.getHeight();
                int i = h39Var.c0;
                outline.setRoundRect(h39Var.b0, i, view.getWidth() - h39Var.b0, view.getHeight() - h39Var.d0, ((height - i) - h39Var.d0) / 2.0f);
                return;
        }
    }
}
