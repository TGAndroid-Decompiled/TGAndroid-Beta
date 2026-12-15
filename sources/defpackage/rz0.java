package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.ActionBar.e;
public final class rz0 extends pwa {
    public final byte U;
    public boolean V;
    public final Object W;

    public rz0(wz0 wz0Var, Context context, boolean z, boolean z2) {
        super(context, null);
        this.U = (byte) 0;
        this.W = wz0Var;
        this.V = z;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.U) {
            case 0:
                wz0 wz0Var = (wz0) this.W;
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
        switch (this.U) {
            case 0:
                wz0 wz0Var = (wz0) this.W;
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
        switch (this.U) {
            case 0:
                return super.drawChild(canvas, view, j);
            default:
                return super.drawChild(canvas, view, j);
        }
    }

    @Override
    public final void onLayout(boolean r20, int r21, int r22, int r23, int r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rz0.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        float f;
        int i4;
        mw3 mw3Var;
        eva evaVar;
        eva evaVar2;
        float f2;
        float f3;
        eva evaVar3;
        eva evaVar4;
        float f4;
        int i5;
        float f5;
        byte b = this.U;
        Object obj = this.W;
        int i6 = 0;
        switch (b) {
            case 0:
                wz0 wz0Var = (wz0) obj;
                wz0Var.m1 = View.MeasureSpec.getSize(i2);
                wz0Var.I0(i, i2);
                if (this.V) {
                    i3 = View.MeasureSpec.makeMeasureSpec(wz0Var.m1, 1073741824);
                } else {
                    i3 = i2;
                }
                if (wz0Var.G1 != null) {
                    int size = View.MeasureSpec.getSize(i);
                    int size2 = View.MeasureSpec.getSize(i3);
                    setMeasuredDimension(size, size2);
                    mw3 mw3Var2 = wz0Var.G1;
                    if (mw3Var2 != null && !mw3Var2.N && bm.M(20.0f) >= 0) {
                        mw3 mw3Var3 = wz0Var.G1;
                        if (!mw3Var3.e && !mw3Var3.O) {
                            mw3Var3.k();
                        }
                    }
                    if (bm.M(20.0f) >= 0) {
                        if (!wz0Var.d && (mw3Var = wz0Var.G1) != null) {
                            i4 = mw3Var.getEmojiPadding();
                        } else {
                            i4 = 0;
                        }
                        if (!bm.E) {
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
                            mw3 mw3Var4 = wz0Var.G1;
                            if (mw3Var4 != null && mw3Var4.n(childAt)) {
                                if (!bm.E && !bm.R1()) {
                                    childAt.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, 1073741824));
                                } else if (bm.R1()) {
                                    int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, 1073741824);
                                    if (bm.R1()) {
                                        f = 200.0f;
                                    } else {
                                        f = 320.0f;
                                    }
                                    childAt.measure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(Math.min(bm.M(f), getPaddingTop() + (i8 - bm.m)), 1073741824));
                                } else {
                                    childAt.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(getPaddingTop() + (i8 - bm.m), 1073741824));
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
                sj1 sj1Var = (sj1) obj;
                evaVar = ((e) sj1Var).simpleActionBar;
                measureChildWithMargins(evaVar, i, 0, i2, 0);
                if (J() > bm.M(20.0f)) {
                    this.V = true;
                    sj1Var.c.k();
                    this.V = false;
                }
                int childCount2 = getChildCount();
                while (i6 < childCount2) {
                    View childAt2 = getChildAt(i6);
                    if (childAt2 != null && childAt2.getVisibility() != 8) {
                        evaVar2 = ((e) sj1Var).simpleActionBar;
                        if (childAt2 != evaVar2) {
                            qj1 qj1Var = sj1Var.c;
                            if (qj1Var != null && qj1Var.n(childAt2)) {
                                if (!bm.E && !bm.R1()) {
                                    childAt2.measure(View.MeasureSpec.makeMeasureSpec(size3, 1073741824), View.MeasureSpec.makeMeasureSpec(childAt2.getLayoutParams().height, 1073741824));
                                } else if (bm.R1()) {
                                    int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(size3, 1073741824);
                                    if (bm.R1()) {
                                        f2 = 200.0f;
                                    } else {
                                        f2 = 320.0f;
                                    }
                                    childAt2.measure(makeMeasureSpec2, View.MeasureSpec.makeMeasureSpec(Math.min(bm.M(f2), getPaddingTop() + (paddingTop - bm.m)), 1073741824));
                                } else {
                                    childAt2.measure(View.MeasureSpec.makeMeasureSpec(size3, 1073741824), View.MeasureSpec.makeMeasureSpec(getPaddingTop() + (paddingTop - bm.m), 1073741824));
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
                fb2 fb2Var = (fb2) obj;
                measureChildWithMargins(fb2.a0(fb2Var), i, 0, i2, 0);
                if (J() > bm.M(20.0f)) {
                    this.V = true;
                    fb2Var.w.k();
                    this.V = false;
                }
                int childCount3 = getChildCount();
                while (i6 < childCount3) {
                    View childAt3 = getChildAt(i6);
                    if (childAt3 != null && childAt3.getVisibility() != 8 && childAt3 != fb2.b0(fb2Var)) {
                        mx3 mx3Var = fb2Var.w;
                        if (mx3Var != null && mx3Var.n(childAt3)) {
                            if (!bm.E && !bm.R1()) {
                                childAt3.measure(View.MeasureSpec.makeMeasureSpec(size5, 1073741824), View.MeasureSpec.makeMeasureSpec(childAt3.getLayoutParams().height, 1073741824));
                            } else if (bm.R1()) {
                                int makeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(size5, 1073741824);
                                if (bm.R1()) {
                                    f3 = 200.0f;
                                } else {
                                    f3 = 320.0f;
                                }
                                childAt3.measure(makeMeasureSpec3, View.MeasureSpec.makeMeasureSpec(Math.min(bm.M(f3), getPaddingTop() + (paddingTop2 - bm.m)), 1073741824));
                            } else {
                                childAt3.measure(View.MeasureSpec.makeMeasureSpec(size5, 1073741824), View.MeasureSpec.makeMeasureSpec(getPaddingTop() + (paddingTop2 - bm.m), 1073741824));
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
                jj5 jj5Var = (jj5) obj;
                evaVar3 = ((e) jj5Var).simpleActionBar;
                measureChildWithMargins(evaVar3, i, 0, i2, 0);
                if (J() > bm.M(20.0f)) {
                    qj1 qj1Var2 = jj5Var.c;
                    if (!qj1Var2.e) {
                        this.V = true;
                        qj1Var2.k();
                        this.V = false;
                    }
                }
                int childCount4 = getChildCount();
                while (i6 < childCount4) {
                    View childAt4 = getChildAt(i6);
                    if (childAt4 != null && childAt4.getVisibility() != 8) {
                        evaVar4 = ((e) jj5Var).simpleActionBar;
                        if (childAt4 != evaVar4) {
                            qj1 qj1Var3 = jj5Var.c;
                            if (qj1Var3 != null && qj1Var3.n(childAt4)) {
                                if (!bm.E && !bm.R1()) {
                                    childAt4.measure(View.MeasureSpec.makeMeasureSpec(size7, 1073741824), View.MeasureSpec.makeMeasureSpec(childAt4.getLayoutParams().height, 1073741824));
                                } else if (bm.R1()) {
                                    int makeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(size7, 1073741824);
                                    if (bm.R1()) {
                                        f4 = 200.0f;
                                    } else {
                                        f4 = 320.0f;
                                    }
                                    childAt4.measure(makeMeasureSpec4, View.MeasureSpec.makeMeasureSpec(Math.min(bm.M(f4), getPaddingTop() + (paddingTop3 - bm.m)), 1073741824));
                                } else {
                                    childAt4.measure(View.MeasureSpec.makeMeasureSpec(size7, 1073741824), View.MeasureSpec.makeMeasureSpec(getPaddingTop() + (paddingTop3 - bm.m), 1073741824));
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
                tq8 tq8Var = (tq8) obj;
                int i9 = i;
                measureChildWithMargins(tq8.f0(tq8Var), i9, 0, i2, 0);
                int J = J();
                if (J > bm.M(20.0f) && !tq8Var.Q && !tq8Var.C0) {
                    this.V = true;
                    tq8Var.o0();
                    this.V = false;
                }
                if (J <= bm.M(20.0f) && !bm.E && !bm.R1()) {
                    i5 = tq8Var.W;
                } else {
                    i5 = 0;
                }
                if (J > bm.M(20.0f) && tq8Var.C0) {
                    i5 = bm.M(120.0f);
                }
                int i10 = i5;
                int childCount5 = getChildCount();
                while (i6 < childCount5) {
                    View childAt5 = getChildAt(i6);
                    if (childAt5 != null && childAt5.getVisibility() != 8 && childAt5 != tq8.g0(tq8Var)) {
                        p54 p54Var = tq8Var.S;
                        if (p54Var != null && p54Var == childAt5) {
                            if (!bm.E && !bm.R1()) {
                                childAt5.measure(View.MeasureSpec.makeMeasureSpec(size9, 1073741824), View.MeasureSpec.makeMeasureSpec(childAt5.getLayoutParams().height, 1073741824));
                            } else if (bm.R1()) {
                                int makeMeasureSpec5 = View.MeasureSpec.makeMeasureSpec(size9, 1073741824);
                                if (bm.R1()) {
                                    f5 = 200.0f;
                                } else {
                                    f5 = 320.0f;
                                }
                                childAt5.measure(makeMeasureSpec5, View.MeasureSpec.makeMeasureSpec(Math.min(bm.M(f5), getPaddingTop() + (paddingTop4 - bm.m)), 1073741824));
                            } else {
                                childAt5.measure(View.MeasureSpec.makeMeasureSpec(size9, 1073741824), View.MeasureSpec.makeMeasureSpec(getPaddingTop() + (paddingTop4 - bm.m), 1073741824));
                            }
                        } else if (tq8Var.c == childAt5) {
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
        switch (this.U) {
            case 1:
                if (!this.V) {
                    super.requestLayout();
                    return;
                }
                return;
            case 2:
                if (!this.V) {
                    super.requestLayout();
                    return;
                }
                return;
            case 3:
                if (!this.V) {
                    super.requestLayout();
                    return;
                }
                return;
            case 4:
                if (!this.V) {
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
        this.U = b;
        this.W = eVar;
    }
}
