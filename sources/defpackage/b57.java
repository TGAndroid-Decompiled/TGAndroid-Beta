package defpackage;

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
public final class b57 extends LinearLayout implements tue {
    public ShapeDrawable a;
    public final wue b;
    public final wf0 c;
    public final nd0 d;
    public final TextView e;
    public final TextView f;

    public b57(wue wueVar, Context context, boolean z) {
        super(context);
        xve M;
        this.d = new nd0((wue) null);
        this.b = wueVar;
        setOrientation(0);
        wf0 wf0Var = new wf0(context);
        this.c = wf0Var;
        wf0Var.setRoundRadius(pm.M(28.0f));
        addView(wf0Var, g2i.t(28, 28, 19, 12, 0, 12, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, g2i.t(-1, -2, 55, 0, 4, 12, 4));
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setTextSize(1, 15.0f);
        int i = ave.A6;
        bwe.X(textView, i, wueVar);
        linearLayout.addView(textView, g2i.o(-1, -2));
        TextView textView2 = new TextView(context);
        this.f = textView2;
        textView2.setTextSize(1, 13.0f);
        if (z) {
            M = bwe.K(0.5f, i);
        } else {
            M = bwe.M(ave.t6);
        }
        bwe.Y(textView2, M, wueVar);
        linearLayout.addView(textView2, g2i.o(-1, -2));
    }

    public final void a(int i, String str, iqb iqbVar) {
        if (str == null) {
            return;
        }
        TextView textView = this.f;
        TextView textView2 = this.e;
        wf0 wf0Var = this.c;
        if (i == 0) {
            ShapeDrawable Z = ave.Z(pm.M(28.0f), ave.u0(ave.xi, this.b));
            this.a = Z;
            in2 in2Var = new in2(Z, getContext().getResources().getDrawable(2131231843).mutate());
            in2Var.s = pm.M(-0.66f);
            in2Var.w = 0;
            int M = pm.M(20.0f);
            int M2 = pm.M(20.0f);
            in2Var.e = M;
            in2Var.f = M2;
            wf0Var.setImageDrawable(in2Var);
            textView2.setText(rf6.a0(null, null, 2131748986, str));
            textView.setText(rf6.M0(2131748987, null));
            return;
        }
        nd0 nd0Var = this.d;
        nd0Var.o(iqbVar);
        wf0Var.g(iqbVar, nd0Var);
        StringBuilder l = c50.l(str, "@");
        l.append(gd2.K(false, iqbVar));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(rf6.a0(null, null, 2131748984, l.toString()));
        spannableStringBuilder.append((CharSequence) "  d");
        wh4 wh4Var = new wh4(8);
        wh4Var.f = ave.v0(null, ave.uk, false);
        wh4Var.n = false;
        spannableStringBuilder.setSpan(wh4Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
        textView2.setText(spannableStringBuilder);
        textView.setText(rf6.M0(2131748985, null));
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
                ave.B1(ave.u0(ave.xi, this.b), shapeDrawable);
                wf0 wf0Var = this.c;
                if (wf0Var != null) {
                    wf0Var.invalidate();
                }
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
