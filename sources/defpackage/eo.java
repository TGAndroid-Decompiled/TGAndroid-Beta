package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.content.DialogInterface;
import android.graphics.Paint;
import android.view.View;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.r;
import org.telegram.ui.LaunchActivity;
public final class eo extends AnimatorListenerAdapter {
    public final byte a;
    public final int b;
    public final Object c;

    public eo(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 2:
                my0 my0Var = (my0) this.c;
                AnimatorSet animatorSet = my0Var.A0;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    my0Var.A0 = null;
                    my0Var.B0 = (byte) 0;
                    return;
                }
                return;
            default:
                super.onAnimationCancel(animator);
                return;
        }
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        boolean z = true;
        int i = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                ((io) obj).u(i);
                return;
            case 1:
                wx0 wx0Var = (wx0) obj;
                Paint paint = wx0Var.R;
                paint.setColor(i);
                wx0Var.F();
                wx0Var.f.invalidate();
                cx cxVar = wx0Var.Z0;
                if (cxVar != null) {
                    if (hm.B(paint.getColor()) > 0.721f) {
                        z = false;
                    }
                    cxVar.b(z, false);
                    wx0Var.Z0.setBackgroundColor(paint.getColor());
                }
                wx0Var.K();
                return;
            case 2:
                my0 my0Var = (my0) obj;
                AnimatorSet animatorSet = my0Var.A0;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    my0Var.A0 = null;
                    my0Var.B0 = (byte) 0;
                    DialogInterface.OnClickListener onClickListener = my0Var.L;
                    if (onClickListener != null) {
                        onClickListener.onClick(my0Var, i);
                    }
                    hm.c3(new vs0(this, (byte) 6));
                }
                op7.e().k(100, 512);
                return;
            case 3:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                rpa rpaVar = chatActivityEnterView.b2;
                chatActivityEnterView.p4 = false;
                chatActivityEnterView.q4 = null;
                mz1 mz1Var = chatActivityEnterView.V0;
                if (mz1Var != null) {
                    if (chatActivityEnterView.Q7 == null) {
                        mz1Var.getLayoutParams().height = i;
                    }
                    chatActivityEnterView.V0.setLayerType(0, null);
                }
                if (rpaVar != null) {
                    rpaVar.requestLayout();
                    rpaVar.setForeground(null);
                    rpaVar.setWillNotDraw(false);
                }
                if (chatActivityEnterView.o3 && chatActivityEnterView.V0()) {
                    chatActivityEnterView.k2(0, chatActivityEnterView.U2, true, true);
                }
                ow1 ow1Var = chatActivityEnterView.s0;
                if (ow1Var != null) {
                    ow1Var.run();
                    chatActivityEnterView.s0 = null;
                }
                chatActivityEnterView.z4.e();
                return;
            case 4:
                k32 k32Var = (k32) obj;
                ox0 ox0Var = k32Var.n;
                if (ox0Var.getWebView() != null) {
                    ox0Var.getWebView().setScrollY(i);
                }
                if (animator == k32Var.r) {
                    k32Var.r = null;
                    return;
                }
                return;
            case 5:
                r rVar = (r) obj;
                if (i == rVar.v0) {
                    rVar.y.setRotationY(0.0f);
                    rVar.t0 = true;
                    rVar.e0 = null;
                    fd4.b("RoundVideo camera flip visual animation completed: elapsedMs=" + r.b(rVar));
                    rVar.q();
                    return;
                }
                return;
            case 6:
                ((LaunchActivity) obj).D0(i);
                return;
            case 7:
                sq8 sq8Var = (sq8) obj;
                sq8Var.y = -1;
                sq8Var.w = i;
                sq8Var.s = 0.0f;
                sq8Var.V = null;
                sq8Var.e();
                return;
            case 8:
                ov8 ov8Var = (ov8) obj;
                ov8Var.I = null;
                ov8Var.Q.e1.delete(i);
                return;
            case 9:
                x89 x89Var = (x89) ((s42) obj).d;
                x89Var.b.remove(i);
                x89Var.d = true;
                x89Var.a.invalidate();
                return;
            case 10:
                em9 em9Var = (em9) obj;
                em9Var.a0 = i;
                em9Var.b0 = 0.0f;
                em9Var.requestLayout();
                em9Var.invalidate();
                return;
            case 11:
                mn9 mn9Var = (mn9) obj;
                mn9Var.b0 = i;
                mn9Var.c0 = 0.0f;
                View view = mn9Var.W;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            default:
                bka bkaVar = (bka) obj;
                bkaVar.e.S1.remove(i);
                bkaVar.a.invalidate();
                return;
        }
    }
}
