package defpackage;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
public final class k69 extends ViewOutlineProvider {
    public final byte a;
    public final l69 b;

    public k69(l69 l69Var, byte b) {
        this.a = b;
        this.b = l69Var;
    }

    @Override
    public final void getOutline(View view, Outline outline) {
        byte b = this.a;
        l69 l69Var = this.b;
        switch (b) {
            case 0:
                float translationY = view.getTranslationY() + view.getTop();
                float translationX = view.getTranslationX() + view.getLeft();
                outline.setRoundRect(Math.round(l69Var.n - translationX), Math.round(l69Var.r - translationY), Math.round(l69Var.s - translationX), Math.round(l69Var.w - translationY), l69Var.x);
                return;
            default:
                int height = view.getHeight();
                int i = l69Var.c0;
                outline.setRoundRect(l69Var.b0, i, view.getWidth() - l69Var.b0, view.getHeight() - l69Var.d0, ((height - i) - l69Var.d0) / 2.0f);
                return;
        }
    }
}
