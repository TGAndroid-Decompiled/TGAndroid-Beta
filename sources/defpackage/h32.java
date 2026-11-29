package defpackage;

import android.graphics.Typeface;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ViewGroup;
public final class h32 extends GestureDetector.SimpleOnGestureListener {
    public final byte a;
    public final int b;
    public final ViewGroup c;

    public h32(ViewGroup viewGroup, int i, byte b) {
        this.a = b;
        this.c = viewGroup;
        this.b = i;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        switch (this.a) {
            case 1:
                r63 r63Var = (r63) this.c;
                o63 o63Var = r63Var.r;
                if (r63Var.n) {
                    r63Var.removeCallbacks(o63Var);
                }
                r63Var.n = true;
                r63Var.postDelayed(o63Var, 200L);
                r63Var.h.run();
                return true;
            case 2:
                return true;
            default:
                return super.onDown(motionEvent);
        }
    }

    @Override
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        mw0 mw0Var;
        byte b = this.a;
        ViewGroup viewGroup = this.c;
        switch (b) {
            case 0:
                j32 j32Var = (j32) viewGroup;
                if (j32Var.d || !j32Var.N) {
                    return false;
                }
                if (j32Var.K && !j32Var.M) {
                    return false;
                }
                if (j32Var.O && !j32Var.b(false)) {
                    return false;
                }
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                float x2 = motionEvent2.getX();
                float y2 = motionEvent2.getY();
                Typeface typeface = hm.a;
                float f3 = x2 - x;
                float f4 = y2 - y;
                float sqrt = (float) Math.sqrt((f4 * f4) + (f3 * f3));
                float eventTime = (float) (motionEvent2.getEventTime() - motionEvent.getEventTime());
                if (f2 >= hm.L(650.0f) && ((sqrt > hm.L(200.0f) || eventTime > 250.0f) && ((mw0Var = j32Var.y) == null || mw0Var.getScrollY() == 0))) {
                    j32Var.x = true;
                    float f5 = j32Var.r;
                    int i = j32Var.I;
                    if (f5 < i && !j32Var.K) {
                        j32Var.d(0.0f);
                    } else if (j32Var.K && j32Var.M && (j32Var.R == (-j32Var.f) + j32Var.e || (f5 <= (-i) && f2 < hm.L(1200.0f)))) {
                        j32Var.d((-j32Var.f) + j32Var.e);
                    } else {
                        i32 i32Var = j32Var.G;
                        if (i32Var != null) {
                            i32Var.d(false);
                        }
                    }
                } else if (f2 > -700.0f) {
                    return false;
                } else {
                    float f6 = j32Var.r;
                    float f7 = (-j32Var.f) + j32Var.e;
                    if (f6 <= f7) {
                        return false;
                    }
                    j32Var.x = true;
                    j32Var.d(f7);
                }
                return true;
            case 1:
            default:
                return super.onFling(motionEvent, motionEvent2, f, f2);
            case 2:
                rl8 rl8Var = (rl8) viewGroup;
                if (!rl8Var.f && !rl8Var.h && f >= 600.0f) {
                    rl8Var.e = false;
                    rl8Var.h = false;
                    rl8Var.a(0.0f, f / 6000.0f);
                }
                return false;
        }
    }

    @Override
    public final boolean onScroll(android.view.MotionEvent r17, android.view.MotionEvent r18, float r19, float r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h32.onScroll(android.view.MotionEvent, android.view.MotionEvent, float, float):boolean");
    }
}
