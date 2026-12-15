package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
public final class le8 extends cp5 {
    public final gn d;
    public final gn e;
    public final tf1 f;
    public final gn h;
    public final gn n;
    public boolean r;
    public boolean s;
    public final df8 w;
    public final qmb x;
    public final ff8 y;

    public le8(ff8 ff8Var, Context context, df8 df8Var, qmb qmbVar) {
        super(context);
        this.y = ff8Var;
        this.w = df8Var;
        this.x = qmbVar;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.le8.b(android.graphics.Canvas):void");
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.le8.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        qg6 qg6Var;
        ff8 ff8Var = this.y;
        k40 k40Var = ff8Var.n2;
        if (ff8Var.l1 && !ff8Var.D2 && ((gy) k40Var.e) != null && (qg6Var = (qg6) k40Var.b) != null && qg6Var.p() && ((gy) k40Var.e).dispatchTouchEvent(motionEvent)) {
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
        ff8 ff8Var = this.y;
        ff8Var.L0.j();
        setTag(2131296353, null);
        bf8 bf8Var = ff8Var.r1;
        if (bf8Var != null) {
            qmb qmbVar = ((hmb) bf8Var).d;
            qmbVar.Y0 = false;
            qmbVar.U();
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
