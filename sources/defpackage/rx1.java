package defpackage;

import android.content.Context;
import android.widget.ImageView;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class rx1 extends ImageView {
    public float a;
    public final ChatActivityEnterView b;

    public rx1(ChatActivityEnterView chatActivityEnterView, Context context) {
        super(context);
        this.b = chatActivityEnterView;
    }

    @Override
    public final float getTranslationX() {
        return this.a;
    }

    @Override
    public final void setTranslationX(float f) {
        float f2;
        float alpha;
        this.a = f;
        float f3 = -44.0f;
        float M = gl.M(-44.0f) + this.a;
        ChatActivityEnterView chatActivityEnterView = this.b;
        float f4 = M + chatActivityEnterView.E + chatActivityEnterView.y;
        kx1 kx1Var = chatActivityEnterView.z2;
        float f5 = 0.0f;
        if (kx1Var != null && kx1Var.getVisibility() == 0) {
            f2 = -44.0f;
        } else {
            f2 = 0.0f;
        }
        float M2 = gl.M(f2);
        kx1 kx1Var2 = chatActivityEnterView.z2;
        if (kx1Var2 == null) {
            alpha = 0.0f;
        } else {
            alpha = kx1Var2.getAlpha();
        }
        float f6 = (M2 * alpha) + f4;
        kx1 kx1Var3 = chatActivityEnterView.m2;
        if (kx1Var3 == null || kx1Var3.getVisibility() != 0) {
            f3 = 0.0f;
        }
        float M3 = gl.M(f3);
        kx1 kx1Var4 = chatActivityEnterView.m2;
        if (kx1Var4 != null) {
            f5 = kx1Var4.getAlpha();
        }
        super.setTranslationX((M3 * f5) + f6);
    }
}
