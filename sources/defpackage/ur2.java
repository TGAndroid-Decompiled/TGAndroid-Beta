package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class ur2 extends yqc {
    public static final int b = 0;

    static {
        yqc.h(new yqc());
    }

    @Override
    public final void b(View view, zqc zqcVar, boolean z, ksc kscVar, qsc qscVar) {
        int i;
        String p0;
        vr2 vr2Var = (vr2) view;
        tr2 tr2Var = (tr2) zqcVar.H;
        TLRPC.User user = tr2Var.b;
        long j = tr2Var.a;
        boolean z2 = tr2Var.c;
        boolean z3 = !zqcVar.j;
        int i2 = vr2.L;
        TextView textView = vr2Var.d;
        vr2Var.I = (sr2) zqcVar.I;
        vr2Var.J = j;
        vr2Var.K = user.id;
        int i3 = vr2Var.b;
        TLRPC.Chat M0 = ep7.s1(i3).M0(Long.valueOf(-j));
        TLRPC.User X1 = ep7.s1(i3).X1(Long.valueOf(j));
        vr2Var.f.setText(gl3.k(ztc.w0, j));
        TextView textView2 = vr2Var.h;
        if (X1 != null) {
            i = 2131751857;
        } else if (dg2.V(M0)) {
            i = 2131751856;
        } else {
            i = 2131751855;
        }
        textView2.setText(cm.P2(on6.a0(null, null, i, gl3.t(user)), j6c.Rl, null, new vc((byte) 10), false));
        if (X1 != null) {
            textView.setVisibility(8);
        } else if (M0 != null && M0.participants_count > 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("* ");
            spannableStringBuilder.setSpan(vr2Var.s, 0, 1, 33);
            long j2 = M0.participants_count;
            if (j2 < 1000000) {
                p0 = on6.E(j2, ',');
            } else {
                p0 = cm.p0((int) j2, 1000000);
            }
            spannableStringBuilder.append((CharSequence) p0);
            textView.setText(spannableStringBuilder);
            textView.setVisibility(0);
        } else {
            textView.setVisibility(8);
        }
        TextView textView3 = vr2Var.n;
        if (z2) {
            textView3.setVisibility(0);
        } else {
            textView3.setVisibility(8);
        }
        vr2Var.y = z3;
        xf0 xf0Var = vr2Var.c;
        if (X1 != null) {
            xf0Var.g(X1, new ld0(0, X1));
        } else {
            xf0Var.g(M0, new ld0(M0));
        }
        vr2Var.e.g(user, new ld0(0, user));
    }

    @Override
    public final View d(Context context, bn9 bn9Var, int i, f6c f6cVar) {
        vr2 vr2Var = new vr2(i, f6cVar, context);
        vr2Var.setLayoutParams(new on9(-1, -2));
        vr2Var.setClickable(false);
        return vr2Var;
    }

    @Override
    public final boolean e(zqc zqcVar, zqc zqcVar2) {
        tr2 tr2Var = (tr2) zqcVar.H;
        tr2 tr2Var2 = (tr2) zqcVar2.H;
        if (tr2Var.a == tr2Var2.a && gl3.d(tr2Var.b) == gl3.d(tr2Var2.b)) {
            return true;
        }
        return false;
    }
}
