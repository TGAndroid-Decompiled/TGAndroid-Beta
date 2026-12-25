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
public final class vhb extends xrc {
    public static final int b = 0;

    static {
        xrc.h(new xrc());
    }

    @Override
    public final void b(View view, yrc yrcVar, boolean z, jtc jtcVar, ptc ptcVar) {
        String r;
        boolean z2;
        boolean z3;
        long j;
        float f;
        int i;
        whb whbVar = (whb) view;
        TL_stars.StarsSubscription starsSubscription = (TL_stars.StarsSubscription) yrcVar.H;
        q4b q4bVar = whbVar.d;
        yg0 yg0Var = whbVar.c;
        z6c z6cVar = whbVar.b;
        TextView textView = whbVar.f;
        TextView textView2 = whbVar.e;
        TextView textView3 = whbVar.h;
        TextView textView4 = whbVar.n;
        long n = im3.n(starsSubscription.peer);
        whbVar.r = !TextUtils.isEmpty(starsSubscription.title);
        int i2 = (n > 0L ? 1 : (n == 0L ? 0 : -1));
        int i3 = whbVar.a;
        if (i2 < 0) {
            TLRPC.Chat O0 = cq7.w1(i3).O0(Long.valueOf(-n));
            le0 le0Var = new le0((z6c) null);
            le0Var.p(O0);
            yg0Var.g(O0, le0Var);
            if (O0 != null) {
                r = O0.title;
            } else {
                r = null;
            }
            z2 = false;
        } else {
            TLRPC.User b2 = cq7.w1(i3).b2(Long.valueOf(n));
            le0 le0Var2 = new le0((z6c) null);
            le0Var2.q(b2);
            yg0Var.g(b2, le0Var2);
            r = lvc.r(b2);
            z2 = !lvc.v(b2);
        }
        long currentTime = ConnectionsManager.getInstance(i3).getCurrentTime();
        q4bVar.l(y50.f(q4bVar, r, false, null, 0), false);
        if (!TextUtils.isEmpty(starsSubscription.title)) {
            textView2.setVisibility(0);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            if (starsSubscription.photo != null) {
                a06 a06Var = new a06(14.0f, i3, textView2);
                a06Var.a(4.0f);
                a06Var.f = false;
                SpannableString spannableString = new SpannableString("x");
                z3 = z2;
                j = currentTime;
                spannableString.setSpan(a06Var, 0, 1, 33);
                a06Var.b.c0(tz5.p(bkd.c(starsSubscription.photo)), "14_14", null, null, 0, 0);
                spannableStringBuilder.append((CharSequence) spannableString).append((CharSequence) " ");
            } else {
                z3 = z2;
                j = currentTime;
            }
            spannableStringBuilder.append(y50.f(q4bVar, starsSubscription.title, false, null, 0));
            textView2.setText(spannableStringBuilder);
        } else {
            z3 = z2;
            j = currentTime;
            textView2.setVisibility(8);
        }
        if (whbVar.r) {
            f = 13.0f;
        } else {
            f = 14.0f;
        }
        textView.setTextSize(1, f);
        int i4 = 2131744443;
        if (!starsSubscription.canceled && !starsSubscription.bot_canceled) {
            long j2 = starsSubscription.until_date;
            if (j2 < j) {
                textView.setText(uo6.a0(null, null, 2131744443, uo6.u(j2, false)));
                textView3.setVisibility(8);
                k09.y(textView4, d7c.fk, z6cVar, null, 2131744425);
            } else {
                textView.setText(uo6.a0(null, null, 2131744430, uo6.u(j2, false)));
                textView3.setVisibility(0);
                textView3.setText(eib.j1(false, "⭐️ " + Long.toString(starsSubscription.pricing.amount), 0.8f, null));
                f8c.X(textView4, d7c.t6, z6cVar);
                int i5 = starsSubscription.pricing.period;
                if (i5 == 2592000) {
                    textView4.setText(uo6.M0(2131744509, null));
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
            textView.setText(uo6.a0(null, null, i4, uo6.u(j3, false)));
            textView3.setVisibility(8);
            f8c.X(textView4, d7c.fk, z6cVar);
            if (starsSubscription.bot_canceled) {
                if (z3) {
                    i = 2131744428;
                } else {
                    i = 2131744427;
                }
            } else {
                i = 2131744426;
            }
            textView4.setText(uo6.M0(i, null));
        }
        whbVar.s = z;
        whbVar.setWillNotDraw(!z);
    }

    @Override
    public final View d(Context context, un9 un9Var, int i, z6c z6cVar) {
        return new whb(i, z6cVar, context);
    }

    @Override
    public final boolean e(yrc yrcVar, yrc yrcVar2) {
        Object obj = yrcVar.H;
        if (obj instanceof TL_stars.StarsSubscription) {
            Object obj2 = yrcVar2.H;
            if (obj2 instanceof TL_stars.StarsSubscription) {
                return TextUtils.equals(((TL_stars.StarsSubscription) obj).id, ((TL_stars.StarsSubscription) obj2).id);
            }
            return false;
        }
        return false;
    }
}
