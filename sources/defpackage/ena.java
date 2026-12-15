package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
public final class ena extends mwa {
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
    public final tna h0;

    public ena(tna tnaVar, Context context) {
        super(context, null);
        this.h0 = tnaVar;
        this.U = false;
        this.V = new RectF();
        this.I = new dna(this, this);
        bm.B(cyb.u0(cyb.b5, tnaVar.H0));
        this.g0 = new gn(this, 0L, 350L, f73.h);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        tna tnaVar = this.h0;
        canvas.clipRect(0.0f, getPaddingTop() + tnaVar.k2, getMeasuredWidth(), getMeasuredHeight() + tnaVar.k2 + bm.M(50.0f));
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        rm0 rm0Var = this.h0.L2;
        if ((view instanceof o54) && rm0Var != null) {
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
        tna tnaVar = this.h0;
        Drawable drawable = tnaVar.I1;
        FrameLayout frameLayout = tnaVar.s1;
        canvas.translate(0.0f, tnaVar.k2);
        int M2 = bm.M(6.0f) + (tnaVar.g2 - tnaVar.r0) + this.a0;
        int M3 = ((tnaVar.g2 - tnaVar.r0) - bm.M(13.0f)) + this.a0;
        tnaVar.O1 = M3;
        int M4 = bm.M(60.0f) + getMeasuredHeight();
        int i2 = tnaVar.r0;
        int i3 = M4 + i2;
        boolean z3 = true;
        if (!tnaVar.V) {
            int i4 = tnaVar.x2.b;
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
        float f2 = tnaVar.r0 + M3 + tnaVar.k2;
        if (tnaVar.n1 != f2) {
            tnaVar.n1 = f2;
            tnaVar.h1.invalidate();
        }
        if (frameLayout != null) {
            if (M3 <= tnaVar.x2.b && frameLayout.getChildCount() > 0) {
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
                frameLayout.setTranslationY(Math.max(0, ((M3 + tnaVar.r0) - frameLayout.getTop()) - frameLayout.getMeasuredHeight()));
            }
        }
        if (f < 1.0f) {
            float f3 = M2;
            float measuredWidth = (getMeasuredWidth() + bm.M(36.0f)) / 2;
            float M5 = bm.M(4.0f) + M2;
            RectF rectF = this.V;
            rectF.set((getMeasuredWidth() - M) / 2, f3, measuredWidth, M5);
            cyb.q0.setColor(cyb.u0(cyb.rj, tnaVar.H0));
            cyb.q0.setAlpha((int) ((1.0f - f) * paint.getAlpha()));
            canvas.drawRoundRect(rectF, bm.M(2.0f), bm.M(2.0f), cyb.q0);
        }
        int systemUiVisibility = getSystemUiVisibility();
        if (bm.B(cyb.u0(cyb.b5, tnaVar.H0)) > 0.721f && 0.0f > tnaVar.x2.b * 0.5f) {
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
        tna tnaVar = this.h0;
        if (!z) {
            if (motionEvent.getAction() == 0 && motionEvent.getY() < this.a0 - bm.M(30.0f)) {
                tnaVar.dismiss();
                return true;
            }
        } else if (motionEvent.getAction() == 0 && tnaVar.g2 != 0 && motionEvent.getY() < tnaVar.g2 - bm.M(30.0f)) {
            tnaVar.dismiss();
            return true;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final void onLayout(boolean r13, int r14, int r15, int r16, int r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ena.onLayout(boolean, int, int, int, int):void");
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
        ena enaVar = this;
        tna tnaVar = enaVar.h0;
        tma tmaVar = tnaVar.x1;
        FrameLayout frameLayout = tnaVar.T1;
        tma tmaVar2 = tnaVar.w1;
        dg9 dg9Var = tnaVar.v1;
        if (enaVar.getLayoutParams().height > 0) {
            size = enaVar.getLayoutParams().height;
        } else {
            size = View.MeasureSpec.getSize(i2);
        }
        ac5 ac5Var = tnaVar.y1;
        int i8 = 0;
        if (enaVar.getLayoutParams().height <= 0) {
            z = true;
        } else {
            z = false;
        }
        ac5Var.G = z;
        rh4 rh4Var = tnaVar.A1;
        if (enaVar.getLayoutParams().height <= 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        rh4Var.G = z2;
        if (!tnaVar.V) {
            enaVar.U = true;
            int i9 = tnaVar.s0;
            enaVar.setPadding(i9, tnaVar.x2.b, i9, 0);
            enaVar.U = false;
        }
        int paddingTop = size - enaVar.getPaddingTop();
        int max = Math.max(tnaVar.D1.b(), tnaVar.B1.b() - 1);
        int x = ps9.x(103.0f, Math.max(2, (int) Math.ceil(max / 4.0f)), bm.M(48.0f) + bm.M(103.0f)) + tnaVar.r0;
        if (dg9Var.getVisibility() != 8) {
            int x2 = ps9.x(103.0f, Math.max(2, (int) Math.ceil((tnaVar.C1.b() - 1) / 4.0f)), bm.M(48.0f) + bm.M(103.0f)) + tnaVar.r0;
            if (x2 > x) {
                x = bm.X1(dg9Var.getAlpha(), x, x2);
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
        int M = bm.M(i4 + 100) + tnaVar.x2.d;
        if (tmaVar2.getPaddingTop() != i3 || tmaVar2.getPaddingBottom() != M) {
            enaVar.U = true;
            tmaVar2.setPadding(0, i3, 0, M);
            dg9Var.setPadding(0, i3, 0, M);
            enaVar.U = false;
        }
        if (tnaVar.d && enaVar.getLayoutParams().height <= 0 && tmaVar.getPaddingTop() != i3) {
            enaVar.U = true;
            if (frameLayout == null) {
                i10 = 0;
            }
            tmaVar.setPadding(0, 0, 0, bm.M(i10 + 60) + tnaVar.x2.d);
            enaVar.U = false;
        }
        if (x >= size) {
            z3 = true;
        } else {
            z3 = false;
        }
        enaVar.W = z3;
        if (z3) {
            i5 = 0;
        } else {
            i5 = size - x;
        }
        enaVar.a0 = i5;
        enaVar.U = true;
        tnaVar.y0(false);
        enaVar.U = false;
        enaVar.setMeasuredDimension(View.MeasureSpec.getSize(i), size);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, 1073741824);
        int size2 = View.MeasureSpec.getSize(i);
        int size3 = View.MeasureSpec.getSize(makeMeasureSpec);
        int i11 = tnaVar.s0;
        FrameLayout frameLayout2 = tnaVar.p1;
        xma xmaVar = tnaVar.j1;
        int i12 = size2 - (i11 << 1);
        int J = enaVar.J();
        tnaVar.E2 = J;
        if (!xmaVar.N && J <= bm.M(20.0f) && !xmaVar.e && !xmaVar.O) {
            enaVar.U = true;
            xmaVar.k();
            enaVar.U = false;
        }
        enaVar.U = true;
        if (tnaVar.E2 <= bm.M(20.0f)) {
            if (!bm.E) {
                if (tnaVar.d) {
                    emojiPadding = 0;
                } else {
                    emojiPadding = xmaVar.getEmojiPadding();
                }
                size3 -= emojiPadding;
                makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size3, 1073741824);
            }
            if (xmaVar.e) {
                i7 = 8;
            } else {
                i7 = 0;
            }
            if (frameLayout2 != null) {
                frameLayout2.setVisibility(i7);
            }
            i6 = 8;
        } else {
            if (!xmaVar.o()) {
                xmaVar.k();
            }
            i6 = 8;
            if (frameLayout2 != null) {
                frameLayout2.setVisibility(8);
            }
        }
        int i13 = makeMeasureSpec;
        int i14 = size3;
        enaVar.U = false;
        int childCount = enaVar.getChildCount();
        while (i8 < childCount) {
            View childAt = enaVar.getChildAt(i8);
            if (childAt != null && childAt.getVisibility() != i6) {
                if (xmaVar.n(childAt)) {
                    if (!bm.E && !bm.R1()) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(i12, 1073741824), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, 1073741824));
                    } else if (bm.R1()) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(i12, 1073741824), View.MeasureSpec.makeMeasureSpec(Math.min(bm.M(200.0f), enaVar.getPaddingTop() + (i14 - tnaVar.x2.b)), 1073741824));
                    } else {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(i12, 1073741824), View.MeasureSpec.makeMeasureSpec(enaVar.getPaddingTop() + (i14 - tnaVar.x2.b), 1073741824));
                    }
                } else {
                    enaVar.measureChildWithMargins(childAt, i, 0, i13, 0);
                }
            }
            i8++;
            enaVar = this;
        }
        tnaVar.O0();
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
