package defpackage;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
public final class aa9 extends ViewOutlineProvider {
    public final byte a;
    public final ba9 b;

    public aa9(ba9 ba9Var, byte b) {
        this.a = b;
        this.b = ba9Var;
    }

    @Override
    public final void getOutline(View view, Outline outline) {
        byte b = this.a;
        ba9 ba9Var = this.b;
        switch (b) {
            case 0:
                float translationY = view.getTranslationY() + view.getTop();
                float translationX = view.getTranslationX() + view.getLeft();
                outline.setRoundRect(Math.round(ba9Var.n - translationX), Math.round(ba9Var.r - translationY), Math.round(ba9Var.s - translationX), Math.round(ba9Var.w - translationY), ba9Var.x);
                return;
            default:
                int height = view.getHeight();
                int i = ba9Var.f0;
                outline.setRoundRect(ba9Var.e0, i, view.getWidth() - ba9Var.e0, view.getHeight() - ba9Var.g0, ((height - i) - ba9Var.g0) / 2.0f);
                return;
        }
    }
}
