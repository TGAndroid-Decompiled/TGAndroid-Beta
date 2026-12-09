package defpackage;

import android.animation.ValueAnimator;
import android.view.ViewTreeObserver;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class sz1 implements ViewTreeObserver.OnPreDrawListener {
    public final ez1 a;
    public final float b;
    public final float c;
    public final ChatActivityEnterView d;

    public sz1(ChatActivityEnterView chatActivityEnterView, ez1 ez1Var, float f, float f2) {
        this.d = chatActivityEnterView;
        this.a = ez1Var;
        this.b = f;
        this.c = f2;
    }

    @Override
    public final boolean onPreDraw() {
        cga cgaVar;
        ez1 ez1Var = this.a;
        ez1Var.getViewTreeObserver().removeOnPreDrawListener(this);
        ChatActivityEnterView chatActivityEnterView = this.d;
        fy1 fy1Var = chatActivityEnterView.R0;
        if (chatActivityEnterView.F0 == ez1Var && (cgaVar = chatActivityEnterView.q0) != null && cgaVar.getVisibility() != 0) {
            float left = (this.b - ez1Var.getLeft()) - chatActivityEnterView.I;
            float left2 = this.c - fy1Var.getLeft();
            ValueAnimator duration = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(150L);
            duration.setInterpolator(t63.f);
            duration.addUpdateListener(new rz1(this, left, left2, (byte) 0));
            duration.addListener(new v5(this, duration, (byte) 12));
            chatActivityEnterView.q0.setTag(duration);
            chatActivityEnterView.H = left;
            chatActivityEnterView.z2();
            fy1Var.setTranslationX(left2);
            duration.start();
        }
        return true;
    }
}
