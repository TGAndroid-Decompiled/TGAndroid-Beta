package defpackage;

import android.animation.ObjectAnimator;
import android.text.Editable;
import android.text.TextWatcher;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class qc1 implements TextWatcher {
    public int a;
    public boolean b;
    public final vc1 c;

    public qc1(vc1 vc1Var) {
        this.c = vc1Var;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        String str;
        int i;
        boolean z;
        vc1 vc1Var = this.c;
        nc1 nc1Var = vc1Var.d0;
        ao aoVar = vc1Var.w;
        vc1Var.x = Character.codePointCount(editable, 0, editable.length());
        int captionLimit = vc1Var.getCaptionLimit();
        int i2 = vc1Var.x;
        if (i2 + 25 > captionLimit) {
            str = String.valueOf(captionLimit - i2);
        } else {
            str = null;
        }
        aoVar.a();
        aoVar.setText(str);
        if (vc1Var.x >= captionLimit) {
            i = -1280137;
        } else {
            i = -1;
        }
        aoVar.setTextColor(i);
        if (vc1Var.x > captionLimit && !uic.h(vc1Var.V).p() && vc1Var.x < vc1Var.getCaptionPremiumLimit() && vc1Var.x > this.a && (vc1Var.e() || qh7.s1(vc1Var.V).N3())) {
            int i3 = -vc1Var.O;
            vc1Var.O = i3;
            ul.C3(i3, aoVar, null);
            by0.APP_ERROR.a();
        }
        int i4 = vc1Var.x;
        this.a = i4;
        if (i4 > captionLimit) {
            z = true;
        } else {
            z = false;
        }
        if (z != this.b) {
            vc1Var.q(z);
        }
        this.b = z;
        if (!vc1Var.W) {
            ul.r(nc1Var);
            ul.f3(nc1Var, 1500L);
        }
        vc1Var.W = false;
        ul.e3(new ys0(this, (byte) 20));
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        vc1 vc1Var = this.c;
        ObjectAnimator objectAnimator = vc1Var.g0;
        if (objectAnimator != null && objectAnimator.isRunning()) {
            return;
        }
        vc1Var.b0 = vc1Var.f.getEditText().getScrollY();
        vc1Var.a0 = true;
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        vc1 vc1Var = this.c;
        pc1 pc1Var = vc1Var.f;
        if (!pc1Var.getEditText().h) {
            if (vc1Var.N == null) {
                rc1 rc1Var = new rc1(vc1Var, vc1Var.getContext(), vc1Var.y, LaunchActivity.Q(), new b83(), (byte) 0);
                vc1Var.N = rc1Var;
                vc1Var.U = new an0(vc1Var.P, rc1Var, 0, false);
                vc1Var.N.p(new v35(vc1Var, (byte) 12));
                nm0 nm0Var = vc1Var.h0;
                if (nm0Var != null) {
                    rc1 rc1Var2 = vc1Var.N;
                    lm0 c = nm0Var.c(rc1Var2, null, false);
                    c.q(c2e.i(vc1Var.a));
                    rc1Var2.setBackgroundDrawable(c);
                }
                vc1Var.b.addView(vc1Var.N, n0f.e(-1, -1, 83));
                vc1Var.w();
            }
            if (vc1Var.N.getAdapter() != null) {
                g67 adapter = vc1Var.N.getAdapter();
                qh7.s1(vc1Var.V).X1(Long.valueOf(vc1Var.y));
                TLRPC.Chat M0 = qh7.s1(vc1Var.V).M0(Long.valueOf(-vc1Var.y));
                adapter.getClass();
                adapter.m0 = M0;
                vc1Var.N.getAdapter().U(charSequence, pc1Var.getEditText().getSelectionStart(), null, false, false);
            }
        }
    }
}
