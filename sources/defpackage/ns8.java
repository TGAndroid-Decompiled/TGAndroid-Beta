package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class ns8 extends LinearLayout {
    public int a;
    public final TextView b;
    public final hc6 c;
    public LinearLayout d;
    public final c28 e;
    public final ViewGroup f;
    public boolean h;
    public final os8 n;

    public ns8(os8 os8Var, Context context, int i) {
        super(context);
        int i2;
        tb4 tb4Var;
        this.n = os8Var;
        setOrientation(1);
        kt8 kt8Var = (kt8) os8Var.j1.get(i);
        byte b = kt8Var.a;
        if (b == 0) {
            ?? vh0Var = new vh0(context, os8Var.H0);
            vh0Var.b.setOnScrollListener(new hs8(os8Var, (byte) 1));
            tb4Var = vh0Var;
        } else if (b != 14 && b != 28) {
            if (b == 5) {
                tb4Var = new wt8(context, os8Var.a);
            } else if (b == 10) {
                tb4Var = new cs8(context, os8Var.H0);
            } else {
                tb4Var = new hoc(context, os8Var.s1, os8Var.a, kt8Var.a, os8Var.H0);
            }
        } else {
            if (b == 28) {
                i2 = 1;
            } else {
                i2 = 0;
            }
            tb4 tb4Var2 = new tb4(i2, os8Var.H0, context);
            tb4Var2.b.setOnScrollListener(new hs8(os8Var, (byte) 0));
            tb4Var = tb4Var2;
        }
        this.f = tb4Var;
        addView(tb4Var);
        this.e = tb4Var;
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setGravity(1);
        int i3 = jwb.j5;
        ah4.w(textView, i3, os8Var.H0, 1, 20.0f);
        addView(textView, b1f.d(-1, -2.0f, 0, 21.0f, 20.0f, 21.0f, 0.0f));
        hc6 hc6Var = new hc6(context, null);
        this.c = hc6Var;
        hc6Var.setGravity(1);
        hc6Var.setTextSize(1, 15.0f);
        hxb.X(hc6Var, i3, os8Var.H0);
        if (!os8Var.u1) {
            hc6Var.setLines(2);
        }
        addView(hc6Var, b1f.t(-1, -2, 1, 21, 10, 21, 16));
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
        os8 os8Var = this.n;
        if (z) {
            ((vh0) viewGroup).setTopOffset(os8Var.B1);
        }
        viewGroup.getLayoutParams().height = os8Var.p1;
        hc6 hc6Var = this.c;
        hc6Var.setVisibility(0);
        ((ViewGroup.MarginLayoutParams) viewGroup.getLayoutParams()).bottomMargin = 0;
        super.onMeasure(i, i2);
        if (this.h) {
            viewGroup.getLayoutParams().height = getMeasuredHeight() - am.M(16.0f);
            ((ViewGroup.MarginLayoutParams) viewGroup.getLayoutParams()).bottomMargin = am.M(16.0f);
            textView.setVisibility(8);
            hc6Var.setVisibility(8);
            super.onMeasure(i, i2);
        }
    }
}
