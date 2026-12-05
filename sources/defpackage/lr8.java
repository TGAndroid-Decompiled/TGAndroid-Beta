package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class lr8 extends LinearLayout {
    public int a;
    public final TextView b;
    public final ya6 c;
    public LinearLayout d;
    public final b18 e;
    public final ViewGroup f;
    public boolean h;
    public final mr8 n;

    public lr8(mr8 mr8Var, Context context, int i) {
        super(context);
        int i2;
        mb4 mb4Var;
        this.n = mr8Var;
        setOrientation(1);
        is8 is8Var = (is8) mr8Var.j1.get(i);
        byte b = is8Var.a;
        if (b == 0) {
            ?? kh0Var = new kh0(context, mr8Var.H0);
            kh0Var.b.setOnScrollListener(new fr8(mr8Var, (byte) 1));
            mb4Var = kh0Var;
        } else if (b != 14 && b != 28) {
            if (b == 5) {
                mb4Var = new ts8(context, mr8Var.a);
            } else if (b == 10) {
                mb4Var = new ar8(context, mr8Var.H0);
            } else {
                mb4Var = new qnc(context, mr8Var.s1, mr8Var.a, is8Var.a, mr8Var.H0);
            }
        } else {
            if (b == 28) {
                i2 = 1;
            } else {
                i2 = 0;
            }
            mb4 mb4Var2 = new mb4(i2, mr8Var.H0, context);
            mb4Var2.b.setOnScrollListener(new fr8(mr8Var, (byte) 0));
            mb4Var = mb4Var2;
        }
        this.f = mb4Var;
        addView(mb4Var);
        this.e = mb4Var;
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setGravity(1);
        int i3 = lvb.j5;
        tg4.x(textView, i3, mr8Var.H0, 1, 20.0f);
        addView(textView, j0f.d(-1, -2.0f, 0, 21.0f, 20.0f, 21.0f, 0.0f));
        ya6 ya6Var = new ya6(context, null);
        this.c = ya6Var;
        ya6Var.setGravity(1);
        ya6Var.setTextSize(1, 15.0f);
        jwb.X(ya6Var, i3, mr8Var.H0);
        if (!mr8Var.u1) {
            ya6Var.setLines(2);
        }
        addView(ya6Var, j0f.t(-1, -2, 1, 21, 10, 21, 16));
        setImportantForAccessibility(2);
        setClipChildren(false);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.f) {
            if (view instanceof kh0) {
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
        boolean z = viewGroup instanceof kh0;
        mr8 mr8Var = this.n;
        if (z) {
            ((kh0) viewGroup).setTopOffset(mr8Var.B1);
        }
        viewGroup.getLayoutParams().height = mr8Var.p1;
        ya6 ya6Var = this.c;
        ya6Var.setVisibility(0);
        ((ViewGroup.MarginLayoutParams) viewGroup.getLayoutParams()).bottomMargin = 0;
        super.onMeasure(i, i2);
        if (this.h) {
            viewGroup.getLayoutParams().height = getMeasuredHeight() - pl.M(16.0f);
            ((ViewGroup.MarginLayoutParams) viewGroup.getLayoutParams()).bottomMargin = pl.M(16.0f);
            textView.setVisibility(8);
            ya6Var.setVisibility(8);
            super.onMeasure(i, i2);
        }
    }
}
