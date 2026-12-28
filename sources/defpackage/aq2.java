package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.TextView;
public final class aq2 extends c3f {
    public static final int b = 0;

    static {
        c3f.h(new c3f());
    }

    @Override
    public final void b(View view, d3f d3fVar, boolean z, o4f o4fVar, t4f t4fVar) {
        int i;
        String p0;
        bq2 bq2Var = (bq2) view;
        zp2 zp2Var = (zp2) d3fVar.H;
        qzc qzcVar = zp2Var.b;
        long j = zp2Var.a;
        boolean z2 = zp2Var.c;
        boolean z3 = !d3fVar.j;
        int i2 = bq2.L;
        TextView textView = bq2Var.d;
        bq2Var.I = (yp2) d3fVar.I;
        bq2Var.J = j;
        bq2Var.K = qzcVar.id;
        int i3 = bq2Var.b;
        tub O0 = gj7.w1(i3).O0(Long.valueOf(-j));
        qzc b2 = gj7.w1(i3).b2(Long.valueOf(j));
        bq2Var.f.setText(fj3.k(b6f.w0, j));
        TextView textView2 = bq2Var.h;
        if (b2 != null) {
            i = 2131751821;
        } else if (pe2.V(O0)) {
            i = 2131751820;
        } else {
            i = 2131751819;
        }
        textView2.setText(nm.R2(ki6.a0(null, null, i, fj3.t(qzcVar)), aje.Rl, null, new sd((byte) 10), false));
        if (b2 != null) {
            textView.setVisibility(8);
        } else if (O0 != null && O0.participants_count > 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("* ");
            spannableStringBuilder.setSpan(bq2Var.s, 0, 1, 33);
            long j2 = O0.participants_count;
            if (j2 < 1000000) {
                p0 = ki6.E(j2, ',');
            } else {
                p0 = nm.p0((int) j2, 1000000);
            }
            spannableStringBuilder.append((CharSequence) p0);
            textView.setText(spannableStringBuilder);
            textView.setVisibility(0);
        } else {
            textView.setVisibility(8);
        }
        TextView textView3 = bq2Var.n;
        if (z2) {
            textView3.setVisibility(0);
        } else {
            textView3.setVisibility(8);
        }
        bq2Var.y = z3;
        cg0 cg0Var = bq2Var.c;
        if (b2 != null) {
            cg0Var.g(b2, new sd0(0, b2));
        } else {
            cg0Var.g(O0, new sd0(O0));
        }
        bq2Var.e.g(qzcVar, new sd0(0, qzcVar));
    }

    @Override
    public final View d(Context context, kf9 kf9Var, int i, wie wieVar) {
        bq2 bq2Var = new bq2(i, wieVar, context);
        bq2Var.setLayoutParams(new wf9(-1, -2));
        bq2Var.setClickable(false);
        return bq2Var;
    }

    @Override
    public final boolean e(d3f d3fVar, d3f d3fVar2) {
        zp2 zp2Var = (zp2) d3fVar.H;
        zp2 zp2Var2 = (zp2) d3fVar2.H;
        if (zp2Var.a == zp2Var2.a && fj3.d(zp2Var.b) == fj3.d(zp2Var2.b)) {
            return true;
        }
        return false;
    }
}
