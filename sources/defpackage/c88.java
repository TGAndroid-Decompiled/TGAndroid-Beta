package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
public final class c88 extends mk5 {
    public final mn d;
    public final mn e;
    public final ff1 f;
    public final mn h;
    public final mn n;
    public boolean r;
    public boolean s;
    public final v88 w;
    public final lfb x;
    public final x88 y;

    public c88(x88 x88Var, Context context, v88 v88Var, lfb lfbVar) {
        super(context);
        this.y = x88Var;
        this.w = v88Var;
        this.x = lfbVar;
        r53 r53Var = r53.f;
        this.d = new mn(150L, this, r53Var);
        this.e = new mn(150L, this, r53Var);
        this.f = new ff1(32, 102, 240);
        mn mnVar = new mn(this);
        this.h = mnVar;
        mn mnVar2 = new mn(this);
        this.n = mnVar2;
        mnVar.g = 500L;
        mnVar2.g = 100L;
    }

    public final void b(android.graphics.Canvas r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c88.b(android.graphics.Canvas):void");
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c88.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        wb6 wb6Var;
        x88 x88Var = this.y;
        c40 c40Var = x88Var.C2;
        if (x88Var.A1 && !x88Var.S2 && ((jy) c40Var.e) != null && (wb6Var = (wb6) c40Var.b) != null && wb6Var.p() && ((jy) c40Var.e).dispatchTouchEvent(motionEvent)) {
            return true;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view != this.y.Z0) {
            if (this.r) {
                v31 v31Var = v31.x;
                if (v31Var != null && view == v31Var.e) {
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
        this.y.a1.i();
        setTag(2131296353, new s20(this, (byte) 14));
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        x88 x88Var = this.y;
        x88Var.a1.j();
        setTag(2131296353, null);
        s88 s88Var = x88Var.G1;
        if (s88Var != null) {
            lfb lfbVar = ((cfb) s88Var).d;
            lfbVar.Y0 = false;
            lfbVar.U();
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.y.o0.getLayoutParams();
        layoutParams.rightMargin = hm.L(42.0f);
        layoutParams.topMargin = hm.L(15.0f);
        super.onMeasure(i, i2);
    }
}
