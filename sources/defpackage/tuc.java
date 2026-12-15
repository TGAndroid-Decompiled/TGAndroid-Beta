package defpackage;

import android.app.Activity;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;
public final class tuc extends FrameLayout {
    public float a;
    public float b;
    public boolean c;
    public long d;
    public final yuc e;

    public tuc(yuc yucVar, Activity activity) {
        super(activity);
        this.e = yucVar;
    }

    @Override
    public final boolean drawChild(android.graphics.Canvas r5, android.view.View r6, long r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tuc.drawChild(android.graphics.Canvas, android.view.View, long):boolean");
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        yuc yucVar = this.e;
        juc jucVar = yucVar.T0;
        if (motionEvent.getActionMasked() == 1) {
            yucVar.E.b(false, false);
            yucVar.w.a();
            bm.r(jucVar);
            if (yucVar.p0 == 3) {
                bm.g3(jucVar, 10000L);
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        twc twcVar;
        kxc kxcVar;
        yuc yucVar = this.e;
        juc jucVar = yucVar.T0;
        if (motionEvent.getActionMasked() == 1) {
            yucVar.E.b(false, false);
            yucVar.w.a();
            bm.r(jucVar);
            if (yucVar.p0 == 3) {
                bm.g3(jucVar, 10000L);
            }
        }
        if (!yucVar.h1 && !yucVar.a1 && !yucVar.g1 && motionEvent.getActionMasked() != 0) {
            yucVar.e();
            return false;
        }
        if (motionEvent.getActionMasked() == 0) {
            yucVar.h1 = false;
            yucVar.a1 = false;
            yucVar.g1 = false;
        }
        if (yucVar.m0) {
            twcVar = yucVar.d0;
        } else {
            twcVar = yucVar.e0;
        }
        if (motionEvent.getActionMasked() != 0 && motionEvent.getActionMasked() != 5) {
            if (motionEvent.getActionMasked() == 2 && yucVar.a1) {
                int i = -1;
                int i2 = -1;
                for (int i3 = 0; i3 < motionEvent.getPointerCount(); i3++) {
                    if (yucVar.d1 == motionEvent.getPointerId(i3)) {
                        i = i3;
                    }
                    if (yucVar.e1 == motionEvent.getPointerId(i3)) {
                        i2 = i3;
                    }
                }
                if (i != -1 && i2 != -1) {
                    float hypot = ((float) Math.hypot(motionEvent.getX(i2) - motionEvent.getX(i), motionEvent.getY(i2) - motionEvent.getY(i))) / yucVar.X0;
                    yucVar.f1 = hypot;
                    if (hypot > 1.005f && !yucVar.g1) {
                        yucVar.X0 = (float) Math.hypot(motionEvent.getX(i2) - motionEvent.getX(i), motionEvent.getY(i2) - motionEvent.getY(i));
                        float x = (motionEvent.getX(i2) + motionEvent.getX(i)) / 2.0f;
                        yucVar.b1 = x;
                        yucVar.V0 = x;
                        float y = (motionEvent.getY(i2) + motionEvent.getY(i)) / 2.0f;
                        yucVar.c1 = y;
                        yucVar.W0 = y;
                        yucVar.f1 = 1.0f;
                        yucVar.Y0 = 0.0f;
                        yucVar.Z0 = 0.0f;
                        getParent().requestDisallowInterceptTouchEvent(true);
                        yucVar.g1 = true;
                        yucVar.a1 = true;
                    }
                    float x2 = motionEvent.getX(i);
                    float y2 = motionEvent.getY(i);
                    float x3 = yucVar.V0 - ((motionEvent.getX(i2) + x2) / 2.0f);
                    float y3 = yucVar.W0 - ((motionEvent.getY(i2) + y2) / 2.0f);
                    float f = yucVar.f1;
                    yucVar.Y0 = (-x3) / f;
                    yucVar.Z0 = (-y3) / f;
                    invalidate();
                } else {
                    getParent().requestDisallowInterceptTouchEvent(false);
                    yucVar.e();
                }
            } else if (motionEvent.getActionMasked() == 1 || ((motionEvent.getActionMasked() == 6 && motionEvent.getPointerCount() >= 2 && ((yucVar.d1 == motionEvent.getPointerId(0) && yucVar.e1 == motionEvent.getPointerId(1)) || (yucVar.d1 == motionEvent.getPointerId(1) && yucVar.e1 == motionEvent.getPointerId(0)))) || motionEvent.getActionMasked() == 3)) {
                getParent().requestDisallowInterceptTouchEvent(false);
                yucVar.e();
            }
        } else {
            if (motionEvent.getActionMasked() == 0) {
                RectF rectF = bm.P;
                rectF.set(twcVar.getX(), twcVar.getY(), twcVar.getX() + twcVar.getMeasuredWidth(), twcVar.getY() + twcVar.getMeasuredHeight());
                rectF.inset(((twcVar.getMeasuredHeight() * twcVar.U) - twcVar.getMeasuredHeight()) / 2.0f, ((twcVar.getMeasuredWidth() * twcVar.U) - twcVar.getMeasuredWidth()) / 2.0f);
                boolean z = vf5.q5;
                float f2 = rectF.top;
                if (!z) {
                    rectF.top = Math.max(f2, a.getCurrentActionBarHeight());
                    rectF.bottom = Math.min(rectF.bottom, twcVar.getMeasuredHeight() - bm.M(90.0f));
                } else {
                    rectF.top = Math.max(f2, a.getCurrentActionBarHeight());
                    rectF.right = Math.min(rectF.right, twcVar.getMeasuredWidth() - bm.M(90.0f));
                }
                boolean contains = rectF.contains(motionEvent.getX(), motionEvent.getY());
                yucVar.h1 = contains;
                if (!contains) {
                    yucVar.e();
                }
            }
            if (yucVar.h1 && !yucVar.a1 && motionEvent.getPointerCount() == 2) {
                yucVar.X0 = (float) Math.hypot(motionEvent.getX(1) - motionEvent.getX(0), motionEvent.getY(1) - motionEvent.getY(0));
                float x4 = (motionEvent.getX(1) + motionEvent.getX(0)) / 2.0f;
                yucVar.b1 = x4;
                yucVar.V0 = x4;
                float y4 = (motionEvent.getY(1) + motionEvent.getY(0)) / 2.0f;
                yucVar.c1 = y4;
                yucVar.W0 = y4;
                yucVar.f1 = 1.0f;
                yucVar.d1 = motionEvent.getPointerId(0);
                yucVar.e1 = motionEvent.getPointerId(1);
                yucVar.a1 = true;
            }
        }
        yucVar.s.invalidate();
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
                float f4 = yucVar.t0;
                if (f3 < f4 * f4 && currentTimeMillis - this.d < 300 && currentTimeMillis - yucVar.K0 > 300) {
                    yucVar.K0 = System.currentTimeMillis();
                    if (yucVar.C0) {
                        yucVar.c(false);
                    } else if (yucVar.z0) {
                        yucVar.r(!yucVar.x0);
                        yucVar.q0 = yucVar.p0;
                        if (!yucVar.x0 && (kxcVar = yucVar.N0) != null && kxcVar.W) {
                            kxcVar.f(true);
                        }
                        yucVar.y();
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
        if (!yucVar.h1 && !this.c) {
            return false;
        }
        return true;
    }
}
