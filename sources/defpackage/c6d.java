package defpackage;

import android.app.Activity;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;
public final class c6d extends FrameLayout {
    public float a;
    public float b;
    public boolean c;
    public long d;
    public final h6d e;

    public c6d(h6d h6dVar, Activity activity) {
        super(activity);
        this.e = h6dVar;
    }

    @Override
    public final boolean drawChild(android.graphics.Canvas r5, android.view.View r6, long r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c6d.drawChild(android.graphics.Canvas, android.view.View, long):boolean");
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        h6d h6dVar = this.e;
        r5d r5dVar = h6dVar.W0;
        if (motionEvent.getActionMasked() == 1) {
            h6dVar.H.b(false, false);
            h6dVar.w.a();
            cn.r(r5dVar);
            if (h6dVar.s0 == 3) {
                cn.h3(r5dVar, 10000L);
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        f8d f8dVar;
        v8d v8dVar;
        h6d h6dVar = this.e;
        r5d r5dVar = h6dVar.W0;
        if (motionEvent.getActionMasked() == 1) {
            h6dVar.H.b(false, false);
            h6dVar.w.a();
            cn.r(r5dVar);
            if (h6dVar.s0 == 3) {
                cn.h3(r5dVar, 10000L);
            }
        }
        if (!h6dVar.k1 && !h6dVar.d1 && !h6dVar.j1 && motionEvent.getActionMasked() != 0) {
            h6dVar.e();
            return false;
        }
        if (motionEvent.getActionMasked() == 0) {
            h6dVar.k1 = false;
            h6dVar.d1 = false;
            h6dVar.j1 = false;
        }
        if (h6dVar.p0) {
            f8dVar = h6dVar.g0;
        } else {
            f8dVar = h6dVar.h0;
        }
        if (motionEvent.getActionMasked() != 0 && motionEvent.getActionMasked() != 5) {
            if (motionEvent.getActionMasked() == 2 && h6dVar.d1) {
                int i = -1;
                int i2 = -1;
                for (int i3 = 0; i3 < motionEvent.getPointerCount(); i3++) {
                    if (h6dVar.g1 == motionEvent.getPointerId(i3)) {
                        i = i3;
                    }
                    if (h6dVar.h1 == motionEvent.getPointerId(i3)) {
                        i2 = i3;
                    }
                }
                if (i != -1 && i2 != -1) {
                    float hypot = ((float) Math.hypot(motionEvent.getX(i2) - motionEvent.getX(i), motionEvent.getY(i2) - motionEvent.getY(i))) / h6dVar.a1;
                    h6dVar.i1 = hypot;
                    if (hypot > 1.005f && !h6dVar.j1) {
                        h6dVar.a1 = (float) Math.hypot(motionEvent.getX(i2) - motionEvent.getX(i), motionEvent.getY(i2) - motionEvent.getY(i));
                        float x = (motionEvent.getX(i2) + motionEvent.getX(i)) / 2.0f;
                        h6dVar.e1 = x;
                        h6dVar.Y0 = x;
                        float y = (motionEvent.getY(i2) + motionEvent.getY(i)) / 2.0f;
                        h6dVar.f1 = y;
                        h6dVar.Z0 = y;
                        h6dVar.i1 = 1.0f;
                        h6dVar.b1 = 0.0f;
                        h6dVar.c1 = 0.0f;
                        getParent().requestDisallowInterceptTouchEvent(true);
                        h6dVar.j1 = true;
                        h6dVar.d1 = true;
                    }
                    float x2 = motionEvent.getX(i);
                    float y2 = motionEvent.getY(i);
                    float x3 = h6dVar.Y0 - ((motionEvent.getX(i2) + x2) / 2.0f);
                    float y3 = h6dVar.Z0 - ((motionEvent.getY(i2) + y2) / 2.0f);
                    float f = h6dVar.i1;
                    h6dVar.b1 = (-x3) / f;
                    h6dVar.c1 = (-y3) / f;
                    invalidate();
                } else {
                    getParent().requestDisallowInterceptTouchEvent(false);
                    h6dVar.e();
                }
            } else if (motionEvent.getActionMasked() == 1 || ((motionEvent.getActionMasked() == 6 && motionEvent.getPointerCount() >= 2 && ((h6dVar.g1 == motionEvent.getPointerId(0) && h6dVar.h1 == motionEvent.getPointerId(1)) || (h6dVar.g1 == motionEvent.getPointerId(1) && h6dVar.h1 == motionEvent.getPointerId(0)))) || motionEvent.getActionMasked() == 3)) {
                getParent().requestDisallowInterceptTouchEvent(false);
                h6dVar.e();
            }
        } else {
            if (motionEvent.getActionMasked() == 0) {
                RectF rectF = cn.P;
                rectF.set(f8dVar.getX(), f8dVar.getY(), f8dVar.getX() + f8dVar.getMeasuredWidth(), f8dVar.getY() + f8dVar.getMeasuredHeight());
                rectF.inset(((f8dVar.getMeasuredHeight() * f8dVar.a0) - f8dVar.getMeasuredHeight()) / 2.0f, ((f8dVar.getMeasuredWidth() * f8dVar.a0) - f8dVar.getMeasuredWidth()) / 2.0f);
                boolean z = ul5.t5;
                float f2 = rectF.top;
                if (!z) {
                    rectF.top = Math.max(f2, a.getCurrentActionBarHeight());
                    rectF.bottom = Math.min(rectF.bottom, f8dVar.getMeasuredHeight() - cn.M(90.0f));
                } else {
                    rectF.top = Math.max(f2, a.getCurrentActionBarHeight());
                    rectF.right = Math.min(rectF.right, f8dVar.getMeasuredWidth() - cn.M(90.0f));
                }
                boolean contains = rectF.contains(motionEvent.getX(), motionEvent.getY());
                h6dVar.k1 = contains;
                if (!contains) {
                    h6dVar.e();
                }
            }
            if (h6dVar.k1 && !h6dVar.d1 && motionEvent.getPointerCount() == 2) {
                h6dVar.a1 = (float) Math.hypot(motionEvent.getX(1) - motionEvent.getX(0), motionEvent.getY(1) - motionEvent.getY(0));
                float x4 = (motionEvent.getX(1) + motionEvent.getX(0)) / 2.0f;
                h6dVar.e1 = x4;
                h6dVar.Y0 = x4;
                float y4 = (motionEvent.getY(1) + motionEvent.getY(0)) / 2.0f;
                h6dVar.f1 = y4;
                h6dVar.Z0 = y4;
                h6dVar.i1 = 1.0f;
                h6dVar.g1 = motionEvent.getPointerId(0);
                h6dVar.h1 = motionEvent.getPointerId(1);
                h6dVar.d1 = true;
            }
        }
        h6dVar.s.invalidate();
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
                float f4 = h6dVar.w0;
                if (f3 < f4 * f4 && currentTimeMillis - this.d < 300 && currentTimeMillis - h6dVar.N0 > 300) {
                    h6dVar.N0 = System.currentTimeMillis();
                    if (h6dVar.F0) {
                        h6dVar.c(false);
                    } else if (h6dVar.C0) {
                        h6dVar.r(!h6dVar.A0);
                        h6dVar.t0 = h6dVar.s0;
                        if (!h6dVar.A0 && (v8dVar = h6dVar.Q0) != null && v8dVar.c0) {
                            v8dVar.f(true);
                        }
                        h6dVar.y();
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
        if (!h6dVar.k1 && !this.c) {
            return false;
        }
        return true;
    }
}
