package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.widget.FrameLayout;
public abstract class kh0 extends FrameLayout implements uz7 {
    public final stb a;
    public final mc9 b;
    public final w86 c;

    public kh0(Context context, stb stbVar) {
        super(context);
        this.a = stbVar;
        mc9 mc9Var = new mc9(context, stbVar);
        this.b = mc9Var;
        mc9Var.setNestedScrollingEnabled(true);
        mc9Var.setAdapter(a());
        w86 w86Var = new w86(1, false);
        this.c = w86Var;
        mc9Var.setLayoutManager(w86Var);
        mc9Var.setClipToPadding(false);
        addView(mc9Var, sye.c(-1.0f, -1));
    }

    public sc9 a() {
        return new my0(this, (byte) 2);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        Paint U0 = wtb.U0("paintDivider", this.a);
        if (U0 == null) {
            U0 = wtb.j0;
        }
        canvas.drawLine(0.0f, getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, U0);
    }

    @Override
    public void setOffset(float f) {
        if (Math.abs(f / getMeasuredWidth()) == 1.0f) {
            mc9 mc9Var = this.b;
            if (mc9Var.L(0) == null || mc9Var.L(0).a.getTop() != mc9Var.getPaddingTop()) {
                mc9Var.z0(0);
            }
        }
    }

    public void setTopOffset(int i) {
        this.b.setPadding(0, i, 0, 0);
    }
}
