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
public final class s6b extends xfc {
    public static final int b = 0;

    static {
        xfc.h(new xfc());
    }

    @Override
    public final void b(View view, yfc yfcVar, boolean z, hhc hhcVar, mhc mhcVar) {
        String r;
        boolean z2;
        boolean z3;
        long j;
        float f;
        int i;
        t6b t6bVar = (t6b) view;
        TL_stars.StarsSubscription starsSubscription = (TL_stars.StarsSubscription) yfcVar.H;
        tta ttaVar = t6bVar.d;
        gf0 gf0Var = t6bVar.c;
        nvb nvbVar = t6bVar.b;
        TextView textView = t6bVar.f;
        TextView textView2 = t6bVar.e;
        TextView textView3 = t6bVar.h;
        TextView textView4 = t6bVar.n;
        long n = ai3.n(starsSubscription.peer);
        t6bVar.r = !TextUtils.isEmpty(starsSubscription.title);
        int i2 = (n > 0L ? 1 : (n == 0L ? 0 : -1));
        int i3 = t6bVar.a;
        if (i2 < 0) {
            TLRPC.Chat M0 = qh7.s1(i3).M0(Long.valueOf(-n));
            uc0 uc0Var = new uc0((nvb) null);
            uc0Var.p(M0);
            gf0Var.g(M0, uc0Var);
            if (M0 != null) {
                r = M0.title;
            } else {
                r = null;
            }
            z2 = false;
        } else {
            TLRPC.User X1 = qh7.s1(i3).X1(Long.valueOf(n));
            uc0 uc0Var2 = new uc0((nvb) null);
            uc0Var2.q(X1);
            gf0Var.g(X1, uc0Var2);
            r = ijc.r(X1);
            z2 = !ijc.v(X1);
        }
        long currentTime = ConnectionsManager.getInstance(i3).getCurrentTime();
        ttaVar.l(f10.f(ttaVar, r, false, null, 0), false);
        if (!TextUtils.isEmpty(starsSubscription.title)) {
            textView2.setVisibility(0);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            if (starsSubscription.photo != null) {
                as5 as5Var = new as5(14.0f, i3, textView2);
                as5Var.a(4.0f);
                as5Var.f = false;
                SpannableString spannableString = new SpannableString("x");
                z3 = z2;
                j = currentTime;
                spannableString.setSpan(as5Var, 0, 1, 33);
                as5Var.b.d0(sr5.p(x5d.c(starsSubscription.photo)), "14_14", null, null, 0, 0);
                spannableStringBuilder.append((CharSequence) spannableString).append((CharSequence) " ");
            } else {
                z3 = z2;
                j = currentTime;
            }
            spannableStringBuilder.append(f10.f(ttaVar, starsSubscription.title, false, null, 0));
            textView2.setText(spannableStringBuilder);
        } else {
            z3 = z2;
            j = currentTime;
            textView2.setVisibility(8);
        }
        if (t6bVar.r) {
            f = 13.0f;
        } else {
            f = 14.0f;
        }
        textView.setTextSize(1, f);
        int i4 = 2131744589;
        if (!starsSubscription.canceled && !starsSubscription.bot_canceled) {
            long j2 = starsSubscription.until_date;
            if (j2 < j) {
                textView.setText(fg6.a0(null, null, 2131744589, fg6.u(j2, false)));
                textView3.setVisibility(8);
                er8.x(textView4, svb.lk, nvbVar, null, 2131744571);
            } else {
                textView.setText(fg6.a0(null, null, 2131744576, fg6.u(j2, false)));
                textView3.setVisibility(0);
                textView3.setText(c7b.b1(false, "⭐️ " + Long.toString(starsSubscription.pricing.amount), 0.8f, null));
                qwb.X(textView4, svb.z6, nvbVar);
                int i5 = starsSubscription.pricing.period;
                if (i5 == 2592000) {
                    textView4.setText(fg6.M0(2131744655, null));
                } else if (i5 == 60) {
                    textView4.setText("per minute");
                } else if (i5 == 300) {
                    textView4.setText("per 5 minutes");
                }
            }
        } else {
            long j3 = starsSubscription.until_date;
            if (j3 >= j) {
                i4 = 2131744583;
            }
            textView.setText(fg6.a0(null, null, i4, fg6.u(j3, false)));
            textView3.setVisibility(8);
            qwb.X(textView4, svb.lk, nvbVar);
            if (starsSubscription.bot_canceled) {
                if (z3) {
                    i = 2131744574;
                } else {
                    i = 2131744573;
                }
            } else {
                i = 2131744572;
            }
            textView4.setText(fg6.M0(i, null));
        }
        t6bVar.s = z;
        t6bVar.setWillNotDraw(!z);
    }

    @Override
    public final View d(Context context, ce9 ce9Var, int i, nvb nvbVar) {
        return new t6b(i, nvbVar, context);
    }

    @Override
    public final boolean e(yfc yfcVar, yfc yfcVar2) {
        Object obj = yfcVar.H;
        if (obj instanceof TL_stars.StarsSubscription) {
            Object obj2 = yfcVar2.H;
            if (obj2 instanceof TL_stars.StarsSubscription) {
                return TextUtils.equals(((TL_stars.StarsSubscription) obj).id, ((TL_stars.StarsSubscription) obj2).id);
            }
            return false;
        }
        return false;
    }
}
