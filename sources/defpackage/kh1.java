package defpackage;

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_payments;
public final class kh1 extends qfc {
    public static final int b = 0;

    static {
        qfc.h(new qfc());
    }

    @Override
    public final void b(View view, rfc rfcVar, boolean z, ahc ahcVar, fhc fhcVar) {
        int i;
        int i2;
        int i3;
        int i4;
        float f;
        Object obj = rfcVar.H;
        int i5 = 0;
        if (obj instanceof TL_payments.connectedBotStarRef) {
            lh1 lh1Var = (lh1) view;
            TL_payments.connectedBotStarRef connectedbotstarref = (TL_payments.connectedBotStarRef) obj;
            boolean z2 = rfcVar.s;
            hvb hvbVar = lh1Var.b;
            View view2 = lh1Var.e;
            ImageView imageView = lh1Var.f;
            TLRPC.User X1 = kh7.s1(lh1Var.a).X1(Long.valueOf(connectedbotstarref.bot_id));
            pc0 pc0Var = new pc0((hvb) null);
            pc0Var.q(X1);
            lh1Var.c.g(X1, pc0Var);
            TextView textView = lh1Var.h;
            textView.setText(ux3.m(bjc.r(X1), textView.getPaint().getFontMetricsInt(), false, null, 0));
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            if (connectedbotstarref.commission_permille > 0) {
                spannableStringBuilder.append((CharSequence) " d");
                pi4 pi4Var = new pi4();
                int i6 = lvb.lk;
                pi4Var.f = lvb.v0(i6, null);
                pi4Var.r = i6;
                pi4Var.s = null;
                pi4Var.n = true;
                pi4Var.w = cc.J0(connectedbotstarref.commission_permille);
                if (pi4Var.c != null) {
                    pi4Var.c = null;
                    pi4Var.a();
                }
                spannableStringBuilder.setSpan(pi4Var, 1, 2, 33);
            }
            int i7 = connectedbotstarref.duration_months;
            if (i7 == 0) {
                spannableStringBuilder.append((CharSequence) ag6.M0(2131748729, null));
            } else if (i7 >= 12 && i7 % 12 == 0) {
                spannableStringBuilder.append((CharSequence) ag6.G(i7 / 12, "Years", new Object[0]));
            } else {
                spannableStringBuilder.append((CharSequence) ag6.G(i7, "Months", new Object[0]));
            }
            lh1Var.n.setText(spannableStringBuilder);
            ImageView imageView2 = lh1Var.r;
            if (z2) {
                i = 0;
            } else {
                i = 8;
            }
            imageView2.setVisibility(i);
            lh1Var.d.setVisibility(0);
            imageView.setVisibility(0);
            view2.setVisibility(0);
            int M = pl.M(9.665f);
            if (connectedbotstarref.revoked) {
                i2 = lvb.nk;
            } else {
                i2 = lvb.lk;
            }
            ShapeDrawable K = lvb.K(M, lvb.v0(i2, hvbVar));
            if (connectedbotstarref.revoked) {
                i3 = lvb.nk;
            } else {
                i3 = lvb.lk;
            }
            fwb M2 = jwb.M(i3);
            view2.setBackground(K);
            jwb.j(view2, K, M2, null, hvbVar);
            if (connectedbotstarref.revoked) {
                i4 = 2131232214;
            } else {
                i4 = 2131232208;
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
            lh1Var.s = z;
            lh1Var.setWillNotDraw(!z);
        } else if (obj instanceof TL_payments.starRefProgram) {
            lh1 lh1Var2 = (lh1) view;
            TL_payments.starRefProgram starrefprogram = (TL_payments.starRefProgram) obj;
            boolean z3 = rfcVar.s;
            TLRPC.User X12 = kh7.s1(lh1Var2.a).X1(Long.valueOf(starrefprogram.bot_id));
            pc0 pc0Var2 = new pc0((hvb) null);
            pc0Var2.q(X12);
            lh1Var2.c.g(X12, pc0Var2);
            lh1Var2.h.setText(bjc.r(X12));
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            if (starrefprogram.commission_permille > 0) {
                spannableStringBuilder2.append((CharSequence) " d");
                pi4 pi4Var2 = new pi4();
                int i8 = lvb.lk;
                pi4Var2.f = lvb.v0(i8, null);
                pi4Var2.r = i8;
                pi4Var2.s = null;
                pi4Var2.n = true;
                pi4Var2.w = cc.J0(starrefprogram.commission_permille);
                if (pi4Var2.c != null) {
                    pi4Var2.c = null;
                    pi4Var2.a();
                }
                spannableStringBuilder2.setSpan(pi4Var2, 1, 2, 33);
            }
            int i9 = starrefprogram.duration_months;
            if (i9 == 0) {
                spannableStringBuilder2.append((CharSequence) ag6.M0(2131748729, null));
            } else if (i9 >= 12 && i9 % 12 == 0) {
                spannableStringBuilder2.append((CharSequence) ag6.G(i9 / 12, "Years", new Object[0]));
            } else {
                spannableStringBuilder2.append((CharSequence) ag6.G(i9, "Months", new Object[0]));
            }
            lh1Var2.n.setText(spannableStringBuilder2);
            ImageView imageView3 = lh1Var2.r;
            if (!z3) {
                i5 = 8;
            }
            imageView3.setVisibility(i5);
            lh1Var2.d.setVisibility(8);
            lh1Var2.f.setVisibility(8);
            lh1Var2.e.setVisibility(8);
            lh1Var2.s = z;
            lh1Var2.setWillNotDraw(!z);
        }
    }

    @Override
    public final View d(Context context, td9 td9Var, int i, hvb hvbVar) {
        return new lh1(i, hvbVar, context);
    }
}
