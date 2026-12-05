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
public final class rka extends bua {
    public final fla A0;
    public boolean q0;
    public final RectF r0;
    public boolean s0;
    public int t0;
    public int u0;
    public int v0;
    public int w0;
    public int x0;
    public int y0;
    public final um z0;

    public rka(fla flaVar, Context context) {
        super(context, null);
        this.A0 = flaVar;
        this.q0 = false;
        this.r0 = new RectF();
        this.I = new qka(this, this);
        pl.B(lvb.v0(lvb.h5, flaVar.H0));
        this.z0 = new um(this, 0L, 350L, j63.h);
    }

    @Override
    public final void K(Canvas canvas, ArrayList arrayList) {
        fla flaVar = this.A0;
        gka gkaVar = flaVar.x1;
        td9 td9Var = flaVar.v1;
        gka gkaVar2 = flaVar.w1;
        if (gkaVar2.getVisibility() == 0 && gkaVar2.getAlpha() >= 0.0f) {
            canvas.save();
            canvas.translate(gkaVar2.getX(), gkaVar2.getY());
            gkaVar2.draw(canvas);
            canvas.restore();
        }
        if (td9Var.getVisibility() == 0 && td9Var.getAlpha() >= 0.0f) {
            canvas.save();
            canvas.translate(td9Var.getX(), td9Var.getY());
            td9Var.draw(canvas);
            canvas.restore();
        }
        if (gkaVar.getVisibility() == 0 && gkaVar.getAlpha() >= 0.0f) {
            canvas.save();
            canvas.translate(gkaVar.getX(), gkaVar.getY());
            gkaVar.draw(canvas);
            canvas.restore();
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        fla flaVar = this.A0;
        canvas.clipRect(0.0f, getPaddingTop() + flaVar.k2, getMeasuredWidth(), getMeasuredHeight() + flaVar.k2 + pl.M(50.0f));
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        hm0 hm0Var = this.A0.L2;
        if ((view instanceof s44) && hm0Var != null) {
            canvas.save();
            hm0Var.setBounds(0, view.getTop(), getMeasuredWidth(), getMeasuredHeight());
            canvas.clipPath(hm0Var.m());
            hm0Var.draw(canvas);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final hvb getResourceProvider() {
        return this.A0.H0;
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
        fla flaVar = this.A0;
        Drawable drawable = flaVar.I1;
        FrameLayout frameLayout = flaVar.s1;
        canvas.translate(0.0f, flaVar.k2);
        int M2 = pl.M(6.0f) + (flaVar.g2 - flaVar.r0) + this.t0;
        int M3 = ((flaVar.g2 - flaVar.r0) - pl.M(13.0f)) + this.t0;
        flaVar.O1 = M3;
        int M4 = pl.M(60.0f) + getMeasuredHeight();
        int i2 = flaVar.r0;
        int i3 = M4 + i2;
        boolean z3 = true;
        if (!flaVar.V) {
            int i4 = flaVar.x2.b;
            M2 += i4;
            if (this.s0 && M3 + i2 < i4) {
                z2 = true;
            } else {
                z2 = false;
            }
            f = this.z0.d(z2);
            M3 = pl.W1(f, M3 + i4, -i2);
        } else {
            f = 0.0f;
        }
        drawable.setBounds(0, M3, getMeasuredWidth(), i3);
        drawable.draw(canvas);
        float f2 = flaVar.r0 + M3 + flaVar.k2;
        if (flaVar.n1 != f2) {
            flaVar.n1 = f2;
            flaVar.h1.invalidate();
        }
        if (frameLayout != null) {
            if (M3 <= flaVar.x2.b && frameLayout.getChildCount() > 0) {
                frameLayout.setTranslationY(0.0f);
                u31 u31Var = u31.x;
                if (u31Var != null) {
                    y21 y21Var = u31Var.e;
                    if (y21Var != null) {
                        y21Var.setTop(true);
                    }
                    u31Var.b();
                }
            } else {
                frameLayout.setTranslationY(Math.max(0, ((M3 + flaVar.r0) - frameLayout.getTop()) - frameLayout.getMeasuredHeight()));
            }
        }
        if (f < 1.0f) {
            float f3 = M2;
            float measuredWidth = (getMeasuredWidth() + pl.M(36.0f)) / 2;
            float M5 = pl.M(4.0f) + M2;
            RectF rectF = this.r0;
            rectF.set((getMeasuredWidth() - M) / 2, f3, measuredWidth, M5);
            lvb.s0.setColor(lvb.v0(lvb.zj, flaVar.H0));
            lvb.s0.setAlpha((int) ((1.0f - f) * paint.getAlpha()));
            canvas.drawRoundRect(rectF, pl.M(2.0f), pl.M(2.0f), lvb.s0);
        }
        int systemUiVisibility = getSystemUiVisibility();
        if (pl.B(lvb.v0(lvb.h5, flaVar.H0)) > 0.721f && 0.0f > flaVar.x2.b * 0.5f) {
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
        this.u0 = this.t0;
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z = this.s0;
        fla flaVar = this.A0;
        if (!z) {
            if (motionEvent.getAction() == 0 && motionEvent.getY() < this.t0 - pl.M(30.0f)) {
                flaVar.dismiss();
                return true;
            }
        } else if (motionEvent.getAction() == 0 && flaVar.g2 != 0 && motionEvent.getY() < flaVar.g2 - pl.M(30.0f)) {
            flaVar.dismiss();
            return true;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final void onLayout(boolean r17, int r18, int r19, int r20, int r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rka.onLayout(boolean, int, int, int, int):void");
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
        rka rkaVar = this;
        fla flaVar = rkaVar.A0;
        gka gkaVar = flaVar.x1;
        FrameLayout frameLayout = flaVar.T1;
        gka gkaVar2 = flaVar.w1;
        td9 td9Var = flaVar.v1;
        if (rkaVar.getLayoutParams().height > 0) {
            size = rkaVar.getLayoutParams().height;
        } else {
            size = View.MeasureSpec.getSize(i2);
        }
        v95 v95Var = flaVar.y1;
        int i8 = 0;
        if (rkaVar.getLayoutParams().height <= 0) {
            z = true;
        } else {
            z = false;
        }
        v95Var.G = z;
        vg4 vg4Var = flaVar.A1;
        if (rkaVar.getLayoutParams().height <= 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        vg4Var.G = z2;
        if (!flaVar.V) {
            rkaVar.q0 = true;
            int i9 = flaVar.s0;
            rkaVar.setPadding(i9, flaVar.x2.b, i9, 0);
            rkaVar.q0 = false;
        }
        int paddingTop = size - rkaVar.getPaddingTop();
        int max = Math.max(flaVar.D1.b(), flaVar.B1.b() - 1);
        int y = io9.y(103.0f, Math.max(2, (int) Math.ceil(max / 4.0f)), pl.M(48.0f) + pl.M(103.0f)) + flaVar.r0;
        if (td9Var.getVisibility() != 8) {
            int y2 = io9.y(103.0f, Math.max(2, (int) Math.ceil((flaVar.C1.b() - 1) / 4.0f)), pl.M(48.0f) + pl.M(103.0f)) + flaVar.r0;
            if (y2 > y) {
                y = pl.W1(td9Var.getAlpha(), y, y2);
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
        int M = pl.M(i4 + 100) + flaVar.x2.d;
        if (gkaVar2.getPaddingTop() != i3 || gkaVar2.getPaddingBottom() != M) {
            rkaVar.q0 = true;
            gkaVar2.setPadding(0, i3, 0, M);
            td9Var.setPadding(0, i3, 0, M);
            rkaVar.q0 = false;
        }
        if (flaVar.d && rkaVar.getLayoutParams().height <= 0 && gkaVar.getPaddingTop() != i3) {
            rkaVar.q0 = true;
            if (frameLayout == null) {
                i10 = 0;
            }
            gkaVar.setPadding(0, 0, 0, pl.M(i10 + 60) + flaVar.x2.d);
            rkaVar.q0 = false;
        }
        if (y >= size) {
            z3 = true;
        } else {
            z3 = false;
        }
        rkaVar.s0 = z3;
        if (z3) {
            i5 = 0;
        } else {
            i5 = size - y;
        }
        rkaVar.t0 = i5;
        rkaVar.q0 = true;
        flaVar.y0(false);
        rkaVar.q0 = false;
        rkaVar.setMeasuredDimension(View.MeasureSpec.getSize(i), size);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, 1073741824);
        int size2 = View.MeasureSpec.getSize(i);
        int size3 = View.MeasureSpec.getSize(makeMeasureSpec);
        int i11 = flaVar.s0;
        FrameLayout frameLayout2 = flaVar.p1;
        kka kkaVar = flaVar.j1;
        int i12 = size2 - (i11 << 1);
        int R = rkaVar.R();
        flaVar.E2 = R;
        if (!kkaVar.N && R <= pl.M(20.0f) && !kkaVar.e && !kkaVar.O) {
            rkaVar.q0 = true;
            kkaVar.k();
            rkaVar.q0 = false;
        }
        rkaVar.q0 = true;
        if (flaVar.E2 <= pl.M(20.0f)) {
            if (!pl.E) {
                if (flaVar.d) {
                    emojiPadding = 0;
                } else {
                    emojiPadding = kkaVar.getEmojiPadding();
                }
                size3 -= emojiPadding;
                makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size3, 1073741824);
            }
            if (kkaVar.e) {
                i7 = 8;
            } else {
                i7 = 0;
            }
            if (frameLayout2 != null) {
                frameLayout2.setVisibility(i7);
            }
            i6 = 8;
        } else {
            if (!kkaVar.o()) {
                kkaVar.k();
            }
            i6 = 8;
            if (frameLayout2 != null) {
                frameLayout2.setVisibility(8);
            }
        }
        int i13 = makeMeasureSpec;
        int i14 = size3;
        rkaVar.q0 = false;
        int childCount = rkaVar.getChildCount();
        while (i8 < childCount) {
            View childAt = rkaVar.getChildAt(i8);
            if (childAt != null && childAt.getVisibility() != i6) {
                if (kkaVar.n(childAt)) {
                    if (!pl.E && !pl.Q1()) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(i12, 1073741824), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, 1073741824));
                    } else if (pl.Q1()) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(i12, 1073741824), View.MeasureSpec.makeMeasureSpec(Math.min(pl.M(200.0f), rkaVar.getPaddingTop() + (i14 - flaVar.x2.b)), 1073741824));
                    } else {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(i12, 1073741824), View.MeasureSpec.makeMeasureSpec(rkaVar.getPaddingTop() + (i14 - flaVar.x2.b), 1073741824));
                    }
                } else {
                    rkaVar.measureChildWithMargins(childAt, i, 0, i13, 0);
                }
            }
            i8++;
            rkaVar = this;
        }
        flaVar.O0();
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.A0.I && super.onTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }

    @Override
    public final void requestLayout() {
        if (this.q0) {
            return;
        }
        super.requestLayout();
    }
}
