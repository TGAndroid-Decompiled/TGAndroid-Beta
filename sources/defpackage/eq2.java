package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class eq2 extends rgc {
    public static final int b = 0;

    static {
        rgc.h(new rgc());
    }

    @Override
    public final void b(View view, sgc sgcVar, boolean z, bic bicVar, gic gicVar) {
        int i;
        String p0;
        fq2 fq2Var = (fq2) view;
        dq2 dq2Var = (dq2) sgcVar.H;
        TLRPC.User user = dq2Var.b;
        long j = dq2Var.a;
        boolean z2 = dq2Var.c;
        boolean z3 = !sgcVar.j;
        int i2 = fq2.I;
        TextView textView = fq2Var.d;
        fq2Var.F = (cq2) sgcVar.I;
        fq2Var.G = j;
        fq2Var.H = user.id;
        int i3 = fq2Var.b;
        TLRPC.Chat M0 = xi7.s1(i3).M0(Long.valueOf(-j));
        TLRPC.User X1 = xi7.s1(i3).X1(Long.valueOf(j));
        fq2Var.f.setText(gi3.k(njc.t0, j));
        TextView textView2 = fq2Var.h;
        if (X1 != null) {
            i = 2131751856;
        } else if (we2.V(M0)) {
            i = 2131751855;
        } else {
            i = 2131751854;
        }
        textView2.setText(bm.P2(kh6.a0(null, null, i, gi3.t(user)), nwb.Xl, null, new vc((byte) 10), false));
        if (X1 != null) {
            textView.setVisibility(8);
        } else if (M0 != null && M0.participants_count > 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("* ");
            spannableStringBuilder.setSpan(fq2Var.s, 0, 1, 33);
            long j2 = M0.participants_count;
            if (j2 < 1000000) {
                p0 = kh6.E(j2, ',');
            } else {
                p0 = bm.p0((int) j2, 1000000);
            }
            spannableStringBuilder.append((CharSequence) p0);
            textView.setText(spannableStringBuilder);
            textView.setVisibility(0);
        } else {
            textView.setVisibility(8);
        }
        TextView textView3 = fq2Var.n;
        if (z2) {
            textView3.setVisibility(0);
        } else {
            textView3.setVisibility(8);
        }
        fq2Var.y = z3;
        lf0 lf0Var = fq2Var.c;
        if (X1 != null) {
            lf0Var.g(X1, new zc0(0, X1));
        } else {
            lf0Var.g(M0, new zc0(M0));
        }
        fq2Var.e.g(user, new zc0(0, user));
    }

    @Override
    public final View d(Context context, hf9 hf9Var, int i, iwb iwbVar) {
        fq2 fq2Var = new fq2(i, iwbVar, context);
        fq2Var.setLayoutParams(new uf9(-1, -2));
        fq2Var.setClickable(false);
        return fq2Var;
    }

    @Override
    public final boolean e(sgc sgcVar, sgc sgcVar2) {
        dq2 dq2Var = (dq2) sgcVar.H;
        dq2 dq2Var2 = (dq2) sgcVar2.H;
        if (dq2Var.a == dq2Var2.a && gi3.d(dq2Var.b) == gi3.d(dq2Var2.b)) {
            return true;
        }
        return false;
    }
}
