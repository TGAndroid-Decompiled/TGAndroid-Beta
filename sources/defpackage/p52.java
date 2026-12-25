package defpackage;

import android.graphics.Typeface;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ViewGroup;
public final class p52 extends GestureDetector.SimpleOnGestureListener {
    public final byte a;
    public final int b;
    public final ViewGroup c;

    public p52(ViewGroup viewGroup, int i, byte b) {
        this.a = b;
        this.c = viewGroup;
        this.b = i;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        switch (this.a) {
            case 1:
                ka3 ka3Var = (ka3) this.c;
                ha3 ha3Var = ka3Var.r;
                if (ka3Var.n) {
                    ka3Var.removeCallbacks(ha3Var);
                }
                ka3Var.n = true;
                ka3Var.postDelayed(ha3Var, 200L);
                ka3Var.h.run();
                return true;
            case 2:
                return true;
            default:
                return super.onDown(motionEvent);
        }
    }

    @Override
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        gy0 gy0Var;
        byte b = this.a;
        ViewGroup viewGroup = this.c;
        switch (b) {
            case 0:
                r52 r52Var = (r52) viewGroup;
                if (r52Var.d || !r52Var.Q) {
                    return false;
                }
                if (r52Var.N && !r52Var.P) {
                    return false;
                }
                if (r52Var.R && !r52Var.b(false)) {
                    return false;
                }
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                float x2 = motionEvent2.getX();
                float y2 = motionEvent2.getY();
                Typeface typeface = cn.a;
                float f3 = x2 - x;
                float f4 = y2 - y;
                float sqrt = (float) Math.sqrt((f4 * f4) + (f3 * f3));
                float eventTime = (float) (motionEvent2.getEventTime() - motionEvent.getEventTime());
                if (f2 >= cn.M(650.0f) && ((sqrt > cn.M(200.0f) || eventTime > 250.0f) && ((gy0Var = r52Var.y) == null || gy0Var.getScrollY() == 0))) {
                    r52Var.x = true;
                    float f5 = r52Var.r;
                    int i = r52Var.L;
                    if (f5 < i && !r52Var.N) {
                        r52Var.d(0.0f);
                    } else if (r52Var.N && r52Var.P && (r52Var.U == (-r52Var.f) + r52Var.e || (f5 <= (-i) && f2 < cn.M(1200.0f)))) {
                        r52Var.d((-r52Var.f) + r52Var.e);
                    } else {
                        q52 q52Var = r52Var.J;
                        if (q52Var != null) {
                            q52Var.d(false);
                        }
                    }
                } else if (f2 > -700.0f) {
                    return false;
                } else {
                    float f6 = r52Var.r;
                    float f7 = (-r52Var.f) + r52Var.e;
                    if (f6 <= f7) {
                        return false;
                    }
                    r52Var.x = true;
                    r52Var.d(f7);
                }
                return true;
            case 1:
            default:
                return super.onFling(motionEvent, motionEvent2, f, f2);
            case 2:
                iz8 iz8Var = (iz8) viewGroup;
                if (!iz8Var.f && !iz8Var.h && f >= 600.0f) {
                    iz8Var.e = false;
                    iz8Var.h = false;
                    iz8Var.a(0.0f, f / 6000.0f);
                }
                return false;
        }
    }

    @Override
    public final boolean onScroll(android.view.MotionEvent r17, android.view.MotionEvent r18, float r19, float r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p52.onScroll(android.view.MotionEvent, android.view.MotionEvent, float, float):boolean");
    }
}
