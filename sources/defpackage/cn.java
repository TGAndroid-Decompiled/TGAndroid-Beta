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
                yx0 yx0Var = (yx0) this.c;
                AnimatorSet animatorSet = yx0Var.y0;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    yx0Var.y0 = null;
                    yx0Var.z0 = (byte) 0;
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
                ix0 ix0Var = (ix0) obj;
                Paint paint = ix0Var.R;
                paint.setColor(i);
                ix0Var.F();
                ix0Var.f.invalidate();
                bw bwVar = ix0Var.Z0;
                if (bwVar != null) {
                    if (gl.B(paint.getColor()) > 0.721f) {
                        z = false;
                    }
                    bwVar.b(z, false);
                    ix0Var.Z0.setBackgroundColor(paint.getColor());
                }
                ix0Var.K();
                return;
            case 2:
                yx0 yx0Var = (yx0) obj;
                AnimatorSet animatorSet = yx0Var.y0;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    yx0Var.y0 = null;
                    yx0Var.z0 = (byte) 0;
                    DialogInterface.OnClickListener onClickListener = yx0Var.K;
                    if (onClickListener != null) {
                        onClickListener.onClick(yx0Var, i);
                    }
                    gl.d3(new gs0(this, (byte) 6));
                }
                or7.e().k(100, 512);
                return;
            case 3:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                wra wraVar = chatActivityEnterView.b2;
                chatActivityEnterView.p4 = false;
                chatActivityEnterView.q4 = null;
                bz1 bz1Var = chatActivityEnterView.V0;
                if (bz1Var != null) {
                    if (chatActivityEnterView.I7 == null) {
                        bz1Var.getLayoutParams().height = i;
                    }
                    chatActivityEnterView.V0.setLayerType(0, null);
                }
                if (wraVar != null) {
                    wraVar.requestLayout();
                    wraVar.setForeground(null);
                    wraVar.setWillNotDraw(false);
                }
                if (chatActivityEnterView.o3 && chatActivityEnterView.U0()) {
                    chatActivityEnterView.j2(0, chatActivityEnterView.U2, true, true);
                }
                bw1 bw1Var = chatActivityEnterView.s0;
                if (bw1Var != null) {
                    bw1Var.run();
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
                    zd4.b("RoundVideo camera flip visual animation completed: elapsedMs=" + r.b(rVar));
                    rVar.q();
                    return;
                }
                return;
            case 5:
                ((LaunchActivity) obj).D0(i);
                return;
            case 6:
                ys8 ys8Var = (ys8) obj;
                ys8Var.y = -1;
                ys8Var.w = i;
                ys8Var.s = 0.0f;
                ys8Var.V = null;
                ys8Var.e();
                return;
            case 7:
                sx8 sx8Var = (sx8) obj;
                sx8Var.I = null;
                sx8Var.Q.e1.delete(i);
                return;
            case 8:
                ya9 ya9Var = (ya9) ((m42) obj).d;
                ya9Var.b.remove(i);
                ya9Var.d = true;
                ya9Var.a.invalidate();
                return;
            case 9:
                fo9 fo9Var = (fo9) obj;
                fo9Var.a0 = i;
                fo9Var.b0 = 0.0f;
                fo9Var.requestLayout();
                fo9Var.invalidate();
                return;
            case 10:
                op9 op9Var = (op9) obj;
                op9Var.d0 = i;
                op9Var.e0 = 0.0f;
                View view = op9Var.Y;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            default:
                gma gmaVar = (gma) obj;
                gmaVar.e.S1.remove(i);
                gmaVar.a.invalidate();
                return;
        }
    }
}
