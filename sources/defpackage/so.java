package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.content.DialogInterface;
import android.graphics.Paint;
import android.view.View;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.s;
import org.telegram.ui.LaunchActivity;
public final class so extends AnimatorListenerAdapter {
    public final byte a;
    public final int b;
    public final Object c;

    public so(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 2:
                sy0 sy0Var = (sy0) this.c;
                AnimatorSet animatorSet = sy0Var.B0;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    sy0Var.B0 = null;
                    sy0Var.C0 = (byte) 0;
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
                ((wo) obj).u(i);
                return;
            case 1:
                cy0 cy0Var = (cy0) obj;
                Paint paint = cy0Var.U;
                paint.setColor(i);
                cy0Var.F();
                cy0Var.f.invalidate();
                hx hxVar = cy0Var.c1;
                if (hxVar != null) {
                    if (pm.B(paint.getColor()) > 0.721f) {
                        z = false;
                    }
                    hxVar.b(z, false);
                    cy0Var.c1.setBackgroundColor(paint.getColor());
                }
                cy0Var.K();
                return;
            case 2:
                sy0 sy0Var = (sy0) obj;
                AnimatorSet animatorSet = sy0Var.B0;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    sy0Var.B0 = null;
                    sy0Var.C0 = (byte) 0;
                    DialogInterface.OnClickListener onClickListener = sy0Var.N;
                    if (onClickListener != null) {
                        onClickListener.onClick(sy0Var, i);
                    }
                    pm.h3(new ct0(this, (byte) 8));
                }
                ws7.e().k(102, 512);
                return;
            case 3:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                cqa cqaVar = chatActivityEnterView.e2;
                chatActivityEnterView.s4 = false;
                chatActivityEnterView.t4 = null;
                ny1 ny1Var = chatActivityEnterView.Y0;
                if (ny1Var != null) {
                    if (chatActivityEnterView.d9 == null) {
                        ny1Var.getLayoutParams().height = i;
                    }
                    chatActivityEnterView.Y0.setLayerType(0, null);
                }
                if (cqaVar != null) {
                    cqaVar.requestLayout();
                    cqaVar.setForeground(null);
                    cqaVar.setWillNotDraw(false);
                }
                if (chatActivityEnterView.r3 && chatActivityEnterView.a1()) {
                    chatActivityEnterView.p2(0, chatActivityEnterView.X2, true, true);
                }
                jv1 jv1Var = chatActivityEnterView.v0;
                if (jv1Var != null) {
                    jv1Var.run();
                    chatActivityEnterView.v0 = null;
                }
                chatActivityEnterView.C4.e();
                return;
            case 4:
                s sVar = (s) obj;
                if (i == sVar.y0) {
                    sVar.w0 = true;
                    sVar.k0 = null;
                    qe4.b("RoundVideo camera flip visual animation completed: elapsedMs=" + s.e(sVar));
                    sVar.B();
                    return;
                }
                return;
            case 5:
                ((LaunchActivity) obj).E0(i);
                return;
            case 6:
                it8 it8Var = (it8) obj;
                it8Var.y = -1;
                it8Var.w = i;
                it8Var.s = 0.0f;
                it8Var.b0 = null;
                it8Var.e();
                return;
            case 7:
                zx8 zx8Var = (zx8) obj;
                zx8Var.L = null;
                zx8Var.T.h1.delete(i);
                return;
            case 8:
                wa9 wa9Var = (wa9) ((v32) obj).d;
                wa9Var.b.remove(i);
                wa9Var.d = true;
                wa9Var.a.invalidate();
                return;
            case 9:
                ln9 ln9Var = (ln9) obj;
                ln9Var.d0 = i;
                ln9Var.e0 = 0.0f;
                ln9Var.requestLayout();
                ln9Var.invalidate();
                return;
            case 10:
                so9 so9Var = (so9) obj;
                so9Var.g0 = i;
                so9Var.h0 = 0.0f;
                View view = so9Var.b0;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            default:
                ika ikaVar = (ika) obj;
                ikaVar.e.F1.remove(i);
                ikaVar.a.invalidate();
                return;
        }
    }
}
