package defpackage;

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_payments;
public final class lj1 extends xrc {
    public static final int b = 0;

    static {
        xrc.h(new xrc());
    }

    @Override
    public final void b(View view, yrc yrcVar, boolean z, jtc jtcVar, ptc ptcVar) {
        int i;
        int i2;
        int i3;
        int i4;
        float f;
        Object obj = yrcVar.H;
        int i5 = 0;
        if (obj instanceof TL_payments.connectedBotStarRef) {
            mj1 mj1Var = (mj1) view;
            TL_payments.connectedBotStarRef connectedbotstarref = (TL_payments.connectedBotStarRef) obj;
            boolean z2 = yrcVar.s;
            z6c z6cVar = mj1Var.b;
            View view2 = mj1Var.e;
            ImageView imageView = mj1Var.f;
            TLRPC.User b2 = cq7.w1(mj1Var.a).b2(Long.valueOf(connectedbotstarref.bot_id));
            le0 le0Var = new le0((z6c) null);
            le0Var.q(b2);
            mj1Var.c.g(b2, le0Var);
            TextView textView = mj1Var.h;
            textView.setText(s24.m(lvc.r(b2), textView.getPaint().getFontMetricsInt(), false, null, 0));
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            if (connectedbotstarref.commission_permille > 0) {
                spannableStringBuilder.append((CharSequence) " d");
                co4 co4Var = new co4();
                int i6 = d7c.dk;
                co4Var.f = d7c.u0(i6, null);
                co4Var.r = i6;
                co4Var.s = null;
                co4Var.n = true;
                co4Var.w = fc.R0(connectedbotstarref.commission_permille);
                if (co4Var.c != null) {
                    co4Var.c = null;
                    co4Var.a();
                }
                spannableStringBuilder.setSpan(co4Var, 1, 2, 33);
            }
            int i7 = connectedbotstarref.duration_months;
            if (i7 == 0) {
                spannableStringBuilder.append((CharSequence) uo6.M0(2131748625, null));
            } else if (i7 >= 12 && i7 % 12 == 0) {
                spannableStringBuilder.append((CharSequence) uo6.G(i7 / 12, "Years", new Object[0]));
            } else {
                spannableStringBuilder.append((CharSequence) uo6.G(i7, "Months", new Object[0]));
            }
            mj1Var.n.setText(spannableStringBuilder);
            ImageView imageView2 = mj1Var.r;
            if (z2) {
                i = 0;
            } else {
                i = 8;
            }
            imageView2.setVisibility(i);
            mj1Var.d.setVisibility(0);
            imageView.setVisibility(0);
            view2.setVisibility(0);
            int M = cn.M(9.665f);
            if (connectedbotstarref.revoked) {
                i2 = d7c.fk;
            } else {
                i2 = d7c.dk;
            }
            ShapeDrawable I = d7c.I(M, d7c.u0(i2, z6cVar));
            if (connectedbotstarref.revoked) {
                i3 = d7c.fk;
            } else {
                i3 = d7c.dk;
            }
            b8c M2 = f8c.M(i3);
            view2.setBackground(I);
            f8c.j(view2, I, M2, null, z6cVar);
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
            mj1Var.s = z;
            mj1Var.setWillNotDraw(!z);
        } else if (obj instanceof TL_payments.starRefProgram) {
            mj1 mj1Var2 = (mj1) view;
            TL_payments.starRefProgram starrefprogram = (TL_payments.starRefProgram) obj;
            boolean z3 = yrcVar.s;
            TLRPC.User b22 = cq7.w1(mj1Var2.a).b2(Long.valueOf(starrefprogram.bot_id));
            le0 le0Var2 = new le0((z6c) null);
            le0Var2.q(b22);
            mj1Var2.c.g(b22, le0Var2);
            mj1Var2.h.setText(lvc.r(b22));
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            if (starrefprogram.commission_permille > 0) {
                spannableStringBuilder2.append((CharSequence) " d");
                co4 co4Var2 = new co4();
                int i8 = d7c.dk;
                co4Var2.f = d7c.u0(i8, null);
                co4Var2.r = i8;
                co4Var2.s = null;
                co4Var2.n = true;
                co4Var2.w = fc.R0(starrefprogram.commission_permille);
                if (co4Var2.c != null) {
                    co4Var2.c = null;
                    co4Var2.a();
                }
                spannableStringBuilder2.setSpan(co4Var2, 1, 2, 33);
            }
            int i9 = starrefprogram.duration_months;
            if (i9 == 0) {
                spannableStringBuilder2.append((CharSequence) uo6.M0(2131748625, null));
            } else if (i9 >= 12 && i9 % 12 == 0) {
                spannableStringBuilder2.append((CharSequence) uo6.G(i9 / 12, "Years", new Object[0]));
            } else {
                spannableStringBuilder2.append((CharSequence) uo6.G(i9, "Months", new Object[0]));
            }
            mj1Var2.n.setText(spannableStringBuilder2);
            ImageView imageView3 = mj1Var2.r;
            if (!z3) {
                i5 = 8;
            }
            imageView3.setVisibility(i5);
            mj1Var2.d.setVisibility(8);
            mj1Var2.f.setVisibility(8);
            mj1Var2.e.setVisibility(8);
            mj1Var2.s = z;
            mj1Var2.setWillNotDraw(!z);
        }
    }

    @Override
    public final View d(Context context, un9 un9Var, int i, z6c z6cVar) {
        return new mj1(i, z6cVar, context);
    }
}
