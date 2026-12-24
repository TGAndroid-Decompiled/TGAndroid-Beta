package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.widget.FrameLayout;
public abstract class hj0 extends FrameLayout implements nb8 {
    public final h8c a;
    public final uo9 b;
    public final di6 c;

    public hj0(Context context, h8c h8cVar) {
        super(context);
        this.a = h8cVar;
        uo9 uo9Var = new uo9(context, h8cVar);
        this.b = uo9Var;
        uo9Var.setNestedScrollingEnabled(true);
        uo9Var.setAdapter(a());
        di6 di6Var = new di6(1, false);
        this.c = di6Var;
        uo9Var.setLayoutManager(di6Var);
        uo9Var.setClipToPadding(false);
        addView(uo9Var, mgf.c(-1.0f, -1));
    }

    public zo9 a() {
        return new j01(this, (byte) 2);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        Paint V0 = l8c.V0(this.a);
        if (V0 == null) {
            V0 = l8c.h0;
        }
        canvas.drawLine(0.0f, getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, V0);
    }

    @Override
    public void setOffset(float f) {
        if (Math.abs(f / getMeasuredWidth()) == 1.0f) {
            uo9 uo9Var = this.b;
            if (uo9Var.N(0) == null || uo9Var.N(0).a.getTop() != uo9Var.getPaddingTop()) {
                uo9Var.B0(0);
            }
        }
    }

    public void setTopOffset(int i) {
        this.b.setPadding(0, i, 0, 0);
    }
}
