package defpackage;

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_payments;
public final class uh1 extends rgc {
    public static final int b = 0;

    static {
        rgc.h(new rgc());
    }

    @Override
    public final void b(View view, sgc sgcVar, boolean z, bic bicVar, gic gicVar) {
        int i;
        int i2;
        int i3;
        int i4;
        float f;
        Object obj = sgcVar.H;
        int i5 = 0;
        if (obj instanceof TL_payments.connectedBotStarRef) {
            vh1 vh1Var = (vh1) view;
            TL_payments.connectedBotStarRef connectedbotstarref = (TL_payments.connectedBotStarRef) obj;
            boolean z2 = sgcVar.s;
            iwb iwbVar = vh1Var.b;
            View view2 = vh1Var.e;
            ImageView imageView = vh1Var.f;
            TLRPC.User X1 = xi7.s1(vh1Var.a).X1(Long.valueOf(connectedbotstarref.bot_id));
            zc0 zc0Var = new zc0((iwb) null);
            zc0Var.q(X1);
            vh1Var.c.g(X1, zc0Var);
            TextView textView = vh1Var.h;
            textView.setText(dy3.m(bkc.r(X1), textView.getPaint().getFontMetricsInt(), false, null, 0));
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            if (connectedbotstarref.commission_permille > 0) {
                spannableStringBuilder.append((CharSequence) " d");
                xi4 xi4Var = new xi4();
                int i6 = nwb.jk;
                xi4Var.f = nwb.w0(i6, null);
                xi4Var.r = i6;
                xi4Var.s = null;
                xi4Var.n = true;
                xi4Var.w = fc.J0(connectedbotstarref.commission_permille);
                if (xi4Var.c != null) {
                    xi4Var.c = null;
                    xi4Var.a();
                }
                spannableStringBuilder.setSpan(xi4Var, 1, 2, 33);
            }
            int i7 = connectedbotstarref.duration_months;
            if (i7 == 0) {
                spannableStringBuilder.append((CharSequence) kh6.M0(2131748721, null));
            } else if (i7 >= 12 && i7 % 12 == 0) {
                spannableStringBuilder.append((CharSequence) kh6.G(i7 / 12, "Years", new Object[0]));
            } else {
                spannableStringBuilder.append((CharSequence) kh6.G(i7, "Months", new Object[0]));
            }
            vh1Var.n.setText(spannableStringBuilder);
            ImageView imageView2 = vh1Var.r;
            if (z2) {
                i = 0;
            } else {
                i = 8;
            }
            imageView2.setVisibility(i);
            vh1Var.d.setVisibility(0);
            imageView.setVisibility(0);
            view2.setVisibility(0);
            int M = bm.M(9.665f);
            if (connectedbotstarref.revoked) {
                i2 = nwb.lk;
            } else {
                i2 = nwb.jk;
            }
            ShapeDrawable K = nwb.K(M, nwb.w0(i2, iwbVar));
            if (connectedbotstarref.revoked) {
                i3 = nwb.lk;
            } else {
                i3 = nwb.jk;
            }
            hxb M2 = lxb.M(i3);
            view2.setBackground(K);
            lxb.j(view2, K, M2, null, iwbVar);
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
            vh1Var.s = z;
            vh1Var.setWillNotDraw(!z);
        } else if (obj instanceof TL_payments.starRefProgram) {
            vh1 vh1Var2 = (vh1) view;
            TL_payments.starRefProgram starrefprogram = (TL_payments.starRefProgram) obj;
            boolean z3 = sgcVar.s;
            TLRPC.User X12 = xi7.s1(vh1Var2.a).X1(Long.valueOf(starrefprogram.bot_id));
            zc0 zc0Var2 = new zc0((iwb) null);
            zc0Var2.q(X12);
            vh1Var2.c.g(X12, zc0Var2);
            vh1Var2.h.setText(bkc.r(X12));
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            if (starrefprogram.commission_permille > 0) {
                spannableStringBuilder2.append((CharSequence) " d");
                xi4 xi4Var2 = new xi4();
                int i8 = nwb.jk;
                xi4Var2.f = nwb.w0(i8, null);
                xi4Var2.r = i8;
                xi4Var2.s = null;
                xi4Var2.n = true;
                xi4Var2.w = fc.J0(starrefprogram.commission_permille);
                if (xi4Var2.c != null) {
                    xi4Var2.c = null;
                    xi4Var2.a();
                }
                spannableStringBuilder2.setSpan(xi4Var2, 1, 2, 33);
            }
            int i9 = starrefprogram.duration_months;
            if (i9 == 0) {
                spannableStringBuilder2.append((CharSequence) kh6.M0(2131748721, null));
            } else if (i9 >= 12 && i9 % 12 == 0) {
                spannableStringBuilder2.append((CharSequence) kh6.G(i9 / 12, "Years", new Object[0]));
            } else {
                spannableStringBuilder2.append((CharSequence) kh6.G(i9, "Months", new Object[0]));
            }
            vh1Var2.n.setText(spannableStringBuilder2);
            ImageView imageView3 = vh1Var2.r;
            if (!z3) {
                i5 = 8;
            }
            imageView3.setVisibility(i5);
            vh1Var2.d.setVisibility(8);
            vh1Var2.f.setVisibility(8);
            vh1Var2.e.setVisibility(8);
            vh1Var2.s = z;
            vh1Var2.setWillNotDraw(!z);
        }
    }

    @Override
    public final View d(Context context, hf9 hf9Var, int i, iwb iwbVar) {
        return new vh1(i, iwbVar, context);
    }
}
