package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.widget.FrameLayout;
public abstract class jh0 extends FrameLayout implements uz7 {
    public final stb a;
    public final mc9 b;
    public final v86 c;

    public jh0(Context context, stb stbVar) {
        super(context);
        this.a = stbVar;
        mc9 mc9Var = new mc9(context, stbVar);
        this.b = mc9Var;
        mc9Var.setNestedScrollingEnabled(true);
        mc9Var.setAdapter(a());
        v86 v86Var = new v86(1, false);
        this.c = v86Var;
        mc9Var.setLayoutManager(v86Var);
        mc9Var.setClipToPadding(false);
        addView(mc9Var, tye.c(-1.0f, -1));
    }

    public sc9 a() {
        return new ly0(this, (byte) 2);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        Paint U0 = xtb.U0("paintDivider", this.a);
        if (U0 == null) {
            U0 = xtb.j0;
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
