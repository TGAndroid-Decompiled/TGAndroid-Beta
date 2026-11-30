package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class oo2 extends zbc {
    public static final int b = 0;

    static {
        zbc.h(new zbc());
    }

    @Override
    public final void b(View view, acc accVar, boolean z, jdc jdcVar, odc odcVar) {
        int i;
        String p0;
        po2 po2Var = (po2) view;
        no2 no2Var = (no2) accVar.H;
        TLRPC.User user = no2Var.b;
        long j = no2Var.a;
        boolean z2 = no2Var.c;
        boolean z3 = !accVar.j;
        int i2 = po2.I;
        TextView textView = po2Var.d;
        po2Var.F = (mo2) accVar.I;
        po2Var.G = j;
        po2Var.H = user.id;
        int i3 = po2Var.b;
        TLRPC.Chat M0 = ef7.s1(i3).M0(Long.valueOf(-j));
        TLRPC.User X1 = ef7.s1(i3).X1(Long.valueOf(j));
        po2Var.f.setText(ig3.k(wec.t0, j));
        TextView textView2 = po2Var.h;
        if (X1 != null) {
            i = 2131751855;
        } else if (gd2.V(M0)) {
            i = 2131751854;
        } else {
            i = 2131751853;
        }
        textView2.setText(hl.N2(xd6.a0(null, null, i, ig3.t(user)), xrb.Zl, null, new kc((byte) 10), false));
        if (X1 != null) {
            textView.setVisibility(8);
        } else if (M0 != null && M0.participants_count > 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("* ");
            spannableStringBuilder.setSpan(po2Var.s, 0, 1, 33);
            long j2 = M0.participants_count;
            if (j2 < 1000000) {
                p0 = xd6.E(j2, ',');
            } else {
                p0 = hl.p0((int) j2, 1000000);
            }
            spannableStringBuilder.append((CharSequence) p0);
            textView.setText(spannableStringBuilder);
            textView.setVisibility(0);
        } else {
            textView.setVisibility(8);
        }
        TextView textView3 = po2Var.n;
        if (z2) {
            textView3.setVisibility(0);
        } else {
            textView3.setVisibility(8);
        }
        po2Var.y = z3;
        de0 de0Var = po2Var.c;
        if (X1 != null) {
            de0Var.g(X1, new rb0(0, X1));
        } else {
            de0Var.g(M0, new rb0(M0));
        }
        po2Var.e.g(user, new rb0(0, user));
    }

    @Override
    public final View d(Context context, ra9 ra9Var, int i, trb trbVar) {
        po2 po2Var = new po2(i, trbVar, context);
        po2Var.setLayoutParams(new gb9(-1, -2));
        po2Var.setClickable(false);
        return po2Var;
    }

    @Override
    public final boolean e(acc accVar, acc accVar2) {
        no2 no2Var = (no2) accVar.H;
        no2 no2Var2 = (no2) accVar2.H;
        if (no2Var.a == no2Var2.a && ig3.d(no2Var.b) == ig3.d(no2Var2.b)) {
            return true;
        }
        return false;
    }
}
