package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
public final class sa8 extends mm5 {
    public final tm d;
    public final tm e;
    public final gf1 f;
    public final tm h;
    public final tm n;
    public boolean r;
    public boolean s;
    public final lb8 w;
    public final gib x;
    public final nb8 y;

    public sa8(nb8 nb8Var, Context context, lb8 lb8Var, gib gibVar) {
        super(context);
        this.y = nb8Var;
        this.w = lb8Var;
        this.x = gibVar;
        j63 j63Var = j63.f;
        this.d = new tm(150L, this, j63Var);
        this.e = new tm(150L, this, j63Var);
        this.f = new gf1(32, 102, 240);
        tm tmVar = new tm(this);
        this.h = tmVar;
        tm tmVar2 = new tm(this);
        this.n = tmVar2;
        tmVar.g = 500L;
        tmVar2.g = 100L;
    }

    public final void b(android.graphics.Canvas r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sa8.b(android.graphics.Canvas):void");
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sa8.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        wd6 wd6Var;
        nb8 nb8Var = this.y;
        z30 z30Var = nb8Var.G2;
        if (nb8Var.E1 && !nb8Var.W2 && ((ux) z30Var.e) != null && (wd6Var = (wd6) z30Var.b) != null && wd6Var.p() && ((ux) z30Var.e).dispatchTouchEvent(motionEvent)) {
            return true;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view != this.y.d1) {
            if (this.r) {
                t31 t31Var = t31.x;
                if (t31Var != null && view == t31Var.e) {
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
        setTag(2131296353, new sy(this, (byte) 14));
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        nb8 nb8Var = this.y;
        nb8Var.e1.j();
        setTag(2131296353, null);
        ib8 ib8Var = nb8Var.K1;
        if (ib8Var != null) {
            gib gibVar = ((xhb) ib8Var).d;
            gibVar.Y0 = false;
            gibVar.U();
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.y.s0.getLayoutParams();
        layoutParams.rightMargin = ol.M(42.0f);
        layoutParams.topMargin = ol.M(15.0f);
        super.onMeasure(i, i2);
    }
}
