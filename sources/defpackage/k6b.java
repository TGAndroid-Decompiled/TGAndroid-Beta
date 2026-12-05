package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class k6b extends LinearLayout {
    public final int a;
    public final hvb b;
    public final bf0 c;
    public final gta d;
    public final TextView e;
    public final TextView f;
    public final TextView h;
    public final TextView n;
    public boolean r;
    public boolean s;

    public k6b(int i, hvb hvbVar, Context context) {
        super(context);
        this.a = i;
        this.b = hvbVar;
        setOrientation(0);
        bf0 bf0Var = new bf0(context);
        this.c = bf0Var;
        bf0Var.setRoundRadius(pl.M(46.0f));
        addView(bf0Var, j0f.q(46, 46, 0.0f, 19, 13, 0, 13, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, j0f.q(-1, -2, 1.0f, 16, 0, 0, 0, 0));
        gta gtaVar = new gta(context);
        this.d = gtaVar;
        int i2 = lvb.G6;
        jwb.W(gtaVar, i2, hvbVar);
        gtaVar.setTextSize(16);
        gtaVar.setTypeface(pl.o());
        rt7.i(gtaVar);
        linearLayout.addView(gtaVar, j0f.k(0.0f, 0.0f, 0.0f, 2.0f, -1, -2));
        TextView textView = new TextView(context);
        this.e = textView;
        jwb.X(textView, i2, hvbVar);
        textView.setTextSize(1, 13.0f);
        textView.setVisibility(8);
        TextView m = xq8.m(linearLayout, textView, j0f.k(0.0f, 0.0f, 0.0f, 1.0f, -1, -2), context);
        this.f = m;
        int i3 = lvb.z6;
        jwb.X(m, i3, hvbVar);
        m.setTextSize(1, 14.0f);
        linearLayout.addView(m, j0f.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        addView(linearLayout2, j0f.q(-2, -2, 0.0f, 16, 0, 0, 18, 0));
        TextView textView2 = new TextView(context);
        this.h = textView2;
        tg4.x(textView2, i2, hvbVar, 1, 16.0f);
        textView2.setGravity(5);
        TextView m2 = xq8.m(linearLayout2, textView2, j0f.t(-1, -2, 5, 0, 0, 0, 1), context);
        this.n = m2;
        jwb.X(m2, i3, hvbVar);
        m2.setTextSize(1, 13.0f);
        m2.setGravity(5);
        linearLayout2.addView(m2, j0f.t(-1, -2, 5, 0, 0, 0, 0));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.s) {
            canvas.drawRect(pl.M(72.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight(), lvb.j0);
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
        super.onMeasure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(pl.M(f), 1073741824));
    }
}
