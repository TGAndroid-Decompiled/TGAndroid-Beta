package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
public final class mm8 extends uu5 {
    public final go d;
    public final go e;
    public final dh1 f;
    public final go h;
    public final go n;
    public boolean r;
    public boolean s;
    public final dn8 w;
    public final ewb x;
    public final fn8 y;

    public mm8(fn8 fn8Var, Context context, dn8 dn8Var, ewb ewbVar) {
        super(context);
        this.y = fn8Var;
        this.w = dn8Var;
        this.x = ewbVar;
        d93 d93Var = d93.f;
        this.d = new go(150L, this, d93Var);
        this.e = new go(150L, this, d93Var);
        this.f = new dh1(32, 102, 240);
        go goVar = new go(this);
        this.h = goVar;
        go goVar2 = new go(this);
        this.n = goVar2;
        goVar.g = 500L;
        goVar2.g = 100L;
    }

    public final void b(android.graphics.Canvas r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mm8.b(android.graphics.Canvas):void");
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mm8.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        ym6 ym6Var;
        fn8 fn8Var = this.y;
        s50 s50Var = fn8Var.q2;
        if (fn8Var.o1 && !fn8Var.G2 && ((gz) s50Var.e) != null && (ym6Var = (ym6) s50Var.b) != null && ym6Var.p() && ((gz) s50Var.e).dispatchTouchEvent(motionEvent)) {
            return true;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view != this.y.N0) {
            if (this.r) {
                q51 q51Var = q51.x;
                if (q51Var != null && view == q51Var.e) {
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
        setTag(2131296353, new i00(this, (byte) 16));
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        fn8 fn8Var = this.y;
        fn8Var.O0.j();
        setTag(2131296353, null);
        bn8 bn8Var = fn8Var.u1;
        if (bn8Var != null) {
            ewb ewbVar = ((vvb) bn8Var).d;
            ewbVar.b1 = false;
            ewbVar.U();
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.y.c0.getLayoutParams();
        layoutParams.rightMargin = an.M(42.0f);
        layoutParams.topMargin = an.M(15.0f);
        super.onMeasure(i, i2);
    }
}
