package defpackage;

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
public final class ih1 extends zef {
    public static final int b = 0;

    static {
        zef.h(new zef());
    }

    @Override
    public final void b(View view, aff affVar, boolean z, kgf kgfVar, pgf pgfVar) {
        int i;
        int i2;
        int i3;
        int i4;
        float f;
        Object obj = affVar.H;
        int i5 = 0;
        if (obj instanceof iub) {
            jh1 jh1Var = (jh1) view;
            iub iubVar = (iub) obj;
            boolean z2 = affVar.s;
            wue wueVar = jh1Var.b;
            View view2 = jh1Var.e;
            ImageView imageView = jh1Var.f;
            s8d b2 = gg7.w1(jh1Var.a).b2(Long.valueOf(iubVar.bot_id));
            nd0 nd0Var = new nd0((wue) null);
            nd0Var.p(b2);
            jh1Var.c.g(b2, nd0Var);
            TextView textView = jh1Var.h;
            textView.setText(wx3.m(iif.r(b2), textView.getPaint().getFontMetricsInt(), false, null, 0));
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            if (iubVar.commission_permille > 0) {
                spannableStringBuilder.append((CharSequence) " d");
                wh4 wh4Var = new wh4();
                int i6 = ave.dk;
                wh4Var.f = ave.u0(i6, null);
                wh4Var.r = i6;
                wh4Var.s = null;
                wh4Var.n = true;
                wh4Var.w = fc.R0(iubVar.commission_permille);
                if (wh4Var.c != null) {
                    wh4Var.c = null;
                    wh4Var.a();
                }
                spannableStringBuilder.setSpan(wh4Var, 1, 2, 33);
            }
            int i7 = iubVar.duration_months;
            if (i7 == 0) {
                spannableStringBuilder.append((CharSequence) rf6.M0(2131748622, null));
            } else if (i7 >= 12 && i7 % 12 == 0) {
                spannableStringBuilder.append((CharSequence) rf6.G(i7 / 12, "Years", new Object[0]));
            } else {
                spannableStringBuilder.append((CharSequence) rf6.G(i7, "Months", new Object[0]));
            }
            jh1Var.n.setText(spannableStringBuilder);
            ImageView imageView2 = jh1Var.r;
            if (z2) {
                i = 0;
            } else {
                i = 8;
            }
            imageView2.setVisibility(i);
            jh1Var.d.setVisibility(0);
            imageView.setVisibility(0);
            view2.setVisibility(0);
            int M = pm.M(9.665f);
            if (iubVar.revoked) {
                i2 = ave.fk;
            } else {
                i2 = ave.dk;
            }
            ShapeDrawable I = ave.I(M, ave.u0(i2, wueVar));
            if (iubVar.revoked) {
                i3 = ave.fk;
            } else {
                i3 = ave.dk;
            }
            xve M2 = bwe.M(i3);
            view2.setBackground(I);
            bwe.j(view2, I, M2, null, wueVar);
            if (iubVar.revoked) {
                i4 = 2131232221;
            } else {
                i4 = 2131232215;
            }
            imageView.setImageResource(i4);
            float f2 = 0.6f;
            if (iubVar.revoked) {
                f = 0.8f;
            } else {
                f = 0.6f;
            }
            imageView.setScaleX(f);
            if (iubVar.revoked) {
                f2 = 0.8f;
            }
            imageView.setScaleY(f2);
            jh1Var.s = z;
            jh1Var.setWillNotDraw(!z);
        } else if (obj instanceof wxc) {
            jh1 jh1Var2 = (jh1) view;
            wxc wxcVar = (wxc) obj;
            boolean z3 = affVar.s;
            s8d b22 = gg7.w1(jh1Var2.a).b2(Long.valueOf(wxcVar.bot_id));
            nd0 nd0Var2 = new nd0((wue) null);
            nd0Var2.p(b22);
            jh1Var2.c.g(b22, nd0Var2);
            jh1Var2.h.setText(iif.r(b22));
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            if (wxcVar.commission_permille > 0) {
                spannableStringBuilder2.append((CharSequence) " d");
                wh4 wh4Var2 = new wh4();
                int i8 = ave.dk;
                wh4Var2.f = ave.u0(i8, null);
                wh4Var2.r = i8;
                wh4Var2.s = null;
                wh4Var2.n = true;
                wh4Var2.w = fc.R0(wxcVar.commission_permille);
                if (wh4Var2.c != null) {
                    wh4Var2.c = null;
                    wh4Var2.a();
                }
                spannableStringBuilder2.setSpan(wh4Var2, 1, 2, 33);
            }
            int i9 = wxcVar.duration_months;
            if (i9 == 0) {
                spannableStringBuilder2.append((CharSequence) rf6.M0(2131748622, null));
            } else if (i9 >= 12 && i9 % 12 == 0) {
                spannableStringBuilder2.append((CharSequence) rf6.G(i9 / 12, "Years", new Object[0]));
            } else {
                spannableStringBuilder2.append((CharSequence) rf6.G(i9, "Months", new Object[0]));
            }
            jh1Var2.n.setText(spannableStringBuilder2);
            ImageView imageView3 = jh1Var2.r;
            if (!z3) {
                i5 = 8;
            }
            imageView3.setVisibility(i5);
            jh1Var2.d.setVisibility(8);
            jh1Var2.f.setVisibility(8);
            jh1Var2.e.setVisibility(8);
            jh1Var2.s = z;
            jh1Var2.setWillNotDraw(!z);
        }
    }

    @Override
    public final View d(Context context, rb9 rb9Var, int i, wue wueVar) {
        return new jh1(i, wueVar, context);
    }
}
