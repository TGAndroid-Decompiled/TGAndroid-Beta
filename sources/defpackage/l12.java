package defpackage;

import android.animation.ValueAnimator;
import android.view.ViewTreeObserver;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class l12 implements ViewTreeObserver.OnPreDrawListener {
    public final w02 a;
    public final float b;
    public final float c;
    public final ChatActivityEnterView d;

    public l12(ChatActivityEnterView chatActivityEnterView, w02 w02Var, float f, float f2) {
        this.d = chatActivityEnterView;
        this.a = w02Var;
        this.b = f;
        this.c = f2;
    }

    @Override
    public final boolean onPreDraw() {
        qqa qqaVar;
        w02 w02Var = this.a;
        w02Var.getViewTreeObserver().removeOnPreDrawListener(this);
        ChatActivityEnterView chatActivityEnterView = this.d;
        vz1 vz1Var = chatActivityEnterView.U0;
        if (chatActivityEnterView.I0 == w02Var && (qqaVar = chatActivityEnterView.t0) != null && qqaVar.getVisibility() != 0) {
            float left = (this.b - w02Var.getLeft()) - chatActivityEnterView.L;
            float left2 = this.c - vz1Var.getLeft();
            ValueAnimator duration = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(150L);
            duration.setInterpolator(m93.f);
            duration.addUpdateListener(new k12(this, left, left2, (byte) 0));
            duration.addListener(new v5(this, duration, (byte) 14));
            chatActivityEnterView.t0.setTag(duration);
            chatActivityEnterView.K = left;
            chatActivityEnterView.I2();
            vz1Var.setTranslationX(left2);
            duration.start();
        }
        return true;
    }
}
