package defpackage;

import android.app.Activity;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;
public final class juc extends FrameLayout {
    public float a;
    public float b;
    public boolean c;
    public long d;
    public final ouc e;

    public juc(ouc oucVar, Activity activity) {
        super(activity);
        this.e = oucVar;
    }

    @Override
    public final boolean drawChild(android.graphics.Canvas r5, android.view.View r6, long r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.juc.drawChild(android.graphics.Canvas, android.view.View, long):boolean");
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        ouc oucVar = this.e;
        ztc ztcVar = oucVar.T0;
        if (motionEvent.getActionMasked() == 1) {
            oucVar.E.b(false, false);
            oucVar.w.a();
            bm.r(ztcVar);
            if (oucVar.p0 == 3) {
                bm.g3(ztcVar, 10000L);
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        iwc iwcVar;
        zwc zwcVar;
        ouc oucVar = this.e;
        ztc ztcVar = oucVar.T0;
        if (motionEvent.getActionMasked() == 1) {
            oucVar.E.b(false, false);
            oucVar.w.a();
            bm.r(ztcVar);
            if (oucVar.p0 == 3) {
                bm.g3(ztcVar, 10000L);
            }
        }
        if (!oucVar.h1 && !oucVar.a1 && !oucVar.g1 && motionEvent.getActionMasked() != 0) {
            oucVar.e();
            return false;
        }
        if (motionEvent.getActionMasked() == 0) {
            oucVar.h1 = false;
            oucVar.a1 = false;
            oucVar.g1 = false;
        }
        if (oucVar.m0) {
            iwcVar = oucVar.d0;
        } else {
            iwcVar = oucVar.e0;
        }
        if (motionEvent.getActionMasked() != 0 && motionEvent.getActionMasked() != 5) {
            if (motionEvent.getActionMasked() == 2 && oucVar.a1) {
                int i = -1;
                int i2 = -1;
                for (int i3 = 0; i3 < motionEvent.getPointerCount(); i3++) {
                    if (oucVar.d1 == motionEvent.getPointerId(i3)) {
                        i = i3;
                    }
                    if (oucVar.e1 == motionEvent.getPointerId(i3)) {
                        i2 = i3;
                    }
                }
                if (i != -1 && i2 != -1) {
                    float hypot = ((float) Math.hypot(motionEvent.getX(i2) - motionEvent.getX(i), motionEvent.getY(i2) - motionEvent.getY(i))) / oucVar.X0;
                    oucVar.f1 = hypot;
                    if (hypot > 1.005f && !oucVar.g1) {
                        oucVar.X0 = (float) Math.hypot(motionEvent.getX(i2) - motionEvent.getX(i), motionEvent.getY(i2) - motionEvent.getY(i));
                        float x = (motionEvent.getX(i2) + motionEvent.getX(i)) / 2.0f;
                        oucVar.b1 = x;
                        oucVar.V0 = x;
                        float y = (motionEvent.getY(i2) + motionEvent.getY(i)) / 2.0f;
                        oucVar.c1 = y;
                        oucVar.W0 = y;
                        oucVar.f1 = 1.0f;
                        oucVar.Y0 = 0.0f;
                        oucVar.Z0 = 0.0f;
                        getParent().requestDisallowInterceptTouchEvent(true);
                        oucVar.g1 = true;
                        oucVar.a1 = true;
                    }
                    float x2 = motionEvent.getX(i);
                    float y2 = motionEvent.getY(i);
                    float x3 = oucVar.V0 - ((motionEvent.getX(i2) + x2) / 2.0f);
                    float y3 = oucVar.W0 - ((motionEvent.getY(i2) + y2) / 2.0f);
                    float f = oucVar.f1;
                    oucVar.Y0 = (-x3) / f;
                    oucVar.Z0 = (-y3) / f;
                    invalidate();
                } else {
                    getParent().requestDisallowInterceptTouchEvent(false);
                    oucVar.e();
                }
            } else if (motionEvent.getActionMasked() == 1 || ((motionEvent.getActionMasked() == 6 && motionEvent.getPointerCount() >= 2 && ((oucVar.d1 == motionEvent.getPointerId(0) && oucVar.e1 == motionEvent.getPointerId(1)) || (oucVar.d1 == motionEvent.getPointerId(1) && oucVar.e1 == motionEvent.getPointerId(0)))) || motionEvent.getActionMasked() == 3)) {
                getParent().requestDisallowInterceptTouchEvent(false);
                oucVar.e();
            }
        } else {
            if (motionEvent.getActionMasked() == 0) {
                RectF rectF = bm.P;
                rectF.set(iwcVar.getX(), iwcVar.getY(), iwcVar.getX() + iwcVar.getMeasuredWidth(), iwcVar.getY() + iwcVar.getMeasuredHeight());
                rectF.inset(((iwcVar.getMeasuredHeight() * iwcVar.U) - iwcVar.getMeasuredHeight()) / 2.0f, ((iwcVar.getMeasuredWidth() * iwcVar.U) - iwcVar.getMeasuredWidth()) / 2.0f);
                boolean z = sf5.q5;
                float f2 = rectF.top;
                if (!z) {
                    rectF.top = Math.max(f2, a.getCurrentActionBarHeight());
                    rectF.bottom = Math.min(rectF.bottom, iwcVar.getMeasuredHeight() - bm.M(90.0f));
                } else {
                    rectF.top = Math.max(f2, a.getCurrentActionBarHeight());
                    rectF.right = Math.min(rectF.right, iwcVar.getMeasuredWidth() - bm.M(90.0f));
                }
                boolean contains = rectF.contains(motionEvent.getX(), motionEvent.getY());
                oucVar.h1 = contains;
                if (!contains) {
                    oucVar.e();
                }
            }
            if (oucVar.h1 && !oucVar.a1 && motionEvent.getPointerCount() == 2) {
                oucVar.X0 = (float) Math.hypot(motionEvent.getX(1) - motionEvent.getX(0), motionEvent.getY(1) - motionEvent.getY(0));
                float x4 = (motionEvent.getX(1) + motionEvent.getX(0)) / 2.0f;
                oucVar.b1 = x4;
                oucVar.V0 = x4;
                float y4 = (motionEvent.getY(1) + motionEvent.getY(0)) / 2.0f;
                oucVar.c1 = y4;
                oucVar.W0 = y4;
                oucVar.f1 = 1.0f;
                oucVar.d1 = motionEvent.getPointerId(0);
                oucVar.e1 = motionEvent.getPointerId(1);
                oucVar.a1 = true;
            }
        }
        oucVar.s.invalidate();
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
                float f4 = oucVar.t0;
                if (f3 < f4 * f4 && currentTimeMillis - this.d < 300 && currentTimeMillis - oucVar.K0 > 300) {
                    oucVar.K0 = System.currentTimeMillis();
                    if (oucVar.C0) {
                        oucVar.c(false);
                    } else if (oucVar.z0) {
                        oucVar.r(!oucVar.x0);
                        oucVar.q0 = oucVar.p0;
                        if (!oucVar.x0 && (zwcVar = oucVar.N0) != null && zwcVar.W) {
                            zwcVar.f(true);
                        }
                        oucVar.y();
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
        if (!oucVar.h1 && !this.c) {
            return false;
        }
        return true;
    }
}
