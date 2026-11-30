package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.widget.FrameLayout;
public abstract class lg0 extends FrameLayout implements sw7 {
    public final kqb a;
    public final l99 b;
    public final a66 c;

    public lg0(Context context, kqb kqbVar) {
        super(context);
        this.a = kqbVar;
        l99 l99Var = new l99(context, kqbVar);
        this.b = l99Var;
        l99Var.setNestedScrollingEnabled(true);
        l99Var.setAdapter(a());
        a66 a66Var = new a66(1, false);
        this.c = a66Var;
        l99Var.setLayoutManager(a66Var);
        l99Var.setClipToPadding(false);
        addView(l99Var, que.c(-1.0f, -1));
    }

    public r99 a() {
        return new ox0(this, (byte) 2);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        Paint U0 = pqb.U0("paintDivider", this.a);
        if (U0 == null) {
            U0 = pqb.j0;
        }
        canvas.drawLine(0.0f, getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, U0);
    }

    @Override
    public void setOffset(float f) {
        if (Math.abs(f / getMeasuredWidth()) == 1.0f) {
            l99 l99Var = this.b;
            if (l99Var.L(0) == null || l99Var.L(0).a.getTop() != l99Var.getPaddingTop()) {
                l99Var.y0(0);
            }
        }
    }

    public void setTopOffset(int i) {
        this.b.setPadding(0, i, 0, 0);
    }
}
