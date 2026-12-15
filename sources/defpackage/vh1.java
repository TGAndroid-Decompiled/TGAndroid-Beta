package defpackage;

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_payments;
public final class vh1 extends hic {
    public static final int b = 0;

    static {
        hic.h(new hic());
    }

    @Override
    public final void b(View view, iic iicVar, boolean z, tjc tjcVar, yjc yjcVar) {
        int i;
        int i2;
        int i3;
        int i4;
        float f;
        Object obj = iicVar.H;
        int i5 = 0;
        if (obj instanceof TL_payments.connectedBotStarRef) {
            wh1 wh1Var = (wh1) view;
            TL_payments.connectedBotStarRef connectedbotstarref = (TL_payments.connectedBotStarRef) obj;
            boolean z2 = iicVar.s;
            ayb aybVar = wh1Var.b;
            View view2 = wh1Var.e;
            ImageView imageView = wh1Var.f;
            TLRPC.User X1 = mj7.s1(wh1Var.a).X1(Long.valueOf(connectedbotstarref.bot_id));
            ad0 ad0Var = new ad0((ayb) null);
            ad0Var.q(X1);
            wh1Var.c.g(X1, ad0Var);
            TextView textView = wh1Var.h;
            textView.setText(ry3.m(tlc.r(X1), textView.getPaint().getFontMetricsInt(), false, null, 0));
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            if (connectedbotstarref.commission_permille > 0) {
                spannableStringBuilder.append((CharSequence) " d");
                lj4 lj4Var = new lj4();
                int i6 = eyb.dk;
                lj4Var.f = eyb.u0(i6, null);
                lj4Var.r = i6;
                lj4Var.s = null;
                lj4Var.n = true;
                lj4Var.w = fc.K0(connectedbotstarref.commission_permille);
                if (lj4Var.c != null) {
                    lj4Var.c = null;
                    lj4Var.a();
                }
                spannableStringBuilder.setSpan(lj4Var, 1, 2, 33);
            }
            int i7 = connectedbotstarref.duration_months;
            if (i7 == 0) {
                spannableStringBuilder.append((CharSequence) ii6.M0(2131748704, null));
            } else if (i7 >= 12 && i7 % 12 == 0) {
                spannableStringBuilder.append((CharSequence) ii6.G(i7 / 12, "Years", new Object[0]));
            } else {
                spannableStringBuilder.append((CharSequence) ii6.G(i7, "Months", new Object[0]));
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
                i2 = eyb.fk;
            } else {
                i2 = eyb.dk;
            }
            ShapeDrawable H = eyb.H(M, eyb.u0(i2, aybVar));
            if (connectedbotstarref.revoked) {
                i3 = eyb.fk;
            } else {
                i3 = eyb.dk;
            }
            czb M2 = gzb.M(i3);
            view2.setBackground(H);
            gzb.j(view2, H, M2, null, aybVar);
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
            boolean z3 = iicVar.s;
            TLRPC.User X12 = mj7.s1(wh1Var2.a).X1(Long.valueOf(starrefprogram.bot_id));
            ad0 ad0Var2 = new ad0((ayb) null);
            ad0Var2.q(X12);
            wh1Var2.c.g(X12, ad0Var2);
            wh1Var2.h.setText(tlc.r(X12));
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            if (starrefprogram.commission_permille > 0) {
                spannableStringBuilder2.append((CharSequence) " d");
                lj4 lj4Var2 = new lj4();
                int i8 = eyb.dk;
                lj4Var2.f = eyb.u0(i8, null);
                lj4Var2.r = i8;
                lj4Var2.s = null;
                lj4Var2.n = true;
                lj4Var2.w = fc.K0(starrefprogram.commission_permille);
                if (lj4Var2.c != null) {
                    lj4Var2.c = null;
                    lj4Var2.a();
                }
                spannableStringBuilder2.setSpan(lj4Var2, 1, 2, 33);
            }
            int i9 = starrefprogram.duration_months;
            if (i9 == 0) {
                spannableStringBuilder2.append((CharSequence) ii6.M0(2131748704, null));
            } else if (i9 >= 12 && i9 % 12 == 0) {
                spannableStringBuilder2.append((CharSequence) ii6.G(i9 / 12, "Years", new Object[0]));
            } else {
                spannableStringBuilder2.append((CharSequence) ii6.G(i9, "Months", new Object[0]));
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
    public final View d(Context context, eg9 eg9Var, int i, ayb aybVar) {
        return new wh1(i, aybVar, context);
    }
}
