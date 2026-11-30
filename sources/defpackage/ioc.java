package defpackage;

import android.app.Activity;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;
public final class ioc extends FrameLayout {
    public float a;
    public float b;
    public boolean c;
    public long d;
    public final noc e;

    public ioc(noc nocVar, Activity activity) {
        super(activity);
        this.e = nocVar;
    }

    @Override
    public final boolean drawChild(android.graphics.Canvas r5, android.view.View r6, long r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ioc.drawChild(android.graphics.Canvas, android.view.View, long):boolean");
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        noc nocVar = this.e;
        ync yncVar = nocVar.T0;
        if (motionEvent.getActionMasked() == 1) {
            nocVar.E.b(false, false);
            nocVar.w.a();
            hl.r(yncVar);
            if (nocVar.p0 == 3) {
                hl.e3(yncVar, 10000L);
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        kqc kqcVar;
        arc arcVar;
        noc nocVar = this.e;
        ync yncVar = nocVar.T0;
        if (motionEvent.getActionMasked() == 1) {
            nocVar.E.b(false, false);
            nocVar.w.a();
            hl.r(yncVar);
            if (nocVar.p0 == 3) {
                hl.e3(yncVar, 10000L);
            }
        }
        if (!nocVar.h1 && !nocVar.a1 && !nocVar.g1 && motionEvent.getActionMasked() != 0) {
            nocVar.e();
            return false;
        }
        if (motionEvent.getActionMasked() == 0) {
            nocVar.h1 = false;
            nocVar.a1 = false;
            nocVar.g1 = false;
        }
        if (nocVar.m0) {
            kqcVar = nocVar.d0;
        } else {
            kqcVar = nocVar.e0;
        }
        if (motionEvent.getActionMasked() != 0 && motionEvent.getActionMasked() != 5) {
            if (motionEvent.getActionMasked() == 2 && nocVar.a1) {
                int i = -1;
                int i2 = -1;
                for (int i3 = 0; i3 < motionEvent.getPointerCount(); i3++) {
                    if (nocVar.d1 == motionEvent.getPointerId(i3)) {
                        i = i3;
                    }
                    if (nocVar.e1 == motionEvent.getPointerId(i3)) {
                        i2 = i3;
                    }
                }
                if (i != -1 && i2 != -1) {
                    float hypot = ((float) Math.hypot(motionEvent.getX(i2) - motionEvent.getX(i), motionEvent.getY(i2) - motionEvent.getY(i))) / nocVar.X0;
                    nocVar.f1 = hypot;
                    if (hypot > 1.005f && !nocVar.g1) {
                        nocVar.X0 = (float) Math.hypot(motionEvent.getX(i2) - motionEvent.getX(i), motionEvent.getY(i2) - motionEvent.getY(i));
                        float x = (motionEvent.getX(i2) + motionEvent.getX(i)) / 2.0f;
                        nocVar.b1 = x;
                        nocVar.V0 = x;
                        float y = (motionEvent.getY(i2) + motionEvent.getY(i)) / 2.0f;
                        nocVar.c1 = y;
                        nocVar.W0 = y;
                        nocVar.f1 = 1.0f;
                        nocVar.Y0 = 0.0f;
                        nocVar.Z0 = 0.0f;
                        getParent().requestDisallowInterceptTouchEvent(true);
                        nocVar.g1 = true;
                        nocVar.a1 = true;
                    }
                    float x2 = motionEvent.getX(i);
                    float y2 = motionEvent.getY(i);
                    float x3 = nocVar.V0 - ((motionEvent.getX(i2) + x2) / 2.0f);
                    float y3 = nocVar.W0 - ((motionEvent.getY(i2) + y2) / 2.0f);
                    float f = nocVar.f1;
                    nocVar.Y0 = (-x3) / f;
                    nocVar.Z0 = (-y3) / f;
                    invalidate();
                } else {
                    getParent().requestDisallowInterceptTouchEvent(false);
                    nocVar.e();
                }
            } else if (motionEvent.getActionMasked() == 1 || ((motionEvent.getActionMasked() == 6 && motionEvent.getPointerCount() >= 2 && ((nocVar.d1 == motionEvent.getPointerId(0) && nocVar.e1 == motionEvent.getPointerId(1)) || (nocVar.d1 == motionEvent.getPointerId(1) && nocVar.e1 == motionEvent.getPointerId(0)))) || motionEvent.getActionMasked() == 3)) {
                getParent().requestDisallowInterceptTouchEvent(false);
                nocVar.e();
            }
        } else {
            if (motionEvent.getActionMasked() == 0) {
                RectF rectF = hl.P;
                rectF.set(kqcVar.getX(), kqcVar.getY(), kqcVar.getX() + kqcVar.getMeasuredWidth(), kqcVar.getY() + kqcVar.getMeasuredHeight());
                rectF.inset(((kqcVar.getMeasuredHeight() * kqcVar.U) - kqcVar.getMeasuredHeight()) / 2.0f, ((kqcVar.getMeasuredWidth() * kqcVar.U) - kqcVar.getMeasuredWidth()) / 2.0f);
                boolean z = lb5.u5;
                float f2 = rectF.top;
                if (!z) {
                    rectF.top = Math.max(f2, a.getCurrentActionBarHeight());
                    rectF.bottom = Math.min(rectF.bottom, kqcVar.getMeasuredHeight() - hl.M(90.0f));
                } else {
                    rectF.top = Math.max(f2, a.getCurrentActionBarHeight());
                    rectF.right = Math.min(rectF.right, kqcVar.getMeasuredWidth() - hl.M(90.0f));
                }
                boolean contains = rectF.contains(motionEvent.getX(), motionEvent.getY());
                nocVar.h1 = contains;
                if (!contains) {
                    nocVar.e();
                }
            }
            if (nocVar.h1 && !nocVar.a1 && motionEvent.getPointerCount() == 2) {
                nocVar.X0 = (float) Math.hypot(motionEvent.getX(1) - motionEvent.getX(0), motionEvent.getY(1) - motionEvent.getY(0));
                float x4 = (motionEvent.getX(1) + motionEvent.getX(0)) / 2.0f;
                nocVar.b1 = x4;
                nocVar.V0 = x4;
                float y4 = (motionEvent.getY(1) + motionEvent.getY(0)) / 2.0f;
                nocVar.c1 = y4;
                nocVar.W0 = y4;
                nocVar.f1 = 1.0f;
                nocVar.d1 = motionEvent.getPointerId(0);
                nocVar.e1 = motionEvent.getPointerId(1);
                nocVar.a1 = true;
            }
        }
        nocVar.s.invalidate();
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
                float f4 = nocVar.t0;
                if (f3 < f4 * f4 && currentTimeMillis - this.d < 300 && currentTimeMillis - nocVar.K0 > 300) {
                    nocVar.K0 = System.currentTimeMillis();
                    if (nocVar.C0) {
                        nocVar.c(false);
                    } else if (nocVar.z0) {
                        nocVar.r(!nocVar.x0);
                        nocVar.q0 = nocVar.p0;
                        if (!nocVar.x0 && (arcVar = nocVar.N0) != null && arcVar.W) {
                            arcVar.f(true);
                        }
                        nocVar.y();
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
        if (!nocVar.h1 && !this.c) {
            return false;
        }
        return true;
    }
}
