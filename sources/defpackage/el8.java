package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
public final class el8 extends wt5 {
    public final hn d;
    public final hn e;
    public final lg1 f;
    public final hn h;
    public final hn n;
    public boolean r;
    public boolean s;
    public final vl8 w;
    public final kub x;
    public final xl8 y;

    public el8(xl8 xl8Var, Context context, vl8 vl8Var, kub kubVar) {
        super(context);
        this.y = xl8Var;
        this.w = vl8Var;
        this.x = kubVar;
        i83 i83Var = i83.f;
        this.d = new hn(150L, this, i83Var);
        this.e = new hn(150L, this, i83Var);
        this.f = new lg1(32, 102, 240);
        hn hnVar = new hn(this);
        this.h = hnVar;
        hn hnVar2 = new hn(this);
        this.n = hnVar2;
        hnVar.g = 500L;
        hnVar2.g = 100L;
    }

    public final void b(android.graphics.Canvas r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.el8.b(android.graphics.Canvas):void");
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.el8.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        wl6 wl6Var;
        xl8 xl8Var = this.y;
        u40 u40Var = xl8Var.q2;
        if (xl8Var.o1 && !xl8Var.G2 && ((iy) u40Var.e) != null && (wl6Var = (wl6) u40Var.b) != null && wl6Var.p() && ((iy) u40Var.e).dispatchTouchEvent(motionEvent)) {
            return true;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view != this.y.N0) {
            if (this.r) {
                w41 w41Var = w41.x;
                if (w41Var != null && view == w41Var.e) {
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
        setTag(2131296353, new iz(this, (byte) 15));
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        xl8 xl8Var = this.y;
        xl8Var.O0.j();
        setTag(2131296353, null);
        tl8 tl8Var = xl8Var.u1;
        if (tl8Var != null) {
            kub kubVar = ((bub) tl8Var).d;
            kubVar.b1 = false;
            kubVar.U();
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.y.c0.getLayoutParams();
        layoutParams.rightMargin = cm.M(42.0f);
        layoutParams.topMargin = cm.M(15.0f);
        super.onMeasure(i, i2);
    }
}
