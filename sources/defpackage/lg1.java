package defpackage;

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_payments;
public final class lg1 extends sac {
    public static final int b = 0;

    static {
        sac.h(new sac());
    }

    @Override
    public final void b(View view, tac tacVar, boolean z, ccc cccVar, hcc hccVar) {
        int i;
        int i2;
        int i3;
        int i4;
        float f;
        Object obj = tacVar.H;
        int i5 = 0;
        if (obj instanceof TL_payments.connectedBotStarRef) {
            mg1 mg1Var = (mg1) view;
            TL_payments.connectedBotStarRef connectedbotstarref = (TL_payments.connectedBotStarRef) obj;
            boolean z2 = tacVar.s;
            kqb kqbVar = mg1Var.b;
            View view2 = mg1Var.e;
            ImageView imageView = mg1Var.f;
            TLRPC.User X1 = ce7.s1(mg1Var.a).X1(Long.valueOf(connectedbotstarref.bot_id));
            rb0 rb0Var = new rb0((kqb) null);
            rb0Var.q(X1);
            mg1Var.c.g(X1, rb0Var);
            TextView textView = mg1Var.h;
            textView.setText(yv3.m(cec.r(X1), textView.getPaint().getFontMetricsInt(), false, null, 0));
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            if (connectedbotstarref.commission_permille > 0) {
                spannableStringBuilder.append((CharSequence) " d");
                ig4 ig4Var = new ig4();
                int i6 = pqb.lk;
                ig4Var.f = pqb.v0(i6, null);
                ig4Var.r = i6;
                ig4Var.s = null;
                ig4Var.n = true;
                ig4Var.w = bc.I0(connectedbotstarref.commission_permille);
                if (ig4Var.c != null) {
                    ig4Var.c = null;
                    ig4Var.a();
                }
                spannableStringBuilder.setSpan(ig4Var, 1, 2, 33);
            }
            int i7 = connectedbotstarref.duration_months;
            if (i7 == 0) {
                spannableStringBuilder.append((CharSequence) sc6.M0(2131748732, null));
            } else if (i7 >= 12 && i7 % 12 == 0) {
                spannableStringBuilder.append((CharSequence) sc6.G(i7 / 12, "Years", new Object[0]));
            } else {
                spannableStringBuilder.append((CharSequence) sc6.G(i7, "Months", new Object[0]));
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
            int M = gl.M(9.665f);
            if (connectedbotstarref.revoked) {
                i2 = pqb.nk;
            } else {
                i2 = pqb.lk;
            }
            ShapeDrawable K = pqb.K(M, pqb.v0(i2, kqbVar));
            if (connectedbotstarref.revoked) {
                i3 = pqb.nk;
            } else {
                i3 = pqb.lk;
            }
            jrb M2 = nrb.M(i3);
            view2.setBackground(K);
            nrb.j(view2, K, M2, null, kqbVar);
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
            boolean z3 = tacVar.s;
            TLRPC.User X12 = ce7.s1(mg1Var2.a).X1(Long.valueOf(starrefprogram.bot_id));
            rb0 rb0Var2 = new rb0((kqb) null);
            rb0Var2.q(X12);
            mg1Var2.c.g(X12, rb0Var2);
            mg1Var2.h.setText(cec.r(X12));
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            if (starrefprogram.commission_permille > 0) {
                spannableStringBuilder2.append((CharSequence) " d");
                ig4 ig4Var2 = new ig4();
                int i8 = pqb.lk;
                ig4Var2.f = pqb.v0(i8, null);
                ig4Var2.r = i8;
                ig4Var2.s = null;
                ig4Var2.n = true;
                ig4Var2.w = bc.I0(starrefprogram.commission_permille);
                if (ig4Var2.c != null) {
                    ig4Var2.c = null;
                    ig4Var2.a();
                }
                spannableStringBuilder2.setSpan(ig4Var2, 1, 2, 33);
            }
            int i9 = starrefprogram.duration_months;
            if (i9 == 0) {
                spannableStringBuilder2.append((CharSequence) sc6.M0(2131748732, null));
            } else if (i9 >= 12 && i9 % 12 == 0) {
                spannableStringBuilder2.append((CharSequence) sc6.G(i9 / 12, "Years", new Object[0]));
            } else {
                spannableStringBuilder2.append((CharSequence) sc6.G(i9, "Months", new Object[0]));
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
    public final View d(Context context, l99 l99Var, int i, kqb kqbVar) {
        return new mg1(i, kqbVar, context);
    }
}
