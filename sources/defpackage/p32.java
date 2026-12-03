package defpackage;

import android.graphics.Typeface;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ViewGroup;
public final class p32 extends GestureDetector.SimpleOnGestureListener {
    public final byte a;
    public final int b;
    public final ViewGroup c;

    public p32(ViewGroup viewGroup, int i, byte b) {
        this.a = b;
        this.c = viewGroup;
        this.b = i;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        switch (this.a) {
            case 1:
                k73 k73Var = (k73) this.c;
                h73 h73Var = k73Var.r;
                if (k73Var.n) {
                    k73Var.removeCallbacks(h73Var);
                }
                k73Var.n = true;
                k73Var.postDelayed(h73Var, 200L);
                k73Var.h.run();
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
                r32 r32Var = (r32) viewGroup;
                if (r32Var.d || !r32Var.N) {
                    return false;
                }
                if (r32Var.K && !r32Var.M) {
                    return false;
                }
                if (r32Var.O && !r32Var.b(false)) {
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
                if (f2 >= pl.M(650.0f) && ((sqrt > pl.M(200.0f) || eventTime > 250.0f) && ((lw0Var = r32Var.y) == null || lw0Var.getScrollY() == 0))) {
                    r32Var.x = true;
                    float f5 = r32Var.r;
                    int i = r32Var.I;
                    if (f5 < i && !r32Var.K) {
                        r32Var.d(0.0f);
                    } else if (r32Var.K && r32Var.M && (r32Var.R == (-r32Var.f) + r32Var.e || (f5 <= (-i) && f2 < pl.M(1200.0f)))) {
                        r32Var.d((-r32Var.f) + r32Var.e);
                    } else {
                        q32 q32Var = r32Var.G;
                        if (q32Var != null) {
                            q32Var.c(false);
                        }
                    }
                } else if (f2 > -700.0f) {
                    return false;
                } else {
                    float f6 = r32Var.r;
                    float f7 = (-r32Var.f) + r32Var.e;
                    if (f6 <= f7) {
                        return false;
                    }
                    r32Var.x = true;
                    r32Var.d(f7);
                }
                return true;
            case 1:
            default:
                return super.onFling(motionEvent, motionEvent2, f, f2);
            case 2:
                mo8 mo8Var = (mo8) viewGroup;
                if (!mo8Var.f && !mo8Var.h && f >= 600.0f) {
                    mo8Var.e = false;
                    mo8Var.h = false;
                    mo8Var.a(0.0f, f / 6000.0f);
                }
                return false;
        }
    }

    @Override
    public final boolean onScroll(android.view.MotionEvent r17, android.view.MotionEvent r18, float r19, float r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p32.onScroll(android.view.MotionEvent, android.view.MotionEvent, float, float):boolean");
    }
}
