package defpackage;

import android.graphics.Typeface;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ViewGroup;
public final class k52 extends GestureDetector.SimpleOnGestureListener {
    public final byte a;
    public final int b;
    public final ViewGroup c;

    public k52(ViewGroup viewGroup, int i, byte b) {
        this.a = b;
        this.c = viewGroup;
        this.b = i;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        switch (this.a) {
            case 1:
                da3 da3Var = (da3) this.c;
                aa3 aa3Var = da3Var.r;
                if (da3Var.n) {
                    da3Var.removeCallbacks(aa3Var);
                }
                da3Var.n = true;
                da3Var.postDelayed(aa3Var, 200L);
                da3Var.h.run();
                return true;
            case 2:
                return true;
            default:
                return super.onDown(motionEvent);
        }
    }

    @Override
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        cy0 cy0Var;
        byte b = this.a;
        ViewGroup viewGroup = this.c;
        switch (b) {
            case 0:
                m52 m52Var = (m52) viewGroup;
                if (m52Var.d || !m52Var.Q) {
                    return false;
                }
                if (m52Var.N && !m52Var.P) {
                    return false;
                }
                if (m52Var.R && !m52Var.b(false)) {
                    return false;
                }
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                float x2 = motionEvent2.getX();
                float y2 = motionEvent2.getY();
                Typeface typeface = an.a;
                float f3 = x2 - x;
                float f4 = y2 - y;
                float sqrt = (float) Math.sqrt((f4 * f4) + (f3 * f3));
                float eventTime = (float) (motionEvent2.getEventTime() - motionEvent.getEventTime());
                if (f2 >= an.M(650.0f) && ((sqrt > an.M(200.0f) || eventTime > 250.0f) && ((cy0Var = m52Var.y) == null || cy0Var.getScrollY() == 0))) {
                    m52Var.x = true;
                    float f5 = m52Var.r;
                    int i = m52Var.L;
                    if (f5 < i && !m52Var.N) {
                        m52Var.d(0.0f);
                    } else if (m52Var.N && m52Var.P && (m52Var.U == (-m52Var.f) + m52Var.e || (f5 <= (-i) && f2 < an.M(1200.0f)))) {
                        m52Var.d((-m52Var.f) + m52Var.e);
                    } else {
                        l52 l52Var = m52Var.J;
                        if (l52Var != null) {
                            l52Var.e(false);
                        }
                    }
                } else if (f2 > -700.0f) {
                    return false;
                } else {
                    float f6 = m52Var.r;
                    float f7 = (-m52Var.f) + m52Var.e;
                    if (f6 <= f7) {
                        return false;
                    }
                    m52Var.x = true;
                    m52Var.d(f7);
                }
                return true;
            case 1:
            default:
                return super.onFling(motionEvent, motionEvent2, f, f2);
            case 2:
                d09 d09Var = (d09) viewGroup;
                if (!d09Var.f && !d09Var.h && f >= 600.0f) {
                    d09Var.e = false;
                    d09Var.h = false;
                    d09Var.a(0.0f, f / 6000.0f);
                }
                return false;
        }
    }

    @Override
    public final boolean onScroll(android.view.MotionEvent r17, android.view.MotionEvent r18, float r19, float r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k52.onScroll(android.view.MotionEvent, android.view.MotionEvent, float, float):boolean");
    }
}
