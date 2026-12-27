package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class oib extends LinearLayout {
    public final int a;
    public final krd b;
    public final vg0 c;
    public final i5b d;
    public final TextView e;
    public final TextView f;
    public final TextView h;
    public final TextView n;
    public boolean r;
    public boolean s;

    public oib(int i, krd krdVar, Context context) {
        super(context);
        this.a = i;
        this.b = krdVar;
        setOrientation(0);
        vg0 vg0Var = new vg0(context);
        this.c = vg0Var;
        vg0Var.setRoundRadius(an.M(46.0f));
        addView(vg0Var, tzg.q(46, 46, 0.0f, 19, 13, 0, 13, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, tzg.q(-1, -2, 1.0f, 16, 0, 0, 0, 0));
        i5b i5bVar = new i5b(context);
        this.d = i5bVar;
        int i2 = ord.A6;
        qsd.W(i5bVar, i2, krdVar);
        i5bVar.setTextSize(16);
        i5bVar.setTypeface(an.o());
        e38.i(i5bVar);
        linearLayout.addView(i5bVar, tzg.k(0.0f, 0.0f, 0.0f, 2.0f, -1, -2));
        TextView textView = new TextView(context);
        this.e = textView;
        qsd.X(textView, i2, krdVar);
        textView.setTextSize(1, 13.0f);
        textView.setVisibility(8);
        TextView l = de9.l(linearLayout, textView, tzg.k(0.0f, 0.0f, 0.0f, 1.0f, -1, -2), context);
        this.f = l;
        int i3 = ord.t6;
        qsd.X(l, i3, krdVar);
        l.setTextSize(1, 14.0f);
        linearLayout.addView(l, tzg.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        addView(linearLayout2, tzg.q(-2, -2, 0.0f, 16, 0, 0, 18, 0));
        TextView textView2 = new TextView(context);
        this.h = textView2;
        kl4.w(textView2, i2, krdVar, 1, 16.0f);
        textView2.setGravity(5);
        TextView l2 = de9.l(linearLayout2, textView2, tzg.t(-1, -2, 5, 0, 0, 0, 1), context);
        this.n = l2;
        qsd.X(l2, i3, krdVar);
        l2.setTextSize(1, 13.0f);
        l2.setGravity(5);
        linearLayout2.addView(l2, tzg.t(-1, -2, 5, 0, 0, 0, 0));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.s) {
            canvas.drawRect(an.M(72.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight(), ord.h0);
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
        super.onMeasure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(an.M(f), 1073741824));
    }
}
