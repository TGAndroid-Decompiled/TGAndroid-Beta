package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class rt8 extends LinearLayout {
    public int a;
    public final TextView b;
    public final gd6 c;
    public LinearLayout d;
    public final i38 e;
    public final ViewGroup f;
    public boolean h;
    public final st8 n;

    public rt8(st8 st8Var, Context context, int i) {
        super(context);
        int i2;
        kc4 kc4Var;
        this.n = st8Var;
        setOrientation(1);
        ou8 ou8Var = (ou8) st8Var.j1.get(i);
        byte b = ou8Var.a;
        if (b == 0) {
            ?? vh0Var = new vh0(context, st8Var.H0);
            vh0Var.b.setOnScrollListener(new lt8(st8Var, (byte) 1));
            kc4Var = vh0Var;
        } else if (b != 14 && b != 28) {
            if (b == 5) {
                kc4Var = new av8(context, st8Var.a);
            } else if (b == 10) {
                kc4Var = new gt8(context, st8Var.H0);
            } else {
                kc4Var = new kqc(context, st8Var.s1, st8Var.a, ou8Var.a, st8Var.H0);
            }
        } else {
            if (b == 28) {
                i2 = 1;
            } else {
                i2 = 0;
            }
            kc4 kc4Var2 = new kc4(i2, st8Var.H0, context);
            kc4Var2.b.setOnScrollListener(new lt8(st8Var, (byte) 0));
            kc4Var = kc4Var2;
        }
        this.f = kc4Var;
        addView(kc4Var);
        this.e = kc4Var;
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setGravity(1);
        int i3 = eyb.d5;
        zu2.s(textView, i3, st8Var.H0, 1, 20.0f);
        addView(textView, j3f.d(-1, -2.0f, 0, 21.0f, 20.0f, 21.0f, 0.0f));
        gd6 gd6Var = new gd6(context, null);
        this.c = gd6Var;
        gd6Var.setGravity(1);
        gd6Var.setTextSize(1, 15.0f);
        gzb.X(gd6Var, i3, st8Var.H0);
        if (!st8Var.u1) {
            gd6Var.setLines(2);
        }
        addView(gd6Var, j3f.t(-1, -2, 1, 21, 10, 21, 16));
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
        st8 st8Var = this.n;
        if (z) {
            ((vh0) viewGroup).setTopOffset(st8Var.B1);
        }
        viewGroup.getLayoutParams().height = st8Var.p1;
        gd6 gd6Var = this.c;
        gd6Var.setVisibility(0);
        ((ViewGroup.MarginLayoutParams) viewGroup.getLayoutParams()).bottomMargin = 0;
        super.onMeasure(i, i2);
        if (this.h) {
            viewGroup.getLayoutParams().height = getMeasuredHeight() - bm.M(16.0f);
            ((ViewGroup.MarginLayoutParams) viewGroup.getLayoutParams()).bottomMargin = bm.M(16.0f);
            textView.setVisibility(8);
            gd6Var.setVisibility(8);
            super.onMeasure(i, i2);
        }
    }
}
