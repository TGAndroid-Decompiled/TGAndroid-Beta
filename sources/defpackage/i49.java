package defpackage;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
public final class i49 extends ViewOutlineProvider {
    public final byte a;
    public final j49 b;

    public i49(j49 j49Var, byte b) {
        this.a = b;
        this.b = j49Var;
    }

    @Override
    public final void getOutline(View view, Outline outline) {
        byte b = this.a;
        j49 j49Var = this.b;
        switch (b) {
            case 0:
                float translationY = view.getTranslationY() + view.getTop();
                float translationX = view.getTranslationX() + view.getLeft();
                outline.setRoundRect(Math.round(j49Var.n - translationX), Math.round(j49Var.r - translationY), Math.round(j49Var.s - translationX), Math.round(j49Var.w - translationY), j49Var.x);
                return;
            default:
                int height = view.getHeight();
                int i = j49Var.c0;
                outline.setRoundRect(j49Var.b0, i, view.getWidth() - j49Var.b0, view.getHeight() - j49Var.d0, ((height - i) - j49Var.d0) / 2.0f);
                return;
        }
    }
}
