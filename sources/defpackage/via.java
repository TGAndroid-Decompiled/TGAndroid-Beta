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
public final class via extends wra {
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
    public final jja w0;

    public via(jja jjaVar, Context context) {
        super(context, null);
        this.w0 = jjaVar;
        this.m0 = false;
        this.n0 = new RectF();
        this.I = new uia(this, this);
        gl.B(etb.v0(etb.h5, jjaVar.H0));
        this.v0 = new lm(this, 0L, 350L, q53.h);
    }

    @Override
    public final void J(Canvas canvas, ArrayList arrayList) {
        jja jjaVar = this.w0;
        jia jiaVar = jjaVar.x1;
        ub9 ub9Var = jjaVar.v1;
        jia jiaVar2 = jjaVar.w1;
        if (jiaVar2.getVisibility() == 0 && jiaVar2.getAlpha() >= 0.0f) {
            canvas.save();
            canvas.translate(jiaVar2.getX(), jiaVar2.getY());
            jiaVar2.draw(canvas);
            canvas.restore();
        }
        if (ub9Var.getVisibility() == 0 && ub9Var.getAlpha() >= 0.0f) {
            canvas.save();
            canvas.translate(ub9Var.getX(), ub9Var.getY());
            ub9Var.draw(canvas);
            canvas.restore();
        }
        if (jiaVar.getVisibility() == 0 && jiaVar.getAlpha() >= 0.0f) {
            canvas.save();
            canvas.translate(jiaVar.getX(), jiaVar.getY());
            jiaVar.draw(canvas);
            canvas.restore();
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        jja jjaVar = this.w0;
        canvas.clipRect(0.0f, getPaddingTop() + jjaVar.k2, getMeasuredWidth(), getMeasuredHeight() + jjaVar.k2 + gl.M(50.0f));
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        ul0 ul0Var = this.w0.L2;
        if ((view instanceof w34) && ul0Var != null) {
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
    public final atb getResourceProvider() {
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
        jja jjaVar = this.w0;
        Drawable drawable = jjaVar.I1;
        FrameLayout frameLayout = jjaVar.s1;
        canvas.translate(0.0f, jjaVar.k2);
        int M2 = gl.M(6.0f) + (jjaVar.g2 - jjaVar.r0) + this.p0;
        int M3 = ((jjaVar.g2 - jjaVar.r0) - gl.M(13.0f)) + this.p0;
        jjaVar.O1 = M3;
        int M4 = gl.M(60.0f) + getMeasuredHeight();
        int i2 = jjaVar.r0;
        int i3 = M4 + i2;
        boolean z3 = true;
        if (!jjaVar.V) {
            int i4 = jjaVar.x2.b;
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
        float f2 = jjaVar.r0 + M3 + jjaVar.k2;
        if (jjaVar.n1 != f2) {
            jjaVar.n1 = f2;
            jjaVar.h1.invalidate();
        }
        if (frameLayout != null) {
            if (M3 <= jjaVar.x2.b && frameLayout.getChildCount() > 0) {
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
                frameLayout.setTranslationY(Math.max(0, ((M3 + jjaVar.r0) - frameLayout.getTop()) - frameLayout.getMeasuredHeight()));
            }
        }
        if (f < 1.0f) {
            float f3 = M2;
            float measuredWidth = (getMeasuredWidth() + gl.M(36.0f)) / 2;
            float M5 = gl.M(4.0f) + M2;
            RectF rectF = this.n0;
            rectF.set((getMeasuredWidth() - M) / 2, f3, measuredWidth, M5);
            etb.s0.setColor(etb.v0(etb.zj, jjaVar.H0));
            etb.s0.setAlpha((int) ((1.0f - f) * paint.getAlpha()));
            canvas.drawRoundRect(rectF, gl.M(2.0f), gl.M(2.0f), etb.s0);
        }
        int systemUiVisibility = getSystemUiVisibility();
        if (gl.B(etb.v0(etb.h5, jjaVar.H0)) > 0.721f && 0.0f > jjaVar.x2.b * 0.5f) {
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
        jja jjaVar = this.w0;
        if (!z) {
            if (motionEvent.getAction() == 0 && motionEvent.getY() < this.p0 - gl.M(30.0f)) {
                jjaVar.dismiss();
                return true;
            }
        } else if (motionEvent.getAction() == 0 && jjaVar.g2 != 0 && motionEvent.getY() < jjaVar.g2 - gl.M(30.0f)) {
            jjaVar.dismiss();
            return true;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final void onLayout(boolean r17, int r18, int r19, int r20, int r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.via.onLayout(boolean, int, int, int, int):void");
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
        via viaVar = this;
        jja jjaVar = viaVar.w0;
        jia jiaVar = jjaVar.x1;
        FrameLayout frameLayout = jjaVar.T1;
        jia jiaVar2 = jjaVar.w1;
        ub9 ub9Var = jjaVar.v1;
        if (viaVar.getLayoutParams().height > 0) {
            size = viaVar.getLayoutParams().height;
        } else {
            size = View.MeasureSpec.getSize(i2);
        }
        r85 r85Var = jjaVar.y1;
        int i8 = 0;
        if (viaVar.getLayoutParams().height <= 0) {
            z = true;
        } else {
            z = false;
        }
        r85Var.G = z;
        pf4 pf4Var = jjaVar.A1;
        if (viaVar.getLayoutParams().height <= 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        pf4Var.G = z2;
        if (!jjaVar.V) {
            viaVar.m0 = true;
            int i9 = jjaVar.s0;
            viaVar.setPadding(i9, jjaVar.x2.b, i9, 0);
            viaVar.m0 = false;
        }
        int paddingTop = size - viaVar.getPaddingTop();
        int max = Math.max(jjaVar.D1.b(), jjaVar.B1.b() - 1);
        int y = nm9.y(103.0f, Math.max(2, (int) Math.ceil(max / 4.0f)), gl.M(48.0f) + gl.M(103.0f)) + jjaVar.r0;
        if (ub9Var.getVisibility() != 8) {
            int y2 = nm9.y(103.0f, Math.max(2, (int) Math.ceil((jjaVar.C1.b() - 1) / 4.0f)), gl.M(48.0f) + gl.M(103.0f)) + jjaVar.r0;
            if (y2 > y) {
                y = gl.V1(ub9Var.getAlpha(), y, y2);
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
        int M = gl.M(i4 + 100) + jjaVar.x2.d;
        if (jiaVar2.getPaddingTop() != i3 || jiaVar2.getPaddingBottom() != M) {
            viaVar.m0 = true;
            jiaVar2.setPadding(0, i3, 0, M);
            ub9Var.setPadding(0, i3, 0, M);
            viaVar.m0 = false;
        }
        if (jjaVar.d && viaVar.getLayoutParams().height <= 0 && jiaVar.getPaddingTop() != i3) {
            viaVar.m0 = true;
            if (frameLayout == null) {
                i10 = 0;
            }
            jiaVar.setPadding(0, 0, 0, gl.M(i10 + 60) + jjaVar.x2.d);
            viaVar.m0 = false;
        }
        if (y >= size) {
            z3 = true;
        } else {
            z3 = false;
        }
        viaVar.o0 = z3;
        if (z3) {
            i5 = 0;
        } else {
            i5 = size - y;
        }
        viaVar.p0 = i5;
        viaVar.m0 = true;
        jjaVar.y0(false);
        viaVar.m0 = false;
        viaVar.setMeasuredDimension(View.MeasureSpec.getSize(i), size);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, 1073741824);
        int size2 = View.MeasureSpec.getSize(i);
        int size3 = View.MeasureSpec.getSize(makeMeasureSpec);
        int i11 = jjaVar.s0;
        FrameLayout frameLayout2 = jjaVar.p1;
        oia oiaVar = jjaVar.j1;
        int i12 = size2 - (i11 << 1);
        int Q = viaVar.Q();
        jjaVar.E2 = Q;
        if (!oiaVar.N && Q <= gl.M(20.0f) && !oiaVar.e && !oiaVar.O) {
            viaVar.m0 = true;
            oiaVar.k();
            viaVar.m0 = false;
        }
        viaVar.m0 = true;
        if (jjaVar.E2 <= gl.M(20.0f)) {
            if (!gl.E) {
                if (jjaVar.d) {
                    emojiPadding = 0;
                } else {
                    emojiPadding = oiaVar.getEmojiPadding();
                }
                size3 -= emojiPadding;
                makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size3, 1073741824);
            }
            if (oiaVar.e) {
                i7 = 8;
            } else {
                i7 = 0;
            }
            if (frameLayout2 != null) {
                frameLayout2.setVisibility(i7);
            }
            i6 = 8;
        } else {
            if (!oiaVar.o()) {
                oiaVar.k();
            }
            i6 = 8;
            if (frameLayout2 != null) {
                frameLayout2.setVisibility(8);
            }
        }
        int i13 = makeMeasureSpec;
        int i14 = size3;
        viaVar.m0 = false;
        int childCount = viaVar.getChildCount();
        while (i8 < childCount) {
            View childAt = viaVar.getChildAt(i8);
            if (childAt != null && childAt.getVisibility() != i6) {
                if (oiaVar.n(childAt)) {
                    if (!gl.E && !gl.P1()) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(i12, 1073741824), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, 1073741824));
                    } else if (gl.P1()) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(i12, 1073741824), View.MeasureSpec.makeMeasureSpec(Math.min(gl.M(200.0f), viaVar.getPaddingTop() + (i14 - jjaVar.x2.b)), 1073741824));
                    } else {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(i12, 1073741824), View.MeasureSpec.makeMeasureSpec(viaVar.getPaddingTop() + (i14 - jjaVar.x2.b), 1073741824));
                    }
                } else {
                    viaVar.measureChildWithMargins(childAt, i, 0, i13, 0);
                }
            }
            i8++;
            viaVar = this;
        }
        jjaVar.O0();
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
