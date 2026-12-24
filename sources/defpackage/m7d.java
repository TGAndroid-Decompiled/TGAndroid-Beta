package defpackage;

import android.app.Activity;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;
public final class m7d extends FrameLayout {
    public float a;
    public float b;
    public boolean c;
    public long d;
    public final r7d e;

    public m7d(r7d r7dVar, Activity activity) {
        super(activity);
        this.e = r7dVar;
    }

    @Override
    public final boolean drawChild(android.graphics.Canvas r5, android.view.View r6, long r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m7d.drawChild(android.graphics.Canvas, android.view.View, long):boolean");
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        r7d r7dVar = this.e;
        c7d c7dVar = r7dVar.W0;
        if (motionEvent.getActionMasked() == 1) {
            r7dVar.H.b(false, false);
            r7dVar.w.a();
            cn.r(c7dVar);
            if (r7dVar.s0 == 3) {
                cn.h3(c7dVar, 10000L);
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        r9d r9dVar;
        had hadVar;
        r7d r7dVar = this.e;
        c7d c7dVar = r7dVar.W0;
        if (motionEvent.getActionMasked() == 1) {
            r7dVar.H.b(false, false);
            r7dVar.w.a();
            cn.r(c7dVar);
            if (r7dVar.s0 == 3) {
                cn.h3(c7dVar, 10000L);
            }
        }
        if (!r7dVar.k1 && !r7dVar.d1 && !r7dVar.j1 && motionEvent.getActionMasked() != 0) {
            r7dVar.e();
            return false;
        }
        if (motionEvent.getActionMasked() == 0) {
            r7dVar.k1 = false;
            r7dVar.d1 = false;
            r7dVar.j1 = false;
        }
        if (r7dVar.p0) {
            r9dVar = r7dVar.g0;
        } else {
            r9dVar = r7dVar.h0;
        }
        if (motionEvent.getActionMasked() != 0 && motionEvent.getActionMasked() != 5) {
            if (motionEvent.getActionMasked() == 2 && r7dVar.d1) {
                int i = -1;
                int i2 = -1;
                for (int i3 = 0; i3 < motionEvent.getPointerCount(); i3++) {
                    if (r7dVar.g1 == motionEvent.getPointerId(i3)) {
                        i = i3;
                    }
                    if (r7dVar.h1 == motionEvent.getPointerId(i3)) {
                        i2 = i3;
                    }
                }
                if (i != -1 && i2 != -1) {
                    float hypot = ((float) Math.hypot(motionEvent.getX(i2) - motionEvent.getX(i), motionEvent.getY(i2) - motionEvent.getY(i))) / r7dVar.a1;
                    r7dVar.i1 = hypot;
                    if (hypot > 1.005f && !r7dVar.j1) {
                        r7dVar.a1 = (float) Math.hypot(motionEvent.getX(i2) - motionEvent.getX(i), motionEvent.getY(i2) - motionEvent.getY(i));
                        float x = (motionEvent.getX(i2) + motionEvent.getX(i)) / 2.0f;
                        r7dVar.e1 = x;
                        r7dVar.Y0 = x;
                        float y = (motionEvent.getY(i2) + motionEvent.getY(i)) / 2.0f;
                        r7dVar.f1 = y;
                        r7dVar.Z0 = y;
                        r7dVar.i1 = 1.0f;
                        r7dVar.b1 = 0.0f;
                        r7dVar.c1 = 0.0f;
                        getParent().requestDisallowInterceptTouchEvent(true);
                        r7dVar.j1 = true;
                        r7dVar.d1 = true;
                    }
                    float x2 = motionEvent.getX(i);
                    float y2 = motionEvent.getY(i);
                    float x3 = r7dVar.Y0 - ((motionEvent.getX(i2) + x2) / 2.0f);
                    float y3 = r7dVar.Z0 - ((motionEvent.getY(i2) + y2) / 2.0f);
                    float f = r7dVar.i1;
                    r7dVar.b1 = (-x3) / f;
                    r7dVar.c1 = (-y3) / f;
                    invalidate();
                } else {
                    getParent().requestDisallowInterceptTouchEvent(false);
                    r7dVar.e();
                }
            } else if (motionEvent.getActionMasked() == 1 || ((motionEvent.getActionMasked() == 6 && motionEvent.getPointerCount() >= 2 && ((r7dVar.g1 == motionEvent.getPointerId(0) && r7dVar.h1 == motionEvent.getPointerId(1)) || (r7dVar.g1 == motionEvent.getPointerId(1) && r7dVar.h1 == motionEvent.getPointerId(0)))) || motionEvent.getActionMasked() == 3)) {
                getParent().requestDisallowInterceptTouchEvent(false);
                r7dVar.e();
            }
        } else {
            if (motionEvent.getActionMasked() == 0) {
                RectF rectF = cn.P;
                rectF.set(r9dVar.getX(), r9dVar.getY(), r9dVar.getX() + r9dVar.getMeasuredWidth(), r9dVar.getY() + r9dVar.getMeasuredHeight());
                rectF.inset(((r9dVar.getMeasuredHeight() * r9dVar.a0) - r9dVar.getMeasuredHeight()) / 2.0f, ((r9dVar.getMeasuredWidth() * r9dVar.a0) - r9dVar.getMeasuredWidth()) / 2.0f);
                boolean z = yl5.t5;
                float f2 = rectF.top;
                if (!z) {
                    rectF.top = Math.max(f2, a.getCurrentActionBarHeight());
                    rectF.bottom = Math.min(rectF.bottom, r9dVar.getMeasuredHeight() - cn.M(90.0f));
                } else {
                    rectF.top = Math.max(f2, a.getCurrentActionBarHeight());
                    rectF.right = Math.min(rectF.right, r9dVar.getMeasuredWidth() - cn.M(90.0f));
                }
                boolean contains = rectF.contains(motionEvent.getX(), motionEvent.getY());
                r7dVar.k1 = contains;
                if (!contains) {
                    r7dVar.e();
                }
            }
            if (r7dVar.k1 && !r7dVar.d1 && motionEvent.getPointerCount() == 2) {
                r7dVar.a1 = (float) Math.hypot(motionEvent.getX(1) - motionEvent.getX(0), motionEvent.getY(1) - motionEvent.getY(0));
                float x4 = (motionEvent.getX(1) + motionEvent.getX(0)) / 2.0f;
                r7dVar.e1 = x4;
                r7dVar.Y0 = x4;
                float y4 = (motionEvent.getY(1) + motionEvent.getY(0)) / 2.0f;
                r7dVar.f1 = y4;
                r7dVar.Z0 = y4;
                r7dVar.i1 = 1.0f;
                r7dVar.g1 = motionEvent.getPointerId(0);
                r7dVar.h1 = motionEvent.getPointerId(1);
                r7dVar.d1 = true;
            }
        }
        r7dVar.s.invalidate();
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
                float f4 = r7dVar.w0;
                if (f3 < f4 * f4 && currentTimeMillis - this.d < 300 && currentTimeMillis - r7dVar.N0 > 300) {
                    r7dVar.N0 = System.currentTimeMillis();
                    if (r7dVar.F0) {
                        r7dVar.c(false);
                    } else if (r7dVar.C0) {
                        r7dVar.r(!r7dVar.A0);
                        r7dVar.t0 = r7dVar.s0;
                        if (!r7dVar.A0 && (hadVar = r7dVar.Q0) != null && hadVar.c0) {
                            hadVar.f(true);
                        }
                        r7dVar.y();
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
        if (!r7dVar.k1 && !this.c) {
            return false;
        }
        return true;
    }
}
