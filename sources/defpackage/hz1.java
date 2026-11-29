package defpackage;

import android.animation.ValueAnimator;
import android.view.ViewTreeObserver;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class hz1 implements ViewTreeObserver.OnPreDrawListener {
    public final ty1 a;
    public final float b;
    public final float c;
    public final ChatActivityEnterView d;

    public hz1(ChatActivityEnterView chatActivityEnterView, ty1 ty1Var, float f, float f2) {
        this.d = chatActivityEnterView;
        this.a = ty1Var;
        this.b = f;
        this.c = f2;
    }

    @Override
    public final boolean onPreDraw() {
        vaa vaaVar;
        ty1 ty1Var = this.a;
        ty1Var.getViewTreeObserver().removeOnPreDrawListener(this);
        ChatActivityEnterView chatActivityEnterView = this.d;
        ux1 ux1Var = chatActivityEnterView.R0;
        if (chatActivityEnterView.F0 == ty1Var && (vaaVar = chatActivityEnterView.q0) != null && vaaVar.getVisibility() != 0) {
            float left = (this.b - ty1Var.getLeft()) - chatActivityEnterView.I;
            float left2 = this.c - ux1Var.getLeft();
            ValueAnimator duration = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(150L);
            duration.setInterpolator(r53.f);
            duration.addUpdateListener(new gz1(this, left, left2, (byte) 0));
            duration.addListener(new v5(this, duration, (byte) 11));
            chatActivityEnterView.q0.setTag(duration);
            chatActivityEnterView.H = left;
            chatActivityEnterView.F2();
            ux1Var.setTranslationX(left2);
            duration.start();
        }
        return true;
    }
}
