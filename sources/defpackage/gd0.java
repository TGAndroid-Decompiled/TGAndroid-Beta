package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class gd0 extends uwa {
    public final ua9 a0;
    public final qd0 b0;
    public boolean c0;
    public boolean d0;
    public float e0;
    public float f0;
    public final qd0 g0;

    public gd0(qd0 qd0Var, Context context) {
        super(context, null);
        this.g0 = qd0Var;
        this.b0 = qd0Var;
        this.a0 = new ua9((byte) 3);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        gva gvaVar;
        gva gvaVar2;
        d65 d65Var;
        gva gvaVar3;
        int save = canvas.save();
        super.dispatchDraw(canvas);
        qd0 qd0Var = this.g0;
        if (!qd0Var.W) {
            float f2 = qd0Var.Q;
            Paint paint = qd0Var.R;
            if (f2 > 0.0f) {
                paint.setColor(qd0Var.getThemedColor(yle.U6));
                paint.setAlpha((int) (qd0Var.Q * 255.0f));
                float measuredWidth = getMeasuredWidth();
                gvaVar3 = ((e) qd0Var).simpleActionBar;
                canvas.drawRect(0.0f, 0.0f, measuredWidth, gvaVar3.getMeasuredHeight(), paint);
            }
            if (!qd0Var.h) {
                canvas.save();
                float x = qd0Var.a.getX() + qd0Var.r.getX();
                float y = qd0Var.a.getY() + qd0Var.r.getY();
                int i = qd0Var.d - qd0Var.c;
                float V1 = nm.V1(y, nm.m + ((a.getCurrentActionBarHeight() - qd0Var.c) >> 1), qd0Var.Q);
                canvas.translate(x, V1);
                qd0Var.a.draw(canvas);
                hd0 hd0Var = qd0Var.a;
                qd0 qd0Var2 = hd0Var.S;
                hd0Var.J = x;
                hd0Var.K = V1;
                float f3 = hd0Var.s.c;
                if (hd0Var.L != x || hd0Var.M != V1 || hd0Var.N != hd0Var.H || hd0Var.O != hd0Var.y || hd0Var.P != f3 || hd0Var.Q != hd0Var.f || hd0Var.R != hd0Var.h) {
                    hd0Var.L = x;
                    hd0Var.M = V1;
                    hd0Var.N = hd0Var.H;
                    hd0Var.O = hd0Var.y;
                    hd0Var.P = f3;
                    hd0Var.Q = hd0Var.f;
                    hd0Var.R = hd0Var.h;
                    d65Var = ((e) qd0Var2).glassEngine;
                    d65Var.g();
                }
                qd0Var2.C0();
                RectF rectF = nm.P;
                float f4 = i / 2.0f;
                rectF.set(x, V1 - (qd0Var.I * f4), qd0Var.a.getMeasuredWidth() + x, (f4 * qd0Var.I) + qd0Var.a.getMeasuredHeight() + V1);
                hd0 hd0Var2 = qd0Var.a;
                float f5 = x + hd0Var2.H;
                float f6 = V1 + hd0Var2.I;
                qc1 qc1Var = qd0Var.N;
                float f7 = hd0Var2.y;
                qc1Var.getClass();
                rectF.set((int) (f5 - f7), (int) (f6 - f7), (int) (f5 + f7), (int) (f6 + f7));
                qc1Var.i = false;
                qc1Var.c = 0;
                qc1Var.a(rectF);
                canvas.restore();
            }
            canvas.restoreToCount(save);
            if (qd0Var.e.getVisibility() == 0) {
                f = qd0Var.e.getAlpha();
            } else {
                f = 0.0f;
            }
            float f8 = 1.0f - f;
            if (f8 > 0.0f && !qd0Var.h) {
                int i2 = (f8 > 1.0f ? 1 : (f8 == 1.0f ? 0 : -1));
                if (i2 < 0) {
                    float measuredWidth2 = getMeasuredWidth();
                    gvaVar2 = ((e) qd0Var).simpleActionBar;
                    canvas.saveLayerAlpha(0.0f, 0.0f, measuredWidth2, gvaVar2.getBottom(), (int) (f8 * 255.0f));
                }
                gvaVar = ((e) qd0Var).simpleActionBar;
                super.drawChild(canvas, gvaVar, getDrawingTime());
                if (i2 < 0) {
                    canvas.restore();
                }
            }
        }
        if (qd0Var.f) {
            invalidate();
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        gva gvaVar;
        qd0 qd0Var = this.g0;
        gvaVar = ((e) qd0Var).simpleActionBar;
        if (view == gvaVar && !qd0Var.W) {
            return false;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final int getNestedScrollAxes() {
        return this.a0.b();
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.g0.Q == 0.0f) {
            return false;
        }
        return onTouchEvent(motionEvent);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        boolean z;
        boolean z2;
        int i3;
        float f;
        gva gvaVar;
        J();
        if (View.MeasureSpec.getSize(i) > View.MeasureSpec.getSize(i2) + this.f) {
            z = true;
        } else {
            z = false;
        }
        qd0 qd0Var = this.g0;
        float f2 = 0.0f;
        if (z != qd0Var.W) {
            qd0Var.W = z;
            nm.F2(qd0Var.a);
            nm.Z2(qd0Var.getParentActivity(), qd0Var.getClassGuid());
            if (qd0Var.W) {
                qd0Var.x0(false, 0.0f);
                qd0Var.a.setExpanded(false);
                addView(qd0Var.a, 0, euh.c(-1.0f, -1));
            } else {
                qd0Var.r.addView(qd0Var.a, 0, euh.c(-2.0f, -1));
            }
            nm.a3(qd0Var.getParentActivity(), qd0Var.getClassGuid());
        }
        if (qd0Var.W) {
            int size = (int) (View.MeasureSpec.getSize(i) * 0.55f);
            ((ViewGroup.MarginLayoutParams) qd0Var.r.getLayoutParams()).bottomMargin = 0;
            ((ViewGroup.MarginLayoutParams) qd0Var.r.getLayoutParams()).leftMargin = (int) (View.MeasureSpec.getSize(i) * 0.45f);
            ((ViewGroup.MarginLayoutParams) qd0Var.a.getLayoutParams()).rightMargin = size;
            ((ViewGroup.MarginLayoutParams) qd0Var.y.getLayoutParams()).rightMargin = nm.M(16.0f) + size;
            ((ViewGroup.MarginLayoutParams) qd0Var.Y.getLayoutParams()).topMargin = 0;
            ((ViewGroup.MarginLayoutParams) qd0Var.X.getLayoutParams()).topMargin = nm.M(10.0f);
        } else {
            ((ViewGroup.MarginLayoutParams) qd0Var.r.getLayoutParams()).bottomMargin = nm.M(64.0f);
            ((ViewGroup.MarginLayoutParams) qd0Var.r.getLayoutParams()).leftMargin = 0;
            ((ViewGroup.MarginLayoutParams) qd0Var.a.getLayoutParams()).rightMargin = 0;
            ((ViewGroup.MarginLayoutParams) qd0Var.y.getLayoutParams()).rightMargin = nm.M(16.0f);
            ((ViewGroup.MarginLayoutParams) qd0Var.Y.getLayoutParams()).topMargin = nm.M(10.0f);
            ((ViewGroup.MarginLayoutParams) qd0Var.X.getLayoutParams()).topMargin = nm.M(18.0f);
        }
        boolean z3 = qd0Var.O;
        if (this.f >= nm.M(20.0f)) {
            z2 = true;
        } else {
            z2 = false;
        }
        qd0Var.O = z2;
        if (z3 != z2) {
            super.onMeasure(i, i2);
            if (qd0Var.O) {
                gvaVar = ((e) qd0Var).simpleActionBar;
                i3 = nm.M(8.0f) + gvaVar.getMeasuredHeight() + (-qd0Var.b.getTop());
            } else {
                i3 = 0;
            }
            mme mmeVar = qd0Var.r;
            mmeVar.setTranslationY((mmeVar.getTranslationY() + ((ViewGroup.MarginLayoutParams) qd0Var.r.getLayoutParams()).topMargin) - i3);
            ((ViewGroup.MarginLayoutParams) qd0Var.r.getLayoutParams()).topMargin = i3;
            boolean z4 = qd0Var.O;
            if (!qd0Var.W) {
                float f3 = qd0Var.Q;
                if (z4) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                qd0Var.P = ValueAnimator.ofFloat(f3, f);
                float f4 = ((qd0Var.d - qd0Var.c) - nm.m) * qd0Var.I;
                if (z4) {
                    qd0Var.a.setExpanded(false);
                    f4 = qd0Var.r.getTranslationY();
                } else {
                    f2 = qd0Var.r.getTranslationY();
                }
                if (qd0Var.J && !z4) {
                    qd0Var.a.setExpanded(true);
                } else {
                    qd0Var.J = false;
                }
                qd0Var.P.addUpdateListener(new kd0(qd0Var, f4, f2, z4));
                qd0Var.P.addListener(new ed0(qd0Var, (byte) 1));
                qd0Var.P.setDuration(250L);
                qd0Var.P.setInterpolator(ib.w);
                qd0Var.P.start();
            }
        }
        super.onMeasure(i, i2);
        qd0Var.c = qd0Var.a.getMeasuredHeight();
        qd0Var.d = qd0Var.a.getMeasuredWidth();
    }

    @Override
    public final boolean onNestedFling(View view, float f, float f2, boolean z) {
        return false;
    }

    @Override
    public final boolean onNestedPreFling(View view, float f, float f2) {
        return false;
    }

    @Override
    public final void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
        qd0 qd0Var = this.b0;
        if (qd0Var.Q <= 0.0f && !qd0Var.W && i2 > 0 && qd0Var.I > 0.0f) {
            qd0Var.s0();
            qd0Var.x0(true, Utilities.i(qd0Var.I - (i2 / qd0Var.d), 1.0f, 0.0f));
            iArr[1] = i2;
        }
    }

    @Override
    public final void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        qd0 qd0Var = this.b0;
        if (qd0Var.Q <= 0.0f && !qd0Var.W && i4 != 0) {
            qd0Var.s0();
            qd0Var.x0(true, Utilities.i(qd0Var.I - (i4 / qd0Var.d), 1.0f, 0.0f));
        }
    }

    @Override
    public final void onNestedScrollAccepted(View view, View view2, int i) {
        this.a0.b = i;
        this.b0.s0();
    }

    @Override
    public final boolean onStartNestedScroll(View view, View view2, int i) {
        qd0 qd0Var = this.b0;
        if (qd0Var.Q <= 0.0f && !qd0Var.W) {
            return true;
        }
        return false;
    }

    @Override
    public final void onStopNestedScroll(View view) {
        boolean z;
        this.a0.b = 0;
        qd0 qd0Var = this.b0;
        if (qd0Var.I > 0.5f) {
            z = true;
        } else {
            z = false;
        }
        qd0Var.v0(z, false, false);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        boolean z2;
        qd0 qd0Var = this.g0;
        if (!qd0Var.N.b(motionEvent)) {
            if (!qd0Var.W) {
                if (motionEvent.getAction() == 0) {
                    jd0 jd0Var = qd0Var.b;
                    Rect rect = nm.Q;
                    jd0Var.getHitRect(rect);
                    rect.offset(0, (int) qd0Var.r.getY());
                    if (qd0Var.Q == 0.0f && !rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        this.c0 = true;
                        motionEvent.getX();
                        this.f0 = motionEvent.getY();
                    }
                } else if (motionEvent.getAction() == 2 && ((z2 = this.c0) || this.d0)) {
                    float f = this.f0;
                    if (z2) {
                        if (Math.abs(f - motionEvent.getY()) > nm.e) {
                            this.c0 = false;
                            this.d0 = true;
                            this.e0 = qd0Var.I;
                            motionEvent.getX();
                            this.f0 = motionEvent.getY();
                        }
                    } else {
                        qd0Var.x0(true, Utilities.i(((-(f - motionEvent.getY())) / qd0Var.d) + this.e0, 1.0f, 0.0f));
                    }
                } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    if (this.d0) {
                        if (qd0Var.I > 0.5f) {
                            z = true;
                        } else {
                            z = false;
                        }
                        qd0Var.v0(z, false, false);
                    }
                    this.c0 = false;
                    this.d0 = false;
                }
            }
            if (!this.d0 && !super.onTouchEvent(motionEvent) && !this.c0) {
                return false;
            }
        }
        return true;
    }
}
