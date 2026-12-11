package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
public final class fd8 extends eo5 {
    public final fn d;
    public final fn e;
    public final pf1 f;
    public final fn h;
    public final fn n;
    public boolean r;
    public boolean s;
    public final xd8 w;
    public final ukb x;
    public final zd8 y;

    public fd8(zd8 zd8Var, Context context, xd8 xd8Var, ukb ukbVar) {
        super(context);
        this.y = zd8Var;
        this.w = xd8Var;
        this.x = ukbVar;
        r63 r63Var = r63.f;
        this.d = new fn(150L, this, r63Var);
        this.e = new fn(150L, this, r63Var);
        this.f = new pf1(32, 102, 240);
        fn fnVar = new fn(this);
        this.h = fnVar;
        fn fnVar2 = new fn(this);
        this.n = fnVar2;
        fnVar.g = 500L;
        fnVar2.g = 100L;
    }

    public final void b(android.graphics.Canvas r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fd8.b(android.graphics.Canvas):void");
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fd8.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        rf6 rf6Var;
        zd8 zd8Var = this.y;
        k40 k40Var = zd8Var.m2;
        if (zd8Var.k1 && !zd8Var.C2 && ((fy) k40Var.e) != null && (rf6Var = (rf6) k40Var.b) != null && rf6Var.p() && ((fy) k40Var.e).dispatchTouchEvent(motionEvent)) {
            return true;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view != this.y.J0) {
            if (this.r) {
                e41 e41Var = e41.x;
                if (e41Var != null && view == e41Var.e) {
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
        this.y.K0.i();
        setTag(2131296353, new cz(this, (byte) 15));
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        zd8 zd8Var = this.y;
        zd8Var.K0.j();
        setTag(2131296353, null);
        vd8 vd8Var = zd8Var.q1;
        if (vd8Var != null) {
            ukb ukbVar = ((lkb) vd8Var).d;
            ukbVar.Y0 = false;
            ukbVar.U();
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.y.V.getLayoutParams();
        layoutParams.rightMargin = am.M(42.0f);
        layoutParams.topMargin = am.M(15.0f);
        super.onMeasure(i, i2);
    }
}
