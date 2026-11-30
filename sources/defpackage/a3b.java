package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class a3b extends LinearLayout {
    public final int a;
    public final trb b;
    public final de0 c;
    public final xpa d;
    public final TextView e;
    public final TextView f;
    public final TextView h;
    public final TextView n;
    public boolean r;
    public boolean s;

    public a3b(int i, trb trbVar, Context context) {
        super(context);
        this.a = i;
        this.b = trbVar;
        setOrientation(0);
        de0 de0Var = new de0(context);
        this.c = de0Var;
        de0Var.setRoundRadius(hl.M(46.0f));
        addView(de0Var, rwe.q(46, 46, 0.0f, 19, 13, 0, 13, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, rwe.q(-1, -2, 1.0f, 16, 0, 0, 0, 0));
        xpa xpaVar = new xpa(context);
        this.d = xpaVar;
        int i2 = xrb.G6;
        vsb.W(xpaVar, i2, trbVar);
        xpaVar.setTextSize(16);
        xpaVar.setTypeface(hl.o());
        lq7.i(xpaVar);
        linearLayout.addView(xpaVar, rwe.k(0.0f, 0.0f, 0.0f, 2.0f, -1, -2));
        TextView textView = new TextView(context);
        this.e = textView;
        vsb.X(textView, i2, trbVar);
        textView.setTextSize(1, 13.0f);
        textView.setVisibility(8);
        TextView m = tn8.m(linearLayout, textView, rwe.k(0.0f, 0.0f, 0.0f, 1.0f, -1, -2), context);
        this.f = m;
        int i3 = xrb.z6;
        vsb.X(m, i3, trbVar);
        m.setTextSize(1, 14.0f);
        linearLayout.addView(m, rwe.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        addView(linearLayout2, rwe.q(-2, -2, 0.0f, 16, 0, 0, 18, 0));
        TextView textView2 = new TextView(context);
        this.h = textView2;
        se4.x(textView2, i2, trbVar, 1, 16.0f);
        textView2.setGravity(5);
        TextView m2 = tn8.m(linearLayout2, textView2, rwe.t(-1, -2, 5, 0, 0, 0, 1), context);
        this.n = m2;
        vsb.X(m2, i3, trbVar);
        m2.setTextSize(1, 13.0f);
        m2.setGravity(5);
        linearLayout2.addView(m2, rwe.t(-1, -2, 5, 0, 0, 0, 0));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.s) {
            canvas.drawRect(hl.M(72.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight(), xrb.j0);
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
        super.onMeasure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(hl.M(f), 1073741824));
    }
}
