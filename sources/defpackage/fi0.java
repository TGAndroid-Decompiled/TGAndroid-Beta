package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.widget.FrameLayout;
public abstract class fi0 extends FrameLayout implements z08 {
    public final wue a;
    public final rb9 b;
    public final l86 c;

    public fi0(Context context, wue wueVar) {
        super(context);
        this.a = wueVar;
        rb9 rb9Var = new rb9(context, wueVar);
        this.b = rb9Var;
        rb9Var.setNestedScrollingEnabled(true);
        rb9Var.setAdapter(a());
        l86 l86Var = new l86(1, false);
        this.c = l86Var;
        rb9Var.setLayoutManager(l86Var);
        rb9Var.setClipToPadding(false);
        addView(rb9Var, g2i.c(-1.0f, -1));
    }

    public vb9 a() {
        return new xc(this, (byte) 6);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        Paint V0 = ave.V0(this.a);
        if (V0 == null) {
            V0 = ave.h0;
        }
        canvas.drawLine(0.0f, getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, V0);
    }

    @Override
    public void setOffset(float f) {
        if (Math.abs(f / getMeasuredWidth()) == 1.0f) {
            rb9 rb9Var = this.b;
            if (rb9Var.N(0) == null || rb9Var.N(0).a.getTop() != rb9Var.getPaddingTop()) {
                rb9Var.B0(0);
            }
        }
    }

    public void setTopOffset(int i) {
        this.b.setPadding(0, i, 0, 0);
    }
}
