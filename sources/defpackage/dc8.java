package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
public final class dc8 extends vm5 {
    public final um d;
    public final um e;
    public final gf1 f;
    public final um h;
    public final um n;
    public boolean r;
    public boolean s;
    public final uc8 w;
    public final ujb x;
    public final wc8 y;

    public dc8(wc8 wc8Var, Context context, uc8 uc8Var, ujb ujbVar) {
        super(context);
        this.y = wc8Var;
        this.w = uc8Var;
        this.x = ujbVar;
        j63 j63Var = j63.f;
        this.d = new um(150L, this, j63Var);
        this.e = new um(150L, this, j63Var);
        this.f = new gf1(32, 102, 240);
        um umVar = new um(this);
        this.h = umVar;
        um umVar2 = new um(this);
        this.n = umVar2;
        umVar.g = 500L;
        umVar2.g = 100L;
    }

    public final void b(android.graphics.Canvas r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dc8.b(android.graphics.Canvas):void");
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dc8.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        ie6 ie6Var;
        wc8 wc8Var = this.y;
        a40 a40Var = wc8Var.G2;
        if (wc8Var.E1 && !wc8Var.W2 && ((vx) a40Var.e) != null && (ie6Var = (ie6) a40Var.b) != null && ie6Var.p() && ((vx) a40Var.e).dispatchTouchEvent(motionEvent)) {
            return true;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view != this.y.d1) {
            if (this.r) {
                u31 u31Var = u31.x;
                if (u31Var != null && view == u31Var.e) {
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
        this.y.e1.i();
        setTag(2131296353, new ty(this, (byte) 14));
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        wc8 wc8Var = this.y;
        wc8Var.e1.j();
        setTag(2131296353, null);
        sc8 sc8Var = wc8Var.K1;
        if (sc8Var != null) {
            ujb ujbVar = ((ljb) sc8Var).d;
            ujbVar.Y0 = false;
            ujbVar.U();
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.y.s0.getLayoutParams();
        layoutParams.rightMargin = pl.M(42.0f);
        layoutParams.topMargin = pl.M(15.0f);
        super.onMeasure(i, i2);
    }
}
