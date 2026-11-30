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
public final class pha extends rqa {
    public boolean m0;
    public final RectF n0;
    public boolean o0;
    public int p0;
    public int q0;
    public int r0;
    public int s0;
    public int t0;
    public int u0;
    public final mm v0;
    public final dia w0;

    public pha(dia diaVar, Context context) {
        super(context, null);
        this.w0 = diaVar;
        this.m0 = false;
        this.n0 = new RectF();
        this.I = new oha(this, this);
        hl.B(xrb.v0(xrb.h5, diaVar.J0));
        this.v0 = new mm(this, 0L, 350L, v43.h);
    }

    @Override
    public final void J(Canvas canvas, ArrayList arrayList) {
        dia diaVar = this.w0;
        eha ehaVar = diaVar.B1;
        ra9 ra9Var = diaVar.z1;
        eha ehaVar2 = diaVar.A1;
        if (ehaVar2.getVisibility() == 0 && ehaVar2.getAlpha() >= 0.0f) {
            canvas.save();
            canvas.translate(ehaVar2.getX(), ehaVar2.getY());
            ehaVar2.draw(canvas);
            canvas.restore();
        }
        if (ra9Var.getVisibility() == 0 && ra9Var.getAlpha() >= 0.0f) {
            canvas.save();
            canvas.translate(ra9Var.getX(), ra9Var.getY());
            ra9Var.draw(canvas);
            canvas.restore();
        }
        if (ehaVar.getVisibility() == 0 && ehaVar.getAlpha() >= 0.0f) {
            canvas.save();
            canvas.translate(ehaVar.getX(), ehaVar.getY());
            ehaVar.draw(canvas);
            canvas.restore();
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        dia diaVar = this.w0;
        canvas.clipRect(0.0f, getPaddingTop() + diaVar.o2, getMeasuredWidth(), getMeasuredHeight() + diaVar.o2 + hl.M(50.0f));
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        jl0 jl0Var = this.w0.P2;
        if ((view instanceof a34) && jl0Var != null) {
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
    public final trb getResourceProvider() {
        return this.w0.J0;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        hb hbVar = this.I;
        hbVar.b = this;
        hbVar.c();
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
        dia diaVar = this.w0;
        Drawable drawable = diaVar.M1;
        FrameLayout frameLayout = diaVar.w1;
        canvas.translate(0.0f, diaVar.o2);
        int M2 = hl.M(6.0f) + (diaVar.k2 - diaVar.t0) + this.p0;
        int M3 = ((diaVar.k2 - diaVar.t0) - hl.M(13.0f)) + this.p0;
        diaVar.S1 = M3;
        int M4 = hl.M(60.0f) + getMeasuredHeight();
        int i2 = diaVar.t0;
        int i3 = M4 + i2;
        boolean z3 = true;
        if (!diaVar.W) {
            int i4 = diaVar.B2.b;
            M2 += i4;
            if (this.o0 && M3 + i2 < i4) {
                z2 = true;
            } else {
                z2 = false;
            }
            f = this.v0.d(z2);
            M3 = hl.V1(f, M3 + i4, -i2);
        } else {
            f = 0.0f;
        }
        drawable.setBounds(0, M3, getMeasuredWidth(), i3);
        drawable.draw(canvas);
        float f2 = diaVar.t0 + M3 + diaVar.o2;
        if (diaVar.r1 != f2) {
            diaVar.r1 = f2;
            diaVar.l1.invalidate();
        }
        if (frameLayout != null) {
            if (M3 <= diaVar.B2.b && frameLayout.getChildCount() > 0) {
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
                frameLayout.setTranslationY(Math.max(0, ((M3 + diaVar.t0) - frameLayout.getTop()) - frameLayout.getMeasuredHeight()));
            }
        }
        if (f < 1.0f) {
            float f3 = M2;
            float measuredWidth = (getMeasuredWidth() + hl.M(36.0f)) / 2;
            float M5 = hl.M(4.0f) + M2;
            RectF rectF = this.n0;
            rectF.set((getMeasuredWidth() - M) / 2, f3, measuredWidth, M5);
            xrb.s0.setColor(xrb.v0(xrb.zj, diaVar.J0));
            xrb.s0.setAlpha((int) ((1.0f - f) * paint.getAlpha()));
            canvas.drawRoundRect(rectF, hl.M(2.0f), hl.M(2.0f), xrb.s0);
        }
        int systemUiVisibility = getSystemUiVisibility();
        if (hl.B(xrb.v0(xrb.h5, diaVar.J0)) > 0.721f && 0.0f > diaVar.B2.b * 0.5f) {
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
        dia diaVar = this.w0;
        if (!z) {
            if (motionEvent.getAction() == 0 && motionEvent.getY() < this.p0 - hl.M(30.0f)) {
                diaVar.dismiss();
                return true;
            }
        } else if (motionEvent.getAction() == 0 && diaVar.k2 != 0 && motionEvent.getY() < diaVar.k2 - hl.M(30.0f)) {
            diaVar.dismiss();
            return true;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final void onLayout(boolean r17, int r18, int r19, int r20, int r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pha.onLayout(boolean, int, int, int, int):void");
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
        pha phaVar = this;
        dia diaVar = phaVar.w0;
        eha ehaVar = diaVar.B1;
        FrameLayout frameLayout = diaVar.X1;
        eha ehaVar2 = diaVar.A1;
        ra9 ra9Var = diaVar.z1;
        if (phaVar.getLayoutParams().height > 0) {
            size = phaVar.getLayoutParams().height;
        } else {
            size = View.MeasureSpec.getSize(i2);
        }
        u75 u75Var = diaVar.C1;
        int i8 = 0;
        if (phaVar.getLayoutParams().height <= 0) {
            z = true;
        } else {
            z = false;
        }
        u75Var.G = z;
        ue4 ue4Var = diaVar.E1;
        if (phaVar.getLayoutParams().height <= 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        ue4Var.G = z2;
        if (!diaVar.W) {
            phaVar.m0 = true;
            int i9 = diaVar.u0;
            phaVar.setPadding(i9, diaVar.B2.b, i9, 0);
            phaVar.m0 = false;
        }
        int paddingTop = size - phaVar.getPaddingTop();
        int max = Math.max(diaVar.H1.b(), diaVar.F1.b() - 1);
        int y = jl9.y(103.0f, Math.max(2, (int) Math.ceil(max / 4.0f)), hl.M(48.0f) + hl.M(103.0f)) + diaVar.t0;
        if (ra9Var.getVisibility() != 8) {
            int y2 = jl9.y(103.0f, Math.max(2, (int) Math.ceil((diaVar.G1.b() - 1) / 4.0f)), hl.M(48.0f) + hl.M(103.0f)) + diaVar.t0;
            if (y2 > y) {
                y = hl.V1(ra9Var.getAlpha(), y, y2);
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
        int M = hl.M(i4 + 100) + diaVar.B2.d;
        if (ehaVar2.getPaddingTop() != i3 || ehaVar2.getPaddingBottom() != M) {
            phaVar.m0 = true;
            ehaVar2.setPadding(0, i3, 0, M);
            ra9Var.setPadding(0, i3, 0, M);
            phaVar.m0 = false;
        }
        if (diaVar.d && phaVar.getLayoutParams().height <= 0 && ehaVar.getPaddingTop() != i3) {
            phaVar.m0 = true;
            if (frameLayout == null) {
                i10 = 0;
            }
            ehaVar.setPadding(0, 0, 0, hl.M(i10 + 60) + diaVar.B2.d);
            phaVar.m0 = false;
        }
        if (y >= size) {
            z3 = true;
        } else {
            z3 = false;
        }
        phaVar.o0 = z3;
        if (z3) {
            i5 = 0;
        } else {
            i5 = size - y;
        }
        phaVar.p0 = i5;
        phaVar.m0 = true;
        diaVar.E0(false);
        phaVar.m0 = false;
        phaVar.setMeasuredDimension(View.MeasureSpec.getSize(i), size);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, 1073741824);
        int size2 = View.MeasureSpec.getSize(i);
        int size3 = View.MeasureSpec.getSize(makeMeasureSpec);
        int i11 = diaVar.u0;
        FrameLayout frameLayout2 = diaVar.t1;
        iha ihaVar = diaVar.n1;
        int i12 = size2 - (i11 << 1);
        int Q = phaVar.Q();
        diaVar.I2 = Q;
        if (!ihaVar.O && Q <= hl.M(20.0f) && !ihaVar.e && !ihaVar.P) {
            phaVar.m0 = true;
            ihaVar.j();
            phaVar.m0 = false;
        }
        phaVar.m0 = true;
        if (diaVar.I2 <= hl.M(20.0f)) {
            if (!hl.E) {
                if (diaVar.d) {
                    emojiPadding = 0;
                } else {
                    emojiPadding = ihaVar.getEmojiPadding();
                }
                size3 -= emojiPadding;
                makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size3, 1073741824);
            }
            if (ihaVar.e) {
                i7 = 8;
            } else {
                i7 = 0;
            }
            if (frameLayout2 != null) {
                frameLayout2.setVisibility(i7);
            }
            i6 = 8;
        } else {
            if (!ihaVar.m()) {
                ihaVar.j();
            }
            i6 = 8;
            if (frameLayout2 != null) {
                frameLayout2.setVisibility(8);
            }
        }
        int i13 = makeMeasureSpec;
        int i14 = size3;
        phaVar.m0 = false;
        int childCount = phaVar.getChildCount();
        while (i8 < childCount) {
            View childAt = phaVar.getChildAt(i8);
            if (childAt != null && childAt.getVisibility() != i6) {
                if (ihaVar.l(childAt)) {
                    if (!hl.E && !hl.P1()) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(i12, 1073741824), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, 1073741824));
                    } else if (hl.P1()) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(i12, 1073741824), View.MeasureSpec.makeMeasureSpec(Math.min(hl.M(200.0f), phaVar.getPaddingTop() + (i14 - diaVar.B2.b)), 1073741824));
                    } else {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(i12, 1073741824), View.MeasureSpec.makeMeasureSpec(phaVar.getPaddingTop() + (i14 - diaVar.B2.b), 1073741824));
                    }
                } else {
                    phaVar.measureChildWithMargins(childAt, i, 0, i13, 0);
                }
            }
            i8++;
            phaVar = this;
        }
        diaVar.U0();
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.w0.J && super.onTouchEvent(motionEvent)) {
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
