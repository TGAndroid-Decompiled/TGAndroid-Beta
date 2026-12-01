package defpackage;

import android.app.Activity;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;
public final class kpc extends FrameLayout {
    public float a;
    public float b;
    public boolean c;
    public long d;
    public final ppc e;

    public kpc(ppc ppcVar, Activity activity) {
        super(activity);
        this.e = ppcVar;
    }

    @Override
    public final boolean drawChild(android.graphics.Canvas r5, android.view.View r6, long r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kpc.drawChild(android.graphics.Canvas, android.view.View, long):boolean");
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        ppc ppcVar = this.e;
        zoc zocVar = ppcVar.T0;
        if (motionEvent.getActionMasked() == 1) {
            ppcVar.E.b(false, false);
            ppcVar.w.a();
            gl.r(zocVar);
            if (ppcVar.p0 == 3) {
                gl.e3(zocVar, 10000L);
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        krc krcVar;
        asc ascVar;
        ppc ppcVar = this.e;
        zoc zocVar = ppcVar.T0;
        if (motionEvent.getActionMasked() == 1) {
            ppcVar.E.b(false, false);
            ppcVar.w.a();
            gl.r(zocVar);
            if (ppcVar.p0 == 3) {
                gl.e3(zocVar, 10000L);
            }
        }
        if (!ppcVar.h1 && !ppcVar.a1 && !ppcVar.g1 && motionEvent.getActionMasked() != 0) {
            ppcVar.e();
            return false;
        }
        if (motionEvent.getActionMasked() == 0) {
            ppcVar.h1 = false;
            ppcVar.a1 = false;
            ppcVar.g1 = false;
        }
        if (ppcVar.m0) {
            krcVar = ppcVar.d0;
        } else {
            krcVar = ppcVar.e0;
        }
        if (motionEvent.getActionMasked() != 0 && motionEvent.getActionMasked() != 5) {
            if (motionEvent.getActionMasked() == 2 && ppcVar.a1) {
                int i = -1;
                int i2 = -1;
                for (int i3 = 0; i3 < motionEvent.getPointerCount(); i3++) {
                    if (ppcVar.d1 == motionEvent.getPointerId(i3)) {
                        i = i3;
                    }
                    if (ppcVar.e1 == motionEvent.getPointerId(i3)) {
                        i2 = i3;
                    }
                }
                if (i != -1 && i2 != -1) {
                    float hypot = ((float) Math.hypot(motionEvent.getX(i2) - motionEvent.getX(i), motionEvent.getY(i2) - motionEvent.getY(i))) / ppcVar.X0;
                    ppcVar.f1 = hypot;
                    if (hypot > 1.005f && !ppcVar.g1) {
                        ppcVar.X0 = (float) Math.hypot(motionEvent.getX(i2) - motionEvent.getX(i), motionEvent.getY(i2) - motionEvent.getY(i));
                        float x = (motionEvent.getX(i2) + motionEvent.getX(i)) / 2.0f;
                        ppcVar.b1 = x;
                        ppcVar.V0 = x;
                        float y = (motionEvent.getY(i2) + motionEvent.getY(i)) / 2.0f;
                        ppcVar.c1 = y;
                        ppcVar.W0 = y;
                        ppcVar.f1 = 1.0f;
                        ppcVar.Y0 = 0.0f;
                        ppcVar.Z0 = 0.0f;
                        getParent().requestDisallowInterceptTouchEvent(true);
                        ppcVar.g1 = true;
                        ppcVar.a1 = true;
                    }
                    float x2 = motionEvent.getX(i);
                    float y2 = motionEvent.getY(i);
                    float x3 = ppcVar.V0 - ((motionEvent.getX(i2) + x2) / 2.0f);
                    float y3 = ppcVar.W0 - ((motionEvent.getY(i2) + y2) / 2.0f);
                    float f = ppcVar.f1;
                    ppcVar.Y0 = (-x3) / f;
                    ppcVar.Z0 = (-y3) / f;
                    invalidate();
                } else {
                    getParent().requestDisallowInterceptTouchEvent(false);
                    ppcVar.e();
                }
            } else if (motionEvent.getActionMasked() == 1 || ((motionEvent.getActionMasked() == 6 && motionEvent.getPointerCount() >= 2 && ((ppcVar.d1 == motionEvent.getPointerId(0) && ppcVar.e1 == motionEvent.getPointerId(1)) || (ppcVar.d1 == motionEvent.getPointerId(1) && ppcVar.e1 == motionEvent.getPointerId(0)))) || motionEvent.getActionMasked() == 3)) {
                getParent().requestDisallowInterceptTouchEvent(false);
                ppcVar.e();
            }
        } else {
            if (motionEvent.getActionMasked() == 0) {
                RectF rectF = gl.P;
                rectF.set(krcVar.getX(), krcVar.getY(), krcVar.getX() + krcVar.getMeasuredWidth(), krcVar.getY() + krcVar.getMeasuredHeight());
                rectF.inset(((krcVar.getMeasuredHeight() * krcVar.U) - krcVar.getMeasuredHeight()) / 2.0f, ((krcVar.getMeasuredWidth() * krcVar.U) - krcVar.getMeasuredWidth()) / 2.0f);
                boolean z = jc5.q5;
                float f2 = rectF.top;
                if (!z) {
                    rectF.top = Math.max(f2, a.getCurrentActionBarHeight());
                    rectF.bottom = Math.min(rectF.bottom, krcVar.getMeasuredHeight() - gl.M(90.0f));
                } else {
                    rectF.top = Math.max(f2, a.getCurrentActionBarHeight());
                    rectF.right = Math.min(rectF.right, krcVar.getMeasuredWidth() - gl.M(90.0f));
                }
                boolean contains = rectF.contains(motionEvent.getX(), motionEvent.getY());
                ppcVar.h1 = contains;
                if (!contains) {
                    ppcVar.e();
                }
            }
            if (ppcVar.h1 && !ppcVar.a1 && motionEvent.getPointerCount() == 2) {
                ppcVar.X0 = (float) Math.hypot(motionEvent.getX(1) - motionEvent.getX(0), motionEvent.getY(1) - motionEvent.getY(0));
                float x4 = (motionEvent.getX(1) + motionEvent.getX(0)) / 2.0f;
                ppcVar.b1 = x4;
                ppcVar.V0 = x4;
                float y4 = (motionEvent.getY(1) + motionEvent.getY(0)) / 2.0f;
                ppcVar.c1 = y4;
                ppcVar.W0 = y4;
                ppcVar.f1 = 1.0f;
                ppcVar.d1 = motionEvent.getPointerId(0);
                ppcVar.e1 = motionEvent.getPointerId(1);
                ppcVar.a1 = true;
            }
        }
        ppcVar.s.invalidate();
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
                float f4 = ppcVar.t0;
                if (f3 < f4 * f4 && currentTimeMillis - this.d < 300 && currentTimeMillis - ppcVar.K0 > 300) {
                    ppcVar.K0 = System.currentTimeMillis();
                    if (ppcVar.C0) {
                        ppcVar.c(false);
                    } else if (ppcVar.z0) {
                        ppcVar.r(!ppcVar.x0);
                        ppcVar.q0 = ppcVar.p0;
                        if (!ppcVar.x0 && (ascVar = ppcVar.N0) != null && ascVar.W) {
                            ascVar.f(true);
                        }
                        ppcVar.y();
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
        if (!ppcVar.h1 && !this.c) {
            return false;
        }
        return true;
    }
}
