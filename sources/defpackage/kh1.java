package defpackage;

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_payments;
public final class kh1 extends aec {
    public static final int b = 0;

    static {
        aec.h(new aec());
    }

    @Override
    public final void b(View view, bec becVar, boolean z, kfc kfcVar, pfc pfcVar) {
        int i;
        int i2;
        int i3;
        int i4;
        float f;
        Object obj = becVar.H;
        int i5 = 0;
        if (obj instanceof TL_payments.connectedBotStarRef) {
            lh1 lh1Var = (lh1) view;
            TL_payments.connectedBotStarRef connectedbotstarref = (TL_payments.connectedBotStarRef) obj;
            boolean z2 = becVar.s;
            rtb rtbVar = lh1Var.b;
            View view2 = lh1Var.e;
            ImageView imageView = lh1Var.f;
            TLRPC.User X1 = yg7.s1(lh1Var.a).X1(Long.valueOf(connectedbotstarref.bot_id));
            oc0 oc0Var = new oc0((rtb) null);
            oc0Var.q(X1);
            lh1Var.c.g(X1, oc0Var);
            TextView textView = lh1Var.h;
            textView.setText(sx3.m(lhc.r(X1), textView.getPaint().getFontMetricsInt(), false, null, 0));
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            if (connectedbotstarref.commission_permille > 0) {
                spannableStringBuilder.append((CharSequence) " d");
                ei4 ei4Var = new ei4();
                int i6 = wtb.lk;
                ei4Var.f = wtb.v0(i6, null);
                ei4Var.r = i6;
                ei4Var.s = null;
                ei4Var.n = true;
                ei4Var.w = cc.J0(connectedbotstarref.commission_permille);
                if (ei4Var.c != null) {
                    ei4Var.c = null;
                    ei4Var.a();
                }
                spannableStringBuilder.setSpan(ei4Var, 1, 2, 33);
            }
            int i7 = connectedbotstarref.duration_months;
            if (i7 == 0) {
                spannableStringBuilder.append((CharSequence) of6.M0(2131748729, null));
            } else if (i7 >= 12 && i7 % 12 == 0) {
                spannableStringBuilder.append((CharSequence) of6.G(i7 / 12, "Years", new Object[0]));
            } else {
                spannableStringBuilder.append((CharSequence) of6.G(i7, "Months", new Object[0]));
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
            int M = ol.M(9.665f);
            if (connectedbotstarref.revoked) {
                i2 = wtb.nk;
            } else {
                i2 = wtb.lk;
            }
            ShapeDrawable K = wtb.K(M, wtb.v0(i2, rtbVar));
            if (connectedbotstarref.revoked) {
                i3 = wtb.nk;
            } else {
                i3 = wtb.lk;
            }
            qub M2 = uub.M(i3);
            view2.setBackground(K);
            uub.j(view2, K, M2, null, rtbVar);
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
            boolean z3 = becVar.s;
            TLRPC.User X12 = yg7.s1(lh1Var2.a).X1(Long.valueOf(starrefprogram.bot_id));
            oc0 oc0Var2 = new oc0((rtb) null);
            oc0Var2.q(X12);
            lh1Var2.c.g(X12, oc0Var2);
            lh1Var2.h.setText(lhc.r(X12));
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            if (starrefprogram.commission_permille > 0) {
                spannableStringBuilder2.append((CharSequence) " d");
                ei4 ei4Var2 = new ei4();
                int i8 = wtb.lk;
                ei4Var2.f = wtb.v0(i8, null);
                ei4Var2.r = i8;
                ei4Var2.s = null;
                ei4Var2.n = true;
                ei4Var2.w = cc.J0(starrefprogram.commission_permille);
                if (ei4Var2.c != null) {
                    ei4Var2.c = null;
                    ei4Var2.a();
                }
                spannableStringBuilder2.setSpan(ei4Var2, 1, 2, 33);
            }
            int i9 = starrefprogram.duration_months;
            if (i9 == 0) {
                spannableStringBuilder2.append((CharSequence) of6.M0(2131748729, null));
            } else if (i9 >= 12 && i9 % 12 == 0) {
                spannableStringBuilder2.append((CharSequence) of6.G(i9 / 12, "Years", new Object[0]));
            } else {
                spannableStringBuilder2.append((CharSequence) of6.G(i9, "Months", new Object[0]));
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
    public final View d(Context context, lc9 lc9Var, int i, rtb rtbVar) {
        return new lh1(i, rtbVar, context);
    }
}
