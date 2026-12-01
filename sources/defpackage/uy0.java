package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class uy0 extends wra {
    public final byte m0;
    public boolean n0;
    public final Object o0;

    public uy0(zy0 zy0Var, Context context, boolean z, boolean z2) {
        super(context, null);
        this.m0 = (byte) 0;
        this.o0 = zy0Var;
        this.n0 = z;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.m0) {
            case 0:
                zy0 zy0Var = (zy0) this.o0;
                zy0Var.M0(canvas, this);
                super.dispatchDraw(canvas);
                zy0Var.L0(canvas, this);
                return;
            default:
                super.dispatchDraw(canvas);
                return;
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        switch (this.m0) {
            case 0:
                zy0 zy0Var = (zy0) this.o0;
                if (motionEvent.getAction() == 0 && motionEvent.getY() < zy0Var.q0.getBounds().top) {
                    zy0Var.dismiss();
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        switch (this.m0) {
            case 0:
                return super.drawChild(canvas, view, j);
            default:
                return super.drawChild(canvas, view, j);
        }
    }

    @Override
    public final void onLayout(boolean r19, int r20, int r21, int r22, int r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uy0.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        float f;
        int i4;
        tu3 tu3Var;
        a aVar;
        a aVar2;
        float f2;
        float f3;
        a aVar3;
        a aVar4;
        float f4;
        int i5;
        float f5;
        byte b = this.m0;
        Object obj = this.o0;
        int i6 = 0;
        switch (b) {
            case 0:
                zy0 zy0Var = (zy0) obj;
                zy0Var.m1 = View.MeasureSpec.getSize(i2);
                zy0Var.I0(i, i2);
                if (this.n0) {
                    i3 = View.MeasureSpec.makeMeasureSpec(zy0Var.m1, 1073741824);
                } else {
                    i3 = i2;
                }
                if (zy0Var.G1 != null) {
                    int size = View.MeasureSpec.getSize(i);
                    int size2 = View.MeasureSpec.getSize(i3);
                    setMeasuredDimension(size, size2);
                    tu3 tu3Var2 = zy0Var.G1;
                    if (tu3Var2 != null && !tu3Var2.N && gl.M(20.0f) >= 0) {
                        tu3 tu3Var3 = zy0Var.G1;
                        if (!tu3Var3.e && !tu3Var3.O) {
                            tu3Var3.k();
                        }
                    }
                    if (gl.M(20.0f) >= 0) {
                        if (!zy0Var.d && (tu3Var = zy0Var.G1) != null) {
                            i4 = tu3Var.getEmojiPadding();
                        } else {
                            i4 = 0;
                        }
                        if (!gl.E) {
                            size2 -= i4;
                            i3 = View.MeasureSpec.makeMeasureSpec(size2, 1073741824);
                        }
                    }
                    int i7 = i3;
                    int i8 = size2;
                    int childCount = getChildCount();
                    while (i6 < childCount) {
                        View childAt = getChildAt(i6);
                        if (childAt != null && childAt.getVisibility() != 8) {
                            tu3 tu3Var4 = zy0Var.G1;
                            if (tu3Var4 != null && tu3Var4.n(childAt)) {
                                if (!gl.E && !gl.P1()) {
                                    childAt.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, 1073741824));
                                } else if (gl.P1()) {
                                    int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, 1073741824);
                                    if (gl.P1()) {
                                        f = 200.0f;
                                    } else {
                                        f = 320.0f;
                                    }
                                    childAt.measure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(Math.min(gl.M(f), getPaddingTop() + (i8 - gl.m)), 1073741824));
                                } else {
                                    childAt.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(getPaddingTop() + (i8 - gl.m), 1073741824));
                                }
                            } else {
                                measureChildWithMargins(childAt, i, 0, i7, 0);
                            }
                        }
                        i6++;
                    }
                    return;
                }
                super.onMeasure(i, i3);
                return;
            case 1:
                int size3 = View.MeasureSpec.getSize(i);
                int size4 = View.MeasureSpec.getSize(i2);
                setMeasuredDimension(size3, size4);
                int paddingTop = size4 - getPaddingTop();
                ui1 ui1Var = (ui1) obj;
                aVar = ((e) ui1Var).actionBar;
                measureChildWithMargins(aVar, i, 0, i2, 0);
                if (Q() > gl.M(20.0f)) {
                    this.n0 = true;
                    ui1Var.d.k();
                    this.n0 = false;
                }
                int childCount2 = getChildCount();
                while (i6 < childCount2) {
                    View childAt2 = getChildAt(i6);
                    if (childAt2 != null && childAt2.getVisibility() != 8) {
                        aVar2 = ((e) ui1Var).actionBar;
                        if (childAt2 != aVar2) {
                            tv3 tv3Var = ui1Var.d;
                            if (tv3Var != null && tv3Var.n(childAt2)) {
                                if (!gl.E && !gl.P1()) {
                                    childAt2.measure(View.MeasureSpec.makeMeasureSpec(size3, 1073741824), View.MeasureSpec.makeMeasureSpec(childAt2.getLayoutParams().height, 1073741824));
                                } else if (gl.P1()) {
                                    int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(size3, 1073741824);
                                    if (gl.P1()) {
                                        f2 = 200.0f;
                                    } else {
                                        f2 = 320.0f;
                                    }
                                    childAt2.measure(makeMeasureSpec2, View.MeasureSpec.makeMeasureSpec(Math.min(gl.M(f2), getPaddingTop() + (paddingTop - gl.m)), 1073741824));
                                } else {
                                    childAt2.measure(View.MeasureSpec.makeMeasureSpec(size3, 1073741824), View.MeasureSpec.makeMeasureSpec(getPaddingTop() + (paddingTop - gl.m), 1073741824));
                                }
                            } else {
                                measureChildWithMargins(childAt2, i, 0, i2, 0);
                            }
                        }
                    }
                    i6++;
                }
                return;
            case 2:
                int size5 = View.MeasureSpec.getSize(i);
                int size6 = View.MeasureSpec.getSize(i2);
                setMeasuredDimension(size5, size6);
                int paddingTop2 = size6 - getPaddingTop();
                ha2 ha2Var = (ha2) obj;
                measureChildWithMargins(ha2.Z(ha2Var), i, 0, i2, 0);
                if (Q() > gl.M(20.0f)) {
                    this.n0 = true;
                    ha2Var.w.k();
                    this.n0 = false;
                }
                int childCount3 = getChildCount();
                while (i6 < childCount3) {
                    View childAt3 = getChildAt(i6);
                    if (childAt3 != null && childAt3.getVisibility() != 8 && childAt3 != ha2.a0(ha2Var)) {
                        tv3 tv3Var2 = ha2Var.w;
                        if (tv3Var2 != null && tv3Var2.n(childAt3)) {
                            if (!gl.E && !gl.P1()) {
                                childAt3.measure(View.MeasureSpec.makeMeasureSpec(size5, 1073741824), View.MeasureSpec.makeMeasureSpec(childAt3.getLayoutParams().height, 1073741824));
                            } else if (gl.P1()) {
                                int makeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(size5, 1073741824);
                                if (gl.P1()) {
                                    f3 = 200.0f;
                                } else {
                                    f3 = 320.0f;
                                }
                                childAt3.measure(makeMeasureSpec3, View.MeasureSpec.makeMeasureSpec(Math.min(gl.M(f3), getPaddingTop() + (paddingTop2 - gl.m)), 1073741824));
                            } else {
                                childAt3.measure(View.MeasureSpec.makeMeasureSpec(size5, 1073741824), View.MeasureSpec.makeMeasureSpec(getPaddingTop() + (paddingTop2 - gl.m), 1073741824));
                            }
                        } else {
                            measureChildWithMargins(childAt3, i, 0, i2, 0);
                        }
                    }
                    i6++;
                }
                return;
            case 3:
                int size7 = View.MeasureSpec.getSize(i);
                int size8 = View.MeasureSpec.getSize(i2);
                setMeasuredDimension(size7, size8);
                int paddingTop3 = size8 - getPaddingTop();
                xf5 xf5Var = (xf5) obj;
                aVar3 = ((e) xf5Var).actionBar;
                measureChildWithMargins(aVar3, i, 0, i2, 0);
                if (Q() > gl.M(20.0f)) {
                    tv3 tv3Var3 = xf5Var.c;
                    if (!tv3Var3.e) {
                        this.n0 = true;
                        tv3Var3.k();
                        this.n0 = false;
                    }
                }
                int childCount4 = getChildCount();
                while (i6 < childCount4) {
                    View childAt4 = getChildAt(i6);
                    if (childAt4 != null && childAt4.getVisibility() != 8) {
                        aVar4 = ((e) xf5Var).actionBar;
                        if (childAt4 != aVar4) {
                            tv3 tv3Var4 = xf5Var.c;
                            if (tv3Var4 != null && tv3Var4.n(childAt4)) {
                                if (!gl.E && !gl.P1()) {
                                    childAt4.measure(View.MeasureSpec.makeMeasureSpec(size7, 1073741824), View.MeasureSpec.makeMeasureSpec(childAt4.getLayoutParams().height, 1073741824));
                                } else if (gl.P1()) {
                                    int makeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(size7, 1073741824);
                                    if (gl.P1()) {
                                        f4 = 200.0f;
                                    } else {
                                        f4 = 320.0f;
                                    }
                                    childAt4.measure(makeMeasureSpec4, View.MeasureSpec.makeMeasureSpec(Math.min(gl.M(f4), getPaddingTop() + (paddingTop3 - gl.m)), 1073741824));
                                } else {
                                    childAt4.measure(View.MeasureSpec.makeMeasureSpec(size7, 1073741824), View.MeasureSpec.makeMeasureSpec(getPaddingTop() + (paddingTop3 - gl.m), 1073741824));
                                }
                            } else {
                                measureChildWithMargins(childAt4, i, 0, i2, 0);
                            }
                        }
                    }
                    i6++;
                }
                return;
            default:
                int size9 = View.MeasureSpec.getSize(i);
                int size10 = View.MeasureSpec.getSize(i2);
                setMeasuredDimension(size9, size10);
                int paddingTop4 = size10 - getPaddingTop();
                mm8 mm8Var = (mm8) obj;
                int i9 = i;
                measureChildWithMargins(mm8.e0(mm8Var), i9, 0, i2, 0);
                int Q = Q();
                if (Q > gl.M(20.0f) && !mm8Var.Q && !mm8Var.C0) {
                    this.n0 = true;
                    mm8Var.n0();
                    this.n0 = false;
                }
                if (Q <= gl.M(20.0f) && !gl.E && !gl.P1()) {
                    i5 = mm8Var.W;
                } else {
                    i5 = 0;
                }
                if (Q > gl.M(20.0f) && mm8Var.C0) {
                    i5 = gl.M(120.0f);
                }
                int i10 = i5;
                int childCount5 = getChildCount();
                while (i6 < childCount5) {
                    View childAt5 = getChildAt(i6);
                    if (childAt5 != null && childAt5.getVisibility() != 8 && childAt5 != mm8.f0(mm8Var)) {
                        w34 w34Var = mm8Var.S;
                        if (w34Var != null && w34Var == childAt5) {
                            if (!gl.E && !gl.P1()) {
                                childAt5.measure(View.MeasureSpec.makeMeasureSpec(size9, 1073741824), View.MeasureSpec.makeMeasureSpec(childAt5.getLayoutParams().height, 1073741824));
                            } else if (gl.P1()) {
                                int makeMeasureSpec5 = View.MeasureSpec.makeMeasureSpec(size9, 1073741824);
                                if (gl.P1()) {
                                    f5 = 200.0f;
                                } else {
                                    f5 = 320.0f;
                                }
                                childAt5.measure(makeMeasureSpec5, View.MeasureSpec.makeMeasureSpec(Math.min(gl.M(f5), getPaddingTop() + (paddingTop4 - gl.m)), 1073741824));
                            } else {
                                childAt5.measure(View.MeasureSpec.makeMeasureSpec(size9, 1073741824), View.MeasureSpec.makeMeasureSpec(getPaddingTop() + (paddingTop4 - gl.m), 1073741824));
                            }
                        } else if (mm8Var.c == childAt5) {
                            childAt5.measure(i9, View.MeasureSpec.makeMeasureSpec(paddingTop4 - i10, 1073741824));
                        } else {
                            measureChildWithMargins(childAt5, i9, 0, i2, 0);
                        }
                    }
                    i6++;
                    i9 = i;
                }
                return;
        }
    }

    @Override
    public final void requestLayout() {
        switch (this.m0) {
            case 1:
                if (!this.n0) {
                    super.requestLayout();
                    return;
                }
                return;
            case 2:
                if (!this.n0) {
                    super.requestLayout();
                    return;
                }
                return;
            case 3:
                if (!this.n0) {
                    super.requestLayout();
                    return;
                }
                return;
            case 4:
                if (!this.n0) {
                    super.requestLayout();
                    return;
                }
                return;
            default:
                super.requestLayout();
                return;
        }
    }

    public uy0(e eVar, Context context, byte b) {
        super(context, null);
        this.m0 = b;
        this.o0 = eVar;
    }
}
