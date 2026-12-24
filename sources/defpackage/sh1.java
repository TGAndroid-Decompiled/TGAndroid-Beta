package defpackage;

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_payments;
public final class sh1 extends xkc {
    public static final int b = 0;

    static {
        xkc.h(new xkc());
    }

    @Override
    public final void b(View view, ykc ykcVar, boolean z, jmc jmcVar, pmc pmcVar) {
        int i;
        int i2;
        int i3;
        int i4;
        float f;
        Object obj = ykcVar.H;
        int i5 = 0;
        if (obj instanceof TL_payments.connectedBotStarRef) {
            th1 th1Var = (th1) view;
            TL_payments.connectedBotStarRef connectedbotstarref = (TL_payments.connectedBotStarRef) obj;
            boolean z2 = ykcVar.s;
            k0c k0cVar = th1Var.b;
            View view2 = th1Var.e;
            ImageView imageView = th1Var.f;
            TLRPC.User Z1 = pk7.u1(th1Var.a).Z1(Long.valueOf(connectedbotstarref.bot_id));
            ad0 ad0Var = new ad0((k0c) null);
            ad0Var.q(Z1);
            th1Var.c.g(Z1, ad0Var);
            TextView textView = th1Var.h;
            textView.setText(sy3.m(moc.r(Z1), textView.getPaint().getFontMetricsInt(), false, null, 0));
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            if (connectedbotstarref.commission_permille > 0) {
                spannableStringBuilder.append((CharSequence) " d");
                ij4 ij4Var = new ij4();
                int i6 = p0c.dk;
                ij4Var.f = p0c.u0(i6, null);
                ij4Var.r = i6;
                ij4Var.s = null;
                ij4Var.n = true;
                ij4Var.w = fc.K0(connectedbotstarref.commission_permille);
                if (ij4Var.c != null) {
                    ij4Var.c = null;
                    ij4Var.a();
                }
                spannableStringBuilder.setSpan(ij4Var, 1, 2, 33);
            }
            int i7 = connectedbotstarref.duration_months;
            if (i7 == 0) {
                spannableStringBuilder.append((CharSequence) wi6.M0(2131748655, null));
            } else if (i7 >= 12 && i7 % 12 == 0) {
                spannableStringBuilder.append((CharSequence) wi6.G(i7 / 12, "Years", new Object[0]));
            } else {
                spannableStringBuilder.append((CharSequence) wi6.G(i7, "Months", new Object[0]));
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
            int M = bm.M(9.665f);
            if (connectedbotstarref.revoked) {
                i2 = p0c.fk;
            } else {
                i2 = p0c.dk;
            }
            ShapeDrawable I = p0c.I(M, p0c.u0(i2, k0cVar));
            if (connectedbotstarref.revoked) {
                i3 = p0c.fk;
            } else {
                i3 = p0c.dk;
            }
            n1c M2 = r1c.M(i3);
            view2.setBackground(I);
            r1c.j(view2, I, M2, null, k0cVar);
            if (connectedbotstarref.revoked) {
                i4 = 2131232220;
            } else {
                i4 = 2131232214;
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
            boolean z3 = ykcVar.s;
            TLRPC.User Z12 = pk7.u1(th1Var2.a).Z1(Long.valueOf(starrefprogram.bot_id));
            ad0 ad0Var2 = new ad0((k0c) null);
            ad0Var2.q(Z12);
            th1Var2.c.g(Z12, ad0Var2);
            th1Var2.h.setText(moc.r(Z12));
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            if (starrefprogram.commission_permille > 0) {
                spannableStringBuilder2.append((CharSequence) " d");
                ij4 ij4Var2 = new ij4();
                int i8 = p0c.dk;
                ij4Var2.f = p0c.u0(i8, null);
                ij4Var2.r = i8;
                ij4Var2.s = null;
                ij4Var2.n = true;
                ij4Var2.w = fc.K0(starrefprogram.commission_permille);
                if (ij4Var2.c != null) {
                    ij4Var2.c = null;
                    ij4Var2.a();
                }
                spannableStringBuilder2.setSpan(ij4Var2, 1, 2, 33);
            }
            int i9 = starrefprogram.duration_months;
            if (i9 == 0) {
                spannableStringBuilder2.append((CharSequence) wi6.M0(2131748655, null));
            } else if (i9 >= 12 && i9 % 12 == 0) {
                spannableStringBuilder2.append((CharSequence) wi6.G(i9 / 12, "Years", new Object[0]));
            } else {
                spannableStringBuilder2.append((CharSequence) wi6.G(i9, "Months", new Object[0]));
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
    public final View d(Context context, bi9 bi9Var, int i, k0c k0cVar) {
        return new th1(i, k0cVar, context);
    }
}
