package defpackage;

import android.animation.ValueAnimator;
import android.view.ViewTreeObserver;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class j12 implements ViewTreeObserver.OnPreDrawListener {
    public final u02 a;
    public final float b;
    public final float c;
    public final ChatActivityEnterView d;

    public j12(ChatActivityEnterView chatActivityEnterView, u02 u02Var, float f, float f2) {
        this.d = chatActivityEnterView;
        this.a = u02Var;
        this.b = f;
        this.c = f2;
    }

    @Override
    public final boolean onPreDraw() {
        qpa qpaVar;
        u02 u02Var = this.a;
        u02Var.getViewTreeObserver().removeOnPreDrawListener(this);
        ChatActivityEnterView chatActivityEnterView = this.d;
        tz1 tz1Var = chatActivityEnterView.U0;
        if (chatActivityEnterView.I0 == u02Var && (qpaVar = chatActivityEnterView.t0) != null && qpaVar.getVisibility() != 0) {
            float left = (this.b - u02Var.getLeft()) - chatActivityEnterView.L;
            float left2 = this.c - tz1Var.getLeft();
            ValueAnimator duration = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(150L);
            duration.setInterpolator(k93.f);
            duration.addUpdateListener(new i12(this, left, left2, (byte) 0));
            duration.addListener(new v5(this, duration, (byte) 14));
            chatActivityEnterView.t0.setTag(duration);
            chatActivityEnterView.K = left;
            chatActivityEnterView.I2();
            tz1Var.setTranslationX(left2);
            duration.start();
        }
        return true;
    }
}
