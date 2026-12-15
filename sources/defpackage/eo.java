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
                vy0 vy0Var = (vy0) this.c;
                AnimatorSet animatorSet = vy0Var.y0;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    vy0Var.y0 = null;
                    vy0Var.z0 = (byte) 0;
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
                fy0 fy0Var = (fy0) obj;
                Paint paint = fy0Var.R;
                paint.setColor(i);
                fy0Var.F();
                fy0Var.f.invalidate();
                zw zwVar = fy0Var.Z0;
                if (zwVar != null) {
                    if (bm.B(paint.getColor()) > 0.721f) {
                        z = false;
                    }
                    zwVar.b(z, false);
                    fy0Var.Z0.setBackgroundColor(paint.getColor());
                }
                fy0Var.K();
                return;
            case 2:
                vy0 vy0Var = (vy0) obj;
                AnimatorSet animatorSet = vy0Var.y0;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    vy0Var.y0 = null;
                    vy0Var.z0 = (byte) 0;
                    DialogInterface.OnClickListener onClickListener = vy0Var.K;
                    if (onClickListener != null) {
                        onClickListener.onClick(vy0Var, i);
                    }
                    bm.f3(new ct0(this, (byte) 7));
                }
                sv7.e().k(102, 512);
                return;
            case 3:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                nwa nwaVar = chatActivityEnterView.b2;
                chatActivityEnterView.p4 = false;
                chatActivityEnterView.q4 = null;
                tz1 tz1Var = chatActivityEnterView.V0;
                if (tz1Var != null) {
                    if (chatActivityEnterView.F7 == null) {
                        tz1Var.getLayoutParams().height = i;
                    }
                    chatActivityEnterView.V0.setLayerType(0, null);
                }
                if (nwaVar != null) {
                    nwaVar.requestLayout();
                    nwaVar.setForeground(null);
                    nwaVar.setWillNotDraw(false);
                }
                if (chatActivityEnterView.o3 && chatActivityEnterView.T0()) {
                    chatActivityEnterView.h2(0, chatActivityEnterView.U2, true, true);
                }
                vw1 vw1Var = chatActivityEnterView.s0;
                if (vw1Var != null) {
                    vw1Var.run();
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
                    cg4.b("RoundVideo camera flip visual animation completed: elapsedMs=" + r.b(rVar));
                    rVar.q();
                    return;
                }
                return;
            case 5:
                ((LaunchActivity) obj).D0(i);
                return;
            case 6:
                bx8 bx8Var = (bx8) obj;
                bx8Var.y = -1;
                bx8Var.w = i;
                bx8Var.s = 0.0f;
                bx8Var.V = null;
                bx8Var.e();
                return;
            case 7:
                g29 g29Var = (g29) obj;
                g29Var.I = null;
                g29Var.Q.e1.delete(i);
                return;
            case 8:
                if9 if9Var = (if9) ((e52) obj).d;
                if9Var.b.remove(i);
                if9Var.d = true;
                if9Var.a.invalidate();
                return;
            case 9:
                hs9 hs9Var = (hs9) obj;
                hs9Var.a0 = i;
                hs9Var.b0 = 0.0f;
                hs9Var.requestLayout();
                hs9Var.invalidate();
                return;
            case 10:
                qt9 qt9Var = (qt9) obj;
                qt9Var.d0 = i;
                qt9Var.e0 = 0.0f;
                View view = qt9Var.Y;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            default:
                rqa rqaVar = (rqa) obj;
                rqaVar.e.U1.remove(i);
                rqaVar.a.invalidate();
                return;
        }
    }
}
