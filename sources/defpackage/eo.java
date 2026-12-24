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
                ry0 ry0Var = (ry0) this.c;
                AnimatorSet animatorSet = ry0Var.y0;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    ry0Var.y0 = null;
                    ry0Var.z0 = (byte) 0;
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
                by0 by0Var = (by0) obj;
                Paint paint = by0Var.R;
                paint.setColor(i);
                by0Var.F();
                by0Var.f.invalidate();
                zw zwVar = by0Var.Z0;
                if (zwVar != null) {
                    if (bm.B(paint.getColor()) > 0.721f) {
                        z = false;
                    }
                    zwVar.b(z, false);
                    by0Var.Z0.setBackgroundColor(paint.getColor());
                }
                by0Var.K();
                return;
            case 2:
                ry0 ry0Var = (ry0) obj;
                AnimatorSet animatorSet = ry0Var.y0;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    ry0Var.y0 = null;
                    ry0Var.z0 = (byte) 0;
                    DialogInterface.OnClickListener onClickListener = ry0Var.K;
                    if (onClickListener != null) {
                        onClickListener.onClick(ry0Var, i);
                    }
                    bm.g3(new ys0(this, (byte) 7));
                }
                xw7.e().k(102, 512);
                return;
            case 3:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                oya oyaVar = chatActivityEnterView.b2;
                chatActivityEnterView.p4 = false;
                chatActivityEnterView.q4 = null;
                mz1 mz1Var = chatActivityEnterView.V0;
                if (mz1Var != null) {
                    if (chatActivityEnterView.G7 == null) {
                        mz1Var.getLayoutParams().height = i;
                    }
                    chatActivityEnterView.V0.setLayerType(0, null);
                }
                if (oyaVar != null) {
                    oyaVar.requestLayout();
                    oyaVar.setForeground(null);
                    oyaVar.setWillNotDraw(false);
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
                    zf4.b("RoundVideo camera flip visual animation completed: elapsedMs=" + r.b(rVar));
                    rVar.q();
                    return;
                }
                return;
            case 5:
                ((LaunchActivity) obj).E0(i);
                return;
            case 6:
                sy8 sy8Var = (sy8) obj;
                sy8Var.y = -1;
                sy8Var.w = i;
                sy8Var.s = 0.0f;
                sy8Var.V = null;
                sy8Var.e();
                return;
            case 7:
                t39 t39Var = (t39) obj;
                t39Var.I = null;
                t39Var.Q.e1.delete(i);
                return;
            case 8:
                fh9 fh9Var = (fh9) ((y42) obj).d;
                fh9Var.b.remove(i);
                fh9Var.d = true;
                fh9Var.a.invalidate();
                return;
            case 9:
                eu9 eu9Var = (eu9) obj;
                eu9Var.a0 = i;
                eu9Var.b0 = 0.0f;
                eu9Var.requestLayout();
                eu9Var.invalidate();
                return;
            case 10:
                nv9 nv9Var = (nv9) obj;
                nv9Var.d0 = i;
                nv9Var.e0 = 0.0f;
                View view = nv9Var.Y;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            default:
                lsa lsaVar = (lsa) obj;
                lsaVar.e.C1.remove(i);
                lsaVar.a.invalidate();
                return;
        }
    }
}
