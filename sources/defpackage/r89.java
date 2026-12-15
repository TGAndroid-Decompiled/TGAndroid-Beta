package defpackage;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
public final class r89 extends ViewOutlineProvider {
    public final byte a;
    public final s89 b;

    public r89(s89 s89Var, byte b) {
        this.a = b;
        this.b = s89Var;
    }

    @Override
    public final void getOutline(View view, Outline outline) {
        byte b = this.a;
        s89 s89Var = this.b;
        switch (b) {
            case 0:
                float translationY = view.getTranslationY() + view.getTop();
                float translationX = view.getTranslationX() + view.getLeft();
                outline.setRoundRect(Math.round(s89Var.n - translationX), Math.round(s89Var.r - translationY), Math.round(s89Var.s - translationX), Math.round(s89Var.w - translationY), s89Var.x);
                return;
            default:
                int height = view.getHeight();
                int i = s89Var.c0;
                outline.setRoundRect(s89Var.b0, i, view.getWidth() - s89Var.b0, view.getHeight() - s89Var.d0, ((height - i) - s89Var.d0) / 2.0f);
                return;
        }
    }
}
