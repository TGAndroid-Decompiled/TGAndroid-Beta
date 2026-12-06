package defpackage;

import android.app.Activity;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;
public final class hsc extends FrameLayout {
    public float a;
    public float b;
    public boolean c;
    public long d;
    public final msc e;

    public hsc(msc mscVar, Activity activity) {
        super(activity);
        this.e = mscVar;
    }

    @Override
    public final boolean drawChild(android.graphics.Canvas r5, android.view.View r6, long r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hsc.drawChild(android.graphics.Canvas, android.view.View, long):boolean");
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        msc mscVar = this.e;
        xrc xrcVar = mscVar.T0;
        if (motionEvent.getActionMasked() == 1) {
            mscVar.E.b(false, false);
            mscVar.w.a();
            ul.r(xrcVar);
            if (mscVar.p0 == 3) {
                ul.f3(xrcVar, 10000L);
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        guc gucVar;
        wuc wucVar;
        msc mscVar = this.e;
        xrc xrcVar = mscVar.T0;
        if (motionEvent.getActionMasked() == 1) {
            mscVar.E.b(false, false);
            mscVar.w.a();
            ul.r(xrcVar);
            if (mscVar.p0 == 3) {
                ul.f3(xrcVar, 10000L);
            }
        }
        if (!mscVar.h1 && !mscVar.a1 && !mscVar.g1 && motionEvent.getActionMasked() != 0) {
            mscVar.e();
            return false;
        }
        if (motionEvent.getActionMasked() == 0) {
            mscVar.h1 = false;
            mscVar.a1 = false;
            mscVar.g1 = false;
        }
        if (mscVar.m0) {
            gucVar = mscVar.d0;
        } else {
            gucVar = mscVar.e0;
        }
        if (motionEvent.getActionMasked() != 0 && motionEvent.getActionMasked() != 5) {
            if (motionEvent.getActionMasked() == 2 && mscVar.a1) {
                int i = -1;
                int i2 = -1;
                for (int i3 = 0; i3 < motionEvent.getPointerCount(); i3++) {
                    if (mscVar.d1 == motionEvent.getPointerId(i3)) {
                        i = i3;
                    }
                    if (mscVar.e1 == motionEvent.getPointerId(i3)) {
                        i2 = i3;
                    }
                }
                if (i != -1 && i2 != -1) {
                    float hypot = ((float) Math.hypot(motionEvent.getX(i2) - motionEvent.getX(i), motionEvent.getY(i2) - motionEvent.getY(i))) / mscVar.X0;
                    mscVar.f1 = hypot;
                    if (hypot > 1.005f && !mscVar.g1) {
                        mscVar.X0 = (float) Math.hypot(motionEvent.getX(i2) - motionEvent.getX(i), motionEvent.getY(i2) - motionEvent.getY(i));
                        float x = (motionEvent.getX(i2) + motionEvent.getX(i)) / 2.0f;
                        mscVar.b1 = x;
                        mscVar.V0 = x;
                        float y = (motionEvent.getY(i2) + motionEvent.getY(i)) / 2.0f;
                        mscVar.c1 = y;
                        mscVar.W0 = y;
                        mscVar.f1 = 1.0f;
                        mscVar.Y0 = 0.0f;
                        mscVar.Z0 = 0.0f;
                        getParent().requestDisallowInterceptTouchEvent(true);
                        mscVar.g1 = true;
                        mscVar.a1 = true;
                    }
                    float x2 = motionEvent.getX(i);
                    float y2 = motionEvent.getY(i);
                    float x3 = mscVar.V0 - ((motionEvent.getX(i2) + x2) / 2.0f);
                    float y3 = mscVar.W0 - ((motionEvent.getY(i2) + y2) / 2.0f);
                    float f = mscVar.f1;
                    mscVar.Y0 = (-x3) / f;
                    mscVar.Z0 = (-y3) / f;
                    invalidate();
                } else {
                    getParent().requestDisallowInterceptTouchEvent(false);
                    mscVar.e();
                }
            } else if (motionEvent.getActionMasked() == 1 || ((motionEvent.getActionMasked() == 6 && motionEvent.getPointerCount() >= 2 && ((mscVar.d1 == motionEvent.getPointerId(0) && mscVar.e1 == motionEvent.getPointerId(1)) || (mscVar.d1 == motionEvent.getPointerId(1) && mscVar.e1 == motionEvent.getPointerId(0)))) || motionEvent.getActionMasked() == 3)) {
                getParent().requestDisallowInterceptTouchEvent(false);
                mscVar.e();
            }
        } else {
            if (motionEvent.getActionMasked() == 0) {
                RectF rectF = ul.P;
                rectF.set(gucVar.getX(), gucVar.getY(), gucVar.getX() + gucVar.getMeasuredWidth(), gucVar.getY() + gucVar.getMeasuredHeight());
                rectF.inset(((gucVar.getMeasuredHeight() * gucVar.U) - gucVar.getMeasuredHeight()) / 2.0f, ((gucVar.getMeasuredWidth() * gucVar.U) - gucVar.getMeasuredWidth()) / 2.0f);
                boolean z = td5.q5;
                float f2 = rectF.top;
                if (!z) {
                    rectF.top = Math.max(f2, a.getCurrentActionBarHeight());
                    rectF.bottom = Math.min(rectF.bottom, gucVar.getMeasuredHeight() - ul.M(90.0f));
                } else {
                    rectF.top = Math.max(f2, a.getCurrentActionBarHeight());
                    rectF.right = Math.min(rectF.right, gucVar.getMeasuredWidth() - ul.M(90.0f));
                }
                boolean contains = rectF.contains(motionEvent.getX(), motionEvent.getY());
                mscVar.h1 = contains;
                if (!contains) {
                    mscVar.e();
                }
            }
            if (mscVar.h1 && !mscVar.a1 && motionEvent.getPointerCount() == 2) {
                mscVar.X0 = (float) Math.hypot(motionEvent.getX(1) - motionEvent.getX(0), motionEvent.getY(1) - motionEvent.getY(0));
                float x4 = (motionEvent.getX(1) + motionEvent.getX(0)) / 2.0f;
                mscVar.b1 = x4;
                mscVar.V0 = x4;
                float y4 = (motionEvent.getY(1) + motionEvent.getY(0)) / 2.0f;
                mscVar.c1 = y4;
                mscVar.W0 = y4;
                mscVar.f1 = 1.0f;
                mscVar.d1 = motionEvent.getPointerId(0);
                mscVar.e1 = motionEvent.getPointerId(1);
                mscVar.a1 = true;
            }
        }
        mscVar.s.invalidate();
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
                float f4 = mscVar.t0;
                if (f3 < f4 * f4 && currentTimeMillis - this.d < 300 && currentTimeMillis - mscVar.K0 > 300) {
                    mscVar.K0 = System.currentTimeMillis();
                    if (mscVar.C0) {
                        mscVar.c(false);
                    } else if (mscVar.z0) {
                        mscVar.r(!mscVar.x0);
                        mscVar.q0 = mscVar.p0;
                        if (!mscVar.x0 && (wucVar = mscVar.N0) != null && wucVar.W) {
                            wucVar.f(true);
                        }
                        mscVar.y();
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
        if (!mscVar.h1 && !this.c) {
            return false;
        }
        return true;
    }
}
