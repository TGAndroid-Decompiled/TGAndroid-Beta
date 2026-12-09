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
public final class co extends AnimatorListenerAdapter {
    public final byte a;
    public final int b;
    public final Object c;

    public co(Object obj, int i, byte b) {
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
                ((ho) obj).u(i);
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
                    bm.f3(new ct0(this, (byte) 8));
                }
                dv7.e().k(102, 512);
                return;
            case 3:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                hva hvaVar = chatActivityEnterView.b2;
                chatActivityEnterView.p4 = false;
                chatActivityEnterView.q4 = null;
                xz1 xz1Var = chatActivityEnterView.V0;
                if (xz1Var != null) {
                    if (chatActivityEnterView.H7 == null) {
                        xz1Var.getLayoutParams().height = i;
                    }
                    chatActivityEnterView.V0.setLayerType(0, null);
                }
                if (hvaVar != null) {
                    hvaVar.requestLayout();
                    hvaVar.setForeground(null);
                    hvaVar.setWillNotDraw(false);
                }
                if (chatActivityEnterView.o3 && chatActivityEnterView.T0()) {
                    chatActivityEnterView.h2(0, chatActivityEnterView.U2, true, true);
                }
                xw1 xw1Var = chatActivityEnterView.s0;
                if (xw1Var != null) {
                    xw1Var.run();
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
                    mf4.b("RoundVideo camera flip visual animation completed: elapsedMs=" + r.b(rVar));
                    rVar.q();
                    return;
                }
                return;
            case 5:
                ((LaunchActivity) obj).D0(i);
                return;
            case 6:
                hw8 hw8Var = (hw8) obj;
                hw8Var.y = -1;
                hw8Var.w = i;
                hw8Var.s = 0.0f;
                hw8Var.V = null;
                hw8Var.e();
                return;
            case 7:
                j19 j19Var = (j19) obj;
                j19Var.I = null;
                j19Var.Q.e1.delete(i);
                return;
            case 8:
                le9 le9Var = (le9) ((i52) obj).d;
                le9Var.b.remove(i);
                le9Var.d = true;
                le9Var.a.invalidate();
                return;
            case 9:
                gr9 gr9Var = (gr9) obj;
                gr9Var.a0 = i;
                gr9Var.b0 = 0.0f;
                gr9Var.requestLayout();
                gr9Var.invalidate();
                return;
            case 10:
                os9 os9Var = (os9) obj;
                os9Var.d0 = i;
                os9Var.e0 = 0.0f;
                View view = os9Var.Y;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            default:
                lpa lpaVar = (lpa) obj;
                lpaVar.e.U1.remove(i);
                lpaVar.a.invalidate();
                return;
        }
    }
}
