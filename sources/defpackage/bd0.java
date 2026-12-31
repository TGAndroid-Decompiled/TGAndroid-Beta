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
public final class bd0 extends cqa {
    public final n59 a0;
    public final ld0 b0;
    public boolean c0;
    public boolean d0;
    public float e0;
    public float f0;
    public final ld0 g0;

    public bd0(ld0 ld0Var, Context context) {
        super(context, null);
        this.g0 = ld0Var;
        this.b0 = ld0Var;
        this.a0 = new n59((byte) 3);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        poa poaVar;
        poa poaVar2;
        j35 j35Var;
        poa poaVar3;
        int save = canvas.save();
        super.dispatchDraw(canvas);
        ld0 ld0Var = this.g0;
        if (!ld0Var.W) {
            float f2 = ld0Var.Q;
            Paint paint = ld0Var.R;
            if (f2 > 0.0f) {
                paint.setColor(ld0Var.getThemedColor(ave.U6));
                paint.setAlpha((int) (ld0Var.Q * 255.0f));
                float measuredWidth = getMeasuredWidth();
                poaVar3 = ((e) ld0Var).simpleActionBar;
                canvas.drawRect(0.0f, 0.0f, measuredWidth, poaVar3.getMeasuredHeight(), paint);
            }
            if (!ld0Var.h) {
                canvas.save();
                float x = ld0Var.a.getX() + ld0Var.r.getX();
                float y = ld0Var.a.getY() + ld0Var.r.getY();
                int i = ld0Var.d - ld0Var.c;
                float V1 = pm.V1(y, pm.m + ((a.getCurrentActionBarHeight() - ld0Var.c) >> 1), ld0Var.Q);
                canvas.translate(x, V1);
                ld0Var.a.draw(canvas);
                cd0 cd0Var = ld0Var.a;
                ld0 ld0Var2 = cd0Var.S;
                cd0Var.J = x;
                cd0Var.K = V1;
                float f3 = cd0Var.s.c;
                if (cd0Var.L != x || cd0Var.M != V1 || cd0Var.N != cd0Var.H || cd0Var.O != cd0Var.y || cd0Var.P != f3 || cd0Var.Q != cd0Var.f || cd0Var.R != cd0Var.h) {
                    cd0Var.L = x;
                    cd0Var.M = V1;
                    cd0Var.N = cd0Var.H;
                    cd0Var.O = cd0Var.y;
                    cd0Var.P = f3;
                    cd0Var.Q = cd0Var.f;
                    cd0Var.R = cd0Var.h;
                    j35Var = ((e) ld0Var2).glassEngine;
                    j35Var.g();
                }
                ld0Var2.B0();
                RectF rectF = pm.P;
                float f4 = i / 2.0f;
                rectF.set(x, V1 - (ld0Var.I * f4), ld0Var.a.getMeasuredWidth() + x, (f4 * ld0Var.I) + ld0Var.a.getMeasuredHeight() + V1);
                cd0 cd0Var2 = ld0Var.a;
                float f5 = x + cd0Var2.H;
                float f6 = V1 + cd0Var2.I;
                bc1 bc1Var = ld0Var.N;
                float f7 = cd0Var2.y;
                bc1Var.getClass();
                rectF.set((int) (f5 - f7), (int) (f6 - f7), (int) (f5 + f7), (int) (f6 + f7));
                bc1Var.i = false;
                bc1Var.c = 0;
                bc1Var.a(rectF);
                canvas.restore();
            }
            canvas.restoreToCount(save);
            if (ld0Var.e.getVisibility() == 0) {
                f = ld0Var.e.getAlpha();
            } else {
                f = 0.0f;
            }
            float f8 = 1.0f - f;
            if (f8 > 0.0f && !ld0Var.h) {
                int i2 = (f8 > 1.0f ? 1 : (f8 == 1.0f ? 0 : -1));
                if (i2 < 0) {
                    float measuredWidth2 = getMeasuredWidth();
                    poaVar2 = ((e) ld0Var).simpleActionBar;
                    canvas.saveLayerAlpha(0.0f, 0.0f, measuredWidth2, poaVar2.getBottom(), (int) (f8 * 255.0f));
                }
                poaVar = ((e) ld0Var).simpleActionBar;
                super.drawChild(canvas, poaVar, getDrawingTime());
                if (i2 < 0) {
                    canvas.restore();
                }
            }
        }
        if (ld0Var.f) {
            invalidate();
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        poa poaVar;
        ld0 ld0Var = this.g0;
        poaVar = ((e) ld0Var).simpleActionBar;
        if (view == poaVar && !ld0Var.W) {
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
        poa poaVar;
        J();
        if (View.MeasureSpec.getSize(i) > View.MeasureSpec.getSize(i2) + this.f) {
            z = true;
        } else {
            z = false;
        }
        ld0 ld0Var = this.g0;
        float f2 = 0.0f;
        if (z != ld0Var.W) {
            ld0Var.W = z;
            pm.F2(ld0Var.a);
            pm.Z2(ld0Var.getParentActivity(), ld0Var.getClassGuid());
            if (ld0Var.W) {
                ld0Var.w0(false, 0.0f);
                ld0Var.a.setExpanded(false);
                addView(ld0Var.a, 0, g2i.c(-1.0f, -1));
            } else {
                ld0Var.r.addView(ld0Var.a, 0, g2i.c(-2.0f, -1));
            }
            pm.a3(ld0Var.getParentActivity(), ld0Var.getClassGuid());
        }
        if (ld0Var.W) {
            int size = (int) (View.MeasureSpec.getSize(i) * 0.55f);
            ((ViewGroup.MarginLayoutParams) ld0Var.r.getLayoutParams()).bottomMargin = 0;
            ((ViewGroup.MarginLayoutParams) ld0Var.r.getLayoutParams()).leftMargin = (int) (View.MeasureSpec.getSize(i) * 0.45f);
            ((ViewGroup.MarginLayoutParams) ld0Var.a.getLayoutParams()).rightMargin = size;
            ((ViewGroup.MarginLayoutParams) ld0Var.y.getLayoutParams()).rightMargin = pm.M(16.0f) + size;
            ((ViewGroup.MarginLayoutParams) ld0Var.Y.getLayoutParams()).topMargin = 0;
            ((ViewGroup.MarginLayoutParams) ld0Var.X.getLayoutParams()).topMargin = pm.M(10.0f);
        } else {
            ((ViewGroup.MarginLayoutParams) ld0Var.r.getLayoutParams()).bottomMargin = pm.M(64.0f);
            ((ViewGroup.MarginLayoutParams) ld0Var.r.getLayoutParams()).leftMargin = 0;
            ((ViewGroup.MarginLayoutParams) ld0Var.a.getLayoutParams()).rightMargin = 0;
            ((ViewGroup.MarginLayoutParams) ld0Var.y.getLayoutParams()).rightMargin = pm.M(16.0f);
            ((ViewGroup.MarginLayoutParams) ld0Var.Y.getLayoutParams()).topMargin = pm.M(10.0f);
            ((ViewGroup.MarginLayoutParams) ld0Var.X.getLayoutParams()).topMargin = pm.M(18.0f);
        }
        boolean z3 = ld0Var.O;
        if (this.f >= pm.M(20.0f)) {
            z2 = true;
        } else {
            z2 = false;
        }
        ld0Var.O = z2;
        if (z3 != z2) {
            super.onMeasure(i, i2);
            if (ld0Var.O) {
                poaVar = ((e) ld0Var).simpleActionBar;
                i3 = pm.M(8.0f) + poaVar.getMeasuredHeight() + (-ld0Var.b.getTop());
            } else {
                i3 = 0;
            }
            nve nveVar = ld0Var.r;
            nveVar.setTranslationY((nveVar.getTranslationY() + ((ViewGroup.MarginLayoutParams) ld0Var.r.getLayoutParams()).topMargin) - i3);
            ((ViewGroup.MarginLayoutParams) ld0Var.r.getLayoutParams()).topMargin = i3;
            boolean z4 = ld0Var.O;
            if (!ld0Var.W) {
                float f3 = ld0Var.Q;
                if (z4) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                ld0Var.P = ValueAnimator.ofFloat(f3, f);
                float f4 = ((ld0Var.d - ld0Var.c) - pm.m) * ld0Var.I;
                if (z4) {
                    ld0Var.a.setExpanded(false);
                    f4 = ld0Var.r.getTranslationY();
                } else {
                    f2 = ld0Var.r.getTranslationY();
                }
                if (ld0Var.J && !z4) {
                    ld0Var.a.setExpanded(true);
                } else {
                    ld0Var.J = false;
                }
                ld0Var.P.addUpdateListener(new fd0(ld0Var, f4, f2, z4));
                ld0Var.P.addListener(new zc0(ld0Var, (byte) 1));
                ld0Var.P.setDuration(250L);
                ld0Var.P.setInterpolator(kb.w);
                ld0Var.P.start();
            }
        }
        super.onMeasure(i, i2);
        ld0Var.c = ld0Var.a.getMeasuredHeight();
        ld0Var.d = ld0Var.a.getMeasuredWidth();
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
        ld0 ld0Var = this.b0;
        if (ld0Var.Q <= 0.0f && !ld0Var.W && i2 > 0 && ld0Var.I > 0.0f) {
            ld0Var.r0();
            ld0Var.w0(true, Utilities.i(ld0Var.I - (i2 / ld0Var.d), 1.0f, 0.0f));
            iArr[1] = i2;
        }
    }

    @Override
    public final void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        ld0 ld0Var = this.b0;
        if (ld0Var.Q <= 0.0f && !ld0Var.W && i4 != 0) {
            ld0Var.r0();
            ld0Var.w0(true, Utilities.i(ld0Var.I - (i4 / ld0Var.d), 1.0f, 0.0f));
        }
    }

    @Override
    public final void onNestedScrollAccepted(View view, View view2, int i) {
        this.a0.b = i;
        this.b0.r0();
    }

    @Override
    public final boolean onStartNestedScroll(View view, View view2, int i) {
        ld0 ld0Var = this.b0;
        if (ld0Var.Q <= 0.0f && !ld0Var.W) {
            return true;
        }
        return false;
    }

    @Override
    public final void onStopNestedScroll(View view) {
        boolean z;
        this.a0.b = 0;
        ld0 ld0Var = this.b0;
        if (ld0Var.I > 0.5f) {
            z = true;
        } else {
            z = false;
        }
        ld0Var.u0(z, false, false);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        boolean z2;
        ld0 ld0Var = this.g0;
        if (!ld0Var.N.b(motionEvent)) {
            if (!ld0Var.W) {
                if (motionEvent.getAction() == 0) {
                    ed0 ed0Var = ld0Var.b;
                    Rect rect = pm.Q;
                    ed0Var.getHitRect(rect);
                    rect.offset(0, (int) ld0Var.r.getY());
                    if (ld0Var.Q == 0.0f && !rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        this.c0 = true;
                        motionEvent.getX();
                        this.f0 = motionEvent.getY();
                    }
                } else if (motionEvent.getAction() == 2 && ((z2 = this.c0) || this.d0)) {
                    float f = this.f0;
                    if (z2) {
                        if (Math.abs(f - motionEvent.getY()) > pm.e) {
                            this.c0 = false;
                            this.d0 = true;
                            this.e0 = ld0Var.I;
                            motionEvent.getX();
                            this.f0 = motionEvent.getY();
                        }
                    } else {
                        ld0Var.w0(true, Utilities.i(((-(f - motionEvent.getY())) / ld0Var.d) + this.e0, 1.0f, 0.0f));
                    }
                } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    if (this.d0) {
                        if (ld0Var.I > 0.5f) {
                            z = true;
                        } else {
                            z = false;
                        }
                        ld0Var.u0(z, false, false);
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
