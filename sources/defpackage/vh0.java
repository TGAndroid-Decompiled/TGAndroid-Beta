package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.widget.FrameLayout;
public abstract class vh0 extends FrameLayout implements h38 {
    public final yxb a;
    public final dg9 b;
    public final nb6 c;

    public vh0(Context context, yxb yxbVar) {
        super(context);
        this.a = yxbVar;
        dg9 dg9Var = new dg9(context, yxbVar);
        this.b = dg9Var;
        dg9Var.setNestedScrollingEnabled(true);
        dg9Var.setAdapter(a());
        nb6 nb6Var = new nb6(1, false);
        this.c = nb6Var;
        dg9Var.setLayoutManager(nb6Var);
        dg9Var.setClipToPadding(false);
        addView(dg9Var, h3f.c(-1.0f, -1));
    }

    public ig9 a() {
        return new wy0(this, (byte) 2);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        Paint T0 = cyb.T0(this.a);
        if (T0 == null) {
            T0 = cyb.h0;
        }
        canvas.drawLine(0.0f, getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, T0);
    }

    @Override
    public void setOffset(float f) {
        if (Math.abs(f / getMeasuredWidth()) == 1.0f) {
            dg9 dg9Var = this.b;
            if (dg9Var.M(0) == null || dg9Var.M(0).a.getTop() != dg9Var.getPaddingTop()) {
                dg9Var.A0(0);
            }
        }
    }

    public void setTopOffset(int i) {
        this.b.setPadding(0, i, 0, 0);
    }
}
