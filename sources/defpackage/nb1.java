package defpackage;

import android.animation.ObjectAnimator;
import android.text.Editable;
import android.text.TextWatcher;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class nb1 implements TextWatcher {
    public int a;
    public boolean b;
    public final sb1 c;

    public nb1(sb1 sb1Var) {
        this.c = sb1Var;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        String str;
        int i;
        boolean z;
        sb1 sb1Var = this.c;
        jb1 jb1Var = sb1Var.d0;
        hn hnVar = sb1Var.w;
        sb1Var.x = Character.codePointCount(editable, 0, editable.length());
        int captionLimit = sb1Var.getCaptionLimit();
        int i2 = sb1Var.x;
        if (i2 + 25 > captionLimit) {
            str = String.valueOf(captionLimit - i2);
        } else {
            str = null;
        }
        hnVar.a();
        hnVar.setText(str);
        if (sb1Var.x >= captionLimit) {
            i = -1280137;
        } else {
            i = -1;
        }
        hnVar.setTextColor(i);
        if (sb1Var.x > captionLimit && !pdc.h(sb1Var.V).p() && sb1Var.x < sb1Var.getCaptionPremiumLimit() && sb1Var.x > this.a && (sb1Var.e() || ce7.s1(sb1Var.V).M3())) {
            int i3 = -sb1Var.O;
            sb1Var.O = i3;
            gl.B3(i3, hnVar, null);
            yw0.APP_ERROR.a();
        }
        int i4 = sb1Var.x;
        this.a = i4;
        if (i4 > captionLimit) {
            z = true;
        } else {
            z = false;
        }
        if (z != this.b) {
            sb1Var.q(z);
        }
        this.b = z;
        if (!sb1Var.W) {
            gl.r(jb1Var);
            gl.e3(jb1Var, 1500L);
        }
        sb1Var.W = false;
        gl.d3(new fv0(this, (byte) 18));
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        sb1 sb1Var = this.c;
        ObjectAnimator objectAnimator = sb1Var.g0;
        if (objectAnimator != null && objectAnimator.isRunning()) {
            return;
        }
        sb1Var.b0 = sb1Var.f.getEditText().getScrollY();
        sb1Var.a0 = true;
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        sb1 sb1Var = this.c;
        mb1 mb1Var = sb1Var.f;
        if (!mb1Var.getEditText().h) {
            if (sb1Var.N == null) {
                ob1 ob1Var = new ob1(sb1Var, sb1Var.getContext(), sb1Var.y, LaunchActivity.Q(), new g63(), (byte) 0);
                sb1Var.N = ob1Var;
                sb1Var.U = new xl0(sb1Var.P, ob1Var, 0, false);
                sb1Var.N.p(new wj6(sb1Var, (byte) 14));
                ll0 ll0Var = sb1Var.h0;
                if (ll0Var != null) {
                    ob1 ob1Var2 = sb1Var.N;
                    jl0 c = ll0Var.c(ob1Var2, null, false);
                    c.q(awd.i(sb1Var.a));
                    ob1Var2.setBackgroundDrawable(c);
                }
                sb1Var.b.addView(sb1Var.N, que.e(-1, -1, 83));
                sb1Var.w();
            }
            if (sb1Var.N.getAdapter() != null) {
                v27 adapter = sb1Var.N.getAdapter();
                ce7.s1(sb1Var.V).X1(Long.valueOf(sb1Var.y));
                TLRPC.Chat M0 = ce7.s1(sb1Var.V).M0(Long.valueOf(-sb1Var.y));
                adapter.getClass();
                adapter.m0 = M0;
                sb1Var.N.getAdapter().U(charSequence, mb1Var.getEditText().getSelectionStart(), null, false, false);
            }
        }
    }
}
