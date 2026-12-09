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
public final class ul3 extends hva {
    public final Paint T;
    public int U;
    public int V;
    public int W;
    public VelocityTracker a0;
    public final Rect b0;
    public boolean c0;
    public final bl2 d0;
    public final bm3 e0;

    public ul3(bm3 bm3Var, Context context) {
        super(context, null);
        this.e0 = bm3Var;
        this.T = new Paint(1);
        this.b0 = new Rect();
        this.d0 = new bl2(new xu9(this, (byte) 27));
    }

    public final boolean R() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ul3.R():boolean");
    }

    public final void S(android.graphics.Canvas r10, float r11, android.graphics.Rect r12, android.graphics.Paint r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ul3.S(android.graphics.Canvas, float, android.graphics.Rect, android.graphics.Paint):void");
    }

    public final int T() {
        a aVar;
        float f;
        bm3 bm3Var = this.e0;
        aVar = ((e) bm3Var).actionBar;
        float height = aVar.getHeight();
        tk3 tk3Var = bm3Var.H3;
        if (tk3Var != null && tk3Var.c()) {
            f = bm3Var.H3.e;
        } else {
            f = 0.0f;
        }
        if (bm3Var.L) {
            height = bh4.A(1.0f, bm3Var.w3, (1.0f - f) * (1.0f - bm3Var.z1) * bm.M(81.0f), height);
        }
        return (int) bh4.A(1.0f, f, (1.0f - bm3Var.z1) * (1.0f - bm3Var.w3) * bm.M(48.0f), height + bm3Var.U);
    }

    public final int U() {
        float f;
        bm3 bm3Var = this.e0;
        float f2 = bm3Var.O;
        tk3 tk3Var = bm3Var.H3;
        if (tk3Var != null && tk3Var.c()) {
            f = bm3Var.H3.e;
        } else {
            f = 0.0f;
        }
        return (int) bh4.A(1.0f, bm3Var.z1, bh4.z(1.0f, f, 1.0f - bm3Var.w3, f2), -getY());
    }

    public final boolean V(MotionEvent motionEvent, boolean z) {
        int i;
        a aVar;
        bm3 bm3Var = this.e0;
        pl3 pl3Var = bm3Var.A0;
        SparseIntArray sparseIntArray = pl3Var.l0;
        int i2 = pl3Var.L;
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
        bm3Var.p3 = false;
        bm3Var.o3 = true;
        this.V = (int) (motionEvent.getX() + bm3Var.l3);
        aVar = ((e) bm3Var).actionBar;
        aVar.setEnabled(false);
        bm3Var.A0.setEnabled(false);
        am3 am3Var = bm3Var.f0[1];
        am3Var.h = i3;
        am3Var.setVisibility(0);
        bm3Var.k3 = z;
        bm3Var.j5(false);
        bm3Var.n5(true);
        am3[] am3VarArr = bm3Var.f0;
        if (z) {
            am3VarArr[1].setTranslationX(am3VarArr[0].getMeasuredWidth());
            return true;
        }
        am3VarArr[1].setTranslationX(-am3VarArr[0].getMeasuredWidth());
        return true;
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ul3.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (!this.d0.a(this, motionEvent) && !super.dispatchTouchEvent(motionEvent)) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        a aVar;
        a aVar2;
        bm3 bm3Var = this.e0;
        if (view == bm3Var.L0) {
            return true;
        }
        am3[] am3VarArr = bm3Var.f0;
        int i = 0;
        if (view != am3VarArr[0] && ((am3VarArr.length <= 1 || view != am3VarArr[1]) && view != bm3Var.L1 && view != bm3Var.A0)) {
            aVar = ((e) bm3Var).actionBar;
            if (view == aVar && bm3Var.d4 != 1.0f) {
                canvas.save();
                if (bm3Var.e4) {
                    canvas.translate((1.0f - bm3Var.d4) * bm.M(40.0f) * (-1), 0.0f);
                } else {
                    float B = j07.B(1.0f, bm3Var.d4, 0.05f, 1.0f);
                    canvas.translate((1.0f - bm3Var.d4) * (-bm.M(4.0f)), 0.0f);
                    aVar2 = ((e) bm3Var).actionBar;
                    if (aVar2.getOccupyStatusBar()) {
                        i = bm.m;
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
        if (view != bm3Var.L1 && view != bm3Var.A0) {
            canvas.clipRect(0.0f, (-getY()) + U() + T(), getMeasuredWidth(), getMeasuredHeight());
        }
        float f = bm3Var.d4;
        if (f != 1.0f) {
            if (bm3Var.e4) {
                canvas.translate((1.0f - bm3Var.d4) * bm.M(40.0f) * (-1), 0.0f);
            } else {
                float B2 = j07.B(1.0f, f, 0.05f, 1.0f);
                canvas.translate((1.0f - bm3Var.d4) * (-bm.M(4.0f)), 0.0f);
                canvas.scale(B2, B2, 0.0f, (-getY()) + bm3Var.O + T());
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
        om omVar = this.e0.F3;
        if (omVar != null) {
            omVar.a();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        om omVar = this.e0.F3;
        if (omVar != null) {
            omVar.b();
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        a aVar;
        pl3 pl3Var;
        int actionMasked = motionEvent.getActionMasked();
        bm3 bm3Var = this.e0;
        if (actionMasked == 1 || actionMasked == 3) {
            aVar = ((e) bm3Var).actionBar;
            if (aVar.C()) {
                bm3Var.a1 = true;
            }
        }
        if (R() || (((pl3Var = bm3Var.A0) != null && pl3Var.Q) || onTouchEvent(motionEvent))) {
            return true;
        }
        return false;
    }

    @Override
    public final void onLayout(boolean r17, int r18, int r19, int r20, int r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ul3.onLayout(boolean, int, int, int, int):void");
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
        bm3 bm3Var = this.e0;
        byte b = bm3Var.a;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        if (size2 > size) {
            z = true;
        } else {
            z = false;
        }
        setMeasuredDimension(size, size2);
        t7 t7Var = bm3Var.n0;
        if (t7Var != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) t7Var.getLayoutParams();
            aVar5 = ((e) bm3Var).actionBar;
            if (aVar5.getOccupyStatusBar()) {
                i5 = bm.m;
            } else {
                i5 = 0;
            }
            layoutParams.topMargin = i5;
            layoutParams.height = a.getCurrentActionBarHeight();
        }
        aVar = ((e) bm3Var).actionBar;
        measureChildWithMargins(aVar, i, 0, i2, 0);
        int J = J();
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            if (childAt != null && childAt.getVisibility() != 8) {
                aVar2 = ((e) bm3Var).actionBar;
                if (childAt != aVar2) {
                    if (childAt instanceof mb3) {
                        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, 1073741824);
                        int size3 = View.MeasureSpec.getSize(i2);
                        int M = bm.M(10.0f);
                        int M2 = bm.M(2.0f) + size3;
                        aVar4 = ((e) bm3Var).actionBar;
                        childAt.measure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(Math.max(M, M2 - aVar4.getMeasuredHeight()), 1073741824));
                    } else if (childAt instanceof am3) {
                        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(size, 1073741824);
                        int M3 = bm.M(2.0f) + size2;
                        if (bm3Var.H3.c()) {
                            if (bm3Var.x) {
                                M3 = bm.M(50.0f) + M3;
                            }
                            if (bm3Var.L) {
                                M3 = bm.M(81.0f) + M3;
                            }
                            M3 = bm.M(48.0f) + M3;
                        }
                        int i7 = M3 + bm3Var.Q;
                        if (bm3Var.x3 == null) {
                            childAt.setTranslationY(0.0f);
                        }
                        if (bm3Var.f4) {
                            i4 = (int) (i7 * 0.05f);
                        } else {
                            i4 = 0;
                        }
                        childAt.setPadding(childAt.getPaddingLeft(), childAt.getPaddingTop(), childAt.getPaddingRight(), i4);
                        childAt.measure(makeMeasureSpec2, View.MeasureSpec.makeMeasureSpec(Math.max(bm.M(10.0f), i7 + i4), 1073741824));
                        childAt.setPivotX(childAt.getMeasuredWidth() / 2.0f);
                    } else {
                        il3 il3Var = bm3Var.D0;
                        if (childAt == il3Var) {
                            il3Var.setTranslationY(bm3Var.J0);
                            bm3Var.D0.s0.setKeyboardHeight(J);
                            int makeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(size, 1073741824);
                            int makeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(bm.M(b) + View.MeasureSpec.getSize(i2), 1073741824);
                            bm3Var.b3(true);
                            childAt.measure(makeMeasureSpec3, makeMeasureSpec4);
                            childAt.setPivotX(childAt.getMeasuredWidth() / 2.0f);
                            Rect rect = bm.Q;
                            aVar3 = ((e) bm3Var).actionBar;
                            rect.set(0, (bm.M(b) + aVar3.getMeasuredHeight()) - bm.M(2.0f), childAt.getMeasuredWidth(), childAt.getMeasuredHeight());
                        } else {
                            jk3 jk3Var = bm3Var.D1;
                            if (jk3Var != null && jk3Var.U0(childAt)) {
                                if (bm.E) {
                                    if (bm.R1()) {
                                        childAt.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(Math.min(bm.M(320.0f), getPaddingTop() + (size2 - bm.m)), 1073741824));
                                    } else {
                                        childAt.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(getPaddingTop() + (size2 - bm.m), 1073741824));
                                    }
                                } else {
                                    childAt.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, 1073741824));
                                }
                            } else if (childAt == bm3Var.H3) {
                                int size4 = View.MeasureSpec.getSize(i2);
                                if (bm3Var.f4) {
                                    i3 = (int) (size4 * 0.05f);
                                } else {
                                    i3 = 0;
                                }
                                bm3Var.H3.setTransitionPaddingBottom(i3);
                                childAt.measure(i, View.MeasureSpec.makeMeasureSpec(Math.max(bm.M(10.0f), size4 + i3), 1073741824));
                            } else {
                                measureChildWithMargins(childAt, i, 0, i2, 0);
                            }
                        }
                    }
                }
            }
        }
        if (z != this.c0) {
            post(new tl3(this, (byte) 1));
            this.c0 = z;
        }
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ul3.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        bm3 bm3Var = this.e0;
        if (bm3Var.p3 && !bm3Var.o3) {
            onTouchEvent(null);
        }
        super.requestDisallowInterceptTouchEvent(z);
    }
}
