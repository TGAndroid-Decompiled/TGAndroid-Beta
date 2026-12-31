package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
public final class oha extends cqa {
    public boolean a0;
    public final RectF b0;
    public boolean c0;
    public int d0;
    public int e0;
    public int f0;
    public int g0;
    public int h0;
    public int i0;
    public final un j0;
    public final bia k0;

    public oha(bia biaVar, Context context) {
        super(context, null);
        this.k0 = biaVar;
        this.a0 = false;
        this.b0 = new RectF();
        this.L = new nha(this, this);
        pm.B(ave.u0(ave.b5, biaVar.K0));
        this.j0 = new un(this, 0L, 350L, t43.h);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        bia biaVar = this.k0;
        canvas.clipRect(0.0f, getPaddingTop() + biaVar.n2, getMeasuredWidth(), getMeasuredHeight() + biaVar.n2 + pm.M(50.0f));
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        cn0 cn0Var = this.k0.O2;
        if ((view instanceof w34) && cn0Var != null) {
            canvas.save();
            cn0Var.setBounds(0, view.getTop(), getMeasuredWidth(), getMeasuredHeight());
            canvas.clipPath(cn0Var.m());
            cn0Var.draw(canvas);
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
        bia biaVar = this.k0;
        Drawable drawable = biaVar.L1;
        FrameLayout frameLayout = biaVar.v1;
        canvas.translate(0.0f, biaVar.n2);
        int M2 = pm.M(6.0f) + (biaVar.j2 - biaVar.u0) + this.d0;
        int M3 = ((biaVar.j2 - biaVar.u0) - pm.M(13.0f)) + this.d0;
        biaVar.R1 = M3;
        int M4 = pm.M(60.0f) + getMeasuredHeight();
        int i2 = biaVar.u0;
        int i3 = M4 + i2;
        boolean z3 = true;
        if (!biaVar.Y) {
            int i4 = biaVar.A2.b;
            M2 += i4;
            if (this.c0 && M3 + i2 < i4) {
                z2 = true;
            } else {
                z2 = false;
            }
            f = this.j0.e(z2);
            M3 = pm.Y1(f, M3 + i4, -i2);
        } else {
            f = 0.0f;
        }
        drawable.setBounds(0, M3, getMeasuredWidth(), i3);
        drawable.draw(canvas);
        float f2 = biaVar.u0 + M3 + biaVar.n2;
        if (biaVar.q1 != f2) {
            biaVar.q1 = f2;
            biaVar.k1.invalidate();
        }
        if (frameLayout != null) {
            if (M3 <= biaVar.A2.b && frameLayout.getChildCount() > 0) {
                frameLayout.setTranslationY(0.0f);
                c41 c41Var = c41.x;
                if (c41Var != null) {
                    h31 h31Var = c41Var.e;
                    if (h31Var != null) {
                        h31Var.setTop(true);
                    }
                    c41Var.b();
                }
            } else {
                frameLayout.setTranslationY(Math.max(0, ((M3 + biaVar.u0) - frameLayout.getTop()) - frameLayout.getMeasuredHeight()));
            }
        }
        if (f < 1.0f) {
            float f3 = M2;
            float measuredWidth = (getMeasuredWidth() + pm.M(36.0f)) / 2;
            float M5 = pm.M(4.0f) + M2;
            RectF rectF = this.b0;
            rectF.set((getMeasuredWidth() - M) / 2, f3, measuredWidth, M5);
            ave.q0.setColor(ave.u0(ave.rj, biaVar.K0));
            ave.q0.setAlpha((int) ((1.0f - f) * paint.getAlpha()));
            canvas.drawRoundRect(rectF, pm.M(2.0f), pm.M(2.0f), ave.q0);
        }
        int systemUiVisibility = getSystemUiVisibility();
        if (pm.B(ave.u0(ave.b5, biaVar.K0)) > 0.721f && 0.0f > biaVar.A2.b * 0.5f) {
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
        bia biaVar = this.k0;
        if (!z) {
            if (motionEvent.getAction() == 0 && motionEvent.getY() < this.d0 - pm.M(30.0f)) {
                biaVar.dismiss();
                return true;
            }
        } else if (motionEvent.getAction() == 0 && biaVar.j2 != 0 && motionEvent.getY() < biaVar.j2 - pm.M(30.0f)) {
            biaVar.dismiss();
            return true;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final void onLayout(boolean r13, int r14, int r15, int r16, int r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oha.onLayout(boolean, int, int, int, int):void");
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
        oha ohaVar = this;
        bia biaVar = ohaVar.k0;
        dha dhaVar = biaVar.A1;
        FrameLayout frameLayout = biaVar.W1;
        dha dhaVar2 = biaVar.z1;
        rb9 rb9Var = biaVar.y1;
        if (ohaVar.getLayoutParams().height > 0) {
            size = ohaVar.getLayoutParams().height;
        } else {
            size = View.MeasureSpec.getSize(i2);
        }
        va5 va5Var = biaVar.B1;
        int i8 = 0;
        if (ohaVar.getLayoutParams().height <= 0) {
            z = true;
        } else {
            z = false;
        }
        va5Var.G = z;
        ig4 ig4Var = biaVar.D1;
        if (ohaVar.getLayoutParams().height <= 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        ig4Var.G = z2;
        if (!biaVar.Y) {
            ohaVar.a0 = true;
            int i9 = biaVar.v0;
            ohaVar.setPadding(i9, biaVar.A2.b, i9, 0);
            ohaVar.a0 = false;
        }
        int paddingTop = size - ohaVar.getPaddingTop();
        int max = Math.max(biaVar.G1.b(), biaVar.E1.b() - 1);
        int x = dd8.x(103.0f, Math.max(2, (int) Math.ceil(max / 4.0f)), pm.M(48.0f) + pm.M(103.0f)) + biaVar.u0;
        if (rb9Var.getVisibility() != 8) {
            int x2 = dd8.x(103.0f, Math.max(2, (int) Math.ceil((biaVar.F1.b() - 1) / 4.0f)), pm.M(48.0f) + pm.M(103.0f)) + biaVar.u0;
            if (x2 > x) {
                x = pm.Y1(rb9Var.getAlpha(), x, x2);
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
        int M = pm.M(i4 + 100) + biaVar.A2.d;
        if (dhaVar2.getPaddingTop() != i3 || dhaVar2.getPaddingBottom() != M) {
            ohaVar.a0 = true;
            dhaVar2.setPadding(0, i3, 0, M);
            rb9Var.setPadding(0, i3, 0, M);
            ohaVar.a0 = false;
        }
        if (biaVar.d && ohaVar.getLayoutParams().height <= 0 && dhaVar.getPaddingTop() != i3) {
            ohaVar.a0 = true;
            if (frameLayout == null) {
                i10 = 0;
            }
            dhaVar.setPadding(0, 0, 0, pm.M(i10 + 60) + biaVar.A2.d);
            ohaVar.a0 = false;
        }
        if (x >= size) {
            z3 = true;
        } else {
            z3 = false;
        }
        ohaVar.c0 = z3;
        if (z3) {
            i5 = 0;
        } else {
            i5 = size - x;
        }
        ohaVar.d0 = i5;
        ohaVar.a0 = true;
        biaVar.y0(false);
        ohaVar.a0 = false;
        ohaVar.setMeasuredDimension(View.MeasureSpec.getSize(i), size);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, 1073741824);
        int size2 = View.MeasureSpec.getSize(i);
        int size3 = View.MeasureSpec.getSize(makeMeasureSpec);
        int i11 = biaVar.v0;
        FrameLayout frameLayout2 = biaVar.s1;
        hha hhaVar = biaVar.m1;
        int i12 = size2 - (i11 << 1);
        int J = ohaVar.J();
        biaVar.H2 = J;
        if (!hhaVar.Q && J <= pm.M(20.0f) && !hhaVar.e && !hhaVar.R) {
            ohaVar.a0 = true;
            hhaVar.k();
            ohaVar.a0 = false;
        }
        ohaVar.a0 = true;
        if (biaVar.H2 <= pm.M(20.0f)) {
            if (!pm.E) {
                if (biaVar.d) {
                    emojiPadding = 0;
                } else {
                    emojiPadding = hhaVar.getEmojiPadding();
                }
                size3 -= emojiPadding;
                makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size3, 1073741824);
            }
            if (hhaVar.e) {
                i7 = 8;
            } else {
                i7 = 0;
            }
            if (frameLayout2 != null) {
                frameLayout2.setVisibility(i7);
            }
            i6 = 8;
        } else {
            if (!hhaVar.o()) {
                hhaVar.k();
            }
            i6 = 8;
            if (frameLayout2 != null) {
                frameLayout2.setVisibility(8);
            }
        }
        int i13 = makeMeasureSpec;
        int i14 = size3;
        ohaVar.a0 = false;
        int childCount = ohaVar.getChildCount();
        while (i8 < childCount) {
            View childAt = ohaVar.getChildAt(i8);
            if (childAt != null && childAt.getVisibility() != i6) {
                if (hhaVar.n(childAt)) {
                    if (!pm.E && !pm.S1()) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(i12, 1073741824), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, 1073741824));
                    } else if (pm.S1()) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(i12, 1073741824), View.MeasureSpec.makeMeasureSpec(Math.min(pm.M(200.0f), ohaVar.getPaddingTop() + (i14 - biaVar.A2.b)), 1073741824));
                    } else {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(i12, 1073741824), View.MeasureSpec.makeMeasureSpec(ohaVar.getPaddingTop() + (i14 - biaVar.A2.b), 1073741824));
                    }
                } else {
                    ohaVar.measureChildWithMargins(childAt, i, 0, i13, 0);
                }
            }
            i8++;
            ohaVar = this;
        }
        biaVar.P0();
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
