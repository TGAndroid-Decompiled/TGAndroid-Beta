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
public final class fp extends AnimatorListenerAdapter {
    public final byte a;
    public final int b;
    public final Object c;

    public fp(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 2:
                h01 h01Var = (h01) this.c;
                AnimatorSet animatorSet = h01Var.B0;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    h01Var.B0 = null;
                    h01Var.C0 = (byte) 0;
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
                ((jp) obj).u(i);
                return;
            case 1:
                rz0 rz0Var = (rz0) obj;
                Paint paint = rz0Var.U;
                paint.setColor(i);
                rz0Var.F();
                rz0Var.f.invalidate();
                cy cyVar = rz0Var.c1;
                if (cyVar != null) {
                    if (cn.B(paint.getColor()) > 0.721f) {
                        z = false;
                    }
                    cyVar.b(z, false);
                    rz0Var.c1.setBackgroundColor(paint.getColor());
                }
                rz0Var.K();
                return;
            case 2:
                h01 h01Var = (h01) obj;
                AnimatorSet animatorSet = h01Var.B0;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    h01Var.B0 = null;
                    h01Var.C0 = (byte) 0;
                    DialogInterface.OnClickListener onClickListener = h01Var.N;
                    if (onClickListener != null) {
                        onClickListener.onClick(h01Var, i);
                    }
                    cn.g3(new pu0(this, (byte) 8));
                }
                v28.e().k(102, 512);
                return;
            case 3:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                j5b j5bVar = chatActivityEnterView.e2;
                chatActivityEnterView.s4 = false;
                chatActivityEnterView.t4 = null;
                o12 o12Var = chatActivityEnterView.Y0;
                if (o12Var != null) {
                    if (chatActivityEnterView.d9 == null) {
                        o12Var.getLayoutParams().height = i;
                    }
                    chatActivityEnterView.Y0.setLayerType(0, null);
                }
                if (j5bVar != null) {
                    j5bVar.requestLayout();
                    j5bVar.setForeground(null);
                    j5bVar.setWillNotDraw(false);
                }
                if (chatActivityEnterView.r3 && chatActivityEnterView.Z0()) {
                    chatActivityEnterView.o2(0, chatActivityEnterView.X2, true, true);
                }
                ky1 ky1Var = chatActivityEnterView.v0;
                if (ky1Var != null) {
                    ky1Var.run();
                    chatActivityEnterView.v0 = null;
                }
                chatActivityEnterView.C4.e();
                return;
            case 4:
                s sVar = (s) obj;
                if (i == sVar.x0) {
                    sVar.v0 = true;
                    sVar.j0 = null;
                    rk4.b("RoundVideo camera flip visual animation completed: elapsedMs=" + s.e(sVar));
                    sVar.B();
                    return;
                }
                return;
            case 5:
                ((LaunchActivity) obj).E0(i);
                return;
            case 6:
                l49 l49Var = (l49) obj;
                l49Var.y = -1;
                l49Var.w = i;
                l49Var.s = 0.0f;
                l49Var.b0 = null;
                l49Var.e();
                return;
            case 7:
                l99 l99Var = (l99) obj;
                l99Var.L = null;
                l99Var.T.h1.delete(i);
                return;
            case 8:
                zm9 zm9Var = (zm9) ((b72) obj).d;
                zm9Var.b.remove(i);
                zm9Var.d = true;
                zm9Var.a.invalidate();
                return;
            case 9:
                xz9 xz9Var = (xz9) obj;
                xz9Var.d0 = i;
                xz9Var.e0 = 0.0f;
                xz9Var.requestLayout();
                xz9Var.invalidate();
                return;
            case 10:
                f1a f1aVar = (f1a) obj;
                f1aVar.g0 = i;
                f1aVar.h0 = 0.0f;
                View view = f1aVar.b0;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            default:
                cza czaVar = (cza) obj;
                czaVar.e.F1.remove(i);
                czaVar.a.invalidate();
                return;
        }
    }
}
