package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.widget.FrameLayout;
public abstract class mh0 extends FrameLayout implements cx7 {
    public final wqb a;
    public final u99 b;
    public final v66 c;

    public mh0(Context context, wqb wqbVar) {
        super(context);
        this.a = wqbVar;
        u99 u99Var = new u99(context, wqbVar);
        this.b = u99Var;
        u99Var.setNestedScrollingEnabled(true);
        u99Var.setAdapter(a());
        v66 v66Var = new v66(1, false);
        this.c = v66Var;
        u99Var.setLayoutManager(v66Var);
        u99Var.setClipToPadding(false);
        addView(u99Var, dve.c(-1.0f, -1));
    }

    public aa9 a() {
        return new ny0(this, (byte) 2);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        Paint U0 = brb.U0("paintDivider", this.a);
        if (U0 == null) {
            U0 = brb.j0;
        }
        canvas.drawLine(0.0f, getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, U0);
    }

    @Override
    public void setOffset(float f) {
        if (Math.abs(f / getMeasuredWidth()) == 1.0f) {
            u99 u99Var = this.b;
            if (u99Var.L(0) == null || u99Var.L(0).a.getTop() != u99Var.getPaddingTop()) {
                u99Var.x0(0);
            }
        }
    }

    public void setTopOffset(int i) {
        this.b.setPadding(0, i, 0, 0);
    }
}
