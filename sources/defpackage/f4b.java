package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class f4b extends LinearLayout {
    public final int a;
    public final atb b;
    public final ne0 c;
    public final era d;
    public final TextView e;
    public final TextView f;
    public final TextView h;
    public final TextView n;
    public boolean r;
    public boolean s;

    public f4b(int i, atb atbVar, Context context) {
        super(context);
        this.a = i;
        this.b = atbVar;
        setOrientation(0);
        ne0 ne0Var = new ne0(context);
        this.c = ne0Var;
        ne0Var.setRoundRadius(gl.M(46.0f));
        addView(ne0Var, vxe.q(46, 46, 0.0f, 19, 13, 0, 13, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, vxe.q(-1, -2, 1.0f, 16, 0, 0, 0, 0));
        era eraVar = new era(context);
        this.d = eraVar;
        int i2 = etb.G6;
        cub.W(eraVar, i2, atbVar);
        eraVar.setTextSize(16);
        eraVar.setTypeface(gl.o());
        or7.i(eraVar);
        linearLayout.addView(eraVar, vxe.k(0.0f, 0.0f, 0.0f, 2.0f, -1, -2));
        TextView textView = new TextView(context);
        this.e = textView;
        cub.X(textView, i2, atbVar);
        textView.setTextSize(1, 13.0f);
        textView.setVisibility(8);
        TextView m = zo8.m(linearLayout, textView, vxe.k(0.0f, 0.0f, 0.0f, 1.0f, -1, -2), context);
        this.f = m;
        int i3 = etb.z6;
        cub.X(m, i3, atbVar);
        m.setTextSize(1, 14.0f);
        linearLayout.addView(m, vxe.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        addView(linearLayout2, vxe.q(-2, -2, 0.0f, 16, 0, 0, 18, 0));
        TextView textView2 = new TextView(context);
        this.h = textView2;
        nf4.x(textView2, i2, atbVar, 1, 16.0f);
        textView2.setGravity(5);
        TextView m2 = zo8.m(linearLayout2, textView2, vxe.t(-1, -2, 5, 0, 0, 0, 1), context);
        this.n = m2;
        cub.X(m2, i3, atbVar);
        m2.setTextSize(1, 13.0f);
        m2.setGravity(5);
        linearLayout2.addView(m2, vxe.t(-1, -2, 5, 0, 0, 0, 0));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.s) {
            canvas.drawRect(gl.M(72.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight(), etb.j0);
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
