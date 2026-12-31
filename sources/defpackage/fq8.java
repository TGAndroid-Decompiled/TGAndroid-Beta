package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class fq8 extends LinearLayout {
    public int a;
    public final TextView b;
    public final aa6 c;
    public LinearLayout d;
    public final z08 e;
    public final ViewGroup f;
    public boolean h;
    public final gq8 n;

    public fq8(gq8 gq8Var, Context context, int i) {
        super(context);
        int i2;
        bb4 bb4Var;
        this.n = gq8Var;
        setOrientation(1);
        ar8 ar8Var = (ar8) gq8Var.m1.get(i);
        byte b = ar8Var.a;
        if (b == 0) {
            ?? fi0Var = new fi0(context, gq8Var.K0);
            fi0Var.b.setOnScrollListener(new zp8(gq8Var, (byte) 1));
            bb4Var = fi0Var;
        } else if (b != 14 && b != 28) {
            if (b == 5) {
                bb4Var = new kr8(context, gq8Var.a);
            } else if (b == 10) {
                bb4Var = new tp8(context, gq8Var.K0);
            } else {
                bb4Var = new sof(context, gq8Var.v1, gq8Var.a, ar8Var.a, gq8Var.K0);
            }
        } else {
            if (b == 28) {
                i2 = 1;
            } else {
                i2 = 0;
            }
            bb4 bb4Var2 = new bb4(i2, gq8Var.K0, context);
            bb4Var2.b.setOnScrollListener(new zp8(gq8Var, (byte) 0));
            bb4Var = bb4Var2;
        }
        this.f = bb4Var;
        addView(bb4Var);
        this.e = bb4Var;
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setGravity(1);
        int i3 = ave.d5;
        of4.x(textView, i3, gq8Var.K0, 1, 20.0f);
        addView(textView, g2i.d(-1, -2.0f, 0, 21.0f, 20.0f, 21.0f, 0.0f));
        aa6 aa6Var = new aa6(context, null);
        this.c = aa6Var;
        aa6Var.setGravity(1);
        aa6Var.setTextSize(1, 15.0f);
        bwe.X(aa6Var, i3, gq8Var.K0);
        if (!gq8Var.x1) {
            aa6Var.setLines(2);
        }
        addView(aa6Var, g2i.t(-1, -2, 1, 21, 10, 21, 16));
        setImportantForAccessibility(2);
        setClipChildren(false);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.f) {
            if (view instanceof fi0) {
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
        boolean z = viewGroup instanceof fi0;
        gq8 gq8Var = this.n;
        if (z) {
            ((fi0) viewGroup).setTopOffset(gq8Var.E1);
        }
        viewGroup.getLayoutParams().height = gq8Var.s1;
        aa6 aa6Var = this.c;
        aa6Var.setVisibility(0);
        ((ViewGroup.MarginLayoutParams) viewGroup.getLayoutParams()).bottomMargin = 0;
        super.onMeasure(i, i2);
        if (this.h) {
            viewGroup.getLayoutParams().height = getMeasuredHeight() - pm.M(16.0f);
            ((ViewGroup.MarginLayoutParams) viewGroup.getLayoutParams()).bottomMargin = pm.M(16.0f);
            textView.setVisibility(8);
            aa6Var.setVisibility(8);
            super.onMeasure(i, i2);
        }
    }
}
