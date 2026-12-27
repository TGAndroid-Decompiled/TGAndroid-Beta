package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
public final class nwa extends b6b {
    public boolean a0;
    public final RectF b0;
    public boolean c0;
    public int d0;
    public int e0;
    public int f0;
    public int g0;
    public int h0;
    public int i0;
    public final go j0;
    public final bxa k0;

    public nwa(bxa bxaVar, Context context) {
        super(context, null);
        this.k0 = bxaVar;
        this.a0 = false;
        this.b0 = new RectF();
        this.L = new mwa(this, this);
        an.B(ord.u0(ord.b5, bxaVar.K0));
        this.j0 = new go(this, 0L, 350L, d93.h);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        bxa bxaVar = this.k0;
        canvas.clipRect(0.0f, getPaddingTop() + bxaVar.n2, getMeasuredWidth(), getMeasuredHeight() + bxaVar.n2 + an.M(50.0f));
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        eo0 eo0Var = this.k0.O2;
        if ((view instanceof j94) && eo0Var != null) {
            canvas.save();
            eo0Var.setBounds(0, view.getTop(), getMeasuredWidth(), getMeasuredHeight());
            canvas.clipPath(eo0Var.m());
            eo0Var.draw(canvas);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        kb kbVar = this.L;
        kbVar.b = this;
        kbVar.c();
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
        bxa bxaVar = this.k0;
        Drawable drawable = bxaVar.L1;
        FrameLayout frameLayout = bxaVar.v1;
        canvas.translate(0.0f, bxaVar.n2);
        int M2 = an.M(6.0f) + (bxaVar.j2 - bxaVar.u0) + this.d0;
        int M3 = ((bxaVar.j2 - bxaVar.u0) - an.M(13.0f)) + this.d0;
        bxaVar.R1 = M3;
        int M4 = an.M(60.0f) + getMeasuredHeight();
        int i2 = bxaVar.u0;
        int i3 = M4 + i2;
        boolean z3 = true;
        if (!bxaVar.Y) {
            int i4 = bxaVar.A2.b;
            M2 += i4;
            if (this.c0 && M3 + i2 < i4) {
                z2 = true;
            } else {
                z2 = false;
            }
            f = this.j0.e(z2);
            M3 = an.Y1(f, M3 + i4, -i2);
        } else {
            f = 0.0f;
        }
        drawable.setBounds(0, M3, getMeasuredWidth(), i3);
        drawable.draw(canvas);
        float f2 = bxaVar.u0 + M3 + bxaVar.n2;
        if (bxaVar.q1 != f2) {
            bxaVar.q1 = f2;
            bxaVar.k1.invalidate();
        }
        if (frameLayout != null) {
            if (M3 <= bxaVar.A2.b && frameLayout.getChildCount() > 0) {
                frameLayout.setTranslationY(0.0f);
                q51 q51Var = q51.x;
                if (q51Var != null) {
                    u41 u41Var = q51Var.e;
                    if (u41Var != null) {
                        u41Var.setTop(true);
                    }
                    q51Var.b();
                }
            } else {
                frameLayout.setTranslationY(Math.max(0, ((M3 + bxaVar.u0) - frameLayout.getTop()) - frameLayout.getMeasuredHeight()));
            }
        }
        if (f < 1.0f) {
            float f3 = M2;
            float measuredWidth = (getMeasuredWidth() + an.M(36.0f)) / 2;
            float M5 = an.M(4.0f) + M2;
            RectF rectF = this.b0;
            rectF.set((getMeasuredWidth() - M) / 2, f3, measuredWidth, M5);
            ord.q0.setColor(ord.u0(ord.rj, bxaVar.K0));
            ord.q0.setAlpha((int) ((1.0f - f) * paint.getAlpha()));
            canvas.drawRoundRect(rectF, an.M(2.0f), an.M(2.0f), ord.q0);
        }
        int systemUiVisibility = getSystemUiVisibility();
        if (an.B(ord.u0(ord.b5, bxaVar.K0)) > 0.721f && 0.0f > bxaVar.A2.b * 0.5f) {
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
        bxa bxaVar = this.k0;
        if (!z) {
            if (motionEvent.getAction() == 0 && motionEvent.getY() < this.d0 - an.M(30.0f)) {
                bxaVar.dismiss();
                return true;
            }
        } else if (motionEvent.getAction() == 0 && bxaVar.j2 != 0 && motionEvent.getY() < bxaVar.j2 - an.M(30.0f)) {
            bxaVar.dismiss();
            return true;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final void onLayout(boolean r13, int r14, int r15, int r16, int r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nwa.onLayout(boolean, int, int, int, int):void");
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
        nwa nwaVar = this;
        bxa bxaVar = nwaVar.k0;
        cwa cwaVar = bxaVar.A1;
        FrameLayout frameLayout = bxaVar.W1;
        cwa cwaVar2 = bxaVar.z1;
        oo9 oo9Var = bxaVar.y1;
        if (nwaVar.getLayoutParams().height > 0) {
            size = nwaVar.getLayoutParams().height;
        } else {
            size = View.MeasureSpec.getSize(i2);
        }
        rh5 rh5Var = bxaVar.B1;
        int i8 = 0;
        if (nwaVar.getLayoutParams().height <= 0) {
            z = true;
        } else {
            z = false;
        }
        rh5Var.G = z;
        em4 em4Var = bxaVar.D1;
        if (nwaVar.getLayoutParams().height <= 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        em4Var.G = z2;
        if (!bxaVar.Y) {
            nwaVar.a0 = true;
            int i9 = bxaVar.v0;
            nwaVar.setPadding(i9, bxaVar.A2.b, i9, 0);
            nwaVar.a0 = false;
        }
        int paddingTop = size - nwaVar.getPaddingTop();
        int max = Math.max(bxaVar.G1.b(), bxaVar.E1.b() - 1);
        int x = de9.x(103.0f, Math.max(2, (int) Math.ceil(max / 4.0f)), an.M(48.0f) + an.M(103.0f)) + bxaVar.u0;
        if (oo9Var.getVisibility() != 8) {
            int x2 = de9.x(103.0f, Math.max(2, (int) Math.ceil((bxaVar.F1.b() - 1) / 4.0f)), an.M(48.0f) + an.M(103.0f)) + bxaVar.u0;
            if (x2 > x) {
                x = an.Y1(oo9Var.getAlpha(), x, x2);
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
        int M = an.M(i4 + 100) + bxaVar.A2.d;
        if (cwaVar2.getPaddingTop() != i3 || cwaVar2.getPaddingBottom() != M) {
            nwaVar.a0 = true;
            cwaVar2.setPadding(0, i3, 0, M);
            oo9Var.setPadding(0, i3, 0, M);
            nwaVar.a0 = false;
        }
        if (bxaVar.d && nwaVar.getLayoutParams().height <= 0 && cwaVar.getPaddingTop() != i3) {
            nwaVar.a0 = true;
            if (frameLayout == null) {
                i10 = 0;
            }
            cwaVar.setPadding(0, 0, 0, an.M(i10 + 60) + bxaVar.A2.d);
            nwaVar.a0 = false;
        }
        if (x >= size) {
            z3 = true;
        } else {
            z3 = false;
        }
        nwaVar.c0 = z3;
        if (z3) {
            i5 = 0;
        } else {
            i5 = size - x;
        }
        nwaVar.d0 = i5;
        nwaVar.a0 = true;
        bxaVar.z0(false);
        nwaVar.a0 = false;
        nwaVar.setMeasuredDimension(View.MeasureSpec.getSize(i), size);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, 1073741824);
        int size2 = View.MeasureSpec.getSize(i);
        int size3 = View.MeasureSpec.getSize(makeMeasureSpec);
        int i11 = bxaVar.v0;
        FrameLayout frameLayout2 = bxaVar.s1;
        gwa gwaVar = bxaVar.m1;
        int i12 = size2 - (i11 << 1);
        int J = nwaVar.J();
        bxaVar.H2 = J;
        if (!gwaVar.Q && J <= an.M(20.0f) && !gwaVar.e && !gwaVar.R) {
            nwaVar.a0 = true;
            gwaVar.k();
            nwaVar.a0 = false;
        }
        nwaVar.a0 = true;
        if (bxaVar.H2 <= an.M(20.0f)) {
            if (!an.E) {
                if (bxaVar.d) {
                    emojiPadding = 0;
                } else {
                    emojiPadding = gwaVar.getEmojiPadding();
                }
                size3 -= emojiPadding;
                makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size3, 1073741824);
            }
            if (gwaVar.e) {
                i7 = 8;
            } else {
                i7 = 0;
            }
            if (frameLayout2 != null) {
                frameLayout2.setVisibility(i7);
            }
            i6 = 8;
        } else {
            if (!gwaVar.o()) {
                gwaVar.k();
            }
            i6 = 8;
            if (frameLayout2 != null) {
                frameLayout2.setVisibility(8);
            }
        }
        int i13 = makeMeasureSpec;
        int i14 = size3;
        nwaVar.a0 = false;
        int childCount = nwaVar.getChildCount();
        while (i8 < childCount) {
            View childAt = nwaVar.getChildAt(i8);
            if (childAt != null && childAt.getVisibility() != i6) {
                if (gwaVar.n(childAt)) {
                    if (!an.E && !an.S1()) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(i12, 1073741824), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, 1073741824));
                    } else if (an.S1()) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(i12, 1073741824), View.MeasureSpec.makeMeasureSpec(Math.min(an.M(200.0f), nwaVar.getPaddingTop() + (i14 - bxaVar.A2.b)), 1073741824));
                    } else {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(i12, 1073741824), View.MeasureSpec.makeMeasureSpec(nwaVar.getPaddingTop() + (i14 - bxaVar.A2.b), 1073741824));
                    }
                } else {
                    nwaVar.measureChildWithMargins(childAt, i, 0, i13, 0);
                }
            }
            i8++;
            nwaVar = this;
        }
        bxaVar.P0();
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
