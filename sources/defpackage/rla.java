package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
public final class rla extends bva {
    public boolean T;
    public final RectF U;
    public boolean V;
    public int W;
    public int a0;
    public int b0;
    public int c0;
    public int d0;
    public int e0;
    public final fn f0;
    public final gma g0;

    public rla(gma gmaVar, Context context) {
        super(context, null);
        this.g0 = gmaVar;
        this.T = false;
        this.U = new RectF();
        this.I = new qla(this, this);
        am.B(jwb.w0(jwb.h5, gmaVar.H0));
        this.f0 = new fn(this, 0L, 350L, r63.h);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        gma gmaVar = this.g0;
        canvas.clipRect(0.0f, getPaddingTop() + gmaVar.k2, getMeasuredWidth(), getMeasuredHeight() + gmaVar.k2 + am.M(50.0f));
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        rm0 rm0Var = this.g0.L2;
        if ((view instanceof y44) && rm0Var != null) {
            canvas.save();
            rm0Var.setBounds(0, view.getTop(), getMeasuredWidth(), getMeasuredHeight());
            canvas.clipPath(rm0Var.m());
            rm0Var.draw(canvas);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        jb jbVar = this.I;
        jbVar.b = this;
        jbVar.c();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.I.d();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        boolean z;
        int i;
        int M;
        Paint paint;
        boolean z2;
        canvas.save();
        gma gmaVar = this.g0;
        Drawable drawable = gmaVar.I1;
        FrameLayout frameLayout = gmaVar.s1;
        canvas.translate(0.0f, gmaVar.k2);
        int M2 = am.M(6.0f) + (gmaVar.g2 - gmaVar.r0) + this.W;
        int M3 = ((gmaVar.g2 - gmaVar.r0) - am.M(13.0f)) + this.W;
        gmaVar.O1 = M3;
        int M4 = am.M(60.0f) + getMeasuredHeight();
        int i2 = gmaVar.r0;
        int i3 = M4 + i2;
        boolean z3 = true;
        if (!gmaVar.V) {
            int i4 = gmaVar.x2.b;
            M2 += i4;
            if (this.V && M3 + i2 < i4) {
                z2 = true;
            } else {
                z2 = false;
            }
            f = this.f0.d(z2);
            M3 = am.X1(f, M3 + i4, -i2);
        } else {
            f = 0.0f;
        }
        drawable.setBounds(0, M3, getMeasuredWidth(), i3);
        drawable.draw(canvas);
        float f2 = gmaVar.r0 + M3 + gmaVar.k2;
        if (gmaVar.n1 != f2) {
            gmaVar.n1 = f2;
            gmaVar.h1.invalidate();
        }
        if (frameLayout != null) {
            if (M3 <= gmaVar.x2.b && frameLayout.getChildCount() > 0) {
                frameLayout.setTranslationY(0.0f);
                e41 e41Var = e41.x;
                if (e41Var != null) {
                    i31 i31Var = e41Var.e;
                    if (i31Var != null) {
                        i31Var.setTop(true);
                    }
                    e41Var.b();
                }
            } else {
                frameLayout.setTranslationY(Math.max(0, ((M3 + gmaVar.r0) - frameLayout.getTop()) - frameLayout.getMeasuredHeight()));
            }
        }
        if (f < 1.0f) {
            float f3 = M2;
            float measuredWidth = (getMeasuredWidth() + am.M(36.0f)) / 2;
            float M5 = am.M(4.0f) + M2;
            RectF rectF = this.U;
            rectF.set((getMeasuredWidth() - M) / 2, f3, measuredWidth, M5);
            jwb.s0.setColor(jwb.w0(jwb.xj, gmaVar.H0));
            jwb.s0.setAlpha((int) ((1.0f - f) * paint.getAlpha()));
            canvas.drawRoundRect(rectF, am.M(2.0f), am.M(2.0f), jwb.s0);
        }
        int systemUiVisibility = getSystemUiVisibility();
        if (am.B(jwb.w0(jwb.h5, gmaVar.H0)) > 0.721f && 0.0f > gmaVar.x2.b * 0.5f) {
            z = true;
        } else {
            z = false;
        }
        if ((systemUiVisibility & 8192) <= 0) {
            z3 = false;
        }
        if (z != z3) {
            if (z) {
                i = systemUiVisibility | 8192;
            } else {
                i = systemUiVisibility & (-8193);
            }
            setSystemUiVisibility(i);
        }
        canvas.restore();
        this.a0 = this.W;
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z = this.V;
        gma gmaVar = this.g0;
        if (!z) {
            if (motionEvent.getAction() == 0 && motionEvent.getY() < this.W - am.M(30.0f)) {
                gmaVar.dismiss();
                return true;
            }
        } else if (motionEvent.getAction() == 0 && gmaVar.g2 != 0 && motionEvent.getY() < gmaVar.g2 - am.M(30.0f)) {
            gmaVar.dismiss();
            return true;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final void onLayout(boolean r17, int r18, int r19, int r20, int r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rla.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size;
        boolean z;
        boolean z2;
        int i3;
        int i4;
        boolean z3;
        int i5;
        int i6;
        int i7;
        int emojiPadding;
        rla rlaVar = this;
        gma gmaVar = rlaVar.g0;
        gla glaVar = gmaVar.x1;
        FrameLayout frameLayout = gmaVar.T1;
        gla glaVar2 = gmaVar.w1;
        ye9 ye9Var = gmaVar.v1;
        if (rlaVar.getLayoutParams().height > 0) {
            size = rlaVar.getLayoutParams().height;
        } else {
            size = View.MeasureSpec.getSize(i2);
        }
        gb5 gb5Var = gmaVar.y1;
        int i8 = 0;
        if (rlaVar.getLayoutParams().height <= 0) {
            z = true;
        } else {
            z = false;
        }
        gb5Var.G = z;
        ch4 ch4Var = gmaVar.A1;
        if (rlaVar.getLayoutParams().height <= 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        ch4Var.G = z2;
        if (!gmaVar.V) {
            rlaVar.T = true;
            int i9 = gmaVar.s0;
            rlaVar.setPadding(i9, gmaVar.x2.b, i9, 0);
            rlaVar.T = false;
        }
        int paddingTop = size - rlaVar.getPaddingTop();
        int max = Math.max(gmaVar.D1.b(), gmaVar.B1.b() - 1);
        int y = gp9.y(103.0f, Math.max(2, (int) Math.ceil(max / 4.0f)), am.M(48.0f) + am.M(103.0f)) + gmaVar.r0;
        if (ye9Var.getVisibility() != 8) {
            int y2 = gp9.y(103.0f, Math.max(2, (int) Math.ceil((gmaVar.C1.b() - 1) / 4.0f)), am.M(48.0f) + am.M(103.0f)) + gmaVar.r0;
            if (y2 > y) {
                y = am.X1(ye9Var.getAlpha(), y, y2);
            }
        }
        if (y < paddingTop) {
            i3 = 0;
        } else {
            i3 = paddingTop - ((paddingTop / 5) * 3);
        }
        int i10 = 48;
        if (frameLayout != null) {
            i4 = 48;
        } else {
            i4 = 0;
        }
        int M = am.M(i4 + 100) + gmaVar.x2.d;
        if (glaVar2.getPaddingTop() != i3 || glaVar2.getPaddingBottom() != M) {
            rlaVar.T = true;
            glaVar2.setPadding(0, i3, 0, M);
            ye9Var.setPadding(0, i3, 0, M);
            rlaVar.T = false;
        }
        if (gmaVar.d && rlaVar.getLayoutParams().height <= 0 && glaVar.getPaddingTop() != i3) {
            rlaVar.T = true;
            if (frameLayout == null) {
                i10 = 0;
            }
            glaVar.setPadding(0, 0, 0, am.M(i10 + 60) + gmaVar.x2.d);
            rlaVar.T = false;
        }
        if (y >= size) {
            z3 = true;
        } else {
            z3 = false;
        }
        rlaVar.V = z3;
        if (z3) {
            i5 = 0;
        } else {
            i5 = size - y;
        }
        rlaVar.W = i5;
        rlaVar.T = true;
        gmaVar.y0(false);
        rlaVar.T = false;
        rlaVar.setMeasuredDimension(View.MeasureSpec.getSize(i), size);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, 1073741824);
        int size2 = View.MeasureSpec.getSize(i);
        int size3 = View.MeasureSpec.getSize(makeMeasureSpec);
        int i11 = gmaVar.s0;
        FrameLayout frameLayout2 = gmaVar.p1;
        kla klaVar = gmaVar.j1;
        int i12 = size2 - (i11 << 1);
        int J = rlaVar.J();
        gmaVar.E2 = J;
        if (!klaVar.N && J <= am.M(20.0f) && !klaVar.e && !klaVar.O) {
            rlaVar.T = true;
            klaVar.k();
            rlaVar.T = false;
        }
        rlaVar.T = true;
        if (gmaVar.E2 <= am.M(20.0f)) {
            if (!am.E) {
                if (gmaVar.d) {
                    emojiPadding = 0;
                } else {
                    emojiPadding = klaVar.getEmojiPadding();
                }
                size3 -= emojiPadding;
                makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size3, 1073741824);
            }
            if (klaVar.e) {
                i7 = 8;
            } else {
                i7 = 0;
            }
            if (frameLayout2 != null) {
                frameLayout2.setVisibility(i7);
            }
            i6 = 8;
        } else {
            if (!klaVar.o()) {
                klaVar.k();
            }
            i6 = 8;
            if (frameLayout2 != null) {
                frameLayout2.setVisibility(8);
            }
        }
        int i13 = makeMeasureSpec;
        int i14 = size3;
        rlaVar.T = false;
        int childCount = rlaVar.getChildCount();
        while (i8 < childCount) {
            View childAt = rlaVar.getChildAt(i8);
            if (childAt != null && childAt.getVisibility() != i6) {
                if (klaVar.n(childAt)) {
                    if (!am.E && !am.R1()) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(i12, 1073741824), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, 1073741824));
                    } else if (am.R1()) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(i12, 1073741824), View.MeasureSpec.makeMeasureSpec(Math.min(am.M(200.0f), rlaVar.getPaddingTop() + (i14 - gmaVar.x2.b)), 1073741824));
                    } else {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(i12, 1073741824), View.MeasureSpec.makeMeasureSpec(rlaVar.getPaddingTop() + (i14 - gmaVar.x2.b), 1073741824));
                    }
                } else {
                    rlaVar.measureChildWithMargins(childAt, i, 0, i13, 0);
                }
            }
            i8++;
            rlaVar = this;
        }
        gmaVar.O0();
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.g0.I && super.onTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }

    @Override
    public final void requestLayout() {
        if (this.T) {
            return;
        }
        super.requestLayout();
    }
}
