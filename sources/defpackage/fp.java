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
                i01 i01Var = (i01) this.c;
                AnimatorSet animatorSet = i01Var.B0;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    i01Var.B0 = null;
                    i01Var.C0 = (byte) 0;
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
                sz0 sz0Var = (sz0) obj;
                Paint paint = sz0Var.U;
                paint.setColor(i);
                sz0Var.F();
                sz0Var.f.invalidate();
                cy cyVar = sz0Var.c1;
                if (cyVar != null) {
                    if (cn.B(paint.getColor()) > 0.721f) {
                        z = false;
                    }
                    cyVar.b(z, false);
                    sz0Var.c1.setBackgroundColor(paint.getColor());
                }
                sz0Var.K();
                return;
            case 2:
                i01 i01Var = (i01) obj;
                AnimatorSet animatorSet = i01Var.B0;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    i01Var.B0 = null;
                    i01Var.C0 = (byte) 0;
                    DialogInterface.OnClickListener onClickListener = i01Var.N;
                    if (onClickListener != null) {
                        onClickListener.onClick(i01Var, i);
                    }
                    cn.g3(new qu0(this, (byte) 8));
                }
                j38.e().k(102, 512);
                return;
            case 3:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                i6b i6bVar = chatActivityEnterView.e2;
                chatActivityEnterView.s4 = false;
                chatActivityEnterView.t4 = null;
                q12 q12Var = chatActivityEnterView.Y0;
                if (q12Var != null) {
                    if (chatActivityEnterView.d9 == null) {
                        q12Var.getLayoutParams().height = i;
                    }
                    chatActivityEnterView.Y0.setLayerType(0, null);
                }
                if (i6bVar != null) {
                    i6bVar.requestLayout();
                    i6bVar.setForeground(null);
                    i6bVar.setWillNotDraw(false);
                }
                if (chatActivityEnterView.r3 && chatActivityEnterView.Z0()) {
                    chatActivityEnterView.o2(0, chatActivityEnterView.X2, true, true);
                }
                my1 my1Var = chatActivityEnterView.v0;
                if (my1Var != null) {
                    my1Var.run();
                    chatActivityEnterView.v0 = null;
                }
                chatActivityEnterView.C4.e();
                return;
            case 4:
                s sVar = (s) obj;
                if (i == sVar.x0) {
                    sVar.v0 = true;
                    sVar.j0 = null;
                    tk4.b("RoundVideo camera flip visual animation completed: elapsedMs=" + s.e(sVar));
                    sVar.A();
                    return;
                }
                return;
            case 5:
                ((LaunchActivity) obj).E0(i);
                return;
            case 6:
                k59 k59Var = (k59) obj;
                k59Var.y = -1;
                k59Var.w = i;
                k59Var.s = 0.0f;
                k59Var.b0 = null;
                k59Var.e();
                return;
            case 7:
                ka9 ka9Var = (ka9) obj;
                ka9Var.L = null;
                ka9Var.T.h1.delete(i);
                return;
            case 8:
                zn9 zn9Var = (zn9) ((d72) obj).d;
                zn9Var.b.remove(i);
                zn9Var.d = true;
                zn9Var.a.invalidate();
                return;
            case 9:
                y0a y0aVar = (y0a) obj;
                y0aVar.d0 = i;
                y0aVar.e0 = 0.0f;
                y0aVar.requestLayout();
                y0aVar.invalidate();
                return;
            case 10:
                g2a g2aVar = (g2a) obj;
                g2aVar.g0 = i;
                g2aVar.h0 = 0.0f;
                View view = g2aVar.b0;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            default:
                c0b c0bVar = (c0b) obj;
                c0bVar.e.F1.remove(i);
                c0bVar.a.invalidate();
                return;
        }
    }
}
