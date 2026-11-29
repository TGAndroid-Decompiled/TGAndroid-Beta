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
public final class pga extends rpa {
    public boolean m0;
    public final RectF n0;
    public boolean o0;
    public int p0;
    public int q0;
    public int r0;
    public int s0;
    public int t0;
    public int u0;
    public final mn v0;
    public final dha w0;

    public pga(dha dhaVar, Context context) {
        super(context, null);
        this.w0 = dhaVar;
        this.m0 = false;
        this.n0 = new RectF();
        this.I = new oga(this, this);
        hm.B(brb.v0(brb.h5, dhaVar.J0));
        this.v0 = new mn(this, 0L, 350L, r53.h);
    }

    @Override
    public final void J(Canvas canvas, ArrayList arrayList) {
        dha dhaVar = this.w0;
        ega egaVar = dhaVar.B1;
        u99 u99Var = dhaVar.z1;
        ega egaVar2 = dhaVar.A1;
        if (egaVar2.getVisibility() == 0 && egaVar2.getAlpha() >= 0.0f) {
            canvas.save();
            canvas.translate(egaVar2.getX(), egaVar2.getY());
            egaVar2.draw(canvas);
            canvas.restore();
        }
        if (u99Var.getVisibility() == 0 && u99Var.getAlpha() >= 0.0f) {
            canvas.save();
            canvas.translate(u99Var.getX(), u99Var.getY());
            u99Var.draw(canvas);
            canvas.restore();
        }
        if (egaVar.getVisibility() == 0 && egaVar.getAlpha() >= 0.0f) {
            canvas.save();
            canvas.translate(egaVar.getX(), egaVar.getY());
            egaVar.draw(canvas);
            canvas.restore();
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        dha dhaVar = this.w0;
        canvas.clipRect(0.0f, getPaddingTop() + dhaVar.o2, getMeasuredWidth(), getMeasuredHeight() + dhaVar.o2 + hm.L(50.0f));
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        jm0 jm0Var = this.w0.P2;
        if ((view instanceof t34) && jm0Var != null) {
            canvas.save();
            jm0Var.setBounds(0, view.getTop(), getMeasuredWidth(), getMeasuredHeight());
            canvas.clipPath(jm0Var.m());
            jm0Var.draw(canvas);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final wqb getResourceProvider() {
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
        int L;
        Paint paint;
        boolean z2;
        canvas.save();
        dha dhaVar = this.w0;
        Drawable drawable = dhaVar.M1;
        FrameLayout frameLayout = dhaVar.w1;
        canvas.translate(0.0f, dhaVar.o2);
        int L2 = hm.L(6.0f) + (dhaVar.k2 - dhaVar.t0) + this.p0;
        int L3 = ((dhaVar.k2 - dhaVar.t0) - hm.L(13.0f)) + this.p0;
        dhaVar.S1 = L3;
        int L4 = hm.L(60.0f) + getMeasuredHeight();
        int i2 = dhaVar.t0;
        int i3 = L4 + i2;
        boolean z3 = true;
        if (!dhaVar.W) {
            int i4 = dhaVar.B2.b;
            L2 += i4;
            if (this.o0 && L3 + i2 < i4) {
                z2 = true;
            } else {
                z2 = false;
            }
            f = this.v0.d(z2);
            L3 = hm.U1(f, L3 + i4, -i2);
        } else {
            f = 0.0f;
        }
        drawable.setBounds(0, L3, getMeasuredWidth(), i3);
        drawable.draw(canvas);
        float f2 = dhaVar.t0 + L3 + dhaVar.o2;
        if (dhaVar.r1 != f2) {
            dhaVar.r1 = f2;
            dhaVar.l1.invalidate();
        }
        if (frameLayout != null) {
            if (L3 <= dhaVar.B2.b && frameLayout.getChildCount() > 0) {
                frameLayout.setTranslationY(0.0f);
                v31 v31Var = v31.x;
                if (v31Var != null) {
                    z21 z21Var = v31Var.e;
                    if (z21Var != null) {
                        z21Var.setTop(true);
                    }
                    v31Var.b();
                }
            } else {
                frameLayout.setTranslationY(Math.max(0, ((L3 + dhaVar.t0) - frameLayout.getTop()) - frameLayout.getMeasuredHeight()));
            }
        }
        if (f < 1.0f) {
            float f3 = L2;
            float measuredWidth = (getMeasuredWidth() + hm.L(36.0f)) / 2;
            float L5 = hm.L(4.0f) + L2;
            RectF rectF = this.n0;
            rectF.set((getMeasuredWidth() - L) / 2, f3, measuredWidth, L5);
            brb.s0.setColor(brb.v0(brb.zj, dhaVar.J0));
            brb.s0.setAlpha((int) ((1.0f - f) * paint.getAlpha()));
            canvas.drawRoundRect(rectF, hm.L(2.0f), hm.L(2.0f), brb.s0);
        }
        int systemUiVisibility = getSystemUiVisibility();
        if (hm.B(brb.v0(brb.h5, dhaVar.J0)) > 0.721f && 0.0f > dhaVar.B2.b * 0.5f) {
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
        dha dhaVar = this.w0;
        if (!z) {
            if (motionEvent.getAction() == 0 && motionEvent.getY() < this.p0 - hm.L(30.0f)) {
                dhaVar.dismiss();
                return true;
            }
        } else if (motionEvent.getAction() == 0 && dhaVar.k2 != 0 && motionEvent.getY() < dhaVar.k2 - hm.L(30.0f)) {
            dhaVar.dismiss();
            return true;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final void onLayout(boolean r17, int r18, int r19, int r20, int r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pga.onLayout(boolean, int, int, int, int):void");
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
        pga pgaVar = this;
        dha dhaVar = pgaVar.w0;
        ega egaVar = dhaVar.B1;
        FrameLayout frameLayout = dhaVar.X1;
        ega egaVar2 = dhaVar.A1;
        u99 u99Var = dhaVar.z1;
        if (pgaVar.getLayoutParams().height > 0) {
            size = pgaVar.getLayoutParams().height;
        } else {
            size = View.MeasureSpec.getSize(i2);
        }
        m75 m75Var = dhaVar.C1;
        int i8 = 0;
        if (pgaVar.getLayoutParams().height <= 0) {
            z = true;
        } else {
            z = false;
        }
        m75Var.G = z;
        ve4 ve4Var = dhaVar.E1;
        if (pgaVar.getLayoutParams().height <= 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        ve4Var.G = z2;
        if (!dhaVar.W) {
            pgaVar.m0 = true;
            int i9 = dhaVar.u0;
            pgaVar.setPadding(i9, dhaVar.B2.b, i9, 0);
            pgaVar.m0 = false;
        }
        int paddingTop = size - pgaVar.getPaddingTop();
        int max = Math.max(dhaVar.H1.b(), dhaVar.F1.b() - 1);
        int y = mk9.y(103.0f, Math.max(2, (int) Math.ceil(max / 4.0f)), hm.L(48.0f) + hm.L(103.0f)) + dhaVar.t0;
        if (u99Var.getVisibility() != 8) {
            int y2 = mk9.y(103.0f, Math.max(2, (int) Math.ceil((dhaVar.G1.b() - 1) / 4.0f)), hm.L(48.0f) + hm.L(103.0f)) + dhaVar.t0;
            if (y2 > y) {
                y = hm.U1(u99Var.getAlpha(), y, y2);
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
        int L = hm.L(i4 + 100) + dhaVar.B2.d;
        if (egaVar2.getPaddingTop() != i3 || egaVar2.getPaddingBottom() != L) {
            pgaVar.m0 = true;
            egaVar2.setPadding(0, i3, 0, L);
            u99Var.setPadding(0, i3, 0, L);
            pgaVar.m0 = false;
        }
        if (dhaVar.d && pgaVar.getLayoutParams().height <= 0 && egaVar.getPaddingTop() != i3) {
            pgaVar.m0 = true;
            if (frameLayout == null) {
                i10 = 0;
            }
            egaVar.setPadding(0, 0, 0, hm.L(i10 + 60) + dhaVar.B2.d);
            pgaVar.m0 = false;
        }
        if (y >= size) {
            z3 = true;
        } else {
            z3 = false;
        }
        pgaVar.o0 = z3;
        if (z3) {
            i5 = 0;
        } else {
            i5 = size - y;
        }
        pgaVar.p0 = i5;
        pgaVar.m0 = true;
        dhaVar.E0(false);
        pgaVar.m0 = false;
        pgaVar.setMeasuredDimension(View.MeasureSpec.getSize(i), size);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, 1073741824);
        int size2 = View.MeasureSpec.getSize(i);
        int size3 = View.MeasureSpec.getSize(makeMeasureSpec);
        int i11 = dhaVar.u0;
        FrameLayout frameLayout2 = dhaVar.t1;
        iga igaVar = dhaVar.n1;
        int i12 = size2 - (i11 << 1);
        int Q = pgaVar.Q();
        dhaVar.I2 = Q;
        if (!igaVar.O && Q <= hm.L(20.0f) && !igaVar.e && !igaVar.P) {
            pgaVar.m0 = true;
            igaVar.j();
            pgaVar.m0 = false;
        }
        pgaVar.m0 = true;
        if (dhaVar.I2 <= hm.L(20.0f)) {
            if (!hm.E) {
                if (dhaVar.d) {
                    emojiPadding = 0;
                } else {
                    emojiPadding = igaVar.getEmojiPadding();
                }
                size3 -= emojiPadding;
                makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size3, 1073741824);
            }
            if (igaVar.e) {
                i7 = 8;
            } else {
                i7 = 0;
            }
            if (frameLayout2 != null) {
                frameLayout2.setVisibility(i7);
            }
            i6 = 8;
        } else {
            if (!igaVar.m()) {
                igaVar.j();
            }
            i6 = 8;
            if (frameLayout2 != null) {
                frameLayout2.setVisibility(8);
            }
        }
        int i13 = makeMeasureSpec;
        int i14 = size3;
        pgaVar.m0 = false;
        int childCount = pgaVar.getChildCount();
        while (i8 < childCount) {
            View childAt = pgaVar.getChildAt(i8);
            if (childAt != null && childAt.getVisibility() != i6) {
                if (igaVar.l(childAt)) {
                    if (!hm.E && !hm.O1()) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(i12, 1073741824), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, 1073741824));
                    } else if (hm.O1()) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(i12, 1073741824), View.MeasureSpec.makeMeasureSpec(Math.min(hm.L(200.0f), pgaVar.getPaddingTop() + (i14 - dhaVar.B2.b)), 1073741824));
                    } else {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(i12, 1073741824), View.MeasureSpec.makeMeasureSpec(pgaVar.getPaddingTop() + (i14 - dhaVar.B2.b), 1073741824));
                    }
                } else {
                    pgaVar.measureChildWithMargins(childAt, i, 0, i13, 0);
                }
            }
            i8++;
            pgaVar = this;
        }
        dhaVar.U0();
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
