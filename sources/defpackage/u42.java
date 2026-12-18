package defpackage;

import android.graphics.Typeface;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ViewGroup;
public final class u42 extends GestureDetector.SimpleOnGestureListener {
    public final byte a;
    public final int b;
    public final ViewGroup c;

    public u42(ViewGroup viewGroup, int i, byte b) {
        this.a = b;
        this.c = viewGroup;
        this.b = i;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        switch (this.a) {
            case 1:
                i93 i93Var = (i93) this.c;
                f93 f93Var = i93Var.r;
                if (i93Var.n) {
                    i93Var.removeCallbacks(f93Var);
                }
                i93Var.n = true;
                i93Var.postDelayed(f93Var, 200L);
                i93Var.h.run();
                return true;
            case 2:
                return true;
            default:
                return super.onDown(motionEvent);
        }
    }

    @Override
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        ix0 ix0Var;
        byte b = this.a;
        ViewGroup viewGroup = this.c;
        switch (b) {
            case 0:
                w42 w42Var = (w42) viewGroup;
                if (w42Var.d || !w42Var.Q) {
                    return false;
                }
                if (w42Var.N && !w42Var.P) {
                    return false;
                }
                if (w42Var.R && !w42Var.b(false)) {
                    return false;
                }
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                float x2 = motionEvent2.getX();
                float y2 = motionEvent2.getY();
                Typeface typeface = cm.a;
                float f3 = x2 - x;
                float f4 = y2 - y;
                float sqrt = (float) Math.sqrt((f4 * f4) + (f3 * f3));
                float eventTime = (float) (motionEvent2.getEventTime() - motionEvent.getEventTime());
                if (f2 >= cm.M(650.0f) && ((sqrt > cm.M(200.0f) || eventTime > 250.0f) && ((ix0Var = w42Var.y) == null || ix0Var.getScrollY() == 0))) {
                    w42Var.x = true;
                    float f5 = w42Var.r;
                    int i = w42Var.L;
                    if (f5 < i && !w42Var.N) {
                        w42Var.d(0.0f);
                    } else if (w42Var.N && w42Var.P && (w42Var.U == (-w42Var.f) + w42Var.e || (f5 <= (-i) && f2 < cm.M(1200.0f)))) {
                        w42Var.d((-w42Var.f) + w42Var.e);
                    } else {
                        v42 v42Var = w42Var.J;
                        if (v42Var != null) {
                            v42Var.d(false);
                        }
                    }
                } else if (f2 > -700.0f) {
                    return false;
                } else {
                    float f6 = w42Var.r;
                    float f7 = (-w42Var.f) + w42Var.e;
                    if (f6 <= f7) {
                        return false;
                    }
                    w42Var.x = true;
                    w42Var.d(f7);
                }
                return true;
            case 1:
            default:
                return super.onFling(motionEvent, motionEvent2, f, f2);
            case 2:
                uy8 uy8Var = (uy8) viewGroup;
                if (!uy8Var.f && !uy8Var.h && f >= 600.0f) {
                    uy8Var.e = false;
                    uy8Var.h = false;
                    uy8Var.a(0.0f, f / 6000.0f);
                }
                return false;
        }
    }

    @Override
    public final boolean onScroll(android.view.MotionEvent r17, android.view.MotionEvent r18, float r19, float r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u42.onScroll(android.view.MotionEvent, android.view.MotionEvent, float, float):boolean");
    }
}
