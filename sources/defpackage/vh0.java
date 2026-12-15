package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.widget.FrameLayout;
public abstract class vh0 extends FrameLayout implements i38 {
    public final ayb a;
    public final eg9 b;
    public final ob6 c;

    public vh0(Context context, ayb aybVar) {
        super(context);
        this.a = aybVar;
        eg9 eg9Var = new eg9(context, aybVar);
        this.b = eg9Var;
        eg9Var.setNestedScrollingEnabled(true);
        eg9Var.setAdapter(a());
        ob6 ob6Var = new ob6(1, false);
        this.c = ob6Var;
        eg9Var.setLayoutManager(ob6Var);
        eg9Var.setClipToPadding(false);
        addView(eg9Var, j3f.c(-1.0f, -1));
    }

    public jg9 a() {
        return new wy0(this, (byte) 2);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        Paint T0 = eyb.T0(this.a);
        if (T0 == null) {
            T0 = eyb.h0;
        }
        canvas.drawLine(0.0f, getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, T0);
    }

    @Override
    public void setOffset(float f) {
        if (Math.abs(f / getMeasuredWidth()) == 1.0f) {
            eg9 eg9Var = this.b;
            if (eg9Var.M(0) == null || eg9Var.M(0).a.getTop() != eg9Var.getPaddingTop()) {
                eg9Var.A0(0);
            }
        }
    }

    public void setTopOffset(int i) {
        this.b.setPadding(0, i, 0, 0);
    }
}
