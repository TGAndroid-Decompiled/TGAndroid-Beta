package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class hz0 extends bua {
    public final byte q0;
    public boolean r0;
    public final Object s0;

    public hz0(mz0 mz0Var, Context context, boolean z, boolean z2) {
        super(context, null);
        this.q0 = (byte) 0;
        this.s0 = mz0Var;
        this.r0 = z;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.q0) {
            case 0:
                mz0 mz0Var = (mz0) this.s0;
                mz0Var.M0(canvas, this);
                super.dispatchDraw(canvas);
                mz0Var.L0(canvas, this);
                return;
            default:
                super.dispatchDraw(canvas);
                return;
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        switch (this.q0) {
            case 0:
                mz0 mz0Var = (mz0) this.s0;
                if (motionEvent.getAction() == 0 && motionEvent.getY() < mz0Var.q0.getBounds().top) {
                    mz0Var.dismiss();
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        switch (this.q0) {
            case 0:
                return super.drawChild(canvas, view, j);
            default:
                return super.drawChild(canvas, view, j);
        }
    }

    @Override
    public final void onLayout(boolean r19, int r20, int r21, int r22, int r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hz0.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        float f;
        int i4;
        pv3 pv3Var;
        a aVar;
        a aVar2;
        float f2;
        float f3;
        a aVar3;
        a aVar4;
        float f4;
        int i5;
        float f5;
        byte b = this.q0;
        Object obj = this.s0;
        int i6 = 0;
        switch (b) {
            case 0:
                mz0 mz0Var = (mz0) obj;
                mz0Var.m1 = View.MeasureSpec.getSize(i2);
                mz0Var.I0(i, i2);
                if (this.r0) {
                    i3 = View.MeasureSpec.makeMeasureSpec(mz0Var.m1, 1073741824);
                } else {
                    i3 = i2;
                }
                if (mz0Var.G1 != null) {
                    int size = View.MeasureSpec.getSize(i);
                    int size2 = View.MeasureSpec.getSize(i3);
                    setMeasuredDimension(size, size2);
                    pv3 pv3Var2 = mz0Var.G1;
                    if (pv3Var2 != null && !pv3Var2.N && pl.M(20.0f) >= 0) {
                        pv3 pv3Var3 = mz0Var.G1;
                        if (!pv3Var3.e && !pv3Var3.O) {
                            pv3Var3.k();
                        }
                    }
                    if (pl.M(20.0f) >= 0) {
                        if (!mz0Var.d && (pv3Var = mz0Var.G1) != null) {
                            i4 = pv3Var.getEmojiPadding();
                        } else {
                            i4 = 0;
                        }
                        if (!pl.E) {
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
                            pv3 pv3Var4 = mz0Var.G1;
                            if (pv3Var4 != null && pv3Var4.n(childAt)) {
                                if (!pl.E && !pl.Q1()) {
                                    childAt.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, 1073741824));
                                } else if (pl.Q1()) {
                                    int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, 1073741824);
                                    if (pl.Q1()) {
                                        f = 200.0f;
                                    } else {
                                        f = 320.0f;
                                    }
                                    childAt.measure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(Math.min(pl.M(f), getPaddingTop() + (i8 - pl.m)), 1073741824));
                                } else {
                                    childAt.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(getPaddingTop() + (i8 - pl.m), 1073741824));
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
                hj1 hj1Var = (hj1) obj;
                aVar = ((e) hj1Var).actionBar;
                measureChildWithMargins(aVar, i, 0, i2, 0);
                if (R() > pl.M(20.0f)) {
                    this.r0 = true;
                    hj1Var.d.k();
                    this.r0 = false;
                }
                int childCount2 = getChildCount();
                while (i6 < childCount2) {
                    View childAt2 = getChildAt(i6);
                    if (childAt2 != null && childAt2.getVisibility() != 8) {
                        aVar2 = ((e) hj1Var).actionBar;
                        if (childAt2 != aVar2) {
                            pw3 pw3Var = hj1Var.d;
                            if (pw3Var != null && pw3Var.n(childAt2)) {
                                if (!pl.E && !pl.Q1()) {
                                    childAt2.measure(View.MeasureSpec.makeMeasureSpec(size3, 1073741824), View.MeasureSpec.makeMeasureSpec(childAt2.getLayoutParams().height, 1073741824));
                                } else if (pl.Q1()) {
                                    int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(size3, 1073741824);
                                    if (pl.Q1()) {
                                        f2 = 200.0f;
                                    } else {
                                        f2 = 320.0f;
                                    }
                                    childAt2.measure(makeMeasureSpec2, View.MeasureSpec.makeMeasureSpec(Math.min(pl.M(f2), getPaddingTop() + (paddingTop - pl.m)), 1073741824));
                                } else {
                                    childAt2.measure(View.MeasureSpec.makeMeasureSpec(size3, 1073741824), View.MeasureSpec.makeMeasureSpec(getPaddingTop() + (paddingTop - pl.m), 1073741824));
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
                ua2 ua2Var = (ua2) obj;
                measureChildWithMargins(ua2.Z(ua2Var), i, 0, i2, 0);
                if (R() > pl.M(20.0f)) {
                    this.r0 = true;
                    ua2Var.w.k();
                    this.r0 = false;
                }
                int childCount3 = getChildCount();
                while (i6 < childCount3) {
                    View childAt3 = getChildAt(i6);
                    if (childAt3 != null && childAt3.getVisibility() != 8 && childAt3 != ua2.a0(ua2Var)) {
                        pw3 pw3Var2 = ua2Var.w;
                        if (pw3Var2 != null && pw3Var2.n(childAt3)) {
                            if (!pl.E && !pl.Q1()) {
                                childAt3.measure(View.MeasureSpec.makeMeasureSpec(size5, 1073741824), View.MeasureSpec.makeMeasureSpec(childAt3.getLayoutParams().height, 1073741824));
                            } else if (pl.Q1()) {
                                int makeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(size5, 1073741824);
                                if (pl.Q1()) {
                                    f3 = 200.0f;
                                } else {
                                    f3 = 320.0f;
                                }
                                childAt3.measure(makeMeasureSpec3, View.MeasureSpec.makeMeasureSpec(Math.min(pl.M(f3), getPaddingTop() + (paddingTop2 - pl.m)), 1073741824));
                            } else {
                                childAt3.measure(View.MeasureSpec.makeMeasureSpec(size5, 1073741824), View.MeasureSpec.makeMeasureSpec(getPaddingTop() + (paddingTop2 - pl.m), 1073741824));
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
                ah5 ah5Var = (ah5) obj;
                aVar3 = ((e) ah5Var).actionBar;
                measureChildWithMargins(aVar3, i, 0, i2, 0);
                if (R() > pl.M(20.0f)) {
                    pw3 pw3Var3 = ah5Var.c;
                    if (!pw3Var3.e) {
                        this.r0 = true;
                        pw3Var3.k();
                        this.r0 = false;
                    }
                }
                int childCount4 = getChildCount();
                while (i6 < childCount4) {
                    View childAt4 = getChildAt(i6);
                    if (childAt4 != null && childAt4.getVisibility() != 8) {
                        aVar4 = ((e) ah5Var).actionBar;
                        if (childAt4 != aVar4) {
                            pw3 pw3Var4 = ah5Var.c;
                            if (pw3Var4 != null && pw3Var4.n(childAt4)) {
                                if (!pl.E && !pl.Q1()) {
                                    childAt4.measure(View.MeasureSpec.makeMeasureSpec(size7, 1073741824), View.MeasureSpec.makeMeasureSpec(childAt4.getLayoutParams().height, 1073741824));
                                } else if (pl.Q1()) {
                                    int makeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(size7, 1073741824);
                                    if (pl.Q1()) {
                                        f4 = 200.0f;
                                    } else {
                                        f4 = 320.0f;
                                    }
                                    childAt4.measure(makeMeasureSpec4, View.MeasureSpec.makeMeasureSpec(Math.min(pl.M(f4), getPaddingTop() + (paddingTop3 - pl.m)), 1073741824));
                                } else {
                                    childAt4.measure(View.MeasureSpec.makeMeasureSpec(size7, 1073741824), View.MeasureSpec.makeMeasureSpec(getPaddingTop() + (paddingTop3 - pl.m), 1073741824));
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
                jo8 jo8Var = (jo8) obj;
                int i9 = i;
                measureChildWithMargins(jo8.e0(jo8Var), i9, 0, i2, 0);
                int R = R();
                if (R > pl.M(20.0f) && !jo8Var.Q && !jo8Var.C0) {
                    this.r0 = true;
                    jo8Var.n0();
                    this.r0 = false;
                }
                if (R <= pl.M(20.0f) && !pl.E && !pl.Q1()) {
                    i5 = jo8Var.W;
                } else {
                    i5 = 0;
                }
                if (R > pl.M(20.0f) && jo8Var.C0) {
                    i5 = pl.M(120.0f);
                }
                int i10 = i5;
                int childCount5 = getChildCount();
                while (i6 < childCount5) {
                    View childAt5 = getChildAt(i6);
                    if (childAt5 != null && childAt5.getVisibility() != 8 && childAt5 != jo8.f0(jo8Var)) {
                        s44 s44Var = jo8Var.S;
                        if (s44Var != null && s44Var == childAt5) {
                            if (!pl.E && !pl.Q1()) {
                                childAt5.measure(View.MeasureSpec.makeMeasureSpec(size9, 1073741824), View.MeasureSpec.makeMeasureSpec(childAt5.getLayoutParams().height, 1073741824));
                            } else if (pl.Q1()) {
                                int makeMeasureSpec5 = View.MeasureSpec.makeMeasureSpec(size9, 1073741824);
                                if (pl.Q1()) {
                                    f5 = 200.0f;
                                } else {
                                    f5 = 320.0f;
                                }
                                childAt5.measure(makeMeasureSpec5, View.MeasureSpec.makeMeasureSpec(Math.min(pl.M(f5), getPaddingTop() + (paddingTop4 - pl.m)), 1073741824));
                            } else {
                                childAt5.measure(View.MeasureSpec.makeMeasureSpec(size9, 1073741824), View.MeasureSpec.makeMeasureSpec(getPaddingTop() + (paddingTop4 - pl.m), 1073741824));
                            }
                        } else if (jo8Var.c == childAt5) {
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
        switch (this.q0) {
            case 1:
                if (!this.r0) {
                    super.requestLayout();
                    return;
                }
                return;
            case 2:
                if (!this.r0) {
                    super.requestLayout();
                    return;
                }
                return;
            case 3:
                if (!this.r0) {
                    super.requestLayout();
                    return;
                }
                return;
            case 4:
                if (!this.r0) {
                    super.requestLayout();
                    return;
                }
                return;
            default:
                super.requestLayout();
                return;
        }
    }

    public hz0(e eVar, Context context, byte b) {
        super(context, null);
        this.q0 = b;
        this.s0 = eVar;
    }
}
