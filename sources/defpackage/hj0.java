package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.widget.FrameLayout;
public abstract class hj0 extends FrameLayout implements oa8 {
    public final z6c a;
    public final un9 b;
    public final bi6 c;

    public hj0(Context context, z6c z6cVar) {
        super(context);
        this.a = z6cVar;
        un9 un9Var = new un9(context, z6cVar);
        this.b = un9Var;
        un9Var.setNestedScrollingEnabled(true);
        un9Var.setAdapter(a());
        bi6 bi6Var = new bi6(1, false);
        this.c = bi6Var;
        un9Var.setLayoutManager(bi6Var);
        un9Var.setClipToPadding(false);
        addView(un9Var, eff.c(-1.0f, -1));
    }

    public zn9 a() {
        return new i01(this, (byte) 2);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        Paint V0 = d7c.V0(this.a);
        if (V0 == null) {
            V0 = d7c.h0;
        }
        canvas.drawLine(0.0f, getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, V0);
    }

    @Override
    public void setOffset(float f) {
        if (Math.abs(f / getMeasuredWidth()) == 1.0f) {
            un9 un9Var = this.b;
            if (un9Var.N(0) == null || un9Var.N(0).a.getTop() != un9Var.getPaddingTop()) {
                un9Var.B0(0);
            }
        }
    }

    public void setTopOffset(int i) {
        this.b.setPadding(0, i, 0, 0);
    }
}
