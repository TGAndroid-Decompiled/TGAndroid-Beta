package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class e4b extends LinearLayout {
    public final int a;
    public final ysb b;
    public final ne0 c;
    public final dra d;
    public final TextView e;
    public final TextView f;
    public final TextView h;
    public final TextView n;
    public boolean r;
    public boolean s;

    public e4b(int i, ysb ysbVar, Context context) {
        super(context);
        this.a = i;
        this.b = ysbVar;
        setOrientation(0);
        ne0 ne0Var = new ne0(context);
        this.c = ne0Var;
        ne0Var.setRoundRadius(gl.M(46.0f));
        addView(ne0Var, uxe.q(46, 46, 0.0f, 19, 13, 0, 13, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, uxe.q(-1, -2, 1.0f, 16, 0, 0, 0, 0));
        dra draVar = new dra(context);
        this.d = draVar;
        int i2 = ctb.G6;
        aub.W(draVar, i2, ysbVar);
        draVar.setTextSize(16);
        draVar.setTypeface(gl.o());
        nr7.i(draVar);
        linearLayout.addView(draVar, uxe.k(0.0f, 0.0f, 0.0f, 2.0f, -1, -2));
        TextView textView = new TextView(context);
        this.e = textView;
        aub.X(textView, i2, ysbVar);
        textView.setTextSize(1, 13.0f);
        textView.setVisibility(8);
        TextView m = yo8.m(linearLayout, textView, uxe.k(0.0f, 0.0f, 0.0f, 1.0f, -1, -2), context);
        this.f = m;
        int i3 = ctb.z6;
        aub.X(m, i3, ysbVar);
        m.setTextSize(1, 14.0f);
        linearLayout.addView(m, uxe.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        addView(linearLayout2, uxe.q(-2, -2, 0.0f, 16, 0, 0, 18, 0));
        TextView textView2 = new TextView(context);
        this.h = textView2;
        of4.x(textView2, i2, ysbVar, 1, 16.0f);
        textView2.setGravity(5);
        TextView m2 = yo8.m(linearLayout2, textView2, uxe.t(-1, -2, 5, 0, 0, 0, 1), context);
        this.n = m2;
        aub.X(m2, i3, ysbVar);
        m2.setTextSize(1, 13.0f);
        m2.setGravity(5);
        linearLayout2.addView(m2, uxe.t(-1, -2, 5, 0, 0, 0, 0));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.s) {
            canvas.drawRect(gl.M(72.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight(), ctb.j0);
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
