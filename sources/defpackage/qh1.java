package defpackage;

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_payments;
public final class qh1 extends xfc {
    public static final int b = 0;

    static {
        xfc.h(new xfc());
    }

    @Override
    public final void b(View view, yfc yfcVar, boolean z, hhc hhcVar, mhc mhcVar) {
        int i;
        int i2;
        int i3;
        int i4;
        float f;
        Object obj = yfcVar.H;
        int i5 = 0;
        if (obj instanceof TL_payments.connectedBotStarRef) {
            rh1 rh1Var = (rh1) view;
            TL_payments.connectedBotStarRef connectedbotstarref = (TL_payments.connectedBotStarRef) obj;
            boolean z2 = yfcVar.s;
            nvb nvbVar = rh1Var.b;
            View view2 = rh1Var.e;
            ImageView imageView = rh1Var.f;
            TLRPC.User X1 = qh7.s1(rh1Var.a).X1(Long.valueOf(connectedbotstarref.bot_id));
            uc0 uc0Var = new uc0((nvb) null);
            uc0Var.q(X1);
            rh1Var.c.g(X1, uc0Var);
            TextView textView = rh1Var.h;
            textView.setText(yx3.m(ijc.r(X1), textView.getPaint().getFontMetricsInt(), false, null, 0));
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            if (connectedbotstarref.commission_permille > 0) {
                spannableStringBuilder.append((CharSequence) " d");
                ti4 ti4Var = new ti4();
                int i6 = svb.jk;
                ti4Var.f = svb.w0(i6, null);
                ti4Var.r = i6;
                ti4Var.s = null;
                ti4Var.n = true;
                ti4Var.w = ec.J0(connectedbotstarref.commission_permille);
                if (ti4Var.c != null) {
                    ti4Var.c = null;
                    ti4Var.a();
                }
                spannableStringBuilder.setSpan(ti4Var, 1, 2, 33);
            }
            int i7 = connectedbotstarref.duration_months;
            if (i7 == 0) {
                spannableStringBuilder.append((CharSequence) fg6.M0(2131748730, null));
            } else if (i7 >= 12 && i7 % 12 == 0) {
                spannableStringBuilder.append((CharSequence) fg6.G(i7 / 12, "Years", new Object[0]));
            } else {
                spannableStringBuilder.append((CharSequence) fg6.G(i7, "Months", new Object[0]));
            }
            rh1Var.n.setText(spannableStringBuilder);
            ImageView imageView2 = rh1Var.r;
            if (z2) {
                i = 0;
            } else {
                i = 8;
            }
            imageView2.setVisibility(i);
            rh1Var.d.setVisibility(0);
            imageView.setVisibility(0);
            view2.setVisibility(0);
            int M = ul.M(9.665f);
            if (connectedbotstarref.revoked) {
                i2 = svb.lk;
            } else {
                i2 = svb.jk;
            }
            ShapeDrawable K = svb.K(M, svb.w0(i2, nvbVar));
            if (connectedbotstarref.revoked) {
                i3 = svb.lk;
            } else {
                i3 = svb.jk;
            }
            mwb M2 = qwb.M(i3);
            view2.setBackground(K);
            qwb.j(view2, K, M2, null, nvbVar);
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
            rh1Var.s = z;
            rh1Var.setWillNotDraw(!z);
        } else if (obj instanceof TL_payments.starRefProgram) {
            rh1 rh1Var2 = (rh1) view;
            TL_payments.starRefProgram starrefprogram = (TL_payments.starRefProgram) obj;
            boolean z3 = yfcVar.s;
            TLRPC.User X12 = qh7.s1(rh1Var2.a).X1(Long.valueOf(starrefprogram.bot_id));
            uc0 uc0Var2 = new uc0((nvb) null);
            uc0Var2.q(X12);
            rh1Var2.c.g(X12, uc0Var2);
            rh1Var2.h.setText(ijc.r(X12));
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            if (starrefprogram.commission_permille > 0) {
                spannableStringBuilder2.append((CharSequence) " d");
                ti4 ti4Var2 = new ti4();
                int i8 = svb.jk;
                ti4Var2.f = svb.w0(i8, null);
                ti4Var2.r = i8;
                ti4Var2.s = null;
                ti4Var2.n = true;
                ti4Var2.w = ec.J0(starrefprogram.commission_permille);
                if (ti4Var2.c != null) {
                    ti4Var2.c = null;
                    ti4Var2.a();
                }
                spannableStringBuilder2.setSpan(ti4Var2, 1, 2, 33);
            }
            int i9 = starrefprogram.duration_months;
            if (i9 == 0) {
                spannableStringBuilder2.append((CharSequence) fg6.M0(2131748730, null));
            } else if (i9 >= 12 && i9 % 12 == 0) {
                spannableStringBuilder2.append((CharSequence) fg6.G(i9 / 12, "Years", new Object[0]));
            } else {
                spannableStringBuilder2.append((CharSequence) fg6.G(i9, "Months", new Object[0]));
            }
            rh1Var2.n.setText(spannableStringBuilder2);
            ImageView imageView3 = rh1Var2.r;
            if (!z3) {
                i5 = 8;
            }
            imageView3.setVisibility(i5);
            rh1Var2.d.setVisibility(8);
            rh1Var2.f.setVisibility(8);
            rh1Var2.e.setVisibility(8);
            rh1Var2.s = z;
            rh1Var2.setWillNotDraw(!z);
        }
    }

    @Override
    public final View d(Context context, ce9 ce9Var, int i, nvb nvbVar) {
        return new rh1(i, nvbVar, context);
    }
}
