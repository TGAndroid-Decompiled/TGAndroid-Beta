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
public final class sp3 extends b6b {
    public final Paint a0;
    public int b0;
    public int c0;
    public int d0;
    public VelocityTracker e0;
    public final Rect f0;
    public boolean g0;
    public final ln2 h0;
    public final zp3 i0;

    public sp3(zp3 zp3Var, Context context) {
        super(context, null);
        this.i0 = zp3Var;
        this.a0 = new Paint(1);
        this.f0 = new Rect();
        this.h0 = new ln2(new hk3(this, (byte) 3));
    }

    public final boolean R() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sp3.R():boolean");
    }

    public final void S(android.graphics.Canvas r10, float r11, android.graphics.Rect r12, android.graphics.Paint r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sp3.S(android.graphics.Canvas, float, android.graphics.Rect, android.graphics.Paint):void");
    }

    public final int T() {
        a aVar;
        float f;
        zp3 zp3Var = this.i0;
        aVar = ((e) zp3Var).actionBar;
        float height = aVar.getHeight();
        ro3 ro3Var = zp3Var.K3;
        if (ro3Var != null && ro3Var.c()) {
            f = zp3Var.K3.e;
        } else {
            f = 0.0f;
        }
        if (zp3Var.O) {
            height = kl4.z(1.0f, zp3Var.z3, (1.0f - f) * (1.0f - zp3Var.C1) * an.M(81.0f), height);
        }
        return (int) kl4.z(1.0f, f, (1.0f - zp3Var.C1) * (1.0f - zp3Var.z3) * an.M(48.0f), height + zp3Var.X);
    }

    public final int U() {
        float f;
        zp3 zp3Var = this.i0;
        float f2 = zp3Var.R;
        ro3 ro3Var = zp3Var.K3;
        if (ro3Var != null && ro3Var.c()) {
            f = zp3Var.K3.e;
        } else {
            f = 0.0f;
        }
        return (int) kl4.z(1.0f, zp3Var.C1, kl4.h(1.0f, f, 1.0f - zp3Var.z3, f2), -getY());
    }

    public final boolean V(MotionEvent motionEvent, boolean z) {
        int i;
        a aVar;
        zp3 zp3Var = this.i0;
        np3 np3Var = zp3Var.D0;
        SparseIntArray sparseIntArray = np3Var.o0;
        int i2 = np3Var.O;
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
        zp3Var.s3 = false;
        zp3Var.r3 = true;
        this.c0 = (int) (motionEvent.getX() + zp3Var.o3);
        aVar = ((e) zp3Var).actionBar;
        aVar.setEnabled(false);
        zp3Var.D0.setEnabled(false);
        yp3 yp3Var = zp3Var.i0[1];
        yp3Var.h = i3;
        yp3Var.setVisibility(0);
        zp3Var.n3 = z;
        zp3Var.r5(false);
        zp3Var.v5(true);
        yp3[] yp3VarArr = zp3Var.i0;
        if (z) {
            yp3VarArr[1].setTranslationX(yp3VarArr[0].getMeasuredWidth());
            return true;
        }
        yp3VarArr[1].setTranslationX(-yp3VarArr[0].getMeasuredWidth());
        return true;
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sp3.dispatchDraw(android.graphics.Canvas):void");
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
        zp3 zp3Var = this.i0;
        if (view == zp3Var.O0) {
            return true;
        }
        yp3[] yp3VarArr = zp3Var.i0;
        int i = 0;
        if (view != yp3VarArr[0] && ((yp3VarArr.length <= 1 || view != yp3VarArr[1]) && view != zp3Var.O1 && view != zp3Var.D0)) {
            aVar = ((e) zp3Var).actionBar;
            if (view == aVar && zp3Var.g4 != 1.0f) {
                canvas.save();
                if (zp3Var.h4) {
                    canvas.translate((1.0f - zp3Var.g4) * an.M(40.0f) * (-1), 0.0f);
                } else {
                    float d = de9.d(1.0f, zp3Var.g4, 0.05f, 1.0f);
                    canvas.translate((1.0f - zp3Var.g4) * (-an.M(4.0f)), 0.0f);
                    aVar2 = ((e) zp3Var).actionBar;
                    if (aVar2.getOccupyStatusBar()) {
                        i = an.m;
                    }
                    canvas.scale(d, d, 0.0f, (a.getCurrentActionBarHeight() / 2.0f) + i);
                }
                boolean drawChild = super.drawChild(canvas, view, j);
                canvas.restore();
                return drawChild;
            }
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        if (view != zp3Var.O1 && view != zp3Var.D0) {
            canvas.clipRect(0.0f, (-getY()) + U() + T(), getMeasuredWidth(), getMeasuredHeight());
        }
        float f = zp3Var.g4;
        if (f != 1.0f) {
            if (zp3Var.h4) {
                canvas.translate((1.0f - zp3Var.g4) * an.M(40.0f) * (-1), 0.0f);
            } else {
                float d2 = de9.d(1.0f, f, 0.05f, 1.0f);
                canvas.translate((1.0f - zp3Var.g4) * (-an.M(4.0f)), 0.0f);
                canvas.scale(d2, d2, 0.0f, (-getY()) + zp3Var.R + T());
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
        nn nnVar = this.i0.I3;
        if (nnVar != null) {
            nnVar.a();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        nn nnVar = this.i0.I3;
        if (nnVar != null) {
            nnVar.b();
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        a aVar;
        np3 np3Var;
        int actionMasked = motionEvent.getActionMasked();
        zp3 zp3Var = this.i0;
        if (actionMasked == 1 || actionMasked == 3) {
            aVar = ((e) zp3Var).actionBar;
            if (aVar.D()) {
                zp3Var.d1 = true;
            }
        }
        if (R() || (((np3Var = zp3Var.D0) != null && np3Var.T) || onTouchEvent(motionEvent))) {
            return true;
        }
        return false;
    }

    @Override
    public final void onLayout(boolean r17, int r18, int r19, int r20, int r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sp3.onLayout(boolean, int, int, int, int):void");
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
        zp3 zp3Var = this.i0;
        byte b = zp3Var.a;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        if (size2 > size) {
            z = true;
        } else {
            z = false;
        }
        setMeasuredDimension(size, size2);
        t7 t7Var = zp3Var.q0;
        if (t7Var != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) t7Var.getLayoutParams();
            aVar5 = ((e) zp3Var).actionBar;
            if (aVar5.getOccupyStatusBar()) {
                i5 = an.m;
            } else {
                i5 = 0;
            }
            layoutParams.topMargin = i5;
            layoutParams.height = a.getCurrentActionBarHeight();
        }
        aVar = ((e) zp3Var).actionBar;
        measureChildWithMargins(aVar, i, 0, i2, 0);
        int J = J();
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            if (childAt != null && childAt.getVisibility() != 8) {
                aVar2 = ((e) zp3Var).actionBar;
                if (childAt != aVar2) {
                    if (childAt instanceof ae3) {
                        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, 1073741824);
                        int size3 = View.MeasureSpec.getSize(i2);
                        int M = an.M(10.0f);
                        int M2 = an.M(2.0f) + size3;
                        aVar4 = ((e) zp3Var).actionBar;
                        childAt.measure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(Math.max(M, M2 - aVar4.getMeasuredHeight()), 1073741824));
                    } else if (childAt instanceof yp3) {
                        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(size, 1073741824);
                        int M3 = an.M(2.0f) + size2;
                        if (zp3Var.K3.c()) {
                            if (zp3Var.x) {
                                M3 = an.M(50.0f) + M3;
                            }
                            if (zp3Var.O) {
                                M3 = an.M(81.0f) + M3;
                            }
                            M3 = an.M(48.0f) + M3;
                        }
                        int i7 = M3 + zp3Var.T;
                        if (zp3Var.A3 == null) {
                            childAt.setTranslationY(0.0f);
                        }
                        if (zp3Var.i4) {
                            i4 = (int) (i7 * 0.05f);
                        } else {
                            i4 = 0;
                        }
                        childAt.setPadding(childAt.getPaddingLeft(), childAt.getPaddingTop(), childAt.getPaddingRight(), i4);
                        childAt.measure(makeMeasureSpec2, View.MeasureSpec.makeMeasureSpec(Math.max(an.M(10.0f), i7 + i4), 1073741824));
                        childAt.setPivotX(childAt.getMeasuredWidth() / 2.0f);
                    } else {
                        gp3 gp3Var = zp3Var.G0;
                        if (childAt == gp3Var) {
                            gp3Var.setTranslationY(zp3Var.M0);
                            zp3Var.G0.v0.setKeyboardHeight(J);
                            int makeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(size, 1073741824);
                            int makeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(an.M(b) + View.MeasureSpec.getSize(i2), 1073741824);
                            zp3Var.j3(true);
                            childAt.measure(makeMeasureSpec3, makeMeasureSpec4);
                            childAt.setPivotX(childAt.getMeasuredWidth() / 2.0f);
                            Rect rect = an.Q;
                            aVar3 = ((e) zp3Var).actionBar;
                            rect.set(0, (an.M(b) + aVar3.getMeasuredHeight()) - an.M(2.0f), childAt.getMeasuredWidth(), childAt.getMeasuredHeight());
                        } else {
                            ho3 ho3Var = zp3Var.G1;
                            if (ho3Var != null && ho3Var.a1(childAt)) {
                                if (an.E) {
                                    if (an.S1()) {
                                        childAt.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(Math.min(an.M(320.0f), getPaddingTop() + (size2 - an.m)), 1073741824));
                                    } else {
                                        childAt.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(getPaddingTop() + (size2 - an.m), 1073741824));
                                    }
                                } else {
                                    childAt.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, 1073741824));
                                }
                            } else if (childAt == zp3Var.K3) {
                                int size4 = View.MeasureSpec.getSize(i2);
                                if (zp3Var.i4) {
                                    i3 = (int) (size4 * 0.05f);
                                } else {
                                    i3 = 0;
                                }
                                zp3Var.K3.setTransitionPaddingBottom(i3);
                                childAt.measure(i, View.MeasureSpec.makeMeasureSpec(Math.max(an.M(10.0f), size4 + i3), 1073741824));
                            } else {
                                measureChildWithMargins(childAt, i, 0, i2, 0);
                            }
                        }
                    }
                }
            }
        }
        if (z != this.g0) {
            post(new rp3(this, (byte) 1));
            this.g0 = z;
        }
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sp3.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        zp3 zp3Var = this.i0;
        if (zp3Var.s3 && !zp3Var.r3) {
            onTouchEvent(null);
        }
        super.requestDisallowInterceptTouchEvent(z);
    }
}
