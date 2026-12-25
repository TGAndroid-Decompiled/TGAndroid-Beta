package defpackage;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
public final class mg9 extends ViewOutlineProvider {
    public final byte a;
    public final ng9 b;

    public mg9(ng9 ng9Var, byte b) {
        this.a = b;
        this.b = ng9Var;
    }

    @Override
    public final void getOutline(View view, Outline outline) {
        byte b = this.a;
        ng9 ng9Var = this.b;
        switch (b) {
            case 0:
                float translationY = view.getTranslationY() + view.getTop();
                float translationX = view.getTranslationX() + view.getLeft();
                outline.setRoundRect(Math.round(ng9Var.n - translationX), Math.round(ng9Var.r - translationY), Math.round(ng9Var.s - translationX), Math.round(ng9Var.w - translationY), ng9Var.x);
                return;
            default:
                int height = view.getHeight();
                int i = ng9Var.f0;
                outline.setRoundRect(ng9Var.e0, i, view.getWidth() - ng9Var.e0, view.getHeight() - ng9Var.g0, ((height - i) - ng9Var.g0) / 2.0f);
                return;
        }
    }
}
