package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class tt8 extends LinearLayout {
    public int a;
    public final TextView b;
    public final id6 c;
    public LinearLayout d;
    public final l38 e;
    public final ViewGroup f;
    public boolean h;
    public final ut8 n;

    public tt8(ut8 ut8Var, Context context, int i) {
        super(context);
        int i2;
        kc4 kc4Var;
        this.n = ut8Var;
        setOrientation(1);
        qu8 qu8Var = (qu8) ut8Var.j1.get(i);
        byte b = qu8Var.a;
        if (b == 0) {
            ?? vh0Var = new vh0(context, ut8Var.H0);
            vh0Var.b.setOnScrollListener(new nt8(ut8Var, (byte) 1));
            kc4Var = vh0Var;
        } else if (b != 14 && b != 28) {
            if (b == 5) {
                kc4Var = new cv8(context, ut8Var.a);
            } else if (b == 10) {
                kc4Var = new it8(context, ut8Var.H0);
            } else {
                kc4Var = new mqc(context, ut8Var.s1, ut8Var.a, qu8Var.a, ut8Var.H0);
            }
        } else {
            if (b == 28) {
                i2 = 1;
            } else {
                i2 = 0;
            }
            kc4 kc4Var2 = new kc4(i2, ut8Var.H0, context);
            kc4Var2.b.setOnScrollListener(new nt8(ut8Var, (byte) 0));
            kc4Var = kc4Var2;
        }
        this.f = kc4Var;
        addView(kc4Var);
        this.e = kc4Var;
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setGravity(1);
        int i3 = gyb.d5;
        zu2.s(textView, i3, ut8Var.H0, 1, 20.0f);
        addView(textView, l3f.d(-1, -2.0f, 0, 21.0f, 20.0f, 21.0f, 0.0f));
        id6 id6Var = new id6(context, null);
        this.c = id6Var;
        id6Var.setGravity(1);
        id6Var.setTextSize(1, 15.0f);
        izb.X(id6Var, i3, ut8Var.H0);
        if (!ut8Var.u1) {
            id6Var.setLines(2);
        }
        addView(id6Var, l3f.t(-1, -2, 1, 21, 10, 21, 16));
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
        ut8 ut8Var = this.n;
        if (z) {
            ((vh0) viewGroup).setTopOffset(ut8Var.B1);
        }
        viewGroup.getLayoutParams().height = ut8Var.p1;
        id6 id6Var = this.c;
        id6Var.setVisibility(0);
        ((ViewGroup.MarginLayoutParams) viewGroup.getLayoutParams()).bottomMargin = 0;
        super.onMeasure(i, i2);
        if (this.h) {
            viewGroup.getLayoutParams().height = getMeasuredHeight() - bm.M(16.0f);
            ((ViewGroup.MarginLayoutParams) viewGroup.getLayoutParams()).bottomMargin = bm.M(16.0f);
            textView.setVisibility(8);
            id6Var.setVisibility(8);
            super.onMeasure(i, i2);
        }
    }
}
