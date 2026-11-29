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
public final class uk3 extends rpa {
    public final Paint m0;
    public int n0;
    public int o0;
    public int p0;
    public VelocityTracker q0;
    public final Rect r0;
    public boolean s0;
    public final kk2 t0;
    public final bl3 u0;

    public uk3(bl3 bl3Var, Context context) {
        super(context, null);
        this.u0 = bl3Var;
        this.m0 = new Paint(1);
        this.r0 = new Rect();
        this.t0 = new kk2(new tk3(this, (byte) 0));
    }

    @Override
    public final void H(android.graphics.Canvas r9, float r10, android.graphics.Rect r11, android.graphics.Paint r12, boolean r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uk3.H(android.graphics.Canvas, float, android.graphics.Rect, android.graphics.Paint, boolean):void");
    }

    @Override
    public final void J(Canvas canvas, ArrayList arrayList) {
        hk3 hk3Var;
        u99 n;
        bl3 bl3Var = this.u0;
        if (bl3Var.s3 && (hk3Var = bl3Var.D0) != null && hk3Var.getVisibility() == 0) {
            hk3 hk3Var2 = bl3Var.D0;
            View[] viewArr = hk3Var2.e;
            for (int i = 0; i < viewArr.length; i++) {
                View view = viewArr[i];
                if (view != null && view.getVisibility() == 0 && (n = xlc.n(viewArr[i])) != null) {
                    for (int i2 = 0; i2 < n.getChildCount(); i2++) {
                        View childAt = n.getChildAt(i2);
                        if (childAt.getY() < hm.L(100.0f) + hm.L(203.0f)) {
                            int save = canvas.save();
                            canvas.translate(viewArr[i].getX(), childAt.getY() + n.getY() + viewArr[i].getY() + hk3Var2.getY());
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
        o05 o05Var;
        super.K();
        o05Var = ((e) this.u0).glassEngine;
        o05Var.g();
    }

    @Override
    public final boolean N() {
        return true;
    }

    public final boolean X() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uk3.X():boolean");
    }

    public final int Y() {
        a aVar;
        float f;
        bl3 bl3Var = this.u0;
        aVar = ((e) bl3Var).actionBar;
        float height = aVar.getHeight();
        sj3 sj3Var = bl3Var.H3;
        if (sj3Var != null && sj3Var.c()) {
            f = bl3Var.H3.e;
        } else {
            f = 0.0f;
        }
        if (bl3Var.L) {
            height = te4.A(1.0f, bl3Var.w3, (1.0f - f) * (1.0f - bl3Var.z1) * hm.L(81.0f), height);
        }
        return (int) te4.A(1.0f, f, (1.0f - bl3Var.z1) * (1.0f - bl3Var.w3) * hm.L(48.0f), height + bl3Var.U);
    }

    public final int Z() {
        float f;
        bl3 bl3Var = this.u0;
        float f2 = bl3Var.O;
        sj3 sj3Var = bl3Var.H3;
        if (sj3Var != null && sj3Var.c()) {
            f = bl3Var.H3.e;
        } else {
            f = 0.0f;
        }
        return (int) te4.A(1.0f, bl3Var.z1, te4.z(1.0f, f, 1.0f - bl3Var.w3, f2), -getY());
    }

    public final boolean a0(MotionEvent motionEvent, boolean z) {
        int i;
        a aVar;
        bl3 bl3Var = this.u0;
        ok3 ok3Var = bl3Var.A0;
        SparseIntArray sparseIntArray = ok3Var.l0;
        int i2 = ok3Var.L;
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
        bl3Var.p3 = false;
        bl3Var.o3 = true;
        this.o0 = (int) (motionEvent.getX() + bl3Var.l3);
        aVar = ((e) bl3Var).actionBar;
        aVar.setEnabled(false);
        bl3Var.A0.setEnabled(false);
        al3 al3Var = bl3Var.f0[1];
        al3Var.h = i3;
        al3Var.setVisibility(0);
        bl3Var.k3 = z;
        bl3Var.j5(false);
        bl3Var.n5(true);
        al3[] al3VarArr = bl3Var.f0;
        if (z) {
            al3VarArr[1].setTranslationX(al3VarArr[0].getMeasuredWidth());
            return true;
        }
        al3VarArr[1].setTranslationX(-al3VarArr[0].getMeasuredWidth());
        return true;
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uk3.dispatchDraw(android.graphics.Canvas):void");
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
        bl3 bl3Var = this.u0;
        if (view == bl3Var.L0) {
            return true;
        }
        if (rpa.l0) {
            return super.drawChild(canvas, view, j);
        }
        al3[] al3VarArr = bl3Var.f0;
        int i = 0;
        if (view != al3VarArr[0] && ((al3VarArr.length <= 1 || view != al3VarArr[1]) && view != bl3Var.L1 && view != bl3Var.A0)) {
            aVar = ((e) bl3Var).actionBar;
            if (view == aVar && bl3Var.d4 != 1.0f) {
                canvas.save();
                if (bl3Var.e4) {
                    canvas.translate((1.0f - bl3Var.d4) * hm.L(40.0f) * (-1), 0.0f);
                } else {
                    float B = ow6.B(1.0f, bl3Var.d4, 0.05f, 1.0f);
                    canvas.translate((1.0f - bl3Var.d4) * (-hm.L(4.0f)), 0.0f);
                    aVar2 = ((e) bl3Var).actionBar;
                    if (aVar2.getOccupyStatusBar()) {
                        i = hm.m;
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
        if (view != bl3Var.L1 && view != bl3Var.A0) {
            canvas.clipRect(0.0f, (-getY()) + Z() + Y(), getMeasuredWidth(), getMeasuredHeight());
        }
        float f = bl3Var.d4;
        if (f != 1.0f) {
            if (bl3Var.e4) {
                canvas.translate((1.0f - bl3Var.d4) * hm.L(40.0f) * (-1), 0.0f);
            } else {
                float B2 = ow6.B(1.0f, f, 0.05f, 1.0f);
                canvas.translate((1.0f - bl3Var.d4) * (-hm.L(4.0f)), 0.0f);
                canvas.scale(B2, B2, 0.0f, (-getY()) + bl3Var.O + Y());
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
        um umVar = this.u0.F3;
        if (umVar != null) {
            umVar.a();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        um umVar = this.u0.F3;
        if (umVar != null) {
            umVar.b();
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        a aVar;
        ok3 ok3Var;
        int actionMasked = motionEvent.getActionMasked();
        bl3 bl3Var = this.u0;
        if (actionMasked == 1 || actionMasked == 3) {
            aVar = ((e) bl3Var).actionBar;
            if (aVar.z()) {
                bl3Var.a1 = true;
            }
        }
        if (X() || (((ok3Var = bl3Var.A0) != null && ok3Var.Q) || onTouchEvent(motionEvent))) {
            return true;
        }
        return false;
    }

    @Override
    public final void onLayout(boolean r17, int r18, int r19, int r20, int r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uk3.onLayout(boolean, int, int, int, int):void");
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
        bl3 bl3Var = this.u0;
        byte b = bl3Var.a;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        if (size2 > size) {
            z = true;
        } else {
            z = false;
        }
        setMeasuredDimension(size, size2);
        r7 r7Var = bl3Var.n0;
        if (r7Var != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) r7Var.getLayoutParams();
            aVar5 = ((e) bl3Var).actionBar;
            if (aVar5.getOccupyStatusBar()) {
                i5 = hm.m;
            } else {
                i5 = 0;
            }
            layoutParams.topMargin = i5;
            layoutParams.height = a.getCurrentActionBarHeight();
        }
        aVar = ((e) bl3Var).actionBar;
        measureChildWithMargins(aVar, i, 0, i2, 0);
        int Q = Q();
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            if (childAt != null && childAt.getVisibility() != 8) {
                aVar2 = ((e) bl3Var).actionBar;
                if (childAt != aVar2) {
                    if (childAt instanceof la3) {
                        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, 1073741824);
                        int size3 = View.MeasureSpec.getSize(i2);
                        int L = hm.L(10.0f);
                        int L2 = hm.L(2.0f) + size3;
                        aVar4 = ((e) bl3Var).actionBar;
                        childAt.measure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(Math.max(L, L2 - aVar4.getMeasuredHeight()), 1073741824));
                    } else if (childAt instanceof al3) {
                        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(size, 1073741824);
                        int L3 = hm.L(2.0f) + size2;
                        if (bl3Var.H3.c()) {
                            if (bl3Var.x) {
                                L3 = hm.L(50.0f) + L3;
                            }
                            if (bl3Var.L) {
                                L3 = hm.L(81.0f) + L3;
                            }
                            L3 = hm.L(48.0f) + L3;
                        }
                        int i7 = L3 + bl3Var.Q;
                        if (bl3Var.x3 == null) {
                            childAt.setTranslationY(0.0f);
                        }
                        if (bl3Var.f4) {
                            i4 = (int) (i7 * 0.05f);
                        } else {
                            i4 = 0;
                        }
                        childAt.setPadding(childAt.getPaddingLeft(), childAt.getPaddingTop(), childAt.getPaddingRight(), i4);
                        childAt.measure(makeMeasureSpec2, View.MeasureSpec.makeMeasureSpec(Math.max(hm.L(10.0f), i7 + i4), 1073741824));
                        childAt.setPivotX(childAt.getMeasuredWidth() / 2.0f);
                    } else {
                        hk3 hk3Var = bl3Var.D0;
                        if (childAt == hk3Var) {
                            hk3Var.setTranslationY(bl3Var.J0);
                            bl3Var.D0.s0.setKeyboardHeight(Q);
                            int makeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(size, 1073741824);
                            int makeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(hm.L(b) + View.MeasureSpec.getSize(i2), 1073741824);
                            bl3Var.c3(true);
                            childAt.measure(makeMeasureSpec3, makeMeasureSpec4);
                            childAt.setPivotX(childAt.getMeasuredWidth() / 2.0f);
                            Rect rect = hm.Q;
                            aVar3 = ((e) bl3Var).actionBar;
                            rect.set(0, (hm.L(b) + aVar3.getMeasuredHeight()) - hm.L(2.0f), childAt.getMeasuredWidth(), childAt.getMeasuredHeight());
                        } else {
                            ij3 ij3Var = bl3Var.D1;
                            if (ij3Var != null && ij3Var.W0(childAt)) {
                                if (hm.E) {
                                    if (hm.O1()) {
                                        childAt.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(Math.min(hm.L(320.0f), getPaddingTop() + (size2 - hm.m)), 1073741824));
                                    } else {
                                        childAt.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(getPaddingTop() + (size2 - hm.m), 1073741824));
                                    }
                                } else {
                                    childAt.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, 1073741824));
                                }
                            } else if (childAt == bl3Var.H3) {
                                int size4 = View.MeasureSpec.getSize(i2);
                                if (bl3Var.f4) {
                                    i3 = (int) (size4 * 0.05f);
                                } else {
                                    i3 = 0;
                                }
                                bl3Var.H3.setTransitionPaddingBottom(i3);
                                childAt.measure(i, View.MeasureSpec.makeMeasureSpec(Math.max(hm.L(10.0f), size4 + i3), 1073741824));
                            } else {
                                measureChildWithMargins(childAt, i, 0, i2, 0);
                            }
                        }
                    }
                }
            }
        }
        if (z != this.s0) {
            post(new sk3(this, (byte) 1));
            this.s0 = z;
        }
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uk3.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        bl3 bl3Var = this.u0;
        if (bl3Var.p3 && !bl3Var.o3) {
            onTouchEvent(null);
        }
        super.requestDisallowInterceptTouchEvent(z);
    }
}
