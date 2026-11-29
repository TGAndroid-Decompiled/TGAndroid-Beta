package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class a2b extends LinearLayout {
    public final int a;
    public final wqb b;
    public final df0 c;
    public final yoa d;
    public final TextView e;
    public final TextView f;
    public final TextView h;
    public final TextView n;
    public boolean r;
    public boolean s;

    public a2b(int i, wqb wqbVar, Context context) {
        super(context);
        this.a = i;
        this.b = wqbVar;
        setOrientation(0);
        df0 df0Var = new df0(context);
        this.c = df0Var;
        df0Var.setRoundRadius(hm.L(46.0f));
        addView(df0Var, dve.q(46, 46, 0.0f, 19, 13, 0, 13, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, dve.q(-1, -2, 1.0f, 16, 0, 0, 0, 0));
        yoa yoaVar = new yoa(context);
        this.d = yoaVar;
        int i2 = brb.G6;
        asb.W(yoaVar, i2, wqbVar);
        yoaVar.setTextSize(16);
        yoaVar.setTypeface(hm.o());
        op7.i(yoaVar);
        linearLayout.addView(yoaVar, dve.k(0.0f, 0.0f, 0.0f, 2.0f, -1, -2));
        TextView textView = new TextView(context);
        this.e = textView;
        asb.X(textView, i2, wqbVar);
        textView.setTextSize(1, 13.0f);
        textView.setVisibility(8);
        TextView m = um8.m(linearLayout, textView, dve.k(0.0f, 0.0f, 0.0f, 1.0f, -1, -2), context);
        this.f = m;
        int i3 = brb.z6;
        asb.X(m, i3, wqbVar);
        m.setTextSize(1, 14.0f);
        linearLayout.addView(m, dve.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        addView(linearLayout2, dve.q(-2, -2, 0.0f, 16, 0, 0, 18, 0));
        TextView textView2 = new TextView(context);
        this.h = textView2;
        te4.w(textView2, i2, wqbVar, 1, 16.0f);
        textView2.setGravity(5);
        TextView m2 = um8.m(linearLayout2, textView2, dve.t(-1, -2, 5, 0, 0, 0, 1), context);
        this.n = m2;
        asb.X(m2, i3, wqbVar);
        m2.setTextSize(1, 13.0f);
        m2.setGravity(5);
        linearLayout2.addView(m2, dve.t(-1, -2, 5, 0, 0, 0, 0));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.s) {
            canvas.drawRect(hm.L(72.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight(), brb.j0);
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
        super.onMeasure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(hm.L(f), 1073741824));
    }
}
