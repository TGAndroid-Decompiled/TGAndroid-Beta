package defpackage;

import android.animation.ValueAnimator;
import android.view.ViewTreeObserver;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class iy1 implements ViewTreeObserver.OnPreDrawListener {
    public final ux1 a;
    public final float b;
    public final float c;
    public final ChatActivityEnterView d;

    public iy1(ChatActivityEnterView chatActivityEnterView, ux1 ux1Var, float f, float f2) {
        this.d = chatActivityEnterView;
        this.a = ux1Var;
        this.b = f;
        this.c = f2;
    }

    @Override
    public final boolean onPreDraw() {
        sba sbaVar;
        ux1 ux1Var = this.a;
        ux1Var.getViewTreeObserver().removeOnPreDrawListener(this);
        ChatActivityEnterView chatActivityEnterView = this.d;
        tw1 tw1Var = chatActivityEnterView.U0;
        if (chatActivityEnterView.I0 == ux1Var && (sbaVar = chatActivityEnterView.t0) != null && sbaVar.getVisibility() != 0) {
            float left = (this.b - ux1Var.getLeft()) - chatActivityEnterView.L;
            float left2 = this.c - tw1Var.getLeft();
            ValueAnimator duration = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(150L);
            duration.setInterpolator(t43.f);
            duration.addUpdateListener(new hy1(this, left, left2, (byte) 0));
            duration.addListener(new w5(this, duration, (byte) 14));
            chatActivityEnterView.t0.setTag(duration);
            chatActivityEnterView.K = left;
            chatActivityEnterView.J2();
            tw1Var.setTranslationX(left2);
            duration.start();
        }
        return true;
    }
}
