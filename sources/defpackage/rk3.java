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
public final class rk3 extends sra {
    public final Paint m0;
    public int n0;
    public int o0;
    public int p0;
    public VelocityTracker q0;
    public final Rect r0;
    public boolean s0;
    public final fk2 t0;
    public final yk3 u0;

    public rk3(yk3 yk3Var, Context context) {
        super(context, null);
        this.u0 = yk3Var;
        this.m0 = new Paint(1);
        this.r0 = new Rect();
        this.t0 = new fk2(new l25(this));
    }

    @Override
    public final void H(android.graphics.Canvas r9, float r10, android.graphics.Rect r11, android.graphics.Paint r12, boolean r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rk3.H(android.graphics.Canvas, float, android.graphics.Rect, android.graphics.Paint, boolean):void");
    }

    @Override
    public final void J(Canvas canvas, ArrayList arrayList) {
        fk3 fk3Var;
        qb9 m;
        yk3 yk3Var = this.u0;
        if (yk3Var.s3 && (fk3Var = yk3Var.D0) != null && fk3Var.getVisibility() == 0) {
            fk3 fk3Var2 = yk3Var.D0;
            View[] viewArr = fk3Var2.e;
            for (int i = 0; i < viewArr.length; i++) {
                View view = viewArr[i];
                if (view != null && view.getVisibility() == 0 && (m = unc.m(viewArr[i])) != null) {
                    for (int i2 = 0; i2 < m.getChildCount(); i2++) {
                        View childAt = m.getChildAt(i2);
                        if (childAt.getY() < gl.M(100.0f) + gl.M(203.0f)) {
                            int save = canvas.save();
                            canvas.translate(viewArr[i].getX(), childAt.getY() + m.getY() + viewArr[i].getY() + fk3Var2.getY());
                            childAt.draw(canvas);
                            canvas.restoreToCount(save);
                        }
                    }
                }
            }
        }
    }

    @Override
    public final void K() {
        j15 j15Var;
        super.K();
        j15Var = ((e) this.u0).glassEngine;
        j15Var.g();
    }

    @Override
    public final boolean N() {
        return true;
    }

