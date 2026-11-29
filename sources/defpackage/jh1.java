package defpackage;

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_payments;
public final class jh1 extends dbc {
    public static final int b = 0;

    static {
        dbc.h(new dbc());
    }

    @Override
    public final void b(View view, ebc ebcVar, boolean z, ncc nccVar, scc sccVar) {
        int i;
        int i2;
        int i3;
        int i4;
        float f;
        Object obj = ebcVar.H;
        int i5 = 0;
        if (obj instanceof TL_payments.connectedBotStarRef) {
            kh1 kh1Var = (kh1) view;
            TL_payments.connectedBotStarRef connectedbotstarref = (TL_payments.connectedBotStarRef) obj;
            boolean z2 = ebcVar.s;
            wqb wqbVar = kh1Var.b;
            View view2 = kh1Var.e;
            ImageView imageView = kh1Var.f;
            TLRPC.User Y1 = ye7.t1(kh1Var.a).Y1(Long.valueOf(connectedbotstarref.bot_id));
            rc0 rc0Var = new rc0((wqb) null);
            rc0Var.q(Y1);
            kh1Var.c.g(Y1, rc0Var);
            TextView textView = kh1Var.h;
            textView.setText(uw3.m(nec.r(Y1), textView.getPaint().getFontMetricsInt(), false, null, 0));
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            if (connectedbotstarref.commission_permille > 0) {
                spannableStringBuilder.append((CharSequence) " d");
                pg4 pg4Var = new pg4();
                int i6 = brb.lk;
                pg4Var.f = brb.v0(i6, null);
                pg4Var.r = i6;
                pg4Var.s = null;
                pg4Var.n = true;
                pg4Var.w = cc.J0(connectedbotstarref.commission_permille);
                if (pg4Var.c != null) {
                    pg4Var.c = null;
                    pg4Var.a();
                }
                spannableStringBuilder.setSpan(pg4Var, 1, 2, 33);
            }
            int i7 = connectedbotstarref.duration_months;
            if (i7 == 0) {
                spannableStringBuilder.append((CharSequence) nd6.M0(2131748708, null));
            } else if (i7 >= 12 && i7 % 12 == 0) {
                spannableStringBuilder.append((CharSequence) nd6.G(i7 / 12, "Years", new Object[0]));
            } else {
                spannableStringBuilder.append((CharSequence) nd6.G(i7, "Months", new Object[0]));
            }
            kh1Var.n.setText(spannableStringBuilder);
            ImageView imageView2 = kh1Var.r;
            if (z2) {
                i = 0;
            } else {
                i = 8;
            }
            imageView2.setVisibility(i);
            kh1Var.d.setVisibility(0);
            imageView.setVisibility(0);
            view2.setVisibility(0);
            int L = hm.L(9.665f);
            if (connectedbotstarref.revoked) {
                i2 = brb.nk;
            } else {
                i2 = brb.lk;
            }
            ShapeDrawable K = brb.K(L, brb.v0(i2, wqbVar));
            if (connectedbotstarref.revoked) {
                i3 = brb.nk;
            } else {
                i3 = brb.lk;
            }
            wrb M = asb.M(i3);
            view2.setBackground(K);
            asb.j(view2, K, M, null, wqbVar);
            if (connectedbotstarref.revoked) {
                i4 = 2131232212;
            } else {
                i4 = 2131232206;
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
            kh1Var.s = z;
            kh1Var.setWillNotDraw(!z);
        } else if (obj instanceof TL_payments.starRefProgram) {
            kh1 kh1Var2 = (kh1) view;
            TL_payments.starRefProgram starrefprogram = (TL_payments.starRefProgram) obj;
            boolean z3 = ebcVar.s;
            TLRPC.User Y12 = ye7.t1(kh1Var2.a).Y1(Long.valueOf(starrefprogram.bot_id));
            rc0 rc0Var2 = new rc0((wqb) null);
            rc0Var2.q(Y12);
            kh1Var2.c.g(Y12, rc0Var2);
            kh1Var2.h.setText(nec.r(Y12));
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            if (starrefprogram.commission_permille > 0) {
                spannableStringBuilder2.append((CharSequence) " d");
                pg4 pg4Var2 = new pg4();
                int i8 = brb.lk;
                pg4Var2.f = brb.v0(i8, null);
                pg4Var2.r = i8;
                pg4Var2.s = null;
                pg4Var2.n = true;
                pg4Var2.w = cc.J0(starrefprogram.commission_permille);
                if (pg4Var2.c != null) {
                    pg4Var2.c = null;
                    pg4Var2.a();
                }
                spannableStringBuilder2.setSpan(pg4Var2, 1, 2, 33);
            }
            int i9 = starrefprogram.duration_months;
            if (i9 == 0) {
                spannableStringBuilder2.append((CharSequence) nd6.M0(2131748708, null));
            } else if (i9 >= 12 && i9 % 12 == 0) {
                spannableStringBuilder2.append((CharSequence) nd6.G(i9 / 12, "Years", new Object[0]));
            } else {
                spannableStringBuilder2.append((CharSequence) nd6.G(i9, "Months", new Object[0]));
            }
            kh1Var2.n.setText(spannableStringBuilder2);
            ImageView imageView3 = kh1Var2.r;
            if (!z3) {
                i5 = 8;
            }
            imageView3.setVisibility(i5);
            kh1Var2.d.setVisibility(8);
            kh1Var2.f.setVisibility(8);
            kh1Var2.e.setVisibility(8);
            kh1Var2.s = z;
            kh1Var2.setWillNotDraw(!z);
        }
    }

    @Override
    public final View d(Context context, u99 u99Var, int i, wqb wqbVar) {
        return new kh1(i, wqbVar, context);
    }
}
