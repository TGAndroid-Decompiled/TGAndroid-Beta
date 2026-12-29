package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class cv8 extends LinearLayout {
    public int a;
    public final TextView b;
    public final od6 c;
    public LinearLayout d;
    public final j58 e;
    public final ViewGroup f;
    public boolean h;
    public final dv8 n;

    public cv8(dv8 dv8Var, Context context, int i) {
        super(context);
        int i2;
        cd4 cd4Var;
        this.n = dv8Var;
        setOrientation(1);
        zv8 zv8Var = (zv8) dv8Var.m1.get(i);
        byte b = zv8Var.a;
        if (b == 0) {
            ?? li0Var = new li0(context, dv8Var.K0);
            li0Var.b.setOnScrollListener(new wu8(dv8Var, (byte) 1));
            cd4Var = li0Var;
        } else if (b != 14 && b != 28) {
            if (b == 5) {
                cd4Var = new jw8(context, dv8Var.a);
            } else if (b == 10) {
                cd4Var = new qu8(context, dv8Var.K0);
            } else {
                cd4Var = new qgf(context, dv8Var.v1, dv8Var.a, zv8Var.a, dv8Var.K0);
            }
        } else {
            if (b == 28) {
                i2 = 1;
            } else {
                i2 = 0;
            }
            cd4 cd4Var2 = new cd4(i2, dv8Var.K0, context);
            cd4Var2.b.setOnScrollListener(new wu8(dv8Var, (byte) 0));
            cd4Var = cd4Var2;
        }
        this.f = cd4Var;
        addView(cd4Var);
        this.e = cd4Var;
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setGravity(1);
        int i3 = yle.d5;
        sh4.w(textView, i3, dv8Var.K0, 1, 20.0f);
        addView(textView, euh.d(-1, -2.0f, 0, 21.0f, 20.0f, 21.0f, 0.0f));
        od6 od6Var = new od6(context, null);
        this.c = od6Var;
        od6Var.setGravity(1);
        od6Var.setTextSize(1, 15.0f);
        ane.X(od6Var, i3, dv8Var.K0);
        if (!dv8Var.x1) {
            od6Var.setLines(2);
        }
        addView(od6Var, euh.t(-1, -2, 1, 21, 10, 21, 16));
        setImportantForAccessibility(2);
        setClipChildren(false);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.f) {
            if (view instanceof li0) {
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
        boolean z = viewGroup instanceof li0;
        dv8 dv8Var = this.n;
        if (z) {
            ((li0) viewGroup).setTopOffset(dv8Var.E1);
        }
        viewGroup.getLayoutParams().height = dv8Var.s1;
        od6 od6Var = this.c;
        od6Var.setVisibility(0);
        ((ViewGroup.MarginLayoutParams) viewGroup.getLayoutParams()).bottomMargin = 0;
        super.onMeasure(i, i2);
        if (this.h) {
            viewGroup.getLayoutParams().height = getMeasuredHeight() - nm.M(16.0f);
            ((ViewGroup.MarginLayoutParams) viewGroup.getLayoutParams()).bottomMargin = nm.M(16.0f);
            textView.setVisibility(8);
            od6Var.setVisibility(8);
            super.onMeasure(i, i2);
        }
    }
}
