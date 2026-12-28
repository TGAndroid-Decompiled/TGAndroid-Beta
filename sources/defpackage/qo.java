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
public final class qo extends AnimatorListenerAdapter {
    public final byte a;
    public final int b;
    public final Object c;

    public qo(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 2:
                dz0 dz0Var = (dz0) this.c;
                AnimatorSet animatorSet = dz0Var.B0;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    dz0Var.B0 = null;
                    dz0Var.C0 = (byte) 0;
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
                ((uo) obj).u(i);
                return;
            case 1:
                ny0 ny0Var = (ny0) obj;
                Paint paint = ny0Var.U;
                paint.setColor(i);
                ny0Var.F();
                ny0Var.f.invalidate();
                lx lxVar = ny0Var.c1;
                if (lxVar != null) {
                    if (nm.B(paint.getColor()) > 0.721f) {
                        z = false;
                    }
                    lxVar.b(z, false);
                    ny0Var.c1.setBackgroundColor(paint.getColor());
                }
                ny0Var.K();
                return;
            case 2:
                dz0 dz0Var = (dz0) obj;
                AnimatorSet animatorSet = dz0Var.B0;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    dz0Var.B0 = null;
                    dz0Var.C0 = (byte) 0;
                    DialogInterface.OnClickListener onClickListener = dz0Var.N;
                    if (onClickListener != null) {
                        onClickListener.onClick(dz0Var, i);
                    }
                    nm.h3(new nt0(this, (byte) 8));
                }
                yv7.e().k(102, 512);
                return;
            case 3:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                zua zuaVar = chatActivityEnterView.e2;
                chatActivityEnterView.s4 = false;
                chatActivityEnterView.t4 = null;
                oz1 oz1Var = chatActivityEnterView.Y0;
                if (oz1Var != null) {
                    if (chatActivityEnterView.d9 == null) {
                        oz1Var.getLayoutParams().height = i;
                    }
                    chatActivityEnterView.Y0.setLayerType(0, null);
                }
                if (zuaVar != null) {
                    zuaVar.requestLayout();
                    zuaVar.setForeground(null);
                    zuaVar.setWillNotDraw(false);
                }
                if (chatActivityEnterView.r3 && chatActivityEnterView.Z0()) {
                    chatActivityEnterView.o2(0, chatActivityEnterView.X2, true, true);
                }
                lw1 lw1Var = chatActivityEnterView.v0;
                if (lw1Var != null) {
                    lw1Var.run();
                    chatActivityEnterView.v0 = null;
                }
                chatActivityEnterView.C4.e();
                return;
            case 4:
                s sVar = (s) obj;
                if (i == sVar.x0) {
                    sVar.v0 = true;
                    sVar.j0 = null;
                    tg4.b("RoundVideo camera flip visual animation completed: elapsedMs=" + s.e(sVar));
                    sVar.B();
                    return;
                }
                return;
            case 5:
                ((LaunchActivity) obj).E0(i);
                return;
            case 6:
                rw8 rw8Var = (rw8) obj;
                rw8Var.y = -1;
                rw8Var.w = i;
                rw8Var.s = 0.0f;
                rw8Var.b0 = null;
                rw8Var.e();
                return;
            case 7:
                m19 m19Var = (m19) obj;
                m19Var.L = null;
                m19Var.T.h1.delete(i);
                return;
            case 8:
                pe9 pe9Var = (pe9) ((y42) obj).d;
                pe9Var.b.remove(i);
                pe9Var.d = true;
                pe9Var.a.invalidate();
                return;
            case 9:
                jr9 jr9Var = (jr9) obj;
                jr9Var.d0 = i;
                jr9Var.e0 = 0.0f;
                jr9Var.requestLayout();
                jr9Var.invalidate();
                return;
            case 10:
                ss9 ss9Var = (ss9) obj;
                ss9Var.g0 = i;
                ss9Var.h0 = 0.0f;
                View view = ss9Var.b0;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            default:
                dpa dpaVar = (dpa) obj;
                dpaVar.e.F1.remove(i);
                dpaVar.a.invalidate();
                return;
        }
    }
}
