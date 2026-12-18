package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.ActionBar.e;
public final class f01 extends l4b {
    public final byte a0;
    public boolean b0;
    public final Object c0;

    public f01(k01 k01Var, Context context, boolean z, boolean z2) {
        super(context, null);
        this.a0 = (byte) 0;
        this.c0 = k01Var;
        this.b0 = z;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a0) {
            case 0:
                k01 k01Var = (k01) this.c0;
                k01Var.M0(canvas, this);
                super.dispatchDraw(canvas);
                k01Var.L0(canvas, this);
                return;
            default:
                super.dispatchDraw(canvas);
                return;
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        switch (this.a0) {
            case 0:
                k01 k01Var = (k01) this.c0;
                if (motionEvent.getAction() == 0 && motionEvent.getY() < k01Var.t0.getBounds().top) {
                    k01Var.dismiss();
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        switch (this.a0) {
            case 0:
                return super.drawChild(canvas, view, j);
            default:
                return super.drawChild(canvas, view, j);
        }
    }

    @Override
    public final void onLayout(boolean r20, int r21, int r22, int r23, int r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f01.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        float f;
        int i4;
        zy3 zy3Var;
        z2b z2bVar;
        z2b z2bVar2;
        float f2;
        float f3;
        z2b z2bVar3;
        z2b z2bVar4;
        float f4;
        int i5;
        float f5;
        byte b = this.a0;
        Object obj = this.c0;
        int i6 = 0;
        switch (b) {
            case 0:
                k01 k01Var = (k01) obj;
                k01Var.p1 = View.MeasureSpec.getSize(i2);
                k01Var.I0(i, i2);
                if (this.b0) {
                    i3 = View.MeasureSpec.makeMeasureSpec(k01Var.p1, 1073741824);
                } else {
                    i3 = i2;
                }
                if (k01Var.J1 != null) {
                    int size = View.MeasureSpec.getSize(i);
                    int size2 = View.MeasureSpec.getSize(i3);
                    setMeasuredDimension(size, size2);
                    zy3 zy3Var2 = k01Var.J1;
                    if (zy3Var2 != null && !zy3Var2.Q && cm.M(20.0f) >= 0) {
                        zy3 zy3Var3 = k01Var.J1;
                        if (!zy3Var3.e && !zy3Var3.R) {
                            zy3Var3.k();
                        }
                    }
                    if (cm.M(20.0f) >= 0) {
                        if (!k01Var.d && (zy3Var = k01Var.J1) != null) {
                            i4 = zy3Var.getEmojiPadding();
                        } else {
                            i4 = 0;
                        }
                        if (!cm.E) {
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
                            zy3 zy3Var4 = k01Var.J1;
                            if (zy3Var4 != null && zy3Var4.n(childAt)) {
                                if (!cm.E && !cm.R1()) {
                                    childAt.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, 1073741824));
                                } else if (cm.R1()) {
                                    int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, 1073741824);
                                    if (cm.R1()) {
                                        f = 200.0f;
                                    } else {
                                        f = 320.0f;
                                    }
                                    childAt.measure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(Math.min(cm.M(f), getPaddingTop() + (i8 - cm.m)), 1073741824));
                                } else {
                                    childAt.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(getPaddingTop() + (i8 - cm.m), 1073741824));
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
                mk1 mk1Var = (mk1) obj;
                z2bVar = ((e) mk1Var).simpleActionBar;
                measureChildWithMargins(z2bVar, i, 0, i2, 0);
                if (J() > cm.M(20.0f)) {
                    this.b0 = true;
                    mk1Var.c.k();
                    this.b0 = false;
                }
                int childCount2 = getChildCount();
                while (i6 < childCount2) {
                    View childAt2 = getChildAt(i6);
                    if (childAt2 != null && childAt2.getVisibility() != 8) {
                        z2bVar2 = ((e) mk1Var).simpleActionBar;
                        if (childAt2 != z2bVar2) {
                            kk1 kk1Var = mk1Var.c;
                            if (kk1Var != null && kk1Var.n(childAt2)) {
                                if (!cm.E && !cm.R1()) {
                                    childAt2.measure(View.MeasureSpec.makeMeasureSpec(size3, 1073741824), View.MeasureSpec.makeMeasureSpec(childAt2.getLayoutParams().height, 1073741824));
                                } else if (cm.R1()) {
                                    int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(size3, 1073741824);
                                    if (cm.R1()) {
                                        f2 = 200.0f;
                                    } else {
                                        f2 = 320.0f;
                                    }
                                    childAt2.measure(makeMeasureSpec2, View.MeasureSpec.makeMeasureSpec(Math.min(cm.M(f2), getPaddingTop() + (paddingTop - cm.m)), 1073741824));
                                } else {
                                    childAt2.measure(View.MeasureSpec.makeMeasureSpec(size3, 1073741824), View.MeasureSpec.makeMeasureSpec(getPaddingTop() + (paddingTop - cm.m), 1073741824));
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
                ic2 ic2Var = (ic2) obj;
                measureChildWithMargins(ic2.g0(ic2Var), i, 0, i2, 0);
                if (J() > cm.M(20.0f)) {
                    this.b0 = true;
                    ic2Var.w.k();
                    this.b0 = false;
                }
                int childCount3 = getChildCount();
                while (i6 < childCount3) {
                    View childAt3 = getChildAt(i6);
                    if (childAt3 != null && childAt3.getVisibility() != 8 && childAt3 != ic2.h0(ic2Var)) {
                        yz3 yz3Var = ic2Var.w;
                        if (yz3Var != null && yz3Var.n(childAt3)) {
                            if (!cm.E && !cm.R1()) {
                                childAt3.measure(View.MeasureSpec.makeMeasureSpec(size5, 1073741824), View.MeasureSpec.makeMeasureSpec(childAt3.getLayoutParams().height, 1073741824));
                            } else if (cm.R1()) {
                                int makeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(size5, 1073741824);
                                if (cm.R1()) {
                                    f3 = 200.0f;
                                } else {
                                    f3 = 320.0f;
                                }
                                childAt3.measure(makeMeasureSpec3, View.MeasureSpec.makeMeasureSpec(Math.min(cm.M(f3), getPaddingTop() + (paddingTop2 - cm.m)), 1073741824));
                            } else {
                                childAt3.measure(View.MeasureSpec.makeMeasureSpec(size5, 1073741824), View.MeasureSpec.makeMeasureSpec(getPaddingTop() + (paddingTop2 - cm.m), 1073741824));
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
                co5 co5Var = (co5) obj;
                z2bVar3 = ((e) co5Var).simpleActionBar;
                measureChildWithMargins(z2bVar3, i, 0, i2, 0);
                if (J() > cm.M(20.0f)) {
                    kk1 kk1Var2 = co5Var.c;
                    if (!kk1Var2.e) {
                        this.b0 = true;
                        kk1Var2.k();
                        this.b0 = false;
                    }
                }
                int childCount4 = getChildCount();
                while (i6 < childCount4) {
                    View childAt4 = getChildAt(i6);
                    if (childAt4 != null && childAt4.getVisibility() != 8) {
                        z2bVar4 = ((e) co5Var).simpleActionBar;
                        if (childAt4 != z2bVar4) {
                            kk1 kk1Var3 = co5Var.c;
                            if (kk1Var3 != null && kk1Var3.n(childAt4)) {
                                if (!cm.E && !cm.R1()) {
                                    childAt4.measure(View.MeasureSpec.makeMeasureSpec(size7, 1073741824), View.MeasureSpec.makeMeasureSpec(childAt4.getLayoutParams().height, 1073741824));
                                } else if (cm.R1()) {
                                    int makeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(size7, 1073741824);
                                    if (cm.R1()) {
                                        f4 = 200.0f;
                                    } else {
                                        f4 = 320.0f;
                                    }
                                    childAt4.measure(makeMeasureSpec4, View.MeasureSpec.makeMeasureSpec(Math.min(cm.M(f4), getPaddingTop() + (paddingTop3 - cm.m)), 1073741824));
                                } else {
                                    childAt4.measure(View.MeasureSpec.makeMeasureSpec(size7, 1073741824), View.MeasureSpec.makeMeasureSpec(getPaddingTop() + (paddingTop3 - cm.m), 1073741824));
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
                kx8 kx8Var = (kx8) obj;
                int i9 = i;
                measureChildWithMargins(kx8.l0(kx8Var), i9, 0, i2, 0);
                int J = J();
                if (J > cm.M(20.0f) && !kx8Var.T && !kx8Var.F0) {
                    this.b0 = true;
                    kx8Var.u0();
                    this.b0 = false;
                }
                if (J <= cm.M(20.0f) && !cm.E && !cm.R1()) {
                    i5 = kx8Var.Z;
                } else {
                    i5 = 0;
                }
                if (J > cm.M(20.0f) && kx8Var.F0) {
                    i5 = cm.M(120.0f);
                }
                int i10 = i5;
                int childCount5 = getChildCount();
                while (i6 < childCount5) {
                    View childAt5 = getChildAt(i6);
                    if (childAt5 != null && childAt5.getVisibility() != 8 && childAt5 != kx8.m0(kx8Var)) {
                        i84 i84Var = kx8Var.V;
                        if (i84Var != null && i84Var == childAt5) {
                            if (!cm.E && !cm.R1()) {
                                childAt5.measure(View.MeasureSpec.makeMeasureSpec(size9, 1073741824), View.MeasureSpec.makeMeasureSpec(childAt5.getLayoutParams().height, 1073741824));
                            } else if (cm.R1()) {
                                int makeMeasureSpec5 = View.MeasureSpec.makeMeasureSpec(size9, 1073741824);
                                if (cm.R1()) {
                                    f5 = 200.0f;
                                } else {
                                    f5 = 320.0f;
                                }
                                childAt5.measure(makeMeasureSpec5, View.MeasureSpec.makeMeasureSpec(Math.min(cm.M(f5), getPaddingTop() + (paddingTop4 - cm.m)), 1073741824));
                            } else {
                                childAt5.measure(View.MeasureSpec.makeMeasureSpec(size9, 1073741824), View.MeasureSpec.makeMeasureSpec(getPaddingTop() + (paddingTop4 - cm.m), 1073741824));
                            }
                        } else if (kx8Var.c == childAt5) {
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
        switch (this.a0) {
            case 1:
                if (!this.b0) {
                    super.requestLayout();
                    return;
                }
                return;
            case 2:
                if (!this.b0) {
                    super.requestLayout();
                    return;
                }
                return;
            case 3:
                if (!this.b0) {
                    super.requestLayout();
                    return;
                }
                return;
            case 4:
                if (!this.b0) {
                    super.requestLayout();
                    return;
                }
                return;
            default:
                super.requestLayout();
                return;
        }
    }

    public f01(e eVar, Context context, byte b) {
        super(context, null);
        this.a0 = b;
        this.c0 = eVar;
    }
}
