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
                rv7.e().k(102, 512);
                return;
            case 3:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                mwa mwaVar = chatActivityEnterView.b2;
                chatActivityEnterView.p4 = false;
                chatActivityEnterView.q4 = null;
                tz1 tz1Var = chatActivityEnterView.V0;
                if (tz1Var != null) {
                    if (chatActivityEnterView.F7 == null) {
                        tz1Var.getLayoutParams().height = i;
                    }
                    chatActivityEnterView.V0.setLayerType(0, null);
                }
                if (mwaVar != null) {
                    mwaVar.requestLayout();
                    mwaVar.setForeground(null);
                    mwaVar.setWillNotDraw(false);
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
                    bg4.b("RoundVideo camera flip visual animation completed: elapsedMs=" + r.b(rVar));
                    rVar.q();
                    return;
                }
                return;
            case 5:
                ((LaunchActivity) obj).D0(i);
                return;
            case 6:
                ax8 ax8Var = (ax8) obj;
                ax8Var.y = -1;
                ax8Var.w = i;
                ax8Var.s = 0.0f;
                ax8Var.V = null;
                ax8Var.e();
                return;
            case 7:
                f29 f29Var = (f29) obj;
                f29Var.I = null;
                f29Var.Q.e1.delete(i);
                return;
            case 8:
                hf9 hf9Var = (hf9) ((e52) obj).d;
                hf9Var.b.remove(i);
                hf9Var.d = true;
                hf9Var.a.invalidate();
                return;
            case 9:
                gs9 gs9Var = (gs9) obj;
                gs9Var.a0 = i;
                gs9Var.b0 = 0.0f;
                gs9Var.requestLayout();
                gs9Var.invalidate();
                return;
            case 10:
                pt9 pt9Var = (pt9) obj;
                pt9Var.d0 = i;
                pt9Var.e0 = 0.0f;
                View view = pt9Var.Y;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            default:
                qqa qqaVar = (qqa) obj;
                qqaVar.e.U1.remove(i);
                qqaVar.a.invalidate();
                return;
        }
    }
}
