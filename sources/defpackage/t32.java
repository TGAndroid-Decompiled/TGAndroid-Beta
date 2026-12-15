package defpackage;

import android.graphics.Typeface;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ViewGroup;
public final class t32 extends GestureDetector.SimpleOnGestureListener {
    public final byte a;
    public final int b;
    public final ViewGroup c;

    public t32(ViewGroup viewGroup, int i, byte b) {
        this.a = b;
        this.c = viewGroup;
        this.b = i;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        switch (this.a) {
            case 1:
                f83 f83Var = (f83) this.c;
                c83 c83Var = f83Var.r;
                if (f83Var.n) {
                    f83Var.removeCallbacks(c83Var);
                }
                f83Var.n = true;
                f83Var.postDelayed(c83Var, 200L);
                f83Var.h.run();
                return true;
            case 2:
                return true;
            default:
                return super.onDown(motionEvent);
        }
    }

    @Override
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        uw0 uw0Var;
        byte b = this.a;
        ViewGroup viewGroup = this.c;
        switch (b) {
            case 0:
                v32 v32Var = (v32) viewGroup;
                if (v32Var.d || !v32Var.N) {
                    return false;
                }
                if (v32Var.K && !v32Var.M) {
                    return false;
                }
                if (v32Var.O && !v32Var.b(false)) {
                    return false;
                }
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                float x2 = motionEvent2.getX();
                float y2 = motionEvent2.getY();
                Typeface typeface = bm.a;
                float f3 = x2 - x;
                float f4 = y2 - y;
                float sqrt = (float) Math.sqrt((f4 * f4) + (f3 * f3));
                float eventTime = (float) (motionEvent2.getEventTime() - motionEvent.getEventTime());
                if (f2 >= bm.M(650.0f) && ((sqrt > bm.M(200.0f) || eventTime > 250.0f) && ((uw0Var = v32Var.y) == null || uw0Var.getScrollY() == 0))) {
                    v32Var.x = true;
                    float f5 = v32Var.r;
                    int i = v32Var.I;
                    if (f5 < i && !v32Var.K) {
                        v32Var.d(0.0f);
                    } else if (v32Var.K && v32Var.M && (v32Var.R == (-v32Var.f) + v32Var.e || (f5 <= (-i) && f2 < bm.M(1200.0f)))) {
                        v32Var.d((-v32Var.f) + v32Var.e);
                    } else {
                        u32 u32Var = v32Var.G;
                        if (u32Var != null) {
                            u32Var.c(false);
                        }
                    }
                } else if (f2 > -700.0f) {
                    return false;
                } else {
                    float f6 = v32Var.r;
                    float f7 = (-v32Var.f) + v32Var.e;
                    if (f6 <= f7) {
                        return false;
                    }
                    v32Var.x = true;
                    v32Var.d(f7);
                }
                return true;
            case 1:
            default:
                return super.onFling(motionEvent, motionEvent2, f, f2);
            case 2:
                as8 as8Var = (as8) viewGroup;
                if (!as8Var.f && !as8Var.h && f >= 600.0f) {
                    as8Var.e = false;
                    as8Var.h = false;
                    as8Var.a(0.0f, f / 6000.0f);
                }
                return false;
        }
    }

    @Override
    public final boolean onScroll(android.view.MotionEvent r17, android.view.MotionEvent r18, float r19, float r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t32.onScroll(android.view.MotionEvent, android.view.MotionEvent, float, float):boolean");
    }
}
