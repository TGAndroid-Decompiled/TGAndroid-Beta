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
public final class ll3 extends psa {
    public final Paint q0;
    public int r0;
    public int s0;
    public int t0;
    public VelocityTracker u0;
    public final Rect v0;
    public boolean w0;
    public final tk2 x0;
    public final sl3 y0;

    public ll3(sl3 sl3Var, Context context) {
        super(context, null);
        this.y0 = sl3Var;
        this.q0 = new Paint(1);
        this.v0 = new Rect();
        this.x0 = new tk2(new vu2(this));
    }

    @Override
    public final void I(android.graphics.Canvas r9, float r10, android.graphics.Rect r11, android.graphics.Paint r12, boolean r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ll3.I(android.graphics.Canvas, float, android.graphics.Rect, android.graphics.Paint, boolean):void");
    }

    @Override
    public final void K(Canvas canvas, ArrayList arrayList) {
        zk3 zk3Var;
        mc9 m;
        sl3 sl3Var = this.y0;
        if (sl3Var.s3 && (zk3Var = sl3Var.D0) != null && zk3Var.getVisibility() == 0) {
            zk3 zk3Var2 = sl3Var.D0;
            View[] viewArr = zk3Var2.e;
            for (int i = 0; i < viewArr.length; i++) {
                View view = viewArr[i];
                if (view != null && view.getVisibility() == 0 && (m = woc.m(viewArr[i])) != null) {
                    for (int i2 = 0; i2 < m.getChildCount(); i2++) {
                        View childAt = m.getChildAt(i2);
                        if (childAt.getY() < pl.M(100.0f) + pl.M(203.0f)) {
                            int save = canvas.save();
                            canvas.translate(viewArr[i].getX(), childAt.getY() + m.getY() + viewArr[i].getY() + zk3Var2.getY());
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
        f25 f25Var;
        super.L();
        f25Var = ((e) this.y0).glassEngine;
        f25Var.g();
    }

    @Override
    public final boolean O() {
        return true;
    }

    public final boolean Z() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ll3.Z():boolean");
    }

    public final int a0() {
        a aVar;
        float f;
        sl3 sl3Var = this.y0;
        aVar = ((e) sl3Var).actionBar;
        float height = aVar.getHeight();
        kk3 kk3Var = sl3Var.H3;
        if (kk3Var != null && kk3Var.c()) {
            f = sl3Var.H3.e;
        } else {
            f = 0.0f;
        }
        if (sl3Var.L) {
            height = en4.z(1.0f, sl3Var.w3, (1.0f - f) * (1.0f - sl3Var.z1) * pl.M(81.0f), height);
        }
        return (int) en4.z(1.0f, f, (1.0f - sl3Var.z1) * (1.0f - sl3Var.w3) * pl.M(48.0f), height + sl3Var.U);
    }

    public final int b0() {
        float f;
        sl3 sl3Var = this.y0;
        float f2 = sl3Var.O;
        kk3 kk3Var = sl3Var.H3;
        if (kk3Var != null && kk3Var.c()) {
            f = sl3Var.H3.e;
        } else {
            f = 0.0f;
        }
        return (int) en4.z(1.0f, sl3Var.z1, en4.y(1.0f, f, 1.0f - sl3Var.w3, f2), -getY());
    }

    public final boolean c0(MotionEvent motionEvent, boolean z) {
        int i;
        a aVar;
        sl3 sl3Var = this.y0;
        gl3 gl3Var = sl3Var.A0;
        SparseIntArray sparseIntArray = gl3Var.l0;
        int i2 = gl3Var.L;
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
        sl3Var.p3 = false;
        sl3Var.o3 = true;
        this.s0 = (int) (motionEvent.getX() + sl3Var.l3);
        aVar = ((e) sl3Var).actionBar;
        aVar.setEnabled(false);
        sl3Var.A0.setEnabled(false);
        rl3 rl3Var = sl3Var.f0[1];
        rl3Var.h = i3;
        rl3Var.setVisibility(0);
        sl3Var.k3 = z;
        sl3Var.j5(false);
        sl3Var.n5(true);
        rl3[] rl3VarArr = sl3Var.f0;
        if (z) {
            rl3VarArr[1].setTranslationX(rl3VarArr[0].getMeasuredWidth());
            return true;
        }
        rl3VarArr[1].setTranslationX(-rl3VarArr[0].getMeasuredWidth());
        return true;
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ll3.dispatchDraw(android.graphics.Canvas):void");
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
        sl3 sl3Var = this.y0;
        if (view == sl3Var.L0) {
            return true;
        }
        if (psa.p0) {
            return super.drawChild(canvas, view, j);
        }
        rl3[] rl3VarArr = sl3Var.f0;
        int i = 0;
        if (view != rl3VarArr[0] && ((rl3VarArr.length <= 1 || view != rl3VarArr[1]) && view != sl3Var.L1 && view != sl3Var.A0)) {
            aVar = ((e) sl3Var).actionBar;
            if (view == aVar && sl3Var.d4 != 1.0f) {
                canvas.save();
                if (sl3Var.e4) {
                    canvas.translate((1.0f - sl3Var.d4) * pl.M(40.0f) * (-1), 0.0f);
                } else {
                    float z = x07.z(1.0f, sl3Var.d4, 0.05f, 1.0f);
                    canvas.translate((1.0f - sl3Var.d4) * (-pl.M(4.0f)), 0.0f);
                    aVar2 = ((e) sl3Var).actionBar;
                    if (aVar2.getOccupyStatusBar()) {
                        i = pl.m;
                    }
                    canvas.scale(z, z, 0.0f, (a.getCurrentActionBarHeight() / 2.0f) + i);
                }
                boolean drawChild = super.drawChild(canvas, view, j);
                canvas.restore();
                return drawChild;
            }
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        if (view != sl3Var.L1 && view != sl3Var.A0) {
            canvas.clipRect(0.0f, (-getY()) + b0() + a0(), getMeasuredWidth(), getMeasuredHeight());
        }
        float f = sl3Var.d4;
        if (f != 1.0f) {
            if (sl3Var.e4) {
                canvas.translate((1.0f - sl3Var.d4) * pl.M(40.0f) * (-1), 0.0f);
            } else {
                float z2 = x07.z(1.0f, f, 0.05f, 1.0f);
                canvas.translate((1.0f - sl3Var.d4) * (-pl.M(4.0f)), 0.0f);
                canvas.scale(z2, z2, 0.0f, (-getY()) + sl3Var.O + a0());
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
        cm cmVar = this.y0.F3;
        if (cmVar != null) {
            cmVar.a();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        cm cmVar = this.y0.F3;
        if (cmVar != null) {
            cmVar.b();
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        a aVar;
        gl3 gl3Var;
        int actionMasked = motionEvent.getActionMasked();
        sl3 sl3Var = this.y0;
        if (actionMasked == 1 || actionMasked == 3) {
            aVar = ((e) sl3Var).actionBar;
            if (aVar.B()) {
                sl3Var.a1 = true;
            }
        }
        if (Z() || (((gl3Var = sl3Var.A0) != null && gl3Var.Q) || onTouchEvent(motionEvent))) {
            return true;
        }
        return false;
    }

    @Override
    public final void onLayout(boolean r17, int r18, int r19, int r20, int r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ll3.onLayout(boolean, int, int, int, int):void");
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
        sl3 sl3Var = this.y0;
        byte b = sl3Var.a;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        if (size2 > size) {
            z = true;
        } else {
            z = false;
        }
        setMeasuredDimension(size, size2);
        r7 r7Var = sl3Var.n0;
        if (r7Var != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) r7Var.getLayoutParams();
            aVar5 = ((e) sl3Var).actionBar;
            if (aVar5.getOccupyStatusBar()) {
                i5 = pl.m;
            } else {
                i5 = 0;
            }
            layoutParams.topMargin = i5;
            layoutParams.height = a.getCurrentActionBarHeight();
        }
        aVar = ((e) sl3Var).actionBar;
        measureChildWithMargins(aVar, i, 0, i2, 0);
        int R = R();
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            if (childAt != null && childAt.getVisibility() != 8) {
                aVar2 = ((e) sl3Var).actionBar;
                if (childAt != aVar2) {
                    if (childAt instanceof db3) {
                        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, 1073741824);
                        int size3 = View.MeasureSpec.getSize(i2);
                        int M = pl.M(10.0f);
                        int M2 = pl.M(2.0f) + size3;
                        aVar4 = ((e) sl3Var).actionBar;
                        childAt.measure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(Math.max(M, M2 - aVar4.getMeasuredHeight()), 1073741824));
                    } else if (childAt instanceof rl3) {
                        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(size, 1073741824);
                        int M3 = pl.M(2.0f) + size2;
                        if (sl3Var.H3.c()) {
                            if (sl3Var.x) {
                                M3 = pl.M(50.0f) + M3;
                            }
                            if (sl3Var.L) {
                                M3 = pl.M(81.0f) + M3;
                            }
                            M3 = pl.M(48.0f) + M3;
                        }
                        int i7 = M3 + sl3Var.Q;
                        if (sl3Var.x3 == null) {
                            childAt.setTranslationY(0.0f);
                        }
                        if (sl3Var.f4) {
                            i4 = (int) (i7 * 0.05f);
                        } else {
                            i4 = 0;
                        }
                        childAt.setPadding(childAt.getPaddingLeft(), childAt.getPaddingTop(), childAt.getPaddingRight(), i4);
                        childAt.measure(makeMeasureSpec2, View.MeasureSpec.makeMeasureSpec(Math.max(pl.M(10.0f), i7 + i4), 1073741824));
                        childAt.setPivotX(childAt.getMeasuredWidth() / 2.0f);
                    } else {
                        zk3 zk3Var = sl3Var.D0;
                        if (childAt == zk3Var) {
                            zk3Var.setTranslationY(sl3Var.J0);
                            sl3Var.D0.s0.setKeyboardHeight(R);
                            int makeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(size, 1073741824);
                            int makeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(pl.M(b) + View.MeasureSpec.getSize(i2), 1073741824);
                            sl3Var.c3(true);
                            childAt.measure(makeMeasureSpec3, makeMeasureSpec4);
                            childAt.setPivotX(childAt.getMeasuredWidth() / 2.0f);
                            Rect rect = pl.Q;
                            aVar3 = ((e) sl3Var).actionBar;
                            rect.set(0, (pl.M(b) + aVar3.getMeasuredHeight()) - pl.M(2.0f), childAt.getMeasuredWidth(), childAt.getMeasuredHeight());
                        } else {
                            ak3 ak3Var = sl3Var.D1;
                            if (ak3Var != null && ak3Var.U0(childAt)) {
                                if (pl.E) {
                                    if (pl.Q1()) {
                                        childAt.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(Math.min(pl.M(320.0f), getPaddingTop() + (size2 - pl.m)), 1073741824));
                                    } else {
                                        childAt.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(getPaddingTop() + (size2 - pl.m), 1073741824));
                                    }
                                } else {
                                    childAt.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, 1073741824));
                                }
                            } else if (childAt == sl3Var.H3) {
                                int size4 = View.MeasureSpec.getSize(i2);
                                if (sl3Var.f4) {
                                    i3 = (int) (size4 * 0.05f);
                                } else {
                                    i3 = 0;
                                }
                                sl3Var.H3.setTransitionPaddingBottom(i3);
                                childAt.measure(i, View.MeasureSpec.makeMeasureSpec(Math.max(pl.M(10.0f), size4 + i3), 1073741824));
                            } else {
                                measureChildWithMargins(childAt, i, 0, i2, 0);
                            }
                        }
                    }
                }
            }
        }
        if (z != this.w0) {
            post(new kl3(this, (byte) 1));
            this.w0 = z;
        }
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ll3.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        sl3 sl3Var = this.y0;
        if (sl3Var.p3 && !sl3Var.o3) {
            onTouchEvent(null);
        }
        super.requestDisallowInterceptTouchEvent(z);
    }
}
