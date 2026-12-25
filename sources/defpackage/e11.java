package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.ActionBar.e;
public final class e11 extends j5b {
    public final byte a0;
    public boolean b0;
    public final Object c0;

    public e11(j11 j11Var, Context context, boolean z, boolean z2) {
        super(context, null);
        this.a0 = (byte) 0;
        this.c0 = j11Var;
        this.b0 = z;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a0) {
            case 0:
                j11 j11Var = (j11) this.c0;
                j11Var.N0(canvas, this);
                super.dispatchDraw(canvas);
                j11Var.M0(canvas, this);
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
                j11 j11Var = (j11) this.c0;
                if (motionEvent.getAction() == 0 && motionEvent.getY() < j11Var.t0.getBounds().top) {
                    j11Var.dismiss();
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e11.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        float f;
        int i4;
        f04 f04Var;
        v3b v3bVar;
        v3b v3bVar2;
        float f2;
        float f3;
        v3b v3bVar3;
        v3b v3bVar4;
        float f4;
        int i5;
        float f5;
        byte b = this.a0;
        Object obj = this.c0;
        int i6 = 0;
        switch (b) {
            case 0:
                j11 j11Var = (j11) obj;
                j11Var.p1 = View.MeasureSpec.getSize(i2);
                j11Var.J0(i, i2);
                if (this.b0) {
                    i3 = View.MeasureSpec.makeMeasureSpec(j11Var.p1, 1073741824);
                } else {
                    i3 = i2;
                }
                if (j11Var.J1 != null) {
                    int size = View.MeasureSpec.getSize(i);
                    int size2 = View.MeasureSpec.getSize(i3);
                    setMeasuredDimension(size, size2);
                    f04 f04Var2 = j11Var.J1;
                    if (f04Var2 != null && !f04Var2.Q && cn.M(20.0f) >= 0) {
                        f04 f04Var3 = j11Var.J1;
                        if (!f04Var3.e && !f04Var3.R) {
                            f04Var3.k();
                        }
                    }
                    if (cn.M(20.0f) >= 0) {
                        if (!j11Var.d && (f04Var = j11Var.J1) != null) {
                            i4 = f04Var.getEmojiPadding();
                        } else {
                            i4 = 0;
                        }
                        if (!cn.E) {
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
                            f04 f04Var4 = j11Var.J1;
                            if (f04Var4 != null && f04Var4.n(childAt)) {
                                if (!cn.E && !cn.S1()) {
                                    childAt.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, 1073741824));
                                } else if (cn.S1()) {
                                    int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, 1073741824);
                                    if (cn.S1()) {
                                        f = 200.0f;
                                    } else {
                                        f = 320.0f;
                                    }
                                    childAt.measure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(Math.min(cn.M(f), getPaddingTop() + (i8 - cn.m)), 1073741824));
                                } else {
                                    childAt.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(getPaddingTop() + (i8 - cn.m), 1073741824));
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
                jl1 jl1Var = (jl1) obj;
                v3bVar = ((e) jl1Var).simpleActionBar;
                measureChildWithMargins(v3bVar, i, 0, i2, 0);
                if (J() > cn.M(20.0f)) {
                    this.b0 = true;
                    jl1Var.c.k();
                    this.b0 = false;
                }
                int childCount2 = getChildCount();
                while (i6 < childCount2) {
                    View childAt2 = getChildAt(i6);
                    if (childAt2 != null && childAt2.getVisibility() != 8) {
                        v3bVar2 = ((e) jl1Var).simpleActionBar;
                        if (childAt2 != v3bVar2) {
                            hl1 hl1Var = jl1Var.c;
                            if (hl1Var != null && hl1Var.n(childAt2)) {
                                if (!cn.E && !cn.S1()) {
                                    childAt2.measure(View.MeasureSpec.makeMeasureSpec(size3, 1073741824), View.MeasureSpec.makeMeasureSpec(childAt2.getLayoutParams().height, 1073741824));
                                } else if (cn.S1()) {
                                    int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(size3, 1073741824);
                                    if (cn.S1()) {
                                        f2 = 200.0f;
                                    } else {
                                        f2 = 320.0f;
                                    }
                                    childAt2.measure(makeMeasureSpec2, View.MeasureSpec.makeMeasureSpec(Math.min(cn.M(f2), getPaddingTop() + (paddingTop - cn.m)), 1073741824));
                                } else {
                                    childAt2.measure(View.MeasureSpec.makeMeasureSpec(size3, 1073741824), View.MeasureSpec.makeMeasureSpec(getPaddingTop() + (paddingTop - cn.m), 1073741824));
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
                id2 id2Var = (id2) obj;
                measureChildWithMargins(id2.g0(id2Var), i, 0, i2, 0);
                if (J() > cn.M(20.0f)) {
                    this.b0 = true;
                    id2Var.w.k();
                    this.b0 = false;
                }
                int childCount3 = getChildCount();
                while (i6 < childCount3) {
                    View childAt3 = getChildAt(i6);
                    if (childAt3 != null && childAt3.getVisibility() != 8 && childAt3 != id2.h0(id2Var)) {
                        e14 e14Var = id2Var.w;
                        if (e14Var != null && e14Var.n(childAt3)) {
                            if (!cn.E && !cn.S1()) {
                                childAt3.measure(View.MeasureSpec.makeMeasureSpec(size5, 1073741824), View.MeasureSpec.makeMeasureSpec(childAt3.getLayoutParams().height, 1073741824));
                            } else if (cn.S1()) {
                                int makeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(size5, 1073741824);
                                if (cn.S1()) {
                                    f3 = 200.0f;
                                } else {
                                    f3 = 320.0f;
                                }
                                childAt3.measure(makeMeasureSpec3, View.MeasureSpec.makeMeasureSpec(Math.min(cn.M(f3), getPaddingTop() + (paddingTop2 - cn.m)), 1073741824));
                            } else {
                                childAt3.measure(View.MeasureSpec.makeMeasureSpec(size5, 1073741824), View.MeasureSpec.makeMeasureSpec(getPaddingTop() + (paddingTop2 - cn.m), 1073741824));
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
                fp5 fp5Var = (fp5) obj;
                v3bVar3 = ((e) fp5Var).simpleActionBar;
                measureChildWithMargins(v3bVar3, i, 0, i2, 0);
                if (J() > cn.M(20.0f)) {
                    hl1 hl1Var2 = fp5Var.c;
                    if (!hl1Var2.e) {
                        this.b0 = true;
                        hl1Var2.k();
                        this.b0 = false;
                    }
                }
                int childCount4 = getChildCount();
                while (i6 < childCount4) {
                    View childAt4 = getChildAt(i6);
                    if (childAt4 != null && childAt4.getVisibility() != 8) {
                        v3bVar4 = ((e) fp5Var).simpleActionBar;
                        if (childAt4 != v3bVar4) {
                            hl1 hl1Var3 = fp5Var.c;
                            if (hl1Var3 != null && hl1Var3.n(childAt4)) {
                                if (!cn.E && !cn.S1()) {
                                    childAt4.measure(View.MeasureSpec.makeMeasureSpec(size7, 1073741824), View.MeasureSpec.makeMeasureSpec(childAt4.getLayoutParams().height, 1073741824));
                                } else if (cn.S1()) {
                                    int makeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(size7, 1073741824);
                                    if (cn.S1()) {
                                        f4 = 200.0f;
                                    } else {
                                        f4 = 320.0f;
                                    }
                                    childAt4.measure(makeMeasureSpec4, View.MeasureSpec.makeMeasureSpec(Math.min(cn.M(f4), getPaddingTop() + (paddingTop3 - cn.m)), 1073741824));
                                } else {
                                    childAt4.measure(View.MeasureSpec.makeMeasureSpec(size7, 1073741824), View.MeasureSpec.makeMeasureSpec(getPaddingTop() + (paddingTop3 - cn.m), 1073741824));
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
                xx8 xx8Var = (xx8) obj;
                int i9 = i;
                measureChildWithMargins(xx8.l0(xx8Var), i9, 0, i2, 0);
                int J = J();
                if (J > cn.M(20.0f) && !xx8Var.T && !xx8Var.F0) {
                    this.b0 = true;
                    xx8Var.v0();
                    this.b0 = false;
                }
                if (J <= cn.M(20.0f) && !cn.E && !cn.S1()) {
                    i5 = xx8Var.Z;
                } else {
                    i5 = 0;
                }
                if (J > cn.M(20.0f) && xx8Var.F0) {
                    i5 = cn.M(120.0f);
                }
                int i10 = i5;
                int childCount5 = getChildCount();
                while (i6 < childCount5) {
                    View childAt5 = getChildAt(i6);
                    if (childAt5 != null && childAt5.getVisibility() != 8 && childAt5 != xx8.m0(xx8Var)) {
                        n94 n94Var = xx8Var.V;
                        if (n94Var != null && n94Var == childAt5) {
                            if (!cn.E && !cn.S1()) {
                                childAt5.measure(View.MeasureSpec.makeMeasureSpec(size9, 1073741824), View.MeasureSpec.makeMeasureSpec(childAt5.getLayoutParams().height, 1073741824));
                            } else if (cn.S1()) {
                                int makeMeasureSpec5 = View.MeasureSpec.makeMeasureSpec(size9, 1073741824);
                                if (cn.S1()) {
                                    f5 = 200.0f;
                                } else {
                                    f5 = 320.0f;
                                }
                                childAt5.measure(makeMeasureSpec5, View.MeasureSpec.makeMeasureSpec(Math.min(cn.M(f5), getPaddingTop() + (paddingTop4 - cn.m)), 1073741824));
                            } else {
                                childAt5.measure(View.MeasureSpec.makeMeasureSpec(size9, 1073741824), View.MeasureSpec.makeMeasureSpec(getPaddingTop() + (paddingTop4 - cn.m), 1073741824));
                            }
                        } else if (xx8Var.c == childAt5) {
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

    public e11(e eVar, Context context, byte b) {
        super(context, null);
        this.a0 = b;
        this.c0 = eVar;
    }
}
