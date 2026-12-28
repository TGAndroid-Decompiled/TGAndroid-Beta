package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
public final class ie8 extends fp5 {
    public final sn d;
    public final sn e;
    public final uf1 f;
    public final sn h;
    public final sn n;
    public boolean r;
    public boolean s;
    public final ze8 w;
    public final qkb x;
    public final bf8 y;

    public ie8(bf8 bf8Var, Context context, ze8 ze8Var, qkb qkbVar) {
        super(context);
        this.y = bf8Var;
        this.w = ze8Var;
        this.x = qkbVar;
        h63 h63Var = h63.f;
        this.d = new sn(150L, this, h63Var);
        this.e = new sn(150L, this, h63Var);
        this.f = new uf1(32, 102, 240);
        sn snVar = new sn(this);
        this.h = snVar;
        sn snVar2 = new sn(this);
        this.n = snVar2;
        snVar.g = 500L;
        snVar2.g = 100L;
    }

    public final void b(android.graphics.Canvas r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ie8.b(android.graphics.Canvas):void");
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ie8.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        sg6 sg6Var;
        bf8 bf8Var = this.y;
        d50 d50Var = bf8Var.q2;
        if (bf8Var.o1 && !bf8Var.G2 && ((ry) d50Var.e) != null && (sg6Var = (sg6) d50Var.b) != null && sg6Var.p() && ((ry) d50Var.e).dispatchTouchEvent(motionEvent)) {
            return true;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view != this.y.N0) {
            if (this.r) {
                n41 n41Var = n41.x;
                if (n41Var != null && view == n41Var.e) {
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
        bf8 bf8Var = this.y;
        bf8Var.O0.j();
        setTag(2131296353, null);
        xe8 xe8Var = bf8Var.u1;
        if (xe8Var != null) {
            qkb qkbVar = ((hkb) xe8Var).d;
            qkbVar.b1 = false;
            qkbVar.U();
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