    public final boolean X() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rk3.X():boolean");
    }

    public final int Y() {
        a aVar;
        float f;
        yk3 yk3Var = this.u0;
        aVar = ((e) yk3Var).actionBar;
        float height = aVar.getHeight();
        qj3 qj3Var = yk3Var.H3;
        if (qj3Var != null && qj3Var.c()) {
            f = yk3Var.H3.e;
        } else {
            f = 0.0f;
        }
        if (yk3Var.L) {
            height = nf4.A(1.0f, yk3Var.w3, (1.0f - f) * (1.0f - yk3Var.z1) * gl.M(81.0f), height);
        }
        return (int) nf4.A(1.0f, f, (1.0f - yk3Var.z1) * (1.0f - yk3Var.w3) * gl.M(48.0f), height + yk3Var.U);
    }

    public final int Z() {
        float f;
        yk3 yk3Var = this.u0;
        float f2 = yk3Var.O;
        qj3 qj3Var = yk3Var.H3;
        if (qj3Var != null && qj3Var.c()) {
            f = yk3Var.H3.e;
        } else {
            f = 0.0f;
        }
        return (int) nf4.A(1.0f, yk3Var.z1, nf4.z(1.0f, f, 1.0f - yk3Var.w3, f2), -getY());
    }

    public final boolean a0(MotionEvent motionEvent, boolean z) {
        int i;
        a aVar;
        yk3 yk3Var = this.u0;
        mk3 mk3Var = yk3Var.A0;
        SparseIntArray sparseIntArray = mk3Var.l0;
        int i2 = mk3Var.L;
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
        yk3Var.p3 = false;
        yk3Var.o3 = true;
        this.o0 = (int) (motionEvent.getX() + yk3Var.l3);
        aVar = ((e) yk3Var).actionBar;
        aVar.setEnabled(false);
        yk3Var.A0.setEnabled(false);
        xk3 xk3Var = yk3Var.f0[1];
        xk3Var.h = i3;
        xk3Var.setVisibility(0);
        yk3Var.k3 = z;
        yk3Var.i5(false);
        yk3Var.m5(true);
        xk3[] xk3VarArr = yk3Var.f0;
        if (z) {
            xk3VarArr[1].setTranslationX(xk3VarArr[0].getMeasuredWidth());
            return true;
        }
        xk3VarArr[1].setTranslationX(-xk3VarArr[0].getMeasuredWidth());
        return true;
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rk3.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (!this.t0.a(this, motionEvent) && !super.dispatchTouchEvent(motionEvent)) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        a aVar;
        a aVar2;
        yk3 yk3Var = this.u0;
        if (view == yk3Var.L0) {
            return true;
        }
        if (sra.l0) {
            return super.drawChild(canvas, view, j);
        }
        xk3[] xk3VarArr = yk3Var.f0;
        int i = 0;
        if (view != xk3VarArr[0] && ((xk3VarArr.length <= 1 || view != xk3VarArr[1]) && view != yk3Var.L1 && view != yk3Var.A0)) {
            aVar = ((e) yk3Var).actionBar;
            if (view == aVar && yk3Var.d4 != 1.0f) {
                canvas.save();
                if (yk3Var.e4) {
                    canvas.translate((1.0f - yk3Var.d4) * gl.M(40.0f) * (-1), 0.0f);
                } else {
                    float B = rw6.B(1.0f, yk3Var.d4, 0.05f, 1.0f);
                    canvas.translate((1.0f - yk3Var.d4) * (-gl.M(4.0f)), 0.0f);
                    aVar2 = ((e) yk3Var).actionBar;
                    if (aVar2.getOccupyStatusBar()) {
                        i = gl.m;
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
        if (view != yk3Var.L1 && view != yk3Var.A0) {
            canvas.clipRect(0.0f, (-getY()) + Z() + Y(), getMeasuredWidth(), getMeasuredHeight());
        }
        float f = yk3Var.d4;
        if (f != 1.0f) {
            if (yk3Var.e4) {
                canvas.translate((1.0f - yk3Var.d4) * gl.M(40.0f) * (-1), 0.0f);
            } else {
                float B2 = rw6.B(1.0f, f, 0.05f, 1.0f);
                canvas.translate((1.0f - yk3Var.d4) * (-gl.M(4.0f)), 0.0f);
                canvas.scale(B2, B2, 0.0f, (-getY()) + yk3Var.O + Y());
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
        tl tlVar = this.u0.F3;
        if (tlVar != null) {
            tlVar.a();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        tl tlVar = this.u0.F3;
        if (tlVar != null) {
            tlVar.b();
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        a aVar;
        mk3 mk3Var;
        int actionMasked = motionEvent.getActionMasked();
        yk3 yk3Var = this.u0;
        if (actionMasked == 1 || actionMasked == 3) {
            aVar = ((e) yk3Var).actionBar;
            if (aVar.C()) {
                yk3Var.a1 = true;
            }
        }
        if (X() || (((mk3Var = yk3Var.A0) != null && mk3Var.Q) || onTouchEvent(motionEvent))) {
            return true;
        }
        return false;
    }

    @Override
    public final void onLayout(boolean r17, int r18, int r19, int r20, int r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rk3.onLayout(boolean, int, int, int, int):void");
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
        yk3 yk3Var = this.u0;
        byte b = yk3Var.a;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        if (size2 > size) {
            z = true;
        } else {
            z = false;
        }
        setMeasuredDimension(size, size2);
        r7 r7Var = yk3Var.n0;
        if (r7Var != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) r7Var.getLayoutParams();
            aVar5 = ((e) yk3Var).actionBar;
            if (aVar5.getOccupyStatusBar()) {
                i5 = gl.m;
            } else {
                i5 = 0;
            }
            layoutParams.topMargin = i5;
            layoutParams.height = a.getCurrentActionBarHeight();
        }
        aVar = ((e) yk3Var).actionBar;
        measureChildWithMargins(aVar, i, 0, i2, 0);
        int Q = Q();
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            if (childAt != null && childAt.getVisibility() != 8) {
                aVar2 = ((e) yk3Var).actionBar;
                if (childAt != aVar2) {
                    if (childAt instanceof ja3) {
                        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, 1073741824);
                        int size3 = View.MeasureSpec.getSize(i2);
                        int M = gl.M(10.0f);
                        int M2 = gl.M(2.0f) + size3;
                        aVar4 = ((e) yk3Var).actionBar;
                        childAt.measure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(Math.max(M, M2 - aVar4.getMeasuredHeight()), 1073741824));
                    } else if (childAt instanceof xk3) {
                        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(size, 1073741824);
                        int M3 = gl.M(2.0f) + size2;
                        if (yk3Var.H3.c()) {
                            if (yk3Var.x) {
                                M3 = gl.M(50.0f) + M3;
                            }
                            if (yk3Var.L) {
                                M3 = gl.M(81.0f) + M3;
                            }
                            M3 = gl.M(48.0f) + M3;
                        }
                        int i7 = M3 + yk3Var.Q;
                        if (yk3Var.x3 == null) {
                            childAt.setTranslationY(0.0f);
                        }
                        if (yk3Var.f4) {
                            i4 = (int) (i7 * 0.05f);
                        } else {
                            i4 = 0;
                        }
                        childAt.setPadding(childAt.getPaddingLeft(), childAt.getPaddingTop(), childAt.getPaddingRight(), i4);
                        childAt.measure(makeMeasureSpec2, View.MeasureSpec.makeMeasureSpec(Math.max(gl.M(10.0f), i7 + i4), 1073741824));
                        childAt.setPivotX(childAt.getMeasuredWidth() / 2.0f);
                    } else {
                        fk3 fk3Var = yk3Var.D0;
                        if (childAt == fk3Var) {
                            fk3Var.setTranslationY(yk3Var.J0);
                            yk3Var.D0.s0.setKeyboardHeight(Q);
                            int makeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(size, 1073741824);
                            int makeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(gl.M(b) + View.MeasureSpec.getSize(i2), 1073741824);
                            yk3Var.b3(true);
                            childAt.measure(makeMeasureSpec3, makeMeasureSpec4);
                            childAt.setPivotX(childAt.getMeasuredWidth() / 2.0f);
                            Rect rect = gl.Q;
                            aVar3 = ((e) yk3Var).actionBar;
                            rect.set(0, (gl.M(b) + aVar3.getMeasuredHeight()) - gl.M(2.0f), childAt.getMeasuredWidth(), childAt.getMeasuredHeight());
                        } else {
                            gj3 gj3Var = yk3Var.D1;
                            if (gj3Var != null && gj3Var.V0(childAt)) {
                                if (gl.E) {
                                    if (gl.P1()) {
                                        childAt.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(Math.min(gl.M(320.0f), getPaddingTop() + (size2 - gl.m)), 1073741824));
                                    } else {
                                        childAt.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(getPaddingTop() + (size2 - gl.m), 1073741824));
                                    }
                                } else {
                                    childAt.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, 1073741824));
                                }
                            } else if (childAt == yk3Var.H3) {
                                int size4 = View.MeasureSpec.getSize(i2);
                                if (yk3Var.f4) {
                                    i3 = (int) (size4 * 0.05f);
                                } else {
                                    i3 = 0;
                                }
                                yk3Var.H3.setTransitionPaddingBottom(i3);
                                childAt.measure(i, View.MeasureSpec.makeMeasureSpec(Math.max(gl.M(10.0f), size4 + i3), 1073741824));
                            } else {
                                measureChildWithMargins(childAt, i, 0, i2, 0);
                            }
                        }
                    }
                }
            }
        }
        if (z != this.s0) {
            post(new qk3(this, (byte) 1));
            this.s0 = z;
        }
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rk3.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        yk3 yk3Var = this.u0;
        if (yk3Var.p3 && !yk3Var.o3) {
            onTouchEvent(null);
        }
        super.requestDisallowInterceptTouchEvent(z);
    }
}
