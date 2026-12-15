package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class qt8 extends LinearLayout {
    public int a;
    public final TextView b;
    public final fd6 c;
    public LinearLayout d;
    public final h38 e;
    public final ViewGroup f;
    public boolean h;
    public final rt8 n;

    public qt8(rt8 rt8Var, Context context, int i) {
        super(context);
        int i2;
        jc4 jc4Var;
        this.n = rt8Var;
        setOrientation(1);
        nu8 nu8Var = (nu8) rt8Var.j1.get(i);
        byte b = nu8Var.a;
        if (b == 0) {
            ?? vh0Var = new vh0(context, rt8Var.H0);
            vh0Var.b.setOnScrollListener(new kt8(rt8Var, (byte) 1));
            jc4Var = vh0Var;
        } else if (b != 14 && b != 28) {
            if (b == 5) {
                jc4Var = new zu8(context, rt8Var.a);
            } else if (b == 10) {
                jc4Var = new ft8(context, rt8Var.H0);
            } else {
                jc4Var = new iqc(context, rt8Var.s1, rt8Var.a, nu8Var.a, rt8Var.H0);
            }
        } else {
            if (b == 28) {
                i2 = 1;
            } else {
                i2 = 0;
            }
            jc4 jc4Var2 = new jc4(i2, rt8Var.H0, context);
            jc4Var2.b.setOnScrollListener(new kt8(rt8Var, (byte) 0));
            jc4Var = jc4Var2;
        }
        this.f = jc4Var;
        addView(jc4Var);
        this.e = jc4Var;
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setGravity(1);
        int i3 = cyb.d5;
        zu2.s(textView, i3, rt8Var.H0, 1, 20.0f);
        addView(textView, h3f.d(-1, -2.0f, 0, 21.0f, 20.0f, 21.0f, 0.0f));
        fd6 fd6Var = new fd6(context, null);
        this.c = fd6Var;
        fd6Var.setGravity(1);
        fd6Var.setTextSize(1, 15.0f);
        ezb.X(fd6Var, i3, rt8Var.H0);
        if (!rt8Var.u1) {
            fd6Var.setLines(2);
        }
        addView(fd6Var, h3f.t(-1, -2, 1, 21, 10, 21, 16));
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
        rt8 rt8Var = this.n;
        if (z) {
            ((vh0) viewGroup).setTopOffset(rt8Var.B1);
        }
        viewGroup.getLayoutParams().height = rt8Var.p1;
        fd6 fd6Var = this.c;
        fd6Var.setVisibility(0);
        ((ViewGroup.MarginLayoutParams) viewGroup.getLayoutParams()).bottomMargin = 0;
        super.onMeasure(i, i2);
        if (this.h) {
            viewGroup.getLayoutParams().height = getMeasuredHeight() - bm.M(16.0f);
            ((ViewGroup.MarginLayoutParams) viewGroup.getLayoutParams()).bottomMargin = bm.M(16.0f);
            textView.setVisibility(8);
            fd6Var.setVisibility(8);
            super.onMeasure(i, i2);
        }
    }
}
