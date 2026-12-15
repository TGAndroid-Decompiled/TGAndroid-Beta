package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.widget.FrameLayout;
public abstract class vh0 extends FrameLayout implements d38 {
    public final rxb a;
    public final ag9 b;
    public final lb6 c;

    public vh0(Context context, rxb rxbVar) {
        super(context);
        this.a = rxbVar;
        ag9 ag9Var = new ag9(context, rxbVar);
        this.b = ag9Var;
        ag9Var.setNestedScrollingEnabled(true);
        ag9Var.setAdapter(a());
        lb6 lb6Var = new lb6(1, false);
        this.c = lb6Var;
        ag9Var.setLayoutManager(lb6Var);
        ag9Var.setClipToPadding(false);
        addView(ag9Var, x2f.c(-1.0f, -1));
    }

    public fg9 a() {
        return new wy0(this, (byte) 2);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        Paint T0 = vxb.T0(this.a);
        if (T0 == null) {
            T0 = vxb.h0;
        }
        canvas.drawLine(0.0f, getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, T0);
    }

    @Override
    public void setOffset(float f) {
        if (Math.abs(f / getMeasuredWidth()) == 1.0f) {
            ag9 ag9Var = this.b;
            if (ag9Var.M(0) == null || ag9Var.M(0).a.getTop() != ag9Var.getPaddingTop()) {
                ag9Var.A0(0);
            }
        }
    }

    public void setTopOffset(int i) {
        this.b.setPadding(0, i, 0, 0);
    }
}
