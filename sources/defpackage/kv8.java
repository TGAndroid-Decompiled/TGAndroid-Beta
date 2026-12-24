package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class kv8 extends LinearLayout {
    public int a;
    public final TextView b;
    public final ud6 c;
    public LinearLayout d;
    public final z48 e;
    public final ViewGroup f;
    public boolean h;
    public final lv8 n;

    public kv8(lv8 lv8Var, Context context, int i) {
        super(context);
        int i2;
        hc4 hc4Var;
        this.n = lv8Var;
        setOrientation(1);
        iw8 iw8Var = (iw8) lv8Var.j1.get(i);
        byte b = iw8Var.a;
        if (b == 0) {
            ?? vh0Var = new vh0(context, lv8Var.H0);
            vh0Var.b.setOnScrollListener(new ev8(lv8Var, (byte) 1));
            hc4Var = vh0Var;
        } else if (b != 14 && b != 28) {
            if (b == 5) {
                hc4Var = new tw8(context, lv8Var.a);
            } else if (b == 10) {
                hc4Var = new yu8(context, lv8Var.H0);
            } else {
                hc4Var = new ttc(context, lv8Var.s1, lv8Var.a, iw8Var.a, lv8Var.H0);
            }
        } else {
            if (b == 28) {
                i2 = 1;
            } else {
                i2 = 0;
            }
            hc4 hc4Var2 = new hc4(i2, lv8Var.H0, context);
            hc4Var2.b.setOnScrollListener(new ev8(lv8Var, (byte) 0));
            hc4Var = hc4Var2;
        }
        this.f = hc4Var;
        addView(hc4Var);
        this.e = hc4Var;
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setGravity(1);
        int i3 = p0c.d5;
        xu2.s(textView, i3, lv8Var.H0, 1, 20.0f);
        addView(textView, o6f.d(-1, -2.0f, 0, 21.0f, 20.0f, 21.0f, 0.0f));
        ud6 ud6Var = new ud6(context, null);
        this.c = ud6Var;
        ud6Var.setGravity(1);
        ud6Var.setTextSize(1, 15.0f);
        r1c.X(ud6Var, i3, lv8Var.H0);
        if (!lv8Var.u1) {
            ud6Var.setLines(2);
        }
        addView(ud6Var, o6f.t(-1, -2, 1, 21, 10, 21, 16));
        setImportantForAccessibility(2);
        setClipChildren(false);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.f) {
            if (view instanceof vh0) {
                setTranslationY(0.0f);
                return super.drawChild(canvas, view, j);
            }
            setTranslationY(this.n.B1);
            canvas.save();
            canvas.clipRect(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        TextView textView = this.b;
        textView.setVisibility(0);
        ViewGroup viewGroup = this.f;
        boolean z = viewGroup instanceof vh0;
        lv8 lv8Var = this.n;
        if (z) {
            ((vh0) viewGroup).setTopOffset(lv8Var.B1);
        }
        viewGroup.getLayoutParams().height = lv8Var.p1;
        ud6 ud6Var = this.c;
        ud6Var.setVisibility(0);
        ((ViewGroup.MarginLayoutParams) viewGroup.getLayoutParams()).bottomMargin = 0;
        super.onMeasure(i, i2);
        if (this.h) {
            viewGroup.getLayoutParams().height = getMeasuredHeight() - bm.M(16.0f);
            ((ViewGroup.MarginLayoutParams) viewGroup.getLayoutParams()).bottomMargin = bm.M(16.0f);
            textView.setVisibility(8);
            ud6Var.setVisibility(8);
            super.onMeasure(i, i2);
        }
    }
}
