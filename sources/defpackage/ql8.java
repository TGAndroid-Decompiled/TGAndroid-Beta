package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
public final class ql8 extends zu5 {
    public final io d;
    public final io e;
    public final hh1 f;
    public final io h;
    public final io n;
    public boolean r;
    public boolean s;
    public final hm8 w;
    public final nvb x;
    public final jm8 y;

    public ql8(jm8 jm8Var, Context context, hm8 hm8Var, nvb nvbVar) {
        super(context);
        this.y = jm8Var;
        this.w = hm8Var;
        this.x = nvbVar;
        k93 k93Var = k93.f;
        this.d = new io(150L, this, k93Var);
        this.e = new io(150L, this, k93Var);
        this.f = new hh1(32, 102, 240);
        io ioVar = new io(this);
        this.h = ioVar;
        io ioVar2 = new io(this);
        this.n = ioVar2;
        ioVar.g = 500L;
        ioVar2.g = 100L;
    }

    public final void b(android.graphics.Canvas r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ql8.b(android.graphics.Canvas):void");
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ql8.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        cn6 cn6Var;
        jm8 jm8Var = this.y;
        u50 u50Var = jm8Var.q2;
        if (jm8Var.o1 && !jm8Var.G2 && ((iz) u50Var.e) != null && (cn6Var = (cn6) u50Var.b) != null && cn6Var.p() && ((iz) u50Var.e).dispatchTouchEvent(motionEvent)) {
            return true;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view != this.y.N0) {
            if (this.r) {
                u51 u51Var = u51.x;
                if (u51Var != null && view == u51Var.e) {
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
        jm8 jm8Var = this.y;
        jm8Var.O0.j();
        setTag(2131296353, null);
        fm8 fm8Var = jm8Var.u1;
        if (fm8Var != null) {
            nvb nvbVar = ((evb) fm8Var).d;
            nvbVar.b1 = false;
            nvbVar.U();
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
