package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class v19 extends LinearLayout {
    public int a;
    public final TextView b;
    public final pj6 c;
    public LinearLayout d;
    public final jb8 e;
    public final ViewGroup f;
    public boolean h;
    public final w19 n;

    public v19(w19 w19Var, Context context, int i) {
        super(context);
        int i2;
        ug4 ug4Var;
        this.n = w19Var;
        setOrientation(1);
        s29 s29Var = (s29) w19Var.m1.get(i);
        byte b = s29Var.a;
        if (b == 0) {
            ?? ej0Var = new ej0(context, w19Var.K0);
            ej0Var.b.setOnScrollListener(new p19(w19Var, (byte) 1));
            ug4Var = ej0Var;
        } else if (b != 14 && b != 28) {
            if (b == 5) {
                ug4Var = new d39(context, w19Var.a);
            } else if (b == 10) {
                ug4Var = new j19(context, w19Var.K0);
            } else {
                ug4Var = new ime(context, w19Var.v1, w19Var.a, s29Var.a, w19Var.K0);
            }
        } else {
            if (b == 28) {
                i2 = 1;
            } else {
                i2 = 0;
            }
            ug4 ug4Var2 = new ug4(i2, w19Var.K0, context);
            ug4Var2.b.setOnScrollListener(new p19(w19Var, (byte) 0));
            ug4Var = ug4Var2;
        }
        this.f = ug4Var;
        addView(ug4Var);
        this.e = ug4Var;
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setGravity(1);
        int i3 = ord.d5;
        kl4.w(textView, i3, w19Var.K0, 1, 20.0f);
        addView(textView, tzg.d(-1, -2.0f, 0, 21.0f, 20.0f, 21.0f, 0.0f));
        pj6 pj6Var = new pj6(context, null);
        this.c = pj6Var;
        pj6Var.setGravity(1);
        pj6Var.setTextSize(1, 15.0f);
        qsd.X(pj6Var, i3, w19Var.K0);
        if (!w19Var.x1) {
            pj6Var.setLines(2);
        }
        addView(pj6Var, tzg.t(-1, -2, 1, 21, 10, 21, 16));
        setImportantForAccessibility(2);
        setClipChildren(false);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.f) {
            if (view instanceof ej0) {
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
        boolean z = viewGroup instanceof ej0;
        w19 w19Var = this.n;
        if (z) {
            ((ej0) viewGroup).setTopOffset(w19Var.E1);
        }
        viewGroup.getLayoutParams().height = w19Var.s1;
        pj6 pj6Var = this.c;
        pj6Var.setVisibility(0);
        ((ViewGroup.MarginLayoutParams) viewGroup.getLayoutParams()).bottomMargin = 0;
        super.onMeasure(i, i2);
        if (this.h) {
            viewGroup.getLayoutParams().height = getMeasuredHeight() - an.M(16.0f);
            ((ViewGroup.MarginLayoutParams) viewGroup.getLayoutParams()).bottomMargin = an.M(16.0f);
            textView.setVisibility(8);
            pj6Var.setVisibility(8);
            super.onMeasure(i, i2);
        }
    }
}
