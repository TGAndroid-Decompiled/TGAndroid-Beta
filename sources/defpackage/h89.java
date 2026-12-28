package defpackage;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
public final class h89 extends ViewOutlineProvider {
    public final byte a;
    public final i89 b;

    public h89(i89 i89Var, byte b) {
        this.a = b;
        this.b = i89Var;
    }

    @Override
    public final void getOutline(View view, Outline outline) {
        byte b = this.a;
        i89 i89Var = this.b;
        switch (b) {
            case 0:
                float translationY = view.getTranslationY() + view.getTop();
                float translationX = view.getTranslationX() + view.getLeft();
                outline.setRoundRect(Math.round(i89Var.n - translationX), Math.round(i89Var.r - translationY), Math.round(i89Var.s - translationX), Math.round(i89Var.w - translationY), i89Var.x);
                return;
            default:
                int height = view.getHeight();
                int i = i89Var.f0;
                outline.setRoundRect(i89Var.e0, i, view.getWidth() - i89Var.e0, view.getHeight() - i89Var.g0, ((height - i) - i89Var.g0) / 2.0f);
                return;
        }
    }
}
