package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import android.widget.HorizontalScrollView;
public final class no7 extends scc implements wa4 {
    public final int n3;
    public final int o3;
    public ya4 p3;
    public float q3;
    public float r3;
    public float s3;
    public boolean t3;
    public boolean u3;
    public boolean v3;
    public boolean w3;
    public ValueAnimator x3;
    public boolean y3;
    public final qo7 z3;

    public no7(defpackage.qo7 r10, android.content.Context r11, int r12, defpackage.f r13, defpackage.cg r14, defpackage.wh r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.no7.<init>(qo7, android.content.Context, int, f, cg, wh):void");
    }

    @Override
    public final boolean J0(View view, float f, float f2) {
        if (view instanceof ya4) {
            ya4 ya4Var = (ya4) view;
            HorizontalScrollView horizontalScrollView = ya4Var.y;
            if (ya4Var.R > 0.0f && horizontalScrollView.getVisibility() == 0 && f2 >= horizontalScrollView.getTop() && f2 <= horizontalScrollView.getBottom()) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final boolean N1(android.view.MotionEvent r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.no7.N1(android.view.MotionEvent):boolean");
    }

    public final void O1(float f) {
        boolean z;
        float L = hm.L(88.0f);
        float max = Math.max(0.0f, f);
        if (max > L) {
            max = te4.A(max, L, 0.3f, L);
        }
        this.s3 = max;
        if (max >= L) {
            z = true;
        } else {
            z = false;
        }
        if (z != this.v3) {
            this.v3 = z;
            if (z) {
                try {
                    View view = this.z3.fragmentView;
                    if (view != null) {
                        view.performHapticFeedback(3, 2);
                    }
                } catch (Exception unused) {
                }
            }
        }
        this.p3.o(this.w3, max);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (!this.y3 && (view instanceof ya4) && ((ya4) view).n0) {
            return false;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void i0(View view) {
        super.i0(view);
        if (view instanceof ya4) {
            ((ya4) view).p();
        }
    }

    @Override
    public final void m(Canvas canvas, View view, long j) {
        this.y3 = true;
        drawChild(canvas, view, j);
        this.y3 = false;
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (N1(motionEvent)) {
            return true;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.u3) {
            N1(motionEvent);
            return true;
        } else if (motionEvent.getActionMasked() != 0 && N1(motionEvent)) {
            MotionEvent obtain = MotionEvent.obtain(motionEvent);
            obtain.setAction(3);
            super.onTouchEvent(obtain);
            obtain.recycle();
            return true;
        } else {
            return super.onTouchEvent(motionEvent);
        }
    }
}
