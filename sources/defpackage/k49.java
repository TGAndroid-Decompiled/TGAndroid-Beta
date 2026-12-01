package defpackage;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
public final class k49 extends ViewOutlineProvider {
    public final byte a;
    public final l49 b;

    public k49(l49 l49Var, byte b) {
        this.a = b;
        this.b = l49Var;
    }

    @Override
    public final void getOutline(View view, Outline outline) {
        byte b = this.a;
        l49 l49Var = this.b;
        switch (b) {
            case 0:
                float translationY = view.getTranslationY() + view.getTop();
                float translationX = view.getTranslationX() + view.getLeft();
                outline.setRoundRect(Math.round(l49Var.n - translationX), Math.round(l49Var.r - translationY), Math.round(l49Var.s - translationX), Math.round(l49Var.w - translationY), l49Var.x);
                return;
            default:
                int height = view.getHeight();
                int i = l49Var.c0;
                outline.setRoundRect(l49Var.b0, i, view.getWidth() - l49Var.b0, view.getHeight() - l49Var.d0, ((height - i) - l49Var.d0) / 2.0f);
                return;
        }
    }
}
