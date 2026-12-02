package defpackage;

import android.app.Activity;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;
public final class lqc extends FrameLayout {
    public float a;
    public float b;
    public boolean c;
    public long d;
    public final qqc e;

    public lqc(qqc qqcVar, Activity activity) {
        super(activity);
        this.e = qqcVar;
    }

    @Override
    public final boolean drawChild(android.graphics.Canvas r5, android.view.View r6, long r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lqc.drawChild(android.graphics.Canvas, android.view.View, long):boolean");
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        qqc qqcVar = this.e;
        aqc aqcVar = qqcVar.T0;
        if (motionEvent.getActionMasked() == 1) {
            qqcVar.E.b(false, false);
            qqcVar.w.a();
            ol.r(aqcVar);
            if (qqcVar.p0 == 3) {
                ol.e3(aqcVar, 10000L);
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ksc kscVar;
        atc atcVar;
        qqc qqcVar = this.e;
        aqc aqcVar = qqcVar.T0;
        if (motionEvent.getActionMasked() == 1) {
            qqcVar.E.b(false, false);
            qqcVar.w.a();
            ol.r(aqcVar);
            if (qqcVar.p0 == 3) {
                ol.e3(aqcVar, 10000L);
            }
        }
        if (!qqcVar.h1 && !qqcVar.a1 && !qqcVar.g1 && motionEvent.getActionMasked() != 0) {
            qqcVar.e();
            return false;
        }
        if (motionEvent.getActionMasked() == 0) {
            qqcVar.h1 = false;
            qqcVar.a1 = false;
            qqcVar.g1 = false;
        }
        if (qqcVar.m0) {
            kscVar = qqcVar.d0;
        } else {
            kscVar = qqcVar.e0;
        }
        if (motionEvent.getActionMasked() != 0 && motionEvent.getActionMasked() != 5) {
            if (motionEvent.getActionMasked() == 2 && qqcVar.a1) {
                int i = -1;
                int i2 = -1;
                for (int i3 = 0; i3 < motionEvent.getPointerCount(); i3++) {
                    if (qqcVar.d1 == motionEvent.getPointerId(i3)) {
                        i = i3;
                    }
                    if (qqcVar.e1 == motionEvent.getPointerId(i3)) {
                        i2 = i3;
                    }
                }
                if (i != -1 && i2 != -1) {
                    float hypot = ((float) Math.hypot(motionEvent.getX(i2) - motionEvent.getX(i), motionEvent.getY(i2) - motionEvent.getY(i))) / qqcVar.X0;
                    qqcVar.f1 = hypot;
                    if (hypot > 1.005f && !qqcVar.g1) {
                        qqcVar.X0 = (float) Math.hypot(motionEvent.getX(i2) - motionEvent.getX(i), motionEvent.getY(i2) - motionEvent.getY(i));
                        float x = (motionEvent.getX(i2) + motionEvent.getX(i)) / 2.0f;
                        qqcVar.b1 = x;
                        qqcVar.V0 = x;
                        float y = (motionEvent.getY(i2) + motionEvent.getY(i)) / 2.0f;
                        qqcVar.c1 = y;
                        qqcVar.W0 = y;
                        qqcVar.f1 = 1.0f;
                        qqcVar.Y0 = 0.0f;
                        qqcVar.Z0 = 0.0f;
                        getParent().requestDisallowInterceptTouchEvent(true);
                        qqcVar.g1 = true;
                        qqcVar.a1 = true;
                    }
                    float x2 = motionEvent.getX(i);
                    float y2 = motionEvent.getY(i);
                    float x3 = qqcVar.V0 - ((motionEvent.getX(i2) + x2) / 2.0f);
                    float y3 = qqcVar.W0 - ((motionEvent.getY(i2) + y2) / 2.0f);
                    float f = qqcVar.f1;
                    qqcVar.Y0 = (-x3) / f;
                    qqcVar.Z0 = (-y3) / f;
                    invalidate();
                } else {
                    getParent().requestDisallowInterceptTouchEvent(false);
                    qqcVar.e();
                }
            } else if (motionEvent.getActionMasked() == 1 || ((motionEvent.getActionMasked() == 6 && motionEvent.getPointerCount() >= 2 && ((qqcVar.d1 == motionEvent.getPointerId(0) && qqcVar.e1 == motionEvent.getPointerId(1)) || (qqcVar.d1 == motionEvent.getPointerId(1) && qqcVar.e1 == motionEvent.getPointerId(0)))) || motionEvent.getActionMasked() == 3)) {
                getParent().requestDisallowInterceptTouchEvent(false);
                qqcVar.e();
            }
        } else {
            if (motionEvent.getActionMasked() == 0) {
                RectF rectF = ol.P;
                rectF.set(kscVar.getX(), kscVar.getY(), kscVar.getX() + kscVar.getMeasuredWidth(), kscVar.getY() + kscVar.getMeasuredHeight());
                rectF.inset(((kscVar.getMeasuredHeight() * kscVar.U) - kscVar.getMeasuredHeight()) / 2.0f, ((kscVar.getMeasuredWidth() * kscVar.U) - kscVar.getMeasuredWidth()) / 2.0f);
                boolean z = ed5.q5;
                float f2 = rectF.top;
                if (!z) {
                    rectF.top = Math.max(f2, a.getCurrentActionBarHeight());
                    rectF.bottom = Math.min(rectF.bottom, kscVar.getMeasuredHeight() - ol.M(90.0f));
                } else {
                    rectF.top = Math.max(f2, a.getCurrentActionBarHeight());
                    rectF.right = Math.min(rectF.right, kscVar.getMeasuredWidth() - ol.M(90.0f));
                }
                boolean contains = rectF.contains(motionEvent.getX(), motionEvent.getY());
                qqcVar.h1 = contains;
                if (!contains) {
                    qqcVar.e();
                }
            }
            if (qqcVar.h1 && !qqcVar.a1 && motionEvent.getPointerCount() == 2) {
                qqcVar.X0 = (float) Math.hypot(motionEvent.getX(1) - motionEvent.getX(0), motionEvent.getY(1) - motionEvent.getY(0));
                float x4 = (motionEvent.getX(1) + motionEvent.getX(0)) / 2.0f;
                qqcVar.b1 = x4;
                qqcVar.V0 = x4;
                float y4 = (motionEvent.getY(1) + motionEvent.getY(0)) / 2.0f;
                qqcVar.c1 = y4;
                qqcVar.W0 = y4;
                qqcVar.f1 = 1.0f;
                qqcVar.d1 = motionEvent.getPointerId(0);
                qqcVar.e1 = motionEvent.getPointerId(1);
                qqcVar.a1 = true;
            }
        }
        qqcVar.s.invalidate();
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
                float f4 = qqcVar.t0;
                if (f3 < f4 * f4 && currentTimeMillis - this.d < 300 && currentTimeMillis - qqcVar.K0 > 300) {
                    qqcVar.K0 = System.currentTimeMillis();
                    if (qqcVar.C0) {
                        qqcVar.c(false);
                    } else if (qqcVar.z0) {
                        qqcVar.r(!qqcVar.x0);
                        qqcVar.q0 = qqcVar.p0;
                        if (!qqcVar.x0 && (atcVar = qqcVar.N0) != null && atcVar.W) {
                            atcVar.f(true);
                        }
                        qqcVar.y();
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
        if (!qqcVar.h1 && !this.c) {
            return false;
        }
        return true;
    }
}
