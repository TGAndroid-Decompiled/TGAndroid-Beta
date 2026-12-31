package defpackage;

import android.content.Context;
import android.widget.ImageView;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class dx1 extends ImageView {
    public float a;
    public final ChatActivityEnterView b;

    public dx1(ChatActivityEnterView chatActivityEnterView, Context context) {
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
        float M = pm.M(-44.0f) + this.a;
        ChatActivityEnterView chatActivityEnterView = this.b;
        float f4 = M + chatActivityEnterView.H + chatActivityEnterView.y;
        vw1 vw1Var = chatActivityEnterView.C2;
        float f5 = 0.0f;
        if (vw1Var != null && vw1Var.getVisibility() == 0) {
            f2 = -44.0f;
        } else {
            f2 = 0.0f;
        }
        float M2 = pm.M(f2);
        vw1 vw1Var2 = chatActivityEnterView.C2;
        if (vw1Var2 == null) {
            alpha = 0.0f;
        } else {
            alpha = vw1Var2.getAlpha();
        }
        float f6 = (M2 * alpha) + f4;
        vw1 vw1Var3 = chatActivityEnterView.p2;
        if (vw1Var3 == null || vw1Var3.getVisibility() != 0) {
            f3 = 0.0f;
        }
        float M3 = pm.M(f3);
        vw1 vw1Var4 = chatActivityEnterView.p2;
        if (vw1Var4 != null) {
            f5 = vw1Var4.getAlpha();
        }
        super.setTranslationX((M3 * f5) + f6);
    }
}
