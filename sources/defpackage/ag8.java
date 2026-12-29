package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
public final class ag8 extends hp5 {
    public final sn d;
    public final sn e;
    public final vf1 f;
    public final sn h;
    public final sn n;
    public boolean r;
    public boolean s;
    public final rg8 w;
    public final lmb x;
    public final tg8 y;

    public ag8(tg8 tg8Var, Context context, rg8 rg8Var, lmb lmbVar) {
        super(context);
        this.y = tg8Var;
        this.w = rg8Var;
        this.x = lmbVar;
        i63 i63Var = i63.f;
        this.d = new sn(150L, this, i63Var);
        this.e = new sn(150L, this, i63Var);
        this.f = new vf1(32, 102, 240);
        sn snVar = new sn(this);
        this.h = snVar;
        sn snVar2 = new sn(this);
        this.n = snVar2;
        snVar.g = 500L;
        snVar2.g = 100L;
    }

    public final void b(android.graphics.Canvas r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ag8.b(android.graphics.Canvas):void");
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ag8.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        wg6 wg6Var;
        tg8 tg8Var = this.y;
        d50 d50Var = tg8Var.q2;
        if (tg8Var.o1 && !tg8Var.G2 && ((ry) d50Var.e) != null && (wg6Var = (wg6) d50Var.b) != null && wg6Var.p() && ((ry) d50Var.e).dispatchTouchEvent(motionEvent)) {
            return true;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view != this.y.N0) {
            if (this.r) {
                o41 o41Var = o41.x;
                if (o41Var != null && view == o41Var.e) {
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
        setTag(2131296353, new tz(this, (byte) 16));
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        tg8 tg8Var = this.y;
        tg8Var.O0.j();
        setTag(2131296353, null);
        pg8 pg8Var = tg8Var.u1;
        if (pg8Var != null) {
            lmb lmbVar = ((cmb) pg8Var).d;
            lmbVar.b1 = false;
            lmbVar.U();
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.y.c0.getLayoutParams();
        layoutParams.rightMargin = nm.M(42.0f);
        layoutParams.topMargin = nm.M(15.0f);
        super.onMeasure(i, i2);
    }
}
