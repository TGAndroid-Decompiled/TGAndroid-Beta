package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class nq2 extends xkc {
    public static final int b = 0;

    static {
        xkc.h(new xkc());
    }

    @Override
    public final void b(View view, ykc ykcVar, boolean z, jmc jmcVar, pmc pmcVar) {
        int i;
        String p0;
        oq2 oq2Var = (oq2) view;
        mq2 mq2Var = (mq2) ykcVar.H;
        TLRPC.User user = mq2Var.b;
        long j = mq2Var.a;
        boolean z2 = mq2Var.c;
        boolean z3 = !ykcVar.j;
        int i2 = oq2.I;
        TextView textView = oq2Var.d;
        oq2Var.F = (lq2) ykcVar.I;
        oq2Var.G = j;
        oq2Var.H = user.id;
        int i3 = oq2Var.b;
        TLRPC.Chat M0 = pk7.u1(i3).M0(Long.valueOf(-j));
        TLRPC.User Z1 = pk7.u1(i3).Z1(Long.valueOf(j));
        oq2Var.f.setText(qi3.k(znc.t0, j));
        TextView textView2 = oq2Var.h;
        if (Z1 != null) {
            i = 2131751854;
        } else if (bf2.V(M0)) {
            i = 2131751853;
        } else {
            i = 2131751852;
        }
        textView2.setText(bm.Q2(wi6.a0(null, null, i, qi3.t(user)), p0c.Rl, null, new vc((byte) 10), false));
        if (Z1 != null) {
            textView.setVisibility(8);
        } else if (M0 != null && M0.participants_count > 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("* ");
            spannableStringBuilder.setSpan(oq2Var.s, 0, 1, 33);
            long j2 = M0.participants_count;
            if (j2 < 1000000) {
                p0 = wi6.E(j2, ',');
            } else {
                p0 = bm.p0((int) j2, 1000000);
            }
            spannableStringBuilder.append((CharSequence) p0);
            textView.setText(spannableStringBuilder);
            textView.setVisibility(0);
        } else {
            textView.setVisibility(8);
        }
        TextView textView3 = oq2Var.n;
        if (z2) {
            textView3.setVisibility(0);
        } else {
            textView3.setVisibility(8);
        }
        oq2Var.y = z3;
        mf0 mf0Var = oq2Var.c;
        if (Z1 != null) {
            mf0Var.g(Z1, new ad0(0, Z1));
        } else {
            mf0Var.g(M0, new ad0(M0));
        }
        oq2Var.e.g(user, new ad0(0, user));
    }

    @Override
    public final View d(Context context, bi9 bi9Var, int i, k0c k0cVar) {
        oq2 oq2Var = new oq2(i, k0cVar, context);
        oq2Var.setLayoutParams(new oi9(-1, -2));
        oq2Var.setClickable(false);
        return oq2Var;
    }

    @Override
    public final boolean e(ykc ykcVar, ykc ykcVar2) {
        mq2 mq2Var = (mq2) ykcVar.H;
        mq2 mq2Var2 = (mq2) ykcVar2.H;
        if (mq2Var.a == mq2Var2.a && qi3.d(mq2Var.b) == qi3.d(mq2Var2.b)) {
            return true;
        }
        return false;
    }
}
