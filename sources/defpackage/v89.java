package defpackage;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
public final class v89 extends ViewOutlineProvider {
    public final byte a;
    public final w89 b;

    public v89(w89 w89Var, byte b) {
        this.a = b;
        this.b = w89Var;
    }

    @Override
    public final void getOutline(View view, Outline outline) {
        byte b = this.a;
        w89 w89Var = this.b;
        switch (b) {
            case 0:
                float translationY = view.getTranslationY() + view.getTop();
                float translationX = view.getTranslationX() + view.getLeft();
                outline.setRoundRect(Math.round(w89Var.n - translationX), Math.round(w89Var.r - translationY), Math.round(w89Var.s - translationX), Math.round(w89Var.w - translationY), w89Var.x);
                return;
            default:
                int height = view.getHeight();
                int i = w89Var.c0;
                outline.setRoundRect(w89Var.b0, i, view.getWidth() - w89Var.b0, view.getHeight() - w89Var.d0, ((height - i) - w89Var.d0) / 2.0f);
                return;
        }
    }
}
