package defpackage;

import android.graphics.Typeface;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ViewGroup;
public final class l22 extends GestureDetector.SimpleOnGestureListener {
    public final byte a;
    public final int b;
    public final ViewGroup c;

    public l22(ViewGroup viewGroup, int i, byte b) {
        this.a = b;
        this.c = viewGroup;
        this.b = i;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        switch (this.a) {
            case 1:
                t53 t53Var = (t53) this.c;
                q53 q53Var = t53Var.r;
                if (t53Var.n) {
                    t53Var.removeCallbacks(q53Var);
                }
                t53Var.n = true;
                t53Var.postDelayed(q53Var, 200L);
                t53Var.h.run();
                return true;
            case 2:
                return true;
            default:
                return super.onDown(motionEvent);
        }
    }

    @Override
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        nv0 nv0Var;
        byte b = this.a;
        ViewGroup viewGroup = this.c;
        switch (b) {
            case 0:
                n22 n22Var = (n22) viewGroup;
                if (n22Var.d || !n22Var.N) {
                    return false;
                }
                if (n22Var.K && !n22Var.M) {
                    return false;
                }
                if (n22Var.O && !n22Var.b(false)) {
                    return false;
                }
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                float x2 = motionEvent2.getX();
                float y2 = motionEvent2.getY();
                Typeface typeface = gl.a;
                float f3 = x2 - x;
                float f4 = y2 - y;
                float sqrt = (float) Math.sqrt((f4 * f4) + (f3 * f3));
                float eventTime = (float) (motionEvent2.getEventTime() - motionEvent.getEventTime());
                if (f2 >= gl.M(650.0f) && ((sqrt > gl.M(200.0f) || eventTime > 250.0f) && ((nv0Var = n22Var.y) == null || nv0Var.getScrollY() == 0))) {
                    n22Var.x = true;
                    float f5 = n22Var.r;
                    int i = n22Var.I;
                    if (f5 < i && !n22Var.K) {
                        n22Var.d(0.0f);
                    } else if (n22Var.K && n22Var.M && (n22Var.R == (-n22Var.f) + n22Var.e || (f5 <= (-i) && f2 < gl.M(1200.0f)))) {
                        n22Var.d((-n22Var.f) + n22Var.e);
                    } else {
                        m22 m22Var = n22Var.G;
                        if (m22Var != null) {
                            m22Var.e(false);
                        }
                    }
                } else if (f2 > -700.0f) {
                    return false;
                } else {
                    float f6 = n22Var.r;
                    float f7 = (-n22Var.f) + n22Var.e;
                    if (f6 <= f7) {
                        return false;
                    }
                    n22Var.x = true;
                    n22Var.d(f7);
                }
                return true;
            case 1:
            default:
                return super.onFling(motionEvent, motionEvent2, f, f2);
            case 2:
                hl8 hl8Var = (hl8) viewGroup;
                if (!hl8Var.f && !hl8Var.h && f >= 600.0f) {
                    hl8Var.e = false;
                    hl8Var.h = false;
                    hl8Var.a(0.0f, f / 6000.0f);
                }
                return false;
        }
    }

    @Override
    public final boolean onScroll(android.view.MotionEvent r17, android.view.MotionEvent r18, float r19, float r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l22.onScroll(android.view.MotionEvent, android.view.MotionEvent, float, float):boolean");
    }
}
