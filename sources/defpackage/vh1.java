package defpackage;

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_payments;
public final class vh1 extends fic {
    public static final int b = 0;

    static {
        fic.h(new fic());
    }

    @Override
    public final void b(View view, gic gicVar, boolean z, rjc rjcVar, wjc wjcVar) {
        int i;
        int i2;
        int i3;
        int i4;
        float f;
        Object obj = gicVar.H;
        int i5 = 0;
        if (obj instanceof TL_payments.connectedBotStarRef) {
            wh1 wh1Var = (wh1) view;
            TL_payments.connectedBotStarRef connectedbotstarref = (TL_payments.connectedBotStarRef) obj;
            boolean z2 = gicVar.s;
            yxb yxbVar = wh1Var.b;
            View view2 = wh1Var.e;
            ImageView imageView = wh1Var.f;
            TLRPC.User X1 = lj7.s1(wh1Var.a).X1(Long.valueOf(connectedbotstarref.bot_id));
            ad0 ad0Var = new ad0((yxb) null);
            ad0Var.q(X1);
            wh1Var.c.g(X1, ad0Var);
            TextView textView = wh1Var.h;
            textView.setText(qy3.m(rlc.r(X1), textView.getPaint().getFontMetricsInt(), false, null, 0));
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            if (connectedbotstarref.commission_permille > 0) {
                spannableStringBuilder.append((CharSequence) " d");
                kj4 kj4Var = new kj4();
                int i6 = cyb.dk;
                kj4Var.f = cyb.u0(i6, null);
                kj4Var.r = i6;
                kj4Var.s = null;
                kj4Var.n = true;
                kj4Var.w = fc.K0(connectedbotstarref.commission_permille);
                if (kj4Var.c != null) {
                    kj4Var.c = null;
                    kj4Var.a();
                }
                spannableStringBuilder.setSpan(kj4Var, 1, 2, 33);
            }
            int i7 = connectedbotstarref.duration_months;
            if (i7 == 0) {
                spannableStringBuilder.append((CharSequence) hi6.M0(2131748704, null));
            } else if (i7 >= 12 && i7 % 12 == 0) {
                spannableStringBuilder.append((CharSequence) hi6.G(i7 / 12, "Years", new Object[0]));
            } else {
                spannableStringBuilder.append((CharSequence) hi6.G(i7, "Months", new Object[0]));
            }
            wh1Var.n.setText(spannableStringBuilder);
            ImageView imageView2 = wh1Var.r;
            if (z2) {
                i = 0;
            } else {
                i = 8;
            }
            imageView2.setVisibility(i);
            wh1Var.d.setVisibility(0);
            imageView.setVisibility(0);
            view2.setVisibility(0);
            int M = bm.M(9.665f);
            if (connectedbotstarref.revoked) {
                i2 = cyb.fk;
            } else {
                i2 = cyb.dk;
            }
            ShapeDrawable H = cyb.H(M, cyb.u0(i2, yxbVar));
            if (connectedbotstarref.revoked) {
                i3 = cyb.fk;
            } else {
                i3 = cyb.dk;
            }
            azb M2 = ezb.M(i3);
            view2.setBackground(H);
            ezb.j(view2, H, M2, null, yxbVar);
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
            wh1Var.s = z;
            wh1Var.setWillNotDraw(!z);
        } else if (obj instanceof TL_payments.starRefProgram) {
            wh1 wh1Var2 = (wh1) view;
            TL_payments.starRefProgram starrefprogram = (TL_payments.starRefProgram) obj;
            boolean z3 = gicVar.s;
            TLRPC.User X12 = lj7.s1(wh1Var2.a).X1(Long.valueOf(starrefprogram.bot_id));
            ad0 ad0Var2 = new ad0((yxb) null);
            ad0Var2.q(X12);
            wh1Var2.c.g(X12, ad0Var2);
            wh1Var2.h.setText(rlc.r(X12));
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            if (starrefprogram.commission_permille > 0) {
                spannableStringBuilder2.append((CharSequence) " d");
                kj4 kj4Var2 = new kj4();
                int i8 = cyb.dk;
                kj4Var2.f = cyb.u0(i8, null);
                kj4Var2.r = i8;
                kj4Var2.s = null;
                kj4Var2.n = true;
                kj4Var2.w = fc.K0(starrefprogram.commission_permille);
                if (kj4Var2.c != null) {
                    kj4Var2.c = null;
                    kj4Var2.a();
                }
                spannableStringBuilder2.setSpan(kj4Var2, 1, 2, 33);
            }
            int i9 = starrefprogram.duration_months;
            if (i9 == 0) {
                spannableStringBuilder2.append((CharSequence) hi6.M0(2131748704, null));
            } else if (i9 >= 12 && i9 % 12 == 0) {
                spannableStringBuilder2.append((CharSequence) hi6.G(i9 / 12, "Years", new Object[0]));
            } else {
                spannableStringBuilder2.append((CharSequence) hi6.G(i9, "Months", new Object[0]));
            }
            wh1Var2.n.setText(spannableStringBuilder2);
            ImageView imageView3 = wh1Var2.r;
            if (!z3) {
                i5 = 8;
            }
            imageView3.setVisibility(i5);
            wh1Var2.d.setVisibility(8);
            wh1Var2.f.setVisibility(8);
            wh1Var2.e.setVisibility(8);
            wh1Var2.s = z;
            wh1Var2.setWillNotDraw(!z);
        }
    }

    @Override
    public final View d(Context context, dg9 dg9Var, int i, yxb yxbVar) {
        return new wh1(i, yxbVar, context);
    }
}
