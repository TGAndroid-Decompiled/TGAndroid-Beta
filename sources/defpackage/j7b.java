package defpackage;

import android.content.Context;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.ConnectionsManager;
public final class j7b extends c3f {
    public static final int b = 0;

    static {
        c3f.h(new c3f());
    }

    @Override
    public final void b(View view, d3f d3fVar, boolean z, o4f o4fVar, t4f t4fVar) {
        String r;
        boolean z2;
        boolean z3;
        long j;
        float f;
        int i;
        k7b k7bVar = (k7b) view;
        qqc qqcVar = (qqc) d3fVar.H;
        hua huaVar = k7bVar.d;
        cg0 cg0Var = k7bVar.c;
        wie wieVar = k7bVar.b;
        TextView textView = k7bVar.f;
        TextView textView2 = k7bVar.e;
        TextView textView3 = k7bVar.h;
        TextView textView4 = k7bVar.n;
        long n = fj3.n(qqcVar.peer);
        k7bVar.r = !TextUtils.isEmpty(qqcVar.title);
        int i2 = (n > 0L ? 1 : (n == 0L ? 0 : -1));
        int i3 = k7bVar.a;
        if (i2 < 0) {
            tub O0 = gj7.w1(i3).O0(Long.valueOf(-n));
            sd0 sd0Var = new sd0((wie) null);
            sd0Var.o(O0);
            cg0Var.g(O0, sd0Var);
            if (O0 != null) {
                r = O0.title;
            } else {
                r = null;
            }
            z2 = false;
        } else {
            qzc b2 = gj7.w1(i3).b2(Long.valueOf(n));
            sd0 sd0Var2 = new sd0((wie) null);
            sd0Var2.p(b2);
            cg0Var.g(b2, sd0Var2);
            r = n6f.r(b2);
            z2 = !n6f.v(b2);
        }
        long currentTime = ConnectionsManager.getInstance(i3).getCurrentTime();
        huaVar.l(h50.f(huaVar, r, false, null, 0), false);
        if (!TextUtils.isEmpty(qqcVar.title)) {
            textView2.setVisibility(0);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            if (qqcVar.photo != null) {
                gu5 gu5Var = new gu5(14.0f, i3, textView2);
                gu5Var.a(4.0f);
                gu5Var.f = false;
                SpannableString spannableString = new SpannableString("x");
                z3 = z2;
                j = currentTime;
                spannableString.setSpan(gu5Var, 0, 1, 33);
                gu5Var.b.b0(yt5.p(zuf.c(qqcVar.photo)), "14_14", null, null, 0, 0);
                spannableStringBuilder.append((CharSequence) spannableString).append((CharSequence) " ");
            } else {
                z3 = z2;
                j = currentTime;
            }
            spannableStringBuilder.append(h50.f(huaVar, qqcVar.title, false, null, 0));
            textView2.setText(spannableStringBuilder);
        } else {
            z3 = z2;
            j = currentTime;
            textView2.setVisibility(8);
        }
        if (k7bVar.r) {
            f = 13.0f;
        } else {
            f = 14.0f;
        }
        textView.setTextSize(1, f);
        int i4 = 2131744443;
        if (!qqcVar.canceled && !qqcVar.bot_canceled) {
            long j2 = qqcVar.until_date;
            if (j2 < j) {
                textView.setText(ki6.a0(null, null, 2131744443, ki6.u(j2, false)));
                textView3.setVisibility(8);
                vs8.y(textView4, aje.fk, wieVar, null, 2131744425);
            } else {
                textView.setText(ki6.a0(null, null, 2131744430, ki6.u(j2, false)));
                textView3.setVisibility(0);
                textView3.setText(s7b.j1(false, "⭐️ " + Long.toString(qqcVar.pricing.amount), 0.8f, null));
                cke.X(textView4, aje.t6, wieVar);
                int i5 = qqcVar.pricing.period;
                if (i5 == 2592000) {
                    textView4.setText(ki6.M0(2131744509, null));
                } else if (i5 == 60) {
                    textView4.setText("per minute");
                } else if (i5 == 300) {
                    textView4.setText("per 5 minutes");
                }
            }
        } else {
            long j3 = qqcVar.until_date;
            if (j3 >= j) {
                i4 = 2131744437;
            }
            textView.setText(ki6.a0(null, null, i4, ki6.u(j3, false)));
            textView3.setVisibility(8);
            cke.X(textView4, aje.fk, wieVar);
            if (qqcVar.bot_canceled) {
                if (z3) {
                    i = 2131744428;
                } else {
                    i = 2131744427;
                }
            } else {
                i = 2131744426;
            }
            textView4.setText(ki6.M0(i, null));
        }
        k7bVar.s = z;
        k7bVar.setWillNotDraw(!z);
    }

    @Override
    public final View d(Context context, kf9 kf9Var, int i, wie wieVar) {
        return new k7b(i, wieVar, context);
    }

    @Override
    public final boolean e(d3f d3fVar, d3f d3fVar2) {
        Object obj = d3fVar.H;
        if (obj instanceof qqc) {
            Object obj2 = d3fVar2.H;
            if (obj2 instanceof qqc) {
                return TextUtils.equals(((qqc) obj).id, ((qqc) obj2).id);
            }
            return false;
        }
        return false;
    }
}
