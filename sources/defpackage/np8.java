package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class np8 extends LinearLayout {
    public int a;
    public final TextView b;
    public final t96 c;
    public LinearLayout d;
    public final ez7 e;
    public final ViewGroup f;
    public boolean h;
    public final op8 n;

    public np8(op8 op8Var, Context context, int i) {
        super(context);
        int i2;
        sa4 sa4Var;
        this.n = op8Var;
        setOrientation(1);
        kq8 kq8Var = (kq8) op8Var.j1.get(i);
        byte b = kq8Var.a;
        if (b == 0) {
            ?? wg0Var = new wg0(context, op8Var.H0);
            wg0Var.b.setOnScrollListener(new hp8(op8Var, (byte) 1));
            sa4Var = wg0Var;
        } else if (b != 14 && b != 28) {
            if (b == 5) {
                sa4Var = new vq8(context, op8Var.a);
            } else if (b == 10) {
                sa4Var = new cp8(context, op8Var.H0);
            } else {
                sa4Var = new flc(context, op8Var.s1, op8Var.a, kq8Var.a, op8Var.H0);
            }
        } else {
            if (b == 28) {
                i2 = 1;
            } else {
                i2 = 0;
            }
            sa4 sa4Var2 = new sa4(i2, op8Var.H0, context);
            sa4Var2.b.setOnScrollListener(new hp8(op8Var, (byte) 0));
            sa4Var = sa4Var2;
        }
        this.f = sa4Var;
        addView(sa4Var);
        this.e = sa4Var;
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setGravity(1);
        int i3 = etb.j5;
        nf4.x(textView, i3, op8Var.H0, 1, 20.0f);
        addView(textView, vxe.d(-1, -2.0f, 0, 21.0f, 20.0f, 21.0f, 0.0f));
        t96 t96Var = new t96(context, null);
        this.c = t96Var;
        t96Var.setGravity(1);
        t96Var.setTextSize(1, 15.0f);
        cub.X(t96Var, i3, op8Var.H0);
        if (!op8Var.u1) {
            t96Var.setLines(2);
        }
        addView(t96Var, vxe.t(-1, -2, 1, 21, 10, 21, 16));
        setImportantForAccessibility(2);
        setClipChildren(false);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.f) {
            if (view instanceof wg0) {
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
        boolean z = viewGroup instanceof wg0;
        op8 op8Var = this.n;
        if (z) {
            ((wg0) viewGroup).setTopOffset(op8Var.B1);
        }
        viewGroup.getLayoutParams().height = op8Var.p1;
        t96 t96Var = this.c;
        t96Var.setVisibility(0);
        ((ViewGroup.MarginLayoutParams) viewGroup.getLayoutParams()).bottomMargin = 0;
        super.onMeasure(i, i2);
        if (this.h) {
            viewGroup.getLayoutParams().height = getMeasuredHeight() - gl.M(16.0f);
            ((ViewGroup.MarginLayoutParams) viewGroup.getLayoutParams()).bottomMargin = gl.M(16.0f);
            textView.setVisibility(8);
            t96Var.setVisibility(8);
            super.onMeasure(i, i2);
        }
    }
}
