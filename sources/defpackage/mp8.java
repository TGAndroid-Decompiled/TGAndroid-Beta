package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class mp8 extends LinearLayout {
    public int a;
    public final TextView b;
    public final t96 c;
    public LinearLayout d;
    public final dz7 e;
    public final ViewGroup f;
    public boolean h;
    public final np8 n;

    public mp8(np8 np8Var, Context context, int i) {
        super(context);
        int i2;
        ta4 ta4Var;
        this.n = np8Var;
        setOrientation(1);
        jq8 jq8Var = (jq8) np8Var.j1.get(i);
        byte b = jq8Var.a;
        if (b == 0) {
            ?? wg0Var = new wg0(context, np8Var.H0);
            wg0Var.b.setOnScrollListener(new gp8(np8Var, (byte) 1));
            ta4Var = wg0Var;
        } else if (b != 14 && b != 28) {
            if (b == 5) {
                ta4Var = new uq8(context, np8Var.a);
            } else if (b == 10) {
                ta4Var = new bp8(context, np8Var.H0);
            } else {
                ta4Var = new clc(context, np8Var.s1, np8Var.a, jq8Var.a, np8Var.H0);
            }
        } else {
            if (b == 28) {
                i2 = 1;
            } else {
                i2 = 0;
            }
            ta4 ta4Var2 = new ta4(i2, np8Var.H0, context);
            ta4Var2.b.setOnScrollListener(new gp8(np8Var, (byte) 0));
            ta4Var = ta4Var2;
        }
        this.f = ta4Var;
        addView(ta4Var);
        this.e = ta4Var;
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setGravity(1);
        int i3 = ctb.j5;
        of4.x(textView, i3, np8Var.H0, 1, 20.0f);
        addView(textView, uxe.d(-1, -2.0f, 0, 21.0f, 20.0f, 21.0f, 0.0f));
        t96 t96Var = new t96(context, null);
        this.c = t96Var;
        t96Var.setGravity(1);
        t96Var.setTextSize(1, 15.0f);
        aub.X(t96Var, i3, np8Var.H0);
        if (!np8Var.u1) {
            t96Var.setLines(2);
        }
        addView(t96Var, uxe.t(-1, -2, 1, 21, 10, 21, 16));
        setImportantForAccessibility(2);
        setClipChildren(false);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.f) {
            if (view instanceof wg0) {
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
        boolean z = viewGroup instanceof wg0;
        np8 np8Var = this.n;
        if (z) {
            ((wg0) viewGroup).setTopOffset(np8Var.B1);
        }
        viewGroup.getLayoutParams().height = np8Var.p1;
        t96 t96Var = this.c;
        t96Var.setVisibility(0);
        ((ViewGroup.MarginLayoutParams) viewGroup.getLayoutParams()).bottomMargin = 0;
        super.onMeasure(i, i2);
        if (this.h) {
            viewGroup.getLayoutParams().height = getMeasuredHeight() - gl.M(16.0f);
            ((ViewGroup.MarginLayoutParams) viewGroup.getLayoutParams()).bottomMargin = gl.M(16.0f);
            textView.setVisibility(8);
            t96Var.setVisibility(8);
            super.onMeasure(i, i2);
        }
    }
}
