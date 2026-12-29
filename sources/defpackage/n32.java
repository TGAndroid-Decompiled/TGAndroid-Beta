package defpackage;

import android.graphics.Typeface;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ViewGroup;
public final class n32 extends GestureDetector.SimpleOnGestureListener {
    public final byte a;
    public final int b;
    public final ViewGroup c;

    public n32(ViewGroup viewGroup, int i, byte b) {
        this.a = b;
        this.c = viewGroup;
        this.b = i;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        switch (this.a) {
            case 1:
                i73 i73Var = (i73) this.c;
                f73 f73Var = i73Var.r;
                if (i73Var.n) {
                    i73Var.removeCallbacks(f73Var);
                }
                i73Var.n = true;
                i73Var.postDelayed(f73Var, 200L);
                i73Var.h.run();
                return true;
            case 2:
                return true;
            default:
                return super.onDown(motionEvent);
        }
    }

    @Override
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        dx0 dx0Var;
        byte b = this.a;
        ViewGroup viewGroup = this.c;
        switch (b) {
            case 0:
                p32 p32Var = (p32) viewGroup;
                if (p32Var.d || !p32Var.Q) {
                    return false;
                }
                if (p32Var.N && !p32Var.P) {
                    return false;
                }
                if (p32Var.R && !p32Var.b(false)) {
                    return false;
                }
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                float x2 = motionEvent2.getX();
                float y2 = motionEvent2.getY();
                Typeface typeface = nm.a;
                float f3 = x2 - x;
                float f4 = y2 - y;
                float sqrt = (float) Math.sqrt((f4 * f4) + (f3 * f3));
                float eventTime = (float) (motionEvent2.getEventTime() - motionEvent.getEventTime());
                if (f2 >= nm.M(650.0f) && ((sqrt > nm.M(200.0f) || eventTime > 250.0f) && ((dx0Var = p32Var.y) == null || dx0Var.getScrollY() == 0))) {
                    p32Var.x = true;
                    float f5 = p32Var.r;
                    int i = p32Var.L;
                    if (f5 < i && !p32Var.N) {
                        p32Var.d(0.0f);
                    } else if (p32Var.N && p32Var.P && (p32Var.U == (-p32Var.f) + p32Var.e || (f5 <= (-i) && f2 < nm.M(1200.0f)))) {
                        p32Var.d((-p32Var.f) + p32Var.e);
                    } else {
                        o32 o32Var = p32Var.J;
                        if (o32Var != null) {
                            o32Var.d(false);
                        }
                    }
                } else if (f2 > -700.0f) {
                    return false;
                } else {
                    float f6 = p32Var.r;
                    float f7 = (-p32Var.f) + p32Var.e;
                    if (f6 <= f7) {
                        return false;
                    }
                    p32Var.x = true;
                    p32Var.d(f7);
                }
                return true;
            case 1:
            default:
                return super.onFling(motionEvent, motionEvent2, f, f2);
            case 2:
                lt8 lt8Var = (lt8) viewGroup;
                if (!lt8Var.f && !lt8Var.h && f >= 600.0f) {
                    lt8Var.e = false;
                    lt8Var.h = false;
                    lt8Var.a(0.0f, f / 6000.0f);
                }
                return false;
        }
    }

    @Override
    public final boolean onScroll(android.view.MotionEvent r17, android.view.MotionEvent r18, float r19, float r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n32.onScroll(android.view.MotionEvent, android.view.MotionEvent, float, float):boolean");
    }
}
