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
public final class cn extends AnimatorListenerAdapter {
    public final byte a;
    public final int b;
    public final Object c;

    public cn(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 2:
                nx0 nx0Var = (nx0) this.c;
                AnimatorSet animatorSet = nx0Var.A0;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    nx0Var.A0 = null;
                    nx0Var.B0 = (byte) 0;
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
                ((gn) obj).u(i);
                return;
            case 1:
                xw0 xw0Var = (xw0) obj;
                Paint paint = xw0Var.R;
                paint.setColor(i);
                xw0Var.F();
                xw0Var.f.invalidate();
                cw cwVar = xw0Var.Z0;
                if (cwVar != null) {
                    if (gl.B(paint.getColor()) > 0.721f) {
                        z = false;
                    }
                    cwVar.b(z, false);
                    xw0Var.Z0.setBackgroundColor(paint.getColor());
                }
                xw0Var.K();
                return;
            case 2:
                nx0 nx0Var = (nx0) obj;
                AnimatorSet animatorSet = nx0Var.A0;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    nx0Var.A0 = null;
                    nx0Var.B0 = (byte) 0;
                    DialogInterface.OnClickListener onClickListener = nx0Var.L;
                    if (onClickListener != null) {
                        onClickListener.onClick(nx0Var, i);
                    }
                    gl.d3(new fv0(this, (byte) 4));
                }
                ep7.e().k(100, 512);
                return;
            case 3:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                jpa jpaVar = chatActivityEnterView.b2;
                chatActivityEnterView.p4 = false;
                chatActivityEnterView.q4 = null;
                py1 py1Var = chatActivityEnterView.V0;
                if (py1Var != null) {
                    if (chatActivityEnterView.I7 == null) {
                        py1Var.getLayoutParams().height = i;
                    }
                    chatActivityEnterView.V0.setLayerType(0, null);
                }
                if (jpaVar != null) {
                    jpaVar.requestLayout();
                    jpaVar.setForeground(null);
                    jpaVar.setWillNotDraw(false);
                }
                if (chatActivityEnterView.o3 && chatActivityEnterView.U0()) {
                    chatActivityEnterView.i2(0, chatActivityEnterView.U2, true, true);
                }
                pv1 pv1Var = chatActivityEnterView.s0;
                if (pv1Var != null) {
                    pv1Var.run();
                    chatActivityEnterView.s0 = null;
                }
                chatActivityEnterView.z4.e();
                return;
            case 4:
                o22 o22Var = (o22) obj;
                pw0 pw0Var = o22Var.n;
                if (pw0Var.getWebView() != null) {
                    pw0Var.getWebView().setScrollY(i);
                }
                if (animator == o22Var.r) {
                    o22Var.r = null;
                    return;
                }
                return;
            case 5:
                r rVar = (r) obj;
                if (i == rVar.v0) {
                    rVar.y.setRotationY(0.0f);
                    rVar.t0 = true;
                    rVar.e0 = null;
                    yc4.b("RoundVideo camera flip visual animation completed: elapsedMs=" + r.b(rVar));
                    rVar.q();
                    return;
                }
                return;
            case 6:
                ((LaunchActivity) obj).D0(i);
                return;
            case 7:
                lq8 lq8Var = (lq8) obj;
                lq8Var.y = -1;
                lq8Var.w = i;
                lq8Var.s = 0.0f;
                lq8Var.V = null;
                lq8Var.e();
                return;
            case 8:
                fv8 fv8Var = (fv8) obj;
                fv8Var.I = null;
                fv8Var.Q.e1.delete(i);
                return;
            case 9:
                q89 q89Var = (q89) ((w32) obj).d;
                q89Var.b.remove(i);
                q89Var.d = true;
                q89Var.a.invalidate();
                return;
            case 10:
                ul9 ul9Var = (ul9) obj;
                ul9Var.a0 = i;
                ul9Var.b0 = 0.0f;
                ul9Var.requestLayout();
                ul9Var.invalidate();
                return;
            case 11:
                cn9 cn9Var = (cn9) obj;
                cn9Var.b0 = i;
                cn9Var.c0 = 0.0f;
                View view = cn9Var.W;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            default:
                uja ujaVar = (uja) obj;
                ujaVar.e.S1.remove(i);
                ujaVar.a.invalidate();
                return;
        }
    }
}
