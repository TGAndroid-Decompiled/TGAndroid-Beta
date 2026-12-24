package defpackage;

import android.graphics.Typeface;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ViewGroup;
public final class r52 extends GestureDetector.SimpleOnGestureListener {
    public final byte a;
    public final int b;
    public final ViewGroup c;

    public r52(ViewGroup viewGroup, int i, byte b) {
        this.a = b;
        this.c = viewGroup;
        this.b = i;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        switch (this.a) {
            case 1:
                ma3 ma3Var = (ma3) this.c;
                ja3 ja3Var = ma3Var.r;
                if (ma3Var.n) {
                    ma3Var.removeCallbacks(ja3Var);
                }
                ma3Var.n = true;
                ma3Var.postDelayed(ja3Var, 200L);
                ma3Var.h.run();
                return true;
            case 2:
                return true;
            default:
                return super.onDown(motionEvent);
        }
    }

    @Override
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        hy0 hy0Var;
        byte b = this.a;
        ViewGroup viewGroup = this.c;
        switch (b) {
            case 0:
                t52 t52Var = (t52) viewGroup;
                if (t52Var.d || !t52Var.Q) {
                    return false;
                }
                if (t52Var.N && !t52Var.P) {
                    return false;
                }
                if (t52Var.R && !t52Var.b(false)) {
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
                if (f2 >= cn.M(650.0f) && ((sqrt > cn.M(200.0f) || eventTime > 250.0f) && ((hy0Var = t52Var.y) == null || hy0Var.getScrollY() == 0))) {
                    t52Var.x = true;
                    float f5 = t52Var.r;
                    int i = t52Var.L;
                    if (f5 < i && !t52Var.N) {
                        t52Var.d(0.0f);
                    } else if (t52Var.N && t52Var.P && (t52Var.U == (-t52Var.f) + t52Var.e || (f5 <= (-i) && f2 < cn.M(1200.0f)))) {
                        t52Var.d((-t52Var.f) + t52Var.e);
                    } else {
                        s52 s52Var = t52Var.J;
                        if (s52Var != null) {
                            s52Var.d(false);
                        }
                    }
                } else if (f2 > -700.0f) {
                    return false;
                } else {
                    float f6 = t52Var.r;
                    float f7 = (-t52Var.f) + t52Var.e;
                    if (f6 <= f7) {
                        return false;
                    }
                    t52Var.x = true;
                    t52Var.d(f7);
                }
                return true;
            case 1:
            default:
                return super.onFling(motionEvent, motionEvent2, f, f2);
            case 2:
                h09 h09Var = (h09) viewGroup;
                if (!h09Var.f && !h09Var.h && f >= 600.0f) {
                    h09Var.e = false;
                    h09Var.h = false;
                    h09Var.a(0.0f, f / 6000.0f);
                }
                return false;
        }
    }

    @Override
    public final boolean onScroll(android.view.MotionEvent r17, android.view.MotionEvent r18, float r19, float r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r52.onScroll(android.view.MotionEvent, android.view.MotionEvent, float, float):boolean");
    }
}
