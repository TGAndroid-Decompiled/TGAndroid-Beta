package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class d9b extends LinearLayout {
    public final int a;
    public final ule b;
    public final cg0 c;
    public final bwa d;
    public final TextView e;
    public final TextView f;
    public final TextView h;
    public final TextView n;
    public boolean r;
    public boolean s;

    public d9b(int i, ule uleVar, Context context) {
        super(context);
        this.a = i;
        this.b = uleVar;
        setOrientation(0);
        cg0 cg0Var = new cg0(context);
        this.c = cg0Var;
        cg0Var.setRoundRadius(nm.M(46.0f));
        addView(cg0Var, euh.q(46, 46, 0.0f, 19, 13, 0, 13, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, euh.q(-1, -2, 1.0f, 16, 0, 0, 0, 0));
        bwa bwaVar = new bwa(context);
        this.d = bwaVar;
        int i2 = yle.A6;
        ane.W(bwaVar, i2, uleVar);
        bwaVar.setTextSize(16);
        bwaVar.setTypeface(nm.o());
        ex7.i(bwaVar);
        linearLayout.addView(bwaVar, euh.k(0.0f, 0.0f, 0.0f, 2.0f, -1, -2));
        TextView textView = new TextView(context);
        this.e = textView;
        ane.X(textView, i2, uleVar);
        textView.setTextSize(1, 13.0f);
        textView.setVisibility(8);
        TextView l = y69.l(linearLayout, textView, euh.k(0.0f, 0.0f, 0.0f, 1.0f, -1, -2), context);
        this.f = l;
        int i3 = yle.t6;
        ane.X(l, i3, uleVar);
        l.setTextSize(1, 14.0f);
        linearLayout.addView(l, euh.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        addView(linearLayout2, euh.q(-2, -2, 0.0f, 16, 0, 0, 18, 0));
        TextView textView2 = new TextView(context);
        this.h = textView2;
        sh4.w(textView2, i2, uleVar, 1, 16.0f);
        textView2.setGravity(5);
        TextView l2 = y69.l(linearLayout2, textView2, euh.t(-1, -2, 5, 0, 0, 0, 1), context);
        this.n = l2;
        ane.X(l2, i3, uleVar);
        l2.setTextSize(1, 13.0f);
        l2.setGravity(5);
        linearLayout2.addView(l2, euh.t(-1, -2, 5, 0, 0, 0, 0));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.s) {
            canvas.drawRect(nm.M(72.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight(), yle.h0);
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
        super.onMeasure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(nm.M(f), 1073741824));
    }
}
