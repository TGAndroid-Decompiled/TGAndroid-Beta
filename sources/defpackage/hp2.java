package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class hp2 extends bdc {
    public static final int b = 0;

    static {
        bdc.h(new bdc());
    }

    @Override
    public final void b(View view, cdc cdcVar, boolean z, lec lecVar, qec qecVar) {
        int i;
        String p0;
        ip2 ip2Var = (ip2) view;
        gp2 gp2Var = (gp2) cdcVar.H;
        TLRPC.User user = gp2Var.b;
        long j = gp2Var.a;
        boolean z2 = gp2Var.c;
        boolean z3 = !cdcVar.j;
        int i2 = ip2.I;
        TextView textView = ip2Var.d;
        ip2Var.F = (fp2) cdcVar.I;
        ip2Var.G = j;
        ip2Var.H = user.id;
        int i3 = ip2Var.b;
        TLRPC.Chat M0 = fg7.s1(i3).M0(Long.valueOf(-j));
        TLRPC.User X1 = fg7.s1(i3).X1(Long.valueOf(j));
        ip2Var.f.setText(bh3.k(yfc.t0, j));
        TextView textView2 = ip2Var.h;
        if (X1 != null) {
            i = 2131751855;
        } else if (ae2.V(M0)) {
            i = 2131751854;
        } else {
            i = 2131751853;
        }
        textView2.setText(gl.N2(ue6.a0(null, null, i, bh3.t(user)), zsb.Zl, null, new jc((byte) 10), false));
        if (X1 != null) {
            textView.setVisibility(8);
        } else if (M0 != null && M0.participants_count > 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("* ");
            spannableStringBuilder.setSpan(ip2Var.s, 0, 1, 33);
            long j2 = M0.participants_count;
            if (j2 < 1000000) {
                p0 = ue6.E(j2, ',');
            } else {
                p0 = gl.p0((int) j2, 1000000);
            }
            spannableStringBuilder.append((CharSequence) p0);
            textView.setText(spannableStringBuilder);
            textView.setVisibility(0);
        } else {
            textView.setVisibility(8);
        }
        TextView textView3 = ip2Var.n;
        if (z2) {
            textView3.setVisibility(0);
        } else {
            textView3.setVisibility(8);
        }
        ip2Var.y = z3;
        ne0 ne0Var = ip2Var.c;
        if (X1 != null) {
            ne0Var.g(X1, new bc0(0, X1));
        } else {
            ne0Var.g(M0, new bc0(M0));
        }
        ip2Var.e.g(user, new bc0(0, user));
    }

    @Override
    public final View d(Context context, qb9 qb9Var, int i, vsb vsbVar) {
        ip2 ip2Var = new ip2(i, vsbVar, context);
        ip2Var.setLayoutParams(new hc9(-1, -2));
        ip2Var.setClickable(false);
        return ip2Var;
    }

    @Override
    public final boolean e(cdc cdcVar, cdc cdcVar2) {
        gp2 gp2Var = (gp2) cdcVar.H;
        gp2 gp2Var2 = (gp2) cdcVar2.H;
        if (gp2Var.a == gp2Var2.a && bh3.d(gp2Var.b) == bh3.d(gp2Var2.b)) {
            return true;
        }
        return false;
    }
}
