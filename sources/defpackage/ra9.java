package defpackage;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
public final class ra9 extends ViewOutlineProvider {
    public final byte a;
    public final sa9 b;

    public ra9(sa9 sa9Var, byte b) {
        this.a = b;
        this.b = sa9Var;
    }

    @Override
    public final void getOutline(View view, Outline outline) {
        byte b = this.a;
        sa9 sa9Var = this.b;
        switch (b) {
            case 0:
                float translationY = view.getTranslationY() + view.getTop();
                float translationX = view.getTranslationX() + view.getLeft();
                outline.setRoundRect(Math.round(sa9Var.n - translationX), Math.round(sa9Var.r - translationY), Math.round(sa9Var.s - translationX), Math.round(sa9Var.w - translationY), sa9Var.x);
                return;
            default:
                int height = view.getHeight();
                int i = sa9Var.c0;
                outline.setRoundRect(sa9Var.b0, i, view.getWidth() - sa9Var.b0, view.getHeight() - sa9Var.d0, ((height - i) - sa9Var.d0) / 2.0f);
                return;
        }
    }
}
