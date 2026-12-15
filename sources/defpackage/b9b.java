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
public final class b9b extends hic {
    public static final int b = 0;

    static {
        hic.h(new hic());
    }

    @Override
    public final void b(View view, iic iicVar, boolean z, tjc tjcVar, yjc yjcVar) {
        String r;
        boolean z2;
        boolean z3;
        long j;
        float f;
        int i;
        c9b c9bVar = (c9b) view;
        TL_stars.StarsSubscription starsSubscription = (TL_stars.StarsSubscription) iicVar.H;
        wva wvaVar = c9bVar.d;
        mf0 mf0Var = c9bVar.c;
        ayb aybVar = c9bVar.b;
        TextView textView = c9bVar.f;
        TextView textView2 = c9bVar.e;
        TextView textView3 = c9bVar.h;
        TextView textView4 = c9bVar.n;
        long n = si3.n(starsSubscription.peer);
        c9bVar.r = !TextUtils.isEmpty(starsSubscription.title);
        int i2 = (n > 0L ? 1 : (n == 0L ? 0 : -1));
        int i3 = c9bVar.a;
        if (i2 < 0) {
            TLRPC.Chat M0 = mj7.s1(i3).M0(Long.valueOf(-n));
            ad0 ad0Var = new ad0((ayb) null);
            ad0Var.p(M0);
            mf0Var.g(M0, ad0Var);
            if (M0 != null) {
                r = M0.title;
            } else {
                r = null;
            }
            z2 = false;
        } else {
            TLRPC.User X1 = mj7.s1(i3).X1(Long.valueOf(n));
            ad0 ad0Var2 = new ad0((ayb) null);
            ad0Var2.q(X1);
            mf0Var.g(X1, ad0Var2);
            r = tlc.r(X1);
            z2 = !tlc.v(X1);
        }
        long currentTime = ConnectionsManager.getInstance(i3).getCurrentTime();
        wvaVar.l(o40.f(wvaVar, r, false, null, 0), false);
        if (!TextUtils.isEmpty(starsSubscription.title)) {
            textView2.setVisibility(0);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            if (starsSubscription.photo != null) {
                bu5 bu5Var = new bu5(14.0f, i3, textView2);
                bu5Var.a(4.0f);
                bu5Var.f = false;
                SpannableString spannableString = new SpannableString("x");
                z3 = z2;
                j = currentTime;
                spannableString.setSpan(bu5Var, 0, 1, 33);
                bu5Var.b.d0(tt5.p(n8d.c(starsSubscription.photo)), "14_14", null, null, 0, 0);
                spannableStringBuilder.append((CharSequence) spannableString).append((CharSequence) " ");
            } else {
                z3 = z2;
                j = currentTime;
            }
            spannableStringBuilder.append(o40.f(wvaVar, starsSubscription.title, false, null, 0));
            textView2.setText(spannableStringBuilder);
        } else {
            z3 = z2;
            j = currentTime;
            textView2.setVisibility(8);
        }
        if (c9bVar.r) {
            f = 13.0f;
        } else {
            f = 14.0f;
        }
        textView.setTextSize(1, f);
        int i4 = 2131744550;
        if (!starsSubscription.canceled && !starsSubscription.bot_canceled) {
            long j2 = starsSubscription.until_date;
            if (j2 < j) {
                textView.setText(ii6.a0(null, null, 2131744550, ii6.u(j2, false)));
                textView3.setVisibility(8);
                dt8.y(textView4, eyb.fk, aybVar, null, 2131744532);
            } else {
                textView.setText(ii6.a0(null, null, 2131744537, ii6.u(j2, false)));
                textView3.setVisibility(0);
                textView3.setText(k9b.c1(false, "⭐️ " + Long.toString(starsSubscription.pricing.amount), 0.8f, null));
                gzb.X(textView4, eyb.t6, aybVar);
                int i5 = starsSubscription.pricing.period;
                if (i5 == 2592000) {
                    textView4.setText(ii6.M0(2131744616, null));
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
            textView.setText(ii6.a0(null, null, i4, ii6.u(j3, false)));
            textView3.setVisibility(8);
            gzb.X(textView4, eyb.fk, aybVar);
            if (starsSubscription.bot_canceled) {
                if (z3) {
                    i = 2131744535;
                } else {
                    i = 2131744534;
                }
            } else {
                i = 2131744533;
            }
            textView4.setText(ii6.M0(i, null));
        }
        c9bVar.s = z;
        c9bVar.setWillNotDraw(!z);
    }

    @Override
    public final View d(Context context, eg9 eg9Var, int i, ayb aybVar) {
        return new c9b(i, aybVar, context);
    }

    @Override
    public final boolean e(iic iicVar, iic iicVar2) {
        Object obj = iicVar.H;
        if (obj instanceof TL_stars.StarsSubscription) {
            Object obj2 = iicVar2.H;
            if (obj2 instanceof TL_stars.StarsSubscription) {
                return TextUtils.equals(((TL_stars.StarsSubscription) obj).id, ((TL_stars.StarsSubscription) obj2).id);
            }
            return false;
        }
        return false;
    }
}
