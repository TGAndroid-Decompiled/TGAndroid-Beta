package defpackage;

import android.animation.ObjectAnimator;
import android.text.Editable;
import android.text.TextWatcher;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class ie1 implements TextWatcher {
    public int a;
    public boolean b;
    public final ne1 c;

    public ie1(ne1 ne1Var) {
        this.c = ne1Var;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        String str;
        int i;
        boolean z;
        ne1 ne1Var = this.c;
        fe1 fe1Var = ne1Var.g0;
        ip ipVar = ne1Var.w;
        ne1Var.x = Character.codePointCount(editable, 0, editable.length());
        int captionLimit = ne1Var.getCaptionLimit();
        int i2 = ne1Var.x;
        if (i2 + 25 > captionLimit) {
            str = String.valueOf(captionLimit - i2);
        } else {
            str = null;
        }
        ipVar.a();
        ipVar.setText(str);
        if (ne1Var.x >= captionLimit) {
            i = -1280137;
        } else {
            i = -1;
        }
        ipVar.setTextColor(i);
        if (ne1Var.x > captionLimit && !mfe.h(ne1Var.b0).p() && ne1Var.x < ne1Var.getCaptionPremiumLimit() && ne1Var.x > this.a && (ne1Var.e() || kq7.w1(ne1Var.b0).T3())) {
            int i3 = -ne1Var.R;
            ne1Var.R = i3;
            an.F3(i3, ipVar, null);
            oz0.APP_ERROR.a();
        }
        int i4 = ne1Var.x;
        this.a = i4;
        if (i4 > captionLimit) {
            z = true;
        } else {
            z = false;
        }
        if (z != this.b) {
            ne1Var.q(z);
        }
        this.b = z;
        if (!ne1Var.c0) {
            an.r(fe1Var);
            an.i3(fe1Var, 1500L);
        }
        ne1Var.c0 = false;
        an.h3(new lu0(this, (byte) 22));
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        ne1 ne1Var = this.c;
        ObjectAnimator objectAnimator = ne1Var.j0;
        if (objectAnimator != null && objectAnimator.isRunning()) {
            return;
        }
        ne1Var.e0 = ne1Var.f.getEditText().getScrollY();
        ne1Var.d0 = true;
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        ne1 ne1Var = this.c;
        he1 he1Var = ne1Var.f;
        if (!he1Var.getEditText().h) {
            if (ne1Var.Q == null) {
                je1 je1Var = new je1(ne1Var, ne1Var.getContext(), ne1Var.y, LaunchActivity.R(), new ua3(), (byte) 0);
                ne1Var.Q = je1Var;
                ne1Var.a0 = new to0(ne1Var.S, je1Var, 0, false);
                ne1Var.Q.p(new xv6(ne1Var));
                go0 go0Var = ne1Var.k0;
                if (go0Var != null) {
                    je1 je1Var2 = ne1Var.Q;
                    eo0 c = go0Var.c(je1Var2, null, false);
                    c.q(r1g.i(ne1Var.a));
                    je1Var2.setBackgroundDrawable(c);
                }
                ne1Var.b.addView(ne1Var.Q, tzg.e(-1, -1, 83));
                ne1Var.w();
            }
            if (ne1Var.Q.getAdapter() != null) {
                ue7 adapter = ne1Var.Q.getAdapter();
                kq7.w1(ne1Var.b0).b2(Long.valueOf(ne1Var.y));
                TLRPC.Chat O0 = kq7.w1(ne1Var.b0).O0(Long.valueOf(-ne1Var.y));
                adapter.getClass();
                adapter.p0 = O0;
                ne1Var.Q.getAdapter().U(charSequence, he1Var.getEditText().getSelectionStart(), null, false, false);
            }
        }
    }
}
