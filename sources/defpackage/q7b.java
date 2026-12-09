package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class q7b extends LinearLayout {
    public final int a;
    public final iwb b;
    public final lf0 c;
    public final qua d;
    public final TextView e;
    public final TextView f;
    public final TextView h;
    public final TextView n;
    public boolean r;
    public boolean s;

    public q7b(int i, iwb iwbVar, Context context) {
        super(context);
        this.a = i;
        this.b = iwbVar;
        setOrientation(0);
        lf0 lf0Var = new lf0(context);
        this.c = lf0Var;
        lf0Var.setRoundRadius(bm.M(46.0f));
        addView(lf0Var, k1f.q(46, 46, 0.0f, 19, 13, 0, 13, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, k1f.q(-1, -2, 1.0f, 16, 0, 0, 0, 0));
        qua quaVar = new qua(context);
        this.d = quaVar;
        int i2 = nwb.G6;
        lxb.W(quaVar, i2, iwbVar);
        quaVar.setTextSize(16);
        quaVar.setTypeface(bm.o());
        dv7.i(quaVar);
        linearLayout.addView(quaVar, k1f.k(0.0f, 0.0f, 0.0f, 2.0f, -1, -2));
        TextView textView = new TextView(context);
        this.e = textView;
        lxb.X(textView, i2, iwbVar);
        textView.setTextSize(1, 13.0f);
        textView.setVisibility(8);
        TextView m = js8.m(linearLayout, textView, k1f.k(0.0f, 0.0f, 0.0f, 1.0f, -1, -2), context);
        this.f = m;
        int i3 = nwb.z6;
        lxb.X(m, i3, iwbVar);
        m.setTextSize(1, 14.0f);
        linearLayout.addView(m, k1f.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        addView(linearLayout2, k1f.q(-2, -2, 0.0f, 16, 0, 0, 18, 0));
        TextView textView2 = new TextView(context);
        this.h = textView2;
        bh4.w(textView2, i2, iwbVar, 1, 16.0f);
        textView2.setGravity(5);
        TextView m2 = js8.m(linearLayout2, textView2, k1f.t(-1, -2, 5, 0, 0, 0, 1), context);
        this.n = m2;
        lxb.X(m2, i3, iwbVar);
        m2.setTextSize(1, 13.0f);
        m2.setGravity(5);
        linearLayout2.addView(m2, k1f.t(-1, -2, 5, 0, 0, 0, 0));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.s) {
            canvas.drawRect(bm.M(72.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight(), nwb.j0);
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
