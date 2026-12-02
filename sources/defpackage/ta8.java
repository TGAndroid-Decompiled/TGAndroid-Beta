package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
public final class ta8 extends nm5 {
    public final tm d;
    public final tm e;
    public final gf1 f;
    public final tm h;
    public final tm n;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ta8.b(android.graphics.Canvas):void");
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ta8.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        xd6 xd6Var;
        ob8 ob8Var = this.y;
        z30 z30Var = ob8Var.G2;
        if (ob8Var.E1 && !ob8Var.W2 && ((ux) z30Var.e) != null && (xd6Var = (xd6) z30Var.b) != null && xd6Var.p() && ((ux) z30Var.e).dispatchTouchEvent(motionEvent)) {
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
        layoutParams.rightMargin = ol.M(42.0f);
        layoutParams.topMargin = ol.M(15.0f);
        super.onMeasure(i, i2);
    }
}
