package defpackage;

import android.app.Activity;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;
public final class kqc extends FrameLayout {
    public float a;
    public float b;
    public boolean c;
    public long d;
    public final pqc e;

    public kqc(pqc pqcVar, Activity activity) {
        super(activity);
        this.e = pqcVar;
    }

    @Override
    public final boolean drawChild(android.graphics.Canvas r5, android.view.View r6, long r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kqc.drawChild(android.graphics.Canvas, android.view.View, long):boolean");
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        pqc pqcVar = this.e;
        zpc zpcVar = pqcVar.T0;
        if (motionEvent.getActionMasked() == 1) {
            pqcVar.E.b(false, false);
            pqcVar.w.a();
            ol.r(zpcVar);
            if (pqcVar.p0 == 3) {
                ol.e3(zpcVar, 10000L);
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        jsc jscVar;
        zsc zscVar;
        pqc pqcVar = this.e;
        zpc zpcVar = pqcVar.T0;
        if (motionEvent.getActionMasked() == 1) {
            pqcVar.E.b(false, false);
            pqcVar.w.a();
            ol.r(zpcVar);
            if (pqcVar.p0 == 3) {
                ol.e3(zpcVar, 10000L);
            }
        }
        if (!pqcVar.h1 && !pqcVar.a1 && !pqcVar.g1 && motionEvent.getActionMasked() != 0) {
            pqcVar.e();
            return false;
        }
        if (motionEvent.getActionMasked() == 0) {
            pqcVar.h1 = false;
            pqcVar.a1 = false;
            pqcVar.g1 = false;
        }
        if (pqcVar.m0) {
            jscVar = pqcVar.d0;
        } else {
            jscVar = pqcVar.e0;
        }
        if (motionEvent.getActionMasked() != 0 && motionEvent.getActionMasked() != 5) {
            if (motionEvent.getActionMasked() == 2 && pqcVar.a1) {
                int i = -1;
                int i2 = -1;
                for (int i3 = 0; i3 < motionEvent.getPointerCount(); i3++) {
                    if (pqcVar.d1 == motionEvent.getPointerId(i3)) {
                        i = i3;
                    }
                    if (pqcVar.e1 == motionEvent.getPointerId(i3)) {
                        i2 = i3;
                    }
                }
                if (i != -1 && i2 != -1) {
                    float hypot = ((float) Math.hypot(motionEvent.getX(i2) - motionEvent.getX(i), motionEvent.getY(i2) - motionEvent.getY(i))) / pqcVar.X0;
                    pqcVar.f1 = hypot;
                    if (hypot > 1.005f && !pqcVar.g1) {
                        pqcVar.X0 = (float) Math.hypot(motionEvent.getX(i2) - motionEvent.getX(i), motionEvent.getY(i2) - motionEvent.getY(i));
                        float x = (motionEvent.getX(i2) + motionEvent.getX(i)) / 2.0f;
                        pqcVar.b1 = x;
                        pqcVar.V0 = x;
                        float y = (motionEvent.getY(i2) + motionEvent.getY(i)) / 2.0f;
                        pqcVar.c1 = y;
                        pqcVar.W0 = y;
                        pqcVar.f1 = 1.0f;
                        pqcVar.Y0 = 0.0f;
                        pqcVar.Z0 = 0.0f;
                        getParent().requestDisallowInterceptTouchEvent(true);
                        pqcVar.g1 = true;
                        pqcVar.a1 = true;
                    }
                    float x2 = motionEvent.getX(i);
                    float y2 = motionEvent.getY(i);
                    float x3 = pqcVar.V0 - ((motionEvent.getX(i2) + x2) / 2.0f);
                    float y3 = pqcVar.W0 - ((motionEvent.getY(i2) + y2) / 2.0f);
                    float f = pqcVar.f1;
                    pqcVar.Y0 = (-x3) / f;
                    pqcVar.Z0 = (-y3) / f;
                    invalidate();
                } else {
                    getParent().requestDisallowInterceptTouchEvent(false);
                    pqcVar.e();
                }
            } else if (motionEvent.getActionMasked() == 1 || ((motionEvent.getActionMasked() == 6 && motionEvent.getPointerCount() >= 2 && ((pqcVar.d1 == motionEvent.getPointerId(0) && pqcVar.e1 == motionEvent.getPointerId(1)) || (pqcVar.d1 == motionEvent.getPointerId(1) && pqcVar.e1 == motionEvent.getPointerId(0)))) || motionEvent.getActionMasked() == 3)) {
                getParent().requestDisallowInterceptTouchEvent(false);
                pqcVar.e();
            }
        } else {
            if (motionEvent.getActionMasked() == 0) {
                RectF rectF = ol.P;
                rectF.set(jscVar.getX(), jscVar.getY(), jscVar.getX() + jscVar.getMeasuredWidth(), jscVar.getY() + jscVar.getMeasuredHeight());
                rectF.inset(((jscVar.getMeasuredHeight() * jscVar.U) - jscVar.getMeasuredHeight()) / 2.0f, ((jscVar.getMeasuredWidth() * jscVar.U) - jscVar.getMeasuredWidth()) / 2.0f);
                boolean z = dd5.q5;
                float f2 = rectF.top;
                if (!z) {
                    rectF.top = Math.max(f2, a.getCurrentActionBarHeight());
                    rectF.bottom = Math.min(rectF.bottom, jscVar.getMeasuredHeight() - ol.M(90.0f));
                } else {
                    rectF.top = Math.max(f2, a.getCurrentActionBarHeight());
                    rectF.right = Math.min(rectF.right, jscVar.getMeasuredWidth() - ol.M(90.0f));
                }
                boolean contains = rectF.contains(motionEvent.getX(), motionEvent.getY());
                pqcVar.h1 = contains;
                if (!contains) {
                    pqcVar.e();
                }
            }
            if (pqcVar.h1 && !pqcVar.a1 && motionEvent.getPointerCount() == 2) {
                pqcVar.X0 = (float) Math.hypot(motionEvent.getX(1) - motionEvent.getX(0), motionEvent.getY(1) - motionEvent.getY(0));
                float x4 = (motionEvent.getX(1) + motionEvent.getX(0)) / 2.0f;
                pqcVar.b1 = x4;
                pqcVar.V0 = x4;
                float y4 = (motionEvent.getY(1) + motionEvent.getY(0)) / 2.0f;
                pqcVar.c1 = y4;
                pqcVar.W0 = y4;
                pqcVar.f1 = 1.0f;
                pqcVar.d1 = motionEvent.getPointerId(0);
                pqcVar.e1 = motionEvent.getPointerId(1);
                pqcVar.a1 = true;
            }
        }
        pqcVar.s.invalidate();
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
                float f4 = pqcVar.t0;
                if (f3 < f4 * f4 && currentTimeMillis - this.d < 300 && currentTimeMillis - pqcVar.K0 > 300) {
                    pqcVar.K0 = System.currentTimeMillis();
                    if (pqcVar.C0) {
                        pqcVar.c(false);
                    } else if (pqcVar.z0) {
                        pqcVar.r(!pqcVar.x0);
                        pqcVar.q0 = pqcVar.p0;
                        if (!pqcVar.x0 && (zscVar = pqcVar.N0) != null && zscVar.W) {
                            zscVar.f(true);
                        }
                        pqcVar.y();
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
        if (!pqcVar.h1 && !this.c) {
            return false;
        }
        return true;
    }
}
