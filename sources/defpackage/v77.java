package defpackage;

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
public final class v77 extends LinearLayout implements tie {
    public ShapeDrawable a;
    public final wie b;
    public final cg0 c;
    public final sd0 d;
    public final TextView e;
    public final TextView f;

    public v77(wie wieVar, Context context, boolean z) {
        super(context);
        yje M;
        this.d = new sd0((wie) null);
        this.b = wieVar;
        setOrientation(0);
        cg0 cg0Var = new cg0(context);
        this.c = cg0Var;
        cg0Var.setRoundRadius(nm.M(28.0f));
        addView(cg0Var, nqh.t(28, 28, 19, 12, 0, 12, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, nqh.t(-1, -2, 55, 0, 4, 12, 4));
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setTextSize(1, 15.0f);
        int i = aje.A6;
        cke.X(textView, i, wieVar);
        linearLayout.addView(textView, nqh.o(-1, -2));
        TextView textView2 = new TextView(context);
        this.f = textView2;
        textView2.setTextSize(1, 13.0f);
        if (z) {
            M = cke.K(0.5f, i);
        } else {
            M = cke.M(aje.t6);
        }
        cke.Y(textView2, M, wieVar);
        linearLayout.addView(textView2, nqh.o(-1, -2));
    }

    public final void a(int i, String str, tub tubVar) {
        if (str == null) {
            return;
        }
        TextView textView = this.f;
        TextView textView2 = this.e;
        cg0 cg0Var = this.c;
        if (i == 0) {
            ShapeDrawable Z = aje.Z(nm.M(28.0f), aje.u0(aje.xi, this.b));
            this.a = Z;
            vo2 vo2Var = new vo2(Z, getContext().getResources().getDrawable(2131231843).mutate());
            vo2Var.s = nm.M(-0.66f);
            vo2Var.w = 0;
            int M = nm.M(20.0f);
            int M2 = nm.M(20.0f);
            vo2Var.e = M;
            vo2Var.f = M2;
            cg0Var.setImageDrawable(vo2Var);
            textView2.setText(ki6.a0(null, null, 2131748986, str));
            textView.setText(ki6.M0(2131748987, null));
            return;
        }
        sd0 sd0Var = this.d;
        sd0Var.o(tubVar);
        cg0Var.g(tubVar, sd0Var);
        StringBuilder l = h50.l(str, "@");
        l.append(pe2.K(tubVar, false));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ki6.a0(null, null, 2131748984, l.toString()));
        spannableStringBuilder.append((CharSequence) "  d");
        fk4 fk4Var = new fk4(8);
        fk4Var.f = aje.v0(null, aje.uk, false);
        fk4Var.n = false;
        spannableStringBuilder.setSpan(fk4Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
        textView2.setText(spannableStringBuilder);
        textView.setText(ki6.M0(2131748985, null));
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
                aje.B1(aje.u0(aje.xi, this.b), shapeDrawable);
                cg0 cg0Var = this.c;
                if (cg0Var != null) {
                    cg0Var.invalidate();
                }
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
