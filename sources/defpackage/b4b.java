package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class b4b extends LinearLayout {
    public final int a;
    public final vsb b;
    public final ne0 c;
    public final ara d;
    public final TextView e;
    public final TextView f;
    public final TextView h;
    public final TextView n;
    public boolean r;
    public boolean s;

    public b4b(int i, vsb vsbVar, Context context) {
        super(context);
        this.a = i;
        this.b = vsbVar;
        setOrientation(0);
        ne0 ne0Var = new ne0(context);
        this.c = ne0Var;
        ne0Var.setRoundRadius(gl.M(46.0f));
        addView(ne0Var, rxe.q(46, 46, 0.0f, 19, 13, 0, 13, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, rxe.q(-1, -2, 1.0f, 16, 0, 0, 0, 0));
        ara araVar = new ara(context);
        this.d = araVar;
        int i2 = zsb.G6;
        xtb.W(araVar, i2, vsbVar);
        araVar.setTextSize(16);
        araVar.setTypeface(gl.o());
        kr7.i(araVar);
        linearLayout.addView(araVar, rxe.k(0.0f, 0.0f, 0.0f, 2.0f, -1, -2));
        TextView textView = new TextView(context);
        this.e = textView;
        xtb.X(textView, i2, vsbVar);
        textView.setTextSize(1, 13.0f);
        textView.setVisibility(8);
        TextView m = vo8.m(linearLayout, textView, rxe.k(0.0f, 0.0f, 0.0f, 1.0f, -1, -2), context);
        this.f = m;
        int i3 = zsb.z6;
        xtb.X(m, i3, vsbVar);
        m.setTextSize(1, 14.0f);
        linearLayout.addView(m, rxe.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        addView(linearLayout2, rxe.q(-2, -2, 0.0f, 16, 0, 0, 18, 0));
        TextView textView2 = new TextView(context);
        this.h = textView2;
        nf4.x(textView2, i2, vsbVar, 1, 16.0f);
        textView2.setGravity(5);
        TextView m2 = vo8.m(linearLayout2, textView2, rxe.t(-1, -2, 5, 0, 0, 0, 1), context);
        this.n = m2;
        xtb.X(m2, i3, vsbVar);
        m2.setTextSize(1, 13.0f);
        m2.setGravity(5);
        linearLayout2.addView(m2, rxe.t(-1, -2, 5, 0, 0, 0, 0));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.s) {
            canvas.drawRect(gl.M(72.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight(), zsb.j0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float f;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824);
        if (this.r) {
            f = 68.0f;
        } else {
            f = 58.0f;
        }
        super.onMeasure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(gl.M(f), 1073741824));
    }
}
