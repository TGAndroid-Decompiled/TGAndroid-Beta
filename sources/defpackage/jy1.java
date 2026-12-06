package defpackage;

import android.content.Context;
import android.widget.ImageView;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class jy1 extends ImageView {
    public float a;
    public final ChatActivityEnterView b;

    public jy1(ChatActivityEnterView chatActivityEnterView, Context context) {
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
        float M = ul.M(-44.0f) + this.a;
        ChatActivityEnterView chatActivityEnterView = this.b;
        float f4 = M + chatActivityEnterView.E + chatActivityEnterView.y;
        cy1 cy1Var = chatActivityEnterView.z2;
        float f5 = 0.0f;
        if (cy1Var != null && cy1Var.getVisibility() == 0) {
            f2 = -44.0f;
        } else {
            f2 = 0.0f;
        }
        float M2 = ul.M(f2);
        cy1 cy1Var2 = chatActivityEnterView.z2;
        if (cy1Var2 == null) {
            alpha = 0.0f;
        } else {
            alpha = cy1Var2.getAlpha();
        }
        float f6 = (M2 * alpha) + f4;
        cy1 cy1Var3 = chatActivityEnterView.m2;
        if (cy1Var3 == null || cy1Var3.getVisibility() != 0) {
            f3 = 0.0f;
        }
        float M3 = ul.M(f3);
        cy1 cy1Var4 = chatActivityEnterView.m2;
        if (cy1Var4 != null) {
            f5 = cy1Var4.getAlpha();
        }
        super.setTranslationX((M3 * f5) + f6);
    }
}
