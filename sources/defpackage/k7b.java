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
public final class k7b extends fgc {
    public static final int b = 0;

    static {
        fgc.h(new fgc());
    }

    @Override
    public final void b(View view, ggc ggcVar, boolean z, rhc rhcVar, whc whcVar) {
        String r;
        boolean z2;
        boolean z3;
        long j;
        float f;
        int i;
        l7b l7bVar = (l7b) view;
        TL_stars.StarsSubscription starsSubscription = (TL_stars.StarsSubscription) ggcVar.H;
        kua kuaVar = l7bVar.d;
        lf0 lf0Var = l7bVar.c;
        ewb ewbVar = l7bVar.b;
        TextView textView = l7bVar.f;
        TextView textView2 = l7bVar.e;
        TextView textView3 = l7bVar.h;
        TextView textView4 = l7bVar.n;
        long n = fi3.n(starsSubscription.peer);
        l7bVar.r = !TextUtils.isEmpty(starsSubscription.title);
        int i2 = (n > 0L ? 1 : (n == 0L ? 0 : -1));
        int i3 = l7bVar.a;
        if (i2 < 0) {
            TLRPC.Chat M0 = li7.s1(i3).M0(Long.valueOf(-n));
            zc0 zc0Var = new zc0((ewb) null);
            zc0Var.p(M0);
            lf0Var.g(M0, zc0Var);
            if (M0 != null) {
                r = M0.title;
            } else {
                r = null;
            }
            z2 = false;
        } else {
            TLRPC.User X1 = li7.s1(i3).X1(Long.valueOf(n));
            zc0 zc0Var2 = new zc0((ewb) null);
            zc0Var2.q(X1);
            lf0Var.g(X1, zc0Var2);
            r = rjc.r(X1);
            z2 = !rjc.v(X1);
        }
        long currentTime = ConnectionsManager.getInstance(i3).getCurrentTime();
        kuaVar.l(j10.f(kuaVar, r, false, null, 0), false);
        if (!TextUtils.isEmpty(starsSubscription.title)) {
            textView2.setVisibility(0);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            if (starsSubscription.photo != null) {
                dt5 dt5Var = new dt5(14.0f, i3, textView2);
                dt5Var.a(4.0f);
                dt5Var.f = false;
                SpannableString spannableString = new SpannableString("x");
                z3 = z2;
                j = currentTime;
                spannableString.setSpan(dt5Var, 0, 1, 33);
                dt5Var.b.d0(vs5.p(g6d.c(starsSubscription.photo)), "14_14", null, null, 0, 0);
                spannableStringBuilder.append((CharSequence) spannableString).append((CharSequence) " ");
            } else {
                z3 = z2;
                j = currentTime;
            }
            spannableStringBuilder.append(j10.f(kuaVar, starsSubscription.title, false, null, 0));
            textView2.setText(spannableStringBuilder);
        } else {
            z3 = z2;
            j = currentTime;
            textView2.setVisibility(8);
        }
        if (l7bVar.r) {
            f = 13.0f;
        } else {
            f = 14.0f;
        }
        textView.setTextSize(1, f);
        int i4 = 2131744566;
        if (!starsSubscription.canceled && !starsSubscription.bot_canceled) {
            long j2 = starsSubscription.until_date;
            if (j2 < j) {
                textView.setText(jh6.a0(null, null, 2131744566, jh6.u(j2, false)));
                textView3.setVisibility(8);
                zr8.x(textView4, jwb.lk, ewbVar, null, 2131744548);
            } else {
                textView.setText(jh6.a0(null, null, 2131744553, jh6.u(j2, false)));
                textView3.setVisibility(0);
                textView3.setText(t7b.c1(false, "⭐️ " + Long.toString(starsSubscription.pricing.amount), 0.8f, null));
                hxb.X(textView4, jwb.z6, ewbVar);
                int i5 = starsSubscription.pricing.period;
                if (i5 == 2592000) {
                    textView4.setText(jh6.M0(2131744632, null));
                } else if (i5 == 60) {
                    textView4.setText("per minute");
                } else if (i5 == 300) {
                    textView4.setText("per 5 minutes");
                }
            }
        } else {
            long j3 = starsSubscription.until_date;
            if (j3 >= j) {
                i4 = 2131744560;
            }
            textView.setText(jh6.a0(null, null, i4, jh6.u(j3, false)));
            textView3.setVisibility(8);
            hxb.X(textView4, jwb.lk, ewbVar);
            if (starsSubscription.bot_canceled) {
                if (z3) {
                    i = 2131744551;
                } else {
                    i = 2131744550;
                }
            } else {
                i = 2131744549;
            }
            textView4.setText(jh6.M0(i, null));
        }
        l7bVar.s = z;
        l7bVar.setWillNotDraw(!z);
    }

    @Override
    public final View d(Context context, ye9 ye9Var, int i, ewb ewbVar) {
        return new l7b(i, ewbVar, context);
    }

    @Override
    public final boolean e(ggc ggcVar, ggc ggcVar2) {
        Object obj = ggcVar.H;
        if (obj instanceof TL_stars.StarsSubscription) {
            Object obj2 = ggcVar2.H;
            if (obj2 instanceof TL_stars.StarsSubscription) {
                return TextUtils.equals(((TL_stars.StarsSubscription) obj).id, ((TL_stars.StarsSubscription) obj2).id);
            }
            return false;
        }
        return false;
    }
}
