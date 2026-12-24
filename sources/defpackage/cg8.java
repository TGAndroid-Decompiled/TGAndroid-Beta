package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
public final class cg8 extends pp5 {
    public final gn d;
    public final gn e;
    public final qf1 f;
    public final gn h;
    public final gn n;
    public boolean r;
    public boolean s;
    public final tg8 w;
    public final qob x;
    public final vg8 y;

    public cg8(vg8 vg8Var, Context context, tg8 tg8Var, qob qobVar) {
        super(context);
        this.y = vg8Var;
        this.w = tg8Var;
        this.x = qobVar;
        a73 a73Var = a73.f;
        this.d = new gn(150L, this, a73Var);
        this.e = new gn(150L, this, a73Var);
        this.f = new qf1(32, 102, 240);
        gn gnVar = new gn(this);
        this.h = gnVar;
        gn gnVar2 = new gn(this);
        this.n = gnVar2;
        gnVar.g = 500L;
        gnVar2.g = 100L;
    }

    public final void b(android.graphics.Canvas r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cg8.b(android.graphics.Canvas):void");
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cg8.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        eh6 eh6Var;
        vg8 vg8Var = this.y;
        k40 k40Var = vg8Var.n2;
        if (vg8Var.l1 && !vg8Var.D2 && ((gy) k40Var.e) != null && (eh6Var = (eh6) k40Var.b) != null && eh6Var.p() && ((gy) k40Var.e).dispatchTouchEvent(motionEvent)) {
            return true;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view != this.y.K0) {
            if (this.r) {
                b41 b41Var = b41.x;
                if (b41Var != null && view == b41Var.e) {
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
        setTag(2131296353, new dz(this, (byte) 16));
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        vg8 vg8Var = this.y;
        vg8Var.L0.j();
        setTag(2131296353, null);
        rg8 rg8Var = vg8Var.r1;
        if (rg8Var != null) {
            qob qobVar = ((hob) rg8Var).d;
            qobVar.Y0 = false;
            qobVar.U();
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
