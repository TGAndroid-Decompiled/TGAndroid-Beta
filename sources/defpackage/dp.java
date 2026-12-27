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
public final class dp extends AnimatorListenerAdapter {
    public final byte a;
    public final int b;
    public final Object c;

    public dp(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 2:
                d01 d01Var = (d01) this.c;
                AnimatorSet animatorSet = d01Var.B0;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    d01Var.B0 = null;
                    d01Var.C0 = (byte) 0;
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
                ((hp) obj).u(i);
                return;
            case 1:
                nz0 nz0Var = (nz0) obj;
                Paint paint = nz0Var.U;
                paint.setColor(i);
                nz0Var.F();
                nz0Var.f.invalidate();
                zx zxVar = nz0Var.c1;
                if (zxVar != null) {
                    if (an.B(paint.getColor()) > 0.721f) {
                        z = false;
                    }
                    zxVar.b(z, false);
                    nz0Var.c1.setBackgroundColor(paint.getColor());
                }
                nz0Var.K();
                return;
            case 2:
                d01 d01Var = (d01) obj;
                AnimatorSet animatorSet = d01Var.B0;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    d01Var.B0 = null;
                    d01Var.C0 = (byte) 0;
                    DialogInterface.OnClickListener onClickListener = d01Var.N;
                    if (onClickListener != null) {
                        onClickListener.onClick(d01Var, i);
                    }
                    an.h3(new lu0(this, (byte) 8));
                }
                e38.e().k(102, 512);
                return;
            case 3:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                b6b b6bVar = chatActivityEnterView.e2;
                chatActivityEnterView.s4 = false;
                chatActivityEnterView.t4 = null;
                j12 j12Var = chatActivityEnterView.Y0;
                if (j12Var != null) {
                    if (chatActivityEnterView.d9 == null) {
                        j12Var.getLayoutParams().height = i;
                    }
                    chatActivityEnterView.Y0.setLayerType(0, null);
                }
                if (b6bVar != null) {
                    b6bVar.requestLayout();
                    b6bVar.setForeground(null);
                    b6bVar.setWillNotDraw(false);
                }
                if (chatActivityEnterView.r3 && chatActivityEnterView.Z0()) {
                    chatActivityEnterView.o2(0, chatActivityEnterView.X2, true, true);
                }
                fy1 fy1Var = chatActivityEnterView.v0;
                if (fy1Var != null) {
                    fy1Var.run();
                    chatActivityEnterView.v0 = null;
                }
                chatActivityEnterView.C4.e();
                return;
            case 4:
                s sVar = (s) obj;
                if (i == sVar.x0) {
                    sVar.v0 = true;
                    sVar.j0 = null;
                    mk4.b("RoundVideo camera flip visual animation completed: elapsedMs=" + s.e(sVar));
                    sVar.B();
                    return;
                }
                return;
            case 5:
                ((LaunchActivity) obj).E0(i);
                return;
            case 6:
                f59 f59Var = (f59) obj;
                f59Var.y = -1;
                f59Var.w = i;
                f59Var.s = 0.0f;
                f59Var.b0 = null;
                f59Var.e();
                return;
            case 7:
                ga9 ga9Var = (ga9) obj;
                ga9Var.L = null;
                ga9Var.T.h1.delete(i);
                return;
            case 8:
                tn9 tn9Var = (tn9) ((w62) obj).d;
                tn9Var.b.remove(i);
                tn9Var.d = true;
                tn9Var.a.invalidate();
                return;
            case 9:
                r0a r0aVar = (r0a) obj;
                r0aVar.d0 = i;
                r0aVar.e0 = 0.0f;
                r0aVar.requestLayout();
                r0aVar.invalidate();
                return;
            case 10:
                z1a z1aVar = (z1a) obj;
                z1aVar.g0 = i;
                z1aVar.h0 = 0.0f;
                View view = z1aVar.b0;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            default:
                uza uzaVar = (uza) obj;
                uzaVar.e.F1.remove(i);
                uzaVar.a.invalidate();
                return;
        }
    }
}
