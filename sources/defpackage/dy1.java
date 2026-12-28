package defpackage;

import android.content.Context;
import android.widget.ImageView;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class dy1 extends ImageView {
    public float a;
    public final ChatActivityEnterView b;

    public dy1(ChatActivityEnterView chatActivityEnterView, Context context) {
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
        float M = nm.M(-44.0f) + this.a;
        ChatActivityEnterView chatActivityEnterView = this.b;
        float f4 = M + chatActivityEnterView.H + chatActivityEnterView.y;
        vx1 vx1Var = chatActivityEnterView.C2;
        float f5 = 0.0f;
        if (vx1Var != null && vx1Var.getVisibility() == 0) {
            f2 = -44.0f;
        } else {
            f2 = 0.0f;
        }
        float M2 = nm.M(f2);
        vx1 vx1Var2 = chatActivityEnterView.C2;
        if (vx1Var2 == null) {
            alpha = 0.0f;
        } else {
            alpha = vx1Var2.getAlpha();
        }
        float f6 = (M2 * alpha) + f4;
        vx1 vx1Var3 = chatActivityEnterView.p2;
        if (vx1Var3 == null || vx1Var3.getVisibility() != 0) {
            f3 = 0.0f;
        }
        float M3 = nm.M(f3);
        vx1 vx1Var4 = chatActivityEnterView.p2;
        if (vx1Var4 != null) {
            f5 = vx1Var4.getAlpha();
        }
        super.setTranslationX((M3 * f5) + f6);
    }
}
