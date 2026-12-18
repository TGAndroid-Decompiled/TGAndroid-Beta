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
public final class uo3 extends l4b {
    public final Paint a0;
    public int b0;
    public int c0;
    public int d0;
    public VelocityTracker e0;
    public final Rect f0;
    public boolean g0;
    public final qm2 h0;
    public final bp3 i0;

    public uo3(bp3 bp3Var, Context context) {
        super(context, null);
        this.i0 = bp3Var;
        this.a0 = new Paint(1);
        this.f0 = new Rect();
        this.h0 = new qm2(new uu6(this));
    }

    public final boolean R() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uo3.R():boolean");
    }

    public final void S(android.graphics.Canvas r10, float r11, android.graphics.Rect r12, android.graphics.Paint r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uo3.S(android.graphics.Canvas, float, android.graphics.Rect, android.graphics.Paint):void");
    }

    public final int T() {
        a aVar;
        float f;
        bp3 bp3Var = this.i0;
        aVar = ((e) bp3Var).actionBar;
        float height = aVar.getHeight();
        tn3 tn3Var = bp3Var.K3;
        if (tn3Var != null && tn3Var.c()) {
            f = bp3Var.K3.e;
        } else {
            f = 0.0f;
        }
        if (bp3Var.O) {
            height = nk4.z(1.0f, bp3Var.z3, (1.0f - f) * (1.0f - bp3Var.C1) * cm.M(81.0f), height);
        }
        return (int) nk4.z(1.0f, f, (1.0f - bp3Var.C1) * (1.0f - bp3Var.z3) * cm.M(48.0f), height + bp3Var.X);
    }

    public final int U() {
        float f;
        bp3 bp3Var = this.i0;
        float f2 = bp3Var.R;
        tn3 tn3Var = bp3Var.K3;
        if (tn3Var != null && tn3Var.c()) {
            f = bp3Var.K3.e;
        } else {
            f = 0.0f;
        }
        return (int) nk4.z(1.0f, bp3Var.C1, nk4.h(1.0f, f, 1.0f - bp3Var.z3, f2), -getY());
    }

    public final boolean V(MotionEvent motionEvent, boolean z) {
        int i;
        a aVar;
        bp3 bp3Var = this.i0;
        po3 po3Var = bp3Var.D0;
        SparseIntArray sparseIntArray = po3Var.o0;
        int i2 = po3Var.O;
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
        bp3Var.s3 = false;
        bp3Var.r3 = true;
        this.c0 = (int) (motionEvent.getX() + bp3Var.o3);
        aVar = ((e) bp3Var).actionBar;
        aVar.setEnabled(false);
        bp3Var.D0.setEnabled(false);
        ap3 ap3Var = bp3Var.i0[1];
        ap3Var.h = i3;
        ap3Var.setVisibility(0);
        bp3Var.n3 = z;
        bp3Var.r5(false);
        bp3Var.w5(true);
        ap3[] ap3VarArr = bp3Var.i0;
        if (z) {
            ap3VarArr[1].setTranslationX(ap3VarArr[0].getMeasuredWidth());
            return true;
        }
        ap3VarArr[1].setTranslationX(-ap3VarArr[0].getMeasuredWidth());
        return true;
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uo3.dispatchDraw(android.graphics.Canvas):void");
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
        bp3 bp3Var = this.i0;
        if (view == bp3Var.O0) {
            return true;
        }
        ap3[] ap3VarArr = bp3Var.i0;
        int i = 0;
        if (view != ap3VarArr[0] && ((ap3VarArr.length <= 1 || view != ap3VarArr[1]) && view != bp3Var.O1 && view != bp3Var.D0)) {
            aVar = ((e) bp3Var).actionBar;
            if (view == aVar && bp3Var.g4 != 1.0f) {
                canvas.save();
                if (bp3Var.h4) {
                    canvas.translate((1.0f - bp3Var.g4) * cm.M(40.0f) * (-1), 0.0f);
                } else {
                    float e = le9.e(1.0f, bp3Var.g4, 0.05f, 1.0f);
                    canvas.translate((1.0f - bp3Var.g4) * (-cm.M(4.0f)), 0.0f);
                    aVar2 = ((e) bp3Var).actionBar;
                    if (aVar2.getOccupyStatusBar()) {
                        i = cm.m;
                    }
                    canvas.scale(e, e, 0.0f, (a.getCurrentActionBarHeight() / 2.0f) + i);
                }
                boolean drawChild = super.drawChild(canvas, view, j);
                canvas.restore();
                return drawChild;
            }
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        if (view != bp3Var.O1 && view != bp3Var.D0) {
            canvas.clipRect(0.0f, (-getY()) + U() + T(), getMeasuredWidth(), getMeasuredHeight());
        }
        float f = bp3Var.g4;
        if (f != 1.0f) {
            if (bp3Var.h4) {
                canvas.translate((1.0f - bp3Var.g4) * cm.M(40.0f) * (-1), 0.0f);
            } else {
                float e2 = le9.e(1.0f, f, 0.05f, 1.0f);
                canvas.translate((1.0f - bp3Var.g4) * (-cm.M(4.0f)), 0.0f);
                canvas.scale(e2, e2, 0.0f, (-getY()) + bp3Var.R + T());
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
        pm pmVar = this.i0.I3;
        if (pmVar != null) {
            pmVar.a();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        pm pmVar = this.i0.I3;
        if (pmVar != null) {
            pmVar.b();
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        a aVar;
        po3 po3Var;
        int actionMasked = motionEvent.getActionMasked();
        bp3 bp3Var = this.i0;
        if (actionMasked == 1 || actionMasked == 3) {
            aVar = ((e) bp3Var).actionBar;
            if (aVar.B()) {
                bp3Var.d1 = true;
            }
        }
        if (R() || (((po3Var = bp3Var.D0) != null && po3Var.T) || onTouchEvent(motionEvent))) {
            return true;
        }
        return false;
    }

    @Override
    public final void onLayout(boolean r17, int r18, int r19, int r20, int r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uo3.onLayout(boolean, int, int, int, int):void");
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
        bp3 bp3Var = this.i0;
        byte b = bp3Var.a;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        if (size2 > size) {
            z = true;
        } else {
            z = false;
        }
        setMeasuredDimension(size, size2);
        t7 t7Var = bp3Var.q0;
        if (t7Var != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) t7Var.getLayoutParams();
            aVar5 = ((e) bp3Var).actionBar;
            if (aVar5.getOccupyStatusBar()) {
                i5 = cm.m;
            } else {
                i5 = 0;
            }
            layoutParams.topMargin = i5;
            layoutParams.height = a.getCurrentActionBarHeight();
        }
        aVar = ((e) bp3Var).actionBar;
        measureChildWithMargins(aVar, i, 0, i2, 0);
        int J = J();
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            if (childAt != null && childAt.getVisibility() != 8) {
                aVar2 = ((e) bp3Var).actionBar;
                if (childAt != aVar2) {
                    if (childAt instanceof ed3) {
                        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, 1073741824);
                        int size3 = View.MeasureSpec.getSize(i2);
                        int M = cm.M(10.0f);
                        int M2 = cm.M(2.0f) + size3;
                        aVar4 = ((e) bp3Var).actionBar;
                        childAt.measure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(Math.max(M, M2 - aVar4.getMeasuredHeight()), 1073741824));
                    } else if (childAt instanceof ap3) {
                        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(size, 1073741824);
                        int M3 = cm.M(2.0f) + size2;
                        if (bp3Var.K3.c()) {
                            if (bp3Var.x) {
                                M3 = cm.M(50.0f) + M3;
                            }
                            if (bp3Var.O) {
                                M3 = cm.M(81.0f) + M3;
                            }
                            M3 = cm.M(48.0f) + M3;
                        }
                        int i7 = M3 + bp3Var.T;
                        if (bp3Var.A3 == null) {
                            childAt.setTranslationY(0.0f);
                        }
                        if (bp3Var.i4) {
                            i4 = (int) (i7 * 0.05f);
                        } else {
                            i4 = 0;
                        }
                        childAt.setPadding(childAt.getPaddingLeft(), childAt.getPaddingTop(), childAt.getPaddingRight(), i4);
                        childAt.measure(makeMeasureSpec2, View.MeasureSpec.makeMeasureSpec(Math.max(cm.M(10.0f), i7 + i4), 1073741824));
                        childAt.setPivotX(childAt.getMeasuredWidth() / 2.0f);
                    } else {
                        io3 io3Var = bp3Var.G0;
                        if (childAt == io3Var) {
                            io3Var.setTranslationY(bp3Var.M0);
                            bp3Var.G0.v0.setKeyboardHeight(J);
                            int makeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(size, 1073741824);
                            int makeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(cm.M(b) + View.MeasureSpec.getSize(i2), 1073741824);
                            bp3Var.j3(true);
                            childAt.measure(makeMeasureSpec3, makeMeasureSpec4);
                            childAt.setPivotX(childAt.getMeasuredWidth() / 2.0f);
                            Rect rect = cm.Q;
                            aVar3 = ((e) bp3Var).actionBar;
                            rect.set(0, (cm.M(b) + aVar3.getMeasuredHeight()) - cm.M(2.0f), childAt.getMeasuredWidth(), childAt.getMeasuredHeight());
                        } else {
                            jn3 jn3Var = bp3Var.G1;
                            if (jn3Var != null && jn3Var.X0(childAt)) {
                                if (cm.E) {
                                    if (cm.R1()) {
                                        childAt.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(Math.min(cm.M(320.0f), getPaddingTop() + (size2 - cm.m)), 1073741824));
                                    } else {
                                        childAt.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(getPaddingTop() + (size2 - cm.m), 1073741824));
                                    }
                                } else {
                                    childAt.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, 1073741824));
                                }
                            } else if (childAt == bp3Var.K3) {
                                int size4 = View.MeasureSpec.getSize(i2);
                                if (bp3Var.i4) {
                                    i3 = (int) (size4 * 0.05f);
                                } else {
                                    i3 = 0;
                                }
                                bp3Var.K3.setTransitionPaddingBottom(i3);
                                childAt.measure(i, View.MeasureSpec.makeMeasureSpec(Math.max(cm.M(10.0f), size4 + i3), 1073741824));
                            } else {
                                measureChildWithMargins(childAt, i, 0, i2, 0);
                            }
                        }
                    }
                }
            }
        }
        if (z != this.g0) {
            post(new to3(this, (byte) 1));
            this.g0 = z;
        }
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uo3.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        bp3 bp3Var = this.i0;
        if (bp3Var.s3 && !bp3Var.r3) {
            onTouchEvent(null);
        }
        super.requestDisallowInterceptTouchEvent(z);
    }
}
