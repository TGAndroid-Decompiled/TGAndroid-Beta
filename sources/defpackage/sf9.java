package defpackage;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
public final class sf9 extends ViewOutlineProvider {
    public final byte a;
    public final tf9 b;

    public sf9(tf9 tf9Var, byte b) {
        this.a = b;
        this.b = tf9Var;
    }

    @Override
    public final void getOutline(View view, Outline outline) {
        byte b = this.a;
        tf9 tf9Var = this.b;
        switch (b) {
            case 0:
                float translationY = view.getTranslationY() + view.getTop();
                float translationX = view.getTranslationX() + view.getLeft();
                outline.setRoundRect(Math.round(tf9Var.n - translationX), Math.round(tf9Var.r - translationY), Math.round(tf9Var.s - translationX), Math.round(tf9Var.w - translationY), tf9Var.x);
                return;
            default:
                int height = view.getHeight();
                int i = tf9Var.f0;
                outline.setRoundRect(tf9Var.e0, i, view.getWidth() - tf9Var.e0, view.getHeight() - tf9Var.g0, ((height - i) - tf9Var.g0) / 2.0f);
                return;
        }
    }
}
