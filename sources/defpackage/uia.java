package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
public final class uia extends vra {
    public boolean m0;
    public final RectF n0;
    public boolean o0;
    public int p0;
    public int q0;
    public int r0;
    public int s0;
    public int t0;
    public int u0;
    public final lm v0;
    public final ija w0;

    public uia(ija ijaVar, Context context) {
        super(context, null);
        this.w0 = ijaVar;
        this.m0 = false;
        this.n0 = new RectF();
        this.I = new tia(this, this);
        gl.B(ctb.v0(ctb.h5, ijaVar.H0));
        this.v0 = new lm(this, 0L, 350L, q53.h);
    }

    @Override
    public final void J(Canvas canvas, ArrayList arrayList) {
        ija ijaVar = this.w0;
        iia iiaVar = ijaVar.x1;
        tb9 tb9Var = ijaVar.v1;
        iia iiaVar2 = ijaVar.w1;
        if (iiaVar2.getVisibility() == 0 && iiaVar2.getAlpha() >= 0.0f) {
            canvas.save();
            canvas.translate(iiaVar2.getX(), iiaVar2.getY());
            iiaVar2.draw(canvas);
            canvas.restore();
        }
        if (tb9Var.getVisibility() == 0 && tb9Var.getAlpha() >= 0.0f) {
            canvas.save();
            canvas.translate(tb9Var.getX(), tb9Var.getY());
            tb9Var.draw(canvas);
            canvas.restore();
        }
        if (iiaVar.getVisibility() == 0 && iiaVar.getAlpha() >= 0.0f) {
            canvas.save();
            canvas.translate(iiaVar.getX(), iiaVar.getY());
            iiaVar.draw(canvas);
            canvas.restore();
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        ija ijaVar = this.w0;
        canvas.clipRect(0.0f, getPaddingTop() + ijaVar.k2, getMeasuredWidth(), getMeasuredHeight() + ijaVar.k2 + gl.M(50.0f));
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        ul0 ul0Var = this.w0.L2;
        if ((view instanceof x34) && ul0Var != null) {
            canvas.save();
            ul0Var.setBounds(0, view.getTop(), getMeasuredWidth(), getMeasuredHeight());
            canvas.clipPath(ul0Var.m());
            ul0Var.draw(canvas);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final ysb getResourceProvider() {
        return this.w0.H0;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        gb gbVar = this.I;
        gbVar.b = this;
        gbVar.c();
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
        ija ijaVar = this.w0;
        Drawable drawable = ijaVar.I1;
        FrameLayout frameLayout = ijaVar.s1;
        canvas.translate(0.0f, ijaVar.k2);
        int M2 = gl.M(6.0f) + (ijaVar.g2 - ijaVar.r0) + this.p0;
        int M3 = ((ijaVar.g2 - ijaVar.r0) - gl.M(13.0f)) + this.p0;
        ijaVar.O1 = M3;
        int M4 = gl.M(60.0f) + getMeasuredHeight();
        int i2 = ijaVar.r0;
        int i3 = M4 + i2;
        boolean z3 = true;
        if (!ijaVar.V) {
            int i4 = ijaVar.x2.b;
            M2 += i4;
            if (this.o0 && M3 + i2 < i4) {
                z2 = true;
            } else {
                z2 = false;
            }
            f = this.v0.d(z2);
            M3 = gl.V1(f, M3 + i4, -i2);
        } else {
            f = 0.0f;
        }
        drawable.setBounds(0, M3, getMeasuredWidth(), i3);
        drawable.draw(canvas);
        float f2 = ijaVar.r0 + M3 + ijaVar.k2;
        if (ijaVar.n1 != f2) {
            ijaVar.n1 = f2;
            ijaVar.h1.invalidate();
        }
        if (frameLayout != null) {
            if (M3 <= ijaVar.x2.b && frameLayout.getChildCount() > 0) {
                frameLayout.setTranslationY(0.0f);
                h31 h31Var = h31.x;
                if (h31Var != null) {
                    l21 l21Var = h31Var.e;
                    if (l21Var != null) {
                        l21Var.setTop(true);
                    }
                    h31Var.b();
                }
            } else {
                frameLayout.setTranslationY(Math.max(0, ((M3 + ijaVar.r0) - frameLayout.getTop()) - frameLayout.getMeasuredHeight()));
            }
        }
        if (f < 1.0f) {
            float f3 = M2;
            float measuredWidth = (getMeasuredWidth() + gl.M(36.0f)) / 2;
            float M5 = gl.M(4.0f) + M2;
            RectF rectF = this.n0;
            rectF.set((getMeasuredWidth() - M) / 2, f3, measuredWidth, M5);
            ctb.s0.setColor(ctb.v0(ctb.zj, ijaVar.H0));
            ctb.s0.setAlpha((int) ((1.0f - f) * paint.getAlpha()));
            canvas.drawRoundRect(rectF, gl.M(2.0f), gl.M(2.0f), ctb.s0);
        }
        int systemUiVisibility = getSystemUiVisibility();
        if (gl.B(ctb.v0(ctb.h5, ijaVar.H0)) > 0.721f && 0.0f > ijaVar.x2.b * 0.5f) {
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
        this.q0 = this.p0;
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z = this.o0;
        ija ijaVar = this.w0;
        if (!z) {
            if (motionEvent.getAction() == 0 && motionEvent.getY() < this.p0 - gl.M(30.0f)) {
                ijaVar.dismiss();
                return true;
            }
        } else if (motionEvent.getAction() == 0 && ijaVar.g2 != 0 && motionEvent.getY() < ijaVar.g2 - gl.M(30.0f)) {
            ijaVar.dismiss();
            return true;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final void onLayout(boolean r17, int r18, int r19, int r20, int r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uia.onLayout(boolean, int, int, int, int):void");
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
        uia uiaVar = this;
        ija ijaVar = uiaVar.w0;
        iia iiaVar = ijaVar.x1;
        FrameLayout frameLayout = ijaVar.T1;
        iia iiaVar2 = ijaVar.w1;
        tb9 tb9Var = ijaVar.v1;
        if (uiaVar.getLayoutParams().height > 0) {
            size = uiaVar.getLayoutParams().height;
        } else {
            size = View.MeasureSpec.getSize(i2);
        }
        s85 s85Var = ijaVar.y1;
        int i8 = 0;
        if (uiaVar.getLayoutParams().height <= 0) {
            z = true;
        } else {
            z = false;
        }
        s85Var.G = z;
        qf4 qf4Var = ijaVar.A1;
        if (uiaVar.getLayoutParams().height <= 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        qf4Var.G = z2;
        if (!ijaVar.V) {
            uiaVar.m0 = true;
            int i9 = ijaVar.s0;
            uiaVar.setPadding(i9, ijaVar.x2.b, i9, 0);
            uiaVar.m0 = false;
        }
        int paddingTop = size - uiaVar.getPaddingTop();
        int max = Math.max(ijaVar.D1.b(), ijaVar.B1.b() - 1);
        int y = mm9.y(103.0f, Math.max(2, (int) Math.ceil(max / 4.0f)), gl.M(48.0f) + gl.M(103.0f)) + ijaVar.r0;
        if (tb9Var.getVisibility() != 8) {
            int y2 = mm9.y(103.0f, Math.max(2, (int) Math.ceil((ijaVar.C1.b() - 1) / 4.0f)), gl.M(48.0f) + gl.M(103.0f)) + ijaVar.r0;
            if (y2 > y) {
                y = gl.V1(tb9Var.getAlpha(), y, y2);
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
        int M = gl.M(i4 + 100) + ijaVar.x2.d;
        if (iiaVar2.getPaddingTop() != i3 || iiaVar2.getPaddingBottom() != M) {
            uiaVar.m0 = true;
            iiaVar2.setPadding(0, i3, 0, M);
            tb9Var.setPadding(0, i3, 0, M);
            uiaVar.m0 = false;
        }
        if (ijaVar.d && uiaVar.getLayoutParams().height <= 0 && iiaVar.getPaddingTop() != i3) {
            uiaVar.m0 = true;
            if (frameLayout == null) {
                i10 = 0;
            }
            iiaVar.setPadding(0, 0, 0, gl.M(i10 + 60) + ijaVar.x2.d);
            uiaVar.m0 = false;
        }
        if (y >= size) {
            z3 = true;
        } else {
            z3 = false;
        }
        uiaVar.o0 = z3;
        if (z3) {
            i5 = 0;
        } else {
            i5 = size - y;
        }
        uiaVar.p0 = i5;
        uiaVar.m0 = true;
        ijaVar.y0(false);
        uiaVar.m0 = false;
        uiaVar.setMeasuredDimension(View.MeasureSpec.getSize(i), size);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, 1073741824);
        int size2 = View.MeasureSpec.getSize(i);
        int size3 = View.MeasureSpec.getSize(makeMeasureSpec);
        int i11 = ijaVar.s0;
        FrameLayout frameLayout2 = ijaVar.p1;
        nia niaVar = ijaVar.j1;
        int i12 = size2 - (i11 << 1);
        int Q = uiaVar.Q();
        ijaVar.E2 = Q;
        if (!niaVar.N && Q <= gl.M(20.0f) && !niaVar.e && !niaVar.O) {
            uiaVar.m0 = true;
            niaVar.k();
            uiaVar.m0 = false;
        }
        uiaVar.m0 = true;
        if (ijaVar.E2 <= gl.M(20.0f)) {
            if (!gl.E) {
                if (ijaVar.d) {
                    emojiPadding = 0;
                } else {
                    emojiPadding = niaVar.getEmojiPadding();
                }
                size3 -= emojiPadding;
                makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size3, 1073741824);
            }
            if (niaVar.e) {
                i7 = 8;
            } else {
                i7 = 0;
            }
            if (frameLayout2 != null) {
                frameLayout2.setVisibility(i7);
            }
            i6 = 8;
        } else {
            if (!niaVar.o()) {
                niaVar.k();
            }
            i6 = 8;
            if (frameLayout2 != null) {
                frameLayout2.setVisibility(8);
            }
        }
        int i13 = makeMeasureSpec;
        int i14 = size3;
        uiaVar.m0 = false;
        int childCount = uiaVar.getChildCount();
        while (i8 < childCount) {
            View childAt = uiaVar.getChildAt(i8);
            if (childAt != null && childAt.getVisibility() != i6) {
                if (niaVar.n(childAt)) {
                    if (!gl.E && !gl.P1()) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(i12, 1073741824), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, 1073741824));
                    } else if (gl.P1()) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(i12, 1073741824), View.MeasureSpec.makeMeasureSpec(Math.min(gl.M(200.0f), uiaVar.getPaddingTop() + (i14 - ijaVar.x2.b)), 1073741824));
                    } else {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(i12, 1073741824), View.MeasureSpec.makeMeasureSpec(uiaVar.getPaddingTop() + (i14 - ijaVar.x2.b), 1073741824));
                    }
                } else {
                    uiaVar.measureChildWithMargins(childAt, i, 0, i13, 0);
                }
            }
            i8++;
            uiaVar = this;
        }
        ijaVar.O0();
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.w0.I && super.onTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }

    @Override
    public final void requestLayout() {
        if (this.m0) {
            return;
        }
        super.requestLayout();
    }
}
