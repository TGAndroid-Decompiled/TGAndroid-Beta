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
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class cl3 extends cqa {
    public final Paint a0;
    public int b0;
    public int c0;
    public int d0;
    public VelocityTracker e0;
    public final Rect f0;
    public boolean g0;
    public final kj2 h0;
    public final jl3 i0;

    public cl3(jl3 jl3Var, Context context) {
        super(context, null);
        this.i0 = jl3Var;
        this.a0 = new Paint(1);
        this.f0 = new Rect();
        this.h0 = new kj2(new tm6(this, (byte) 28));
    }

    public final boolean R() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cl3.R():boolean");
    }

    public final void S(android.graphics.Canvas r10, float r11, android.graphics.Rect r12, android.graphics.Paint r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cl3.S(android.graphics.Canvas, float, android.graphics.Rect, android.graphics.Paint):void");
    }

    public final int T() {
        a aVar;
        float f;
        jl3 jl3Var = this.i0;
        aVar = ((e) jl3Var).actionBar;
        float height = aVar.getHeight();
        ek3 ek3Var = jl3Var.K3;
        if (ek3Var != null && ek3Var.c()) {
            f = jl3Var.K3.e;
        } else {
            f = 0.0f;
        }
        if (jl3Var.O) {
            height = of4.A(1.0f, jl3Var.z3, (1.0f - f) * (1.0f - jl3Var.C1) * pm.M(81.0f), height);
        }
        return (int) of4.A(1.0f, f, (1.0f - jl3Var.C1) * (1.0f - jl3Var.z3) * pm.M(48.0f), height + jl3Var.X);
    }

    public final int U() {
        float f;
        jl3 jl3Var = this.i0;
        float f2 = jl3Var.R;
        ek3 ek3Var = jl3Var.K3;
        if (ek3Var != null && ek3Var.c()) {
            f = jl3Var.K3.e;
        } else {
            f = 0.0f;
        }
        return (int) of4.A(1.0f, jl3Var.C1, of4.g(1.0f, f, 1.0f - jl3Var.z3, f2), -getY());
    }

    public final boolean V(MotionEvent motionEvent, boolean z) {
        int i;
        a aVar;
        jl3 jl3Var = this.i0;
        yk3 yk3Var = jl3Var.D0;
        SparseIntArray sparseIntArray = yk3Var.o0;
        int i2 = yk3Var.O;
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
        jl3Var.s3 = false;
        jl3Var.r3 = true;
        this.c0 = (int) (motionEvent.getX() + jl3Var.o3);
        aVar = ((e) jl3Var).actionBar;
        aVar.setEnabled(false);
        jl3Var.D0.setEnabled(false);
        il3 il3Var = jl3Var.i0[1];
        il3Var.h = i3;
        il3Var.setVisibility(0);
        jl3Var.n3 = z;
        jl3Var.s5(false);
        jl3Var.x5(true);
        il3[] il3VarArr = jl3Var.i0;
        if (z) {
            il3VarArr[1].setTranslationX(il3VarArr[0].getMeasuredWidth());
            return true;
        }
        il3VarArr[1].setTranslationX(-il3VarArr[0].getMeasuredWidth());
        return true;
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cl3.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (!this.h0.a(this, motionEvent) && !super.dispatchTouchEvent(motionEvent)) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        a aVar;
        a aVar2;
        jl3 jl3Var = this.i0;
        if (view == jl3Var.O0) {
            return true;
        }
        il3[] il3VarArr = jl3Var.i0;
        int i = 0;
        if (view != il3VarArr[0] && ((il3VarArr.length <= 1 || view != il3VarArr[1]) && view != jl3Var.O1 && view != jl3Var.D0)) {
            aVar = ((e) jl3Var).actionBar;
            if (view == aVar && jl3Var.g4 != 1.0f) {
                canvas.save();
                if (jl3Var.h4) {
                    canvas.translate((1.0f - jl3Var.g4) * pm.M(40.0f) * (-1), 0.0f);
                } else {
                    float u = dd8.u(1.0f, jl3Var.g4, 0.05f, 1.0f);
                    canvas.translate((1.0f - jl3Var.g4) * (-pm.M(4.0f)), 0.0f);
                    aVar2 = ((e) jl3Var).actionBar;
                    if (aVar2.getOccupyStatusBar()) {
                        i = pm.m;
                    }
                    canvas.scale(u, u, 0.0f, (a.getCurrentActionBarHeight() / 2.0f) + i);
                }
                boolean drawChild = super.drawChild(canvas, view, j);
                canvas.restore();
                return drawChild;
            }
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        if (view != jl3Var.O1 && view != jl3Var.D0) {
            canvas.clipRect(0.0f, (-getY()) + U() + T(), getMeasuredWidth(), getMeasuredHeight());
        }
        float f = jl3Var.g4;
        if (f != 1.0f) {
            if (jl3Var.h4) {
                canvas.translate((1.0f - jl3Var.g4) * pm.M(40.0f) * (-1), 0.0f);
            } else {
                float u2 = dd8.u(1.0f, f, 0.05f, 1.0f);
                canvas.translate((1.0f - jl3Var.g4) * (-pm.M(4.0f)), 0.0f);
                canvas.scale(u2, u2, 0.0f, (-getY()) + jl3Var.R + T());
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
        cn cnVar = this.i0.I3;
        if (cnVar != null) {
            cnVar.a();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        cn cnVar = this.i0.I3;
        if (cnVar != null) {
            cnVar.b();
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        a aVar;
        yk3 yk3Var;
        int actionMasked = motionEvent.getActionMasked();
        jl3 jl3Var = this.i0;
        if (actionMasked == 1 || actionMasked == 3) {
            aVar = ((e) jl3Var).actionBar;
            if (aVar.D()) {
                jl3Var.d1 = true;
            }
        }
        if (R() || (((yk3Var = jl3Var.D0) != null && yk3Var.T) || onTouchEvent(motionEvent))) {
            return true;
        }
        return false;
    }

    @Override
    public final void onLayout(boolean r17, int r18, int r19, int r20, int r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cl3.onLayout(boolean, int, int, int, int):void");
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
        jl3 jl3Var = this.i0;
        byte b = jl3Var.a;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        if (size2 > size) {
            z = true;
        } else {
            z = false;
        }
        setMeasuredDimension(size, size2);
        t7 t7Var = jl3Var.q0;
        if (t7Var != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) t7Var.getLayoutParams();
            aVar5 = ((e) jl3Var).actionBar;
            if (aVar5.getOccupyStatusBar()) {
                i5 = pm.m;
            } else {
                i5 = 0;
            }
            layoutParams.topMargin = i5;
            layoutParams.height = a.getCurrentActionBarHeight();
        }
        aVar = ((e) jl3Var).actionBar;
        measureChildWithMargins(aVar, i, 0, i2, 0);
        int J = J();
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            if (childAt != null && childAt.getVisibility() != 8) {
                aVar2 = ((e) jl3Var).actionBar;
                if (childAt != aVar2) {
                    if (childAt instanceof q93) {
                        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, 1073741824);
                        int size3 = View.MeasureSpec.getSize(i2);
                        int M = pm.M(10.0f);
                        int M2 = pm.M(2.0f) + size3;
                        aVar4 = ((e) jl3Var).actionBar;
                        childAt.measure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(Math.max(M, M2 - aVar4.getMeasuredHeight()), 1073741824));
                    } else if (childAt instanceof il3) {
                        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(size, 1073741824);
                        int M3 = pm.M(2.0f) + size2;
                        if (jl3Var.K3.c()) {
                            if (jl3Var.x) {
                                M3 = pm.M(50.0f) + M3;
                            }
                            if (jl3Var.O) {
                                M3 = pm.M(81.0f) + M3;
                            }
                            M3 = pm.M(48.0f) + M3;
                        }
                        int i7 = M3 + jl3Var.T;
                        if (jl3Var.A3 == null) {
                            childAt.setTranslationY(0.0f);
                        }
                        if (jl3Var.i4) {
                            i4 = (int) (i7 * 0.05f);
                        } else {
                            i4 = 0;
                        }
                        childAt.setPadding(childAt.getPaddingLeft(), childAt.getPaddingTop(), childAt.getPaddingRight(), i4);
                        childAt.measure(makeMeasureSpec2, View.MeasureSpec.makeMeasureSpec(Math.max(pm.M(10.0f), i7 + i4), 1073741824));
                        childAt.setPivotX(childAt.getMeasuredWidth() / 2.0f);
                    } else {
                        sk3 sk3Var = jl3Var.G0;
                        if (childAt == sk3Var) {
                            sk3Var.setTranslationY(jl3Var.M0);
                            jl3Var.G0.v0.setKeyboardHeight(J);
                            int makeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(size, 1073741824);
                            int makeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(pm.M(b) + View.MeasureSpec.getSize(i2), 1073741824);
                            jl3Var.j3(true);
                            childAt.measure(makeMeasureSpec3, makeMeasureSpec4);
                            childAt.setPivotX(childAt.getMeasuredWidth() / 2.0f);
                            Rect rect = pm.Q;
                            aVar3 = ((e) jl3Var).actionBar;
                            rect.set(0, (pm.M(b) + aVar3.getMeasuredHeight()) - pm.M(2.0f), childAt.getMeasuredWidth(), childAt.getMeasuredHeight());
                        } else {
                            uj3 uj3Var = jl3Var.G1;
                            if (uj3Var != null && uj3Var.b1(childAt)) {
                                if (pm.E) {
                                    if (pm.S1()) {
                                        childAt.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(Math.min(pm.M(320.0f), getPaddingTop() + (size2 - pm.m)), 1073741824));
                                    } else {
                                        childAt.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(getPaddingTop() + (size2 - pm.m), 1073741824));
                                    }
                                } else {
                                    childAt.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, 1073741824));
                                }
                            } else if (childAt == jl3Var.K3) {
                                int size4 = View.MeasureSpec.getSize(i2);
                                if (jl3Var.i4) {
                                    i3 = (int) (size4 * 0.05f);
                                } else {
                                    i3 = 0;
                                }
                                jl3Var.K3.setTransitionPaddingBottom(i3);
                                childAt.measure(i, View.MeasureSpec.makeMeasureSpec(Math.max(pm.M(10.0f), size4 + i3), 1073741824));
                            } else {
                                measureChildWithMargins(childAt, i, 0, i2, 0);
                            }
                        }
                    }
                }
            }
        }
        if (z != this.g0) {
            post(new bl3(this, (byte) 1));
            this.g0 = z;
        }
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cl3.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        jl3 jl3Var = this.i0;
        if (jl3Var.s3 && !jl3Var.r3) {
            onTouchEvent(null);
        }
        super.requestDisallowInterceptTouchEvent(z);
    }
}
