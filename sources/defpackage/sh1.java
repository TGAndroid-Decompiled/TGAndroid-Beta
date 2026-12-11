package defpackage;

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_payments;
public final class sh1 extends fgc {
    public static final int b = 0;

    static {
        fgc.h(new fgc());
    }

    @Override
    public final void b(View view, ggc ggcVar, boolean z, rhc rhcVar, whc whcVar) {
        int i;
        int i2;
        int i3;
        int i4;
        float f;
        Object obj = ggcVar.H;
        int i5 = 0;
        if (obj instanceof TL_payments.connectedBotStarRef) {
            th1 th1Var = (th1) view;
            TL_payments.connectedBotStarRef connectedbotstarref = (TL_payments.connectedBotStarRef) obj;
            boolean z2 = ggcVar.s;
            ewb ewbVar = th1Var.b;
            View view2 = th1Var.e;
            ImageView imageView = th1Var.f;
            TLRPC.User X1 = li7.s1(th1Var.a).X1(Long.valueOf(connectedbotstarref.bot_id));
            zc0 zc0Var = new zc0((ewb) null);
            zc0Var.q(X1);
            th1Var.c.g(X1, zc0Var);
            TextView textView = th1Var.h;
            textView.setText(ay3.m(rjc.r(X1), textView.getPaint().getFontMetricsInt(), false, null, 0));
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            if (connectedbotstarref.commission_permille > 0) {
                spannableStringBuilder.append((CharSequence) " d");
                wi4 wi4Var = new wi4();
                int i6 = jwb.jk;
                wi4Var.f = jwb.w0(i6, null);
                wi4Var.r = i6;
                wi4Var.s = null;
                wi4Var.n = true;
                wi4Var.w = ec.K0(connectedbotstarref.commission_permille);
                if (wi4Var.c != null) {
                    wi4Var.c = null;
                    wi4Var.a();
                }
                spannableStringBuilder.setSpan(wi4Var, 1, 2, 33);
            }
            int i7 = connectedbotstarref.duration_months;
            if (i7 == 0) {
                spannableStringBuilder.append((CharSequence) jh6.M0(2131748713, null));
            } else if (i7 >= 12 && i7 % 12 == 0) {
                spannableStringBuilder.append((CharSequence) jh6.G(i7 / 12, "Years", new Object[0]));
            } else {
                spannableStringBuilder.append((CharSequence) jh6.G(i7, "Months", new Object[0]));
            }
            th1Var.n.setText(spannableStringBuilder);
            ImageView imageView2 = th1Var.r;
            if (z2) {
                i = 0;
            } else {
                i = 8;
            }
            imageView2.setVisibility(i);
            th1Var.d.setVisibility(0);
            imageView.setVisibility(0);
            view2.setVisibility(0);
            int M = am.M(9.665f);
            if (connectedbotstarref.revoked) {
                i2 = jwb.lk;
            } else {
                i2 = jwb.jk;
            }
            ShapeDrawable K = jwb.K(M, jwb.w0(i2, ewbVar));
            if (connectedbotstarref.revoked) {
                i3 = jwb.lk;
            } else {
                i3 = jwb.jk;
            }
            dxb M2 = hxb.M(i3);
            view2.setBackground(K);
            hxb.j(view2, K, M2, null, ewbVar);
            if (connectedbotstarref.revoked) {
                i4 = 2131232216;
            } else {
                i4 = 2131232210;
            }
            imageView.setImageResource(i4);
            float f2 = 0.6f;
            if (connectedbotstarref.revoked) {
                f = 0.8f;
            } else {
                f = 0.6f;
            }
            imageView.setScaleX(f);
            if (connectedbotstarref.revoked) {
                f2 = 0.8f;
            }
            imageView.setScaleY(f2);
            th1Var.s = z;
            th1Var.setWillNotDraw(!z);
        } else if (obj instanceof TL_payments.starRefProgram) {
            th1 th1Var2 = (th1) view;
            TL_payments.starRefProgram starrefprogram = (TL_payments.starRefProgram) obj;
            boolean z3 = ggcVar.s;
            TLRPC.User X12 = li7.s1(th1Var2.a).X1(Long.valueOf(starrefprogram.bot_id));
            zc0 zc0Var2 = new zc0((ewb) null);
            zc0Var2.q(X12);
            th1Var2.c.g(X12, zc0Var2);
            th1Var2.h.setText(rjc.r(X12));
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            if (starrefprogram.commission_permille > 0) {
                spannableStringBuilder2.append((CharSequence) " d");
                wi4 wi4Var2 = new wi4();
                int i8 = jwb.jk;
                wi4Var2.f = jwb.w0(i8, null);
                wi4Var2.r = i8;
                wi4Var2.s = null;
                wi4Var2.n = true;
                wi4Var2.w = ec.K0(starrefprogram.commission_permille);
                if (wi4Var2.c != null) {
                    wi4Var2.c = null;
                    wi4Var2.a();
                }
                spannableStringBuilder2.setSpan(wi4Var2, 1, 2, 33);
            }
            int i9 = starrefprogram.duration_months;
            if (i9 == 0) {
                spannableStringBuilder2.append((CharSequence) jh6.M0(2131748713, null));
            } else if (i9 >= 12 && i9 % 12 == 0) {
                spannableStringBuilder2.append((CharSequence) jh6.G(i9 / 12, "Years", new Object[0]));
            } else {
                spannableStringBuilder2.append((CharSequence) jh6.G(i9, "Months", new Object[0]));
            }
            th1Var2.n.setText(spannableStringBuilder2);
            ImageView imageView3 = th1Var2.r;
            if (!z3) {
                i5 = 8;
            }
            imageView3.setVisibility(i5);
            th1Var2.d.setVisibility(8);
            th1Var2.f.setVisibility(8);
            th1Var2.e.setVisibility(8);
            th1Var2.s = z;
            th1Var2.setWillNotDraw(!z);
        }
    }

    @Override
    public final View d(Context context, ye9 ye9Var, int i, ewb ewbVar) {
        return new th1(i, ewbVar, context);
    }
}
