package defpackage;

import android.app.Activity;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;
public final class knc extends FrameLayout {
    public float a;
    public float b;
    public boolean c;
    public long d;
    public final pnc e;

    public knc(pnc pncVar, Activity activity) {
        super(activity);
        this.e = pncVar;
    }

    @Override
    public final boolean drawChild(android.graphics.Canvas r5, android.view.View r6, long r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.knc.drawChild(android.graphics.Canvas, android.view.View, long):boolean");
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        pnc pncVar = this.e;
        anc ancVar = pncVar.T0;
        if (motionEvent.getActionMasked() == 1) {
            pncVar.E.b(false, false);
            pncVar.w.a();
            hm.r(ancVar);
            if (pncVar.p0 == 3) {
                hm.d3(ancVar, 10000L);
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        kpc kpcVar;
        aqc aqcVar;
        pnc pncVar = this.e;
        anc ancVar = pncVar.T0;
        if (motionEvent.getActionMasked() == 1) {
            pncVar.E.b(false, false);
            pncVar.w.a();
            hm.r(ancVar);
            if (pncVar.p0 == 3) {
                hm.d3(ancVar, 10000L);
            }
        }
        if (!pncVar.h1 && !pncVar.a1 && !pncVar.g1 && motionEvent.getActionMasked() != 0) {
            pncVar.e();
            return false;
        }
        if (motionEvent.getActionMasked() == 0) {
            pncVar.h1 = false;
            pncVar.a1 = false;
            pncVar.g1 = false;
        }
        if (pncVar.m0) {
            kpcVar = pncVar.d0;
        } else {
            kpcVar = pncVar.e0;
        }
        if (motionEvent.getActionMasked() != 0 && motionEvent.getActionMasked() != 5) {
            if (motionEvent.getActionMasked() == 2 && pncVar.a1) {
                int i = -1;
                int i2 = -1;
                for (int i3 = 0; i3 < motionEvent.getPointerCount(); i3++) {
                    if (pncVar.d1 == motionEvent.getPointerId(i3)) {
                        i = i3;
                    }
                    if (pncVar.e1 == motionEvent.getPointerId(i3)) {
                        i2 = i3;
                    }
                }
                if (i != -1 && i2 != -1) {
                    float hypot = ((float) Math.hypot(motionEvent.getX(i2) - motionEvent.getX(i), motionEvent.getY(i2) - motionEvent.getY(i))) / pncVar.X0;
                    pncVar.f1 = hypot;
                    if (hypot > 1.005f && !pncVar.g1) {
                        pncVar.X0 = (float) Math.hypot(motionEvent.getX(i2) - motionEvent.getX(i), motionEvent.getY(i2) - motionEvent.getY(i));
                        float x = (motionEvent.getX(i2) + motionEvent.getX(i)) / 2.0f;
                        pncVar.b1 = x;
                        pncVar.V0 = x;
                        float y = (motionEvent.getY(i2) + motionEvent.getY(i)) / 2.0f;
                        pncVar.c1 = y;
                        pncVar.W0 = y;
                        pncVar.f1 = 1.0f;
                        pncVar.Y0 = 0.0f;
                        pncVar.Z0 = 0.0f;
                        getParent().requestDisallowInterceptTouchEvent(true);
                        pncVar.g1 = true;
                        pncVar.a1 = true;
                    }
                    float x2 = motionEvent.getX(i);
                    float y2 = motionEvent.getY(i);
                    float x3 = pncVar.V0 - ((motionEvent.getX(i2) + x2) / 2.0f);
                    float y3 = pncVar.W0 - ((motionEvent.getY(i2) + y2) / 2.0f);
                    float f = pncVar.f1;
                    pncVar.Y0 = (-x3) / f;
                    pncVar.Z0 = (-y3) / f;
                    invalidate();
                } else {
                    getParent().requestDisallowInterceptTouchEvent(false);
                    pncVar.e();
                }
            } else if (motionEvent.getActionMasked() == 1 || ((motionEvent.getActionMasked() == 6 && motionEvent.getPointerCount() >= 2 && ((pncVar.d1 == motionEvent.getPointerId(0) && pncVar.e1 == motionEvent.getPointerId(1)) || (pncVar.d1 == motionEvent.getPointerId(1) && pncVar.e1 == motionEvent.getPointerId(0)))) || motionEvent.getActionMasked() == 3)) {
                getParent().requestDisallowInterceptTouchEvent(false);
                pncVar.e();
            }
        } else {
            if (motionEvent.getActionMasked() == 0) {
                RectF rectF = hm.P;
                rectF.set(kpcVar.getX(), kpcVar.getY(), kpcVar.getX() + kpcVar.getMeasuredWidth(), kpcVar.getY() + kpcVar.getMeasuredHeight());
                rectF.inset(((kpcVar.getMeasuredHeight() * kpcVar.U) - kpcVar.getMeasuredHeight()) / 2.0f, ((kpcVar.getMeasuredWidth() * kpcVar.U) - kpcVar.getMeasuredWidth()) / 2.0f);
                boolean z = db5.u5;
                float f2 = rectF.top;
                if (!z) {
                    rectF.top = Math.max(f2, a.getCurrentActionBarHeight());
                    rectF.bottom = Math.min(rectF.bottom, kpcVar.getMeasuredHeight() - hm.L(90.0f));
                } else {
                    rectF.top = Math.max(f2, a.getCurrentActionBarHeight());
                    rectF.right = Math.min(rectF.right, kpcVar.getMeasuredWidth() - hm.L(90.0f));
                }
                boolean contains = rectF.contains(motionEvent.getX(), motionEvent.getY());
                pncVar.h1 = contains;
                if (!contains) {
                    pncVar.e();
                }
            }
            if (pncVar.h1 && !pncVar.a1 && motionEvent.getPointerCount() == 2) {
                pncVar.X0 = (float) Math.hypot(motionEvent.getX(1) - motionEvent.getX(0), motionEvent.getY(1) - motionEvent.getY(0));
                float x4 = (motionEvent.getX(1) + motionEvent.getX(0)) / 2.0f;
                pncVar.b1 = x4;
                pncVar.V0 = x4;
                float y4 = (motionEvent.getY(1) + motionEvent.getY(0)) / 2.0f;
                pncVar.c1 = y4;
                pncVar.W0 = y4;
                pncVar.f1 = 1.0f;
                pncVar.d1 = motionEvent.getPointerId(0);
                pncVar.e1 = motionEvent.getPointerId(1);
                pncVar.a1 = true;
            }
        }
        pncVar.s.invalidate();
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
                float f4 = pncVar.t0;
                if (f3 < f4 * f4 && currentTimeMillis - this.d < 300 && currentTimeMillis - pncVar.K0 > 300) {
                    pncVar.K0 = System.currentTimeMillis();
                    if (pncVar.C0) {
                        pncVar.c(false);
                    } else if (pncVar.z0) {
                        pncVar.r(!pncVar.x0);
                        pncVar.q0 = pncVar.p0;
                        if (!pncVar.x0 && (aqcVar = pncVar.N0) != null && aqcVar.W) {
                            aqcVar.f(true);
                        }
                        pncVar.y();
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
        if (!pncVar.h1 && !this.c) {
            return false;
        }
        return true;
    }
}
