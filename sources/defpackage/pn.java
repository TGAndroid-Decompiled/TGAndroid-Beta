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
public final class pn extends AnimatorListenerAdapter {
    public final byte a;
    public final int b;
    public final Object c;

    public pn(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 2:
                ky0 ky0Var = (ky0) this.c;
                AnimatorSet animatorSet = ky0Var.y0;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    ky0Var.y0 = null;
                    ky0Var.z0 = (byte) 0;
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
                ((tn) obj).u(i);
                return;
            case 1:
                ux0 ux0Var = (ux0) obj;
                Paint paint = ux0Var.R;
                paint.setColor(i);
                ux0Var.F();
                ux0Var.f.invalidate();
                ow owVar = ux0Var.Z0;
                if (owVar != null) {
                    if (ol.B(paint.getColor()) > 0.721f) {
                        z = false;
                    }
                    owVar.b(z, false);
                    ux0Var.Z0.setBackgroundColor(paint.getColor());
                }
                ux0Var.K();
                return;
            case 2:
                ky0 ky0Var = (ky0) obj;
                AnimatorSet animatorSet = ky0Var.y0;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    ky0Var.y0 = null;
                    ky0Var.z0 = (byte) 0;
                    DialogInterface.OnClickListener onClickListener = ky0Var.K;
                    if (onClickListener != null) {
                        onClickListener.onClick(ky0Var, i);
                    }
                    ol.d3(new ss0(this, (byte) 6));
                }
                ds7.e().k(100, 512);
                return;
            case 3:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                osa osaVar = chatActivityEnterView.b2;
                chatActivityEnterView.p4 = false;
                chatActivityEnterView.q4 = null;
                oz1 oz1Var = chatActivityEnterView.V0;
                if (oz1Var != null) {
                    if (chatActivityEnterView.J7 == null) {
                        oz1Var.getLayoutParams().height = i;
                    }
                    chatActivityEnterView.V0.setLayerType(0, null);
                }
                if (osaVar != null) {
                    osaVar.requestLayout();
                    osaVar.setForeground(null);
                    osaVar.setWillNotDraw(false);
                }
                if (chatActivityEnterView.o3 && chatActivityEnterView.U0()) {
                    chatActivityEnterView.i2(0, chatActivityEnterView.U2, true, true);
                }
                ow1 ow1Var = chatActivityEnterView.s0;
                if (ow1Var != null) {
                    ow1Var.run();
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
                    ue4.b("RoundVideo camera flip visual animation completed: elapsedMs=" + r.b(rVar));
                    rVar.q();
                    return;
                }
                return;
            case 5:
                ((LaunchActivity) obj).D0(i);
                return;
            case 6:
                mt8 mt8Var = (mt8) obj;
                mt8Var.y = -1;
                mt8Var.w = i;
                mt8Var.s = 0.0f;
                mt8Var.V = null;
                mt8Var.e();
                return;
            case 7:
                iy8 iy8Var = (iy8) obj;
                iy8Var.I = null;
                iy8Var.Q.e1.delete(i);
                return;
            case 8:
                pb9 pb9Var = (pb9) ((z42) obj).d;
                pb9Var.b.remove(i);
                pb9Var.d = true;
                pb9Var.a.invalidate();
                return;
            case 9:
                uo9 uo9Var = (uo9) obj;
                uo9Var.a0 = i;
                uo9Var.b0 = 0.0f;
                uo9Var.requestLayout();
                uo9Var.invalidate();
                return;
            case 10:
                dq9 dq9Var = (dq9) obj;
                dq9Var.d0 = i;
                dq9Var.e0 = 0.0f;
                View view = dq9Var.Y;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            default:
                uma umaVar = (uma) obj;
                umaVar.e.S1.remove(i);
                umaVar.a.invalidate();
                return;
        }
    }
}
