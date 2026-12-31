package defpackage;

import android.graphics.Typeface;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ViewGroup;
public final class j22 extends GestureDetector.SimpleOnGestureListener {
    public final byte a;
    public final int b;
    public final ViewGroup c;

    public j22(ViewGroup viewGroup, int i, byte b) {
        this.a = b;
        this.c = viewGroup;
        this.b = i;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        switch (this.a) {
            case 1:
                s53 s53Var = (s53) this.c;
                p53 p53Var = s53Var.r;
                if (s53Var.n) {
                    s53Var.removeCallbacks(p53Var);
                }
                s53Var.n = true;
                s53Var.postDelayed(p53Var, 200L);
                s53Var.h.run();
                return true;
            case 2:
                return true;
            default:
                return super.onDown(motionEvent);
        }
    }

    @Override
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        sw0 sw0Var;
        byte b = this.a;
        ViewGroup viewGroup = this.c;
        switch (b) {
            case 0:
                l22 l22Var = (l22) viewGroup;
                if (l22Var.d || !l22Var.Q) {
                    return false;
                }
                if (l22Var.N && !l22Var.P) {
                    return false;
                }
                if (l22Var.R && !l22Var.b(false)) {
                    return false;
                }
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                float x2 = motionEvent2.getX();
                float y2 = motionEvent2.getY();
                Typeface typeface = pm.a;
                float f3 = x2 - x;
                float f4 = y2 - y;
                float sqrt = (float) Math.sqrt((f4 * f4) + (f3 * f3));
                float eventTime = (float) (motionEvent2.getEventTime() - motionEvent.getEventTime());
                if (f2 >= pm.M(650.0f) && ((sqrt > pm.M(200.0f) || eventTime > 250.0f) && ((sw0Var = l22Var.y) == null || sw0Var.getScrollY() == 0))) {
                    l22Var.x = true;
                    float f5 = l22Var.r;
                    int i = l22Var.L;
                    if (f5 < i && !l22Var.N) {
                        l22Var.d(0.0f);
                    } else if (l22Var.N && l22Var.P && (l22Var.U == (-l22Var.f) + l22Var.e || (f5 <= (-i) && f2 < pm.M(1200.0f)))) {
                        l22Var.d((-l22Var.f) + l22Var.e);
                    } else {
                        k22 k22Var = l22Var.J;
                        if (k22Var != null) {
                            k22Var.d(false);
                        }
                    }
                } else if (f2 > -700.0f) {
                    return false;
                } else {
                    float f6 = l22Var.r;
                    float f7 = (-l22Var.f) + l22Var.e;
                    if (f6 <= f7) {
                        return false;
                    }
                    l22Var.x = true;
                    l22Var.d(f7);
                }
                return true;
            case 1:
            default:
                return super.onFling(motionEvent, motionEvent2, f, f2);
            case 2:
                no8 no8Var = (no8) viewGroup;
                if (!no8Var.f && !no8Var.h && f >= 600.0f) {
                    no8Var.e = false;
                    no8Var.h = false;
                    no8Var.a(0.0f, f / 6000.0f);
                }
                return false;
        }
    }

    @Override
    public final boolean onScroll(android.view.MotionEvent r17, android.view.MotionEvent r18, float r19, float r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j22.onScroll(android.view.MotionEvent, android.view.MotionEvent, float, float):boolean");
    }
}
