package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class t6b extends LinearLayout {
    public final int a;
    public final nvb b;
    public final gf0 c;
    public final tta d;
    public final TextView e;
    public final TextView f;
    public final TextView h;
    public final TextView n;
    public boolean r;
    public boolean s;

    public t6b(int i, nvb nvbVar, Context context) {
        super(context);
        this.a = i;
        this.b = nvbVar;
        setOrientation(0);
        gf0 gf0Var = new gf0(context);
        this.c = gf0Var;
        gf0Var.setRoundRadius(ul.M(46.0f));
        addView(gf0Var, n0f.q(46, 46, 0.0f, 19, 13, 0, 13, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, n0f.q(-1, -2, 1.0f, 16, 0, 0, 0, 0));
        tta ttaVar = new tta(context);
        this.d = ttaVar;
        int i2 = svb.G6;
        qwb.W(ttaVar, i2, nvbVar);
        ttaVar.setTextSize(16);
        ttaVar.setTypeface(ul.o());
        yt7.i(ttaVar);
        linearLayout.addView(ttaVar, n0f.k(0.0f, 0.0f, 0.0f, 2.0f, -1, -2));
        TextView textView = new TextView(context);
        this.e = textView;
        qwb.X(textView, i2, nvbVar);
        textView.setTextSize(1, 13.0f);
        textView.setVisibility(8);
        TextView m = er8.m(linearLayout, textView, n0f.k(0.0f, 0.0f, 0.0f, 1.0f, -1, -2), context);
        this.f = m;
        int i3 = svb.z6;
        qwb.X(m, i3, nvbVar);
        m.setTextSize(1, 14.0f);
        linearLayout.addView(m, n0f.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        addView(linearLayout2, n0f.q(-2, -2, 0.0f, 16, 0, 0, 18, 0));
        TextView textView2 = new TextView(context);
        this.h = textView2;
        xg4.w(textView2, i2, nvbVar, 1, 16.0f);
        textView2.setGravity(5);
        TextView m2 = er8.m(linearLayout2, textView2, n0f.t(-1, -2, 5, 0, 0, 0, 1), context);
        this.n = m2;
        qwb.X(m2, i3, nvbVar);
        m2.setTextSize(1, 13.0f);
        m2.setGravity(5);
        linearLayout2.addView(m2, n0f.t(-1, -2, 5, 0, 0, 0, 0));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.s) {
            canvas.drawRect(ul.M(72.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight(), svb.j0);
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
        super.onMeasure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(ul.M(f), 1073741824));
    }
}
