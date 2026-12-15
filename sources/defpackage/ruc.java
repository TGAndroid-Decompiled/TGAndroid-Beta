package defpackage;

import android.app.Activity;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;
public final class ruc extends FrameLayout {
    public float a;
    public float b;
    public boolean c;
    public long d;
    public final wuc e;

    public ruc(wuc wucVar, Activity activity) {
        super(activity);
        this.e = wucVar;
    }

    @Override
    public final boolean drawChild(android.graphics.Canvas r5, android.view.View r6, long r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ruc.drawChild(android.graphics.Canvas, android.view.View, long):boolean");
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        wuc wucVar = this.e;
        huc hucVar = wucVar.T0;
        if (motionEvent.getActionMasked() == 1) {
            wucVar.E.b(false, false);
            wucVar.w.a();
            bm.r(hucVar);
            if (wucVar.p0 == 3) {
                bm.g3(hucVar, 10000L);
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        qwc qwcVar;
        hxc hxcVar;
        wuc wucVar = this.e;
        huc hucVar = wucVar.T0;
        if (motionEvent.getActionMasked() == 1) {
            wucVar.E.b(false, false);
            wucVar.w.a();
            bm.r(hucVar);
            if (wucVar.p0 == 3) {
                bm.g3(hucVar, 10000L);
            }
        }
        if (!wucVar.h1 && !wucVar.a1 && !wucVar.g1 && motionEvent.getActionMasked() != 0) {
            wucVar.e();
            return false;
        }
        if (motionEvent.getActionMasked() == 0) {
            wucVar.h1 = false;
            wucVar.a1 = false;
            wucVar.g1 = false;
        }
        if (wucVar.m0) {
            qwcVar = wucVar.d0;
        } else {
            qwcVar = wucVar.e0;
        }
        if (motionEvent.getActionMasked() != 0 && motionEvent.getActionMasked() != 5) {
            if (motionEvent.getActionMasked() == 2 && wucVar.a1) {
                int i = -1;
                int i2 = -1;
                for (int i3 = 0; i3 < motionEvent.getPointerCount(); i3++) {
                    if (wucVar.d1 == motionEvent.getPointerId(i3)) {
                        i = i3;
                    }
                    if (wucVar.e1 == motionEvent.getPointerId(i3)) {
                        i2 = i3;
                    }
                }
                if (i != -1 && i2 != -1) {
                    float hypot = ((float) Math.hypot(motionEvent.getX(i2) - motionEvent.getX(i), motionEvent.getY(i2) - motionEvent.getY(i))) / wucVar.X0;
                    wucVar.f1 = hypot;
                    if (hypot > 1.005f && !wucVar.g1) {
                        wucVar.X0 = (float) Math.hypot(motionEvent.getX(i2) - motionEvent.getX(i), motionEvent.getY(i2) - motionEvent.getY(i));
                        float x = (motionEvent.getX(i2) + motionEvent.getX(i)) / 2.0f;
                        wucVar.b1 = x;
                        wucVar.V0 = x;
                        float y = (motionEvent.getY(i2) + motionEvent.getY(i)) / 2.0f;
                        wucVar.c1 = y;
                        wucVar.W0 = y;
                        wucVar.f1 = 1.0f;
                        wucVar.Y0 = 0.0f;
                        wucVar.Z0 = 0.0f;
                        getParent().requestDisallowInterceptTouchEvent(true);
                        wucVar.g1 = true;
                        wucVar.a1 = true;
                    }
                    float x2 = motionEvent.getX(i);
                    float y2 = motionEvent.getY(i);
                    float x3 = wucVar.V0 - ((motionEvent.getX(i2) + x2) / 2.0f);
                    float y3 = wucVar.W0 - ((motionEvent.getY(i2) + y2) / 2.0f);
                    float f = wucVar.f1;
                    wucVar.Y0 = (-x3) / f;
                    wucVar.Z0 = (-y3) / f;
                    invalidate();
                } else {
                    getParent().requestDisallowInterceptTouchEvent(false);
                    wucVar.e();
                }
            } else if (motionEvent.getActionMasked() == 1 || ((motionEvent.getActionMasked() == 6 && motionEvent.getPointerCount() >= 2 && ((wucVar.d1 == motionEvent.getPointerId(0) && wucVar.e1 == motionEvent.getPointerId(1)) || (wucVar.d1 == motionEvent.getPointerId(1) && wucVar.e1 == motionEvent.getPointerId(0)))) || motionEvent.getActionMasked() == 3)) {
                getParent().requestDisallowInterceptTouchEvent(false);
                wucVar.e();
            }
        } else {
            if (motionEvent.getActionMasked() == 0) {
                RectF rectF = bm.P;
                rectF.set(qwcVar.getX(), qwcVar.getY(), qwcVar.getX() + qwcVar.getMeasuredWidth(), qwcVar.getY() + qwcVar.getMeasuredHeight());
                rectF.inset(((qwcVar.getMeasuredHeight() * qwcVar.U) - qwcVar.getMeasuredHeight()) / 2.0f, ((qwcVar.getMeasuredWidth() * qwcVar.U) - qwcVar.getMeasuredWidth()) / 2.0f);
                boolean z = uf5.q5;
                float f2 = rectF.top;
                if (!z) {
                    rectF.top = Math.max(f2, a.getCurrentActionBarHeight());
                    rectF.bottom = Math.min(rectF.bottom, qwcVar.getMeasuredHeight() - bm.M(90.0f));
                } else {
                    rectF.top = Math.max(f2, a.getCurrentActionBarHeight());
                    rectF.right = Math.min(rectF.right, qwcVar.getMeasuredWidth() - bm.M(90.0f));
                }
                boolean contains = rectF.contains(motionEvent.getX(), motionEvent.getY());
                wucVar.h1 = contains;
                if (!contains) {
                    wucVar.e();
                }
            }
            if (wucVar.h1 && !wucVar.a1 && motionEvent.getPointerCount() == 2) {
                wucVar.X0 = (float) Math.hypot(motionEvent.getX(1) - motionEvent.getX(0), motionEvent.getY(1) - motionEvent.getY(0));
                float x4 = (motionEvent.getX(1) + motionEvent.getX(0)) / 2.0f;
                wucVar.b1 = x4;
                wucVar.V0 = x4;
                float y4 = (motionEvent.getY(1) + motionEvent.getY(0)) / 2.0f;
                wucVar.c1 = y4;
                wucVar.W0 = y4;
                wucVar.f1 = 1.0f;
                wucVar.d1 = motionEvent.getPointerId(0);
                wucVar.e1 = motionEvent.getPointerId(1);
                wucVar.a1 = true;
            }
        }
        wucVar.s.invalidate();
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
                float f4 = wucVar.t0;
                if (f3 < f4 * f4 && currentTimeMillis - this.d < 300 && currentTimeMillis - wucVar.K0 > 300) {
                    wucVar.K0 = System.currentTimeMillis();
                    if (wucVar.C0) {
                        wucVar.c(false);
                    } else if (wucVar.z0) {
                        wucVar.r(!wucVar.x0);
                        wucVar.q0 = wucVar.p0;
                        if (!wucVar.x0 && (hxcVar = wucVar.N0) != null && hxcVar.W) {
                            hxcVar.f(true);
                        }
                        wucVar.y();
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
        if (!wucVar.h1 && !this.c) {
            return false;
        }
        return true;
    }
}
