package defpackage;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
public final class gh9 extends ViewOutlineProvider {
    public final byte a;
    public final hh9 b;

    public gh9(hh9 hh9Var, byte b) {
        this.a = b;
        this.b = hh9Var;
    }

    @Override
    public final void getOutline(View view, Outline outline) {
        byte b = this.a;
        hh9 hh9Var = this.b;
        switch (b) {
            case 0:
                float translationY = view.getTranslationY() + view.getTop();
                float translationX = view.getTranslationX() + view.getLeft();
                outline.setRoundRect(Math.round(hh9Var.n - translationX), Math.round(hh9Var.r - translationY), Math.round(hh9Var.s - translationX), Math.round(hh9Var.w - translationY), hh9Var.x);
                return;
            default:
                int height = view.getHeight();
                int i = hh9Var.f0;
                outline.setRoundRect(hh9Var.e0, i, view.getWidth() - hh9Var.e0, view.getHeight() - hh9Var.g0, ((height - i) - hh9Var.g0) / 2.0f);
                return;
        }
    }
}
