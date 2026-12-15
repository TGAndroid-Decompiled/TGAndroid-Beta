package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class nt8 extends LinearLayout {
    public int a;
    public final TextView b;
    public final dd6 c;
    public LinearLayout d;
    public final d38 e;
    public final ViewGroup f;
    public boolean h;
    public final ot8 n;

    public nt8(ot8 ot8Var, Context context, int i) {
        super(context);
        int i2;
        hc4 hc4Var;
        this.n = ot8Var;
        setOrientation(1);
        ku8 ku8Var = (ku8) ot8Var.j1.get(i);
        byte b = ku8Var.a;
        if (b == 0) {
            ?? vh0Var = new vh0(context, ot8Var.H0);
            vh0Var.b.setOnScrollListener(new ht8(ot8Var, (byte) 1));
            hc4Var = vh0Var;
        } else if (b != 14 && b != 28) {
            if (b == 5) {
                hc4Var = new wu8(context, ot8Var.a);
            } else if (b == 10) {
                hc4Var = new ct8(context, ot8Var.H0);
            } else {
                hc4Var = new aqc(context, ot8Var.s1, ot8Var.a, ku8Var.a, ot8Var.H0);
            }
        } else {
            if (b == 28) {
                i2 = 1;
            } else {
                i2 = 0;
            }
            hc4 hc4Var2 = new hc4(i2, ot8Var.H0, context);
            hc4Var2.b.setOnScrollListener(new ht8(ot8Var, (byte) 0));
            hc4Var = hc4Var2;
        }
        this.f = hc4Var;
        addView(hc4Var);
        this.e = hc4Var;
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setGravity(1);
        int i3 = vxb.d5;
        zu2.s(textView, i3, ot8Var.H0, 1, 20.0f);
        addView(textView, x2f.d(-1, -2.0f, 0, 21.0f, 20.0f, 21.0f, 0.0f));
        dd6 dd6Var = new dd6(context, null);
        this.c = dd6Var;
        dd6Var.setGravity(1);
        dd6Var.setTextSize(1, 15.0f);
        xyb.X(dd6Var, i3, ot8Var.H0);
        if (!ot8Var.u1) {
            dd6Var.setLines(2);
        }
        addView(dd6Var, x2f.t(-1, -2, 1, 21, 10, 21, 16));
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
        ot8 ot8Var = this.n;
        if (z) {
            ((vh0) viewGroup).setTopOffset(ot8Var.B1);
        }
        viewGroup.getLayoutParams().height = ot8Var.p1;
        dd6 dd6Var = this.c;
        dd6Var.setVisibility(0);
        ((ViewGroup.MarginLayoutParams) viewGroup.getLayoutParams()).bottomMargin = 0;
        super.onMeasure(i, i2);
        if (this.h) {
            viewGroup.getLayoutParams().height = getMeasuredHeight() - bm.M(16.0f);
            ((ViewGroup.MarginLayoutParams) viewGroup.getLayoutParams()).bottomMargin = bm.M(16.0f);
            textView.setVisibility(8);
            dd6Var.setVisibility(8);
            super.onMeasure(i, i2);
        }
    }
}
