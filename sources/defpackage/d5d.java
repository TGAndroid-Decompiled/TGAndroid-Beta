package defpackage;

import android.app.Activity;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;
public final class d5d extends FrameLayout {
    public float a;
    public float b;
    public boolean c;
    public long d;
    public final i5d e;

    public d5d(i5d i5dVar, Activity activity) {
        super(activity);
        this.e = i5dVar;
    }

    @Override
    public final boolean drawChild(android.graphics.Canvas r5, android.view.View r6, long r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d5d.drawChild(android.graphics.Canvas, android.view.View, long):boolean");
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        i5d i5dVar = this.e;
        t4d t4dVar = i5dVar.W0;
        if (motionEvent.getActionMasked() == 1) {
            i5dVar.H.b(false, false);
            i5dVar.w.a();
            cm.r(t4dVar);
            if (i5dVar.s0 == 3) {
                cm.g3(t4dVar, 10000L);
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        e7d e7dVar;
        v7d v7dVar;
        i5d i5dVar = this.e;
        t4d t4dVar = i5dVar.W0;
        if (motionEvent.getActionMasked() == 1) {
            i5dVar.H.b(false, false);
            i5dVar.w.a();
            cm.r(t4dVar);
            if (i5dVar.s0 == 3) {
                cm.g3(t4dVar, 10000L);
            }
        }
        if (!i5dVar.k1 && !i5dVar.d1 && !i5dVar.j1 && motionEvent.getActionMasked() != 0) {
            i5dVar.e();
            return false;
        }
        if (motionEvent.getActionMasked() == 0) {
            i5dVar.k1 = false;
            i5dVar.d1 = false;
            i5dVar.j1 = false;
        }
        if (i5dVar.p0) {
            e7dVar = i5dVar.g0;
        } else {
            e7dVar = i5dVar.h0;
        }
        if (motionEvent.getActionMasked() != 0 && motionEvent.getActionMasked() != 5) {
            if (motionEvent.getActionMasked() == 2 && i5dVar.d1) {
                int i = -1;
                int i2 = -1;
                for (int i3 = 0; i3 < motionEvent.getPointerCount(); i3++) {
                    if (i5dVar.g1 == motionEvent.getPointerId(i3)) {
                        i = i3;
                    }
                    if (i5dVar.h1 == motionEvent.getPointerId(i3)) {
                        i2 = i3;
                    }
                }
                if (i != -1 && i2 != -1) {
                    float hypot = ((float) Math.hypot(motionEvent.getX(i2) - motionEvent.getX(i), motionEvent.getY(i2) - motionEvent.getY(i))) / i5dVar.a1;
                    i5dVar.i1 = hypot;
                    if (hypot > 1.005f && !i5dVar.j1) {
                        i5dVar.a1 = (float) Math.hypot(motionEvent.getX(i2) - motionEvent.getX(i), motionEvent.getY(i2) - motionEvent.getY(i));
                        float x = (motionEvent.getX(i2) + motionEvent.getX(i)) / 2.0f;
                        i5dVar.e1 = x;
                        i5dVar.Y0 = x;
                        float y = (motionEvent.getY(i2) + motionEvent.getY(i)) / 2.0f;
                        i5dVar.f1 = y;
                        i5dVar.Z0 = y;
                        i5dVar.i1 = 1.0f;
                        i5dVar.b1 = 0.0f;
                        i5dVar.c1 = 0.0f;
                        getParent().requestDisallowInterceptTouchEvent(true);
                        i5dVar.j1 = true;
                        i5dVar.d1 = true;
                    }
                    float x2 = motionEvent.getX(i);
                    float y2 = motionEvent.getY(i);
                    float x3 = i5dVar.Y0 - ((motionEvent.getX(i2) + x2) / 2.0f);
                    float y3 = i5dVar.Z0 - ((motionEvent.getY(i2) + y2) / 2.0f);
                    float f = i5dVar.i1;
                    i5dVar.b1 = (-x3) / f;
                    i5dVar.c1 = (-y3) / f;
                    invalidate();
                } else {
                    getParent().requestDisallowInterceptTouchEvent(false);
                    i5dVar.e();
                }
            } else if (motionEvent.getActionMasked() == 1 || ((motionEvent.getActionMasked() == 6 && motionEvent.getPointerCount() >= 2 && ((i5dVar.g1 == motionEvent.getPointerId(0) && i5dVar.h1 == motionEvent.getPointerId(1)) || (i5dVar.g1 == motionEvent.getPointerId(1) && i5dVar.h1 == motionEvent.getPointerId(0)))) || motionEvent.getActionMasked() == 3)) {
                getParent().requestDisallowInterceptTouchEvent(false);
                i5dVar.e();
            }
        } else {
            if (motionEvent.getActionMasked() == 0) {
                RectF rectF = cm.P;
                rectF.set(e7dVar.getX(), e7dVar.getY(), e7dVar.getX() + e7dVar.getMeasuredWidth(), e7dVar.getY() + e7dVar.getMeasuredHeight());
                rectF.inset(((e7dVar.getMeasuredHeight() * e7dVar.a0) - e7dVar.getMeasuredHeight()) / 2.0f, ((e7dVar.getMeasuredWidth() * e7dVar.a0) - e7dVar.getMeasuredWidth()) / 2.0f);
                boolean z = rk5.t5;
                float f2 = rectF.top;
                if (!z) {
                    rectF.top = Math.max(f2, a.getCurrentActionBarHeight());
                    rectF.bottom = Math.min(rectF.bottom, e7dVar.getMeasuredHeight() - cm.M(90.0f));
                } else {
                    rectF.top = Math.max(f2, a.getCurrentActionBarHeight());
                    rectF.right = Math.min(rectF.right, e7dVar.getMeasuredWidth() - cm.M(90.0f));
                }
                boolean contains = rectF.contains(motionEvent.getX(), motionEvent.getY());
                i5dVar.k1 = contains;
                if (!contains) {
                    i5dVar.e();
                }
            }
            if (i5dVar.k1 && !i5dVar.d1 && motionEvent.getPointerCount() == 2) {
                i5dVar.a1 = (float) Math.hypot(motionEvent.getX(1) - motionEvent.getX(0), motionEvent.getY(1) - motionEvent.getY(0));
                float x4 = (motionEvent.getX(1) + motionEvent.getX(0)) / 2.0f;
                i5dVar.e1 = x4;
                i5dVar.Y0 = x4;
                float y4 = (motionEvent.getY(1) + motionEvent.getY(0)) / 2.0f;
                i5dVar.f1 = y4;
                i5dVar.Z0 = y4;
                i5dVar.i1 = 1.0f;
                i5dVar.g1 = motionEvent.getPointerId(0);
                i5dVar.h1 = motionEvent.getPointerId(1);
                i5dVar.d1 = true;
            }
        }
        i5dVar.s.invalidate();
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
                float f4 = i5dVar.w0;
                if (f3 < f4 * f4 && currentTimeMillis - this.d < 300 && currentTimeMillis - i5dVar.N0 > 300) {
                    i5dVar.N0 = System.currentTimeMillis();
                    if (i5dVar.F0) {
                        i5dVar.c(false);
                    } else if (i5dVar.C0) {
                        i5dVar.r(!i5dVar.A0);
                        i5dVar.t0 = i5dVar.s0;
                        if (!i5dVar.A0 && (v7dVar = i5dVar.Q0) != null && v7dVar.c0) {
                            v7dVar.f(true);
                        }
                        i5dVar.y();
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
        if (!i5dVar.k1 && !this.c) {
            return false;
        }
        return true;
    }
}
