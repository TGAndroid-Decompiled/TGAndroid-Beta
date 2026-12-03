package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
public final class ta8 extends om5 {
    public final um d;
    public final um e;
    public final hf1 f;
    public final um h;
    public final um n;
    public boolean r;
    public boolean s;
    public final mb8 w;
    public final hib x;
    public final ob8 y;

    public ta8(ob8 ob8Var, Context context, mb8 mb8Var, hib hibVar) {
        super(context);
        this.y = ob8Var;
        this.w = mb8Var;
        this.x = hibVar;
        k63 k63Var = k63.f;
        this.d = new um(150L, this, k63Var);
        this.e = new um(150L, this, k63Var);
        this.f = new hf1(32, 102, 240);
        um umVar = new um(this);
        this.h = umVar;
        um umVar2 = new um(this);
        this.n = umVar2;
        umVar.g = 500L;
        umVar2.g = 100L;
    }

    public final void b(android.graphics.Canvas r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ta8.b(android.graphics.Canvas):void");
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ta8.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        yd6 yd6Var;
        ob8 ob8Var = this.y;
        a40 a40Var = ob8Var.G2;
        if (ob8Var.E1 && !ob8Var.W2 && ((vx) a40Var.e) != null && (yd6Var = (yd6) a40Var.b) != null && yd6Var.p() && ((vx) a40Var.e).dispatchTouchEvent(motionEvent)) {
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
        ob8 ob8Var = this.y;
        ob8Var.e1.j();
        setTag(2131296353, null);
        jb8 jb8Var = ob8Var.K1;
        if (jb8Var != null) {
            hib hibVar = ((yhb) jb8Var).d;
            hibVar.Y0 = false;
            hibVar.U();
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
