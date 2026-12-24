package defpackage;

import android.animation.ObjectAnimator;
import android.text.Editable;
import android.text.TextWatcher;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class vc1 implements TextWatcher {
    public int a;
    public boolean b;
    public final ad1 c;

    public vc1(ad1 ad1Var) {
        this.c = ad1Var;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        String str;
        int i;
        boolean z;
        ad1 ad1Var = this.c;
        sc1 sc1Var = ad1Var.d0;
        jo joVar = ad1Var.w;
        ad1Var.x = Character.codePointCount(editable, 0, editable.length());
        int captionLimit = ad1Var.getCaptionLimit();
        int i2 = ad1Var.x;
        if (i2 + 25 > captionLimit) {
            str = String.valueOf(captionLimit - i2);
        } else {
            str = null;
        }
        joVar.a();
        joVar.setText(str);
        if (ad1Var.x >= captionLimit) {
            i = -1280137;
        } else {
            i = -1;
        }
        joVar.setTextColor(i);
        if (ad1Var.x > captionLimit && !znc.h(ad1Var.V).p() && ad1Var.x < ad1Var.getCaptionPremiumLimit() && ad1Var.x > this.a && (ad1Var.e() || pk7.u1(ad1Var.V).P3())) {
            int i3 = -ad1Var.O;
            ad1Var.O = i3;
            bm.E3(i3, joVar, null);
            cy0.APP_ERROR.a();
        }
        int i4 = ad1Var.x;
        this.a = i4;
        if (i4 > captionLimit) {
            z = true;
        } else {
            z = false;
        }
        if (z != this.b) {
            ad1Var.q(z);
        }
        this.b = z;
        if (!ad1Var.W) {
            bm.r(sc1Var);
            bm.h3(sc1Var, 1500L);
        }
        ad1Var.W = false;
        bm.g3(new ys0(this, (byte) 21));
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        ad1 ad1Var = this.c;
        ObjectAnimator objectAnimator = ad1Var.g0;
        if (objectAnimator != null && objectAnimator.isRunning()) {
            return;
        }
        ad1Var.b0 = ad1Var.f.getEditText().getScrollY();
        ad1Var.a0 = true;
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        ad1 ad1Var = this.c;
        uc1 uc1Var = ad1Var.f;
        if (!uc1Var.getEditText().h) {
            if (ad1Var.N == null) {
                wc1 wc1Var = new wc1(ad1Var, ad1Var.getContext(), ad1Var.y, LaunchActivity.R(), new n83(), (byte) 0);
                ad1Var.N = wc1Var;
                ad1Var.U = new en0(ad1Var.P, wc1Var, 0, false);
                ad1Var.N.p(new cq6(ad1Var, (byte) 11));
                sm0 sm0Var = ad1Var.h0;
                if (sm0Var != null) {
                    wc1 wc1Var2 = ad1Var.N;
                    qm0 c = sm0Var.c(wc1Var2, null, false);
                    c.q(v7e.i(ad1Var.a));
                    wc1Var2.setBackgroundDrawable(c);
                }
                ad1Var.b.addView(ad1Var.N, n6f.e(-1, -1, 83));
                ad1Var.w();
            }
            if (ad1Var.N.getAdapter() != null) {
                b97 adapter = ad1Var.N.getAdapter();
                pk7.u1(ad1Var.V).Z1(Long.valueOf(ad1Var.y));
                TLRPC.Chat M0 = pk7.u1(ad1Var.V).M0(Long.valueOf(-ad1Var.y));
                adapter.getClass();
                adapter.m0 = M0;
                ad1Var.N.getAdapter().U(charSequence, uc1Var.getEditText().getSelectionStart(), null, false, false);
            }
        }
    }
}
