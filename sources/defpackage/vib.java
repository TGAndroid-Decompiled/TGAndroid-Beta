package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class vib extends LinearLayout {
    public final int a;
    public final h8c b;
    public final yg0 c;
    public final p5b d;
    public final TextView e;
    public final TextView f;
    public final TextView h;
    public final TextView n;
    public boolean r;
    public boolean s;

    public vib(int i, h8c h8cVar, Context context) {
        super(context);
        this.a = i;
        this.b = h8cVar;
        setOrientation(0);
        yg0 yg0Var = new yg0(context);
        this.c = yg0Var;
        yg0Var.setRoundRadius(cn.M(46.0f));
        addView(yg0Var, mgf.q(46, 46, 0.0f, 19, 13, 0, 13, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, mgf.q(-1, -2, 1.0f, 16, 0, 0, 0, 0));
        p5b p5bVar = new p5b(context);
        this.d = p5bVar;
        int i2 = l8c.A6;
        n9c.W(p5bVar, i2, h8cVar);
        p5bVar.setTextSize(16);
        p5bVar.setTypeface(cn.o());
        j38.i(p5bVar);
        linearLayout.addView(p5bVar, mgf.k(0.0f, 0.0f, 0.0f, 2.0f, -1, -2));
        TextView textView = new TextView(context);
        this.e = textView;
        n9c.X(textView, i2, h8cVar);
        textView.setTextSize(1, 13.0f);
        textView.setVisibility(8);
        TextView l = dg9.l(linearLayout, textView, mgf.k(0.0f, 0.0f, 0.0f, 1.0f, -1, -2), context);
        this.f = l;
        int i3 = l8c.t6;
        n9c.X(l, i3, h8cVar);
        l.setTextSize(1, 14.0f);
        linearLayout.addView(l, mgf.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        addView(linearLayout2, mgf.q(-2, -2, 0.0f, 16, 0, 0, 18, 0));
        TextView textView2 = new TextView(context);
        this.h = textView2;
        rl4.w(textView2, i2, h8cVar, 1, 16.0f);
        textView2.setGravity(5);
        TextView l2 = dg9.l(linearLayout2, textView2, mgf.t(-1, -2, 5, 0, 0, 0, 1), context);
        this.n = l2;
        n9c.X(l2, i3, h8cVar);
        l2.setTextSize(1, 13.0f);
        l2.setGravity(5);
        linearLayout2.addView(l2, mgf.t(-1, -2, 5, 0, 0, 0, 0));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.s) {
            canvas.drawRect(cn.M(72.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight(), l8c.h0);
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
        super.onMeasure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(cn.M(f), 1073741824));
    }
}
