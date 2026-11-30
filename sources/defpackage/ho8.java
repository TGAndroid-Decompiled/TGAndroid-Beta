package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class ho8 extends LinearLayout {
    public int a;
    public final TextView b;
    public final v86 c;
    public LinearLayout d;
    public final zx7 e;
    public final ViewGroup f;
    public boolean h;
    public final io8 n;

    public ho8(io8 io8Var, Context context, int i) {
        super(context);
        int i2;
        x94 x94Var;
        this.n = io8Var;
        setOrientation(1);
        fp8 fp8Var = (fp8) io8Var.n1.get(i);
        byte b = fp8Var.a;
        if (b == 0) {
            ?? lg0Var = new lg0(context, io8Var.J0);
            lg0Var.b.setOnScrollListener(new bo8(io8Var, (byte) 1));
            x94Var = lg0Var;
        } else if (b != 14 && b != 28) {
            if (b == 5) {
                x94Var = new qp8(context, io8Var.a);
            } else if (b == 10) {
                x94Var = new wn8(context, io8Var.J0);
            } else {
                x94Var = new xjc(context, io8Var.w1, io8Var.a, fp8Var.a, io8Var.J0);
            }
        } else {
            if (b == 28) {
                i2 = 1;
            } else {
                i2 = 0;
            }
            x94 x94Var2 = new x94(i2, io8Var.J0, context);
            x94Var2.b.setOnScrollListener(new bo8(io8Var, (byte) 0));
            x94Var = x94Var2;
        }
        this.f = x94Var;
        addView(x94Var);
        this.e = x94Var;
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setGravity(1);
        int i3 = xrb.j5;
        se4.x(textView, i3, io8Var.J0, 1, 20.0f);
        addView(textView, rwe.d(-1, -2.0f, 0, 21.0f, 20.0f, 21.0f, 0.0f));
        v86 v86Var = new v86(context, null);
        this.c = v86Var;
        v86Var.setGravity(1);
        v86Var.setTextSize(1, 15.0f);
        vsb.X(v86Var, i3, io8Var.J0);
        if (!io8Var.y1) {
            v86Var.setLines(2);
        }
        addView(v86Var, rwe.t(-1, -2, 1, 21, 10, 21, 16));
        setImportantForAccessibility(2);
        setClipChildren(false);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.f) {
            if (view instanceof lg0) {
                setTranslationY(0.0f);
                return super.drawChild(canvas, view, j);
            }
            setTranslationY(this.n.F1);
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
        boolean z = viewGroup instanceof lg0;
        io8 io8Var = this.n;
        if (z) {
            ((lg0) viewGroup).setTopOffset(io8Var.F1);
        }
        viewGroup.getLayoutParams().height = io8Var.t1;
        v86 v86Var = this.c;
        v86Var.setVisibility(0);
        ((ViewGroup.MarginLayoutParams) viewGroup.getLayoutParams()).bottomMargin = 0;
        super.onMeasure(i, i2);
        if (this.h) {
            viewGroup.getLayoutParams().height = getMeasuredHeight() - hl.M(16.0f);
            ((ViewGroup.MarginLayoutParams) viewGroup.getLayoutParams()).bottomMargin = hl.M(16.0f);
            textView.setVisibility(8);
            v86Var.setVisibility(8);
            super.onMeasure(i, i2);
        }
    }
}
