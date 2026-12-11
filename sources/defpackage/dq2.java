package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class dq2 extends fgc {
    public static final int b = 0;

    static {
        fgc.h(new fgc());
    }

    @Override
    public final void b(View view, ggc ggcVar, boolean z, rhc rhcVar, whc whcVar) {
        int i;
        String p0;
        eq2 eq2Var = (eq2) view;
        cq2 cq2Var = (cq2) ggcVar.H;
        TLRPC.User user = cq2Var.b;
        long j = cq2Var.a;
        boolean z2 = cq2Var.c;
        boolean z3 = !ggcVar.j;
        int i2 = eq2.I;
        TextView textView = eq2Var.d;
        eq2Var.F = (bq2) ggcVar.I;
        eq2Var.G = j;
        eq2Var.H = user.id;
        int i3 = eq2Var.b;
        TLRPC.Chat M0 = li7.s1(i3).M0(Long.valueOf(-j));
        TLRPC.User X1 = li7.s1(i3).X1(Long.valueOf(j));
        eq2Var.f.setText(fi3.k(djc.t0, j));
        TextView textView2 = eq2Var.h;
        if (X1 != null) {
            i = 2131751857;
        } else if (ve2.V(M0)) {
            i = 2131751856;
        } else {
            i = 2131751855;
        }
        textView2.setText(am.P2(jh6.a0(null, null, i, fi3.t(user)), jwb.Xl, null, new uc((byte) 10), false));
        if (X1 != null) {
            textView.setVisibility(8);
        } else if (M0 != null && M0.participants_count > 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("* ");
            spannableStringBuilder.setSpan(eq2Var.s, 0, 1, 33);
            long j2 = M0.participants_count;
            if (j2 < 1000000) {
                p0 = jh6.E(j2, ',');
            } else {
                p0 = am.p0((int) j2, 1000000);
            }
            spannableStringBuilder.append((CharSequence) p0);
            textView.setText(spannableStringBuilder);
            textView.setVisibility(0);
        } else {
            textView.setVisibility(8);
        }
        TextView textView3 = eq2Var.n;
        if (z2) {
            textView3.setVisibility(0);
        } else {
            textView3.setVisibility(8);
        }
        eq2Var.y = z3;
        lf0 lf0Var = eq2Var.c;
        if (X1 != null) {
            lf0Var.g(X1, new zc0(0, X1));
        } else {
            lf0Var.g(M0, new zc0(M0));
        }
        eq2Var.e.g(user, new zc0(0, user));
    }

    @Override
    public final View d(Context context, ye9 ye9Var, int i, ewb ewbVar) {
        eq2 eq2Var = new eq2(i, ewbVar, context);
        eq2Var.setLayoutParams(new lf9(-1, -2));
        eq2Var.setClickable(false);
        return eq2Var;
    }

    @Override
    public final boolean e(ggc ggcVar, ggc ggcVar2) {
        cq2 cq2Var = (cq2) ggcVar.H;
        cq2 cq2Var2 = (cq2) ggcVar2.H;
        if (cq2Var.a == cq2Var2.a && fi3.d(cq2Var.b) == fi3.d(cq2Var2.b)) {
            return true;
        }
        return false;
    }
}
