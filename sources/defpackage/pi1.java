package defpackage;

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_payments;
public final class pi1 extends yqc {
    public static final int b = 0;

    static {
        yqc.h(new yqc());
    }

    @Override
    public final void b(View view, zqc zqcVar, boolean z, ksc kscVar, qsc qscVar) {
        int i;
        int i2;
        int i3;
        int i4;
        float f;
        Object obj = zqcVar.H;
        int i5 = 0;
        if (obj instanceof TL_payments.connectedBotStarRef) {
            qi1 qi1Var = (qi1) view;
            TL_payments.connectedBotStarRef connectedbotstarref = (TL_payments.connectedBotStarRef) obj;
            boolean z2 = zqcVar.s;
            f6c f6cVar = qi1Var.b;
            View view2 = qi1Var.e;
            ImageView imageView = qi1Var.f;
            TLRPC.User X1 = ep7.s1(qi1Var.a).X1(Long.valueOf(connectedbotstarref.bot_id));
            ld0 ld0Var = new ld0((f6c) null);
            ld0Var.q(X1);
            qi1Var.c.g(X1, ld0Var);
            TextView textView = qi1Var.h;
            textView.setText(m14.m(muc.r(X1), textView.getPaint().getFontMetricsInt(), false, null, 0));
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            if (connectedbotstarref.commission_permille > 0) {
                spannableStringBuilder.append((CharSequence) " d");
                zm4 zm4Var = new zm4();
                int i6 = j6c.dk;
                zm4Var.f = j6c.u0(i6, null);
                zm4Var.r = i6;
                zm4Var.s = null;
                zm4Var.n = true;
                zm4Var.w = fc.R0(connectedbotstarref.commission_permille);
                if (zm4Var.c != null) {
                    zm4Var.c = null;
                    zm4Var.a();
                }
                spannableStringBuilder.setSpan(zm4Var, 1, 2, 33);
            }
            int i7 = connectedbotstarref.duration_months;
            if (i7 == 0) {
                spannableStringBuilder.append((CharSequence) on6.M0(2131748668, null));
            } else if (i7 >= 12 && i7 % 12 == 0) {
                spannableStringBuilder.append((CharSequence) on6.G(i7 / 12, "Years", new Object[0]));
            } else {
                spannableStringBuilder.append((CharSequence) on6.G(i7, "Months", new Object[0]));
            }
            qi1Var.n.setText(spannableStringBuilder);
            ImageView imageView2 = qi1Var.r;
            if (z2) {
                i = 0;
            } else {
                i = 8;
            }
            imageView2.setVisibility(i);
            qi1Var.d.setVisibility(0);
            imageView.setVisibility(0);
            view2.setVisibility(0);
            int M = cm.M(9.665f);
            if (connectedbotstarref.revoked) {
                i2 = j6c.fk;
            } else {
                i2 = j6c.dk;
            }
            ShapeDrawable H = j6c.H(M, j6c.u0(i2, f6cVar));
            if (connectedbotstarref.revoked) {
                i3 = j6c.fk;
            } else {
                i3 = j6c.dk;
            }
            i7c M2 = m7c.M(i3);
            view2.setBackground(H);
            m7c.j(view2, H, M2, null, f6cVar);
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
            qi1Var.s = z;
            qi1Var.setWillNotDraw(!z);
        } else if (obj instanceof TL_payments.starRefProgram) {
            qi1 qi1Var2 = (qi1) view;
            TL_payments.starRefProgram starrefprogram = (TL_payments.starRefProgram) obj;
            boolean z3 = zqcVar.s;
            TLRPC.User X12 = ep7.s1(qi1Var2.a).X1(Long.valueOf(starrefprogram.bot_id));
            ld0 ld0Var2 = new ld0((f6c) null);
            ld0Var2.q(X12);
            qi1Var2.c.g(X12, ld0Var2);
            qi1Var2.h.setText(muc.r(X12));
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            if (starrefprogram.commission_permille > 0) {
                spannableStringBuilder2.append((CharSequence) " d");
                zm4 zm4Var2 = new zm4();
                int i8 = j6c.dk;
                zm4Var2.f = j6c.u0(i8, null);
                zm4Var2.r = i8;
                zm4Var2.s = null;
                zm4Var2.n = true;
                zm4Var2.w = fc.R0(starrefprogram.commission_permille);
                if (zm4Var2.c != null) {
                    zm4Var2.c = null;
                    zm4Var2.a();
                }
                spannableStringBuilder2.setSpan(zm4Var2, 1, 2, 33);
            }
            int i9 = starrefprogram.duration_months;
            if (i9 == 0) {
                spannableStringBuilder2.append((CharSequence) on6.M0(2131748668, null));
            } else if (i9 >= 12 && i9 % 12 == 0) {
                spannableStringBuilder2.append((CharSequence) on6.G(i9 / 12, "Years", new Object[0]));
            } else {
                spannableStringBuilder2.append((CharSequence) on6.G(i9, "Months", new Object[0]));
            }
            qi1Var2.n.setText(spannableStringBuilder2);
            ImageView imageView3 = qi1Var2.r;
            if (!z3) {
                i5 = 8;
            }
            imageView3.setVisibility(i5);
            qi1Var2.d.setVisibility(8);
            qi1Var2.f.setVisibility(8);
            qi1Var2.e.setVisibility(8);
            qi1Var2.s = z;
            qi1Var2.setWillNotDraw(!z);
        }
    }

    @Override
    public final View d(Context context, bn9 bn9Var, int i, f6c f6cVar) {
        return new qi1(i, f6cVar, context);
    }
}
