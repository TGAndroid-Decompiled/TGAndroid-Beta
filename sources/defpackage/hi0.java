package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.widget.FrameLayout;
public abstract class hi0 extends FrameLayout implements y98 {
    public final f6c a;
    public final bn9 b;
    public final ug6 c;

    public hi0(Context context, f6c f6cVar) {
        super(context);
        this.a = f6cVar;
        bn9 bn9Var = new bn9(context, f6cVar);
        this.b = bn9Var;
        bn9Var.setNestedScrollingEnabled(true);
        bn9Var.setAdapter(a());
        ug6 ug6Var = new ug6(1, false);
        this.c = ug6Var;
        bn9Var.setLayoutManager(ug6Var);
        bn9Var.setClipToPadding(false);
        addView(bn9Var, zdf.c(-1.0f, -1));
    }

    public gn9 a() {
        return new kz0(this, (byte) 2);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        Paint T0 = j6c.T0(this.a);
        if (T0 == null) {
            T0 = j6c.h0;
        }
        canvas.drawLine(0.0f, getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, T0);
    }

    @Override
    public void setOffset(float f) {
        if (Math.abs(f / getMeasuredWidth()) == 1.0f) {
            bn9 bn9Var = this.b;
            if (bn9Var.N(0) == null || bn9Var.N(0).a.getTop() != bn9Var.getPaddingTop()) {
                bn9Var.B0(0);
            }
        }
    }

    public void setTopOffset(int i) {
        this.b.setPadding(0, i, 0, 0);
    }
}
