package defpackage;

import android.app.Activity;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;
public final class tqe extends FrameLayout {
    public float a;
    public float b;
    public boolean c;
    public long d;
    public final yqe e;

    public tqe(yqe yqeVar, Activity activity) {
        super(activity);
        this.e = yqeVar;
    }

    @Override
    public final boolean drawChild(android.graphics.Canvas r5, android.view.View r6, long r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tqe.drawChild(android.graphics.Canvas, android.view.View, long):boolean");
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        yqe yqeVar = this.e;
        jqe jqeVar = yqeVar.W0;
        if (motionEvent.getActionMasked() == 1) {
            yqeVar.H.b(false, false);
            yqeVar.w.a();
            an.r(jqeVar);
            if (yqeVar.s0 == 3) {
                an.i3(jqeVar, 10000L);
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        xse xseVar;
        nte nteVar;
        yqe yqeVar = this.e;
        jqe jqeVar = yqeVar.W0;
        if (motionEvent.getActionMasked() == 1) {
            yqeVar.H.b(false, false);
            yqeVar.w.a();
            an.r(jqeVar);
            if (yqeVar.s0 == 3) {
                an.i3(jqeVar, 10000L);
            }
        }
        if (!yqeVar.k1 && !yqeVar.d1 && !yqeVar.j1 && motionEvent.getActionMasked() != 0) {
            yqeVar.e();
            return false;
        }
        if (motionEvent.getActionMasked() == 0) {
            yqeVar.k1 = false;
            yqeVar.d1 = false;
            yqeVar.j1 = false;
        }
        if (yqeVar.p0) {
            xseVar = yqeVar.g0;
        } else {
            xseVar = yqeVar.h0;
        }
        if (motionEvent.getActionMasked() != 0 && motionEvent.getActionMasked() != 5) {
            if (motionEvent.getActionMasked() == 2 && yqeVar.d1) {
                int i = -1;
                int i2 = -1;
                for (int i3 = 0; i3 < motionEvent.getPointerCount(); i3++) {
                    if (yqeVar.g1 == motionEvent.getPointerId(i3)) {
                        i = i3;
                    }
                    if (yqeVar.h1 == motionEvent.getPointerId(i3)) {
                        i2 = i3;
                    }
                }
                if (i != -1 && i2 != -1) {
                    float hypot = ((float) Math.hypot(motionEvent.getX(i2) - motionEvent.getX(i), motionEvent.getY(i2) - motionEvent.getY(i))) / yqeVar.a1;
                    yqeVar.i1 = hypot;
                    if (hypot > 1.005f && !yqeVar.j1) {
                        yqeVar.a1 = (float) Math.hypot(motionEvent.getX(i2) - motionEvent.getX(i), motionEvent.getY(i2) - motionEvent.getY(i));
                        float x = (motionEvent.getX(i2) + motionEvent.getX(i)) / 2.0f;
                        yqeVar.e1 = x;
                        yqeVar.Y0 = x;
                        float y = (motionEvent.getY(i2) + motionEvent.getY(i)) / 2.0f;
                        yqeVar.f1 = y;
                        yqeVar.Z0 = y;
                        yqeVar.i1 = 1.0f;
                        yqeVar.b1 = 0.0f;
                        yqeVar.c1 = 0.0f;
                        getParent().requestDisallowInterceptTouchEvent(true);
                        yqeVar.j1 = true;
                        yqeVar.d1 = true;
                    }
                    float x2 = motionEvent.getX(i);
                    float y2 = motionEvent.getY(i);
                    float x3 = yqeVar.Y0 - ((motionEvent.getX(i2) + x2) / 2.0f);
                    float y3 = yqeVar.Z0 - ((motionEvent.getY(i2) + y2) / 2.0f);
                    float f = yqeVar.i1;
                    yqeVar.b1 = (-x3) / f;
                    yqeVar.c1 = (-y3) / f;
                    invalidate();
                } else {
                    getParent().requestDisallowInterceptTouchEvent(false);
                    yqeVar.e();
                }
            } else if (motionEvent.getActionMasked() == 1 || ((motionEvent.getActionMasked() == 6 && motionEvent.getPointerCount() >= 2 && ((yqeVar.g1 == motionEvent.getPointerId(0) && yqeVar.h1 == motionEvent.getPointerId(1)) || (yqeVar.g1 == motionEvent.getPointerId(1) && yqeVar.h1 == motionEvent.getPointerId(0)))) || motionEvent.getActionMasked() == 3)) {
                getParent().requestDisallowInterceptTouchEvent(false);
                yqeVar.e();
            }
        } else {
            if (motionEvent.getActionMasked() == 0) {
                RectF rectF = an.P;
                rectF.set(xseVar.getX(), xseVar.getY(), xseVar.getX() + xseVar.getMeasuredWidth(), xseVar.getY() + xseVar.getMeasuredHeight());
                rectF.inset(((xseVar.getMeasuredHeight() * xseVar.a0) - xseVar.getMeasuredHeight()) / 2.0f, ((xseVar.getMeasuredWidth() * xseVar.a0) - xseVar.getMeasuredWidth()) / 2.0f);
                boolean z = pl5.t5;
                float f2 = rectF.top;
                if (!z) {
                    rectF.top = Math.max(f2, a.getCurrentActionBarHeight());
                    rectF.bottom = Math.min(rectF.bottom, xseVar.getMeasuredHeight() - an.M(90.0f));
                } else {
                    rectF.top = Math.max(f2, a.getCurrentActionBarHeight());
                    rectF.right = Math.min(rectF.right, xseVar.getMeasuredWidth() - an.M(90.0f));
                }
                boolean contains = rectF.contains(motionEvent.getX(), motionEvent.getY());
                yqeVar.k1 = contains;
                if (!contains) {
                    yqeVar.e();
                }
            }
            if (yqeVar.k1 && !yqeVar.d1 && motionEvent.getPointerCount() == 2) {
                yqeVar.a1 = (float) Math.hypot(motionEvent.getX(1) - motionEvent.getX(0), motionEvent.getY(1) - motionEvent.getY(0));
                float x4 = (motionEvent.getX(1) + motionEvent.getX(0)) / 2.0f;
                yqeVar.e1 = x4;
                yqeVar.Y0 = x4;
                float y4 = (motionEvent.getY(1) + motionEvent.getY(0)) / 2.0f;
                yqeVar.f1 = y4;
                yqeVar.Z0 = y4;
                yqeVar.i1 = 1.0f;
                yqeVar.g1 = motionEvent.getPointerId(0);
                yqeVar.h1 = motionEvent.getPointerId(1);
                yqeVar.d1 = true;
            }
        }
        yqeVar.s.invalidate();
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
                float f4 = yqeVar.w0;
                if (f3 < f4 * f4 && currentTimeMillis - this.d < 300 && currentTimeMillis - yqeVar.N0 > 300) {
                    yqeVar.N0 = System.currentTimeMillis();
                    if (yqeVar.F0) {
                        yqeVar.c(false);
                    } else if (yqeVar.C0) {
                        yqeVar.r(!yqeVar.A0);
                        yqeVar.t0 = yqeVar.s0;
                        if (!yqeVar.A0 && (nteVar = yqeVar.Q0) != null && nteVar.c0) {
                            nteVar.f(true);
                        }
                        yqeVar.y();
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
        if (!yqeVar.k1 && !this.c) {
            return false;
        }
        return true;
    }
}
