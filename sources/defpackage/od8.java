package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
public final class od8 extends fo5 {
    public final gn d;
    public final gn e;
    public final qf1 f;
    public final gn h;
    public final gn n;
    public boolean r;
    public boolean s;
    public final ge8 w;
    public final zkb x;
    public final ie8 y;

    public od8(ie8 ie8Var, Context context, ge8 ge8Var, zkb zkbVar) {
        super(context);
        this.y = ie8Var;
        this.w = ge8Var;
        this.x = zkbVar;
        t63 t63Var = t63.f;
        this.d = new gn(150L, this, t63Var);
        this.e = new gn(150L, this, t63Var);
        this.f = new qf1(32, 102, 240);
        gn gnVar = new gn(this);
        this.h = gnVar;
        gn gnVar2 = new gn(this);
        this.n = gnVar2;
        gnVar.g = 500L;
        gnVar2.g = 100L;
    }

    public final void b(android.graphics.Canvas r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.od8.b(android.graphics.Canvas):void");
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.od8.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        sf6 sf6Var;
        ie8 ie8Var = this.y;
        k40 k40Var = ie8Var.m2;
        if (ie8Var.k1 && !ie8Var.C2 && ((gy) k40Var.e) != null && (sf6Var = (sf6) k40Var.b) != null && sf6Var.p() && ((gy) k40Var.e).dispatchTouchEvent(motionEvent)) {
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
        setTag(2131296353, new ez(this, (byte) 14));
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ie8 ie8Var = this.y;
        ie8Var.K0.j();
        setTag(2131296353, null);
        ee8 ee8Var = ie8Var.q1;
        if (ee8Var != null) {
            zkb zkbVar = ((qkb) ee8Var).d;
            zkbVar.Y0 = false;
            zkbVar.U();
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.y.V.getLayoutParams();
        layoutParams.rightMargin = bm.M(42.0f);
        layoutParams.topMargin = bm.M(15.0f);
        super.onMeasure(i, i2);
    }
}
