package defpackage;

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_payments;
public final class hj1 extends kce {
    public static final int b = 0;

    static {
        kce.h(new kce());
    }

    @Override
    public final void b(View view, lce lceVar, boolean z, wde wdeVar, cee ceeVar) {
        int i;
        int i2;
        int i3;
        int i4;
        float f;
        Object obj = lceVar.H;
        int i5 = 0;
        if (obj instanceof j2c) {
            ij1 ij1Var = (ij1) view;
            j2c j2cVar = (j2c) obj;
            boolean z2 = lceVar.s;
            krd krdVar = ij1Var.b;
            View view2 = ij1Var.e;
            ImageView imageView = ij1Var.f;
            TLRPC.User b2 = kq7.w1(ij1Var.a).b2(Long.valueOf(j2cVar.bot_id));
            je0 je0Var = new je0((krd) null);
            je0Var.q(b2);
            ij1Var.c.g(b2, je0Var);
            TextView textView = ij1Var.h;
            textView.setText(p24.m(zfe.r(b2), textView.getPaint().getFontMetricsInt(), false, null, 0));
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            if (j2cVar.commission_permille > 0) {
                spannableStringBuilder.append((CharSequence) " d");
                xn4 xn4Var = new xn4();
                int i6 = ord.dk;
                xn4Var.f = ord.u0(i6, null);
                xn4Var.r = i6;
                xn4Var.s = null;
                xn4Var.n = true;
                xn4Var.w = fc.R0(j2cVar.commission_permille);
                if (xn4Var.c != null) {
                    xn4Var.c = null;
                    xn4Var.a();
                }
                spannableStringBuilder.setSpan(xn4Var, 1, 2, 33);
            }
            int i7 = j2cVar.duration_months;
            if (i7 == 0) {
                spannableStringBuilder.append((CharSequence) qo6.M0(2131748625, null));
            } else if (i7 >= 12 && i7 % 12 == 0) {
                spannableStringBuilder.append((CharSequence) qo6.G(i7 / 12, "Years", new Object[0]));
            } else {
                spannableStringBuilder.append((CharSequence) qo6.G(i7, "Months", new Object[0]));
            }
            ij1Var.n.setText(spannableStringBuilder);
            ImageView imageView2 = ij1Var.r;
            if (z2) {
                i = 0;
            } else {
                i = 8;
            }
            imageView2.setVisibility(i);
            ij1Var.d.setVisibility(0);
            imageView.setVisibility(0);
            view2.setVisibility(0);
            int M = an.M(9.665f);
            if (j2cVar.revoked) {
                i2 = ord.fk;
            } else {
                i2 = ord.dk;
            }
            ShapeDrawable I = ord.I(M, ord.u0(i2, krdVar));
            if (j2cVar.revoked) {
                i3 = ord.fk;
            } else {
                i3 = ord.dk;
            }
            msd M2 = qsd.M(i3);
            view2.setBackground(I);
            qsd.j(view2, I, M2, null, krdVar);
            if (j2cVar.revoked) {
                i4 = 2131232221;
            } else {
                i4 = 2131232215;
            }
            imageView.setImageResource(i4);
            float f2 = 0.6f;
            if (j2cVar.revoked) {
                f = 0.8f;
            } else {
                f = 0.6f;
            }
            imageView.setScaleX(f);
            if (j2cVar.revoked) {
                f2 = 0.8f;
            }
            imageView.setScaleY(f2);
            ij1Var.s = z;
            ij1Var.setWillNotDraw(!z);
        } else if (obj instanceof TL_payments.starRefProgram) {
            ij1 ij1Var2 = (ij1) view;
            TL_payments.starRefProgram starrefprogram = (TL_payments.starRefProgram) obj;
            boolean z3 = lceVar.s;
            TLRPC.User b22 = kq7.w1(ij1Var2.a).b2(Long.valueOf(starrefprogram.bot_id));
            je0 je0Var2 = new je0((krd) null);
            je0Var2.q(b22);
            ij1Var2.c.g(b22, je0Var2);
            ij1Var2.h.setText(zfe.r(b22));
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            if (starrefprogram.commission_permille > 0) {
                spannableStringBuilder2.append((CharSequence) " d");
                xn4 xn4Var2 = new xn4();
                int i8 = ord.dk;
                xn4Var2.f = ord.u0(i8, null);
                xn4Var2.r = i8;
                xn4Var2.s = null;
                xn4Var2.n = true;
                xn4Var2.w = fc.R0(starrefprogram.commission_permille);
                if (xn4Var2.c != null) {
                    xn4Var2.c = null;
                    xn4Var2.a();
                }
                spannableStringBuilder2.setSpan(xn4Var2, 1, 2, 33);
            }
            int i9 = starrefprogram.duration_months;
            if (i9 == 0) {
                spannableStringBuilder2.append((CharSequence) qo6.M0(2131748625, null));
            } else if (i9 >= 12 && i9 % 12 == 0) {
                spannableStringBuilder2.append((CharSequence) qo6.G(i9 / 12, "Years", new Object[0]));
            } else {
                spannableStringBuilder2.append((CharSequence) qo6.G(i9, "Months", new Object[0]));
            }
            ij1Var2.n.setText(spannableStringBuilder2);
            ImageView imageView3 = ij1Var2.r;
            if (!z3) {
                i5 = 8;
            }
            imageView3.setVisibility(i5);
            ij1Var2.d.setVisibility(8);
            ij1Var2.f.setVisibility(8);
            ij1Var2.e.setVisibility(8);
            ij1Var2.s = z;
            ij1Var2.setWillNotDraw(!z);
        }
    }

    @Override
    public final View d(Context context, oo9 oo9Var, int i, krd krdVar) {
        return new ij1(i, krdVar, context);
    }
}
