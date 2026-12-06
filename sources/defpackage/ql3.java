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
public final class ql3 extends kua {
    public final Paint T;
    public int U;
    public int V;
    public int W;
    public VelocityTracker a0;
    public final Rect b0;
    public boolean c0;
    public final xk2 d0;
    public final xl3 e0;

    public ql3(xl3 xl3Var, Context context) {
        super(context, null);
        this.e0 = xl3Var;
        this.T = new Paint(1);
        this.b0 = new Rect();
        this.d0 = new xk2(new bu9(this, (byte) 25));
    }

    public final boolean R() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ql3.R():boolean");
    }

    public final void S(android.graphics.Canvas r10, float r11, android.graphics.Rect r12, android.graphics.Paint r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ql3.S(android.graphics.Canvas, float, android.graphics.Rect, android.graphics.Paint):void");
    }

    public final int T() {
        a aVar;
        float f;
        xl3 xl3Var = this.e0;
        aVar = ((e) xl3Var).actionBar;
        float height = aVar.getHeight();
        pk3 pk3Var = xl3Var.H3;
        if (pk3Var != null && pk3Var.c()) {
            f = xl3Var.H3.e;
        } else {
            f = 0.0f;
        }
        if (xl3Var.L) {
            height = xg4.A(1.0f, xl3Var.w3, (1.0f - f) * (1.0f - xl3Var.z1) * ul.M(81.0f), height);
        }
        return (int) xg4.A(1.0f, f, (1.0f - xl3Var.z1) * (1.0f - xl3Var.w3) * ul.M(48.0f), height + xl3Var.U);
    }

    public final int U() {
        float f;
        xl3 xl3Var = this.e0;
        float f2 = xl3Var.O;
        pk3 pk3Var = xl3Var.H3;
        if (pk3Var != null && pk3Var.c()) {
            f = xl3Var.H3.e;
        } else {
            f = 0.0f;
        }
        return (int) xg4.A(1.0f, xl3Var.z1, xg4.z(1.0f, f, 1.0f - xl3Var.w3, f2), -getY());
    }

    public final boolean V(MotionEvent motionEvent, boolean z) {
        int i;
        a aVar;
        xl3 xl3Var = this.e0;
        ll3 ll3Var = xl3Var.A0;
        SparseIntArray sparseIntArray = ll3Var.l0;
        int i2 = ll3Var.L;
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
        xl3Var.p3 = false;
        xl3Var.o3 = true;
        this.V = (int) (motionEvent.getX() + xl3Var.l3);
        aVar = ((e) xl3Var).actionBar;
        aVar.setEnabled(false);
        xl3Var.A0.setEnabled(false);
        wl3 wl3Var = xl3Var.f0[1];
        wl3Var.h = i3;
        wl3Var.setVisibility(0);
        xl3Var.k3 = z;
        xl3Var.j5(false);
        xl3Var.n5(true);
        wl3[] wl3VarArr = xl3Var.f0;
        if (z) {
            wl3VarArr[1].setTranslationX(wl3VarArr[0].getMeasuredWidth());
            return true;
        }
        wl3VarArr[1].setTranslationX(-wl3VarArr[0].getMeasuredWidth());
        return true;
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ql3.dispatchDraw(android.graphics.Canvas):void");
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
        xl3 xl3Var = this.e0;
        if (view == xl3Var.L0) {
            return true;
        }
        wl3[] wl3VarArr = xl3Var.f0;
        int i = 0;
        if (view != wl3VarArr[0] && ((wl3VarArr.length <= 1 || view != wl3VarArr[1]) && view != xl3Var.L1 && view != xl3Var.A0)) {
            aVar = ((e) xl3Var).actionBar;
            if (view == aVar && xl3Var.d4 != 1.0f) {
                canvas.save();
                if (xl3Var.e4) {
                    canvas.translate((1.0f - xl3Var.d4) * ul.M(40.0f) * (-1), 0.0f);
                } else {
                    float B = ez6.B(1.0f, xl3Var.d4, 0.05f, 1.0f);
                    canvas.translate((1.0f - xl3Var.d4) * (-ul.M(4.0f)), 0.0f);
                    aVar2 = ((e) xl3Var).actionBar;
                    if (aVar2.getOccupyStatusBar()) {
                        i = ul.m;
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
        if (view != xl3Var.L1 && view != xl3Var.A0) {
            canvas.clipRect(0.0f, (-getY()) + U() + T(), getMeasuredWidth(), getMeasuredHeight());
        }
        float f = xl3Var.d4;
        if (f != 1.0f) {
            if (xl3Var.e4) {
                canvas.translate((1.0f - xl3Var.d4) * ul.M(40.0f) * (-1), 0.0f);
            } else {
                float B2 = ez6.B(1.0f, f, 0.05f, 1.0f);
                canvas.translate((1.0f - xl3Var.d4) * (-ul.M(4.0f)), 0.0f);
                canvas.scale(B2, B2, 0.0f, (-getY()) + xl3Var.O + T());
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
        hm hmVar = this.e0.F3;
        if (hmVar != null) {
            hmVar.a();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        hm hmVar = this.e0.F3;
        if (hmVar != null) {
            hmVar.b();
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        a aVar;
        ll3 ll3Var;
        int actionMasked = motionEvent.getActionMasked();
        xl3 xl3Var = this.e0;
        if (actionMasked == 1 || actionMasked == 3) {
            aVar = ((e) xl3Var).actionBar;
            if (aVar.C()) {
                xl3Var.a1 = true;
            }
        }
        if (R() || (((ll3Var = xl3Var.A0) != null && ll3Var.Q) || onTouchEvent(motionEvent))) {
            return true;
        }
        return false;
    }

    @Override
    public final void onLayout(boolean r17, int r18, int r19, int r20, int r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ql3.onLayout(boolean, int, int, int, int):void");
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
        xl3 xl3Var = this.e0;
        byte b = xl3Var.a;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        if (size2 > size) {
            z = true;
        } else {
            z = false;
        }
        setMeasuredDimension(size, size2);
        t7 t7Var = xl3Var.n0;
        if (t7Var != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) t7Var.getLayoutParams();
            aVar5 = ((e) xl3Var).actionBar;
            if (aVar5.getOccupyStatusBar()) {
                i5 = ul.m;
            } else {
                i5 = 0;
            }
            layoutParams.topMargin = i5;
            layoutParams.height = a.getCurrentActionBarHeight();
        }
        aVar = ((e) xl3Var).actionBar;
        measureChildWithMargins(aVar, i, 0, i2, 0);
        int J = J();
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            if (childAt != null && childAt.getVisibility() != 8) {
                aVar2 = ((e) xl3Var).actionBar;
                if (childAt != aVar2) {
                    if (childAt instanceof hb3) {
                        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, 1073741824);
                        int size3 = View.MeasureSpec.getSize(i2);
                        int M = ul.M(10.0f);
                        int M2 = ul.M(2.0f) + size3;
                        aVar4 = ((e) xl3Var).actionBar;
                        childAt.measure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(Math.max(M, M2 - aVar4.getMeasuredHeight()), 1073741824));
                    } else if (childAt instanceof wl3) {
                        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(size, 1073741824);
                        int M3 = ul.M(2.0f) + size2;
                        if (xl3Var.H3.c()) {
                            if (xl3Var.x) {
                                M3 = ul.M(50.0f) + M3;
                            }
                            if (xl3Var.L) {
                                M3 = ul.M(81.0f) + M3;
                            }
                            M3 = ul.M(48.0f) + M3;
                        }
                        int i7 = M3 + xl3Var.Q;
                        if (xl3Var.x3 == null) {
                            childAt.setTranslationY(0.0f);
                        }
                        if (xl3Var.f4) {
                            i4 = (int) (i7 * 0.05f);
                        } else {
                            i4 = 0;
                        }
                        childAt.setPadding(childAt.getPaddingLeft(), childAt.getPaddingTop(), childAt.getPaddingRight(), i4);
                        childAt.measure(makeMeasureSpec2, View.MeasureSpec.makeMeasureSpec(Math.max(ul.M(10.0f), i7 + i4), 1073741824));
                        childAt.setPivotX(childAt.getMeasuredWidth() / 2.0f);
                    } else {
                        el3 el3Var = xl3Var.D0;
                        if (childAt == el3Var) {
                            el3Var.setTranslationY(xl3Var.J0);
                            xl3Var.D0.s0.setKeyboardHeight(J);
                            int makeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(size, 1073741824);
                            int makeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(ul.M(b) + View.MeasureSpec.getSize(i2), 1073741824);
                            xl3Var.b3(true);
                            childAt.measure(makeMeasureSpec3, makeMeasureSpec4);
                            childAt.setPivotX(childAt.getMeasuredWidth() / 2.0f);
                            Rect rect = ul.Q;
                            aVar3 = ((e) xl3Var).actionBar;
                            rect.set(0, (ul.M(b) + aVar3.getMeasuredHeight()) - ul.M(2.0f), childAt.getMeasuredWidth(), childAt.getMeasuredHeight());
                        } else {
                            fk3 fk3Var = xl3Var.D1;
                            if (fk3Var != null && fk3Var.U0(childAt)) {
                                if (ul.E) {
                                    if (ul.Q1()) {
                                        childAt.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(Math.min(ul.M(320.0f), getPaddingTop() + (size2 - ul.m)), 1073741824));
                                    } else {
                                        childAt.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(getPaddingTop() + (size2 - ul.m), 1073741824));
                                    }
                                } else {
                                    childAt.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, 1073741824));
                                }
                            } else if (childAt == xl3Var.H3) {
                                int size4 = View.MeasureSpec.getSize(i2);
                                if (xl3Var.f4) {
                                    i3 = (int) (size4 * 0.05f);
                                } else {
                                    i3 = 0;
                                }
                                xl3Var.H3.setTransitionPaddingBottom(i3);
                                childAt.measure(i, View.MeasureSpec.makeMeasureSpec(Math.max(ul.M(10.0f), size4 + i3), 1073741824));
                            } else {
                                measureChildWithMargins(childAt, i, 0, i2, 0);
                            }
                        }
                    }
                }
            }
        }
        if (z != this.c0) {
            post(new pl3(this, (byte) 1));
            this.c0 = z;
        }
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ql3.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        xl3 xl3Var = this.e0;
        if (xl3Var.p3 && !xl3Var.o3) {
            onTouchEvent(null);
        }
        super.requestDisallowInterceptTouchEvent(z);
    }
}
