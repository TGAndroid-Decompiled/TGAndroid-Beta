package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class k7b extends LinearLayout {
    public final int a;
    public final wie b;
    public final cg0 c;
    public final hua d;
    public final TextView e;
    public final TextView f;
    public final TextView h;
    public final TextView n;
    public boolean r;
    public boolean s;

    public k7b(int i, wie wieVar, Context context) {
        super(context);
        this.a = i;
        this.b = wieVar;
        setOrientation(0);
        cg0 cg0Var = new cg0(context);
        this.c = cg0Var;
        cg0Var.setRoundRadius(nm.M(46.0f));
        addView(cg0Var, nqh.q(46, 46, 0.0f, 19, 13, 0, 13, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, nqh.q(-1, -2, 1.0f, 16, 0, 0, 0, 0));
        hua huaVar = new hua(context);
        this.d = huaVar;
        int i2 = aje.A6;
        cke.W(huaVar, i2, wieVar);
        huaVar.setTextSize(16);
        huaVar.setTypeface(nm.o());
        yv7.i(huaVar);
        linearLayout.addView(huaVar, nqh.k(0.0f, 0.0f, 0.0f, 2.0f, -1, -2));
        TextView textView = new TextView(context);
        this.e = textView;
        cke.X(textView, i2, wieVar);
        textView.setTextSize(1, 13.0f);
        textView.setVisibility(8);
        TextView l = g59.l(linearLayout, textView, nqh.k(0.0f, 0.0f, 0.0f, 1.0f, -1, -2), context);
        this.f = l;
        int i3 = aje.t6;
        cke.X(l, i3, wieVar);
        l.setTextSize(1, 14.0f);
        linearLayout.addView(l, nqh.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        addView(linearLayout2, nqh.q(-2, -2, 0.0f, 16, 0, 0, 18, 0));
        TextView textView2 = new TextView(context);
        this.h = textView2;
        rh4.w(textView2, i2, wieVar, 1, 16.0f);
        textView2.setGravity(5);
        TextView l2 = g59.l(linearLayout2, textView2, nqh.t(-1, -2, 5, 0, 0, 0, 1), context);
        this.n = l2;
        cke.X(l2, i3, wieVar);
        l2.setTextSize(1, 13.0f);
        l2.setGravity(5);
        linearLayout2.addView(l2, nqh.t(-1, -2, 5, 0, 0, 0, 0));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.s) {
            canvas.drawRect(nm.M(72.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight(), aje.h0);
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
