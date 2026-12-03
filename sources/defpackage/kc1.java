package defpackage;

import android.animation.ObjectAnimator;
import android.text.Editable;
import android.text.TextWatcher;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class kc1 implements TextWatcher {
    public int a;
    public boolean b;
    public final pc1 c;

    public kc1(pc1 pc1Var) {
        this.c = pc1Var;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        String str;
        int i;
        boolean z;
        pc1 pc1Var = this.c;
        hc1 hc1Var = pc1Var.d0;
        un unVar = pc1Var.w;
        pc1Var.x = Character.codePointCount(editable, 0, editable.length());
        int captionLimit = pc1Var.getCaptionLimit();
        int i2 = pc1Var.x;
        if (i2 + 25 > captionLimit) {
            str = String.valueOf(captionLimit - i2);
        } else {
            str = null;
        }
        unVar.a();
        unVar.setText(str);
        if (pc1Var.x >= captionLimit) {
            i = -1280137;
        } else {
            i = -1;
        }
        unVar.setTextColor(i);
        if (pc1Var.x > captionLimit && !xgc.h(pc1Var.V).p() && pc1Var.x < pc1Var.getCaptionPremiumLimit() && pc1Var.x > this.a && (pc1Var.e() || yg7.s1(pc1Var.V).L3())) {
            int i3 = -pc1Var.O;
            pc1Var.O = i3;
            ol.B3(i3, unVar, null);
            vx0.APP_ERROR.a();
        }
        int i4 = pc1Var.x;
        this.a = i4;
        if (i4 > captionLimit) {
            z = true;
        } else {
            z = false;
        }
        if (z != this.b) {
            pc1Var.q(z);
        }
        this.b = z;
        if (!pc1Var.W) {
            ol.r(hc1Var);
            ol.e3(hc1Var, 1500L);
        }
        pc1Var.W = false;
        ol.d3(new ss0(this, (byte) 20));
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        pc1 pc1Var = this.c;
        ObjectAnimator objectAnimator = pc1Var.g0;
        if (objectAnimator != null && objectAnimator.isRunning()) {
            return;
        }
        pc1Var.b0 = pc1Var.f.getEditText().getScrollY();
        pc1Var.a0 = true;
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        pc1 pc1Var = this.c;
        jc1 jc1Var = pc1Var.f;
        if (!jc1Var.getEditText().h) {
            if (pc1Var.N == null) {
                lc1 lc1Var = new lc1(pc1Var, pc1Var.getContext(), pc1Var.y, LaunchActivity.Q(), new w73(), (byte) 0);
                pc1Var.N = lc1Var;
                pc1Var.U = new um0(pc1Var.P, lc1Var, 0, false);
                pc1Var.N.p(new hf9(pc1Var, (byte) 14));
                im0 im0Var = pc1Var.h0;
                if (im0Var != null) {
                    lc1 lc1Var2 = pc1Var.N;
                    gm0 c = im0Var.c(lc1Var2, null, false);
                    c.q(h0e.i(pc1Var.a));
                    lc1Var2.setBackgroundDrawable(c);
                }
                pc1Var.b.addView(pc1Var.N, sye.e(-1, -1, 83));
                pc1Var.w();
            }
            if (pc1Var.N.getAdapter() != null) {
                o57 adapter = pc1Var.N.getAdapter();
                yg7.s1(pc1Var.V).X1(Long.valueOf(pc1Var.y));
                TLRPC.Chat M0 = yg7.s1(pc1Var.V).M0(Long.valueOf(-pc1Var.y));
                adapter.getClass();
                adapter.m0 = M0;
                pc1Var.N.getAdapter().U(charSequence, jc1Var.getEditText().getSelectionStart(), null, false, false);
            }
        }
    }
}
