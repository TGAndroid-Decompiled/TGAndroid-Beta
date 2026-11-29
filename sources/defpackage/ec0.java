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
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class ec0 extends rpa {
    public final b39 m0;
    public final oc0 n0;
    public boolean o0;
    public boolean p0;
    public float q0;
    public float r0;
    public final oc0 s0;

    public ec0(oc0 oc0Var, Context context) {
        super(context, null);
        this.s0 = oc0Var;
        this.n0 = oc0Var;
        this.m0 = new b39((byte) 3);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        Canvas canvas2;
        int save = canvas.save();
        super.dispatchDraw(canvas);
        oc0 oc0Var = this.s0;
        if (!oc0Var.V) {
            if (!oc0Var.h) {
                canvas.save();
                float x = oc0Var.a.getX() + oc0Var.r.getX();
                float y = oc0Var.a.getY() + oc0Var.r.getY();
                int i = oc0Var.d - oc0Var.c;
                float R1 = hm.R1(y, hm.m + ((a.getCurrentActionBarHeight() - oc0Var.c) >> 1), oc0Var.O);
                canvas.translate(x, R1);
                oc0Var.a.draw(canvas);
                RectF rectF = hm.P;
                float f2 = i / 2.0f;
                rectF.set(x, R1 - (oc0Var.F * f2), oc0Var.a.getMeasuredWidth() + x, (f2 * oc0Var.F) + oc0Var.a.getMeasuredHeight() + R1);
                fc0 fc0Var = oc0Var.a;
                float f3 = x + fc0Var.E;
                float f4 = R1 + fc0Var.F;
                bc1 bc1Var = oc0Var.L;
                float f5 = fc0Var.y;
                bc1Var.getClass();
                rectF.set((int) (f3 - f5), (int) (f4 - f5), (int) (f3 + f5), (int) (f4 + f5));
                bc1Var.i = false;
                bc1Var.c = 0;
                bc1Var.a(rectF);
                canvas.restore();
            }
            canvas.restoreToCount(save);
            float f6 = oc0Var.a.s.c;
            if (oc0Var.e.getVisibility() == 0) {
                f = oc0Var.e.getAlpha();
            } else {
                f = 0.0f;
            }
            float f7 = (1.0f - f) * f6;
            int i2 = (f7 > 0.0f ? 1 : (f7 == 0.0f ? 0 : -1));
            a aVar = oc0Var.I;
            if (i2 != 0) {
                aVar.setVisibility(0);
                int save2 = canvas.save();
                canvas.translate(oc0Var.I.getX(), oc0Var.I.getY());
                if (f7 != 1.0f) {
                    canvas2 = canvas;
                    canvas2.saveLayerAlpha(0.0f, 0.0f, oc0Var.I.getMeasuredWidth(), oc0Var.I.getMeasuredHeight(), (int) (f7 * 255.0f), 31);
                } else {
                    canvas2 = canvas;
                }
                oc0Var.I.draw(canvas2);
                canvas2.restoreToCount(save2);
            } else {
                aVar.setVisibility(8);
            }
        }
        if (oc0Var.f) {
            invalidate();
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        a aVar;
        Canvas canvas2;
        oc0 oc0Var = this.s0;
        Paint paint = oc0Var.P;
        if (view != oc0Var.I) {
            aVar = ((e) oc0Var).actionBar;
            if (view == aVar && oc0Var.O > 0.0f) {
                paint.setColor(brb.w0(null, brb.d6, false));
                paint.setAlpha((int) (oc0Var.O * 255.0f));
                canvas2 = canvas;
                canvas2.drawRect(0.0f, 0.0f, view.getMeasuredWidth(), view.getMeasuredHeight(), paint);
                ((ActionBarLayout) oc0Var.getParentLayout()).n(canvas2, (int) (oc0Var.O * 255.0f), view.getMeasuredHeight());
            } else {
                canvas2 = canvas;
            }
            return super.drawChild(canvas2, view, j);
        }
        return true;
    }

    @Override
    public final int getNestedScrollAxes() {
        return this.m0.b();
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.s0.O == 0.0f) {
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
        a aVar;
        Q();
        if (View.MeasureSpec.getSize(i) > View.MeasureSpec.getSize(i2) + this.f) {
            z = true;
        } else {
            z = false;
        }
        oc0 oc0Var = this.s0;
        float f2 = 0.0f;
        if (z != oc0Var.V) {
            oc0Var.V = z;
            hm.B2(oc0Var.a);
            hm.U2(oc0Var.getParentActivity(), oc0Var.getClassGuid());
            if (oc0Var.V) {
                oc0Var.n0(false, 0.0f);
                oc0Var.a.setExpanded(false);
                addView(oc0Var.a, 0, dve.c(-1.0f, -1));
            } else {
                oc0Var.r.addView(oc0Var.a, 0, dve.c(-2.0f, -1));
            }
            hm.V2(oc0Var.getParentActivity(), oc0Var.getClassGuid());
        }
        if (oc0Var.V) {
            int size = (int) (View.MeasureSpec.getSize(i) * 0.55f);
            ((ViewGroup.MarginLayoutParams) oc0Var.r.getLayoutParams()).bottomMargin = 0;
            ((ViewGroup.MarginLayoutParams) oc0Var.r.getLayoutParams()).leftMargin = (int) (View.MeasureSpec.getSize(i) * 0.45f);
            ((ViewGroup.MarginLayoutParams) oc0Var.a.getLayoutParams()).rightMargin = size;
            ((ViewGroup.MarginLayoutParams) oc0Var.y.getLayoutParams()).rightMargin = hm.L(16.0f) + size;
            ((ViewGroup.MarginLayoutParams) oc0Var.X.getLayoutParams()).topMargin = 0;
            ((ViewGroup.MarginLayoutParams) oc0Var.W.getLayoutParams()).topMargin = hm.L(10.0f);
        } else {
            ((ViewGroup.MarginLayoutParams) oc0Var.r.getLayoutParams()).bottomMargin = hm.L(64.0f);
            ((ViewGroup.MarginLayoutParams) oc0Var.r.getLayoutParams()).leftMargin = 0;
            ((ViewGroup.MarginLayoutParams) oc0Var.a.getLayoutParams()).rightMargin = 0;
            ((ViewGroup.MarginLayoutParams) oc0Var.y.getLayoutParams()).rightMargin = hm.L(16.0f);
            ((ViewGroup.MarginLayoutParams) oc0Var.X.getLayoutParams()).topMargin = hm.L(10.0f);
            ((ViewGroup.MarginLayoutParams) oc0Var.W.getLayoutParams()).topMargin = hm.L(18.0f);
        }
        boolean z3 = oc0Var.M;
        if (this.f >= hm.L(20.0f)) {
            z2 = true;
        } else {
            z2 = false;
        }
        oc0Var.M = z2;
        if (z3 != z2) {
            super.onMeasure(i, i2);
            if (oc0Var.M) {
                aVar = ((e) oc0Var).actionBar;
                i3 = hm.L(8.0f) + aVar.getMeasuredHeight() + (-oc0Var.b.getTop());
            } else {
                i3 = 0;
            }
            qrb qrbVar = oc0Var.r;
            qrbVar.setTranslationY((qrbVar.getTranslationY() + ((ViewGroup.MarginLayoutParams) oc0Var.r.getLayoutParams()).topMargin) - i3);
            ((ViewGroup.MarginLayoutParams) oc0Var.r.getLayoutParams()).topMargin = i3;
            boolean z4 = oc0Var.M;
            if (!oc0Var.V) {
                float f3 = oc0Var.O;
                if (z4) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                oc0Var.N = ValueAnimator.ofFloat(f3, f);
                float f4 = ((oc0Var.d - oc0Var.c) - hm.m) * oc0Var.F;
                if (z4) {
                    oc0Var.a.setExpanded(false);
                    f4 = oc0Var.r.getTranslationY();
                } else {
                    f2 = oc0Var.r.getTranslationY();
                }
                if (oc0Var.G && !z4) {
                    oc0Var.a.setExpanded(true);
                } else {
                    oc0Var.G = false;
                }
                oc0Var.N.addUpdateListener(new ic0(oc0Var, f4, f2, z4));
                oc0Var.N.addListener(new bc0(oc0Var, (byte) 1));
                oc0Var.N.setDuration(250L);
                oc0Var.N.setInterpolator(hb.w);
                oc0Var.N.start();
            }
        }
        super.onMeasure(i, i2);
        oc0Var.c = oc0Var.a.getMeasuredHeight();
        oc0Var.d = oc0Var.a.getMeasuredWidth();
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
        oc0 oc0Var = this.n0;
        if (oc0Var.O <= 0.0f && !oc0Var.V && i2 > 0 && oc0Var.F > 0.0f) {
            oc0Var.h0();
            oc0Var.n0(true, Utilities.i(oc0Var.F - (i2 / oc0Var.d), 1.0f, 0.0f));
            iArr[1] = i2;
        }
    }

    @Override
    public final void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        oc0 oc0Var = this.n0;
        if (oc0Var.O <= 0.0f && !oc0Var.V && i4 != 0) {
            oc0Var.h0();
            oc0Var.n0(true, Utilities.i(oc0Var.F - (i4 / oc0Var.d), 1.0f, 0.0f));
        }
    }

    @Override
    public final void onNestedScrollAccepted(View view, View view2, int i) {
        this.m0.b = i;
        this.n0.h0();
    }

    @Override
    public final boolean onStartNestedScroll(View view, View view2, int i) {
        oc0 oc0Var = this.n0;
        if (oc0Var.O <= 0.0f && !oc0Var.V) {
            return true;
        }
        return false;
    }

    @Override
    public final void onStopNestedScroll(View view) {
        boolean z;
        this.m0.b = 0;
        oc0 oc0Var = this.n0;
        if (oc0Var.F > 0.5f) {
            z = true;
        } else {
            z = false;
        }
        oc0Var.l0(z, false, false);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        boolean z2;
        oc0 oc0Var = this.s0;
        if (!oc0Var.L.b(motionEvent)) {
            if (!oc0Var.V) {
                if (motionEvent.getAction() == 0) {
                    hc0 hc0Var = oc0Var.b;
                    Rect rect = hm.Q;
                    hc0Var.getHitRect(rect);
                    rect.offset(0, (int) oc0Var.r.getY());
                    if (oc0Var.O == 0.0f && !rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        this.o0 = true;
                        motionEvent.getX();
                        this.r0 = motionEvent.getY();
                    }
                } else if (motionEvent.getAction() == 2 && ((z2 = this.o0) || this.p0)) {
                    float f = this.r0;
                    if (z2) {
                        if (Math.abs(f - motionEvent.getY()) > hm.e) {
                            this.o0 = false;
                            this.p0 = true;
                            this.q0 = oc0Var.F;
                            motionEvent.getX();
                            this.r0 = motionEvent.getY();
                        }
                    } else {
                        oc0Var.n0(true, Utilities.i(((-(f - motionEvent.getY())) / oc0Var.d) + this.q0, 1.0f, 0.0f));
                    }
                } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    if (this.p0) {
                        if (oc0Var.F > 0.5f) {
                            z = true;
                        } else {
                            z = false;
                        }
                        oc0Var.l0(z, false, false);
                    }
                    this.o0 = false;
                    this.p0 = false;
                }
            }
            if (!this.p0 && !super.onTouchEvent(motionEvent) && !this.o0) {
                return false;
            }
        }
        return true;
    }
}
