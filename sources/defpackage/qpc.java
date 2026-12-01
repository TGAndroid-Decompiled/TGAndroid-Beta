package defpackage;

import android.app.Activity;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;
public final class qpc extends FrameLayout {
    public float a;
    public float b;
    public boolean c;
    public long d;
    public final vpc e;

    public qpc(vpc vpcVar, Activity activity) {
        super(activity);
        this.e = vpcVar;
    }

    @Override
    public final boolean drawChild(android.graphics.Canvas r5, android.view.View r6, long r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qpc.drawChild(android.graphics.Canvas, android.view.View, long):boolean");
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        vpc vpcVar = this.e;
        fpc fpcVar = vpcVar.T0;
        if (motionEvent.getActionMasked() == 1) {
            vpcVar.E.b(false, false);
            vpcVar.w.a();
            gl.r(fpcVar);
            if (vpcVar.p0 == 3) {
                gl.e3(fpcVar, 10000L);
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        prc prcVar;
        fsc fscVar;
        vpc vpcVar = this.e;
        fpc fpcVar = vpcVar.T0;
        if (motionEvent.getActionMasked() == 1) {
            vpcVar.E.b(false, false);
            vpcVar.w.a();
            gl.r(fpcVar);
            if (vpcVar.p0 == 3) {
                gl.e3(fpcVar, 10000L);
            }
        }
        if (!vpcVar.h1 && !vpcVar.a1 && !vpcVar.g1 && motionEvent.getActionMasked() != 0) {
            vpcVar.e();
            return false;
        }
        if (motionEvent.getActionMasked() == 0) {
            vpcVar.h1 = false;
            vpcVar.a1 = false;
            vpcVar.g1 = false;
        }
        if (vpcVar.m0) {
            prcVar = vpcVar.d0;
        } else {
            prcVar = vpcVar.e0;
        }
        if (motionEvent.getActionMasked() != 0 && motionEvent.getActionMasked() != 5) {
            if (motionEvent.getActionMasked() == 2 && vpcVar.a1) {
                int i = -1;
                int i2 = -1;
                for (int i3 = 0; i3 < motionEvent.getPointerCount(); i3++) {
                    if (vpcVar.d1 == motionEvent.getPointerId(i3)) {
                        i = i3;
                    }
                    if (vpcVar.e1 == motionEvent.getPointerId(i3)) {
                        i2 = i3;
                    }
                }
                if (i != -1 && i2 != -1) {
                    float hypot = ((float) Math.hypot(motionEvent.getX(i2) - motionEvent.getX(i), motionEvent.getY(i2) - motionEvent.getY(i))) / vpcVar.X0;
                    vpcVar.f1 = hypot;
                    if (hypot > 1.005f && !vpcVar.g1) {
                        vpcVar.X0 = (float) Math.hypot(motionEvent.getX(i2) - motionEvent.getX(i), motionEvent.getY(i2) - motionEvent.getY(i));
                        float x = (motionEvent.getX(i2) + motionEvent.getX(i)) / 2.0f;
                        vpcVar.b1 = x;
                        vpcVar.V0 = x;
                        float y = (motionEvent.getY(i2) + motionEvent.getY(i)) / 2.0f;
                        vpcVar.c1 = y;
                        vpcVar.W0 = y;
                        vpcVar.f1 = 1.0f;
                        vpcVar.Y0 = 0.0f;
                        vpcVar.Z0 = 0.0f;
                        getParent().requestDisallowInterceptTouchEvent(true);
                        vpcVar.g1 = true;
                        vpcVar.a1 = true;
                    }
                    float x2 = motionEvent.getX(i);
                    float y2 = motionEvent.getY(i);
                    float x3 = vpcVar.V0 - ((motionEvent.getX(i2) + x2) / 2.0f);
                    float y3 = vpcVar.W0 - ((motionEvent.getY(i2) + y2) / 2.0f);
                    float f = vpcVar.f1;
                    vpcVar.Y0 = (-x3) / f;
                    vpcVar.Z0 = (-y3) / f;
                    invalidate();
                } else {
                    getParent().requestDisallowInterceptTouchEvent(false);
                    vpcVar.e();
                }
            } else if (motionEvent.getActionMasked() == 1 || ((motionEvent.getActionMasked() == 6 && motionEvent.getPointerCount() >= 2 && ((vpcVar.d1 == motionEvent.getPointerId(0) && vpcVar.e1 == motionEvent.getPointerId(1)) || (vpcVar.d1 == motionEvent.getPointerId(1) && vpcVar.e1 == motionEvent.getPointerId(0)))) || motionEvent.getActionMasked() == 3)) {
                getParent().requestDisallowInterceptTouchEvent(false);
                vpcVar.e();
            }
        } else {
            if (motionEvent.getActionMasked() == 0) {
                RectF rectF = gl.P;
                rectF.set(prcVar.getX(), prcVar.getY(), prcVar.getX() + prcVar.getMeasuredWidth(), prcVar.getY() + prcVar.getMeasuredHeight());
                rectF.inset(((prcVar.getMeasuredHeight() * prcVar.U) - prcVar.getMeasuredHeight()) / 2.0f, ((prcVar.getMeasuredWidth() * prcVar.U) - prcVar.getMeasuredWidth()) / 2.0f);
                boolean z = jc5.q5;
                float f2 = rectF.top;
                if (!z) {
                    rectF.top = Math.max(f2, a.getCurrentActionBarHeight());
                    rectF.bottom = Math.min(rectF.bottom, prcVar.getMeasuredHeight() - gl.M(90.0f));
                } else {
                    rectF.top = Math.max(f2, a.getCurrentActionBarHeight());
                    rectF.right = Math.min(rectF.right, prcVar.getMeasuredWidth() - gl.M(90.0f));
                }
                boolean contains = rectF.contains(motionEvent.getX(), motionEvent.getY());
                vpcVar.h1 = contains;
                if (!contains) {
                    vpcVar.e();
                }
            }
            if (vpcVar.h1 && !vpcVar.a1 && motionEvent.getPointerCount() == 2) {
                vpcVar.X0 = (float) Math.hypot(motionEvent.getX(1) - motionEvent.getX(0), motionEvent.getY(1) - motionEvent.getY(0));
                float x4 = (motionEvent.getX(1) + motionEvent.getX(0)) / 2.0f;
                vpcVar.b1 = x4;
                vpcVar.V0 = x4;
                float y4 = (motionEvent.getY(1) + motionEvent.getY(0)) / 2.0f;
                vpcVar.c1 = y4;
                vpcVar.W0 = y4;
                vpcVar.f1 = 1.0f;
                vpcVar.d1 = motionEvent.getPointerId(0);
                vpcVar.e1 = motionEvent.getPointerId(1);
                vpcVar.a1 = true;
            }
        }
        vpcVar.s.invalidate();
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
                float f4 = vpcVar.t0;
                if (f3 < f4 * f4 && currentTimeMillis - this.d < 300 && currentTimeMillis - vpcVar.K0 > 300) {
                    vpcVar.K0 = System.currentTimeMillis();
                    if (vpcVar.C0) {
                        vpcVar.c(false);
                    } else if (vpcVar.z0) {
                        vpcVar.r(!vpcVar.x0);
                        vpcVar.q0 = vpcVar.p0;
                        if (!vpcVar.x0 && (fscVar = vpcVar.N0) != null && fscVar.W) {
                            fscVar.f(true);
                        }
                        vpcVar.y();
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
        if (!vpcVar.h1 && !this.c) {
            return false;
        }
        return true;
    }
}
