package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
public final class fpa extends oya {
    public boolean U;
    public final RectF V;
    public boolean W;
    public int a0;
    public int b0;
    public int c0;
    public int d0;
    public int e0;
    public int f0;
    public final gn g0;
    public final tpa h0;

    public fpa(tpa tpaVar, Context context) {
        super(context, null);
        this.h0 = tpaVar;
        this.U = false;
        this.V = new RectF();
        this.I = new epa(this, this);
        bm.B(p0c.u0(p0c.b5, tpaVar.H0));
        this.g0 = new gn(this, 0L, 350L, a73.h);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        tpa tpaVar = this.h0;
        canvas.clipRect(0.0f, getPaddingTop() + tpaVar.k2, getMeasuredWidth(), getMeasuredHeight() + tpaVar.k2 + bm.M(50.0f));
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        qm0 qm0Var = this.h0.L2;
        if ((view instanceof n54) && qm0Var != null) {
            canvas.save();
            qm0Var.setBounds(0, view.getTop(), getMeasuredWidth(), getMeasuredHeight());
            canvas.clipPath(qm0Var.m());
            qm0Var.draw(canvas);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        kb kbVar = this.I;
        kbVar.b = this;
        kbVar.c();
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
        tpa tpaVar = this.h0;
        Drawable drawable = tpaVar.I1;
        FrameLayout frameLayout = tpaVar.s1;
        canvas.translate(0.0f, tpaVar.k2);
        int M2 = bm.M(6.0f) + (tpaVar.g2 - tpaVar.r0) + this.a0;
        int M3 = ((tpaVar.g2 - tpaVar.r0) - bm.M(13.0f)) + this.a0;
        tpaVar.O1 = M3;
        int M4 = bm.M(60.0f) + getMeasuredHeight();
        int i2 = tpaVar.r0;
        int i3 = M4 + i2;
        boolean z3 = true;
        if (!tpaVar.V) {
            int i4 = tpaVar.x2.b;
            M2 += i4;
            if (this.W && M3 + i2 < i4) {
                z2 = true;
            } else {
                z2 = false;
            }
            f = this.g0.e(z2);
            M3 = bm.Y1(f, M3 + i4, -i2);
        } else {
            f = 0.0f;
        }
        drawable.setBounds(0, M3, getMeasuredWidth(), i3);
        drawable.draw(canvas);
        float f2 = tpaVar.r0 + M3 + tpaVar.k2;
        if (tpaVar.n1 != f2) {
            tpaVar.n1 = f2;
            tpaVar.h1.invalidate();
        }
        if (frameLayout != null) {
            if (M3 <= tpaVar.x2.b && frameLayout.getChildCount() > 0) {
                frameLayout.setTranslationY(0.0f);
                b41 b41Var = b41.x;
                if (b41Var != null) {
                    f31 f31Var = b41Var.e;
                    if (f31Var != null) {
                        f31Var.setTop(true);
                    }
                    b41Var.b();
                }
            } else {
                frameLayout.setTranslationY(Math.max(0, ((M3 + tpaVar.r0) - frameLayout.getTop()) - frameLayout.getMeasuredHeight()));
            }
        }
        if (f < 1.0f) {
            float f3 = M2;
            float measuredWidth = (getMeasuredWidth() + bm.M(36.0f)) / 2;
            float M5 = bm.M(4.0f) + M2;
            RectF rectF = this.V;
            rectF.set((getMeasuredWidth() - M) / 2, f3, measuredWidth, M5);
            p0c.q0.setColor(p0c.u0(p0c.rj, tpaVar.H0));
            p0c.q0.setAlpha((int) ((1.0f - f) * paint.getAlpha()));
            canvas.drawRoundRect(rectF, bm.M(2.0f), bm.M(2.0f), p0c.q0);
        }
        int systemUiVisibility = getSystemUiVisibility();
        if (bm.B(p0c.u0(p0c.b5, tpaVar.H0)) > 0.721f && 0.0f > tpaVar.x2.b * 0.5f) {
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
        this.b0 = this.a0;
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z = this.W;
        tpa tpaVar = this.h0;
        if (!z) {
            if (motionEvent.getAction() == 0 && motionEvent.getY() < this.a0 - bm.M(30.0f)) {
                tpaVar.dismiss();
                return true;
            }
        } else if (motionEvent.getAction() == 0 && tpaVar.g2 != 0 && motionEvent.getY() < tpaVar.g2 - bm.M(30.0f)) {
            tpaVar.dismiss();
            return true;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final void onLayout(boolean r13, int r14, int r15, int r16, int r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fpa.onLayout(boolean, int, int, int, int):void");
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
        fpa fpaVar = this;
        tpa tpaVar = fpaVar.h0;
        uoa uoaVar = tpaVar.x1;
        FrameLayout frameLayout = tpaVar.T1;
        uoa uoaVar2 = tpaVar.w1;
        bi9 bi9Var = tpaVar.v1;
        if (fpaVar.getLayoutParams().height > 0) {
            size = fpaVar.getLayoutParams().height;
        } else {
            size = View.MeasureSpec.getSize(i2);
        }
        jc5 jc5Var = tpaVar.y1;
        int i8 = 0;
        if (fpaVar.getLayoutParams().height <= 0) {
            z = true;
        } else {
            z = false;
        }
        jc5Var.G = z;
        ph4 ph4Var = tpaVar.A1;
        if (fpaVar.getLayoutParams().height <= 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        ph4Var.G = z2;
        if (!tpaVar.V) {
            fpaVar.U = true;
            int i9 = tpaVar.s0;
            fpaVar.setPadding(i9, tpaVar.x2.b, i9, 0);
            fpaVar.U = false;
        }
        int paddingTop = size - fpaVar.getPaddingTop();
        int max = Math.max(tpaVar.D1.b(), tpaVar.B1.b() - 1);
        int y = nu9.y(103.0f, Math.max(2, (int) Math.ceil(max / 4.0f)), bm.M(48.0f) + bm.M(103.0f)) + tpaVar.r0;
        if (bi9Var.getVisibility() != 8) {
            int y2 = nu9.y(103.0f, Math.max(2, (int) Math.ceil((tpaVar.C1.b() - 1) / 4.0f)), bm.M(48.0f) + bm.M(103.0f)) + tpaVar.r0;
            if (y2 > y) {
                y = bm.Y1(bi9Var.getAlpha(), y, y2);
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
        int M = bm.M(i4 + 100) + tpaVar.x2.d;
        if (uoaVar2.getPaddingTop() != i3 || uoaVar2.getPaddingBottom() != M) {
            fpaVar.U = true;
            uoaVar2.setPadding(0, i3, 0, M);
            bi9Var.setPadding(0, i3, 0, M);
            fpaVar.U = false;
        }
        if (tpaVar.d && fpaVar.getLayoutParams().height <= 0 && uoaVar.getPaddingTop() != i3) {
            fpaVar.U = true;
            if (frameLayout == null) {
                i10 = 0;
            }
            uoaVar.setPadding(0, 0, 0, bm.M(i10 + 60) + tpaVar.x2.d);
            fpaVar.U = false;
        }
        if (y >= size) {
            z3 = true;
        } else {
            z3 = false;
        }
        fpaVar.W = z3;
        if (z3) {
            i5 = 0;
        } else {
            i5 = size - y;
        }
        fpaVar.a0 = i5;
        fpaVar.U = true;
        tpaVar.z0(false);
        fpaVar.U = false;
        fpaVar.setMeasuredDimension(View.MeasureSpec.getSize(i), size);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, 1073741824);
        int size2 = View.MeasureSpec.getSize(i);
        int size3 = View.MeasureSpec.getSize(makeMeasureSpec);
        int i11 = tpaVar.s0;
        FrameLayout frameLayout2 = tpaVar.p1;
        yoa yoaVar = tpaVar.j1;
        int i12 = size2 - (i11 << 1);
        int J = fpaVar.J();
        tpaVar.E2 = J;
        if (!yoaVar.N && J <= bm.M(20.0f) && !yoaVar.e && !yoaVar.O) {
            fpaVar.U = true;
            yoaVar.k();
            fpaVar.U = false;
        }
        fpaVar.U = true;
        if (tpaVar.E2 <= bm.M(20.0f)) {
            if (!bm.E) {
                if (tpaVar.d) {
                    emojiPadding = 0;
                } else {
                    emojiPadding = yoaVar.getEmojiPadding();
                }
                size3 -= emojiPadding;
                makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size3, 1073741824);
            }
            if (yoaVar.e) {
                i7 = 8;
            } else {
                i7 = 0;
            }
            if (frameLayout2 != null) {
                frameLayout2.setVisibility(i7);
            }
            i6 = 8;
        } else {
            if (!yoaVar.o()) {
                yoaVar.k();
            }
            i6 = 8;
            if (frameLayout2 != null) {
                frameLayout2.setVisibility(8);
            }
        }
        int i13 = makeMeasureSpec;
        int i14 = size3;
        fpaVar.U = false;
        int childCount = fpaVar.getChildCount();
        while (i8 < childCount) {
            View childAt = fpaVar.getChildAt(i8);
            if (childAt != null && childAt.getVisibility() != i6) {
                if (yoaVar.n(childAt)) {
                    if (!bm.E && !bm.S1()) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(i12, 1073741824), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, 1073741824));
                    } else if (bm.S1()) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(i12, 1073741824), View.MeasureSpec.makeMeasureSpec(Math.min(bm.M(200.0f), fpaVar.getPaddingTop() + (i14 - tpaVar.x2.b)), 1073741824));
                    } else {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(i12, 1073741824), View.MeasureSpec.makeMeasureSpec(fpaVar.getPaddingTop() + (i14 - tpaVar.x2.b), 1073741824));
                    }
                } else {
                    fpaVar.measureChildWithMargins(childAt, i, 0, i13, 0);
                }
            }
            i8++;
            fpaVar = this;
        }
        tpaVar.P0();
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.h0.I && super.onTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }

    @Override
    public final void requestLayout() {
        if (this.U) {
            return;
        }
        super.requestLayout();
    }
}
