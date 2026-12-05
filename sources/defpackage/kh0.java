package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.widget.FrameLayout;
public abstract class kh0 extends FrameLayout implements b18 {
    public final hvb a;
    public final td9 b;
    public final g96 c;

    public kh0(Context context, hvb hvbVar) {
        super(context);
        this.a = hvbVar;
        td9 td9Var = new td9(context, hvbVar);
        this.b = td9Var;
        td9Var.setNestedScrollingEnabled(true);
        td9Var.setAdapter(a());
        g96 g96Var = new g96(1, false);
        this.c = g96Var;
        td9Var.setLayoutManager(g96Var);
        td9Var.setClipToPadding(false);
        addView(td9Var, j0f.c(-1.0f, -1));
    }

    public yd9 a() {
        return new my0(this, (byte) 2);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        Paint U0 = lvb.U0("paintDivider", this.a);
        if (U0 == null) {
            U0 = lvb.j0;
        }
        canvas.drawLine(0.0f, getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, U0);
    }

    @Override
    public void setOffset(float f) {
        if (Math.abs(f / getMeasuredWidth()) == 1.0f) {
            td9 td9Var = this.b;
            if (td9Var.L(0) == null || td9Var.L(0).a.getTop() != td9Var.getPaddingTop()) {
                td9Var.z0(0);
            }
        }
    }

    public void setTopOffset(int i) {
        this.b.setPadding(0, i, 0, 0);
    }
}
