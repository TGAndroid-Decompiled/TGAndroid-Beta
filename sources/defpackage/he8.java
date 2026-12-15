package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
public final class he8 extends zo5 {
    public final gn d;
    public final gn e;
    public final tf1 f;
    public final gn h;
    public final gn n;
    public boolean r;
    public boolean s;
    public final ze8 w;
    public final gmb x;
    public final bf8 y;

    public he8(bf8 bf8Var, Context context, ze8 ze8Var, gmb gmbVar) {
        super(context);
        this.y = bf8Var;
        this.w = ze8Var;
        this.x = gmbVar;
        f73 f73Var = f73.f;
        this.d = new gn(150L, this, f73Var);
        this.e = new gn(150L, this, f73Var);
        this.f = new tf1(32, 102, 240);
        gn gnVar = new gn(this);
        this.h = gnVar;
        gn gnVar2 = new gn(this);
        this.n = gnVar2;
        gnVar.g = 500L;
        gnVar2.g = 100L;
    }

    public final void b(android.graphics.Canvas r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.he8.b(android.graphics.Canvas):void");
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.he8.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        ng6 ng6Var;
        bf8 bf8Var = this.y;
        k40 k40Var = bf8Var.n2;
        if (bf8Var.l1 && !bf8Var.D2 && ((gy) k40Var.e) != null && (ng6Var = (ng6) k40Var.b) != null && ng6Var.p() && ((gy) k40Var.e).dispatchTouchEvent(motionEvent)) {
            return true;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view != this.y.K0) {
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
        this.y.L0.i();
        setTag(2131296353, new dz(this, (byte) 15));
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        bf8 bf8Var = this.y;
        bf8Var.L0.j();
        setTag(2131296353, null);
        xe8 xe8Var = bf8Var.r1;
        if (xe8Var != null) {
            gmb gmbVar = ((xlb) xe8Var).d;
            gmbVar.Y0 = false;
            gmbVar.U();
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.y.W.getLayoutParams();
        layoutParams.rightMargin = bm.M(42.0f);
        layoutParams.topMargin = bm.M(15.0f);
        super.onMeasure(i, i2);
    }
}
