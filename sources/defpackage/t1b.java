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
public final class t1b extends sac {
    public static final int b = 0;

    static {
        sac.h(new sac());
    }

    @Override
    public final void b(View view, tac tacVar, boolean z, ccc cccVar, hcc hccVar) {
        String r;
        boolean z2;
        boolean z3;
        long j;
        float f;
        int i;
        u1b u1bVar = (u1b) view;
        TL_stars.StarsSubscription starsSubscription = (TL_stars.StarsSubscription) tacVar.H;
        qoa qoaVar = u1bVar.d;
        de0 de0Var = u1bVar.c;
        kqb kqbVar = u1bVar.b;
        TextView textView = u1bVar.f;
        TextView textView2 = u1bVar.e;
        TextView textView3 = u1bVar.h;
        TextView textView4 = u1bVar.n;
        long n = fg3.n(starsSubscription.peer);
        u1bVar.r = !TextUtils.isEmpty(starsSubscription.title);
        int i2 = (n > 0L ? 1 : (n == 0L ? 0 : -1));
        int i3 = u1bVar.a;
        if (i2 < 0) {
            TLRPC.Chat M0 = ce7.s1(i3).M0(Long.valueOf(-n));
            rb0 rb0Var = new rb0((kqb) null);
            rb0Var.p(M0);
            de0Var.g(M0, rb0Var);
            if (M0 != null) {
                r = M0.title;
            } else {
                r = null;
            }
            z2 = false;
        } else {
            TLRPC.User X1 = ce7.s1(i3).X1(Long.valueOf(n));
            rb0 rb0Var2 = new rb0((kqb) null);
            rb0Var2.q(X1);
            de0Var.g(X1, rb0Var2);
            r = cec.r(X1);
            z2 = !cec.v(X1);
        }
        long currentTime = ConnectionsManager.getInstance(i3).getCurrentTime();
        qoaVar.l(b00.f(qoaVar, r, false, null, 0), false);
        if (!TextUtils.isEmpty(starsSubscription.title)) {
            textView2.setVisibility(0);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            if (starsSubscription.photo != null) {
                qo5 qo5Var = new qo5(14.0f, i3, textView2);
                qo5Var.a(4.0f);
                qo5Var.f = false;
                SpannableString spannableString = new SpannableString("x");
                z3 = z2;
                j = currentTime;
                spannableString.setSpan(qo5Var, 0, 1, 33);
                qo5Var.b.d0(io5.p(g0d.c(starsSubscription.photo)), "14_14", null, null, 0, 0);
                spannableStringBuilder.append((CharSequence) spannableString).append((CharSequence) " ");
            } else {
                z3 = z2;
                j = currentTime;
            }
            spannableStringBuilder.append(b00.f(qoaVar, starsSubscription.title, false, null, 0));
            textView2.setText(spannableStringBuilder);
        } else {
            z3 = z2;
            j = currentTime;
            textView2.setVisibility(8);
        }
        if (u1bVar.r) {
            f = 13.0f;
        } else {
            f = 14.0f;
        }
        textView.setTextSize(1, f);
        int i4 = 2131744639;
        if (!starsSubscription.canceled && !starsSubscription.bot_canceled) {
            long j2 = starsSubscription.until_date;
            if (j2 < j) {
                textView.setText(sc6.a0(null, null, 2131744639, sc6.u(j2, false)));
                textView3.setVisibility(8);
                km8.x(textView4, pqb.nk, kqbVar, null, 2131744621);
            } else {
                textView.setText(sc6.a0(null, null, 2131744626, sc6.u(j2, false)));
                textView3.setVisibility(0);
                textView3.setText(b2b.a1(false, "⭐️ " + Long.toString(starsSubscription.pricing.amount), 0.8f, null));
                nrb.X(textView4, pqb.z6, kqbVar);
                int i5 = starsSubscription.pricing.period;
                if (i5 == 2592000) {
                    textView4.setText(sc6.M0(2131744705, null));
                } else if (i5 == 60) {
                    textView4.setText("per minute");
                } else if (i5 == 300) {
                    textView4.setText("per 5 minutes");
                }
            }
        } else {
            long j3 = starsSubscription.until_date;
            if (j3 >= j) {
                i4 = 2131744633;
            }
            textView.setText(sc6.a0(null, null, i4, sc6.u(j3, false)));
            textView3.setVisibility(8);
            nrb.X(textView4, pqb.nk, kqbVar);
            if (starsSubscription.bot_canceled) {
                if (z3) {
                    i = 2131744624;
                } else {
                    i = 2131744623;
                }
            } else {
                i = 2131744622;
            }
            textView4.setText(sc6.M0(i, null));
        }
        u1bVar.s = z;
        u1bVar.setWillNotDraw(!z);
    }

    @Override
    public final View d(Context context, l99 l99Var, int i, kqb kqbVar) {
        return new u1b(i, kqbVar, context);
    }

    @Override
    public final boolean e(tac tacVar, tac tacVar2) {
        Object obj = tacVar.H;
        if (obj instanceof TL_stars.StarsSubscription) {
            Object obj2 = tacVar2.H;
            if (obj2 instanceof TL_stars.StarsSubscription) {
                return TextUtils.equals(((TL_stars.StarsSubscription) obj).id, ((TL_stars.StarsSubscription) obj2).id);
            }
            return false;
        }
        return false;
    }
}
