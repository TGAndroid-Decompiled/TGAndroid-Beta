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
public final class kja extends osa {
    public final yja A0;
    public boolean q0;
    public final RectF r0;
    public boolean s0;
    public int t0;
    public int u0;
    public int v0;
    public int w0;
    public int x0;
    public int y0;
    public final tm z0;

    public kja(yja yjaVar, Context context) {
        super(context, null);
        this.A0 = yjaVar;
        this.q0 = false;
        this.r0 = new RectF();
        this.I = new jja(this, this);
        ol.B(wtb.v0(wtb.h5, yjaVar.H0));
        this.z0 = new tm(this, 0L, 350L, j63.h);
    }

    @Override
    public final void K(Canvas canvas, ArrayList arrayList) {
        yja yjaVar = this.A0;
        yia yiaVar = yjaVar.x1;
        lc9 lc9Var = yjaVar.v1;
        yia yiaVar2 = yjaVar.w1;
        if (yiaVar2.getVisibility() == 0 && yiaVar2.getAlpha() >= 0.0f) {
            canvas.save();
            canvas.translate(yiaVar2.getX(), yiaVar2.getY());
            yiaVar2.draw(canvas);
            canvas.restore();
        }
        if (lc9Var.getVisibility() == 0 && lc9Var.getAlpha() >= 0.0f) {
            canvas.save();
            canvas.translate(lc9Var.getX(), lc9Var.getY());
            lc9Var.draw(canvas);
            canvas.restore();
        }
        if (yiaVar.getVisibility() == 0 && yiaVar.getAlpha() >= 0.0f) {
            canvas.save();
            canvas.translate(yiaVar.getX(), yiaVar.getY());
            yiaVar.draw(canvas);
            canvas.restore();
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        yja yjaVar = this.A0;
        canvas.clipRect(0.0f, getPaddingTop() + yjaVar.k2, getMeasuredWidth(), getMeasuredHeight() + yjaVar.k2 + ol.M(50.0f));
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        gm0 gm0Var = this.A0.L2;
        if ((view instanceof r44) && gm0Var != null) {
            canvas.save();
            gm0Var.setBounds(0, view.getTop(), getMeasuredWidth(), getMeasuredHeight());
            canvas.clipPath(gm0Var.m());
            gm0Var.draw(canvas);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final rtb getResourceProvider() {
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
        yja yjaVar = this.A0;
        Drawable drawable = yjaVar.I1;
        FrameLayout frameLayout = yjaVar.s1;
        canvas.translate(0.0f, yjaVar.k2);
        int M2 = ol.M(6.0f) + (yjaVar.g2 - yjaVar.r0) + this.t0;
        int M3 = ((yjaVar.g2 - yjaVar.r0) - ol.M(13.0f)) + this.t0;
        yjaVar.O1 = M3;
        int M4 = ol.M(60.0f) + getMeasuredHeight();
        int i2 = yjaVar.r0;
        int i3 = M4 + i2;
        boolean z3 = true;
        if (!yjaVar.V) {
            int i4 = yjaVar.x2.b;
            M2 += i4;
            if (this.s0 && M3 + i2 < i4) {
                z2 = true;
            } else {
                z2 = false;
            }
            f = this.z0.d(z2);
            M3 = ol.V1(f, M3 + i4, -i2);
        } else {
            f = 0.0f;
        }
        drawable.setBounds(0, M3, getMeasuredWidth(), i3);
        drawable.draw(canvas);
        float f2 = yjaVar.r0 + M3 + yjaVar.k2;
        if (yjaVar.n1 != f2) {
            yjaVar.n1 = f2;
            yjaVar.h1.invalidate();
        }
        if (frameLayout != null) {
            if (M3 <= yjaVar.x2.b && frameLayout.getChildCount() > 0) {
                frameLayout.setTranslationY(0.0f);
                t31 t31Var = t31.x;
                if (t31Var != null) {
                    x21 x21Var = t31Var.e;
                    if (x21Var != null) {
                        x21Var.setTop(true);
                    }
                    t31Var.b();
                }
            } else {
                frameLayout.setTranslationY(Math.max(0, ((M3 + yjaVar.r0) - frameLayout.getTop()) - frameLayout.getMeasuredHeight()));
            }
        }
        if (f < 1.0f) {
            float f3 = M2;
            float measuredWidth = (getMeasuredWidth() + ol.M(36.0f)) / 2;
            float M5 = ol.M(4.0f) + M2;
            RectF rectF = this.r0;
            rectF.set((getMeasuredWidth() - M) / 2, f3, measuredWidth, M5);
            wtb.s0.setColor(wtb.v0(wtb.zj, yjaVar.H0));
            wtb.s0.setAlpha((int) ((1.0f - f) * paint.getAlpha()));
            canvas.drawRoundRect(rectF, ol.M(2.0f), ol.M(2.0f), wtb.s0);
        }
        int systemUiVisibility = getSystemUiVisibility();
        if (ol.B(wtb.v0(wtb.h5, yjaVar.H0)) > 0.721f && 0.0f > yjaVar.x2.b * 0.5f) {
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
        yja yjaVar = this.A0;
        if (!z) {
            if (motionEvent.getAction() == 0 && motionEvent.getY() < this.t0 - ol.M(30.0f)) {
                yjaVar.dismiss();
                return true;
            }
        } else if (motionEvent.getAction() == 0 && yjaVar.g2 != 0 && motionEvent.getY() < yjaVar.g2 - ol.M(30.0f)) {
            yjaVar.dismiss();
            return true;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final void onLayout(boolean r17, int r18, int r19, int r20, int r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kja.onLayout(boolean, int, int, int, int):void");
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
        kja kjaVar = this;
        yja yjaVar = kjaVar.A0;
        yia yiaVar = yjaVar.x1;
        FrameLayout frameLayout = yjaVar.T1;
        yia yiaVar2 = yjaVar.w1;
        lc9 lc9Var = yjaVar.v1;
        if (kjaVar.getLayoutParams().height > 0) {
            size = kjaVar.getLayoutParams().height;
        } else {
            size = View.MeasureSpec.getSize(i2);
        }
        l95 l95Var = yjaVar.y1;
        int i8 = 0;
        if (kjaVar.getLayoutParams().height <= 0) {
            z = true;
        } else {
            z = false;
        }
        l95Var.G = z;
        kg4 kg4Var = yjaVar.A1;
        if (kjaVar.getLayoutParams().height <= 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        kg4Var.G = z2;
        if (!yjaVar.V) {
            kjaVar.q0 = true;
            int i9 = yjaVar.s0;
            kjaVar.setPadding(i9, yjaVar.x2.b, i9, 0);
            kjaVar.q0 = false;
        }
        int paddingTop = size - kjaVar.getPaddingTop();
        int max = Math.max(yjaVar.D1.b(), yjaVar.B1.b() - 1);
        int y = cn9.y(103.0f, Math.max(2, (int) Math.ceil(max / 4.0f)), ol.M(48.0f) + ol.M(103.0f)) + yjaVar.r0;
        if (lc9Var.getVisibility() != 8) {
            int y2 = cn9.y(103.0f, Math.max(2, (int) Math.ceil((yjaVar.C1.b() - 1) / 4.0f)), ol.M(48.0f) + ol.M(103.0f)) + yjaVar.r0;
            if (y2 > y) {
                y = ol.V1(lc9Var.getAlpha(), y, y2);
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
        int M = ol.M(i4 + 100) + yjaVar.x2.d;
        if (yiaVar2.getPaddingTop() != i3 || yiaVar2.getPaddingBottom() != M) {
            kjaVar.q0 = true;
            yiaVar2.setPadding(0, i3, 0, M);
            lc9Var.setPadding(0, i3, 0, M);
            kjaVar.q0 = false;
        }
        if (yjaVar.d && kjaVar.getLayoutParams().height <= 0 && yiaVar.getPaddingTop() != i3) {
            kjaVar.q0 = true;
            if (frameLayout == null) {
                i10 = 0;
            }
            yiaVar.setPadding(0, 0, 0, ol.M(i10 + 60) + yjaVar.x2.d);
            kjaVar.q0 = false;
        }
        if (y >= size) {
            z3 = true;
        } else {
            z3 = false;
        }
        kjaVar.s0 = z3;
        if (z3) {
            i5 = 0;
        } else {
            i5 = size - y;
        }
        kjaVar.t0 = i5;
        kjaVar.q0 = true;
        yjaVar.y0(false);
        kjaVar.q0 = false;
        kjaVar.setMeasuredDimension(View.MeasureSpec.getSize(i), size);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, 1073741824);
        int size2 = View.MeasureSpec.getSize(i);
        int size3 = View.MeasureSpec.getSize(makeMeasureSpec);
        int i11 = yjaVar.s0;
        FrameLayout frameLayout2 = yjaVar.p1;
        dja djaVar = yjaVar.j1;
        int i12 = size2 - (i11 << 1);
        int R = kjaVar.R();
        yjaVar.E2 = R;
        if (!djaVar.N && R <= ol.M(20.0f) && !djaVar.e && !djaVar.O) {
            kjaVar.q0 = true;
            djaVar.k();
            kjaVar.q0 = false;
        }
        kjaVar.q0 = true;
        if (yjaVar.E2 <= ol.M(20.0f)) {
            if (!ol.E) {
                if (yjaVar.d) {
                    emojiPadding = 0;
                } else {
                    emojiPadding = djaVar.getEmojiPadding();
                }
                size3 -= emojiPadding;
                makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size3, 1073741824);
            }
            if (djaVar.e) {
                i7 = 8;
            } else {
                i7 = 0;
            }
            if (frameLayout2 != null) {
                frameLayout2.setVisibility(i7);
            }
            i6 = 8;
        } else {
            if (!djaVar.o()) {
                djaVar.k();
            }
            i6 = 8;
            if (frameLayout2 != null) {
                frameLayout2.setVisibility(8);
            }
        }
        int i13 = makeMeasureSpec;
        int i14 = size3;
        kjaVar.q0 = false;
        int childCount = kjaVar.getChildCount();
        while (i8 < childCount) {
            View childAt = kjaVar.getChildAt(i8);
            if (childAt != null && childAt.getVisibility() != i6) {
                if (djaVar.n(childAt)) {
                    if (!ol.E && !ol.P1()) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(i12, 1073741824), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, 1073741824));
                    } else if (ol.P1()) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(i12, 1073741824), View.MeasureSpec.makeMeasureSpec(Math.min(ol.M(200.0f), kjaVar.getPaddingTop() + (i14 - yjaVar.x2.b)), 1073741824));
                    } else {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(i12, 1073741824), View.MeasureSpec.makeMeasureSpec(kjaVar.getPaddingTop() + (i14 - yjaVar.x2.b), 1073741824));
                    }
                } else {
                    kjaVar.measureChildWithMargins(childAt, i, 0, i13, 0);
                }
            }
            i8++;
            kjaVar = this;
        }
        yjaVar.O0();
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
