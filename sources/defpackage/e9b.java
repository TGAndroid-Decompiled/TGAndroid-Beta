package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class e9b extends LinearLayout {
    public final int a;
    public final cyb b;
    public final mf0 c;
    public final yva d;
    public final TextView e;
    public final TextView f;
    public final TextView h;
    public final TextView n;
    public boolean r;
    public boolean s;

    public e9b(int i, cyb cybVar, Context context) {
        super(context);
        this.a = i;
        this.b = cybVar;
        setOrientation(0);
        mf0 mf0Var = new mf0(context);
        this.c = mf0Var;
        mf0Var.setRoundRadius(bm.M(46.0f));
        addView(mf0Var, l3f.q(46, 46, 0.0f, 19, 13, 0, 13, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, l3f.q(-1, -2, 1.0f, 16, 0, 0, 0, 0));
        yva yvaVar = new yva(context);
        this.d = yvaVar;
        int i2 = gyb.A6;
        izb.W(yvaVar, i2, cybVar);
        yvaVar.setTextSize(16);
        yvaVar.setTypeface(bm.o());
        uv7.i(yvaVar);
        linearLayout.addView(yvaVar, l3f.k(0.0f, 0.0f, 0.0f, 2.0f, -1, -2));
        TextView textView = new TextView(context);
        this.e = textView;
        izb.X(textView, i2, cybVar);
        textView.setTextSize(1, 13.0f);
        textView.setVisibility(8);
        TextView m = ft8.m(linearLayout, textView, l3f.k(0.0f, 0.0f, 0.0f, 1.0f, -1, -2), context);
        this.f = m;
        int i3 = gyb.t6;
        izb.X(m, i3, cybVar);
        m.setTextSize(1, 14.0f);
        linearLayout.addView(m, l3f.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        addView(linearLayout2, l3f.q(-2, -2, 0.0f, 16, 0, 0, 18, 0));
        TextView textView2 = new TextView(context);
        this.h = textView2;
        zu2.s(textView2, i2, cybVar, 1, 16.0f);
        textView2.setGravity(5);
        TextView m2 = ft8.m(linearLayout2, textView2, l3f.t(-1, -2, 5, 0, 0, 0, 1), context);
        this.n = m2;
        izb.X(m2, i3, cybVar);
        m2.setTextSize(1, 13.0f);
        m2.setGravity(5);
        linearLayout2.addView(m2, l3f.t(-1, -2, 5, 0, 0, 0, 0));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.s) {
            canvas.drawRect(bm.M(72.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight(), gyb.h0);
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
        super.onMeasure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(bm.M(f), 1073741824));
    }
}
