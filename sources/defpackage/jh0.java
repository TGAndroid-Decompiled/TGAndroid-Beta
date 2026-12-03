package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.widget.FrameLayout;
public abstract class jh0 extends FrameLayout implements tz7 {
    public final rtb a;
    public final lc9 b;
    public final u86 c;

    public jh0(Context context, rtb rtbVar) {
        super(context);
        this.a = rtbVar;
        lc9 lc9Var = new lc9(context, rtbVar);
        this.b = lc9Var;
        lc9Var.setNestedScrollingEnabled(true);
        lc9Var.setAdapter(a());
        u86 u86Var = new u86(1, false);
        this.c = u86Var;
        lc9Var.setLayoutManager(u86Var);
        lc9Var.setClipToPadding(false);
        addView(lc9Var, sye.c(-1.0f, -1));
    }

    public rc9 a() {
        return new ly0(this, (byte) 2);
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
            lc9 lc9Var = this.b;
            if (lc9Var.L(0) == null || lc9Var.L(0).a.getTop() != lc9Var.getPaddingTop()) {
                lc9Var.z0(0);
            }
        }
    }

    public void setTopOffset(int i) {
        this.b.setPadding(0, i, 0, 0);
    }
}
