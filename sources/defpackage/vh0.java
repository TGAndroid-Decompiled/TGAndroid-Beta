package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.widget.FrameLayout;
public abstract class vh0 extends FrameLayout implements z48 {
    public final k0c a;
    public final bi9 b;
    public final cc6 c;

    public vh0(Context context, k0c k0cVar) {
        super(context);
        this.a = k0cVar;
        bi9 bi9Var = new bi9(context, k0cVar);
        this.b = bi9Var;
        bi9Var.setNestedScrollingEnabled(true);
        bi9Var.setAdapter(a());
        cc6 cc6Var = new cc6(1, false);
        this.c = cc6Var;
        bi9Var.setLayoutManager(cc6Var);
        bi9Var.setClipToPadding(false);
        addView(bi9Var, o6f.c(-1.0f, -1));
    }

    public gi9 a() {
        return new sy0(this, (byte) 2);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        Paint U0 = p0c.U0(this.a);
        if (U0 == null) {
            U0 = p0c.h0;
        }
        canvas.drawLine(0.0f, getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, U0);
    }

    @Override
    public void setOffset(float f) {
        if (Math.abs(f / getMeasuredWidth()) == 1.0f) {
            bi9 bi9Var = this.b;
            if (bi9Var.N(0) == null || bi9Var.N(0).a.getTop() != bi9Var.getPaddingTop()) {
                bi9Var.B0(0);
            }
        }
    }

    public void setTopOffset(int i) {
        this.b.setPadding(0, i, 0, 0);
    }
}
