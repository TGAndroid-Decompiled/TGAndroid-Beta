package defpackage;

import android.content.Context;
import android.widget.ImageView;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class fx1 extends ImageView {
    public float a;
    public final ChatActivityEnterView b;

    public fx1(ChatActivityEnterView chatActivityEnterView, Context context) {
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
        float M = hl.M(-44.0f) + this.a;
        ChatActivityEnterView chatActivityEnterView = this.b;
        float f4 = M + chatActivityEnterView.E + chatActivityEnterView.y;
        yw1 yw1Var = chatActivityEnterView.z2;
        float f5 = 0.0f;
        if (yw1Var != null && yw1Var.getVisibility() == 0) {
            f2 = -44.0f;
        } else {
            f2 = 0.0f;
        }
        float M2 = hl.M(f2);
        yw1 yw1Var2 = chatActivityEnterView.z2;
        if (yw1Var2 == null) {
            alpha = 0.0f;
        } else {
            alpha = yw1Var2.getAlpha();
        }
        float f6 = (M2 * alpha) + f4;
        yw1 yw1Var3 = chatActivityEnterView.m2;
        if (yw1Var3 == null || yw1Var3.getVisibility() != 0) {
            f3 = 0.0f;
        }
        float M3 = hl.M(f3);
        yw1 yw1Var4 = chatActivityEnterView.m2;
        if (yw1Var4 != null) {
            f5 = yw1Var4.getAlpha();
        }
        super.setTranslationX((M3 * f5) + f6);
    }
}
