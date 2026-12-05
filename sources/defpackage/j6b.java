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
public final class j6b extends qfc {
    public static final int b = 0;

    static {
        qfc.h(new qfc());
    }

    @Override
    public final void b(View view, rfc rfcVar, boolean z, ahc ahcVar, fhc fhcVar) {
        String r;
        boolean z2;
        boolean z3;
        long j;
        float f;
        int i;
        k6b k6bVar = (k6b) view;
        TL_stars.StarsSubscription starsSubscription = (TL_stars.StarsSubscription) rfcVar.H;
        gta gtaVar = k6bVar.d;
        bf0 bf0Var = k6bVar.c;
        hvb hvbVar = k6bVar.b;
        TextView textView = k6bVar.f;
        TextView textView2 = k6bVar.e;
        TextView textView3 = k6bVar.h;
        TextView textView4 = k6bVar.n;
        long n = uh3.n(starsSubscription.peer);
        k6bVar.r = !TextUtils.isEmpty(starsSubscription.title);
        int i2 = (n > 0L ? 1 : (n == 0L ? 0 : -1));
        int i3 = k6bVar.a;
        if (i2 < 0) {
            TLRPC.Chat M0 = kh7.s1(i3).M0(Long.valueOf(-n));
            pc0 pc0Var = new pc0((hvb) null);
            pc0Var.p(M0);
            bf0Var.g(M0, pc0Var);
            if (M0 != null) {
                r = M0.title;
            } else {
                r = null;
            }
            z2 = false;
        } else {
            TLRPC.User X1 = kh7.s1(i3).X1(Long.valueOf(n));
            pc0 pc0Var2 = new pc0((hvb) null);
            pc0Var2.q(X1);
            bf0Var.g(X1, pc0Var2);
            r = bjc.r(X1);
            z2 = !bjc.v(X1);
        }
        long currentTime = ConnectionsManager.getInstance(i3).getCurrentTime();
        gtaVar.l(a10.f(gtaVar, r, false, null, 0), false);
        if (!TextUtils.isEmpty(starsSubscription.title)) {
            textView2.setVisibility(0);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            if (starsSubscription.photo != null) {
                tr5 tr5Var = new tr5(14.0f, i3, textView2);
                tr5Var.a(4.0f);
                tr5Var.f = false;
                SpannableString spannableString = new SpannableString("x");
                z3 = z2;
                j = currentTime;
                spannableString.setSpan(tr5Var, 0, 1, 33);
                tr5Var.b.d0(lr5.p(q5d.c(starsSubscription.photo)), "14_14", null, null, 0, 0);
                spannableStringBuilder.append((CharSequence) spannableString).append((CharSequence) " ");
            } else {
                z3 = z2;
                j = currentTime;
            }
            spannableStringBuilder.append(a10.f(gtaVar, starsSubscription.title, false, null, 0));
            textView2.setText(spannableStringBuilder);
        } else {
            z3 = z2;
            j = currentTime;
            textView2.setVisibility(8);
        }
        if (k6bVar.r) {
            f = 13.0f;
        } else {
            f = 14.0f;
        }
        textView.setTextSize(1, f);
        int i4 = 2131744588;
        if (!starsSubscription.canceled && !starsSubscription.bot_canceled) {
            long j2 = starsSubscription.until_date;
            if (j2 < j) {
                textView.setText(ag6.a0(null, null, 2131744588, ag6.u(j2, false)));
                textView3.setVisibility(8);
                xq8.x(textView4, lvb.nk, hvbVar, null, 2131744570);
            } else {
                textView.setText(ag6.a0(null, null, 2131744575, ag6.u(j2, false)));
                textView3.setVisibility(0);
                textView3.setText(t6b.b1(false, "⭐️ " + Long.toString(starsSubscription.pricing.amount), 0.8f, null));
                jwb.X(textView4, lvb.z6, hvbVar);
                int i5 = starsSubscription.pricing.period;
                if (i5 == 2592000) {
                    textView4.setText(ag6.M0(2131744654, null));
                } else if (i5 == 60) {
                    textView4.setText("per minute");
                } else if (i5 == 300) {
                    textView4.setText("per 5 minutes");
                }
            }
        } else {
            long j3 = starsSubscription.until_date;
            if (j3 >= j) {
                i4 = 2131744582;
            }
            textView.setText(ag6.a0(null, null, i4, ag6.u(j3, false)));
            textView3.setVisibility(8);
            jwb.X(textView4, lvb.nk, hvbVar);
            if (starsSubscription.bot_canceled) {
                if (z3) {
                    i = 2131744573;
                } else {
                    i = 2131744572;
                }
            } else {
                i = 2131744571;
            }
            textView4.setText(ag6.M0(i, null));
        }
        k6bVar.s = z;
        k6bVar.setWillNotDraw(!z);
    }

    @Override
    public final View d(Context context, td9 td9Var, int i, hvb hvbVar) {
        return new k6b(i, hvbVar, context);
    }

    @Override
    public final boolean e(rfc rfcVar, rfc rfcVar2) {
        Object obj = rfcVar.H;
        if (obj instanceof TL_stars.StarsSubscription) {
            Object obj2 = rfcVar2.H;
            if (obj2 instanceof TL_stars.StarsSubscription) {
                return TextUtils.equals(((TL_stars.StarsSubscription) obj).id, ((TL_stars.StarsSubscription) obj2).id);
            }
            return false;
        }
        return false;
    }
}
