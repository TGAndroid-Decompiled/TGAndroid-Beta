package defpackage;

import android.app.Activity;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;
public final class qsc extends FrameLayout {
    public float a;
    public float b;
    public boolean c;
    public long d;
    public final vsc e;

    public qsc(vsc vscVar, Activity activity) {
        super(activity);
        this.e = vscVar;
    }

    @Override
    public final boolean drawChild(android.graphics.Canvas r5, android.view.View r6, long r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qsc.drawChild(android.graphics.Canvas, android.view.View, long):boolean");
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        vsc vscVar = this.e;
        gsc gscVar = vscVar.T0;
        if (motionEvent.getActionMasked() == 1) {
            vscVar.E.b(false, false);
            vscVar.w.a();
            am.r(gscVar);
            if (vscVar.p0 == 3) {
                am.g3(gscVar, 10000L);
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        puc pucVar;
        fvc fvcVar;
        vsc vscVar = this.e;
        gsc gscVar = vscVar.T0;
        if (motionEvent.getActionMasked() == 1) {
            vscVar.E.b(false, false);
            vscVar.w.a();
            am.r(gscVar);
            if (vscVar.p0 == 3) {
                am.g3(gscVar, 10000L);
            }
        }
        if (!vscVar.h1 && !vscVar.a1 && !vscVar.g1 && motionEvent.getActionMasked() != 0) {
            vscVar.e();
            return false;
        }
        if (motionEvent.getActionMasked() == 0) {
            vscVar.h1 = false;
            vscVar.a1 = false;
            vscVar.g1 = false;
        }
        if (vscVar.m0) {
            pucVar = vscVar.d0;
        } else {
            pucVar = vscVar.e0;
        }
        if (motionEvent.getActionMasked() != 0 && motionEvent.getActionMasked() != 5) {
            if (motionEvent.getActionMasked() == 2 && vscVar.a1) {
                int i = -1;
                int i2 = -1;
                for (int i3 = 0; i3 < motionEvent.getPointerCount(); i3++) {
                    if (vscVar.d1 == motionEvent.getPointerId(i3)) {
                        i = i3;
                    }
                    if (vscVar.e1 == motionEvent.getPointerId(i3)) {
                        i2 = i3;
                    }
                }
                if (i != -1 && i2 != -1) {
                    float hypot = ((float) Math.hypot(motionEvent.getX(i2) - motionEvent.getX(i), motionEvent.getY(i2) - motionEvent.getY(i))) / vscVar.X0;
                    vscVar.f1 = hypot;
                    if (hypot > 1.005f && !vscVar.g1) {
                        vscVar.X0 = (float) Math.hypot(motionEvent.getX(i2) - motionEvent.getX(i), motionEvent.getY(i2) - motionEvent.getY(i));
                        float x = (motionEvent.getX(i2) + motionEvent.getX(i)) / 2.0f;
                        vscVar.b1 = x;
                        vscVar.V0 = x;
                        float y = (motionEvent.getY(i2) + motionEvent.getY(i)) / 2.0f;
                        vscVar.c1 = y;
                        vscVar.W0 = y;
                        vscVar.f1 = 1.0f;
                        vscVar.Y0 = 0.0f;
                        vscVar.Z0 = 0.0f;
                        getParent().requestDisallowInterceptTouchEvent(true);
                        vscVar.g1 = true;
                        vscVar.a1 = true;
                    }
                    float x2 = motionEvent.getX(i);
                    float y2 = motionEvent.getY(i);
                    float x3 = vscVar.V0 - ((motionEvent.getX(i2) + x2) / 2.0f);
                    float y3 = vscVar.W0 - ((motionEvent.getY(i2) + y2) / 2.0f);
                    float f = vscVar.f1;
                    vscVar.Y0 = (-x3) / f;
                    vscVar.Z0 = (-y3) / f;
                    invalidate();
                } else {
                    getParent().requestDisallowInterceptTouchEvent(false);
                    vscVar.e();
                }
            } else if (motionEvent.getActionMasked() == 1 || ((motionEvent.getActionMasked() == 6 && motionEvent.getPointerCount() >= 2 && ((vscVar.d1 == motionEvent.getPointerId(0) && vscVar.e1 == motionEvent.getPointerId(1)) || (vscVar.d1 == motionEvent.getPointerId(1) && vscVar.e1 == motionEvent.getPointerId(0)))) || motionEvent.getActionMasked() == 3)) {
                getParent().requestDisallowInterceptTouchEvent(false);
                vscVar.e();
            }
        } else {
            if (motionEvent.getActionMasked() == 0) {
                RectF rectF = am.P;
                rectF.set(pucVar.getX(), pucVar.getY(), pucVar.getX() + pucVar.getMeasuredWidth(), pucVar.getY() + pucVar.getMeasuredHeight());
                rectF.inset(((pucVar.getMeasuredHeight() * pucVar.U) - pucVar.getMeasuredHeight()) / 2.0f, ((pucVar.getMeasuredWidth() * pucVar.U) - pucVar.getMeasuredWidth()) / 2.0f);
                boolean z = xe5.q5;
                float f2 = rectF.top;
                if (!z) {
                    rectF.top = Math.max(f2, a.getCurrentActionBarHeight());
                    rectF.bottom = Math.min(rectF.bottom, pucVar.getMeasuredHeight() - am.M(90.0f));
                } else {
                    rectF.top = Math.max(f2, a.getCurrentActionBarHeight());
                    rectF.right = Math.min(rectF.right, pucVar.getMeasuredWidth() - am.M(90.0f));
                }
                boolean contains = rectF.contains(motionEvent.getX(), motionEvent.getY());
                vscVar.h1 = contains;
                if (!contains) {
                    vscVar.e();
                }
            }
            if (vscVar.h1 && !vscVar.a1 && motionEvent.getPointerCount() == 2) {
                vscVar.X0 = (float) Math.hypot(motionEvent.getX(1) - motionEvent.getX(0), motionEvent.getY(1) - motionEvent.getY(0));
                float x4 = (motionEvent.getX(1) + motionEvent.getX(0)) / 2.0f;
                vscVar.b1 = x4;
                vscVar.V0 = x4;
                float y4 = (motionEvent.getY(1) + motionEvent.getY(0)) / 2.0f;
                vscVar.c1 = y4;
                vscVar.W0 = y4;
                vscVar.f1 = 1.0f;
                vscVar.d1 = motionEvent.getPointerId(0);
                vscVar.e1 = motionEvent.getPointerId(1);
                vscVar.a1 = true;
            }
        }
        vscVar.s.invalidate();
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
                float f4 = vscVar.t0;
                if (f3 < f4 * f4 && currentTimeMillis - this.d < 300 && currentTimeMillis - vscVar.K0 > 300) {
                    vscVar.K0 = System.currentTimeMillis();
                    if (vscVar.C0) {
                        vscVar.c(false);
                    } else if (vscVar.z0) {
                        vscVar.r(!vscVar.x0);
                        vscVar.q0 = vscVar.p0;
                        if (!vscVar.x0 && (fvcVar = vscVar.N0) != null && fvcVar.W) {
                            fvcVar.f(true);
                        }
                        vscVar.y();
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
        if (!vscVar.h1 && !this.c) {
            return false;
        }
        return true;
    }
}
