package defpackage;

import android.content.Context;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class p7b extends rgc {
    public static final int b = 0;

    static {
        rgc.h(new rgc());
    }

    @Override
    public final void b(View view, sgc sgcVar, boolean z, bic bicVar, gic gicVar) {
        String r;
        boolean z2;
        boolean z3;
        long j;
        float f;
        int i;
        q7b q7bVar = (q7b) view;
        TL_stars.StarsSubscription starsSubscription = (TL_stars.StarsSubscription) sgcVar.H;
        qua quaVar = q7bVar.d;
        lf0 lf0Var = q7bVar.c;
        iwb iwbVar = q7bVar.b;
        TextView textView = q7bVar.f;
        TextView textView2 = q7bVar.e;
        TextView textView3 = q7bVar.h;
        TextView textView4 = q7bVar.n;
        long n = gi3.n(starsSubscription.peer);
        q7bVar.r = !TextUtils.isEmpty(starsSubscription.title);
        int i2 = (n > 0L ? 1 : (n == 0L ? 0 : -1));
        int i3 = q7bVar.a;
        if (i2 < 0) {
            TLRPC.Chat M0 = xi7.s1(i3).M0(Long.valueOf(-n));
            zc0 zc0Var = new zc0((iwb) null);
            zc0Var.p(M0);
            lf0Var.g(M0, zc0Var);
            if (M0 != null) {
                r = M0.title;
            } else {
                r = null;
            }
            z2 = false;
        } else {
            TLRPC.User X1 = xi7.s1(i3).X1(Long.valueOf(n));
            zc0 zc0Var2 = new zc0((iwb) null);
            zc0Var2.q(X1);
            lf0Var.g(X1, zc0Var2);
            r = bkc.r(X1);
            z2 = !bkc.v(X1);
        }
        long currentTime = ConnectionsManager.getInstance(i3).getCurrentTime();
        quaVar.l(k10.f(quaVar, r, false, null, 0), false);
        if (!TextUtils.isEmpty(starsSubscription.title)) {
            textView2.setVisibility(0);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            if (starsSubscription.photo != null) {
                et5 et5Var = new et5(14.0f, i3, textView2);
                et5Var.a(4.0f);
                et5Var.f = false;
                SpannableString spannableString = new SpannableString("x");
                z3 = z2;
                j = currentTime;
                spannableString.setSpan(et5Var, 0, 1, 33);
                et5Var.b.d0(ws5.p(q6d.c(starsSubscription.photo)), "14_14", null, null, 0, 0);
                spannableStringBuilder.append((CharSequence) spannableString).append((CharSequence) " ");
            } else {
                z3 = z2;
                j = currentTime;
            }
            spannableStringBuilder.append(k10.f(quaVar, starsSubscription.title, false, null, 0));
            textView2.setText(spannableStringBuilder);
        } else {
            z3 = z2;
            j = currentTime;
            textView2.setVisibility(8);
        }
        if (q7bVar.r) {
            f = 13.0f;
        } else {
            f = 14.0f;
        }
        textView.setTextSize(1, f);
        int i4 = 2131744580;
        if (!starsSubscription.canceled && !starsSubscription.bot_canceled) {
            long j2 = starsSubscription.until_date;
            if (j2 < j) {
                textView.setText(kh6.a0(null, null, 2131744580, kh6.u(j2, false)));
                textView3.setVisibility(8);
                js8.x(textView4, nwb.lk, iwbVar, null, 2131744562);
            } else {
                textView.setText(kh6.a0(null, null, 2131744567, kh6.u(j2, false)));
                textView3.setVisibility(0);
                textView3.setText(y7b.b1(false, "⭐️ " + Long.toString(starsSubscription.pricing.amount), 0.8f, null));
                lxb.X(textView4, nwb.z6, iwbVar);
                int i5 = starsSubscription.pricing.period;
                if (i5 == 2592000) {
                    textView4.setText(kh6.M0(2131744646, null));
                } else if (i5 == 60) {
                    textView4.setText("per minute");
                } else if (i5 == 300) {
                    textView4.setText("per 5 minutes");
                }
            }
        } else {
            long j3 = starsSubscription.until_date;
            if (j3 >= j) {
                i4 = 2131744574;
            }
            textView.setText(kh6.a0(null, null, i4, kh6.u(j3, false)));
            textView3.setVisibility(8);
            lxb.X(textView4, nwb.lk, iwbVar);
            if (starsSubscription.bot_canceled) {
                if (z3) {
                    i = 2131744565;
                } else {
                    i = 2131744564;
                }
            } else {
                i = 2131744563;
            }
            textView4.setText(kh6.M0(i, null));
        }
        q7bVar.s = z;
        q7bVar.setWillNotDraw(!z);
    }

    @Override
    public final View d(Context context, hf9 hf9Var, int i, iwb iwbVar) {
        return new q7b(i, iwbVar, context);
    }

    @Override
    public final boolean e(sgc sgcVar, sgc sgcVar2) {
        Object obj = sgcVar.H;
        if (obj instanceof TL_stars.StarsSubscription) {
            Object obj2 = sgcVar2.H;
            if (obj2 instanceof TL_stars.StarsSubscription) {
                return TextUtils.equals(((TL_stars.StarsSubscription) obj).id, ((TL_stars.StarsSubscription) obj2).id);
            }
            return false;
        }
        return false;
    }
}
