package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class f2b extends LinearLayout {
    public final int a;
    public final wue b;
    public final wf0 c;
    public final kpa d;
    public final TextView e;
    public final TextView f;
    public final TextView h;
    public final TextView n;
    public boolean r;
    public boolean s;

    public f2b(int i, wue wueVar, Context context) {
        super(context);
        this.a = i;
        this.b = wueVar;
        setOrientation(0);
        wf0 wf0Var = new wf0(context);
        this.c = wf0Var;
        wf0Var.setRoundRadius(pm.M(46.0f));
        addView(wf0Var, g2i.q(46, 46, 0.0f, 19, 13, 0, 13, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, g2i.q(-1, -2, 1.0f, 16, 0, 0, 0, 0));
        kpa kpaVar = new kpa(context);
        this.d = kpaVar;
        int i2 = ave.A6;
        bwe.W(kpaVar, i2, wueVar);
        kpaVar.setTextSize(16);
        kpaVar.setTypeface(pm.o());
        ws7.i(kpaVar);
        linearLayout.addView(kpaVar, g2i.k(0.0f, 0.0f, 0.0f, 2.0f, -1, -2));
        TextView textView = new TextView(context);
        this.e = textView;
        bwe.X(textView, i2, wueVar);
        textView.setTextSize(1, 13.0f);
        textView.setVisibility(8);
        TextView l = dd8.l(linearLayout, textView, g2i.k(0.0f, 0.0f, 0.0f, 1.0f, -1, -2), context);
        this.f = l;
        int i3 = ave.t6;
        bwe.X(l, i3, wueVar);
        l.setTextSize(1, 14.0f);
        linearLayout.addView(l, g2i.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        addView(linearLayout2, g2i.q(-2, -2, 0.0f, 16, 0, 0, 18, 0));
        TextView textView2 = new TextView(context);
        this.h = textView2;
        of4.x(textView2, i2, wueVar, 1, 16.0f);
        textView2.setGravity(5);
        TextView l2 = dd8.l(linearLayout2, textView2, g2i.t(-1, -2, 5, 0, 0, 0, 1), context);
        this.n = l2;
        bwe.X(l2, i3, wueVar);
        l2.setTextSize(1, 13.0f);
        l2.setGravity(5);
        linearLayout2.addView(l2, g2i.t(-1, -2, 5, 0, 0, 0, 0));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.s) {
            canvas.drawRect(pm.M(72.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight(), ave.h0);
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
        super.onMeasure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(pm.M(f), 1073741824));
    }
}
