package defpackage;

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
public final class b97 extends LinearLayout implements rle {
    public ShapeDrawable a;
    public final ule b;
    public final cg0 c;
    public final sd0 d;
    public final TextView e;
    public final TextView f;

    public b97(ule uleVar, Context context, boolean z) {
        super(context);
        wme M;
        this.d = new sd0((ule) null);
        this.b = uleVar;
        setOrientation(0);
        cg0 cg0Var = new cg0(context);
        this.c = cg0Var;
        cg0Var.setRoundRadius(nm.M(28.0f));
        addView(cg0Var, euh.t(28, 28, 19, 12, 0, 12, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, euh.t(-1, -2, 55, 0, 4, 12, 4));
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setTextSize(1, 15.0f);
        int i = yle.A6;
        ane.X(textView, i, uleVar);
        linearLayout.addView(textView, euh.o(-1, -2));
        TextView textView2 = new TextView(context);
        this.f = textView2;
        textView2.setTextSize(1, 13.0f);
        if (z) {
            M = ane.K(0.5f, i);
        } else {
            M = ane.M(yle.t6);
        }
        ane.Y(textView2, M, uleVar);
        linearLayout.addView(textView2, euh.o(-1, -2));
    }

    public final void a(int i, String str, bxb bxbVar) {
        if (str == null) {
            return;
        }
        TextView textView = this.f;
        TextView textView2 = this.e;
        cg0 cg0Var = this.c;
        if (i == 0) {
            ShapeDrawable Z = yle.Z(nm.M(28.0f), yle.u0(yle.xi, this.b));
            this.a = Z;
            wo2 wo2Var = new wo2(Z, getContext().getResources().getDrawable(2131231843).mutate());
            wo2Var.s = nm.M(-0.66f);
            wo2Var.w = 0;
            int M = nm.M(20.0f);
            int M2 = nm.M(20.0f);
            wo2Var.e = M;
            wo2Var.f = M2;
            cg0Var.setImageDrawable(wo2Var);
            textView2.setText(fj6.a0(null, null, 2131748986, str));
            textView.setText(fj6.M0(2131748987, null));
            return;
        }
        sd0 sd0Var = this.d;
        sd0Var.o(bxbVar);
        cg0Var.g(bxbVar, sd0Var);
        StringBuilder l = h50.l(str, "@");
        l.append(qe2.K(bxbVar, false));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(fj6.a0(null, null, 2131748984, l.toString()));
        spannableStringBuilder.append((CharSequence) "  d");
        gk4 gk4Var = new gk4(8);
        gk4Var.f = yle.v0(null, yle.uk, false);
        gk4Var.n = false;
        spannableStringBuilder.setSpan(gk4Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
        textView2.setText(spannableStringBuilder);
        textView.setText(fj6.M0(2131748985, null));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
    }

    @Override
    public final void updateColors() {
        try {
            ShapeDrawable shapeDrawable = this.a;
            if (shapeDrawable != null) {
                yle.B1(yle.u0(yle.xi, this.b), shapeDrawable);
                cg0 cg0Var = this.c;
                if (cg0Var != null) {
                    cg0Var.invalidate();
                }
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
