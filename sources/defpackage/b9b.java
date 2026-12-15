package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class b9b extends LinearLayout {
    public final int a;
    public final yxb b;
    public final mf0 c;
    public final vva d;
    public final TextView e;
    public final TextView f;
    public final TextView h;
    public final TextView n;
    public boolean r;
    public boolean s;

    public b9b(int i, yxb yxbVar, Context context) {
        super(context);
        this.a = i;
        this.b = yxbVar;
        setOrientation(0);
        mf0 mf0Var = new mf0(context);
        this.c = mf0Var;
        mf0Var.setRoundRadius(bm.M(46.0f));
        addView(mf0Var, h3f.q(46, 46, 0.0f, 19, 13, 0, 13, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, h3f.q(-1, -2, 1.0f, 16, 0, 0, 0, 0));
        vva vvaVar = new vva(context);
        this.d = vvaVar;
        int i2 = cyb.A6;
        ezb.W(vvaVar, i2, yxbVar);
        vvaVar.setTextSize(16);
        vvaVar.setTypeface(bm.o());
        rv7.i(vvaVar);
        linearLayout.addView(vvaVar, h3f.k(0.0f, 0.0f, 0.0f, 2.0f, -1, -2));
        TextView textView = new TextView(context);
        this.e = textView;
        ezb.X(textView, i2, yxbVar);
        textView.setTextSize(1, 13.0f);
        textView.setVisibility(8);
        TextView m = ct8.m(linearLayout, textView, h3f.k(0.0f, 0.0f, 0.0f, 1.0f, -1, -2), context);
        this.f = m;
        int i3 = cyb.t6;
        ezb.X(m, i3, yxbVar);
        m.setTextSize(1, 14.0f);
        linearLayout.addView(m, h3f.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        addView(linearLayout2, h3f.q(-2, -2, 0.0f, 16, 0, 0, 18, 0));
        TextView textView2 = new TextView(context);
        this.h = textView2;
        zu2.s(textView2, i2, yxbVar, 1, 16.0f);
        textView2.setGravity(5);
        TextView m2 = ct8.m(linearLayout2, textView2, h3f.t(-1, -2, 5, 0, 0, 0, 1), context);
        this.n = m2;
        ezb.X(m2, i3, yxbVar);
        m2.setTextSize(1, 13.0f);
        m2.setGravity(5);
        linearLayout2.addView(m2, h3f.t(-1, -2, 5, 0, 0, 0, 0));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.s) {
            canvas.drawRect(bm.M(72.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight(), cyb.h0);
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
