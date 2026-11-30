package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class jy0 extends jpa {
    public final byte g0;
    public boolean h0;
    public final Object i0;

    public jy0(oy0 oy0Var, Context context, boolean z, boolean z2) {
        super(context, null);
        this.g0 = (byte) 0;
        this.i0 = oy0Var;
        this.h0 = z;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.g0) {
            case 0:
                oy0 oy0Var = (oy0) this.i0;
                oy0Var.S0(canvas, this);
                super.dispatchDraw(canvas);
                oy0Var.R0(canvas, this);
                return;
            default:
                super.dispatchDraw(canvas);
                return;
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        switch (this.g0) {
            case 0:
                oy0 oy0Var = (oy0) this.i0;
                if (motionEvent.getAction() == 0 && motionEvent.getY() < oy0Var.s0.getBounds().top) {
                    oy0Var.dismiss();
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        switch (this.g0) {
            case 0:
                return super.drawChild(canvas, view, j);
            default:
                return super.drawChild(canvas, view, j);
        }
    }

    @Override
    public final void onLayout(boolean r19, int r20, int r21, int r22, int r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jy0.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        float f;
        int i4;
        vt3 vt3Var;
        a aVar;
        a aVar2;
        float f2;
        float f3;
        a aVar3;
        a aVar4;
        float f4;
        int i5;
        float f5;
        byte b = this.g0;
        Object obj = this.i0;
        int i6 = 0;
        switch (b) {
            case 0:
                oy0 oy0Var = (oy0) obj;
                oy0Var.q1 = View.MeasureSpec.getSize(i2);
                oy0Var.O0(i, i2);
                if (this.h0) {
                    i3 = View.MeasureSpec.makeMeasureSpec(oy0Var.q1, 1073741824);
                } else {
                    i3 = i2;
                }
                if (oy0Var.K1 != null) {
                    int size = View.MeasureSpec.getSize(i);
                    int size2 = View.MeasureSpec.getSize(i3);
                    setMeasuredDimension(size, size2);
                    vt3 vt3Var2 = oy0Var.K1;
                    if (vt3Var2 != null && !vt3Var2.O && gl.M(20.0f) >= 0) {
                        vt3 vt3Var3 = oy0Var.K1;
                        if (!vt3Var3.e && !vt3Var3.P) {
                            vt3Var3.j();
                        }
                    }
                    if (gl.M(20.0f) >= 0) {
                        if (!oy0Var.d && (vt3Var = oy0Var.K1) != null) {
                            i4 = vt3Var.getEmojiPadding();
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
                            vt3 vt3Var4 = oy0Var.K1;
                            if (vt3Var4 != null && vt3Var4.l(childAt)) {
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
                ii1 ii1Var = (ii1) obj;
                aVar = ((e) ii1Var).actionBar;
                measureChildWithMargins(aVar, i, 0, i2, 0);
                if (Q() > gl.M(20.0f)) {
                    this.h0 = true;
                    ii1Var.d.j();
                    this.h0 = false;
                }
                int childCount2 = getChildCount();
                while (i6 < childCount2) {
                    View childAt2 = getChildAt(i6);
                    if (childAt2 != null && childAt2.getVisibility() != 8) {
                        aVar2 = ((e) ii1Var).actionBar;
                        if (childAt2 != aVar2) {
                            su3 su3Var = ii1Var.d;
                            if (su3Var != null && su3Var.l(childAt2)) {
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
                m92 m92Var = (m92) obj;
                measureChildWithMargins(m92.X(m92Var), i, 0, i2, 0);
                if (Q() > gl.M(20.0f)) {
                    this.h0 = true;
                    m92Var.w.j();
                    this.h0 = false;
                }
                int childCount3 = getChildCount();
                while (i6 < childCount3) {
                    View childAt3 = getChildAt(i6);
                    if (childAt3 != null && childAt3.getVisibility() != 8 && childAt3 != m92.Y(m92Var)) {
                        su3 su3Var2 = m92Var.w;
                        if (su3Var2 != null && su3Var2.l(childAt3)) {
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
                vd5 vd5Var = (vd5) obj;
                aVar3 = ((e) vd5Var).actionBar;
                measureChildWithMargins(aVar3, i, 0, i2, 0);
                if (Q() > gl.M(20.0f)) {
                    su3 su3Var3 = vd5Var.c;
                    if (!su3Var3.e) {
                        this.h0 = true;
                        su3Var3.j();
                        this.h0 = false;
                    }
                }
                int childCount4 = getChildCount();
                while (i6 < childCount4) {
                    View childAt4 = getChildAt(i6);
                    if (childAt4 != null && childAt4.getVisibility() != 8) {
                        aVar4 = ((e) vd5Var).actionBar;
                        if (childAt4 != aVar4) {
                            su3 su3Var4 = vd5Var.c;
                            if (su3Var4 != null && su3Var4.l(childAt4)) {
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
                yj8 yj8Var = (yj8) obj;
                int i9 = i;
                measureChildWithMargins(yj8.c0(yj8Var), i9, 0, i2, 0);
                int Q = Q();
                if (Q > gl.M(20.0f) && !yj8Var.Q && !yj8Var.C0) {
                    this.h0 = true;
                    yj8Var.l0();
                    this.h0 = false;
                }
                if (Q <= gl.M(20.0f) && !gl.E && !gl.P1()) {
                    i5 = yj8Var.W;
                } else {
                    i5 = 0;
                }
                if (Q > gl.M(20.0f) && yj8Var.C0) {
                    i5 = gl.M(120.0f);
                }
                int i10 = i5;
                int childCount5 = getChildCount();
                while (i6 < childCount5) {
                    View childAt5 = getChildAt(i6);
                    if (childAt5 != null && childAt5.getVisibility() != 8 && childAt5 != yj8.d0(yj8Var)) {
                        x24 x24Var = yj8Var.S;
                        if (x24Var != null && x24Var == childAt5) {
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
                        } else if (yj8Var.c == childAt5) {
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
        switch (this.g0) {
            case 1:
                if (!this.h0) {
                    super.requestLayout();
                    return;
                }
                return;
            case 2:
                if (!this.h0) {
                    super.requestLayout();
                    return;
                }
                return;
            case 3:
                if (!this.h0) {
                    super.requestLayout();
                    return;
                }
                return;
            case 4:
                if (!this.h0) {
                    super.requestLayout();
                    return;
                }
                return;
            default:
                super.requestLayout();
                return;
        }
    }

    public jy0(e eVar, Context context, byte b) {
        super(context, null);
        this.g0 = b;
        this.i0 = eVar;
    }
}
