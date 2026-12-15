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
public final class a9b extends fic {
    public static final int b = 0;

    static {
        fic.h(new fic());
    }

    @Override
    public final void b(View view, gic gicVar, boolean z, rjc rjcVar, wjc wjcVar) {
        String r;
        boolean z2;
        boolean z3;
        long j;
        float f;
        int i;
        b9b b9bVar = (b9b) view;
        TL_stars.StarsSubscription starsSubscription = (TL_stars.StarsSubscription) gicVar.H;
        vva vvaVar = b9bVar.d;
        mf0 mf0Var = b9bVar.c;
        yxb yxbVar = b9bVar.b;
        TextView textView = b9bVar.f;
        TextView textView2 = b9bVar.e;
        TextView textView3 = b9bVar.h;
        TextView textView4 = b9bVar.n;
        long n = si3.n(starsSubscription.peer);
        b9bVar.r = !TextUtils.isEmpty(starsSubscription.title);
        int i2 = (n > 0L ? 1 : (n == 0L ? 0 : -1));
        int i3 = b9bVar.a;
        if (i2 < 0) {
            TLRPC.Chat M0 = lj7.s1(i3).M0(Long.valueOf(-n));
            ad0 ad0Var = new ad0((yxb) null);
            ad0Var.p(M0);
            mf0Var.g(M0, ad0Var);
            if (M0 != null) {
                r = M0.title;
            } else {
                r = null;
            }
            z2 = false;
        } else {
            TLRPC.User X1 = lj7.s1(i3).X1(Long.valueOf(n));
            ad0 ad0Var2 = new ad0((yxb) null);
            ad0Var2.q(X1);
            mf0Var.g(X1, ad0Var2);
            r = rlc.r(X1);
            z2 = !rlc.v(X1);
        }
        long currentTime = ConnectionsManager.getInstance(i3).getCurrentTime();
        vvaVar.l(o40.f(vvaVar, r, false, null, 0), false);
        if (!TextUtils.isEmpty(starsSubscription.title)) {
            textView2.setVisibility(0);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            if (starsSubscription.photo != null) {
                au5 au5Var = new au5(14.0f, i3, textView2);
                au5Var.a(4.0f);
                au5Var.f = false;
                SpannableString spannableString = new SpannableString("x");
                z3 = z2;
                j = currentTime;
                spannableString.setSpan(au5Var, 0, 1, 33);
                au5Var.b.d0(st5.p(k8d.c(starsSubscription.photo)), "14_14", null, null, 0, 0);
                spannableStringBuilder.append((CharSequence) spannableString).append((CharSequence) " ");
            } else {
                z3 = z2;
                j = currentTime;
            }
            spannableStringBuilder.append(o40.f(vvaVar, starsSubscription.title, false, null, 0));
            textView2.setText(spannableStringBuilder);
        } else {
            z3 = z2;
            j = currentTime;
            textView2.setVisibility(8);
        }
        if (b9bVar.r) {
            f = 13.0f;
        } else {
            f = 14.0f;
        }
        textView.setTextSize(1, f);
        int i4 = 2131744550;
        if (!starsSubscription.canceled && !starsSubscription.bot_canceled) {
            long j2 = starsSubscription.until_date;
            if (j2 < j) {
                textView.setText(hi6.a0(null, null, 2131744550, hi6.u(j2, false)));
                textView3.setVisibility(8);
                ct8.y(textView4, cyb.fk, yxbVar, null, 2131744532);
            } else {
                textView.setText(hi6.a0(null, null, 2131744537, hi6.u(j2, false)));
                textView3.setVisibility(0);
                textView3.setText(j9b.c1(false, "⭐️ " + Long.toString(starsSubscription.pricing.amount), 0.8f, null));
                ezb.X(textView4, cyb.t6, yxbVar);
                int i5 = starsSubscription.pricing.period;
                if (i5 == 2592000) {
                    textView4.setText(hi6.M0(2131744616, null));
                } else if (i5 == 60) {
                    textView4.setText("per minute");
                } else if (i5 == 300) {
                    textView4.setText("per 5 minutes");
                }
            }
        } else {
            long j3 = starsSubscription.until_date;
            if (j3 >= j) {
                i4 = 2131744544;
            }
            textView.setText(hi6.a0(null, null, i4, hi6.u(j3, false)));
            textView3.setVisibility(8);
            ezb.X(textView4, cyb.fk, yxbVar);
            if (starsSubscription.bot_canceled) {
                if (z3) {
                    i = 2131744535;
                } else {
                    i = 2131744534;
                }
            } else {
                i = 2131744533;
            }
            textView4.setText(hi6.M0(i, null));
        }
        b9bVar.s = z;
        b9bVar.setWillNotDraw(!z);
    }

    @Override
    public final View d(Context context, dg9 dg9Var, int i, yxb yxbVar) {
        return new b9b(i, yxbVar, context);
    }

    @Override
    public final boolean e(gic gicVar, gic gicVar2) {
        Object obj = gicVar.H;
        if (obj instanceof TL_stars.StarsSubscription) {
            Object obj2 = gicVar2.H;
            if (obj2 instanceof TL_stars.StarsSubscription) {
                return TextUtils.equals(((TL_stars.StarsSubscription) obj).id, ((TL_stars.StarsSubscription) obj2).id);
            }
            return false;
        }
        return false;
    }
}
