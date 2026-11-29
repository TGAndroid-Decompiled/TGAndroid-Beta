package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class kp2 extends dbc {
    public static final int b = 0;

    static {
        dbc.h(new dbc());
    }

    @Override
    public final void b(View view, ebc ebcVar, boolean z, ncc nccVar, scc sccVar) {
        int i;
        String o0;
        lp2 lp2Var = (lp2) view;
        jp2 jp2Var = (jp2) ebcVar.H;
        TLRPC.User user = jp2Var.b;
        long j = jp2Var.a;
        boolean z2 = jp2Var.c;
        boolean z3 = !ebcVar.j;
        int i2 = lp2.I;
        TextView textView = lp2Var.d;
        lp2Var.F = (ip2) ebcVar.I;
        lp2Var.G = j;
        lp2Var.H = user.id;
        int i3 = lp2Var.b;
        TLRPC.Chat N0 = ye7.t1(i3).N0(Long.valueOf(-j));
        TLRPC.User Y1 = ye7.t1(i3).Y1(Long.valueOf(j));
        lp2Var.f.setText(fh3.k(aec.t0, j));
        TextView textView2 = lp2Var.h;
        if (Y1 != null) {
            i = 2131751831;
        } else if (de2.V(N0)) {
            i = 2131751830;
        } else {
            i = 2131751829;
        }
        textView2.setText(hm.M2(nd6.a0(null, null, i, fh3.t(user)), brb.Zl, null, new kd((byte) 10), false));
        if (Y1 != null) {
            textView.setVisibility(8);
        } else if (N0 != null && N0.participants_count > 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("* ");
            spannableStringBuilder.setSpan(lp2Var.s, 0, 1, 33);
            long j2 = N0.participants_count;
            if (j2 < 1000000) {
                o0 = nd6.E(j2, ',');
            } else {
                o0 = hm.o0((int) j2, 1000000);
            }
            spannableStringBuilder.append((CharSequence) o0);
            textView.setText(spannableStringBuilder);
            textView.setVisibility(0);
        } else {
            textView.setVisibility(8);
        }
        TextView textView3 = lp2Var.n;
        if (z2) {
            textView3.setVisibility(0);
        } else {
            textView3.setVisibility(8);
        }
        lp2Var.y = z3;
        df0 df0Var = lp2Var.c;
        if (Y1 != null) {
            df0Var.g(Y1, new rc0(0, Y1));
        } else {
            df0Var.g(N0, new rc0(N0));
        }
        lp2Var.e.g(user, new rc0(0, user));
    }

    @Override
    public final View d(Context context, u99 u99Var, int i, wqb wqbVar) {
        lp2 lp2Var = new lp2(i, wqbVar, context);
        lp2Var.setLayoutParams(new ja9(-1, -2));
        lp2Var.setClickable(false);
        return lp2Var;
    }

    @Override
    public final boolean e(ebc ebcVar, ebc ebcVar2) {
        jp2 jp2Var = (jp2) ebcVar.H;
        jp2 jp2Var2 = (jp2) ebcVar2.H;
        if (jp2Var.a == jp2Var2.a && fh3.d(jp2Var.b) == fh3.d(jp2Var2.b)) {
            return true;
        }
        return false;
    }
}
