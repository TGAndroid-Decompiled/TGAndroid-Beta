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
public final class tm3 extends uwa {
    public final Paint a0;
    public int b0;
    public int c0;
    public int d0;
    public VelocityTracker e0;
    public final Rect f0;
    public boolean g0;
    public final wk2 h0;
    public final an3 i0;

    public tm3(an3 an3Var, Context context) {
        super(context, null);
        this.i0 = an3Var;
        this.a0 = new Paint(1);
        this.f0 = new Rect();
        this.h0 = new wk2(new oag(this));
    }

    public final boolean Q() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tm3.Q():boolean");
    }

    public final void S(android.graphics.Canvas r10, float r11, android.graphics.Rect r12, android.graphics.Paint r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tm3.S(android.graphics.Canvas, float, android.graphics.Rect, android.graphics.Paint):void");
    }

    public final int T() {
        a aVar;
        float f;
        an3 an3Var = this.i0;
        aVar = ((e) an3Var).actionBar;
        float height = aVar.getHeight();
        ul3 ul3Var = an3Var.K3;
        if (ul3Var != null && ul3Var.c()) {
            f = an3Var.K3.e;
        } else {
            f = 0.0f;
        }
        if (an3Var.O) {
            height = sh4.z(1.0f, an3Var.z3, (1.0f - f) * (1.0f - an3Var.C1) * nm.M(81.0f), height);
        }
        return (int) sh4.z(1.0f, f, (1.0f - an3Var.C1) * (1.0f - an3Var.z3) * nm.M(48.0f), height + an3Var.X);
    }

    public final int U() {
        float f;
        an3 an3Var = this.i0;
        float f2 = an3Var.R;
        ul3 ul3Var = an3Var.K3;
        if (ul3Var != null && ul3Var.c()) {
            f = an3Var.K3.e;
        } else {
            f = 0.0f;
        }
        return (int) sh4.z(1.0f, an3Var.C1, sh4.h(1.0f, f, 1.0f - an3Var.z3, f2), -getY());
    }

    public final boolean V(MotionEvent motionEvent, boolean z) {
        int i;
        a aVar;
        an3 an3Var = this.i0;
        om3 om3Var = an3Var.D0;
        SparseIntArray sparseIntArray = om3Var.o0;
        int i2 = om3Var.O;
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
        an3Var.s3 = false;
        an3Var.r3 = true;
        this.c0 = (int) (motionEvent.getX() + an3Var.o3);
        aVar = ((e) an3Var).actionBar;
        aVar.setEnabled(false);
        an3Var.D0.setEnabled(false);
        zm3 zm3Var = an3Var.i0[1];
        zm3Var.h = i3;
        zm3Var.setVisibility(0);
        an3Var.n3 = z;
        an3Var.r5(false);
        an3Var.v5(true);
        zm3[] zm3VarArr = an3Var.i0;
        if (z) {
            zm3VarArr[1].setTranslationX(zm3VarArr[0].getMeasuredWidth());
            return true;
        }
        zm3VarArr[1].setTranslationX(-zm3VarArr[0].getMeasuredWidth());
        return true;
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tm3.dispatchDraw(android.graphics.Canvas):void");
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
        an3 an3Var = this.i0;
        if (view == an3Var.O0) {
            return true;
        }
        zm3[] zm3VarArr = an3Var.i0;
        int i = 0;
        if (view != zm3VarArr[0] && ((zm3VarArr.length <= 1 || view != zm3VarArr[1]) && view != an3Var.O1 && view != an3Var.D0)) {
            aVar = ((e) an3Var).actionBar;
            if (view == aVar && an3Var.g4 != 1.0f) {
                canvas.save();
                if (an3Var.h4) {
                    canvas.translate((1.0f - an3Var.g4) * nm.M(40.0f) * (-1), 0.0f);
                } else {
                    float d = y69.d(1.0f, an3Var.g4, 0.05f, 1.0f);
                    canvas.translate((1.0f - an3Var.g4) * (-nm.M(4.0f)), 0.0f);
                    aVar2 = ((e) an3Var).actionBar;
                    if (aVar2.getOccupyStatusBar()) {
                        i = nm.m;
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
        if (view != an3Var.O1 && view != an3Var.D0) {
            canvas.clipRect(0.0f, (-getY()) + U() + T(), getMeasuredWidth(), getMeasuredHeight());
        }
        float f = an3Var.g4;
        if (f != 1.0f) {
            if (an3Var.h4) {
                canvas.translate((1.0f - an3Var.g4) * nm.M(40.0f) * (-1), 0.0f);
            } else {
                float d2 = y69.d(1.0f, f, 0.05f, 1.0f);
                canvas.translate((1.0f - an3Var.g4) * (-nm.M(4.0f)), 0.0f);
                canvas.scale(d2, d2, 0.0f, (-getY()) + an3Var.R + T());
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
        an anVar = this.i0.I3;
        if (anVar != null) {
            anVar.a();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        an anVar = this.i0.I3;
        if (anVar != null) {
            anVar.b();
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        a aVar;
        om3 om3Var;
        int actionMasked = motionEvent.getActionMasked();
        an3 an3Var = this.i0;
        if (actionMasked == 1 || actionMasked == 3) {
            aVar = ((e) an3Var).actionBar;
            if (aVar.D()) {
                an3Var.d1 = true;
            }
        }
        if (Q() || (((om3Var = an3Var.D0) != null && om3Var.T) || onTouchEvent(motionEvent))) {
            return true;
        }
        return false;
    }

    @Override
    public final void onLayout(boolean r17, int r18, int r19, int r20, int r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tm3.onLayout(boolean, int, int, int, int):void");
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
        an3 an3Var = this.i0;
        byte b = an3Var.a;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        if (size2 > size) {
            z = true;
        } else {
            z = false;
        }
        setMeasuredDimension(size, size2);
        r7 r7Var = an3Var.q0;
        if (r7Var != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) r7Var.getLayoutParams();
            aVar5 = ((e) an3Var).actionBar;
            if (aVar5.getOccupyStatusBar()) {
                i5 = nm.m;
            } else {
                i5 = 0;
            }
            layoutParams.topMargin = i5;
            layoutParams.height = a.getCurrentActionBarHeight();
        }
        aVar = ((e) an3Var).actionBar;
        measureChildWithMargins(aVar, i, 0, i2, 0);
        int J = J();
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            if (childAt != null && childAt.getVisibility() != 8) {
                aVar2 = ((e) an3Var).actionBar;
                if (childAt != aVar2) {
                    if (childAt instanceof eb3) {
                        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, 1073741824);
                        int size3 = View.MeasureSpec.getSize(i2);
                        int M = nm.M(10.0f);
                        int M2 = nm.M(2.0f) + size3;
                        aVar4 = ((e) an3Var).actionBar;
                        childAt.measure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(Math.max(M, M2 - aVar4.getMeasuredHeight()), 1073741824));
                    } else if (childAt instanceof zm3) {
                        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(size, 1073741824);
                        int M3 = nm.M(2.0f) + size2;
                        if (an3Var.K3.c()) {
                            if (an3Var.x) {
                                M3 = nm.M(50.0f) + M3;
                            }
                            if (an3Var.O) {
                                M3 = nm.M(81.0f) + M3;
                            }
                            M3 = nm.M(48.0f) + M3;
                        }
                        int i7 = M3 + an3Var.T;
                        if (an3Var.A3 == null) {
                            childAt.setTranslationY(0.0f);
                        }
                        if (an3Var.i4) {
                            i4 = (int) (i7 * 0.05f);
                        } else {
                            i4 = 0;
                        }
                        childAt.setPadding(childAt.getPaddingLeft(), childAt.getPaddingTop(), childAt.getPaddingRight(), i4);
                        childAt.measure(makeMeasureSpec2, View.MeasureSpec.makeMeasureSpec(Math.max(nm.M(10.0f), i7 + i4), 1073741824));
                        childAt.setPivotX(childAt.getMeasuredWidth() / 2.0f);
                    } else {
                        im3 im3Var = an3Var.G0;
                        if (childAt == im3Var) {
                            im3Var.setTranslationY(an3Var.M0);
                            an3Var.G0.v0.setKeyboardHeight(J);
                            int makeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(size, 1073741824);
                            int makeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(nm.M(b) + View.MeasureSpec.getSize(i2), 1073741824);
                            an3Var.j3(true);
                            childAt.measure(makeMeasureSpec3, makeMeasureSpec4);
                            childAt.setPivotX(childAt.getMeasuredWidth() / 2.0f);
                            Rect rect = nm.Q;
                            aVar3 = ((e) an3Var).actionBar;
                            rect.set(0, (nm.M(b) + aVar3.getMeasuredHeight()) - nm.M(2.0f), childAt.getMeasuredWidth(), childAt.getMeasuredHeight());
                        } else {
                            kl3 kl3Var = an3Var.G1;
                            if (kl3Var != null && kl3Var.a1(childAt)) {
                                if (nm.E) {
                                    if (nm.S1()) {
                                        childAt.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(Math.min(nm.M(320.0f), getPaddingTop() + (size2 - nm.m)), 1073741824));
                                    } else {
                                        childAt.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(getPaddingTop() + (size2 - nm.m), 1073741824));
                                    }
                                } else {
                                    childAt.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, 1073741824));
                                }
                            } else if (childAt == an3Var.K3) {
                                int size4 = View.MeasureSpec.getSize(i2);
                                if (an3Var.i4) {
                                    i3 = (int) (size4 * 0.05f);
                                } else {
                                    i3 = 0;
                                }
                                an3Var.K3.setTransitionPaddingBottom(i3);
                                childAt.measure(i, View.MeasureSpec.makeMeasureSpec(Math.max(nm.M(10.0f), size4 + i3), 1073741824));
                            } else {
                                measureChildWithMargins(childAt, i, 0, i2, 0);
                            }
                        }
                    }
                }
            }
        }
        if (z != this.g0) {
            post(new sm3(this, (byte) 1));
            this.g0 = z;
        }
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tm3.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        an3 an3Var = this.i0;
        if (an3Var.s3 && !an3Var.r3) {
            onTouchEvent(null);
        }
        super.requestDisallowInterceptTouchEvent(z);
    }
}
