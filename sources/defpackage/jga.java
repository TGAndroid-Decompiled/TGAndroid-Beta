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
public final class jga extends jpa {
    public boolean g0;
    public final RectF h0;
    public boolean i0;
    public int j0;
    public int k0;
    public int l0;
    public int m0;
    public int n0;
    public int o0;
    public final lm p0;
    public final xga q0;

    public jga(xga xgaVar, Context context) {
        super(context, null);
        this.q0 = xgaVar;
        this.g0 = false;
        this.h0 = new RectF();
        this.I = new iga(this, this);
        gl.B(pqb.v0(pqb.h5, xgaVar.J0));
        this.p0 = new lm(this, 0L, 350L, t43.h);
    }

    @Override
    public final void J(Canvas canvas, ArrayList arrayList) {
        xga xgaVar = this.q0;
        yfa yfaVar = xgaVar.B1;
        l99 l99Var = xgaVar.z1;
        yfa yfaVar2 = xgaVar.A1;
        if (yfaVar2.getVisibility() == 0 && yfaVar2.getAlpha() >= 0.0f) {
            canvas.save();
            canvas.translate(yfaVar2.getX(), yfaVar2.getY());
            yfaVar2.draw(canvas);
            canvas.restore();
        }
        if (l99Var.getVisibility() == 0 && l99Var.getAlpha() >= 0.0f) {
            canvas.save();
            canvas.translate(l99Var.getX(), l99Var.getY());
            l99Var.draw(canvas);
            canvas.restore();
        }
        if (yfaVar.getVisibility() == 0 && yfaVar.getAlpha() >= 0.0f) {
            canvas.save();
            canvas.translate(yfaVar.getX(), yfaVar.getY());
            yfaVar.draw(canvas);
            canvas.restore();
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        xga xgaVar = this.q0;
        canvas.clipRect(0.0f, getPaddingTop() + xgaVar.o2, getMeasuredWidth(), getMeasuredHeight() + xgaVar.o2 + gl.M(50.0f));
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        jl0 jl0Var = this.q0.P2;
        if ((view instanceof x24) && jl0Var != null) {
            canvas.save();
            jl0Var.setBounds(0, view.getTop(), getMeasuredWidth(), getMeasuredHeight());
            canvas.clipPath(jl0Var.m());
            jl0Var.draw(canvas);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final kqb getResourceProvider() {
        return this.q0.J0;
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
        xga xgaVar = this.q0;
        Drawable drawable = xgaVar.M1;
        FrameLayout frameLayout = xgaVar.w1;
        canvas.translate(0.0f, xgaVar.o2);
        int M2 = gl.M(6.0f) + (xgaVar.k2 - xgaVar.t0) + this.j0;
        int M3 = ((xgaVar.k2 - xgaVar.t0) - gl.M(13.0f)) + this.j0;
        xgaVar.S1 = M3;
        int M4 = gl.M(60.0f) + getMeasuredHeight();
        int i2 = xgaVar.t0;
        int i3 = M4 + i2;
        boolean z3 = true;
        if (!xgaVar.W) {
            int i4 = xgaVar.B2.b;
            M2 += i4;
            if (this.i0 && M3 + i2 < i4) {
                z2 = true;
            } else {
                z2 = false;
            }
            f = this.p0.d(z2);
            M3 = gl.V1(f, M3 + i4, -i2);
        } else {
            f = 0.0f;
        }
        drawable.setBounds(0, M3, getMeasuredWidth(), i3);
        drawable.draw(canvas);
        float f2 = xgaVar.t0 + M3 + xgaVar.o2;
        if (xgaVar.r1 != f2) {
            xgaVar.r1 = f2;
            xgaVar.l1.invalidate();
        }
        if (frameLayout != null) {
            if (M3 <= xgaVar.B2.b && frameLayout.getChildCount() > 0) {
                frameLayout.setTranslationY(0.0f);
                w21 w21Var = w21.x;
                if (w21Var != null) {
                    a21 a21Var = w21Var.e;
                    if (a21Var != null) {
                        a21Var.setTop(true);
                    }
                    w21Var.b();
                }
            } else {
                frameLayout.setTranslationY(Math.max(0, ((M3 + xgaVar.t0) - frameLayout.getTop()) - frameLayout.getMeasuredHeight()));
            }
        }
        if (f < 1.0f) {
            float f3 = M2;
            float measuredWidth = (getMeasuredWidth() + gl.M(36.0f)) / 2;
            float M5 = gl.M(4.0f) + M2;
            RectF rectF = this.h0;
            rectF.set((getMeasuredWidth() - M) / 2, f3, measuredWidth, M5);
            pqb.s0.setColor(pqb.v0(pqb.zj, xgaVar.J0));
            pqb.s0.setAlpha((int) ((1.0f - f) * paint.getAlpha()));
            canvas.drawRoundRect(rectF, gl.M(2.0f), gl.M(2.0f), pqb.s0);
        }
        int systemUiVisibility = getSystemUiVisibility();
        if (gl.B(pqb.v0(pqb.h5, xgaVar.J0)) > 0.721f && 0.0f > xgaVar.B2.b * 0.5f) {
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
        this.k0 = this.j0;
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z = this.i0;
        xga xgaVar = this.q0;
        if (!z) {
            if (motionEvent.getAction() == 0 && motionEvent.getY() < this.j0 - gl.M(30.0f)) {
                xgaVar.dismiss();
                return true;
            }
        } else if (motionEvent.getAction() == 0 && xgaVar.k2 != 0 && motionEvent.getY() < xgaVar.k2 - gl.M(30.0f)) {
            xgaVar.dismiss();
            return true;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final void onLayout(boolean r17, int r18, int r19, int r20, int r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jga.onLayout(boolean, int, int, int, int):void");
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
        jga jgaVar = this;
        xga xgaVar = jgaVar.q0;
        yfa yfaVar = xgaVar.B1;
        FrameLayout frameLayout = xgaVar.X1;
        yfa yfaVar2 = xgaVar.A1;
        l99 l99Var = xgaVar.z1;
        if (jgaVar.getLayoutParams().height > 0) {
            size = jgaVar.getLayoutParams().height;
        } else {
            size = View.MeasureSpec.getSize(i2);
        }
        r65 r65Var = xgaVar.C1;
        int i8 = 0;
        if (jgaVar.getLayoutParams().height <= 0) {
            z = true;
        } else {
            z = false;
        }
        r65Var.G = z;
        oe4 oe4Var = xgaVar.E1;
        if (jgaVar.getLayoutParams().height <= 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        oe4Var.G = z2;
        if (!xgaVar.W) {
            jgaVar.g0 = true;
            int i9 = xgaVar.u0;
            jgaVar.setPadding(i9, xgaVar.B2.b, i9, 0);
            jgaVar.g0 = false;
        }
        int paddingTop = size - jgaVar.getPaddingTop();
        int max = Math.max(xgaVar.H1.b(), xgaVar.F1.b() - 1);
        int y = ck9.y(103.0f, Math.max(2, (int) Math.ceil(max / 4.0f)), gl.M(48.0f) + gl.M(103.0f)) + xgaVar.t0;
        if (l99Var.getVisibility() != 8) {
            int y2 = ck9.y(103.0f, Math.max(2, (int) Math.ceil((xgaVar.G1.b() - 1) / 4.0f)), gl.M(48.0f) + gl.M(103.0f)) + xgaVar.t0;
            if (y2 > y) {
                y = gl.V1(l99Var.getAlpha(), y, y2);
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
        int M = gl.M(i4 + 100) + xgaVar.B2.d;
        if (yfaVar2.getPaddingTop() != i3 || yfaVar2.getPaddingBottom() != M) {
            jgaVar.g0 = true;
            yfaVar2.setPadding(0, i3, 0, M);
            l99Var.setPadding(0, i3, 0, M);
            jgaVar.g0 = false;
        }
        if (xgaVar.d && jgaVar.getLayoutParams().height <= 0 && yfaVar.getPaddingTop() != i3) {
            jgaVar.g0 = true;
            if (frameLayout == null) {
                i10 = 0;
            }
            yfaVar.setPadding(0, 0, 0, gl.M(i10 + 60) + xgaVar.B2.d);
            jgaVar.g0 = false;
        }
        if (y >= size) {
            z3 = true;
        } else {
            z3 = false;
        }
        jgaVar.i0 = z3;
        if (z3) {
            i5 = 0;
        } else {
            i5 = size - y;
        }
        jgaVar.j0 = i5;
        jgaVar.g0 = true;
        xgaVar.E0(false);
        jgaVar.g0 = false;
        jgaVar.setMeasuredDimension(View.MeasureSpec.getSize(i), size);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, 1073741824);
        int size2 = View.MeasureSpec.getSize(i);
        int size3 = View.MeasureSpec.getSize(makeMeasureSpec);
        int i11 = xgaVar.u0;
        FrameLayout frameLayout2 = xgaVar.t1;
        cga cgaVar = xgaVar.n1;
        int i12 = size2 - (i11 << 1);
        int Q = jgaVar.Q();
        xgaVar.I2 = Q;
        if (!cgaVar.O && Q <= gl.M(20.0f) && !cgaVar.e && !cgaVar.P) {
            jgaVar.g0 = true;
            cgaVar.j();
            jgaVar.g0 = false;
        }
        jgaVar.g0 = true;
        if (xgaVar.I2 <= gl.M(20.0f)) {
            if (!gl.E) {
                if (xgaVar.d) {
                    emojiPadding = 0;
                } else {
                    emojiPadding = cgaVar.getEmojiPadding();
                }
                size3 -= emojiPadding;
                makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size3, 1073741824);
            }
            if (cgaVar.e) {
                i7 = 8;
            } else {
                i7 = 0;
            }
            if (frameLayout2 != null) {
                frameLayout2.setVisibility(i7);
            }
            i6 = 8;
        } else {
            if (!cgaVar.m()) {
                cgaVar.j();
            }
            i6 = 8;
            if (frameLayout2 != null) {
                frameLayout2.setVisibility(8);
            }
        }
        int i13 = makeMeasureSpec;
        int i14 = size3;
        jgaVar.g0 = false;
        int childCount = jgaVar.getChildCount();
        while (i8 < childCount) {
            View childAt = jgaVar.getChildAt(i8);
            if (childAt != null && childAt.getVisibility() != i6) {
                if (cgaVar.l(childAt)) {
                    if (!gl.E && !gl.P1()) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(i12, 1073741824), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, 1073741824));
                    } else if (gl.P1()) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(i12, 1073741824), View.MeasureSpec.makeMeasureSpec(Math.min(gl.M(200.0f), jgaVar.getPaddingTop() + (i14 - xgaVar.B2.b)), 1073741824));
                    } else {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(i12, 1073741824), View.MeasureSpec.makeMeasureSpec(jgaVar.getPaddingTop() + (i14 - xgaVar.B2.b), 1073741824));
                    }
                } else {
                    jgaVar.measureChildWithMargins(childAt, i, 0, i13, 0);
                }
            }
            i8++;
            jgaVar = this;
        }
        xgaVar.U0();
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.q0.J && super.onTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }

    @Override
    public final void requestLayout() {
        if (this.g0) {
            return;
        }
        super.requestLayout();
    }
}
