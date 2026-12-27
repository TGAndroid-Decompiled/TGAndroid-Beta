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
public final class nib extends kce {
    public static final int b = 0;

    static {
        kce.h(new kce());
    }

    @Override
    public final void b(View view, lce lceVar, boolean z, wde wdeVar, cee ceeVar) {
        String r;
        boolean z2;
        boolean z3;
        long j;
        float f;
        int i;
        oib oibVar = (oib) view;
        TL_stars.StarsSubscription starsSubscription = (TL_stars.StarsSubscription) lceVar.H;
        i5b i5bVar = oibVar.d;
        vg0 vg0Var = oibVar.c;
        krd krdVar = oibVar.b;
        TextView textView = oibVar.f;
        TextView textView2 = oibVar.e;
        TextView textView3 = oibVar.h;
        TextView textView4 = oibVar.n;
        long n = dm3.n(starsSubscription.peer);
        oibVar.r = !TextUtils.isEmpty(starsSubscription.title);
        int i2 = (n > 0L ? 1 : (n == 0L ? 0 : -1));
        int i3 = oibVar.a;
        if (i2 < 0) {
            TLRPC.Chat O0 = kq7.w1(i3).O0(Long.valueOf(-n));
            je0 je0Var = new je0((krd) null);
            je0Var.p(O0);
            vg0Var.g(O0, je0Var);
            if (O0 != null) {
                r = O0.title;
            } else {
                r = null;
            }
            z2 = false;
        } else {
            TLRPC.User b2 = kq7.w1(i3).b2(Long.valueOf(n));
            je0 je0Var2 = new je0((krd) null);
            je0Var2.q(b2);
            vg0Var.g(b2, je0Var2);
            r = zfe.r(b2);
            z2 = !zfe.v(b2);
        }
        long currentTime = ConnectionsManager.getInstance(i3).getCurrentTime();
        i5bVar.l(w50.f(i5bVar, r, false, null, 0), false);
        if (!TextUtils.isEmpty(starsSubscription.title)) {
            textView2.setVisibility(0);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            if (starsSubscription.photo != null) {
                wz5 wz5Var = new wz5(14.0f, i3, textView2);
                wz5Var.a(4.0f);
                wz5Var.f = false;
                SpannableString spannableString = new SpannableString("x");
                z3 = z2;
                j = currentTime;
                spannableString.setSpan(wz5Var, 0, 1, 33);
                wz5Var.b.c0(oz5.p(r4f.c(starsSubscription.photo)), "14_14", null, null, 0, 0);
                spannableStringBuilder.append((CharSequence) spannableString).append((CharSequence) " ");
            } else {
                z3 = z2;
                j = currentTime;
            }
            spannableStringBuilder.append(w50.f(i5bVar, starsSubscription.title, false, null, 0));
            textView2.setText(spannableStringBuilder);
        } else {
            z3 = z2;
            j = currentTime;
            textView2.setVisibility(8);
        }
        if (oibVar.r) {
            f = 13.0f;
        } else {
            f = 14.0f;
        }
        textView.setTextSize(1, f);
        int i4 = 2131744443;
        if (!starsSubscription.canceled && !starsSubscription.bot_canceled) {
            long j2 = starsSubscription.until_date;
            if (j2 < j) {
                textView.setText(qo6.a0(null, null, 2131744443, qo6.u(j2, false)));
                textView3.setVisibility(8);
                g19.y(textView4, ord.fk, krdVar, null, 2131744425);
            } else {
                textView.setText(qo6.a0(null, null, 2131744430, qo6.u(j2, false)));
                textView3.setVisibility(0);
                textView3.setText(wib.j1(false, "⭐️ " + Long.toString(starsSubscription.pricing.amount), 0.8f, null));
                qsd.X(textView4, ord.t6, krdVar);
                int i5 = starsSubscription.pricing.period;
                if (i5 == 2592000) {
                    textView4.setText(qo6.M0(2131744509, null));
                } else if (i5 == 60) {
                    textView4.setText("per minute");
                } else if (i5 == 300) {
                    textView4.setText("per 5 minutes");
                }
            }
        } else {
            long j3 = starsSubscription.until_date;
            if (j3 >= j) {
                i4 = 2131744437;
            }
            textView.setText(qo6.a0(null, null, i4, qo6.u(j3, false)));
            textView3.setVisibility(8);
            qsd.X(textView4, ord.fk, krdVar);
            if (starsSubscription.bot_canceled) {
                if (z3) {
                    i = 2131744428;
                } else {
                    i = 2131744427;
                }
            } else {
                i = 2131744426;
            }
            textView4.setText(qo6.M0(i, null));
        }
        oibVar.s = z;
        oibVar.setWillNotDraw(!z);
    }

    @Override
    public final View d(Context context, oo9 oo9Var, int i, krd krdVar) {
        return new oib(i, krdVar, context);
    }

    @Override
    public final boolean e(lce lceVar, lce lceVar2) {
        Object obj = lceVar.H;
        if (obj instanceof TL_stars.StarsSubscription) {
            Object obj2 = lceVar2.H;
            if (obj2 instanceof TL_stars.StarsSubscription) {
                return TextUtils.equals(((TL_stars.StarsSubscription) obj).id, ((TL_stars.StarsSubscription) obj2).id);
            }
            return false;
        }
        return false;
    }
}
