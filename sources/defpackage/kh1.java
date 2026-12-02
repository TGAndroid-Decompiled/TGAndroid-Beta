package defpackage;

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_payments;
public final class kh1 extends bec {
    public static final int b = 0;

    static {
        bec.h(new bec());
    }

    @Override
    public final void b(View view, cec cecVar, boolean z, lfc lfcVar, qfc qfcVar) {
        int i;
        int i2;
        int i3;
        int i4;
        float f;
        Object obj = cecVar.H;
        int i5 = 0;
        if (obj instanceof TL_payments.connectedBotStarRef) {
            lh1 lh1Var = (lh1) view;
            TL_payments.connectedBotStarRef connectedbotstarref = (TL_payments.connectedBotStarRef) obj;
            boolean z2 = cecVar.s;
            stb stbVar = lh1Var.b;
            View view2 = lh1Var.e;
            ImageView imageView = lh1Var.f;
            TLRPC.User X1 = zg7.s1(lh1Var.a).X1(Long.valueOf(connectedbotstarref.bot_id));
            oc0 oc0Var = new oc0((stb) null);
            oc0Var.q(X1);
            lh1Var.c.g(X1, oc0Var);
            TextView textView = lh1Var.h;
            textView.setText(sx3.m(mhc.r(X1), textView.getPaint().getFontMetricsInt(), false, null, 0));
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            if (connectedbotstarref.commission_permille > 0) {
                spannableStringBuilder.append((CharSequence) " d");
                fi4 fi4Var = new fi4();
                int i6 = xtb.lk;
                fi4Var.f = xtb.v0(i6, null);
                fi4Var.r = i6;
                fi4Var.s = null;
                fi4Var.n = true;
                fi4Var.w = cc.J0(connectedbotstarref.commission_permille);
                if (fi4Var.c != null) {
                    fi4Var.c = null;
                    fi4Var.a();
                }
                spannableStringBuilder.setSpan(fi4Var, 1, 2, 33);
            }
            int i7 = connectedbotstarref.duration_months;
            if (i7 == 0) {
                spannableStringBuilder.append((CharSequence) pf6.M0(2131748729, null));
            } else if (i7 >= 12 && i7 % 12 == 0) {
                spannableStringBuilder.append((CharSequence) pf6.G(i7 / 12, "Years", new Object[0]));
            } else {
                spannableStringBuilder.append((CharSequence) pf6.G(i7, "Months", new Object[0]));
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
                i2 = xtb.nk;
            } else {
                i2 = xtb.lk;
            }
            ShapeDrawable K = xtb.K(M, xtb.v0(i2, stbVar));
            if (connectedbotstarref.revoked) {
                i3 = xtb.nk;
            } else {
                i3 = xtb.lk;
            }
            rub M2 = vub.M(i3);
            view2.setBackground(K);
            vub.j(view2, K, M2, null, stbVar);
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
            boolean z3 = cecVar.s;
            TLRPC.User X12 = zg7.s1(lh1Var2.a).X1(Long.valueOf(starrefprogram.bot_id));
            oc0 oc0Var2 = new oc0((stb) null);
            oc0Var2.q(X12);
            lh1Var2.c.g(X12, oc0Var2);
            lh1Var2.h.setText(mhc.r(X12));
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            if (starrefprogram.commission_permille > 0) {
                spannableStringBuilder2.append((CharSequence) " d");
                fi4 fi4Var2 = new fi4();
                int i8 = xtb.lk;
                fi4Var2.f = xtb.v0(i8, null);
                fi4Var2.r = i8;
                fi4Var2.s = null;
                fi4Var2.n = true;
                fi4Var2.w = cc.J0(starrefprogram.commission_permille);
                if (fi4Var2.c != null) {
                    fi4Var2.c = null;
                    fi4Var2.a();
                }
                spannableStringBuilder2.setSpan(fi4Var2, 1, 2, 33);
            }
            int i9 = starrefprogram.duration_months;
            if (i9 == 0) {
                spannableStringBuilder2.append((CharSequence) pf6.M0(2131748729, null));
            } else if (i9 >= 12 && i9 % 12 == 0) {
                spannableStringBuilder2.append((CharSequence) pf6.G(i9 / 12, "Years", new Object[0]));
            } else {
                spannableStringBuilder2.append((CharSequence) pf6.G(i9, "Months", new Object[0]));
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
    public final View d(Context context, mc9 mc9Var, int i, stb stbVar) {
        return new lh1(i, stbVar, context);
    }
}
