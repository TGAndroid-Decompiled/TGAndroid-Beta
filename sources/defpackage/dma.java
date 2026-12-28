package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
public final class dma extends zua {
    public boolean a0;
    public final RectF b0;
    public boolean c0;
    public int d0;
    public int e0;
    public int f0;
    public int g0;
    public int h0;
    public int i0;
    public final sn j0;
    public final rma k0;

    public dma(rma rmaVar, Context context) {
        super(context, null);
        this.k0 = rmaVar;
        this.a0 = false;
        this.b0 = new RectF();
        this.L = new cma(this, this);
        nm.B(aje.u0(aje.b5, rmaVar.K0));
        this.j0 = new sn(this, 0L, 350L, h63.h);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        rma rmaVar = this.k0;
        canvas.clipRect(0.0f, getPaddingTop() + rmaVar.n2, getMeasuredWidth(), getMeasuredHeight() + rmaVar.n2 + nm.M(50.0f));
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        in0 in0Var = this.k0.O2;
        if ((view instanceof t54) && in0Var != null) {
            canvas.save();
            in0Var.setBounds(0, view.getTop(), getMeasuredWidth(), getMeasuredHeight());
            canvas.clipPath(in0Var.m());
            in0Var.draw(canvas);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ib ibVar = this.L;
        ibVar.b = this;
        ibVar.c();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.L.d();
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
        rma rmaVar = this.k0;
        Drawable drawable = rmaVar.L1;
        FrameLayout frameLayout = rmaVar.v1;
        canvas.translate(0.0f, rmaVar.n2);
        int M2 = nm.M(6.0f) + (rmaVar.j2 - rmaVar.u0) + this.d0;
        int M3 = ((rmaVar.j2 - rmaVar.u0) - nm.M(13.0f)) + this.d0;
        rmaVar.R1 = M3;
        int M4 = nm.M(60.0f) + getMeasuredHeight();
        int i2 = rmaVar.u0;
        int i3 = M4 + i2;
        boolean z3 = true;
        if (!rmaVar.Y) {
            int i4 = rmaVar.A2.b;
            M2 += i4;
            if (this.c0 && M3 + i2 < i4) {
                z2 = true;
            } else {
                z2 = false;
            }
            f = this.j0.e(z2);
            M3 = nm.Y1(f, M3 + i4, -i2);
        } else {
            f = 0.0f;
        }
        drawable.setBounds(0, M3, getMeasuredWidth(), i3);
        drawable.draw(canvas);
        float f2 = rmaVar.u0 + M3 + rmaVar.n2;
        if (rmaVar.q1 != f2) {
            rmaVar.q1 = f2;
            rmaVar.k1.invalidate();
        }
        if (frameLayout != null) {
            if (M3 <= rmaVar.A2.b && frameLayout.getChildCount() > 0) {
                frameLayout.setTranslationY(0.0f);
                n41 n41Var = n41.x;
                if (n41Var != null) {
                    s31 s31Var = n41Var.e;
                    if (s31Var != null) {
                        s31Var.setTop(true);
                    }
                    n41Var.b();
                }
            } else {
                frameLayout.setTranslationY(Math.max(0, ((M3 + rmaVar.u0) - frameLayout.getTop()) - frameLayout.getMeasuredHeight()));
            }
        }
        if (f < 1.0f) {
            float f3 = M2;
            float measuredWidth = (getMeasuredWidth() + nm.M(36.0f)) / 2;
            float M5 = nm.M(4.0f) + M2;
            RectF rectF = this.b0;
            rectF.set((getMeasuredWidth() - M) / 2, f3, measuredWidth, M5);
            aje.q0.setColor(aje.u0(aje.rj, rmaVar.K0));
            aje.q0.setAlpha((int) ((1.0f - f) * paint.getAlpha()));
            canvas.drawRoundRect(rectF, nm.M(2.0f), nm.M(2.0f), aje.q0);
        }
        int systemUiVisibility = getSystemUiVisibility();
        if (nm.B(aje.u0(aje.b5, rmaVar.K0)) > 0.721f && 0.0f > rmaVar.A2.b * 0.5f) {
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
        this.e0 = this.d0;
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z = this.c0;
        rma rmaVar = this.k0;
        if (!z) {
            if (motionEvent.getAction() == 0 && motionEvent.getY() < this.d0 - nm.M(30.0f)) {
                rmaVar.dismiss();
                return true;
            }
        } else if (motionEvent.getAction() == 0 && rmaVar.j2 != 0 && motionEvent.getY() < rmaVar.j2 - nm.M(30.0f)) {
            rmaVar.dismiss();
            return true;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final void onLayout(boolean r13, int r14, int r15, int r16, int r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dma.onLayout(boolean, int, int, int, int):void");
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
        dma dmaVar = this;
        rma rmaVar = dmaVar.k0;
        sla slaVar = rmaVar.A1;
        FrameLayout frameLayout = rmaVar.W1;
        sla slaVar2 = rmaVar.z1;
        kf9 kf9Var = rmaVar.y1;
        if (dmaVar.getLayoutParams().height > 0) {
            size = dmaVar.getLayoutParams().height;
        } else {
            size = View.MeasureSpec.getSize(i2);
        }
        nd5 nd5Var = rmaVar.B1;
        int i8 = 0;
        if (dmaVar.getLayoutParams().height <= 0) {
            z = true;
        } else {
            z = false;
        }
        nd5Var.G = z;
        li4 li4Var = rmaVar.D1;
        if (dmaVar.getLayoutParams().height <= 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        li4Var.G = z2;
        if (!rmaVar.Y) {
            dmaVar.a0 = true;
            int i9 = rmaVar.v0;
            dmaVar.setPadding(i9, rmaVar.A2.b, i9, 0);
            dmaVar.a0 = false;
        }
        int paddingTop = size - dmaVar.getPaddingTop();
        int max = Math.max(rmaVar.G1.b(), rmaVar.E1.b() - 1);
        int x = g59.x(103.0f, Math.max(2, (int) Math.ceil(max / 4.0f)), nm.M(48.0f) + nm.M(103.0f)) + rmaVar.u0;
        if (kf9Var.getVisibility() != 8) {
            int x2 = g59.x(103.0f, Math.max(2, (int) Math.ceil((rmaVar.F1.b() - 1) / 4.0f)), nm.M(48.0f) + nm.M(103.0f)) + rmaVar.u0;
            if (x2 > x) {
                x = nm.Y1(kf9Var.getAlpha(), x, x2);
            }
        }
        if (x < paddingTop) {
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
        int M = nm.M(i4 + 100) + rmaVar.A2.d;
        if (slaVar2.getPaddingTop() != i3 || slaVar2.getPaddingBottom() != M) {
            dmaVar.a0 = true;
            slaVar2.setPadding(0, i3, 0, M);
            kf9Var.setPadding(0, i3, 0, M);
            dmaVar.a0 = false;
        }
        if (rmaVar.d && dmaVar.getLayoutParams().height <= 0 && slaVar.getPaddingTop() != i3) {
            dmaVar.a0 = true;
            if (frameLayout == null) {
                i10 = 0;
            }
            slaVar.setPadding(0, 0, 0, nm.M(i10 + 60) + rmaVar.A2.d);
            dmaVar.a0 = false;
        }
        if (x >= size) {
            z3 = true;
        } else {
            z3 = false;
        }
        dmaVar.c0 = z3;
        if (z3) {
            i5 = 0;
        } else {
            i5 = size - x;
        }
        dmaVar.d0 = i5;
        dmaVar.a0 = true;
        rmaVar.z0(false);
        dmaVar.a0 = false;
        dmaVar.setMeasuredDimension(View.MeasureSpec.getSize(i), size);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, 1073741824);
        int size2 = View.MeasureSpec.getSize(i);
        int size3 = View.MeasureSpec.getSize(makeMeasureSpec);
        int i11 = rmaVar.v0;
        FrameLayout frameLayout2 = rmaVar.s1;
        wla wlaVar = rmaVar.m1;
        int i12 = size2 - (i11 << 1);
        int J = dmaVar.J();
        rmaVar.H2 = J;
        if (!wlaVar.Q && J <= nm.M(20.0f) && !wlaVar.e && !wlaVar.R) {
            dmaVar.a0 = true;
            wlaVar.k();
            dmaVar.a0 = false;
        }
        dmaVar.a0 = true;
        if (rmaVar.H2 <= nm.M(20.0f)) {
            if (!nm.E) {
                if (rmaVar.d) {
                    emojiPadding = 0;
                } else {
                    emojiPadding = wlaVar.getEmojiPadding();
                }
                size3 -= emojiPadding;
                makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size3, 1073741824);
            }
            if (wlaVar.e) {
                i7 = 8;
            } else {
                i7 = 0;
            }
            if (frameLayout2 != null) {
                frameLayout2.setVisibility(i7);
            }
            i6 = 8;
        } else {
            if (!wlaVar.o()) {
                wlaVar.k();
            }
            i6 = 8;
            if (frameLayout2 != null) {
                frameLayout2.setVisibility(8);
            }
        }
        int i13 = makeMeasureSpec;
        int i14 = size3;
        dmaVar.a0 = false;
        int childCount = dmaVar.getChildCount();
        while (i8 < childCount) {
            View childAt = dmaVar.getChildAt(i8);
            if (childAt != null && childAt.getVisibility() != i6) {
                if (wlaVar.n(childAt)) {
                    if (!nm.E && !nm.S1()) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(i12, 1073741824), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, 1073741824));
                    } else if (nm.S1()) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(i12, 1073741824), View.MeasureSpec.makeMeasureSpec(Math.min(nm.M(200.0f), dmaVar.getPaddingTop() + (i14 - rmaVar.A2.b)), 1073741824));
                    } else {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(i12, 1073741824), View.MeasureSpec.makeMeasureSpec(dmaVar.getPaddingTop() + (i14 - rmaVar.A2.b), 1073741824));
                    }
                } else {
                    dmaVar.measureChildWithMargins(childAt, i, 0, i13, 0);
                }
            }
            i8++;
            dmaVar = this;
        }
        rmaVar.P0();
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.k0.L && super.onTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }

    @Override
    public final void requestLayout() {
        if (this.a0) {
            return;
        }
        super.requestLayout();
    }
}
