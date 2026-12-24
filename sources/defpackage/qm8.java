package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
public final class qm8 extends dv5 {
    public final io d;
    public final io e;
    public final jh1 f;
    public final io h;
    public final io n;
    public boolean r;
    public boolean s;
    public final hn8 w;
    public final lwb x;
    public final jn8 y;

    public qm8(jn8 jn8Var, Context context, hn8 hn8Var, lwb lwbVar) {
        super(context);
        this.y = jn8Var;
        this.w = hn8Var;
        this.x = lwbVar;
        m93 m93Var = m93.f;
        this.d = new io(150L, this, m93Var);
        this.e = new io(150L, this, m93Var);
        this.f = new jh1(32, 102, 240);
        io ioVar = new io(this);
        this.h = ioVar;
        io ioVar2 = new io(this);
        this.n = ioVar2;
        ioVar.g = 500L;
        ioVar2.g = 100L;
    }

    public final void b(android.graphics.Canvas r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qm8.b(android.graphics.Canvas):void");
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qm8.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        fn6 fn6Var;
        jn8 jn8Var = this.y;
        u50 u50Var = jn8Var.q2;
        if (jn8Var.o1 && !jn8Var.G2 && ((iz) u50Var.e) != null && (fn6Var = (fn6) u50Var.b) != null && fn6Var.p() && ((iz) u50Var.e).dispatchTouchEvent(motionEvent)) {
            return true;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view != this.y.N0) {
            if (this.r) {
                w51 w51Var = w51.x;
                if (w51Var != null && view == w51Var.e) {
                    if (this.s) {
                        return super.drawChild(canvas, view, j);
                    }
                    return true;
                }
                return super.drawChild(canvas, view, j);
            }
            return super.drawChild(canvas, view, j);
        }
        return true;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.y.O0.i();
        setTag(2131296353, new k00(this, (byte) 16));
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        jn8 jn8Var = this.y;
        jn8Var.O0.j();
        setTag(2131296353, null);
        fn8 fn8Var = jn8Var.u1;
        if (fn8Var != null) {
            lwb lwbVar = ((cwb) fn8Var).d;
            lwbVar.b1 = false;
            lwbVar.U();
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.y.c0.getLayoutParams();
        layoutParams.rightMargin = cn.M(42.0f);
        layoutParams.topMargin = cn.M(15.0f);
        super.onMeasure(i, i2);
    }
}
