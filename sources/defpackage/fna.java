package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
public final class fna extends nwa {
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
    public final una h0;

    public fna(una unaVar, Context context) {
        super(context, null);
        this.h0 = unaVar;
        this.U = false;
        this.V = new RectF();
        this.I = new ena(this, this);
        bm.B(eyb.u0(eyb.b5, unaVar.H0));
        this.g0 = new gn(this, 0L, 350L, f73.h);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        una unaVar = this.h0;
        canvas.clipRect(0.0f, getPaddingTop() + unaVar.k2, getMeasuredWidth(), getMeasuredHeight() + unaVar.k2 + bm.M(50.0f));
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        rm0 rm0Var = this.h0.L2;
        if ((view instanceof p54) && rm0Var != null) {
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
        una unaVar = this.h0;
        Drawable drawable = unaVar.I1;
        FrameLayout frameLayout = unaVar.s1;
        canvas.translate(0.0f, unaVar.k2);
        int M2 = bm.M(6.0f) + (unaVar.g2 - unaVar.r0) + this.a0;
        int M3 = ((unaVar.g2 - unaVar.r0) - bm.M(13.0f)) + this.a0;
        unaVar.O1 = M3;
        int M4 = bm.M(60.0f) + getMeasuredHeight();
        int i2 = unaVar.r0;
        int i3 = M4 + i2;
        boolean z3 = true;
        if (!unaVar.V) {
            int i4 = unaVar.x2.b;
            M2 += i4;
            if (this.W && M3 + i2 < i4) {
                z2 = true;
            } else {
                z2 = false;
            }
            f = this.g0.d(z2);
            M3 = bm.X1(f, M3 + i4, -i2);
        } else {
            f = 0.0f;
        }
        drawable.setBounds(0, M3, getMeasuredWidth(), i3);
        drawable.draw(canvas);
        float f2 = unaVar.r0 + M3 + unaVar.k2;
        if (unaVar.n1 != f2) {
            unaVar.n1 = f2;
            unaVar.h1.invalidate();
        }
        if (frameLayout != null) {
            if (M3 <= unaVar.x2.b && frameLayout.getChildCount() > 0) {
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
                frameLayout.setTranslationY(Math.max(0, ((M3 + unaVar.r0) - frameLayout.getTop()) - frameLayout.getMeasuredHeight()));
            }
        }
        if (f < 1.0f) {
            float f3 = M2;
            float measuredWidth = (getMeasuredWidth() + bm.M(36.0f)) / 2;
            float M5 = bm.M(4.0f) + M2;
            RectF rectF = this.V;
            rectF.set((getMeasuredWidth() - M) / 2, f3, measuredWidth, M5);
            eyb.q0.setColor(eyb.u0(eyb.rj, unaVar.H0));
            eyb.q0.setAlpha((int) ((1.0f - f) * paint.getAlpha()));
            canvas.drawRoundRect(rectF, bm.M(2.0f), bm.M(2.0f), eyb.q0);
        }
        int systemUiVisibility = getSystemUiVisibility();
        if (bm.B(eyb.u0(eyb.b5, unaVar.H0)) > 0.721f && 0.0f > unaVar.x2.b * 0.5f) {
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
        una unaVar = this.h0;
        if (!z) {
            if (motionEvent.getAction() == 0 && motionEvent.getY() < this.a0 - bm.M(30.0f)) {
                unaVar.dismiss();
                return true;
            }
        } else if (motionEvent.getAction() == 0 && unaVar.g2 != 0 && motionEvent.getY() < unaVar.g2 - bm.M(30.0f)) {
            unaVar.dismiss();
            return true;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final void onLayout(boolean r13, int r14, int r15, int r16, int r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fna.onLayout(boolean, int, int, int, int):void");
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
        fna fnaVar = this;
        una unaVar = fnaVar.h0;
        uma umaVar = unaVar.x1;
        FrameLayout frameLayout = unaVar.T1;
        uma umaVar2 = unaVar.w1;
        eg9 eg9Var = unaVar.v1;
        if (fnaVar.getLayoutParams().height > 0) {
            size = fnaVar.getLayoutParams().height;
        } else {
            size = View.MeasureSpec.getSize(i2);
        }
        bc5 bc5Var = unaVar.y1;
        int i8 = 0;
        if (fnaVar.getLayoutParams().height <= 0) {
            z = true;
        } else {
            z = false;
        }
        bc5Var.G = z;
        sh4 sh4Var = unaVar.A1;
        if (fnaVar.getLayoutParams().height <= 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        sh4Var.G = z2;
        if (!unaVar.V) {
            fnaVar.U = true;
            int i9 = unaVar.s0;
            fnaVar.setPadding(i9, unaVar.x2.b, i9, 0);
            fnaVar.U = false;
        }
        int paddingTop = size - fnaVar.getPaddingTop();
        int max = Math.max(unaVar.D1.b(), unaVar.B1.b() - 1);
        int x = qs9.x(103.0f, Math.max(2, (int) Math.ceil(max / 4.0f)), bm.M(48.0f) + bm.M(103.0f)) + unaVar.r0;
        if (eg9Var.getVisibility() != 8) {
            int x2 = qs9.x(103.0f, Math.max(2, (int) Math.ceil((unaVar.C1.b() - 1) / 4.0f)), bm.M(48.0f) + bm.M(103.0f)) + unaVar.r0;
            if (x2 > x) {
                x = bm.X1(eg9Var.getAlpha(), x, x2);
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
        int M = bm.M(i4 + 100) + unaVar.x2.d;
        if (umaVar2.getPaddingTop() != i3 || umaVar2.getPaddingBottom() != M) {
            fnaVar.U = true;
            umaVar2.setPadding(0, i3, 0, M);
            eg9Var.setPadding(0, i3, 0, M);
            fnaVar.U = false;
        }
        if (unaVar.d && fnaVar.getLayoutParams().height <= 0 && umaVar.getPaddingTop() != i3) {
            fnaVar.U = true;
            if (frameLayout == null) {
                i10 = 0;
            }
            umaVar.setPadding(0, 0, 0, bm.M(i10 + 60) + unaVar.x2.d);
            fnaVar.U = false;
        }
        if (x >= size) {
            z3 = true;
        } else {
            z3 = false;
        }
        fnaVar.W = z3;
        if (z3) {
            i5 = 0;
        } else {
            i5 = size - x;
        }
        fnaVar.a0 = i5;
        fnaVar.U = true;
        unaVar.y0(false);
        fnaVar.U = false;
        fnaVar.setMeasuredDimension(View.MeasureSpec.getSize(i), size);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, 1073741824);
        int size2 = View.MeasureSpec.getSize(i);
        int size3 = View.MeasureSpec.getSize(makeMeasureSpec);
        int i11 = unaVar.s0;
        FrameLayout frameLayout2 = unaVar.p1;
        yma ymaVar = unaVar.j1;
        int i12 = size2 - (i11 << 1);
        int J = fnaVar.J();
        unaVar.E2 = J;
        if (!ymaVar.N && J <= bm.M(20.0f) && !ymaVar.e && !ymaVar.O) {
            fnaVar.U = true;
            ymaVar.k();
            fnaVar.U = false;
        }
        fnaVar.U = true;
        if (unaVar.E2 <= bm.M(20.0f)) {
            if (!bm.E) {
                if (unaVar.d) {
                    emojiPadding = 0;
                } else {
                    emojiPadding = ymaVar.getEmojiPadding();
                }
                size3 -= emojiPadding;
                makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size3, 1073741824);
            }
            if (ymaVar.e) {
                i7 = 8;
            } else {
                i7 = 0;
            }
            if (frameLayout2 != null) {
                frameLayout2.setVisibility(i7);
            }
            i6 = 8;
        } else {
            if (!ymaVar.o()) {
                ymaVar.k();
            }
            i6 = 8;
            if (frameLayout2 != null) {
                frameLayout2.setVisibility(8);
            }
        }
        int i13 = makeMeasureSpec;
        int i14 = size3;
        fnaVar.U = false;
        int childCount = fnaVar.getChildCount();
        while (i8 < childCount) {
            View childAt = fnaVar.getChildAt(i8);
            if (childAt != null && childAt.getVisibility() != i6) {
                if (ymaVar.n(childAt)) {
                    if (!bm.E && !bm.R1()) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(i12, 1073741824), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, 1073741824));
                    } else if (bm.R1()) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(i12, 1073741824), View.MeasureSpec.makeMeasureSpec(Math.min(bm.M(200.0f), fnaVar.getPaddingTop() + (i14 - unaVar.x2.b)), 1073741824));
                    } else {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(i12, 1073741824), View.MeasureSpec.makeMeasureSpec(fnaVar.getPaddingTop() + (i14 - unaVar.x2.b), 1073741824));
                    }
                } else {
                    fnaVar.measureChildWithMargins(childAt, i, 0, i13, 0);
                }
            }
            i8++;
            fnaVar = this;
        }
        unaVar.O0();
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
