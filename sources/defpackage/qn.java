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
public final class qn extends AnimatorListenerAdapter {
    public final byte a;
    public final int b;
    public final Object c;

    public qn(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 2:
                ly0 ly0Var = (ly0) this.c;
                AnimatorSet animatorSet = ly0Var.y0;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    ly0Var.y0 = null;
                    ly0Var.z0 = (byte) 0;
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
                ((un) obj).u(i);
                return;
            case 1:
                vx0 vx0Var = (vx0) obj;
                Paint paint = vx0Var.R;
                paint.setColor(i);
                vx0Var.F();
                vx0Var.f.invalidate();
                pw pwVar = vx0Var.Z0;
                if (pwVar != null) {
                    if (pl.B(paint.getColor()) > 0.721f) {
                        z = false;
                    }
                    pwVar.b(z, false);
                    vx0Var.Z0.setBackgroundColor(paint.getColor());
                }
                vx0Var.K();
                return;
            case 2:
                ly0 ly0Var = (ly0) obj;
                AnimatorSet animatorSet = ly0Var.y0;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    ly0Var.y0 = null;
                    ly0Var.z0 = (byte) 0;
                    DialogInterface.OnClickListener onClickListener = ly0Var.K;
                    if (onClickListener != null) {
                        onClickListener.onClick(ly0Var, i);
                    }
                    pl.e3(new ts0(this, (byte) 6));
                }
                es7.e().k(100, 512);
                return;
            case 3:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                psa psaVar = chatActivityEnterView.b2;
                chatActivityEnterView.p4 = false;
                chatActivityEnterView.q4 = null;
                pz1 pz1Var = chatActivityEnterView.V0;
                if (pz1Var != null) {
                    if (chatActivityEnterView.J7 == null) {
                        pz1Var.getLayoutParams().height = i;
                    }
                    chatActivityEnterView.V0.setLayerType(0, null);
                }
                if (psaVar != null) {
                    psaVar.requestLayout();
                    psaVar.setForeground(null);
                    psaVar.setWillNotDraw(false);
                }
                if (chatActivityEnterView.o3 && chatActivityEnterView.T0()) {
                    chatActivityEnterView.h2(0, chatActivityEnterView.U2, true, true);
                }
                pw1 pw1Var = chatActivityEnterView.s0;
                if (pw1Var != null) {
                    pw1Var.run();
                    chatActivityEnterView.s0 = null;
                }
                chatActivityEnterView.z4.e();
                return;
            case 4:
                r rVar = (r) obj;
                if (i == rVar.v0) {
                    rVar.y.setRotationY(0.0f);
                    rVar.t0 = true;
                    rVar.e0 = null;
                    ve4.b("RoundVideo camera flip visual animation completed: elapsedMs=" + r.b(rVar));
                    rVar.q();
                    return;
                }
                return;
            case 5:
                ((LaunchActivity) obj).D0(i);
                return;
            case 6:
                nt8 nt8Var = (nt8) obj;
                nt8Var.y = -1;
                nt8Var.w = i;
                nt8Var.s = 0.0f;
                nt8Var.V = null;
                nt8Var.e();
                return;
            case 7:
                ky8 ky8Var = (ky8) obj;
                ky8Var.I = null;
                ky8Var.Q.e1.delete(i);
                return;
            case 8:
                qb9 qb9Var = (qb9) ((a52) obj).d;
                qb9Var.b.remove(i);
                qb9Var.d = true;
                qb9Var.a.invalidate();
                return;
            case 9:
                uo9 uo9Var = (uo9) obj;
                uo9Var.a0 = i;
                uo9Var.b0 = 0.0f;
                uo9Var.requestLayout();
                uo9Var.invalidate();
                return;
            case 10:
                eq9 eq9Var = (eq9) obj;
                eq9Var.d0 = i;
                eq9Var.e0 = 0.0f;
                View view = eq9Var.Y;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            default:
                wma wmaVar = (wma) obj;
                wmaVar.e.U1.remove(i);
                wmaVar.a.invalidate();
                return;
        }
    }
}
