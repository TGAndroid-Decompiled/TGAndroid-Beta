package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class pq2 extends hic {
    public static final int b = 0;

    static {
        hic.h(new hic());
    }

    @Override
    public final void b(View view, iic iicVar, boolean z, tjc tjcVar, yjc yjcVar) {
        int i;
        String p0;
        qq2 qq2Var = (qq2) view;
        oq2 oq2Var = (oq2) iicVar.H;
        TLRPC.User user = oq2Var.b;
        long j = oq2Var.a;
        boolean z2 = oq2Var.c;
        boolean z3 = !iicVar.j;
        int i2 = qq2.I;
        TextView textView = qq2Var.d;
        qq2Var.F = (nq2) iicVar.I;
        qq2Var.G = j;
        qq2Var.H = user.id;
        int i3 = qq2Var.b;
        TLRPC.Chat M0 = mj7.s1(i3).M0(Long.valueOf(-j));
        TLRPC.User X1 = mj7.s1(i3).X1(Long.valueOf(j));
        qq2Var.f.setText(si3.k(glc.t0, j));
        TextView textView2 = qq2Var.h;
        if (X1 != null) {
            i = 2131751857;
        } else if (bf2.V(M0)) {
            i = 2131751856;
        } else {
            i = 2131751855;
        }
        textView2.setText(bm.P2(ii6.a0(null, null, i, si3.t(user)), eyb.Rl, null, new vc((byte) 10), false));
        if (X1 != null) {
            textView.setVisibility(8);
        } else if (M0 != null && M0.participants_count > 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("* ");
            spannableStringBuilder.setSpan(qq2Var.s, 0, 1, 33);
            long j2 = M0.participants_count;
            if (j2 < 1000000) {
                p0 = ii6.E(j2, ',');
            } else {
                p0 = bm.p0((int) j2, 1000000);
            }
            spannableStringBuilder.append((CharSequence) p0);
            textView.setText(spannableStringBuilder);
            textView.setVisibility(0);
        } else {
            textView.setVisibility(8);
        }
        TextView textView3 = qq2Var.n;
        if (z2) {
            textView3.setVisibility(0);
        } else {
            textView3.setVisibility(8);
        }
        qq2Var.y = z3;
        mf0 mf0Var = qq2Var.c;
        if (X1 != null) {
            mf0Var.g(X1, new ad0(0, X1));
        } else {
            mf0Var.g(M0, new ad0(M0));
        }
        qq2Var.e.g(user, new ad0(0, user));
    }

    @Override
    public final View d(Context context, eg9 eg9Var, int i, ayb aybVar) {
        qq2 qq2Var = new qq2(i, aybVar, context);
        qq2Var.setLayoutParams(new rg9(-1, -2));
        qq2Var.setClickable(false);
        return qq2Var;
    }

    @Override
    public final boolean e(iic iicVar, iic iicVar2) {
        oq2 oq2Var = (oq2) iicVar.H;
        oq2 oq2Var2 = (oq2) iicVar2.H;
        if (oq2Var.a == oq2Var2.a && si3.d(oq2Var.b) == si3.d(oq2Var2.b)) {
            return true;
        }
        return false;
    }
}
