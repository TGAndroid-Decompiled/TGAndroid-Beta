package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class u1b extends LinearLayout {
    public final int a;
    public final kqb b;
    public final de0 c;
    public final qoa d;
    public final TextView e;
    public final TextView f;
    public final TextView h;
    public final TextView n;
    public boolean r;
    public boolean s;

    public u1b(int i, kqb kqbVar, Context context) {
        super(context);
        this.a = i;
        this.b = kqbVar;
        setOrientation(0);
        de0 de0Var = new de0(context);
        this.c = de0Var;
        de0Var.setRoundRadius(gl.M(46.0f));
        addView(de0Var, que.q(46, 46, 0.0f, 19, 13, 0, 13, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, que.q(-1, -2, 1.0f, 16, 0, 0, 0, 0));
        qoa qoaVar = new qoa(context);
        this.d = qoaVar;
        int i2 = pqb.G6;
        nrb.W(qoaVar, i2, kqbVar);
        qoaVar.setTextSize(16);
        qoaVar.setTypeface(gl.o());
        ep7.i(qoaVar);
        linearLayout.addView(qoaVar, que.k(0.0f, 0.0f, 0.0f, 2.0f, -1, -2));
        TextView textView = new TextView(context);
        this.e = textView;
        nrb.X(textView, i2, kqbVar);
        textView.setTextSize(1, 13.0f);
        textView.setVisibility(8);
        TextView m = km8.m(linearLayout, textView, que.k(0.0f, 0.0f, 0.0f, 1.0f, -1, -2), context);
        this.f = m;
        int i3 = pqb.z6;
        nrb.X(m, i3, kqbVar);
        m.setTextSize(1, 14.0f);
        linearLayout.addView(m, que.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        addView(linearLayout2, que.q(-2, -2, 0.0f, 16, 0, 0, 18, 0));
        TextView textView2 = new TextView(context);
        this.h = textView2;
        me4.w(textView2, i2, kqbVar, 1, 16.0f);
        textView2.setGravity(5);
        TextView m2 = km8.m(linearLayout2, textView2, que.t(-1, -2, 5, 0, 0, 0, 1), context);
        this.n = m2;
        nrb.X(m2, i3, kqbVar);
        m2.setTextSize(1, 13.0f);
        m2.setGravity(5);
        linearLayout2.addView(m2, que.t(-1, -2, 5, 0, 0, 0, 0));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.s) {
            canvas.drawRect(gl.M(72.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight(), pqb.j0);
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
