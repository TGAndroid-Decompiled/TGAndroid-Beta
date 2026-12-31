package defpackage;

import android.content.Context;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.ConnectionsManager;
public final class e2b extends zef {
    public static final int b = 0;

    static {
        zef.h(new zef());
    }

    @Override
    public final void b(View view, aff affVar, boolean z, kgf kgfVar, pgf pgfVar) {
        String r;
        boolean z2;
        boolean z3;
        long j;
        float f;
        int i;
        f2b f2bVar = (f2b) view;
        fyc fycVar = (fyc) affVar.H;
        kpa kpaVar = f2bVar.d;
        wf0 wf0Var = f2bVar.c;
        wue wueVar = f2bVar.b;
        TextView textView = f2bVar.f;
        TextView textView2 = f2bVar.e;
        TextView textView3 = f2bVar.h;
        TextView textView4 = f2bVar.n;
        long n = nth.n(fycVar.peer);
        f2bVar.r = !TextUtils.isEmpty(fycVar.title);
        int i2 = (n > 0L ? 1 : (n == 0L ? 0 : -1));
        int i3 = f2bVar.a;
        if (i2 < 0) {
            iqb O0 = gg7.w1(i3).O0(Long.valueOf(-n));
            nd0 nd0Var = new nd0((wue) null);
            nd0Var.o(O0);
            wf0Var.g(O0, nd0Var);
            if (O0 != null) {
                r = O0.title;
            } else {
                r = null;
            }
            z2 = false;
        } else {
            s8d b2 = gg7.w1(i3).b2(Long.valueOf(n));
            nd0 nd0Var2 = new nd0((wue) null);
            nd0Var2.p(b2);
            wf0Var.g(b2, nd0Var2);
            r = iif.r(b2);
            z2 = !iif.v(b2);
        }
        long currentTime = ConnectionsManager.getInstance(i3).getCurrentTime();
        kpaVar.l(c50.f(kpaVar, r, false, null, 0), false);
        if (!TextUtils.isEmpty(fycVar.title)) {
            textView2.setVisibility(0);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            if (fycVar.photo != null) {
                ar5 ar5Var = new ar5(14.0f, i3, textView2);
                ar5Var.a(4.0f);
                ar5Var.f = false;
                SpannableString spannableString = new SpannableString("x");
                z3 = z2;
                j = currentTime;
                spannableString.setSpan(ar5Var, 0, 1, 33);
                ar5Var.b.b0(tq5.p(o6g.c(fycVar.photo)), "14_14", null, null, 0, 0);
                spannableStringBuilder.append((CharSequence) spannableString).append((CharSequence) " ");
            } else {
                z3 = z2;
                j = currentTime;
            }
            spannableStringBuilder.append(c50.f(kpaVar, fycVar.title, false, null, 0));
            textView2.setText(spannableStringBuilder);
        } else {
            z3 = z2;
            j = currentTime;
            textView2.setVisibility(8);
        }
        if (f2bVar.r) {
            f = 13.0f;
        } else {
            f = 14.0f;
        }
        textView.setTextSize(1, f);
        int i4 = 2131744408;
        if (!fycVar.canceled && !fycVar.bot_canceled) {
            long j2 = fycVar.until_date;
            if (j2 < j) {
                textView.setText(rf6.a0(null, null, 2131744408, rf6.u(j2, false)));
                textView3.setVisibility(8);
                qp8.y(textView4, ave.fk, wueVar, null, 2131744390);
            } else {
                textView.setText(rf6.a0(null, null, 2131744395, rf6.u(j2, false)));
                textView3.setVisibility(0);
                textView3.setText(n2b.j1(false, "⭐️ " + Long.toString(fycVar.pricing.amount), 0.8f, null));
                bwe.X(textView4, ave.t6, wueVar);
                int i5 = fycVar.pricing.period;
                if (i5 == 2592000) {
                    textView4.setText(rf6.M0(2131744474, null));
                } else if (i5 == 60) {
                    textView4.setText("per minute");
                } else if (i5 == 300) {
                    textView4.setText("per 5 minutes");
                }
            }
        } else {
            long j3 = fycVar.until_date;
            if (j3 >= j) {
                i4 = 2131744402;
            }
            textView.setText(rf6.a0(null, null, i4, rf6.u(j3, false)));
            textView3.setVisibility(8);
            bwe.X(textView4, ave.fk, wueVar);
            if (fycVar.bot_canceled) {
                if (z3) {
                    i = 2131744393;
                } else {
                    i = 2131744392;
                }
            } else {
                i = 2131744391;
            }
            textView4.setText(rf6.M0(i, null));
        }
        f2bVar.s = z;
        f2bVar.setWillNotDraw(!z);
    }

    @Override
    public final View d(Context context, rb9 rb9Var, int i, wue wueVar) {
        return new f2b(i, wueVar, context);
    }

    @Override
    public final boolean e(aff affVar, aff affVar2) {
        Object obj = affVar.H;
        if (obj instanceof fyc) {
            Object obj2 = affVar2.H;
            if (obj2 instanceof fyc) {
                return TextUtils.equals(((fyc) obj).id, ((fyc) obj2).id);
            }
            return false;
        }
        return false;
    }
}
