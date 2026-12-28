package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.widget.FrameLayout;
public abstract class li0 extends FrameLayout implements q38 {
    public final wie a;
    public final kf9 b;
    public final tb6 c;

    public li0(Context context, wie wieVar) {
        super(context);
        this.a = wieVar;
        kf9 kf9Var = new kf9(context, wieVar);
        this.b = kf9Var;
        kf9Var.setNestedScrollingEnabled(true);
        kf9Var.setAdapter(a());
        tb6 tb6Var = new tb6(1, false);
        this.c = tb6Var;
        kf9Var.setLayoutManager(tb6Var);
        kf9Var.setClipToPadding(false);
        addView(kf9Var, nqh.c(-1.0f, -1));
    }

    public of9 a() {
        return new vc(this, (byte) 6);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        Paint V0 = aje.V0(this.a);
        if (V0 == null) {
            V0 = aje.h0;
        }
        canvas.drawLine(0.0f, getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, V0);
    }

    @Override
    public void setOffset(float f) {
        if (Math.abs(f / getMeasuredWidth()) == 1.0f) {
            kf9 kf9Var = this.b;
            if (kf9Var.N(0) == null || kf9Var.N(0).a.getTop() != kf9Var.getPaddingTop()) {
                kf9Var.B0(0);
            }
        }
    }

    public void setTopOffset(int i) {
        this.b.setPadding(0, i, 0, 0);
    }
}
