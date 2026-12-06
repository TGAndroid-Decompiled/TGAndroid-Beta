package defpackage;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
public final class t69 extends ViewOutlineProvider {
    public final byte a;
    public final u69 b;

    public t69(u69 u69Var, byte b) {
        this.a = b;
        this.b = u69Var;
    }

    @Override
    public final void getOutline(View view, Outline outline) {
        byte b = this.a;
        u69 u69Var = this.b;
        switch (b) {
            case 0:
                float translationY = view.getTranslationY() + view.getTop();
                float translationX = view.getTranslationX() + view.getLeft();
                outline.setRoundRect(Math.round(u69Var.n - translationX), Math.round(u69Var.r - translationY), Math.round(u69Var.s - translationX), Math.round(u69Var.w - translationY), u69Var.x);
                return;
            default:
                int height = view.getHeight();
                int i = u69Var.c0;
                outline.setRoundRect(u69Var.b0, i, view.getWidth() - u69Var.b0, view.getHeight() - u69Var.d0, ((height - i) - u69Var.d0) / 2.0f);
                return;
        }
    }
}
