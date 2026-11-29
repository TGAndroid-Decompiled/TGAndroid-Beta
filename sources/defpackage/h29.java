package defpackage;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
public final class h29 extends ViewOutlineProvider {
    public final byte a;
    public final i29 b;

    public h29(i29 i29Var, byte b) {
        this.a = b;
        this.b = i29Var;
    }

    @Override
    public final void getOutline(View view, Outline outline) {
        byte b = this.a;
        i29 i29Var = this.b;
        switch (b) {
            case 0:
                float translationY = view.getTranslationY() + view.getTop();
                float translationX = view.getTranslationX() + view.getLeft();
                outline.setRoundRect(Math.round(i29Var.n - translationX), Math.round(i29Var.r - translationY), Math.round(i29Var.s - translationX), Math.round(i29Var.w - translationY), i29Var.x);
                return;
            default:
                int height = view.getHeight();
                int i = i29Var.c0;
                outline.setRoundRect(i29Var.b0, i, view.getWidth() - i29Var.b0, view.getHeight() - i29Var.d0, ((height - i) - i29Var.d0) / 2.0f);
                return;
        }
    }
}
