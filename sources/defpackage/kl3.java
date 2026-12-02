package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.SparseIntArray;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class kl3 extends psa {
    public final Paint q0;
    public int r0;
    public int s0;
    public int t0;
    public VelocityTracker u0;
    public final Rect v0;
    public boolean w0;
    public final sk2 x0;
    public final rl3 y0;

    public kl3(rl3 rl3Var, Context context) {
        super(context, null);
        this.y0 = rl3Var;
        this.q0 = new Paint(1);
        this.v0 = new Rect();
        this.x0 = new sk2(new uu2(this));
    }

    @Override
    public final void I(android.graphics.Canvas r9, float r10, android.graphics.Rect r11, android.graphics.Paint r12, boolean r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kl3.I(android.graphics.Canvas, float, android.graphics.Rect, android.graphics.Paint, boolean):void");
    }

    @Override
    public final void K(Canvas canvas, ArrayList arrayList) {
        yk3 yk3Var;
        mc9 m;
        rl3 rl3Var = this.y0;
        if (rl3Var.s3 && (yk3Var = rl3Var.D0) != null && yk3Var.getVisibility() == 0) {
            yk3 yk3Var2 = rl3Var.D0;
            View[] viewArr = yk3Var2.e;
            for (int i = 0; i < viewArr.length; i++) {
                View view = viewArr[i];
                if (view != null && view.getVisibility() == 0 && (m = woc.m(viewArr[i])) != null) {
                    for (int i2 = 0; i2 < m.getChildCount(); i2++) {
                        View childAt = m.getChildAt(i2);
                        if (childAt.getY() < ol.M(100.0f) + ol.M(203.0f)) {
                            int save = canvas.save();
                            canvas.translate(viewArr[i].getX(), childAt.getY() + m.getY() + viewArr[i].getY() + yk3Var2.getY());
                            childAt.draw(canvas);
                            canvas.restoreToCount(save);
                        }
                    }
                }
            }
        }
    }

    @Override
    public final void L() {
        e25 e25Var;
        super.L();
        e25Var = ((e) this.y0).glassEngine;
        e25Var.g();
    }

    @Override
    public final boolean O() {
        return true;
    }

    public final boolean Z() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kl3.Z():boolean");
    }

    public final int a0() {
        a aVar;
        float f;
        rl3 rl3Var = this.y0;
        aVar = ((e) rl3Var).actionBar;
        float height = aVar.getHeight();
        jk3 jk3Var = rl3Var.H3;
        if (jk3Var != null && jk3Var.c()) {
            f = rl3Var.H3.e;
        } else {
            f = 0.0f;
        }
        if (rl3Var.L) {
            height = jg4.A(1.0f, rl3Var.w3, (1.0f - f) * (1.0f - rl3Var.z1) * ol.M(81.0f), height);
        }
        return (int) jg4.A(1.0f, f, (1.0f - rl3Var.z1) * (1.0f - rl3Var.w3) * ol.M(48.0f), height + rl3Var.U);
    }

    public final int b0() {
        float f;
        rl3 rl3Var = this.y0;
        float f2 = rl3Var.O;
        jk3 jk3Var = rl3Var.H3;
        if (jk3Var != null && jk3Var.c()) {
            f = rl3Var.H3.e;
        } else {
            f = 0.0f;
        }
        return (int) jg4.A(1.0f, rl3Var.z1, jg4.z(1.0f, f, 1.0f - rl3Var.w3, f2), -getY());
    }

    public final boolean c0(MotionEvent motionEvent, boolean z) {
        int i;
        a aVar;
        rl3 rl3Var = this.y0;
        fl3 fl3Var = rl3Var.A0;
        SparseIntArray sparseIntArray = fl3Var.l0;
        int i2 = fl3Var.L;
        if (z) {
            i = 1;
        } else {
            i = -1;
        }
        int i3 = sparseIntArray.get(i2 + i, -1);
        if (i3 < 0) {
            return false;
        }
        getParent().requestDisallowInterceptTouchEvent(true);
        rl3Var.p3 = false;
        rl3Var.o3 = true;
        this.s0 = (int) (motionEvent.getX() + rl3Var.l3);
        aVar = ((e) rl3Var).actionBar;
        aVar.setEnabled(false);
        rl3Var.A0.setEnabled(false);
        ql3 ql3Var = rl3Var.f0[1];
        ql3Var.h = i3;
        ql3Var.setVisibility(0);
        rl3Var.k3 = z;
        rl3Var.j5(false);
        rl3Var.n5(true);
        ql3[] ql3VarArr = rl3Var.f0;
        if (z) {
            ql3VarArr[1].setTranslationX(ql3VarArr[0].getMeasuredWidth());
            return true;
        }
        ql3VarArr[1].setTranslationX(-ql3VarArr[0].getMeasuredWidth());
        return true;
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kl3.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (!this.x0.a(this, motionEvent) && !super.dispatchTouchEvent(motionEvent)) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        a aVar;
        a aVar2;
        rl3 rl3Var = this.y0;
        if (view == rl3Var.L0) {
            return true;
        }
        if (psa.p0) {
            return super.drawChild(canvas, view, j);
        }
        ql3[] ql3VarArr = rl3Var.f0;
        int i = 0;
        if (view != ql3VarArr[0] && ((ql3VarArr.length <= 1 || view != ql3VarArr[1]) && view != rl3Var.L1 && view != rl3Var.A0)) {
            aVar = ((e) rl3Var).actionBar;
            if (view == aVar && rl3Var.d4 != 1.0f) {
                canvas.save();
                if (rl3Var.e4) {
                    canvas.translate((1.0f - rl3Var.d4) * ol.M(40.0f) * (-1), 0.0f);
                } else {
                    float B = ny6.B(1.0f, rl3Var.d4, 0.05f, 1.0f);
                    canvas.translate((1.0f - rl3Var.d4) * (-ol.M(4.0f)), 0.0f);
                    aVar2 = ((e) rl3Var).actionBar;
                    if (aVar2.getOccupyStatusBar()) {
                        i = ol.m;
                    }
                    canvas.scale(B, B, 0.0f, (a.getCurrentActionBarHeight() / 2.0f) + i);
                }
                boolean drawChild = super.drawChild(canvas, view, j);
                canvas.restore();
                return drawChild;
            }
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        if (view != rl3Var.L1 && view != rl3Var.A0) {
            canvas.clipRect(0.0f, (-getY()) + b0() + a0(), getMeasuredWidth(), getMeasuredHeight());
        }
        float f = rl3Var.d4;
        if (f != 1.0f) {
            if (rl3Var.e4) {
                canvas.translate((1.0f - rl3Var.d4) * ol.M(40.0f) * (-1), 0.0f);
            } else {
                float B2 = ny6.B(1.0f, f, 0.05f, 1.0f);
                canvas.translate((1.0f - rl3Var.d4) * (-ol.M(4.0f)), 0.0f);
                canvas.scale(B2, B2, 0.0f, (-getY()) + rl3Var.O + a0());
            }
        }
        boolean drawChild2 = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild2;
    }

    @Override
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        bm bmVar = this.y0.F3;
        if (bmVar != null) {
            bmVar.a();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        bm bmVar = this.y0.F3;
        if (bmVar != null) {
            bmVar.b();
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        a aVar;
        fl3 fl3Var;
        int actionMasked = motionEvent.getActionMasked();
        rl3 rl3Var = this.y0;
        if (actionMasked == 1 || actionMasked == 3) {
            aVar = ((e) rl3Var).actionBar;
            if (aVar.B()) {
                rl3Var.a1 = true;
            }
        }
        if (Z() || (((fl3Var = rl3Var.A0) != null && fl3Var.Q) || onTouchEvent(motionEvent))) {
            return true;
        }
        return false;
    }

    @Override
    public final void onLayout(boolean r17, int r18, int r19, int r20, int r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kl3.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        boolean z;
        a aVar;
        a aVar2;
        int i3;
        a aVar3;
        int i4;
        a aVar4;
        a aVar5;
        int i5;
        rl3 rl3Var = this.y0;
        byte b = rl3Var.a;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        if (size2 > size) {
            z = true;
        } else {
            z = false;
        }
        setMeasuredDimension(size, size2);
        r7 r7Var = rl3Var.n0;
        if (r7Var != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) r7Var.getLayoutParams();
            aVar5 = ((e) rl3Var).actionBar;
            if (aVar5.getOccupyStatusBar()) {
                i5 = ol.m;
            } else {
                i5 = 0;
            }
            layoutParams.topMargin = i5;
            layoutParams.height = a.getCurrentActionBarHeight();
        }
        aVar = ((e) rl3Var).actionBar;
        measureChildWithMargins(aVar, i, 0, i2, 0);
        int R = R();
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            if (childAt != null && childAt.getVisibility() != 8) {
                aVar2 = ((e) rl3Var).actionBar;
                if (childAt != aVar2) {
                    if (childAt instanceof cb3) {
                        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, 1073741824);
                        int size3 = View.MeasureSpec.getSize(i2);
                        int M = ol.M(10.0f);
                        int M2 = ol.M(2.0f) + size3;
                        aVar4 = ((e) rl3Var).actionBar;
                        childAt.measure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(Math.max(M, M2 - aVar4.getMeasuredHeight()), 1073741824));
                    } else if (childAt instanceof ql3) {
                        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(size, 1073741824);
                        int M3 = ol.M(2.0f) + size2;
                        if (rl3Var.H3.c()) {
                            if (rl3Var.x) {
                                M3 = ol.M(50.0f) + M3;
                            }
                            if (rl3Var.L) {
                                M3 = ol.M(81.0f) + M3;
                            }
                            M3 = ol.M(48.0f) + M3;
                        }
                        int i7 = M3 + rl3Var.Q;
                        if (rl3Var.x3 == null) {
                            childAt.setTranslationY(0.0f);
                        }
                        if (rl3Var.f4) {
                            i4 = (int) (i7 * 0.05f);
                        } else {
                            i4 = 0;
                        }
                        childAt.setPadding(childAt.getPaddingLeft(), childAt.getPaddingTop(), childAt.getPaddingRight(), i4);
                        childAt.measure(makeMeasureSpec2, View.MeasureSpec.makeMeasureSpec(Math.max(ol.M(10.0f), i7 + i4), 1073741824));
                        childAt.setPivotX(childAt.getMeasuredWidth() / 2.0f);
                    } else {
                        yk3 yk3Var = rl3Var.D0;
                        if (childAt == yk3Var) {
                            yk3Var.setTranslationY(rl3Var.J0);
                            rl3Var.D0.s0.setKeyboardHeight(R);
                            int makeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(size, 1073741824);
                            int makeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(ol.M(b) + View.MeasureSpec.getSize(i2), 1073741824);
                            rl3Var.c3(true);
                            childAt.measure(makeMeasureSpec3, makeMeasureSpec4);
                            childAt.setPivotX(childAt.getMeasuredWidth() / 2.0f);
                            Rect rect = ol.Q;
                            aVar3 = ((e) rl3Var).actionBar;
                            rect.set(0, (ol.M(b) + aVar3.getMeasuredHeight()) - ol.M(2.0f), childAt.getMeasuredWidth(), childAt.getMeasuredHeight());
                        } else {
                            zj3 zj3Var = rl3Var.D1;
                            if (zj3Var != null && zj3Var.V0(childAt)) {
                                if (ol.E) {
                                    if (ol.P1()) {
                                        childAt.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(Math.min(ol.M(320.0f), getPaddingTop() + (size2 - ol.m)), 1073741824));
                                    } else {
                                        childAt.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(getPaddingTop() + (size2 - ol.m), 1073741824));
                                    }
                                } else {
                                    childAt.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, 1073741824));
                                }
                            } else if (childAt == rl3Var.H3) {
                                int size4 = View.MeasureSpec.getSize(i2);
                                if (rl3Var.f4) {
                                    i3 = (int) (size4 * 0.05f);
                                } else {
                                    i3 = 0;
                                }
                                rl3Var.H3.setTransitionPaddingBottom(i3);
                                childAt.measure(i, View.MeasureSpec.makeMeasureSpec(Math.max(ol.M(10.0f), size4 + i3), 1073741824));
                            } else {
                                measureChildWithMargins(childAt, i, 0, i2, 0);
                            }
                        }
                    }
                }
            }
        }
        if (z != this.w0) {
            post(new jl3(this, (byte) 1));
            this.w0 = z;
        }
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kl3.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        rl3 rl3Var = this.y0;
        if (rl3Var.p3 && !rl3Var.o3) {
            onTouchEvent(null);
        }
        super.requestDisallowInterceptTouchEvent(z);
    }
}
