package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.widget.FrameLayout;
public abstract class vh0 extends FrameLayout implements l38 {
    public final cyb a;
    public final gg9 b;
    public final qb6 c;

    public vh0(Context context, cyb cybVar) {
        super(context);
        this.a = cybVar;
        gg9 gg9Var = new gg9(context, cybVar);
        this.b = gg9Var;
        gg9Var.setNestedScrollingEnabled(true);
        gg9Var.setAdapter(a());
        qb6 qb6Var = new qb6(1, false);
        this.c = qb6Var;
        gg9Var.setLayoutManager(qb6Var);
        gg9Var.setClipToPadding(false);
        addView(gg9Var, l3f.c(-1.0f, -1));
    }

    public lg9 a() {
        return new wy0(this, (byte) 2);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        Paint T0 = gyb.T0(this.a);
        if (T0 == null) {
            T0 = gyb.h0;
        }
        canvas.drawLine(0.0f, getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, T0);
    }

    @Override
    public void setOffset(float f) {
        if (Math.abs(f / getMeasuredWidth()) == 1.0f) {
            gg9 gg9Var = this.b;
            if (gg9Var.M(0) == null || gg9Var.M(0).a.getTop() != gg9Var.getPaddingTop()) {
                gg9Var.A0(0);
            }
        }
    }

    public void setTopOffset(int i) {
        this.b.setPadding(0, i, 0, 0);
    }
}
