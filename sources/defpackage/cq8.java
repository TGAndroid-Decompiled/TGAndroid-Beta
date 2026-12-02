package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class cq8 extends LinearLayout {
    public int a;
    public final TextView b;
    public final na6 c;
    public LinearLayout d;
    public final uz7 e;
    public final ViewGroup f;
    public boolean h;
    public final dq8 n;

    public cq8(dq8 dq8Var, Context context, int i) {
        super(context);
        int i2;
        nb4 nb4Var;
        this.n = dq8Var;
        setOrientation(1);
        zq8 zq8Var = (zq8) dq8Var.j1.get(i);
        byte b = zq8Var.a;
        if (b == 0) {
            ?? jh0Var = new jh0(context, dq8Var.H0);
            jh0Var.b.setOnScrollListener(new wp8(dq8Var, (byte) 1));
            nb4Var = jh0Var;
        } else if (b != 14 && b != 28) {
            if (b == 5) {
                nb4Var = new kr8(context, dq8Var.a);
            } else if (b == 10) {
                nb4Var = new rp8(context, dq8Var.H0);
            } else {
                nb4Var = new amc(context, dq8Var.s1, dq8Var.a, zq8Var.a, dq8Var.H0);
            }
        } else {
            if (b == 28) {
                i2 = 1;
            } else {
                i2 = 0;
            }
            nb4 nb4Var2 = new nb4(i2, dq8Var.H0, context);
            nb4Var2.b.setOnScrollListener(new wp8(dq8Var, (byte) 0));
            nb4Var = nb4Var2;
        }
        this.f = nb4Var;
        addView(nb4Var);
        this.e = nb4Var;
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setGravity(1);
        int i3 = xtb.j5;
        jg4.w(textView, i3, dq8Var.H0, 1, 20.0f);
        addView(textView, tye.d(-1, -2.0f, 0, 21.0f, 20.0f, 21.0f, 0.0f));
        na6 na6Var = new na6(context, null);
        this.c = na6Var;
        na6Var.setGravity(1);
        na6Var.setTextSize(1, 15.0f);
        vub.X(na6Var, i3, dq8Var.H0);
        if (!dq8Var.u1) {
            na6Var.setLines(2);
        }
        addView(na6Var, tye.t(-1, -2, 1, 21, 10, 21, 16));
        setImportantForAccessibility(2);
        setClipChildren(false);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.f) {
            if (view instanceof jh0) {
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
        boolean z = viewGroup instanceof jh0;
        dq8 dq8Var = this.n;
        if (z) {
            ((jh0) viewGroup).setTopOffset(dq8Var.B1);
        }
        viewGroup.getLayoutParams().height = dq8Var.p1;
        na6 na6Var = this.c;
        na6Var.setVisibility(0);
        ((ViewGroup.MarginLayoutParams) viewGroup.getLayoutParams()).bottomMargin = 0;
        super.onMeasure(i, i2);
        if (this.h) {
            viewGroup.getLayoutParams().height = getMeasuredHeight() - ol.M(16.0f);
            ((ViewGroup.MarginLayoutParams) viewGroup.getLayoutParams()).bottomMargin = ol.M(16.0f);
            textView.setVisibility(8);
            na6Var.setVisibility(8);
            super.onMeasure(i, i2);
        }
    }
}
