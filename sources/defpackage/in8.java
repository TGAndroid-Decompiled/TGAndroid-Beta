package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class in8 extends LinearLayout {
    public int a;
    public final TextView b;
    public final n86 c;
    public LinearLayout d;
    public final cx7 e;
    public final ViewGroup f;
    public boolean h;
    public final jn8 n;

    public in8(jn8 jn8Var, Context context, int i) {
        super(context);
        int i2;
        pa4 pa4Var;
        this.n = jn8Var;
        setOrientation(1);
        fo8 fo8Var = (fo8) jn8Var.n1.get(i);
        byte b = fo8Var.a;
        if (b == 0) {
            ?? mh0Var = new mh0(context, jn8Var.J0);
            mh0Var.b.setOnScrollListener(new cn8(jn8Var, (byte) 1));
            pa4Var = mh0Var;
        } else if (b != 14 && b != 28) {
            if (b == 5) {
                pa4Var = new qo8(context, jn8Var.a);
            } else if (b == 10) {
                pa4Var = new xm8(context, jn8Var.J0);
            } else {
                pa4Var = new ajc(context, jn8Var.w1, jn8Var.a, fo8Var.a, jn8Var.J0);
            }
        } else {
            if (b == 28) {
                i2 = 1;
            } else {
                i2 = 0;
            }
            pa4 pa4Var2 = new pa4(i2, jn8Var.J0, context);
            pa4Var2.b.setOnScrollListener(new cn8(jn8Var, (byte) 0));
            pa4Var = pa4Var2;
        }
        this.f = pa4Var;
        addView(pa4Var);
        this.e = pa4Var;
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setGravity(1);
        int i3 = brb.j5;
        te4.w(textView, i3, jn8Var.J0, 1, 20.0f);
        addView(textView, dve.d(-1, -2.0f, 0, 21.0f, 20.0f, 21.0f, 0.0f));
        n86 n86Var = new n86(context, null);
        this.c = n86Var;
        n86Var.setGravity(1);
        n86Var.setTextSize(1, 15.0f);
        asb.X(n86Var, i3, jn8Var.J0);
        if (!jn8Var.y1) {
            n86Var.setLines(2);
        }
        addView(n86Var, dve.t(-1, -2, 1, 21, 10, 21, 16));
        setImportantForAccessibility(2);
        setClipChildren(false);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.f) {
            if (view instanceof mh0) {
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
        boolean z = viewGroup instanceof mh0;
        jn8 jn8Var = this.n;
        if (z) {
            ((mh0) viewGroup).setTopOffset(jn8Var.F1);
        }
        viewGroup.getLayoutParams().height = jn8Var.t1;
        n86 n86Var = this.c;
        n86Var.setVisibility(0);
        ((ViewGroup.MarginLayoutParams) viewGroup.getLayoutParams()).bottomMargin = 0;
        super.onMeasure(i, i2);
        if (this.h) {
            viewGroup.getLayoutParams().height = getMeasuredHeight() - hm.L(16.0f);
            ((ViewGroup.MarginLayoutParams) viewGroup.getLayoutParams()).bottomMargin = hm.L(16.0f);
            textView.setVisibility(8);
            n86Var.setVisibility(8);
            super.onMeasure(i, i2);
        }
    }
}
