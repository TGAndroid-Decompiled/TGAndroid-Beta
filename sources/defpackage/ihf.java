package defpackage;

import android.app.Activity;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;
public final class ihf extends FrameLayout {
    public float a;
    public float b;
    public boolean c;
    public long d;
    public final lhf e;

    public ihf(lhf lhfVar, Activity activity) {
        super(activity);
        this.e = lhfVar;
    }

    @Override
    public final boolean drawChild(android.graphics.Canvas r5, android.view.View r6, long r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ihf.drawChild(android.graphics.Canvas, android.view.View, long):boolean");
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        lhf lhfVar = this.e;
        xgf xgfVar = lhfVar.W0;
        if (motionEvent.getActionMasked() == 1) {
            lhfVar.H.b(false, false);
            lhfVar.w.a();
            nm.r(xgfVar);
            if (lhfVar.s0 == 3) {
                nm.i3(xgfVar, 10000L);
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        jjf jjfVar;
        zjf zjfVar;
        lhf lhfVar = this.e;
        xgf xgfVar = lhfVar.W0;
        if (motionEvent.getActionMasked() == 1) {
            lhfVar.H.b(false, false);
            lhfVar.w.a();
            nm.r(xgfVar);
            if (lhfVar.s0 == 3) {
                nm.i3(xgfVar, 10000L);
            }
        }
        if (!lhfVar.k1 && !lhfVar.d1 && !lhfVar.j1 && motionEvent.getActionMasked() != 0) {
            lhfVar.e();
            return false;
        }
        if (motionEvent.getActionMasked() == 0) {
            lhfVar.k1 = false;
            lhfVar.d1 = false;
            lhfVar.j1 = false;
        }
        if (lhfVar.p0) {
            jjfVar = lhfVar.g0;
        } else {
            jjfVar = lhfVar.h0;
        }
        if (motionEvent.getActionMasked() != 0 && motionEvent.getActionMasked() != 5) {
            if (motionEvent.getActionMasked() == 2 && lhfVar.d1) {
                int i = -1;
                int i2 = -1;
                for (int i3 = 0; i3 < motionEvent.getPointerCount(); i3++) {
                    if (lhfVar.g1 == motionEvent.getPointerId(i3)) {
                        i = i3;
                    }
                    if (lhfVar.h1 == motionEvent.getPointerId(i3)) {
                        i2 = i3;
                    }
                }
                if (i != -1 && i2 != -1) {
                    float hypot = ((float) Math.hypot(motionEvent.getX(i2) - motionEvent.getX(i), motionEvent.getY(i2) - motionEvent.getY(i))) / lhfVar.a1;
                    lhfVar.i1 = hypot;
                    if (hypot > 1.005f && !lhfVar.j1) {
                        lhfVar.a1 = (float) Math.hypot(motionEvent.getX(i2) - motionEvent.getX(i), motionEvent.getY(i2) - motionEvent.getY(i));
                        float x = (motionEvent.getX(i2) + motionEvent.getX(i)) / 2.0f;
                        lhfVar.e1 = x;
                        lhfVar.Y0 = x;
                        float y = (motionEvent.getY(i2) + motionEvent.getY(i)) / 2.0f;
                        lhfVar.f1 = y;
                        lhfVar.Z0 = y;
                        lhfVar.i1 = 1.0f;
                        lhfVar.b1 = 0.0f;
                        lhfVar.c1 = 0.0f;
                        getParent().requestDisallowInterceptTouchEvent(true);
                        lhfVar.j1 = true;
                        lhfVar.d1 = true;
                    }
                    float x2 = motionEvent.getX(i);
                    float y2 = motionEvent.getY(i);
                    float x3 = lhfVar.Y0 - ((motionEvent.getX(i2) + x2) / 2.0f);
                    float y3 = lhfVar.Z0 - ((motionEvent.getY(i2) + y2) / 2.0f);
                    float f = lhfVar.i1;
                    lhfVar.b1 = (-x3) / f;
                    lhfVar.c1 = (-y3) / f;
                    invalidate();
                } else {
                    getParent().requestDisallowInterceptTouchEvent(false);
                    lhfVar.e();
                }
            } else if (motionEvent.getActionMasked() == 1 || ((motionEvent.getActionMasked() == 6 && motionEvent.getPointerCount() >= 2 && ((lhfVar.g1 == motionEvent.getPointerId(0) && lhfVar.h1 == motionEvent.getPointerId(1)) || (lhfVar.g1 == motionEvent.getPointerId(1) && lhfVar.h1 == motionEvent.getPointerId(0)))) || motionEvent.getActionMasked() == 3)) {
                getParent().requestDisallowInterceptTouchEvent(false);
                lhfVar.e();
            }
        } else {
            if (motionEvent.getActionMasked() == 0) {
                RectF rectF = nm.P;
                rectF.set(jjfVar.getX(), jjfVar.getY(), jjfVar.getX() + jjfVar.getMeasuredWidth(), jjfVar.getY() + jjfVar.getMeasuredHeight());
                rectF.inset(((jjfVar.getMeasuredHeight() * jjfVar.a0) - jjfVar.getMeasuredHeight()) / 2.0f, ((jjfVar.getMeasuredWidth() * jjfVar.a0) - jjfVar.getMeasuredWidth()) / 2.0f);
                boolean z = mg5.t5;
                float f2 = rectF.top;
                if (!z) {
                    rectF.top = Math.max(f2, a.getCurrentActionBarHeight());
                    rectF.bottom = Math.min(rectF.bottom, jjfVar.getMeasuredHeight() - nm.M(90.0f));
                } else {
                    rectF.top = Math.max(f2, a.getCurrentActionBarHeight());
                    rectF.right = Math.min(rectF.right, jjfVar.getMeasuredWidth() - nm.M(90.0f));
                }
                boolean contains = rectF.contains(motionEvent.getX(), motionEvent.getY());
                lhfVar.k1 = contains;
                if (!contains) {
                    lhfVar.e();
                }
            }
            if (lhfVar.k1 && !lhfVar.d1 && motionEvent.getPointerCount() == 2) {
                lhfVar.a1 = (float) Math.hypot(motionEvent.getX(1) - motionEvent.getX(0), motionEvent.getY(1) - motionEvent.getY(0));
                float x4 = (motionEvent.getX(1) + motionEvent.getX(0)) / 2.0f;
                lhfVar.e1 = x4;
                lhfVar.Y0 = x4;
                float y4 = (motionEvent.getY(1) + motionEvent.getY(0)) / 2.0f;
                lhfVar.f1 = y4;
                lhfVar.Z0 = y4;
                lhfVar.i1 = 1.0f;
                lhfVar.g1 = motionEvent.getPointerId(0);
                lhfVar.h1 = motionEvent.getPointerId(1);
                lhfVar.d1 = true;
            }
        }
        lhfVar.s.invalidate();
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
                float f4 = lhfVar.w0;
                if (f3 < f4 * f4 && currentTimeMillis - this.d < 300 && currentTimeMillis - lhfVar.N0 > 300) {
                    lhfVar.N0 = System.currentTimeMillis();
                    if (lhfVar.F0) {
                        lhfVar.c(false);
                    } else if (lhfVar.C0) {
                        lhfVar.r(!lhfVar.A0);
                        lhfVar.t0 = lhfVar.s0;
                        if (!lhfVar.A0 && (zjfVar = lhfVar.Q0) != null && zjfVar.c0) {
                            zjfVar.f(true);
                        }
                        lhfVar.y();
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
        if (!lhfVar.k1 && !this.c) {
            return false;
        }
        return true;
    }
}
