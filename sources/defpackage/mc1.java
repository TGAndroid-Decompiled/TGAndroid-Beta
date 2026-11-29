package defpackage;

import android.animation.ObjectAnimator;
import android.text.Editable;
import android.text.TextWatcher;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class mc1 implements TextWatcher {
    public int a;
    public boolean b;
    public final rc1 c;

    public mc1(rc1 rc1Var) {
        this.c = rc1Var;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        String str;
        int i;
        boolean z;
        rc1 rc1Var = this.c;
        jc1 jc1Var = rc1Var.d0;
        jo joVar = rc1Var.w;
        rc1Var.x = Character.codePointCount(editable, 0, editable.length());
        int captionLimit = rc1Var.getCaptionLimit();
        int i2 = rc1Var.x;
        if (i2 + 25 > captionLimit) {
            str = String.valueOf(captionLimit - i2);
        } else {
            str = null;
        }
        joVar.a();
        joVar.setText(str);
        if (rc1Var.x >= captionLimit) {
            i = -1280137;
        } else {
            i = -1;
        }
        joVar.setTextColor(i);
        if (rc1Var.x > captionLimit && !aec.h(rc1Var.V).p() && rc1Var.x < rc1Var.getCaptionPremiumLimit() && rc1Var.x > this.a && (rc1Var.e() || ye7.t1(rc1Var.V).N3())) {
            int i3 = -rc1Var.O;
            rc1Var.O = i3;
            hm.A3(i3, joVar, null);
            xx0.APP_ERROR.a();
        }
        int i4 = rc1Var.x;
        this.a = i4;
        if (i4 > captionLimit) {
            z = true;
        } else {
            z = false;
        }
        if (z != this.b) {
            rc1Var.q(z);
        }
        this.b = z;
        if (!rc1Var.W) {
            hm.r(jc1Var);
            hm.d3(jc1Var, 1500L);
        }
        rc1Var.W = false;
        hm.c3(new vs0(this, (byte) 20));
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        rc1 rc1Var = this.c;
        ObjectAnimator objectAnimator = rc1Var.g0;
        if (objectAnimator != null && objectAnimator.isRunning()) {
            return;
        }
        rc1Var.b0 = rc1Var.f.getEditText().getScrollY();
        rc1Var.a0 = true;
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        rc1 rc1Var = this.c;
        lc1 lc1Var = rc1Var.f;
        if (!lc1Var.getEditText().h) {
            if (rc1Var.N == null) {
                nc1 nc1Var = new nc1(rc1Var, rc1Var.getContext(), rc1Var.y, LaunchActivity.Q(), new f73(), (byte) 0);
                rc1Var.N = nc1Var;
                rc1Var.U = new xm0(rc1Var.P, nc1Var, 0, false);
                rc1Var.N.p(new rk6(rc1Var, (byte) 13));
                lm0 lm0Var = rc1Var.h0;
                if (lm0Var != null) {
                    nc1 nc1Var2 = rc1Var.N;
                    jm0 c = lm0Var.c(nc1Var2, null, false);
                    c.q(swd.i(rc1Var.a));
                    nc1Var2.setBackgroundDrawable(c);
                }
                rc1Var.b.addView(rc1Var.N, dve.e(-1, -1, 83));
                rc1Var.w();
            }
            if (rc1Var.N.getAdapter() != null) {
                p37 adapter = rc1Var.N.getAdapter();
                ye7.t1(rc1Var.V).Y1(Long.valueOf(rc1Var.y));
                TLRPC.Chat N0 = ye7.t1(rc1Var.V).N0(Long.valueOf(-rc1Var.y));
                adapter.getClass();
                adapter.m0 = N0;
                rc1Var.N.getAdapter().U(charSequence, lc1Var.getEditText().getSelectionStart(), null, false, false);
            }
        }
    }
}
