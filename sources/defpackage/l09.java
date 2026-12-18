package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class l09 extends LinearLayout {
    public int a;
    public final TextView b;
    public final mi6 c;
    public LinearLayout d;
    public final y98 e;
    public final ViewGroup f;
    public boolean h;
    public final m09 n;

    public l09(m09 m09Var, Context context, int i) {
        super(context);
        int i2;
        xf4 xf4Var;
        this.n = m09Var;
        setOrientation(1);
        j19 j19Var = (j19) m09Var.m1.get(i);
        byte b = j19Var.a;
        if (b == 0) {
            ?? hi0Var = new hi0(context, m09Var.K0);
            hi0Var.b.setOnScrollListener(new f09(m09Var, (byte) 1));
            xf4Var = hi0Var;
        } else if (b != 14 && b != 28) {
            if (b == 5) {
                xf4Var = new u19(context, m09Var.a);
            } else if (b == 10) {
                xf4Var = new zz8(context, m09Var.K0);
            } else {
                xf4Var = new s0d(context, m09Var.v1, m09Var.a, j19Var.a, m09Var.K0);
            }
        } else {
            if (b == 28) {
                i2 = 1;
            } else {
                i2 = 0;
            }
            xf4 xf4Var2 = new xf4(i2, m09Var.K0, context);
            xf4Var2.b.setOnScrollListener(new f09(m09Var, (byte) 0));
            xf4Var = xf4Var2;
        }
        this.f = xf4Var;
        addView(xf4Var);
        this.e = xf4Var;
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setGravity(1);
        int i3 = j6c.d5;
        nk4.w(textView, i3, m09Var.K0, 1, 20.0f);
        addView(textView, zdf.d(-1, -2.0f, 0, 21.0f, 20.0f, 21.0f, 0.0f));
        mi6 mi6Var = new mi6(context, null);
        this.c = mi6Var;
        mi6Var.setGravity(1);
        mi6Var.setTextSize(1, 15.0f);
        m7c.X(mi6Var, i3, m09Var.K0);
        if (!m09Var.x1) {
            mi6Var.setLines(2);
        }
        addView(mi6Var, zdf.t(-1, -2, 1, 21, 10, 21, 16));
        setImportantForAccessibility(2);
        setClipChildren(false);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.f) {
            if (view instanceof hi0) {
                setTranslationY(0.0f);
                return super.drawChild(canvas, view, j);
            }
            setTranslationY(this.n.E1);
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
        boolean z = viewGroup instanceof hi0;
        m09 m09Var = this.n;
        if (z) {
            ((hi0) viewGroup).setTopOffset(m09Var.E1);
        }
        viewGroup.getLayoutParams().height = m09Var.s1;
        mi6 mi6Var = this.c;
        mi6Var.setVisibility(0);
        ((ViewGroup.MarginLayoutParams) viewGroup.getLayoutParams()).bottomMargin = 0;
        super.onMeasure(i, i2);
        if (this.h) {
            viewGroup.getLayoutParams().height = getMeasuredHeight() - cm.M(16.0f);
            ((ViewGroup.MarginLayoutParams) viewGroup.getLayoutParams()).bottomMargin = cm.M(16.0f);
            textView.setVisibility(8);
            mi6Var.setVisibility(8);
            super.onMeasure(i, i2);
        }
    }
}
