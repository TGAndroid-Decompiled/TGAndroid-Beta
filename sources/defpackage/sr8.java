package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class sr8 extends LinearLayout {
    public int a;
    public final TextView b;
    public final db6 c;
    public LinearLayout d;
    public final i18 e;
    public final ViewGroup f;
    public boolean h;
    public final tr8 n;

    public sr8(tr8 tr8Var, Context context, int i) {
        super(context);
        int i2;
        qb4 qb4Var;
        this.n = tr8Var;
        setOrientation(1);
        ps8 ps8Var = (ps8) tr8Var.j1.get(i);
        byte b = ps8Var.a;
        if (b == 0) {
            ?? oh0Var = new oh0(context, tr8Var.H0);
            oh0Var.b.setOnScrollListener(new mr8(tr8Var, (byte) 1));
            qb4Var = oh0Var;
        } else if (b != 14 && b != 28) {
            if (b == 5) {
                qb4Var = new at8(context, tr8Var.a);
            } else if (b == 10) {
                qb4Var = new hr8(context, tr8Var.H0);
            } else {
                qb4Var = new xnc(context, tr8Var.s1, tr8Var.a, ps8Var.a, tr8Var.H0);
            }
        } else {
            if (b == 28) {
                i2 = 1;
            } else {
                i2 = 0;
            }
            qb4 qb4Var2 = new qb4(i2, tr8Var.H0, context);
            qb4Var2.b.setOnScrollListener(new mr8(tr8Var, (byte) 0));
            qb4Var = qb4Var2;
        }
        this.f = qb4Var;
        addView(qb4Var);
        this.e = qb4Var;
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setGravity(1);
        int i3 = svb.j5;
        xg4.w(textView, i3, tr8Var.H0, 1, 20.0f);
        addView(textView, n0f.d(-1, -2.0f, 0, 21.0f, 20.0f, 21.0f, 0.0f));
        db6 db6Var = new db6(context, null);
        this.c = db6Var;
        db6Var.setGravity(1);
        db6Var.setTextSize(1, 15.0f);
        qwb.X(db6Var, i3, tr8Var.H0);
        if (!tr8Var.u1) {
            db6Var.setLines(2);
        }
        addView(db6Var, n0f.t(-1, -2, 1, 21, 10, 21, 16));
        setImportantForAccessibility(2);
        setClipChildren(false);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.f) {
            if (view instanceof oh0) {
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
        boolean z = viewGroup instanceof oh0;
        tr8 tr8Var = this.n;
        if (z) {
            ((oh0) viewGroup).setTopOffset(tr8Var.B1);
        }
        viewGroup.getLayoutParams().height = tr8Var.p1;
        db6 db6Var = this.c;
        db6Var.setVisibility(0);
        ((ViewGroup.MarginLayoutParams) viewGroup.getLayoutParams()).bottomMargin = 0;
        super.onMeasure(i, i2);
        if (this.h) {
            viewGroup.getLayoutParams().height = getMeasuredHeight() - ul.M(16.0f);
            ((ViewGroup.MarginLayoutParams) viewGroup.getLayoutParams()).bottomMargin = ul.M(16.0f);
            textView.setVisibility(8);
            db6Var.setVisibility(8);
            super.onMeasure(i, i2);
        }
    }
}
