package defpackage;

import android.app.Activity;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;
public final class jtf extends FrameLayout {
    public float a;
    public float b;
    public boolean c;
    public long d;
    public final mtf e;

    public jtf(mtf mtfVar, Activity activity) {
        super(activity);
        this.e = mtfVar;
    }

    @Override
    public final boolean drawChild(android.graphics.Canvas r5, android.view.View r6, long r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jtf.drawChild(android.graphics.Canvas, android.view.View, long):boolean");
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        mtf mtfVar = this.e;
        zsf zsfVar = mtfVar.W0;
        if (motionEvent.getActionMasked() == 1) {
            mtfVar.H.b(false, false);
            mtfVar.w.a();
            pm.r(zsfVar);
            if (mtfVar.s0 == 3) {
                pm.i3(zsfVar, 10000L);
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        hvf hvfVar;
        xvf xvfVar;
        mtf mtfVar = this.e;
        zsf zsfVar = mtfVar.W0;
        if (motionEvent.getActionMasked() == 1) {
            mtfVar.H.b(false, false);
            mtfVar.w.a();
            pm.r(zsfVar);
            if (mtfVar.s0 == 3) {
                pm.i3(zsfVar, 10000L);
            }
        }
        if (!mtfVar.k1 && !mtfVar.d1 && !mtfVar.j1 && motionEvent.getActionMasked() != 0) {
            mtfVar.e();
            return false;
        }
        if (motionEvent.getActionMasked() == 0) {
            mtfVar.k1 = false;
            mtfVar.d1 = false;
            mtfVar.j1 = false;
        }
        if (mtfVar.p0) {
            hvfVar = mtfVar.g0;
        } else {
            hvfVar = mtfVar.h0;
        }
        if (motionEvent.getActionMasked() != 0 && motionEvent.getActionMasked() != 5) {
            if (motionEvent.getActionMasked() == 2 && mtfVar.d1) {
                int i = -1;
                int i2 = -1;
                for (int i3 = 0; i3 < motionEvent.getPointerCount(); i3++) {
                    if (mtfVar.g1 == motionEvent.getPointerId(i3)) {
                        i = i3;
                    }
                    if (mtfVar.h1 == motionEvent.getPointerId(i3)) {
                        i2 = i3;
                    }
                }
                if (i != -1 && i2 != -1) {
                    float hypot = ((float) Math.hypot(motionEvent.getX(i2) - motionEvent.getX(i), motionEvent.getY(i2) - motionEvent.getY(i))) / mtfVar.a1;
                    mtfVar.i1 = hypot;
                    if (hypot > 1.005f && !mtfVar.j1) {
                        mtfVar.a1 = (float) Math.hypot(motionEvent.getX(i2) - motionEvent.getX(i), motionEvent.getY(i2) - motionEvent.getY(i));
                        float x = (motionEvent.getX(i2) + motionEvent.getX(i)) / 2.0f;
                        mtfVar.e1 = x;
                        mtfVar.Y0 = x;
                        float y = (motionEvent.getY(i2) + motionEvent.getY(i)) / 2.0f;
                        mtfVar.f1 = y;
                        mtfVar.Z0 = y;
                        mtfVar.i1 = 1.0f;
                        mtfVar.b1 = 0.0f;
                        mtfVar.c1 = 0.0f;
                        getParent().requestDisallowInterceptTouchEvent(true);
                        mtfVar.j1 = true;
                        mtfVar.d1 = true;
                    }
                    float x2 = motionEvent.getX(i);
                    float y2 = motionEvent.getY(i);
                    float x3 = mtfVar.Y0 - ((motionEvent.getX(i2) + x2) / 2.0f);
                    float y3 = mtfVar.Z0 - ((motionEvent.getY(i2) + y2) / 2.0f);
                    float f = mtfVar.i1;
                    mtfVar.b1 = (-x3) / f;
                    mtfVar.c1 = (-y3) / f;
                    invalidate();
                } else {
                    getParent().requestDisallowInterceptTouchEvent(false);
                    mtfVar.e();
                }
            } else if (motionEvent.getActionMasked() == 1 || ((motionEvent.getActionMasked() == 6 && motionEvent.getPointerCount() >= 2 && ((mtfVar.g1 == motionEvent.getPointerId(0) && mtfVar.h1 == motionEvent.getPointerId(1)) || (mtfVar.g1 == motionEvent.getPointerId(1) && mtfVar.h1 == motionEvent.getPointerId(0)))) || motionEvent.getActionMasked() == 3)) {
                getParent().requestDisallowInterceptTouchEvent(false);
                mtfVar.e();
            }
        } else {
            if (motionEvent.getActionMasked() == 0) {
                RectF rectF = pm.P;
                rectF.set(hvfVar.getX(), hvfVar.getY(), hvfVar.getX() + hvfVar.getMeasuredWidth(), hvfVar.getY() + hvfVar.getMeasuredHeight());
                rectF.inset(((hvfVar.getMeasuredHeight() * hvfVar.a0) - hvfVar.getMeasuredHeight()) / 2.0f, ((hvfVar.getMeasuredWidth() * hvfVar.a0) - hvfVar.getMeasuredWidth()) / 2.0f);
                boolean z = rd5.t5;
                float f2 = rectF.top;
                if (!z) {
                    rectF.top = Math.max(f2, a.getCurrentActionBarHeight());
                    rectF.bottom = Math.min(rectF.bottom, hvfVar.getMeasuredHeight() - pm.M(90.0f));
                } else {
                    rectF.top = Math.max(f2, a.getCurrentActionBarHeight());
                    rectF.right = Math.min(rectF.right, hvfVar.getMeasuredWidth() - pm.M(90.0f));
                }
                boolean contains = rectF.contains(motionEvent.getX(), motionEvent.getY());
                mtfVar.k1 = contains;
                if (!contains) {
                    mtfVar.e();
                }
            }
            if (mtfVar.k1 && !mtfVar.d1 && motionEvent.getPointerCount() == 2) {
                mtfVar.a1 = (float) Math.hypot(motionEvent.getX(1) - motionEvent.getX(0), motionEvent.getY(1) - motionEvent.getY(0));
                float x4 = (motionEvent.getX(1) + motionEvent.getX(0)) / 2.0f;
                mtfVar.e1 = x4;
                mtfVar.Y0 = x4;
                float y4 = (motionEvent.getY(1) + motionEvent.getY(0)) / 2.0f;
                mtfVar.f1 = y4;
                mtfVar.Z0 = y4;
                mtfVar.i1 = 1.0f;
                mtfVar.g1 = motionEvent.getPointerId(0);
                mtfVar.h1 = motionEvent.getPointerId(1);
                mtfVar.d1 = true;
            }
        }
        mtfVar.s.invalidate();
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action == 3) {
                    this.c = false;
                }
            } else if (this.c) {
                float x5 = motionEvent.getX() - this.a;
                float y5 = motionEvent.getY() - this.b;
                long currentTimeMillis = System.currentTimeMillis();
                float f3 = (y5 * y5) + (x5 * x5);
                float f4 = mtfVar.w0;
                if (f3 < f4 * f4 && currentTimeMillis - this.d < 300 && currentTimeMillis - mtfVar.N0 > 300) {
                    mtfVar.N0 = System.currentTimeMillis();
                    if (mtfVar.F0) {
                        mtfVar.c(false);
                    } else if (mtfVar.C0) {
                        mtfVar.r(!mtfVar.A0);
                        mtfVar.t0 = mtfVar.s0;
                        if (!mtfVar.A0 && (xvfVar = mtfVar.Q0) != null && xvfVar.c0) {
                            xvfVar.f(true);
                        }
                        mtfVar.y();
                    }
                }
                this.c = false;
            }
        } else {
            this.a = motionEvent.getX();
            this.b = motionEvent.getY();
            this.c = true;
            this.d = System.currentTimeMillis();
        }
        if (!mtfVar.k1 && !this.c) {
            return false;
        }
        return true;
    }
}
