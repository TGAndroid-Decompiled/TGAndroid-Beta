package defpackage;

import android.graphics.Typeface;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ViewGroup;
public final class m32 extends GestureDetector.SimpleOnGestureListener {
    public final byte a;
    public final int b;
    public final ViewGroup c;

    public m32(ViewGroup viewGroup, int i, byte b) {
        this.a = b;
        this.c = viewGroup;
        this.b = i;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        switch (this.a) {
            case 1:
                h73 h73Var = (h73) this.c;
                e73 e73Var = h73Var.r;
                if (h73Var.n) {
                    h73Var.removeCallbacks(e73Var);
                }
                h73Var.n = true;
                h73Var.postDelayed(e73Var, 200L);
                h73Var.h.run();
                return true;
            case 2:
                return true;
            default:
                return super.onDown(motionEvent);
        }
    }

    @Override
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        cx0 cx0Var;
        byte b = this.a;
        ViewGroup viewGroup = this.c;
        switch (b) {
            case 0:
                o32 o32Var = (o32) viewGroup;
                if (o32Var.d || !o32Var.Q) {
                    return false;
                }
                if (o32Var.N && !o32Var.P) {
                    return false;
                }
                if (o32Var.R && !o32Var.b(false)) {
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
                if (f2 >= nm.M(650.0f) && ((sqrt > nm.M(200.0f) || eventTime > 250.0f) && ((cx0Var = o32Var.y) == null || cx0Var.getScrollY() == 0))) {
                    o32Var.x = true;
                    float f5 = o32Var.r;
                    int i = o32Var.L;
                    if (f5 < i && !o32Var.N) {
                        o32Var.d(0.0f);
                    } else if (o32Var.N && o32Var.P && (o32Var.U == (-o32Var.f) + o32Var.e || (f5 <= (-i) && f2 < nm.M(1200.0f)))) {
                        o32Var.d((-o32Var.f) + o32Var.e);
                    } else {
                        n32 n32Var = o32Var.J;
                        if (n32Var != null) {
                            n32Var.d(false);
                        }
                    }
                } else if (f2 > -700.0f) {
                    return false;
                } else {
                    float f6 = o32Var.r;
                    float f7 = (-o32Var.f) + o32Var.e;
                    if (f6 <= f7) {
                        return false;
                    }
                    o32Var.x = true;
                    o32Var.d(f7);
                }
                return true;
            case 1:
            default:
                return super.onFling(motionEvent, motionEvent2, f, f2);
            case 2:
                tr8 tr8Var = (tr8) viewGroup;
                if (!tr8Var.f && !tr8Var.h && f >= 600.0f) {
                    tr8Var.e = false;
                    tr8Var.h = false;
                    tr8Var.a(0.0f, f / 6000.0f);
                }
                return false;
        }
    }

    @Override
    public final boolean onScroll(android.view.MotionEvent r17, android.view.MotionEvent r18, float r19, float r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m32.onScroll(android.view.MotionEvent, android.view.MotionEvent, float, float):boolean");
    }
}
