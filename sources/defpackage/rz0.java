package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.ActionBar.e;
public final class rz0 extends bva {
    public final byte T;
    public boolean U;
    public final Object V;

    public rz0(wz0 wz0Var, Context context, boolean z, boolean z2) {
        super(context, null);
        this.T = (byte) 0;
        this.V = wz0Var;
        this.U = z;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.T) {
            case 0:
                wz0 wz0Var = (wz0) this.V;
                wz0Var.M0(canvas, this);
                super.dispatchDraw(canvas);
                wz0Var.L0(canvas, this);
                return;
            default:
                super.dispatchDraw(canvas);
                return;
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        switch (this.T) {
            case 0:
                wz0 wz0Var = (wz0) this.V;
                if (motionEvent.getAction() == 0 && motionEvent.getY() < wz0Var.q0.getBounds().top) {
                    wz0Var.dismiss();
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        switch (this.T) {
            case 0:
                return super.drawChild(canvas, view, j);
            default:
                return super.drawChild(canvas, view, j);
        }
    }

    @Override
    public final void onLayout(boolean r19, int r20, int r21, int r22, int r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rz0.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        float f;
        int i4;
        vv3 vv3Var;
        qta qtaVar;
        qta qtaVar2;
        float f2;
        float f3;
        qta qtaVar3;
        qta qtaVar4;
        float f4;
        int i5;
        float f5;
        byte b = this.T;
        Object obj = this.V;
        int i6 = 0;
        switch (b) {
            case 0:
                wz0 wz0Var = (wz0) obj;
                wz0Var.m1 = View.MeasureSpec.getSize(i2);
                wz0Var.I0(i, i2);
                if (this.U) {
                    i3 = View.MeasureSpec.makeMeasureSpec(wz0Var.m1, 1073741824);
                } else {
                    i3 = i2;
                }
                if (wz0Var.G1 != null) {
                    int size = View.MeasureSpec.getSize(i);
                    int size2 = View.MeasureSpec.getSize(i3);
                    setMeasuredDimension(size, size2);
                    vv3 vv3Var2 = wz0Var.G1;
                    if (vv3Var2 != null && !vv3Var2.N && am.M(20.0f) >= 0) {
                        vv3 vv3Var3 = wz0Var.G1;
                        if (!vv3Var3.e && !vv3Var3.O) {
                            vv3Var3.k();
                        }
                    }
                    if (am.M(20.0f) >= 0) {
                        if (!wz0Var.d && (vv3Var = wz0Var.G1) != null) {
                            i4 = vv3Var.getEmojiPadding();
                        } else {
                            i4 = 0;
                        }
                        if (!am.E) {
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
                            vv3 vv3Var4 = wz0Var.G1;
                            if (vv3Var4 != null && vv3Var4.n(childAt)) {
                                if (!am.E && !am.R1()) {
                                    childAt.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, 1073741824));
                                } else if (am.R1()) {
                                    int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, 1073741824);
                                    if (am.R1()) {
                                        f = 200.0f;
                                    } else {
                                        f = 320.0f;
                                    }
                                    childAt.measure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(Math.min(am.M(f), getPaddingTop() + (i8 - am.m)), 1073741824));
                                } else {
                                    childAt.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(getPaddingTop() + (i8 - am.m), 1073741824));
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
                pj1 pj1Var = (pj1) obj;
                qtaVar = ((e) pj1Var).simpleActionBar;
                measureChildWithMargins(qtaVar, i, 0, i2, 0);
                if (J() > am.M(20.0f)) {
                    this.U = true;
                    pj1Var.c.k();
                    this.U = false;
                }
                int childCount2 = getChildCount();
                while (i6 < childCount2) {
                    View childAt2 = getChildAt(i6);
                    if (childAt2 != null && childAt2.getVisibility() != 8) {
                        qtaVar2 = ((e) pj1Var).simpleActionBar;
                        if (childAt2 != qtaVar2) {
                            nj1 nj1Var = pj1Var.c;
                            if (nj1Var != null && nj1Var.n(childAt2)) {
                                if (!am.E && !am.R1()) {
                                    childAt2.measure(View.MeasureSpec.makeMeasureSpec(size3, 1073741824), View.MeasureSpec.makeMeasureSpec(childAt2.getLayoutParams().height, 1073741824));
                                } else if (am.R1()) {
                                    int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(size3, 1073741824);
                                    if (am.R1()) {
                                        f2 = 200.0f;
                                    } else {
                                        f2 = 320.0f;
                                    }
                                    childAt2.measure(makeMeasureSpec2, View.MeasureSpec.makeMeasureSpec(Math.min(am.M(f2), getPaddingTop() + (paddingTop - am.m)), 1073741824));
                                } else {
                                    childAt2.measure(View.MeasureSpec.makeMeasureSpec(size3, 1073741824), View.MeasureSpec.makeMeasureSpec(getPaddingTop() + (paddingTop - am.m), 1073741824));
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
                cb2 cb2Var = (cb2) obj;
                measureChildWithMargins(cb2.a0(cb2Var), i, 0, i2, 0);
                if (J() > am.M(20.0f)) {
                    this.U = true;
                    cb2Var.w.k();
                    this.U = false;
                }
                int childCount3 = getChildCount();
                while (i6 < childCount3) {
                    View childAt3 = getChildAt(i6);
                    if (childAt3 != null && childAt3.getVisibility() != 8 && childAt3 != cb2.b0(cb2Var)) {
                        vw3 vw3Var = cb2Var.w;
                        if (vw3Var != null && vw3Var.n(childAt3)) {
                            if (!am.E && !am.R1()) {
                                childAt3.measure(View.MeasureSpec.makeMeasureSpec(size5, 1073741824), View.MeasureSpec.makeMeasureSpec(childAt3.getLayoutParams().height, 1073741824));
                            } else if (am.R1()) {
                                int makeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(size5, 1073741824);
                                if (am.R1()) {
                                    f3 = 200.0f;
                                } else {
                                    f3 = 320.0f;
                                }
                                childAt3.measure(makeMeasureSpec3, View.MeasureSpec.makeMeasureSpec(Math.min(am.M(f3), getPaddingTop() + (paddingTop2 - am.m)), 1073741824));
                            } else {
                                childAt3.measure(View.MeasureSpec.makeMeasureSpec(size5, 1073741824), View.MeasureSpec.makeMeasureSpec(getPaddingTop() + (paddingTop2 - am.m), 1073741824));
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
                ji5 ji5Var = (ji5) obj;
                qtaVar3 = ((e) ji5Var).simpleActionBar;
                measureChildWithMargins(qtaVar3, i, 0, i2, 0);
                if (J() > am.M(20.0f)) {
                    nj1 nj1Var2 = ji5Var.c;
                    if (!nj1Var2.e) {
                        this.U = true;
                        nj1Var2.k();
                        this.U = false;
                    }
                }
                int childCount4 = getChildCount();
                while (i6 < childCount4) {
                    View childAt4 = getChildAt(i6);
                    if (childAt4 != null && childAt4.getVisibility() != 8) {
                        qtaVar4 = ((e) ji5Var).simpleActionBar;
                        if (childAt4 != qtaVar4) {
                            nj1 nj1Var3 = ji5Var.c;
                            if (nj1Var3 != null && nj1Var3.n(childAt4)) {
                                if (!am.E && !am.R1()) {
                                    childAt4.measure(View.MeasureSpec.makeMeasureSpec(size7, 1073741824), View.MeasureSpec.makeMeasureSpec(childAt4.getLayoutParams().height, 1073741824));
                                } else if (am.R1()) {
                                    int makeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(size7, 1073741824);
                                    if (am.R1()) {
                                        f4 = 200.0f;
                                    } else {
                                        f4 = 320.0f;
                                    }
                                    childAt4.measure(makeMeasureSpec4, View.MeasureSpec.makeMeasureSpec(Math.min(am.M(f4), getPaddingTop() + (paddingTop3 - am.m)), 1073741824));
                                } else {
                                    childAt4.measure(View.MeasureSpec.makeMeasureSpec(size7, 1073741824), View.MeasureSpec.makeMeasureSpec(getPaddingTop() + (paddingTop3 - am.m), 1073741824));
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
                np8 np8Var = (np8) obj;
                int i9 = i;
                measureChildWithMargins(np8.f0(np8Var), i9, 0, i2, 0);
                int J = J();
                if (J > am.M(20.0f) && !np8Var.Q && !np8Var.C0) {
                    this.U = true;
                    np8Var.o0();
                    this.U = false;
                }
                if (J <= am.M(20.0f) && !am.E && !am.R1()) {
                    i5 = np8Var.W;
                } else {
                    i5 = 0;
                }
                if (J > am.M(20.0f) && np8Var.C0) {
                    i5 = am.M(120.0f);
                }
                int i10 = i5;
                int childCount5 = getChildCount();
                while (i6 < childCount5) {
                    View childAt5 = getChildAt(i6);
                    if (childAt5 != null && childAt5.getVisibility() != 8 && childAt5 != np8.g0(np8Var)) {
                        y44 y44Var = np8Var.S;
                        if (y44Var != null && y44Var == childAt5) {
                            if (!am.E && !am.R1()) {
                                childAt5.measure(View.MeasureSpec.makeMeasureSpec(size9, 1073741824), View.MeasureSpec.makeMeasureSpec(childAt5.getLayoutParams().height, 1073741824));
                            } else if (am.R1()) {
                                int makeMeasureSpec5 = View.MeasureSpec.makeMeasureSpec(size9, 1073741824);
                                if (am.R1()) {
                                    f5 = 200.0f;
                                } else {
                                    f5 = 320.0f;
                                }
                                childAt5.measure(makeMeasureSpec5, View.MeasureSpec.makeMeasureSpec(Math.min(am.M(f5), getPaddingTop() + (paddingTop4 - am.m)), 1073741824));
                            } else {
                                childAt5.measure(View.MeasureSpec.makeMeasureSpec(size9, 1073741824), View.MeasureSpec.makeMeasureSpec(getPaddingTop() + (paddingTop4 - am.m), 1073741824));
                            }
                        } else if (np8Var.c == childAt5) {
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
        switch (this.T) {
            case 1:
                if (!this.U) {
                    super.requestLayout();
                    return;
                }
                return;
            case 2:
                if (!this.U) {
                    super.requestLayout();
                    return;
                }
                return;
            case 3:
                if (!this.U) {
                    super.requestLayout();
                    return;
                }
                return;
            case 4:
                if (!this.U) {
                    super.requestLayout();
                    return;
                }
                return;
            default:
                super.requestLayout();
                return;
        }
    }

    public rz0(e eVar, Context context, byte b) {
        super(context, null);
        this.T = b;
        this.V = eVar;
    }
}
