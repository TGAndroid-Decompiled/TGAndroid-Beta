package defpackage;

import android.app.Activity;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;
public final class glf extends FrameLayout {
    public float a;
    public float b;
    public boolean c;
    public long d;
    public final jlf e;

    public glf(jlf jlfVar, Activity activity) {
        super(activity);
        this.e = jlfVar;
    }

    @Override
    public final boolean drawChild(android.graphics.Canvas r5, android.view.View r6, long r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.glf.drawChild(android.graphics.Canvas, android.view.View, long):boolean");
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        jlf jlfVar = this.e;
        vkf vkfVar = jlfVar.W0;
        if (motionEvent.getActionMasked() == 1) {
            jlfVar.H.b(false, false);
            jlfVar.w.a();
            nm.r(vkfVar);
            if (jlfVar.s0 == 3) {
                nm.i3(vkfVar, 10000L);
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        enf enfVar;
        unf unfVar;
        jlf jlfVar = this.e;
        vkf vkfVar = jlfVar.W0;
        if (motionEvent.getActionMasked() == 1) {
            jlfVar.H.b(false, false);
            jlfVar.w.a();
            nm.r(vkfVar);
            if (jlfVar.s0 == 3) {
                nm.i3(vkfVar, 10000L);
            }
        }
        if (!jlfVar.k1 && !jlfVar.d1 && !jlfVar.j1 && motionEvent.getActionMasked() != 0) {
            jlfVar.e();
            return false;
        }
        if (motionEvent.getActionMasked() == 0) {
            jlfVar.k1 = false;
            jlfVar.d1 = false;
            jlfVar.j1 = false;
        }
        if (jlfVar.p0) {
            enfVar = jlfVar.g0;
        } else {
            enfVar = jlfVar.h0;
        }
        if (motionEvent.getActionMasked() != 0 && motionEvent.getActionMasked() != 5) {
            if (motionEvent.getActionMasked() == 2 && jlfVar.d1) {
                int i = -1;
                int i2 = -1;
                for (int i3 = 0; i3 < motionEvent.getPointerCount(); i3++) {
                    if (jlfVar.g1 == motionEvent.getPointerId(i3)) {
                        i = i3;
                    }
                    if (jlfVar.h1 == motionEvent.getPointerId(i3)) {
                        i2 = i3;
                    }
                }
                if (i != -1 && i2 != -1) {
                    float hypot = ((float) Math.hypot(motionEvent.getX(i2) - motionEvent.getX(i), motionEvent.getY(i2) - motionEvent.getY(i))) / jlfVar.a1;
                    jlfVar.i1 = hypot;
                    if (hypot > 1.005f && !jlfVar.j1) {
                        jlfVar.a1 = (float) Math.hypot(motionEvent.getX(i2) - motionEvent.getX(i), motionEvent.getY(i2) - motionEvent.getY(i));
                        float x = (motionEvent.getX(i2) + motionEvent.getX(i)) / 2.0f;
                        jlfVar.e1 = x;
                        jlfVar.Y0 = x;
                        float y = (motionEvent.getY(i2) + motionEvent.getY(i)) / 2.0f;
                        jlfVar.f1 = y;
                        jlfVar.Z0 = y;
                        jlfVar.i1 = 1.0f;
                        jlfVar.b1 = 0.0f;
                        jlfVar.c1 = 0.0f;
                        getParent().requestDisallowInterceptTouchEvent(true);
                        jlfVar.j1 = true;
                        jlfVar.d1 = true;
                    }
                    float x2 = motionEvent.getX(i);
                    float y2 = motionEvent.getY(i);
                    float x3 = jlfVar.Y0 - ((motionEvent.getX(i2) + x2) / 2.0f);
                    float y3 = jlfVar.Z0 - ((motionEvent.getY(i2) + y2) / 2.0f);
                    float f = jlfVar.i1;
                    jlfVar.b1 = (-x3) / f;
                    jlfVar.c1 = (-y3) / f;
                    invalidate();
                } else {
                    getParent().requestDisallowInterceptTouchEvent(false);
                    jlfVar.e();
                }
            } else if (motionEvent.getActionMasked() == 1 || ((motionEvent.getActionMasked() == 6 && motionEvent.getPointerCount() >= 2 && ((jlfVar.g1 == motionEvent.getPointerId(0) && jlfVar.h1 == motionEvent.getPointerId(1)) || (jlfVar.g1 == motionEvent.getPointerId(1) && jlfVar.h1 == motionEvent.getPointerId(0)))) || motionEvent.getActionMasked() == 3)) {
                getParent().requestDisallowInterceptTouchEvent(false);
                jlfVar.e();
            }
        } else {
            if (motionEvent.getActionMasked() == 0) {
                RectF rectF = nm.P;
                rectF.set(enfVar.getX(), enfVar.getY(), enfVar.getX() + enfVar.getMeasuredWidth(), enfVar.getY() + enfVar.getMeasuredHeight());
                rectF.inset(((enfVar.getMeasuredHeight() * enfVar.a0) - enfVar.getMeasuredHeight()) / 2.0f, ((enfVar.getMeasuredWidth() * enfVar.a0) - enfVar.getMeasuredWidth()) / 2.0f);
                boolean z = og5.t5;
                float f2 = rectF.top;
                if (!z) {
                    rectF.top = Math.max(f2, a.getCurrentActionBarHeight());
                    rectF.bottom = Math.min(rectF.bottom, enfVar.getMeasuredHeight() - nm.M(90.0f));
                } else {
                    rectF.top = Math.max(f2, a.getCurrentActionBarHeight());
                    rectF.right = Math.min(rectF.right, enfVar.getMeasuredWidth() - nm.M(90.0f));
                }
                boolean contains = rectF.contains(motionEvent.getX(), motionEvent.getY());
                jlfVar.k1 = contains;
                if (!contains) {
                    jlfVar.e();
                }
            }
            if (jlfVar.k1 && !jlfVar.d1 && motionEvent.getPointerCount() == 2) {
                jlfVar.a1 = (float) Math.hypot(motionEvent.getX(1) - motionEvent.getX(0), motionEvent.getY(1) - motionEvent.getY(0));
                float x4 = (motionEvent.getX(1) + motionEvent.getX(0)) / 2.0f;
                jlfVar.e1 = x4;
                jlfVar.Y0 = x4;
                float y4 = (motionEvent.getY(1) + motionEvent.getY(0)) / 2.0f;
                jlfVar.f1 = y4;
                jlfVar.Z0 = y4;
                jlfVar.i1 = 1.0f;
                jlfVar.g1 = motionEvent.getPointerId(0);
                jlfVar.h1 = motionEvent.getPointerId(1);
                jlfVar.d1 = true;
            }
        }
        jlfVar.s.invalidate();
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
                float f4 = jlfVar.w0;
                if (f3 < f4 * f4 && currentTimeMillis - this.d < 300 && currentTimeMillis - jlfVar.N0 > 300) {
                    jlfVar.N0 = System.currentTimeMillis();
                    if (jlfVar.F0) {
                        jlfVar.c(false);
                    } else if (jlfVar.C0) {
                        jlfVar.r(!jlfVar.A0);
                        jlfVar.t0 = jlfVar.s0;
                        if (!jlfVar.A0 && (unfVar = jlfVar.Q0) != null && unfVar.c0) {
                            unfVar.f(true);
                        }
                        jlfVar.y();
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
        if (!jlfVar.k1 && !this.c) {
            return false;
        }
        return true;
    }
}
