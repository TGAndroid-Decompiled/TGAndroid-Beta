package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.widget.FrameLayout;
public abstract class ej0 extends FrameLayout implements jb8 {
    public final krd a;
    public final oo9 b;
    public final xh6 c;

    public ej0(Context context, krd krdVar) {
        super(context);
        this.a = krdVar;
        oo9 oo9Var = new oo9(context, krdVar);
        this.b = oo9Var;
        oo9Var.setNestedScrollingEnabled(true);
        oo9Var.setAdapter(a());
        xh6 xh6Var = new xh6(1, false);
        this.c = xh6Var;
        oo9Var.setLayoutManager(xh6Var);
        oo9Var.setClipToPadding(false);
        addView(oo9Var, tzg.c(-1.0f, -1));
    }

    public to9 a() {
        return new zc(this, (byte) 5);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        Paint V0 = ord.V0(this.a);
        if (V0 == null) {
            V0 = ord.h0;
        }
        canvas.drawLine(0.0f, getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, V0);
    }

    @Override
    public void setOffset(float f) {
        if (Math.abs(f / getMeasuredWidth()) == 1.0f) {
            oo9 oo9Var = this.b;
            if (oo9Var.N(0) == null || oo9Var.N(0).a.getTop() != oo9Var.getPaddingTop()) {
                oo9Var.B0(0);
            }
        }
    }

    public void setTopOffset(int i) {
        this.b.setPadding(0, i, 0, 0);
    }
}
