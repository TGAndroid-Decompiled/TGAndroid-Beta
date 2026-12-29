package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.TextView;
public final class bq2 extends u6f {
    public static final int b = 0;

    static {
        u6f.h(new u6f());
    }

    @Override
    public final void b(View view, v6f v6fVar, boolean z, f8f f8fVar, l8f l8fVar) {
        int i;
        String p0;
        cq2 cq2Var = (cq2) view;
        aq2 aq2Var = (aq2) v6fVar.H;
        k2d k2dVar = aq2Var.b;
        long j = aq2Var.a;
        boolean z2 = aq2Var.c;
        boolean z3 = !v6fVar.j;
        int i2 = cq2.L;
        TextView textView = cq2Var.d;
        cq2Var.I = (zp2) v6fVar.I;
        cq2Var.J = j;
        cq2Var.K = k2dVar.id;
        int i3 = cq2Var.b;
        bxb O0 = mk7.w1(i3).O0(Long.valueOf(-j));
        k2d b2 = mk7.w1(i3).b2(Long.valueOf(j));
        cq2Var.f.setText(gj3.k(t9f.w0, j));
        TextView textView2 = cq2Var.h;
        if (b2 != null) {
            i = 2131751821;
        } else if (qe2.V(O0)) {
            i = 2131751820;
        } else {
            i = 2131751819;
        }
        textView2.setText(nm.R2(fj6.a0(null, null, i, gj3.t(k2dVar)), yle.Rl, null, new sd((byte) 10), false));
        if (b2 != null) {
            textView.setVisibility(8);
        } else if (O0 != null && O0.participants_count > 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("* ");
            spannableStringBuilder.setSpan(cq2Var.s, 0, 1, 33);
            long j2 = O0.participants_count;
            if (j2 < 1000000) {
                p0 = fj6.E(j2, ',');
            } else {
                p0 = nm.p0((int) j2, 1000000);
            }
            spannableStringBuilder.append((CharSequence) p0);
            textView.setText(spannableStringBuilder);
            textView.setVisibility(0);
        } else {
            textView.setVisibility(8);
        }
        TextView textView3 = cq2Var.n;
        if (z2) {
            textView3.setVisibility(0);
        } else {
            textView3.setVisibility(8);
        }
        cq2Var.y = z3;
        cg0 cg0Var = cq2Var.c;
        if (b2 != null) {
            cg0Var.g(b2, new sd0(0, b2));
        } else {
            cg0Var.g(O0, new sd0(O0));
        }
        cq2Var.e.g(k2dVar, new sd0(0, k2dVar));
    }

    @Override
    public final View d(Context context, ch9 ch9Var, int i, ule uleVar) {
        cq2 cq2Var = new cq2(i, uleVar, context);
        cq2Var.setLayoutParams(new oh9(-1, -2));
        cq2Var.setClickable(false);
        return cq2Var;
    }

    @Override
    public final boolean e(v6f v6fVar, v6f v6fVar2) {
        aq2 aq2Var = (aq2) v6fVar.H;
        aq2 aq2Var2 = (aq2) v6fVar2.H;
        if (aq2Var.a == aq2Var2.a && gj3.d(aq2Var.b) == gj3.d(aq2Var2.b)) {
            return true;
        }
        return false;
    }
}
