package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class bq8 extends LinearLayout {
    public int a;
    public final TextView b;
    public final ma6 c;
    public LinearLayout d;
    public final tz7 e;
    public final ViewGroup f;
    public boolean h;
    public final cq8 n;

    public bq8(cq8 cq8Var, Context context, int i) {
        super(context);
        int i2;
        mb4 mb4Var;
        this.n = cq8Var;
        setOrientation(1);
        yq8 yq8Var = (yq8) cq8Var.j1.get(i);
        byte b = yq8Var.a;
        if (b == 0) {
            ?? jh0Var = new jh0(context, cq8Var.H0);
            jh0Var.b.setOnScrollListener(new vp8(cq8Var, (byte) 1));
            mb4Var = jh0Var;
        } else if (b != 14 && b != 28) {
            if (b == 5) {
                mb4Var = new jr8(context, cq8Var.a);
            } else if (b == 10) {
                mb4Var = new qp8(context, cq8Var.H0);
            } else {
                mb4Var = new zlc(context, cq8Var.s1, cq8Var.a, yq8Var.a, cq8Var.H0);
            }
        } else {
            if (b == 28) {
                i2 = 1;
            } else {
                i2 = 0;
            }
            mb4 mb4Var2 = new mb4(i2, cq8Var.H0, context);
            mb4Var2.b.setOnScrollListener(new vp8(cq8Var, (byte) 0));
            mb4Var = mb4Var2;
        }
        this.f = mb4Var;
        addView(mb4Var);
        this.e = mb4Var;
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setGravity(1);
        int i3 = wtb.j5;
        ig4.w(textView, i3, cq8Var.H0, 1, 20.0f);
        addView(textView, sye.d(-1, -2.0f, 0, 21.0f, 20.0f, 21.0f, 0.0f));
        ma6 ma6Var = new ma6(context, null);
        this.c = ma6Var;
        ma6Var.setGravity(1);
        ma6Var.setTextSize(1, 15.0f);
        uub.X(ma6Var, i3, cq8Var.H0);
        if (!cq8Var.u1) {
            ma6Var.setLines(2);
        }
        addView(ma6Var, sye.t(-1, -2, 1, 21, 10, 21, 16));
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
        cq8 cq8Var = this.n;
        if (z) {
            ((jh0) viewGroup).setTopOffset(cq8Var.B1);
        }
        viewGroup.getLayoutParams().height = cq8Var.p1;
        ma6 ma6Var = this.c;
        ma6Var.setVisibility(0);
        ((ViewGroup.MarginLayoutParams) viewGroup.getLayoutParams()).bottomMargin = 0;
        super.onMeasure(i, i2);
        if (this.h) {
            viewGroup.getLayoutParams().height = getMeasuredHeight() - ol.M(16.0f);
            ((ViewGroup.MarginLayoutParams) viewGroup.getLayoutParams()).bottomMargin = ol.M(16.0f);
            textView.setVisibility(8);
            ma6Var.setVisibility(8);
            super.onMeasure(i, i2);
        }
    }
}
