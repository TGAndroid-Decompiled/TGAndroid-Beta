package defpackage;

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_payments;
public final class lg1 extends zbc {
    public static final int b = 0;

    static {
        zbc.h(new zbc());
    }

    @Override
    public final void b(View view, acc accVar, boolean z, jdc jdcVar, odc odcVar) {
        int i;
        int i2;
        int i3;
        int i4;
        float f;
        Object obj = accVar.H;
        int i5 = 0;
        if (obj instanceof TL_payments.connectedBotStarRef) {
            mg1 mg1Var = (mg1) view;
            TL_payments.connectedBotStarRef connectedbotstarref = (TL_payments.connectedBotStarRef) obj;
            boolean z2 = accVar.s;
            trb trbVar = mg1Var.b;
            View view2 = mg1Var.e;
            ImageView imageView = mg1Var.f;
            TLRPC.User X1 = ef7.s1(mg1Var.a).X1(Long.valueOf(connectedbotstarref.bot_id));
            rb0 rb0Var = new rb0((trb) null);
            rb0Var.q(X1);
            mg1Var.c.g(X1, rb0Var);
            TextView textView = mg1Var.h;
            textView.setText(bw3.m(jfc.r(X1), textView.getPaint().getFontMetricsInt(), false, null, 0));
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            if (connectedbotstarref.commission_permille > 0) {
                spannableStringBuilder.append((CharSequence) " d");
                og4 og4Var = new og4();
                int i6 = xrb.lk;
                og4Var.f = xrb.v0(i6, null);
                og4Var.r = i6;
                og4Var.s = null;
                og4Var.n = true;
                og4Var.w = cc.I0(connectedbotstarref.commission_permille);
                if (og4Var.c != null) {
                    og4Var.c = null;
                    og4Var.a();
                }
                spannableStringBuilder.setSpan(og4Var, 1, 2, 33);
            }
            int i7 = connectedbotstarref.duration_months;
            if (i7 == 0) {
                spannableStringBuilder.append((CharSequence) xd6.M0(2131748732, null));
            } else if (i7 >= 12 && i7 % 12 == 0) {
                spannableStringBuilder.append((CharSequence) xd6.G(i7 / 12, "Years", new Object[0]));
            } else {
                spannableStringBuilder.append((CharSequence) xd6.G(i7, "Months", new Object[0]));
            }
            mg1Var.n.setText(spannableStringBuilder);
            ImageView imageView2 = mg1Var.r;
            if (z2) {
                i = 0;
            } else {
                i = 8;
            }
            imageView2.setVisibility(i);
            mg1Var.d.setVisibility(0);
            imageView.setVisibility(0);
            view2.setVisibility(0);
            int M = hl.M(9.665f);
            if (connectedbotstarref.revoked) {
                i2 = xrb.nk;
            } else {
                i2 = xrb.lk;
            }
            ShapeDrawable K = xrb.K(M, xrb.v0(i2, trbVar));
            if (connectedbotstarref.revoked) {
                i3 = xrb.nk;
            } else {
                i3 = xrb.lk;
            }
            rsb M2 = vsb.M(i3);
            view2.setBackground(K);
            vsb.j(view2, K, M2, null, trbVar);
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
            mg1Var.s = z;
            mg1Var.setWillNotDraw(!z);
        } else if (obj instanceof TL_payments.starRefProgram) {
            mg1 mg1Var2 = (mg1) view;
            TL_payments.starRefProgram starrefprogram = (TL_payments.starRefProgram) obj;
            boolean z3 = accVar.s;
            TLRPC.User X12 = ef7.s1(mg1Var2.a).X1(Long.valueOf(starrefprogram.bot_id));
            rb0 rb0Var2 = new rb0((trb) null);
            rb0Var2.q(X12);
            mg1Var2.c.g(X12, rb0Var2);
            mg1Var2.h.setText(jfc.r(X12));
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            if (starrefprogram.commission_permille > 0) {
                spannableStringBuilder2.append((CharSequence) " d");
                og4 og4Var2 = new og4();
                int i8 = xrb.lk;
                og4Var2.f = xrb.v0(i8, null);
                og4Var2.r = i8;
                og4Var2.s = null;
                og4Var2.n = true;
                og4Var2.w = cc.I0(starrefprogram.commission_permille);
                if (og4Var2.c != null) {
                    og4Var2.c = null;
                    og4Var2.a();
                }
                spannableStringBuilder2.setSpan(og4Var2, 1, 2, 33);
            }
            int i9 = starrefprogram.duration_months;
            if (i9 == 0) {
                spannableStringBuilder2.append((CharSequence) xd6.M0(2131748732, null));
            } else if (i9 >= 12 && i9 % 12 == 0) {
                spannableStringBuilder2.append((CharSequence) xd6.G(i9 / 12, "Years", new Object[0]));
            } else {
                spannableStringBuilder2.append((CharSequence) xd6.G(i9, "Months", new Object[0]));
            }
            mg1Var2.n.setText(spannableStringBuilder2);
            ImageView imageView3 = mg1Var2.r;
            if (!z3) {
                i5 = 8;
            }
            imageView3.setVisibility(i5);
            mg1Var2.d.setVisibility(8);
            mg1Var2.f.setVisibility(8);
            mg1Var2.e.setVisibility(8);
            mg1Var2.s = z;
            mg1Var2.setWillNotDraw(!z);
        }
    }

    @Override
    public final View d(Context context, ra9 ra9Var, int i, trb trbVar) {
        return new mg1(i, trbVar, context);
    }
}
