package defpackage;

import android.os.Build;
import android.view.KeyEvent;
import android.view.View;
import android.view.WindowInsets;
public final class kma implements f45, sz7, m8, g45 {
    public final byte a;
    public final qna b;

    public kma(qna qnaVar, byte b) {
        this.a = b;
        this.b = qnaVar;
    }

    @Override
    public final int h() {
        return vxb.u0(vxb.X5, this.b.H0);
    }

    @Override
    public final void n(KeyEvent keyEvent) {
        o8 o8Var;
        o8 o8Var2;
        byte b = this.a;
        qna qnaVar = this.b;
        switch (b) {
            case 2:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o8Var = qnaVar.A2) != null && o8Var.isShowing()) {
                    qnaVar.A2.d(true);
                    return;
                }
                return;
            default:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o8Var2 = qnaVar.A2) != null && o8Var2.isShowing()) {
                    qnaVar.A2.d(true);
                    return;
                }
                return;
        }
    }

    @Override
    public final void q(int i) {
        qna qnaVar = this.b;
        qt3 qt3Var = qnaVar.F2;
        if (Build.VERSION.SDK_INT >= 31 && qt3Var != null) {
            if (z3e.a(i, 4)) {
                qt3Var.h(qnaVar.V0.e());
            }
            qt3Var.e(qnaVar.K2, qnaVar.b.getWidth(), qnaVar.b.getHeight());
        }
    }

    @Override
    public final edd r1(View view, edd eddVar) {
        WindowInsets g = eddVar.g();
        qna qnaVar = this.b;
        qnaVar.m0(g);
        sw5 f = eddVar.a.f(519);
        if (!qnaVar.x2.equals(f)) {
            qnaVar.x2 = f;
            qnaVar.c.requestLayout();
        }
        return edd.b;
    }
}
