package defpackage;

import android.animation.ValueAnimator;
import android.view.ViewTreeObserver;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class ky1 implements ViewTreeObserver.OnPreDrawListener {
    public final wx1 a;
    public final float b;
    public final float c;
    public final ChatActivityEnterView d;

    public ky1(ChatActivityEnterView chatActivityEnterView, wx1 wx1Var, float f, float f2) {
        this.d = chatActivityEnterView;
        this.a = wx1Var;
        this.b = f;
        this.c = f2;
    }

    @Override
    public final boolean onPreDraw() {
        vba vbaVar;
        wx1 wx1Var = this.a;
        wx1Var.getViewTreeObserver().removeOnPreDrawListener(this);
        ChatActivityEnterView chatActivityEnterView = this.d;
        ww1 ww1Var = chatActivityEnterView.R0;
        if (chatActivityEnterView.F0 == wx1Var && (vbaVar = chatActivityEnterView.q0) != null && vbaVar.getVisibility() != 0) {
            float left = (this.b - wx1Var.getLeft()) - chatActivityEnterView.I;
            float left2 = this.c - ww1Var.getLeft();
            ValueAnimator duration = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(150L);
            duration.setInterpolator(v43.f);
            duration.addUpdateListener(new jy1(this, left, left2, (byte) 0));
            duration.addListener(new v5(this, duration, (byte) 11));
            chatActivityEnterView.q0.setTag(duration);
            chatActivityEnterView.H = left;
            chatActivityEnterView.B2();
            ww1Var.setTranslationX(left2);
            duration.start();
        }
        return true;
    }
}
