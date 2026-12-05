package defpackage;

import android.animation.ObjectAnimator;
import android.text.Editable;
import android.text.TextWatcher;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class lc1 implements TextWatcher {
    public int a;
    public boolean b;
    public final qc1 c;

    public lc1(qc1 qc1Var) {
        this.c = qc1Var;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        String str;
        int i;
        boolean z;
        qc1 qc1Var = this.c;
        ic1 ic1Var = qc1Var.d0;
        vn vnVar = qc1Var.w;
        qc1Var.x = Character.codePointCount(editable, 0, editable.length());
        int captionLimit = qc1Var.getCaptionLimit();
        int i2 = qc1Var.x;
        if (i2 + 25 > captionLimit) {
            str = String.valueOf(captionLimit - i2);
        } else {
            str = null;
        }
        vnVar.a();
        vnVar.setText(str);
        if (qc1Var.x >= captionLimit) {
            i = -1280137;
        } else {
            i = -1;
        }
        vnVar.setTextColor(i);
        if (qc1Var.x > captionLimit && !nic.h(qc1Var.V).p() && qc1Var.x < qc1Var.getCaptionPremiumLimit() && qc1Var.x > this.a && (qc1Var.e() || kh7.s1(qc1Var.V).N3())) {
            int i3 = -qc1Var.O;
            qc1Var.O = i3;
            pl.C3(i3, vnVar, null);
            wx0.APP_ERROR.a();
        }
        int i4 = qc1Var.x;
        this.a = i4;
        if (i4 > captionLimit) {
            z = true;
        } else {
            z = false;
        }
        if (z != this.b) {
            qc1Var.q(z);
        }
        this.b = z;
        if (!qc1Var.W) {
            pl.r(ic1Var);
            pl.f3(ic1Var, 1500L);
        }
        qc1Var.W = false;
        pl.e3(new ts0(this, (byte) 20));
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        qc1 qc1Var = this.c;
        ObjectAnimator objectAnimator = qc1Var.g0;
        if (objectAnimator != null && objectAnimator.isRunning()) {
            return;
        }
        qc1Var.b0 = qc1Var.f.getEditText().getScrollY();
        qc1Var.a0 = true;
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        qc1 qc1Var = this.c;
        kc1 kc1Var = qc1Var.f;
        if (!kc1Var.getEditText().h) {
            if (qc1Var.N == null) {
                mc1 mc1Var = new mc1(qc1Var, qc1Var.getContext(), qc1Var.y, LaunchActivity.Q(), new w73(), (byte) 0);
                qc1Var.N = mc1Var;
                qc1Var.U = new vm0(qc1Var.P, mc1Var, 0, false);
                qc1Var.N.p(new ng9(qc1Var, (byte) 15));
                jm0 jm0Var = qc1Var.h0;
                if (jm0Var != null) {
                    mc1 mc1Var2 = qc1Var.N;
                    hm0 c = jm0Var.c(mc1Var2, null, false);
                    c.q(x1e.i(qc1Var.a));
                    mc1Var2.setBackgroundDrawable(c);
                }
                qc1Var.b.addView(qc1Var.N, j0f.e(-1, -1, 83));
                qc1Var.w();
            }
            if (qc1Var.N.getAdapter() != null) {
                a67 adapter = qc1Var.N.getAdapter();
                kh7.s1(qc1Var.V).X1(Long.valueOf(qc1Var.y));
                TLRPC.Chat M0 = kh7.s1(qc1Var.V).M0(Long.valueOf(-qc1Var.y));
                adapter.getClass();
                adapter.m0 = M0;
                qc1Var.N.getAdapter().U(charSequence, kc1Var.getEditText().getSelectionStart(), null, false, false);
            }
        }
    }
}
