package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
public final class fva extends l4b {
    public boolean a0;
    public final RectF b0;
    public boolean c0;
    public int d0;
    public int e0;
    public int f0;
    public int g0;
    public int h0;
    public int i0;
    public final hn j0;
    public final tva k0;

    public fva(tva tvaVar, Context context) {
        super(context, null);
        this.k0 = tvaVar;
        this.a0 = false;
        this.b0 = new RectF();
        this.L = new eva(this, this);
        cm.B(j6c.u0(j6c.b5, tvaVar.K0));
        this.j0 = new hn(this, 0L, 350L, i83.h);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        tva tvaVar = this.k0;
        canvas.clipRect(0.0f, getPaddingTop() + tvaVar.n2, getMeasuredWidth(), getMeasuredHeight() + tvaVar.n2 + cm.M(50.0f));
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        hn0 hn0Var = this.k0.O2;
        if ((view instanceof i84) && hn0Var != null) {
            canvas.save();
            hn0Var.setBounds(0, view.getTop(), getMeasuredWidth(), getMeasuredHeight());
            canvas.clipPath(hn0Var.m());
            hn0Var.draw(canvas);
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
        tva tvaVar = this.k0;
        Drawable drawable = tvaVar.L1;
        FrameLayout frameLayout = tvaVar.v1;
        canvas.translate(0.0f, tvaVar.n2);
        int M2 = cm.M(6.0f) + (tvaVar.j2 - tvaVar.u0) + this.d0;
        int M3 = ((tvaVar.j2 - tvaVar.u0) - cm.M(13.0f)) + this.d0;
        tvaVar.R1 = M3;
        int M4 = cm.M(60.0f) + getMeasuredHeight();
        int i2 = tvaVar.u0;
        int i3 = M4 + i2;
        boolean z3 = true;
        if (!tvaVar.Y) {
            int i4 = tvaVar.A2.b;
            M2 += i4;
            if (this.c0 && M3 + i2 < i4) {
                z2 = true;
            } else {
                z2 = false;
            }
            f = this.j0.d(z2);
            M3 = cm.X1(f, M3 + i4, -i2);
        } else {
            f = 0.0f;
        }
        drawable.setBounds(0, M3, getMeasuredWidth(), i3);
        drawable.draw(canvas);
        float f2 = tvaVar.u0 + M3 + tvaVar.n2;
        if (tvaVar.q1 != f2) {
            tvaVar.q1 = f2;
            tvaVar.k1.invalidate();
        }
        if (frameLayout != null) {
            if (M3 <= tvaVar.A2.b && frameLayout.getChildCount() > 0) {
                frameLayout.setTranslationY(0.0f);
                w41 w41Var = w41.x;
                if (w41Var != null) {
                    a41 a41Var = w41Var.e;
                    if (a41Var != null) {
                        a41Var.setTop(true);
                    }
                    w41Var.b();
                }
            } else {
                frameLayout.setTranslationY(Math.max(0, ((M3 + tvaVar.u0) - frameLayout.getTop()) - frameLayout.getMeasuredHeight()));
            }
        }
        if (f < 1.0f) {
            float f3 = M2;
            float measuredWidth = (getMeasuredWidth() + cm.M(36.0f)) / 2;
            float M5 = cm.M(4.0f) + M2;
            RectF rectF = this.b0;
            rectF.set((getMeasuredWidth() - M) / 2, f3, measuredWidth, M5);
            j6c.q0.setColor(j6c.u0(j6c.rj, tvaVar.K0));
            j6c.q0.setAlpha((int) ((1.0f - f) * paint.getAlpha()));
            canvas.drawRoundRect(rectF, cm.M(2.0f), cm.M(2.0f), j6c.q0);
        }
        int systemUiVisibility = getSystemUiVisibility();
        if (cm.B(j6c.u0(j6c.b5, tvaVar.K0)) > 0.721f && 0.0f > tvaVar.A2.b * 0.5f) {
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
        tva tvaVar = this.k0;
        if (!z) {
            if (motionEvent.getAction() == 0 && motionEvent.getY() < this.d0 - cm.M(30.0f)) {
                tvaVar.dismiss();
                return true;
            }
        } else if (motionEvent.getAction() == 0 && tvaVar.j2 != 0 && motionEvent.getY() < tvaVar.j2 - cm.M(30.0f)) {
            tvaVar.dismiss();
            return true;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final void onLayout(boolean r13, int r14, int r15, int r16, int r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fva.onLayout(boolean, int, int, int, int):void");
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
        fva fvaVar = this;
        tva tvaVar = fvaVar.k0;
        uua uuaVar = tvaVar.A1;
        FrameLayout frameLayout = tvaVar.W1;
        uua uuaVar2 = tvaVar.z1;
        bn9 bn9Var = tvaVar.y1;
        if (fvaVar.getLayoutParams().height > 0) {
            size = fvaVar.getLayoutParams().height;
        } else {
            size = View.MeasureSpec.getSize(i2);
        }
        tg5 tg5Var = tvaVar.B1;
        int i8 = 0;
        if (fvaVar.getLayoutParams().height <= 0) {
            z = true;
        } else {
            z = false;
        }
        tg5Var.G = z;
        hl4 hl4Var = tvaVar.D1;
        if (fvaVar.getLayoutParams().height <= 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        hl4Var.G = z2;
        if (!tvaVar.Y) {
            fvaVar.a0 = true;
            int i9 = tvaVar.v0;
            fvaVar.setPadding(i9, tvaVar.A2.b, i9, 0);
            fvaVar.a0 = false;
        }
        int paddingTop = size - fvaVar.getPaddingTop();
        int max = Math.max(tvaVar.G1.b(), tvaVar.E1.b() - 1);
        int y = le9.y(103.0f, Math.max(2, (int) Math.ceil(max / 4.0f)), cm.M(48.0f) + cm.M(103.0f)) + tvaVar.u0;
        if (bn9Var.getVisibility() != 8) {
            int y2 = le9.y(103.0f, Math.max(2, (int) Math.ceil((tvaVar.F1.b() - 1) / 4.0f)), cm.M(48.0f) + cm.M(103.0f)) + tvaVar.u0;
            if (y2 > y) {
                y = cm.X1(bn9Var.getAlpha(), y, y2);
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
        int M = cm.M(i4 + 100) + tvaVar.A2.d;
        if (uuaVar2.getPaddingTop() != i3 || uuaVar2.getPaddingBottom() != M) {
            fvaVar.a0 = true;
            uuaVar2.setPadding(0, i3, 0, M);
            bn9Var.setPadding(0, i3, 0, M);
            fvaVar.a0 = false;
        }
        if (tvaVar.d && fvaVar.getLayoutParams().height <= 0 && uuaVar.getPaddingTop() != i3) {
            fvaVar.a0 = true;
            if (frameLayout == null) {
                i10 = 0;
            }
            uuaVar.setPadding(0, 0, 0, cm.M(i10 + 60) + tvaVar.A2.d);
            fvaVar.a0 = false;
        }
        if (y >= size) {
            z3 = true;
        } else {
            z3 = false;
        }
        fvaVar.c0 = z3;
        if (z3) {
            i5 = 0;
        } else {
            i5 = size - y;
        }
        fvaVar.d0 = i5;
        fvaVar.a0 = true;
        tvaVar.x0(false);
        fvaVar.a0 = false;
        fvaVar.setMeasuredDimension(View.MeasureSpec.getSize(i), size);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, 1073741824);
        int size2 = View.MeasureSpec.getSize(i);
        int size3 = View.MeasureSpec.getSize(makeMeasureSpec);
        int i11 = tvaVar.v0;
        FrameLayout frameLayout2 = tvaVar.s1;
        yua yuaVar = tvaVar.m1;
        int i12 = size2 - (i11 << 1);
        int J = fvaVar.J();
        tvaVar.H2 = J;
        if (!yuaVar.Q && J <= cm.M(20.0f) && !yuaVar.e && !yuaVar.R) {
            fvaVar.a0 = true;
            yuaVar.k();
            fvaVar.a0 = false;
        }
        fvaVar.a0 = true;
        if (tvaVar.H2 <= cm.M(20.0f)) {
            if (!cm.E) {
                if (tvaVar.d) {
                    emojiPadding = 0;
                } else {
                    emojiPadding = yuaVar.getEmojiPadding();
                }
                size3 -= emojiPadding;
                makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size3, 1073741824);
            }
            if (yuaVar.e) {
                i7 = 8;
            } else {
                i7 = 0;
            }
            if (frameLayout2 != null) {
                frameLayout2.setVisibility(i7);
            }
            i6 = 8;
        } else {
            if (!yuaVar.o()) {
                yuaVar.k();
            }
            i6 = 8;
            if (frameLayout2 != null) {
                frameLayout2.setVisibility(8);
            }
        }
        int i13 = makeMeasureSpec;
        int i14 = size3;
        fvaVar.a0 = false;
        int childCount = fvaVar.getChildCount();
        while (i8 < childCount) {
            View childAt = fvaVar.getChildAt(i8);
            if (childAt != null && childAt.getVisibility() != i6) {
                if (yuaVar.n(childAt)) {
                    if (!cm.E && !cm.R1()) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(i12, 1073741824), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, 1073741824));
                    } else if (cm.R1()) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(i12, 1073741824), View.MeasureSpec.makeMeasureSpec(Math.min(cm.M(200.0f), fvaVar.getPaddingTop() + (i14 - tvaVar.A2.b)), 1073741824));
                    } else {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(i12, 1073741824), View.MeasureSpec.makeMeasureSpec(fvaVar.getPaddingTop() + (i14 - tvaVar.A2.b), 1073741824));
                    }
                } else {
                    fvaVar.measureChildWithMargins(childAt, i, 0, i13, 0);
                }
            }
            i8++;
            fvaVar = this;
        }
        tvaVar.O0();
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
