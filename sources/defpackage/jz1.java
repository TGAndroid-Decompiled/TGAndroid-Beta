package defpackage;

import android.animation.ValueAnimator;
import android.view.ViewTreeObserver;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class jz1 implements ViewTreeObserver.OnPreDrawListener {
    public final vy1 a;
    public final float b;
    public final float c;
    public final ChatActivityEnterView d;

    public jz1(ChatActivityEnterView chatActivityEnterView, vy1 vy1Var, float f, float f2) {
        this.d = chatActivityEnterView;
        this.a = vy1Var;
        this.b = f;
        this.c = f2;
    }

    @Override
    public final boolean onPreDraw() {
        oda odaVar;
        vy1 vy1Var = this.a;
        vy1Var.getViewTreeObserver().removeOnPreDrawListener(this);
        ChatActivityEnterView chatActivityEnterView = this.d;
        vx1 vx1Var = chatActivityEnterView.R0;
        if (chatActivityEnterView.F0 == vy1Var && (odaVar = chatActivityEnterView.q0) != null && odaVar.getVisibility() != 0) {
            float left = (this.b - vy1Var.getLeft()) - chatActivityEnterView.I;
            float left2 = this.c - vx1Var.getLeft();
            ValueAnimator duration = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(150L);
            duration.setInterpolator(j63.f);
            duration.addUpdateListener(new iz1(this, left, left2, (byte) 0));
            duration.addListener(new v5(this, duration, (byte) 11));
            chatActivityEnterView.q0.setTag(duration);
            chatActivityEnterView.H = left;
            chatActivityEnterView.B2();
            vx1Var.setTranslationX(left2);
            duration.start();
        }
        return true;
    }
}
