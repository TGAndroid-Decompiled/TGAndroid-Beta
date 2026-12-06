package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
public final class cla extends kua {
    public boolean T;
    public final RectF U;
    public boolean V;
    public int W;
    public int a0;
    public int b0;
    public int c0;
    public int d0;
    public int e0;
    public final zm f0;
    public final qla g0;

    public cla(qla qlaVar, Context context) {
        super(context, null);
        this.g0 = qlaVar;
        this.T = false;
        this.U = new RectF();
        this.I = new bla(this, this);
        ul.B(svb.w0(svb.h5, qlaVar.H0));
        this.f0 = new zm(this, 0L, 350L, n63.h);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        qla qlaVar = this.g0;
        canvas.clipRect(0.0f, getPaddingTop() + qlaVar.k2, getMeasuredWidth(), getMeasuredHeight() + qlaVar.k2 + ul.M(50.0f));
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        lm0 lm0Var = this.g0.L2;
        if ((view instanceof w44) && lm0Var != null) {
            canvas.save();
            lm0Var.setBounds(0, view.getTop(), getMeasuredWidth(), getMeasuredHeight());
            canvas.clipPath(lm0Var.m());
            lm0Var.draw(canvas);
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
        qla qlaVar = this.g0;
        Drawable drawable = qlaVar.I1;
        FrameLayout frameLayout = qlaVar.s1;
        canvas.translate(0.0f, qlaVar.k2);
        int M2 = ul.M(6.0f) + (qlaVar.g2 - qlaVar.r0) + this.W;
        int M3 = ((qlaVar.g2 - qlaVar.r0) - ul.M(13.0f)) + this.W;
        qlaVar.O1 = M3;
        int M4 = ul.M(60.0f) + getMeasuredHeight();
        int i2 = qlaVar.r0;
        int i3 = M4 + i2;
        boolean z3 = true;
        if (!qlaVar.V) {
            int i4 = qlaVar.x2.b;
            M2 += i4;
            if (this.V && M3 + i2 < i4) {
                z2 = true;
            } else {
                z2 = false;
            }
            f = this.f0.d(z2);
            M3 = ul.W1(f, M3 + i4, -i2);
        } else {
            f = 0.0f;
        }
        drawable.setBounds(0, M3, getMeasuredWidth(), i3);
        drawable.draw(canvas);
        float f2 = qlaVar.r0 + M3 + qlaVar.k2;
        if (qlaVar.n1 != f2) {
            qlaVar.n1 = f2;
            qlaVar.h1.invalidate();
        }
        if (frameLayout != null) {
            if (M3 <= qlaVar.x2.b && frameLayout.getChildCount() > 0) {
                frameLayout.setTranslationY(0.0f);
                z31 z31Var = z31.x;
                if (z31Var != null) {
                    d31 d31Var = z31Var.e;
                    if (d31Var != null) {
                        d31Var.setTop(true);
                    }
                    z31Var.b();
                }
            } else {
                frameLayout.setTranslationY(Math.max(0, ((M3 + qlaVar.r0) - frameLayout.getTop()) - frameLayout.getMeasuredHeight()));
            }
        }
        if (f < 1.0f) {
            float f3 = M2;
            float measuredWidth = (getMeasuredWidth() + ul.M(36.0f)) / 2;
            float M5 = ul.M(4.0f) + M2;
            RectF rectF = this.U;
            rectF.set((getMeasuredWidth() - M) / 2, f3, measuredWidth, M5);
            svb.s0.setColor(svb.w0(svb.xj, qlaVar.H0));
            svb.s0.setAlpha((int) ((1.0f - f) * paint.getAlpha()));
            canvas.drawRoundRect(rectF, ul.M(2.0f), ul.M(2.0f), svb.s0);
        }
        int systemUiVisibility = getSystemUiVisibility();
        if (ul.B(svb.w0(svb.h5, qlaVar.H0)) > 0.721f && 0.0f > qlaVar.x2.b * 0.5f) {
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
        qla qlaVar = this.g0;
        if (!z) {
            if (motionEvent.getAction() == 0 && motionEvent.getY() < this.W - ul.M(30.0f)) {
                qlaVar.dismiss();
                return true;
            }
        } else if (motionEvent.getAction() == 0 && qlaVar.g2 != 0 && motionEvent.getY() < qlaVar.g2 - ul.M(30.0f)) {
            qlaVar.dismiss();
            return true;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final void onLayout(boolean r17, int r18, int r19, int r20, int r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cla.onLayout(boolean, int, int, int, int):void");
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
        cla claVar = this;
        qla qlaVar = claVar.g0;
        rka rkaVar = qlaVar.x1;
        FrameLayout frameLayout = qlaVar.T1;
        rka rkaVar2 = qlaVar.w1;
        ce9 ce9Var = qlaVar.v1;
        if (claVar.getLayoutParams().height > 0) {
            size = claVar.getLayoutParams().height;
        } else {
            size = View.MeasureSpec.getSize(i2);
        }
        ba5 ba5Var = qlaVar.y1;
        int i8 = 0;
        if (claVar.getLayoutParams().height <= 0) {
            z = true;
        } else {
            z = false;
        }
        ba5Var.G = z;
        zg4 zg4Var = qlaVar.A1;
        if (claVar.getLayoutParams().height <= 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        zg4Var.G = z2;
        if (!qlaVar.V) {
            claVar.T = true;
            int i9 = qlaVar.s0;
            claVar.setPadding(i9, qlaVar.x2.b, i9, 0);
            claVar.T = false;
        }
        int paddingTop = size - claVar.getPaddingTop();
        int max = Math.max(qlaVar.D1.b(), qlaVar.B1.b() - 1);
        int y = to9.y(103.0f, Math.max(2, (int) Math.ceil(max / 4.0f)), ul.M(48.0f) + ul.M(103.0f)) + qlaVar.r0;
        if (ce9Var.getVisibility() != 8) {
            int y2 = to9.y(103.0f, Math.max(2, (int) Math.ceil((qlaVar.C1.b() - 1) / 4.0f)), ul.M(48.0f) + ul.M(103.0f)) + qlaVar.r0;
            if (y2 > y) {
                y = ul.W1(ce9Var.getAlpha(), y, y2);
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
        int M = ul.M(i4 + 100) + qlaVar.x2.d;
        if (rkaVar2.getPaddingTop() != i3 || rkaVar2.getPaddingBottom() != M) {
            claVar.T = true;
            rkaVar2.setPadding(0, i3, 0, M);
            ce9Var.setPadding(0, i3, 0, M);
            claVar.T = false;
        }
        if (qlaVar.d && claVar.getLayoutParams().height <= 0 && rkaVar.getPaddingTop() != i3) {
            claVar.T = true;
            if (frameLayout == null) {
                i10 = 0;
            }
            rkaVar.setPadding(0, 0, 0, ul.M(i10 + 60) + qlaVar.x2.d);
            claVar.T = false;
        }
        if (y >= size) {
            z3 = true;
        } else {
            z3 = false;
        }
        claVar.V = z3;
        if (z3) {
            i5 = 0;
        } else {
            i5 = size - y;
        }
        claVar.W = i5;
        claVar.T = true;
        qlaVar.y0(false);
        claVar.T = false;
        claVar.setMeasuredDimension(View.MeasureSpec.getSize(i), size);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, 1073741824);
        int size2 = View.MeasureSpec.getSize(i);
        int size3 = View.MeasureSpec.getSize(makeMeasureSpec);
        int i11 = qlaVar.s0;
        FrameLayout frameLayout2 = qlaVar.p1;
        vka vkaVar = qlaVar.j1;
        int i12 = size2 - (i11 << 1);
        int J = claVar.J();
        qlaVar.E2 = J;
        if (!vkaVar.N && J <= ul.M(20.0f) && !vkaVar.e && !vkaVar.O) {
            claVar.T = true;
            vkaVar.k();
            claVar.T = false;
        }
        claVar.T = true;
        if (qlaVar.E2 <= ul.M(20.0f)) {
            if (!ul.E) {
                if (qlaVar.d) {
                    emojiPadding = 0;
                } else {
                    emojiPadding = vkaVar.getEmojiPadding();
                }
                size3 -= emojiPadding;
                makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size3, 1073741824);
            }
            if (vkaVar.e) {
                i7 = 8;
            } else {
                i7 = 0;
            }
            if (frameLayout2 != null) {
                frameLayout2.setVisibility(i7);
            }
            i6 = 8;
        } else {
            if (!vkaVar.o()) {
                vkaVar.k();
            }
            i6 = 8;
            if (frameLayout2 != null) {
                frameLayout2.setVisibility(8);
            }
        }
        int i13 = makeMeasureSpec;
        int i14 = size3;
        claVar.T = false;
        int childCount = claVar.getChildCount();
        while (i8 < childCount) {
            View childAt = claVar.getChildAt(i8);
            if (childAt != null && childAt.getVisibility() != i6) {
                if (vkaVar.n(childAt)) {
                    if (!ul.E && !ul.Q1()) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(i12, 1073741824), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, 1073741824));
                    } else if (ul.Q1()) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(i12, 1073741824), View.MeasureSpec.makeMeasureSpec(Math.min(ul.M(200.0f), claVar.getPaddingTop() + (i14 - qlaVar.x2.b)), 1073741824));
                    } else {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(i12, 1073741824), View.MeasureSpec.makeMeasureSpec(claVar.getPaddingTop() + (i14 - qlaVar.x2.b), 1073741824));
                    }
                } else {
                    claVar.measureChildWithMargins(childAt, i, 0, i13, 0);
                }
            }
            i8++;
            claVar = this;
        }
        qlaVar.O0();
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
