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
                yw ywVar = fy0Var.Z0;
                if (ywVar != null) {
                    if (am.B(paint.getColor()) > 0.721f) {
                        z = false;
                    }
                    ywVar.b(z, false);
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
                    am.f3(new ct0(this, (byte) 7));
                }
                ru7.e().k(102, 512);
                return;
            case 3:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                bva bvaVar = chatActivityEnterView.b2;
                chatActivityEnterView.p4 = false;
                chatActivityEnterView.q4 = null;
                tz1 tz1Var = chatActivityEnterView.V0;
                if (tz1Var != null) {
                    if (chatActivityEnterView.H7 == null) {
                        tz1Var.getLayoutParams().height = i;
                    }
                    chatActivityEnterView.V0.setLayerType(0, null);
                }
                if (bvaVar != null) {
                    bvaVar.requestLayout();
                    bvaVar.setForeground(null);
                    bvaVar.setWillNotDraw(false);
                }
                if (chatActivityEnterView.o3 && chatActivityEnterView.T0()) {
                    chatActivityEnterView.h2(0, chatActivityEnterView.U2, true, true);
                }
                uw1 uw1Var = chatActivityEnterView.s0;
                if (uw1Var != null) {
                    uw1Var.run();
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
                    lf4.b("RoundVideo camera flip visual animation completed: elapsedMs=" + r.b(rVar));
                    rVar.q();
                    return;
                }
                return;
            case 5:
                ((LaunchActivity) obj).D0(i);
                return;
            case 6:
                yv8 yv8Var = (yv8) obj;
                yv8Var.y = -1;
                yv8Var.w = i;
                yv8Var.s = 0.0f;
                yv8Var.V = null;
                yv8Var.e();
                return;
            case 7:
                z09 z09Var = (z09) obj;
                z09Var.I = null;
                z09Var.Q.e1.delete(i);
                return;
            case 8:
                ce9 ce9Var = (ce9) ((e52) obj).d;
                ce9Var.b.remove(i);
                ce9Var.d = true;
                ce9Var.a.invalidate();
                return;
            case 9:
                zq9 zq9Var = (zq9) obj;
                zq9Var.a0 = i;
                zq9Var.b0 = 0.0f;
                zq9Var.requestLayout();
                zq9Var.invalidate();
                return;
            case 10:
                hs9 hs9Var = (hs9) obj;
                hs9Var.d0 = i;
                hs9Var.e0 = 0.0f;
                View view = hs9Var.Y;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            default:
                epa epaVar = (epa) obj;
                epaVar.e.U1.remove(i);
                epaVar.a.invalidate();
                return;
        }
    }
}
