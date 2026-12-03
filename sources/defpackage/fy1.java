package defpackage;

import android.content.Context;
import android.widget.ImageView;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class fy1 extends ImageView {
    public float a;
    public final ChatActivityEnterView b;

    public fy1(ChatActivityEnterView chatActivityEnterView, Context context) {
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
        float M = pl.M(-44.0f) + this.a;
        ChatActivityEnterView chatActivityEnterView = this.b;
        float f4 = M + chatActivityEnterView.E + chatActivityEnterView.y;
        yx1 yx1Var = chatActivityEnterView.z2;
        float f5 = 0.0f;
        if (yx1Var != null && yx1Var.getVisibility() == 0) {
            f2 = -44.0f;
        } else {
            f2 = 0.0f;
        }
        float M2 = pl.M(f2);
        yx1 yx1Var2 = chatActivityEnterView.z2;
        if (yx1Var2 == null) {
            alpha = 0.0f;
        } else {
            alpha = yx1Var2.getAlpha();
        }
        float f6 = (M2 * alpha) + f4;
        yx1 yx1Var3 = chatActivityEnterView.m2;
        if (yx1Var3 == null || yx1Var3.getVisibility() != 0) {
            f3 = 0.0f;
        }
        float M3 = pl.M(f3);
        yx1 yx1Var4 = chatActivityEnterView.m2;
        if (yx1Var4 != null) {
            f5 = yx1Var4.getAlpha();
        }
        super.setTranslationX((M3 * f5) + f6);
    }
}
