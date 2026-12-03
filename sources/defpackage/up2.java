package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class up2 extends aec {
    public static final int b = 0;

    static {
        aec.h(new aec());
    }

    @Override
    public final void b(View view, bec becVar, boolean z, kfc kfcVar, pfc pfcVar) {
        int i;
        String p0;
        vp2 vp2Var = (vp2) view;
        tp2 tp2Var = (tp2) becVar.H;
        TLRPC.User user = tp2Var.b;
        long j = tp2Var.a;
        boolean z2 = tp2Var.c;
        boolean z3 = !becVar.j;
        int i2 = vp2.I;
        TextView textView = vp2Var.d;
        vp2Var.F = (sp2) becVar.I;
        vp2Var.G = j;
        vp2Var.H = user.id;
        int i3 = vp2Var.b;
        TLRPC.Chat M0 = yg7.s1(i3).M0(Long.valueOf(-j));
        TLRPC.User X1 = yg7.s1(i3).X1(Long.valueOf(j));
        vp2Var.f.setText(uh3.k(xgc.t0, j));
        TextView textView2 = vp2Var.h;
        if (X1 != null) {
            i = 2131751855;
        } else if (ne2.V(M0)) {
            i = 2131751854;
        } else {
            i = 2131751853;
        }
        textView2.setText(ol.N2(of6.a0(null, null, i, uh3.t(user)), wtb.Zl, null, new rc((byte) 10), false));
        if (X1 != null) {
            textView.setVisibility(8);
        } else if (M0 != null && M0.participants_count > 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("* ");
            spannableStringBuilder.setSpan(vp2Var.s, 0, 1, 33);
            long j2 = M0.participants_count;
            if (j2 < 1000000) {
                p0 = of6.E(j2, ',');
            } else {
                p0 = ol.p0((int) j2, 1000000);
            }
            spannableStringBuilder.append((CharSequence) p0);
            textView.setText(spannableStringBuilder);
            textView.setVisibility(0);
        } else {
            textView.setVisibility(8);
        }
        TextView textView3 = vp2Var.n;
        if (z2) {
            textView3.setVisibility(0);
        } else {
            textView3.setVisibility(8);
        }
        vp2Var.y = z3;
        af0 af0Var = vp2Var.c;
        if (X1 != null) {
            af0Var.g(X1, new oc0(0, X1));
        } else {
            af0Var.g(M0, new oc0(M0));
        }
        vp2Var.e.g(user, new oc0(0, user));
    }

    @Override
    public final View d(Context context, lc9 lc9Var, int i, rtb rtbVar) {
        vp2 vp2Var = new vp2(i, rtbVar, context);
        vp2Var.setLayoutParams(new ad9(-1, -2));
        vp2Var.setClickable(false);
        return vp2Var;
    }

    @Override
    public final boolean e(bec becVar, bec becVar2) {
        tp2 tp2Var = (tp2) becVar.H;
        tp2 tp2Var2 = (tp2) becVar2.H;
        if (tp2Var.a == tp2Var2.a && uh3.d(tp2Var.b) == uh3.d(tp2Var2.b)) {
            return true;
        }
        return false;
    }
}
