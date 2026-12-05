package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class vp2 extends qfc {
    public static final int b = 0;

    static {
        qfc.h(new qfc());
    }

    @Override
    public final void b(View view, rfc rfcVar, boolean z, ahc ahcVar, fhc fhcVar) {
        int i;
        String p0;
        wp2 wp2Var = (wp2) view;
        up2 up2Var = (up2) rfcVar.H;
        TLRPC.User user = up2Var.b;
        long j = up2Var.a;
        boolean z2 = up2Var.c;
        boolean z3 = !rfcVar.j;
        int i2 = wp2.I;
        TextView textView = wp2Var.d;
        wp2Var.F = (tp2) rfcVar.I;
        wp2Var.G = j;
        wp2Var.H = user.id;
        int i3 = wp2Var.b;
        TLRPC.Chat M0 = kh7.s1(i3).M0(Long.valueOf(-j));
        TLRPC.User X1 = kh7.s1(i3).X1(Long.valueOf(j));
        wp2Var.f.setText(uh3.k(nic.t0, j));
        TextView textView2 = wp2Var.h;
        if (X1 != null) {
            i = 2131751855;
        } else if (ne2.V(M0)) {
            i = 2131751854;
        } else {
            i = 2131751853;
        }
        textView2.setText(pl.O2(ag6.a0(null, null, i, uh3.t(user)), lvb.Zl, null, new sc((byte) 10), false));
        if (X1 != null) {
            textView.setVisibility(8);
        } else if (M0 != null && M0.participants_count > 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("* ");
            spannableStringBuilder.setSpan(wp2Var.s, 0, 1, 33);
            long j2 = M0.participants_count;
            if (j2 < 1000000) {
                p0 = ag6.E(j2, ',');
            } else {
                p0 = pl.p0((int) j2, 1000000);
            }
            spannableStringBuilder.append((CharSequence) p0);
            textView.setText(spannableStringBuilder);
            textView.setVisibility(0);
        } else {
            textView.setVisibility(8);
        }
        TextView textView3 = wp2Var.n;
        if (z2) {
            textView3.setVisibility(0);
        } else {
            textView3.setVisibility(8);
        }
        wp2Var.y = z3;
        bf0 bf0Var = wp2Var.c;
        if (X1 != null) {
            bf0Var.g(X1, new pc0(0, X1));
        } else {
            bf0Var.g(M0, new pc0(M0));
        }
        wp2Var.e.g(user, new pc0(0, user));
    }

    @Override
    public final View d(Context context, td9 td9Var, int i, hvb hvbVar) {
        wp2 wp2Var = new wp2(i, hvbVar, context);
        wp2Var.setLayoutParams(new ge9(-1, -2));
        wp2Var.setClickable(false);
        return wp2Var;
    }

    @Override
    public final boolean e(rfc rfcVar, rfc rfcVar2) {
        up2 up2Var = (up2) rfcVar.H;
        up2 up2Var2 = (up2) rfcVar2.H;
        if (up2Var.a == up2Var2.a && uh3.d(up2Var.b) == uh3.d(up2Var2.b)) {
            return true;
        }
        return false;
    }
}
