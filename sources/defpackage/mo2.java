package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.TextView;
public final class mo2 extends zef {
    public static final int b = 0;

    static {
        zef.h(new zef());
    }

    @Override
    public final void b(View view, aff affVar, boolean z, kgf kgfVar, pgf pgfVar) {
        int i;
        String p0;
        no2 no2Var = (no2) view;
        lo2 lo2Var = (lo2) affVar.H;
        s8d s8dVar = lo2Var.b;
        long j = lo2Var.a;
        boolean z2 = lo2Var.c;
        boolean z3 = !affVar.j;
        int i2 = no2.L;
        TextView textView = no2Var.d;
        no2Var.I = (np2) affVar.I;
        no2Var.J = j;
        no2Var.K = s8dVar.id;
        int i3 = no2Var.b;
        iqb O0 = gg7.w1(i3).O0(Long.valueOf(-j));
        s8d b2 = gg7.w1(i3).b2(Long.valueOf(j));
        no2Var.f.setText(nth.k(zhf.w0, j));
        TextView textView2 = no2Var.h;
        if (b2 != null) {
            i = 2131751821;
        } else if (gd2.V(O0)) {
            i = 2131751820;
        } else {
            i = 2131751819;
        }
        textView2.setText(pm.R2(rf6.a0(null, null, i, nth.t(s8dVar)), ave.Rl, null, new ud((byte) 10), false));
        if (b2 != null) {
            textView.setVisibility(8);
        } else if (O0 != null && O0.participants_count > 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("* ");
            spannableStringBuilder.setSpan(no2Var.s, 0, 1, 33);
            long j2 = O0.participants_count;
            if (j2 < 1000000) {
                p0 = rf6.E(j2, ',');
            } else {
                p0 = pm.p0((int) j2, 1000000);
            }
            spannableStringBuilder.append((CharSequence) p0);
            textView.setText(spannableStringBuilder);
            textView.setVisibility(0);
        } else {
            textView.setVisibility(8);
        }
        TextView textView3 = no2Var.n;
        if (z2) {
            textView3.setVisibility(0);
        } else {
            textView3.setVisibility(8);
        }
        no2Var.y = z3;
        wf0 wf0Var = no2Var.c;
        if (b2 != null) {
            wf0Var.g(b2, new nd0(0, b2));
        } else {
            wf0Var.g(O0, new nd0(O0));
        }
        no2Var.e.g(s8dVar, new nd0(0, s8dVar));
    }

    @Override
    public final View d(Context context, rb9 rb9Var, int i, wue wueVar) {
        no2 no2Var = new no2(i, wueVar, context);
        no2Var.setLayoutParams(new dc9(-1, -2));
        no2Var.setClickable(false);
        return no2Var;
    }

    @Override
    public final boolean e(aff affVar, aff affVar2) {
        lo2 lo2Var = (lo2) affVar.H;
        lo2 lo2Var2 = (lo2) affVar2.H;
        if (lo2Var.a == lo2Var2.a && nth.d(lo2Var.b) == nth.d(lo2Var2.b)) {
            return true;
        }
        return false;
    }
}
