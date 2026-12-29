package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.widget.FrameLayout;
public abstract class li0 extends FrameLayout implements j58 {
    public final ule a;
    public final ch9 b;
    public final xb6 c;

    public li0(Context context, ule uleVar) {
        super(context);
        this.a = uleVar;
        ch9 ch9Var = new ch9(context, uleVar);
        this.b = ch9Var;
        ch9Var.setNestedScrollingEnabled(true);
        ch9Var.setAdapter(a());
        xb6 xb6Var = new xb6(1, false);
        this.c = xb6Var;
        ch9Var.setLayoutManager(xb6Var);
        ch9Var.setClipToPadding(false);
        addView(ch9Var, euh.c(-1.0f, -1));
    }

    public gh9 a() {
        return new vc(this, (byte) 6);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        Paint V0 = yle.V0(this.a);
        if (V0 == null) {
            V0 = yle.h0;
        }
        canvas.drawLine(0.0f, getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, V0);
    }

    @Override
    public void setOffset(float f) {
        if (Math.abs(f / getMeasuredWidth()) == 1.0f) {
            ch9 ch9Var = this.b;
            if (ch9Var.N(0) == null || ch9Var.N(0).a.getTop() != ch9Var.getPaddingTop()) {
                ch9Var.B0(0);
            }
        }
    }

    public void setTopOffset(int i) {
        this.b.setPadding(0, i, 0, 0);
    }
}
