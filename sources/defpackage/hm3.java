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
public final class hm3 extends oya {
    public final Paint U;
    public int V;
    public int W;
    public int a0;
    public VelocityTracker b0;
    public final Rect c0;
    public boolean d0;
    public final nl2 e0;
    public final om3 f0;

    public hm3(om3 om3Var, Context context) {
        super(context, null);
        this.f0 = om3Var;
        this.U = new Paint(1);
        this.c0 = new Rect();
        this.e0 = new nl2(new gm3(this, (byte) 0));
    }

    public final boolean R() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hm3.R():boolean");
    }

    public final void S(android.graphics.Canvas r10, float r11, android.graphics.Rect r12, android.graphics.Paint r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hm3.S(android.graphics.Canvas, float, android.graphics.Rect, android.graphics.Paint):void");
    }

    public final int T() {
        a aVar;
        float f;
        om3 om3Var = this.f0;
        aVar = ((e) om3Var).actionBar;
        float height = aVar.getHeight();
        fl3 fl3Var = om3Var.H3;
        if (fl3Var != null && fl3Var.c()) {
            f = om3Var.H3.e;
        } else {
            f = 0.0f;
        }
        if (om3Var.L) {
            height = ho4.z(1.0f, om3Var.w3, (1.0f - f) * (1.0f - om3Var.z1) * bm.M(81.0f), height);
        }
        return (int) ho4.z(1.0f, f, (1.0f - om3Var.z1) * (1.0f - om3Var.w3) * bm.M(48.0f), height + om3Var.U);
    }

    public final int U() {
        float f;
        om3 om3Var = this.f0;
        float f2 = om3Var.O;
        fl3 fl3Var = om3Var.H3;
        if (fl3Var != null && fl3Var.c()) {
            f = om3Var.H3.e;
        } else {
            f = 0.0f;
        }
        return (int) ho4.z(1.0f, om3Var.z1, ho4.f(1.0f, f, 1.0f - om3Var.w3, f2), -getY());
    }

    public final boolean V(MotionEvent motionEvent, boolean z) {
        int i;
        a aVar;
        om3 om3Var = this.f0;
        bm3 bm3Var = om3Var.A0;
        SparseIntArray sparseIntArray = bm3Var.l0;
        int i2 = bm3Var.L;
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
        om3Var.p3 = false;
        om3Var.o3 = true;
        this.W = (int) (motionEvent.getX() + om3Var.l3);
        aVar = ((e) om3Var).actionBar;
        aVar.setEnabled(false);
        om3Var.A0.setEnabled(false);
        nm3 nm3Var = om3Var.f0[1];
        nm3Var.h = i3;
        nm3Var.setVisibility(0);
        om3Var.k3 = z;
        om3Var.k5(false);
        om3Var.o5(true);
        nm3[] nm3VarArr = om3Var.f0;
        if (z) {
            nm3VarArr[1].setTranslationX(nm3VarArr[0].getMeasuredWidth());
            return true;
        }
        nm3VarArr[1].setTranslationX(-nm3VarArr[0].getMeasuredWidth());
        return true;
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hm3.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (!this.e0.a(this, motionEvent) && !super.dispatchTouchEvent(motionEvent)) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        a aVar;
        a aVar2;
        om3 om3Var = this.f0;
        if (view == om3Var.L0) {
            return true;
        }
        nm3[] nm3VarArr = om3Var.f0;
        int i = 0;
        if (view != nm3VarArr[0] && ((nm3VarArr.length <= 1 || view != nm3VarArr[1]) && view != om3Var.L1 && view != om3Var.A0)) {
            aVar = ((e) om3Var).actionBar;
            if (view == aVar && om3Var.d4 != 1.0f) {
                canvas.save();
                if (om3Var.e4) {
                    canvas.translate((1.0f - om3Var.d4) * bm.M(40.0f) * (-1), 0.0f);
                } else {
                    float z = j47.z(1.0f, om3Var.d4, 0.05f, 1.0f);
                    canvas.translate((1.0f - om3Var.d4) * (-bm.M(4.0f)), 0.0f);
                    aVar2 = ((e) om3Var).actionBar;
                    if (aVar2.getOccupyStatusBar()) {
                        i = bm.m;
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
        if (view != om3Var.L1 && view != om3Var.A0) {
            canvas.clipRect(0.0f, (-getY()) + U() + T(), getMeasuredWidth(), getMeasuredHeight());
        }
        float f = om3Var.d4;
        if (f != 1.0f) {
            if (om3Var.e4) {
                canvas.translate((1.0f - om3Var.d4) * bm.M(40.0f) * (-1), 0.0f);
            } else {
                float z2 = j47.z(1.0f, f, 0.05f, 1.0f);
                canvas.translate((1.0f - om3Var.d4) * (-bm.M(4.0f)), 0.0f);
                canvas.scale(z2, z2, 0.0f, (-getY()) + om3Var.O + T());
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
        om omVar = this.f0.F3;
        if (omVar != null) {
            omVar.a();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        om omVar = this.f0.F3;
        if (omVar != null) {
            omVar.b();
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        a aVar;
        bm3 bm3Var;
        int actionMasked = motionEvent.getActionMasked();
        om3 om3Var = this.f0;
        if (actionMasked == 1 || actionMasked == 3) {
            aVar = ((e) om3Var).actionBar;
            if (aVar.C()) {
                om3Var.a1 = true;
            }
        }
        if (R() || (((bm3Var = om3Var.A0) != null && bm3Var.Q) || onTouchEvent(motionEvent))) {
            return true;
        }
        return false;
    }

    @Override
    public final void onLayout(boolean r17, int r18, int r19, int r20, int r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hm3.onLayout(boolean, int, int, int, int):void");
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
        om3 om3Var = this.f0;
        byte b = om3Var.a;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        if (size2 > size) {
            z = true;
        } else {
            z = false;
        }
        setMeasuredDimension(size, size2);
        t7 t7Var = om3Var.n0;
        if (t7Var != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) t7Var.getLayoutParams();
            aVar5 = ((e) om3Var).actionBar;
            if (aVar5.getOccupyStatusBar()) {
                i5 = bm.m;
            } else {
                i5 = 0;
            }
            layoutParams.topMargin = i5;
            layoutParams.height = a.getCurrentActionBarHeight();
        }
        aVar = ((e) om3Var).actionBar;
        measureChildWithMargins(aVar, i, 0, i2, 0);
        int J = J();
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            if (childAt != null && childAt.getVisibility() != 8) {
                aVar2 = ((e) om3Var).actionBar;
                if (childAt != aVar2) {
                    if (childAt instanceof tb3) {
                        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, 1073741824);
                        int size3 = View.MeasureSpec.getSize(i2);
                        int M = bm.M(10.0f);
                        int M2 = bm.M(2.0f) + size3;
                        aVar4 = ((e) om3Var).actionBar;
                        childAt.measure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(Math.max(M, M2 - aVar4.getMeasuredHeight()), 1073741824));
                    } else if (childAt instanceof nm3) {
                        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(size, 1073741824);
                        int M3 = bm.M(2.0f) + size2;
                        if (om3Var.H3.c()) {
                            if (om3Var.x) {
                                M3 = bm.M(50.0f) + M3;
                            }
                            if (om3Var.L) {
                                M3 = bm.M(81.0f) + M3;
                            }
                            M3 = bm.M(48.0f) + M3;
                        }
                        int i7 = M3 + om3Var.Q;
                        if (om3Var.x3 == null) {
                            childAt.setTranslationY(0.0f);
                        }
                        if (om3Var.f4) {
                            i4 = (int) (i7 * 0.05f);
                        } else {
                            i4 = 0;
                        }
                        childAt.setPadding(childAt.getPaddingLeft(), childAt.getPaddingTop(), childAt.getPaddingRight(), i4);
                        childAt.measure(makeMeasureSpec2, View.MeasureSpec.makeMeasureSpec(Math.max(bm.M(10.0f), i7 + i4), 1073741824));
                        childAt.setPivotX(childAt.getMeasuredWidth() / 2.0f);
                    } else {
                        ul3 ul3Var = om3Var.D0;
                        if (childAt == ul3Var) {
                            ul3Var.setTranslationY(om3Var.J0);
                            om3Var.D0.s0.setKeyboardHeight(J);
                            int makeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(size, 1073741824);
                            int makeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(bm.M(b) + View.MeasureSpec.getSize(i2), 1073741824);
                            om3Var.c3(true);
                            childAt.measure(makeMeasureSpec3, makeMeasureSpec4);
                            childAt.setPivotX(childAt.getMeasuredWidth() / 2.0f);
                            Rect rect = bm.Q;
                            aVar3 = ((e) om3Var).actionBar;
                            rect.set(0, (bm.M(b) + aVar3.getMeasuredHeight()) - bm.M(2.0f), childAt.getMeasuredWidth(), childAt.getMeasuredHeight());
                        } else {
                            vk3 vk3Var = om3Var.D1;
                            if (vk3Var != null && vk3Var.V0(childAt)) {
                                if (bm.E) {
                                    if (bm.S1()) {
                                        childAt.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(Math.min(bm.M(320.0f), getPaddingTop() + (size2 - bm.m)), 1073741824));
                                    } else {
                                        childAt.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(getPaddingTop() + (size2 - bm.m), 1073741824));
                                    }
                                } else {
                                    childAt.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, 1073741824));
                                }
                            } else if (childAt == om3Var.H3) {
                                int size4 = View.MeasureSpec.getSize(i2);
                                if (om3Var.f4) {
                                    i3 = (int) (size4 * 0.05f);
                                } else {
                                    i3 = 0;
                                }
                                om3Var.H3.setTransitionPaddingBottom(i3);
                                childAt.measure(i, View.MeasureSpec.makeMeasureSpec(Math.max(bm.M(10.0f), size4 + i3), 1073741824));
                            } else {
                                measureChildWithMargins(childAt, i, 0, i2, 0);
                            }
                        }
                    }
                }
            }
        }
        if (z != this.d0) {
            post(new fm3(this, (byte) 1));
            this.d0 = z;
        }
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hm3.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        om3 om3Var = this.f0;
        if (om3Var.p3 && !om3Var.o3) {
            onTouchEvent(null);
        }
        super.requestDisallowInterceptTouchEvent(z);
    }
}
