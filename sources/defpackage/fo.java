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
public final class fo extends AnimatorListenerAdapter {
    public final byte a;
    public final int b;
    public final Object c;

    public fo(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 2:
                jz0 jz0Var = (jz0) this.c;
                AnimatorSet animatorSet = jz0Var.B0;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    jz0Var.B0 = null;
                    jz0Var.C0 = (byte) 0;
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
                ((jo) obj).u(i);
                return;
            case 1:
                ty0 ty0Var = (ty0) obj;
                Paint paint = ty0Var.U;
                paint.setColor(i);
                ty0Var.F();
                ty0Var.f.invalidate();
                bx bxVar = ty0Var.c1;
                if (bxVar != null) {
                    if (cm.B(paint.getColor()) > 0.721f) {
                        z = false;
                    }
                    bxVar.b(z, false);
                    ty0Var.c1.setBackgroundColor(paint.getColor());
                }
                ty0Var.K();
                return;
            case 2:
                jz0 jz0Var = (jz0) obj;
                AnimatorSet animatorSet = jz0Var.B0;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    jz0Var.B0 = null;
                    jz0Var.C0 = (byte) 0;
                    DialogInterface.OnClickListener onClickListener = jz0Var.N;
                    if (onClickListener != null) {
                        onClickListener.onClick(jz0Var, i);
                    }
                    cm.f3(new rt0(this, (byte) 6));
                }
                v18.e().k(102, 512);
                return;
            case 3:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                l4b l4bVar = chatActivityEnterView.e2;
                chatActivityEnterView.s4 = false;
                chatActivityEnterView.t4 = null;
                s02 s02Var = chatActivityEnterView.Y0;
                if (s02Var != null) {
                    if (chatActivityEnterView.U8 == null) {
                        s02Var.getLayoutParams().height = i;
                    }
                    chatActivityEnterView.Y0.setLayerType(0, null);
                }
                if (l4bVar != null) {
                    l4bVar.requestLayout();
                    l4bVar.setForeground(null);
                    l4bVar.setWillNotDraw(false);
                }
                if (chatActivityEnterView.r3 && chatActivityEnterView.W0()) {
                    chatActivityEnterView.k2(0, chatActivityEnterView.X2, true, true);
                }
                ox1 ox1Var = chatActivityEnterView.v0;
                if (ox1Var != null) {
                    ox1Var.run();
                    chatActivityEnterView.v0 = null;
                }
                chatActivityEnterView.C4.e();
                return;
            case 4:
                s sVar = (s) obj;
                if (i == sVar.x0) {
                    sVar.v0 = true;
                    sVar.j0 = null;
                    pj4.b("RoundVideo camera flip visual animation completed: elapsedMs=" + s.e(sVar));
                    sVar.A();
                    return;
                }
                return;
            case 5:
                ((LaunchActivity) obj).D0(i);
                return;
            case 6:
                w39 w39Var = (w39) obj;
                w39Var.y = -1;
                w39Var.w = i;
                w39Var.s = 0.0f;
                w39Var.b0 = null;
                w39Var.e();
                return;
            case 7:
                z89 z89Var = (z89) obj;
                z89Var.L = null;
                z89Var.T.h1.delete(i);
                return;
            case 8:
                fm9 fm9Var = (fm9) ((g62) obj).d;
                fm9Var.b.remove(i);
                fm9Var.d = true;
                fm9Var.a.invalidate();
                return;
            case 9:
                hz9 hz9Var = (hz9) obj;
                hz9Var.d0 = i;
                hz9Var.e0 = 0.0f;
                hz9Var.requestLayout();
                hz9Var.invalidate();
                return;
            case 10:
                p0a p0aVar = (p0a) obj;
                p0aVar.g0 = i;
                p0aVar.h0 = 0.0f;
                View view = p0aVar.b0;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            default:
                lya lyaVar = (lya) obj;
                lyaVar.e.D1.remove(i);
                lyaVar.a.invalidate();
                return;
        }
    }
}
