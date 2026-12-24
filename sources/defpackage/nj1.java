package defpackage;

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_payments;
public final class nj1 extends gtc {
    public static final int b = 0;

    static {
        gtc.h(new gtc());
    }

    @Override
    public final void b(View view, htc htcVar, boolean z, suc sucVar, yuc yucVar) {
        int i;
        int i2;
        int i3;
        int i4;
        float f;
        Object obj = htcVar.H;
        int i5 = 0;
        if (obj instanceof TL_payments.connectedBotStarRef) {
            oj1 oj1Var = (oj1) view;
            TL_payments.connectedBotStarRef connectedbotstarref = (TL_payments.connectedBotStarRef) obj;
            boolean z2 = htcVar.s;
            h8c h8cVar = oj1Var.b;
            View view2 = oj1Var.e;
            ImageView imageView = oj1Var.f;
            TLRPC.User a2 = pq7.v1(oj1Var.a).a2(Long.valueOf(connectedbotstarref.bot_id));
            le0 le0Var = new le0((h8c) null);
            le0Var.q(a2);
            oj1Var.c.g(a2, le0Var);
            TextView textView = oj1Var.h;
            textView.setText(u24.m(uwc.r(a2), textView.getPaint().getFontMetricsInt(), false, null, 0));
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            if (connectedbotstarref.commission_permille > 0) {
                spannableStringBuilder.append((CharSequence) " d");
                eo4 eo4Var = new eo4();
                int i6 = l8c.dk;
                eo4Var.f = l8c.u0(i6, null);
                eo4Var.r = i6;
                eo4Var.s = null;
                eo4Var.n = true;
                eo4Var.w = fc.R0(connectedbotstarref.commission_permille);
                if (eo4Var.c != null) {
                    eo4Var.c = null;
                    eo4Var.a();
                }
                spannableStringBuilder.setSpan(eo4Var, 1, 2, 33);
            }
            int i7 = connectedbotstarref.duration_months;
            if (i7 == 0) {
                spannableStringBuilder.append((CharSequence) xo6.M0(2131748622, null));
            } else if (i7 >= 12 && i7 % 12 == 0) {
                spannableStringBuilder.append((CharSequence) xo6.G(i7 / 12, "Years", new Object[0]));
            } else {
                spannableStringBuilder.append((CharSequence) xo6.G(i7, "Months", new Object[0]));
            }
            oj1Var.n.setText(spannableStringBuilder);
            ImageView imageView2 = oj1Var.r;
            if (z2) {
                i = 0;
            } else {
                i = 8;
            }
            imageView2.setVisibility(i);
            oj1Var.d.setVisibility(0);
            imageView.setVisibility(0);
            view2.setVisibility(0);
            int M = cn.M(9.665f);
            if (connectedbotstarref.revoked) {
                i2 = l8c.fk;
            } else {
                i2 = l8c.dk;
            }
            ShapeDrawable I = l8c.I(M, l8c.u0(i2, h8cVar));
            if (connectedbotstarref.revoked) {
                i3 = l8c.fk;
            } else {
                i3 = l8c.dk;
            }
            j9c M2 = n9c.M(i3);
            view2.setBackground(I);
            n9c.j(view2, I, M2, null, h8cVar);
            if (connectedbotstarref.revoked) {
                i4 = 2131232221;
            } else {
                i4 = 2131232215;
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
            oj1Var.s = z;
            oj1Var.setWillNotDraw(!z);
        } else if (obj instanceof TL_payments.starRefProgram) {
            oj1 oj1Var2 = (oj1) view;
            TL_payments.starRefProgram starrefprogram = (TL_payments.starRefProgram) obj;
            boolean z3 = htcVar.s;
            TLRPC.User a22 = pq7.v1(oj1Var2.a).a2(Long.valueOf(starrefprogram.bot_id));
            le0 le0Var2 = new le0((h8c) null);
            le0Var2.q(a22);
            oj1Var2.c.g(a22, le0Var2);
            oj1Var2.h.setText(uwc.r(a22));
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            if (starrefprogram.commission_permille > 0) {
                spannableStringBuilder2.append((CharSequence) " d");
                eo4 eo4Var2 = new eo4();
                int i8 = l8c.dk;
                eo4Var2.f = l8c.u0(i8, null);
                eo4Var2.r = i8;
                eo4Var2.s = null;
                eo4Var2.n = true;
                eo4Var2.w = fc.R0(starrefprogram.commission_permille);
                if (eo4Var2.c != null) {
                    eo4Var2.c = null;
                    eo4Var2.a();
                }
                spannableStringBuilder2.setSpan(eo4Var2, 1, 2, 33);
            }
            int i9 = starrefprogram.duration_months;
            if (i9 == 0) {
                spannableStringBuilder2.append((CharSequence) xo6.M0(2131748622, null));
            } else if (i9 >= 12 && i9 % 12 == 0) {
                spannableStringBuilder2.append((CharSequence) xo6.G(i9 / 12, "Years", new Object[0]));
            } else {
                spannableStringBuilder2.append((CharSequence) xo6.G(i9, "Months", new Object[0]));
            }
            oj1Var2.n.setText(spannableStringBuilder2);
            ImageView imageView3 = oj1Var2.r;
            if (!z3) {
                i5 = 8;
            }
            imageView3.setVisibility(i5);
            oj1Var2.d.setVisibility(8);
            oj1Var2.f.setVisibility(8);
            oj1Var2.e.setVisibility(8);
            oj1Var2.s = z;
            oj1Var2.setWillNotDraw(!z);
        }
    }

    @Override
    public final View d(Context context, uo9 uo9Var, int i, h8c h8cVar) {
        return new oj1(i, h8cVar, context);
    }
}
