package defpackage;

import android.graphics.Typeface;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ViewGroup;
public final class o32 extends GestureDetector.SimpleOnGestureListener {
    public final byte a;
    public final int b;
    public final ViewGroup c;

    public o32(ViewGroup viewGroup, int i, byte b) {
        this.a = b;
        this.c = viewGroup;
        this.b = i;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        switch (this.a) {
            case 1:
                j73 j73Var = (j73) this.c;
                g73 g73Var = j73Var.r;
                if (j73Var.n) {
                    j73Var.removeCallbacks(g73Var);
                }
                j73Var.n = true;
                j73Var.postDelayed(g73Var, 200L);
                j73Var.h.run();
                return true;
            case 2:
                return true;
            default:
                return super.onDown(motionEvent);
        }
    }

    @Override
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        lw0 lw0Var;
        byte b = this.a;
        ViewGroup viewGroup = this.c;
        switch (b) {
            case 0:
                q32 q32Var = (q32) viewGroup;
                if (q32Var.d || !q32Var.N) {
                    return false;
                }
                if (q32Var.K && !q32Var.M) {
                    return false;
                }
                if (q32Var.O && !q32Var.b(false)) {
                    return false;
                }
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                float x2 = motionEvent2.getX();
                float y2 = motionEvent2.getY();
                Typeface typeface = pl.a;
                float f3 = x2 - x;
                float f4 = y2 - y;
                float sqrt = (float) Math.sqrt((f4 * f4) + (f3 * f3));
                float eventTime = (float) (motionEvent2.getEventTime() - motionEvent.getEventTime());
                if (f2 >= pl.M(650.0f) && ((sqrt > pl.M(200.0f) || eventTime > 250.0f) && ((lw0Var = q32Var.y) == null || lw0Var.getScrollY() == 0))) {
                    q32Var.x = true;
                    float f5 = q32Var.r;
                    int i = q32Var.I;
                    if (f5 < i && !q32Var.K) {
                        q32Var.d(0.0f);
                    } else if (q32Var.K && q32Var.M && (q32Var.R == (-q32Var.f) + q32Var.e || (f5 <= (-i) && f2 < pl.M(1200.0f)))) {
                        q32Var.d((-q32Var.f) + q32Var.e);
                    } else {
                        p32 p32Var = q32Var.G;
                        if (p32Var != null) {
                            p32Var.c(false);
                        }
                    }
                } else if (f2 > -700.0f) {
                    return false;
                } else {
                    float f6 = q32Var.r;
                    float f7 = (-q32Var.f) + q32Var.e;
                    if (f6 <= f7) {
                        return false;
                    }
                    q32Var.x = true;
                    q32Var.d(f7);
                }
                return true;
            case 1:
            default:
                return super.onFling(motionEvent, motionEvent2, f, f2);
            case 2:
                up8 up8Var = (up8) viewGroup;
                if (!up8Var.f && !up8Var.h && f >= 600.0f) {
                    up8Var.e = false;
                    up8Var.h = false;
                    up8Var.a(0.0f, f / 6000.0f);
                }
                return false;
        }
    }

    @Override
    public final boolean onScroll(android.view.MotionEvent r17, android.view.MotionEvent r18, float r19, float r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o32.onScroll(android.view.MotionEvent, android.view.MotionEvent, float, float):boolean");
    }
}
