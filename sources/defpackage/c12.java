package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
public final class c12 extends cqa {
    public int a0;
    public boolean b0;
    public float c0;
    public final Paint d0;
    public final s12 e0;

    public c12(s12 s12Var, Context context) {
        super(context, null);
        this.e0 = s12Var;
        this.d0 = new Paint();
    }

    @Override
    public final int J() {
        sz szVar = this.e0.W;
        int i = szVar.g - szVar.e;
        int i2 = 0;
        int max = Math.max(0, i);
        if (max >= pm.M(20.0f)) {
            i2 = max;
        }
        this.f = i2;
        return i2;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        s12 s12Var;
        wue wueVar;
        float f;
        jw3 jw3Var;
        w34 w34Var;
        wue wueVar2;
        int max;
        w34 w34Var2;
        int measuredHeight;
        RectF rectF;
        int i;
        RectF rectF2;
        int i2;
        int i3;
        int i4;
        int i5;
        s12 s12Var2 = this.e0;
        int i6 = s12Var2.w;
        cn0 cn0Var = s12Var2.M1;
        wue wueVar3 = s12Var2.a;
        if (s12Var2.K1 != null) {
            uz uzVar = s12Var2.i3;
            if (uzVar.x) {
                float M = pm.M(1.0f) + uzVar.u;
                s12Var2.e(uzVar.h, -uzVar.c, uzVar.i, M, canvas);
                if (uzVar.v > 0.0f) {
                    int M2 = pm.M(24.0f);
                    float f2 = M2;
                    s12Var2.e(uzVar.h, M, i4 + M2, uzVar.u + f2, canvas);
                    s12Var2.e(i5 - M2, M, uzVar.i, uzVar.u + f2, canvas);
                }
                canvas2 = canvas;
            } else {
                s12Var2.e(uzVar.h, -uzVar.c, uzVar.i, pm.M(45.0f) + uzVar.e, canvas);
                canvas2 = canvas;
            }
            s12Var = s12Var2;
            float f3 = 1.0f - s12Var.j4;
            hz hzVar = s12Var.e4;
            uz uzVar2 = s12Var.i3;
            int measuredWidth = getMeasuredWidth();
            int u0 = ave.u0(ave.rj, wueVar3);
            if (s12Var.t4) {
                rectF = s12Var.r4;
            } else {
                rectF = null;
            }
            RectF rectF3 = hzVar.e;
            int i7 = hzVar.b;
            f = 0.0f;
            Paint paint = hzVar.d;
            int round = Math.round(uzVar2.u);
            if (rectF == null) {
                hzVar.b(canvas2, uzVar2, measuredWidth, round);
                i2 = u0;
                i3 = round;
                i = i7;
                wueVar = wueVar3;
                rectF2 = rectF3;
            } else {
                float f4 = round - i7;
                float f5 = measuredWidth;
                i = i7;
                RectF rectF4 = rectF;
                wueVar = wueVar3;
                rectF2 = rectF3;
                i2 = u0;
                i3 = round;
                hzVar.c(canvas2, uzVar2, measuredWidth, i3, 0.0f, f4, f5, rectF.top);
                canvas2 = canvas;
                hzVar.c(canvas2, uzVar2, measuredWidth, i3, 0.0f, rectF4.bottom, f5, dd8.v(45.0f, uzVar2.e, i7));
                hzVar.c(canvas2, uzVar2, measuredWidth, i3, 0.0f, rectF4.top, rectF4.left, rectF4.bottom);
                hzVar.c(canvas2, uzVar2, measuredWidth, i3, rectF4.right, rectF4.top, f5, rectF4.bottom);
            }
            int alpha = (int) (Color.alpha(i2) * f3 * uzVar2.v);
            if (alpha > 0) {
                float M3 = pm.M(20.0f) + (i3 - i);
                int M4 = pm.M(36.0f);
                rectF2.set((measuredWidth - M4) / 2.0f, M3, (measuredWidth + M4) / 2.0f, pm.M(4.0f) + M3);
                paint.setColor(i2);
                paint.setAlpha(alpha);
                canvas2.drawRoundRect(rectF2, pm.M(2.0f), pm.M(2.0f), paint);
            }
        } else {
            canvas2 = canvas;
            s12Var = s12Var2;
            wueVar = wueVar3;
            f = 0.0f;
        }
        super.dispatchDraw(canvas);
        if (cn0Var != null && s12Var.K.w > 0) {
            jw3 i0 = s12Var.i0();
            if (i0 != null && i0.e) {
                w34Var2 = i0.getEmojiView();
            } else {
                w34Var2 = null;
            }
            if (w34Var2 != null && ((!w34Var2.isLaidOut() || w34Var2.getHeight() <= 0) && (measuredHeight = (int) (getMeasuredHeight() - s12Var.d0)) < getMeasuredHeight())) {
                canvas2.save();
                cn0Var.setBounds(i6, measuredHeight, getMeasuredWidth() - i6, getMeasuredHeight());
                canvas2.clipPath(cn0Var.m());
                cn0Var.draw(canvas2);
                canvas2.restore();
            }
        }
        int i8 = s12Var.W.e;
        if (cn0Var != null && i8 > 0 && pm.T0(i8) > f) {
            int i9 = 0;
            while (i9 < 2) {
                if (i9 == 0) {
                    jw3Var = s12Var.Q1;
                } else {
                    jw3Var = s12Var.b2;
                }
                if (jw3Var != null) {
                    w34Var = jw3Var.getEmojiView();
                } else {
                    w34Var = null;
                }
                if (w34Var != null && w34Var.getVisibility() == 0 && (max = Math.max(getMeasuredHeight() - i8, (int) w34Var.getY())) < getMeasuredHeight()) {
                    wueVar2 = wueVar;
                    int q1 = ave.q1(pm.T0(i8), ave.u0(ave.tf, wueVar2));
                    Paint paint2 = this.d0;
                    paint2.setColor(q1);
                    canvas2.save();
                    cn0Var.setBounds(i6, (int) w34Var.getY(), getMeasuredWidth() - i6, getMeasuredHeight());
                    canvas2.clipPath(cn0Var.m());
                    canvas.drawRect(i6, max, getMeasuredWidth() - i6, getMeasuredHeight(), paint2);
                    canvas.restore();
                } else {
                    wueVar2 = wueVar;
                }
                i9++;
                canvas2 = canvas;
                wueVar = wueVar2;
            }
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        s12 s12Var = this.e0;
        int i = s12Var.w;
        poa poaVar = s12Var.k2;
        uz uzVar = s12Var.i3;
        cn0 cn0Var = s12Var.M1;
        if (view instanceof g12) {
            if (view.getAlpha() > 0.0f) {
                if (uzVar.m) {
                    canvas.save();
                    s12Var.e4.a(canvas, uzVar);
                    boolean drawChild = super.drawChild(canvas, view, j);
                    canvas.restore();
                    return drawChild;
                }
                return super.drawChild(canvas, view, j);
            }
            return false;
        } else if (view != s12Var.j2 && view != poaVar) {
            if ((view instanceof w34) && cn0Var != null) {
                canvas.save();
                cn0Var.setBounds(i, (int) view.getY(), getMeasuredWidth() - i, getMeasuredHeight());
                canvas.clipPath(cn0Var.m());
                cn0Var.draw(canvas);
                boolean drawChild2 = super.drawChild(canvas, view, j);
                canvas.restore();
                return drawChild2;
            }
            return super.drawChild(canvas, view, j);
        } else {
            float alpha = view.getAlpha();
            if (alpha <= 0.0f) {
                return false;
            }
            if (alpha < 1.0f && view != poaVar) {
                canvas.save();
                canvas.clipRect(view.getX(), (uzVar.u - s12Var.s) + pm.M(20.0f), view.getX() + view.getWidth(), view.getY() + view.getHeight());
                boolean drawChild3 = super.drawChild(canvas, view, j);
                canvas.restore();
                return drawChild3;
            }
            return super.drawChild(canvas, view, j);
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        s12 s12Var = this.e0;
        if (!s12Var.K1.v(motionEvent)) {
            if (motionEvent.getAction() == 0 && s12Var.i3.b[0] != 0) {
                if (s12Var.n(getX() + motionEvent.getX(), getY() + motionEvent.getY())) {
                    if (s12Var.K1.z()) {
                        s12Var.dismiss();
                    }
                }
            }
            return super.onInterceptTouchEvent(motionEvent);
        }
        return true;
    }

    @Override
    public final void onLayout(boolean r17, int r18, int r19, int r20, int r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c12.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public final void onMeasure(int r21, int r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c12.onMeasure(int, int):void");
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        s12 s12Var = this.e0;
        cn0 cn0Var = s12Var.M1;
        if (cn0Var != null) {
            sz szVar = s12Var.W;
            cn0Var.u(pm.M(29.0f), pm.M(29.0f), szVar.i, szVar.h, true);
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        s12 s12Var = this.e0;
        if (!s12Var.K1.v(motionEvent)) {
            if (!s12Var.Q && super.onTouchEvent(motionEvent)) {
                return true;
            }
            return false;
        }
        return true;
    }

    @Override
    public final void requestLayout() {
        if (this.b0) {
            return;
        }
        super.requestLayout();
    }

    @Override
    public final void setTranslationY(float f) {
        s12 s12Var = this.e0;
        p02 p02Var = s12Var.E2;
        uz uzVar = s12Var.i3;
        byte b = s12Var.H;
        if (b == 0) {
            this.c0 = f;
        }
        if (b == 1) {
            uzVar.t = Math.max(0.0f, -f);
        } else if (s12Var.X3 == null) {
            uzVar.t = 0.0f;
        }
        if (s12Var.H == 1) {
            int i = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
            g12 g12Var = s12Var.K1;
            if (i < 0) {
                g12Var.setTranslationY(f);
                p02Var.setTranslationY(0.0f);
                f = 0.0f;
            } else {
                g12Var.setTranslationY(0.0f);
                p02Var.setTranslationY(((f / this.c0) * p02Var.getMeasuredHeight()) + (-f));
            }
            s12Var.d.invalidate();
        }
        super.setTranslationY(f + s12Var.H1);
        if (s12Var.H != 1) {
            s12Var.K1.u();
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
    }
}
