package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.ActionBar.e;
public final class oz0 extends cqa {
    public final byte a0;
    public boolean b0;
    public final Object c0;

    public oz0(sz0 sz0Var, Context context, boolean z, boolean z2) {
        super(context, null);
        this.a0 = (byte) 0;
        this.c0 = sz0Var;
        this.b0 = z;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a0) {
            case 0:
                sz0 sz0Var = (sz0) this.c0;
                sz0Var.N0(canvas, this);
                super.dispatchDraw(canvas);
                sz0Var.M0(canvas, this);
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
                sz0 sz0Var = (sz0) this.c0;
                if (motionEvent.getAction() == 0 && motionEvent.getY() < sz0Var.t0.getBounds().top) {
                    sz0Var.dismiss();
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oz0.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        float f;
        int i4;
        lv3 lv3Var;
        poa poaVar;
        poa poaVar2;
        float f2;
        float f3;
        poa poaVar3;
        poa poaVar4;
        float f4;
        int i5;
        float f5;
        byte b = this.a0;
        Object obj = this.c0;
        int i6 = 0;
        switch (b) {
            case 0:
                sz0 sz0Var = (sz0) obj;
                sz0Var.p1 = View.MeasureSpec.getSize(i2);
                sz0Var.J0(i, i2);
                if (this.b0) {
                    i3 = View.MeasureSpec.makeMeasureSpec(sz0Var.p1, 1073741824);
                } else {
                    i3 = i2;
                }
                if (sz0Var.J1 != null) {
                    int size = View.MeasureSpec.getSize(i);
                    int size2 = View.MeasureSpec.getSize(i3);
                    setMeasuredDimension(size, size2);
                    lv3 lv3Var2 = sz0Var.J1;
                    if (lv3Var2 != null && !lv3Var2.Q && pm.M(20.0f) >= 0) {
                        lv3 lv3Var3 = sz0Var.J1;
                        if (!lv3Var3.e && !lv3Var3.R) {
                            lv3Var3.k();
                        }
                    }
                    if (pm.M(20.0f) >= 0) {
                        if (!sz0Var.d && (lv3Var = sz0Var.J1) != null) {
                            i4 = lv3Var.getEmojiPadding();
                        } else {
                            i4 = 0;
                        }
                        if (!pm.E) {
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
                            lv3 lv3Var4 = sz0Var.J1;
                            if (lv3Var4 != null && lv3Var4.n(childAt)) {
                                if (!pm.E && !pm.S1()) {
                                    childAt.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, 1073741824));
                                } else if (pm.S1()) {
                                    int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, 1073741824);
                                    if (pm.S1()) {
                                        f = 200.0f;
                                    } else {
                                        f = 320.0f;
                                    }
                                    childAt.measure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(Math.min(pm.M(f), getPaddingTop() + (i8 - pm.m)), 1073741824));
                                } else {
                                    childAt.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(getPaddingTop() + (i8 - pm.m), 1073741824));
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
                ej1 ej1Var = (ej1) obj;
                poaVar = ((e) ej1Var).simpleActionBar;
                measureChildWithMargins(poaVar, i, 0, i2, 0);
                if (J() > pm.M(20.0f)) {
                    this.b0 = true;
                    ej1Var.c.k();
                    this.b0 = false;
                }
                int childCount2 = getChildCount();
                while (i6 < childCount2) {
                    View childAt2 = getChildAt(i6);
                    if (childAt2 != null && childAt2.getVisibility() != 8) {
                        poaVar2 = ((e) ej1Var).simpleActionBar;
                        if (childAt2 != poaVar2) {
                            cj1 cj1Var = ej1Var.c;
                            if (cj1Var != null && cj1Var.n(childAt2)) {
                                if (!pm.E && !pm.S1()) {
                                    childAt2.measure(View.MeasureSpec.makeMeasureSpec(size3, 1073741824), View.MeasureSpec.makeMeasureSpec(childAt2.getLayoutParams().height, 1073741824));
                                } else if (pm.S1()) {
                                    int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(size3, 1073741824);
                                    if (pm.S1()) {
                                        f2 = 200.0f;
                                    } else {
                                        f2 = 320.0f;
                                    }
                                    childAt2.measure(makeMeasureSpec2, View.MeasureSpec.makeMeasureSpec(Math.min(pm.M(f2), getPaddingTop() + (paddingTop - pm.m)), 1073741824));
                                } else {
                                    childAt2.measure(View.MeasureSpec.makeMeasureSpec(size3, 1073741824), View.MeasureSpec.makeMeasureSpec(getPaddingTop() + (paddingTop - pm.m), 1073741824));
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
                u92 u92Var = (u92) obj;
                measureChildWithMargins(u92.e0(u92Var), i, 0, i2, 0);
                if (J() > pm.M(20.0f)) {
                    this.b0 = true;
                    u92Var.w.k();
                    this.b0 = false;
                }
                int childCount3 = getChildCount();
                while (i6 < childCount3) {
                    View childAt3 = getChildAt(i6);
                    if (childAt3 != null && childAt3.getVisibility() != 8 && childAt3 != u92.f0(u92Var)) {
                        jw3 jw3Var = u92Var.w;
                        if (jw3Var != null && jw3Var.n(childAt3)) {
                            if (!pm.E && !pm.S1()) {
                                childAt3.measure(View.MeasureSpec.makeMeasureSpec(size5, 1073741824), View.MeasureSpec.makeMeasureSpec(childAt3.getLayoutParams().height, 1073741824));
                            } else if (pm.S1()) {
                                int makeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(size5, 1073741824);
                                if (pm.S1()) {
                                    f3 = 200.0f;
                                } else {
                                    f3 = 320.0f;
                                }
                                childAt3.measure(makeMeasureSpec3, View.MeasureSpec.makeMeasureSpec(Math.min(pm.M(f3), getPaddingTop() + (paddingTop2 - pm.m)), 1073741824));
                            } else {
                                childAt3.measure(View.MeasureSpec.makeMeasureSpec(size5, 1073741824), View.MeasureSpec.makeMeasureSpec(getPaddingTop() + (paddingTop2 - pm.m), 1073741824));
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
                qg5 qg5Var = (qg5) obj;
                poaVar3 = ((e) qg5Var).simpleActionBar;
                measureChildWithMargins(poaVar3, i, 0, i2, 0);
                if (J() > pm.M(20.0f)) {
                    cj1 cj1Var2 = qg5Var.c;
                    if (!cj1Var2.e) {
                        this.b0 = true;
                        cj1Var2.k();
                        this.b0 = false;
                    }
                }
                int childCount4 = getChildCount();
                while (i6 < childCount4) {
                    View childAt4 = getChildAt(i6);
                    if (childAt4 != null && childAt4.getVisibility() != 8) {
                        poaVar4 = ((e) qg5Var).simpleActionBar;
                        if (childAt4 != poaVar4) {
                            cj1 cj1Var3 = qg5Var.c;
                            if (cj1Var3 != null && cj1Var3.n(childAt4)) {
                                if (!pm.E && !pm.S1()) {
                                    childAt4.measure(View.MeasureSpec.makeMeasureSpec(size7, 1073741824), View.MeasureSpec.makeMeasureSpec(childAt4.getLayoutParams().height, 1073741824));
                                } else if (pm.S1()) {
                                    int makeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(size7, 1073741824);
                                    if (pm.S1()) {
                                        f4 = 200.0f;
                                    } else {
                                        f4 = 320.0f;
                                    }
                                    childAt4.measure(makeMeasureSpec4, View.MeasureSpec.makeMeasureSpec(Math.min(pm.M(f4), getPaddingTop() + (paddingTop3 - pm.m)), 1073741824));
                                } else {
                                    childAt4.measure(View.MeasureSpec.makeMeasureSpec(size7, 1073741824), View.MeasureSpec.makeMeasureSpec(getPaddingTop() + (paddingTop3 - pm.m), 1073741824));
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
                fn8 fn8Var = (fn8) obj;
                int i9 = i;
                measureChildWithMargins(fn8.l0(fn8Var), i9, 0, i2, 0);
                int J = J();
                if (J > pm.M(20.0f) && !fn8Var.T && !fn8Var.F0) {
                    this.b0 = true;
                    fn8Var.u0();
                    this.b0 = false;
                }
                if (J <= pm.M(20.0f) && !pm.E && !pm.S1()) {
                    i5 = fn8Var.Z;
                } else {
                    i5 = 0;
                }
                if (J > pm.M(20.0f) && fn8Var.F0) {
                    i5 = pm.M(120.0f);
                }
                int i10 = i5;
                int childCount5 = getChildCount();
                while (i6 < childCount5) {
                    View childAt5 = getChildAt(i6);
                    if (childAt5 != null && childAt5.getVisibility() != 8 && childAt5 != fn8.m0(fn8Var)) {
                        w34 w34Var = fn8Var.V;
                        if (w34Var != null && w34Var == childAt5) {
                            if (!pm.E && !pm.S1()) {
                                childAt5.measure(View.MeasureSpec.makeMeasureSpec(size9, 1073741824), View.MeasureSpec.makeMeasureSpec(childAt5.getLayoutParams().height, 1073741824));
                            } else if (pm.S1()) {
                                int makeMeasureSpec5 = View.MeasureSpec.makeMeasureSpec(size9, 1073741824);
                                if (pm.S1()) {
                                    f5 = 200.0f;
                                } else {
                                    f5 = 320.0f;
                                }
                                childAt5.measure(makeMeasureSpec5, View.MeasureSpec.makeMeasureSpec(Math.min(pm.M(f5), getPaddingTop() + (paddingTop4 - pm.m)), 1073741824));
                            } else {
                                childAt5.measure(View.MeasureSpec.makeMeasureSpec(size9, 1073741824), View.MeasureSpec.makeMeasureSpec(getPaddingTop() + (paddingTop4 - pm.m), 1073741824));
                            }
                        } else if (fn8Var.c == childAt5) {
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

    public oz0(e eVar, Context context, byte b) {
        super(context, null);
        this.a0 = b;
        this.c0 = eVar;
    }
}
