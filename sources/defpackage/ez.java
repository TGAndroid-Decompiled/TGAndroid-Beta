package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Build;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class ez extends FrameLayout implements h0c {
    public final mb9 a;
    public final Paint b;
    public AnimatorSet c;
    public boolean d;
    public int e;
    public boolean f;
    public boolean h;
    public boolean n;
    public float r;
    public boolean s;
    public final hz w;

    public ez(hz hzVar, Context context) {
        super(context);
        this.w = hzVar;
        this.b = new Paint();
        this.e = -1;
        this.a = new mb9((byte) 3);
        setWillNotDraw(false);
    }

    public final void a() {
        hz hzVar = this.w;
        float translationY = hzVar.d.getTranslationY();
        float d1 = bm.d1(false, 0.8f);
        b();
        this.d = false;
        this.c = new AnimatorSet();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new g0(this, (byte) 10));
        this.c.playTogether(ObjectAnimator.ofFloat(hzVar.d, View.TRANSLATION_Y, 0.0f), ofFloat);
        this.c.setDuration((int) (Math.min(1.0f, Math.max(0.0f, translationY) / d1) * 250.0f));
        this.c.setInterpolator(a73.f);
        this.c.addListener(new h0(this, (byte) 15));
        xw7.e().k(xw7.l1, 512);
        this.c.start();
    }

    public final void b() {
        AnimatorSet animatorSet = this.c;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.c = null;
        }
    }

    public final boolean c(MotionEvent motionEvent) {
        hz hzVar = this.w;
        if (hzVar.N) {
            return false;
        }
        u22 u22Var = (u22) hzVar;
        if (!u22Var.H1.v(motionEvent)) {
            if (u22Var.H1.d() && motionEvent != null && ((motionEvent.getAction() == 0 || motionEvent.getAction() == 2) && !this.d && motionEvent.getPointerCount() == 1)) {
                if (hzVar.n(motionEvent.getX(), motionEvent.getY())) {
                    if (u22Var.H1.A()) {
                        u22Var.dismiss();
                        return true;
                    }
                } else {
                    this.e = motionEvent.getPointerId(0);
                    this.d = true;
                    b();
                    return true;
                }
            } else if (motionEvent == null || (motionEvent.getPointerId(0) == this.e && (motionEvent.getAction() == 3 || motionEvent.getAction() == 1 || motionEvent.getAction() == 6))) {
                this.d = false;
                this.e = -1;
                if (!hzVar.N && this.c == null && hzVar.y == null && hzVar.d.getTranslationY() > 0.0f) {
                    a();
                }
            }
        }
        return true;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        hz hzVar = this.w;
        if (hzVar.d != null && Build.VERSION.SDK_INT < 26) {
            gz gzVar = hzVar.T;
            if (gzVar.g == 0 && gzVar.e > 0) {
                Paint paint = this.b;
                paint.setColor(-16777216);
                canvas.drawRect(0.0f, getMeasuredHeight() - hzVar.T.e, getMeasuredWidth(), getMeasuredHeight(), paint);
            }
        }
    }

    @Override
    public final boolean dispatchKeyEventPreIme(KeyEvent keyEvent) {
        if (super.dispatchKeyEventPreIme(keyEvent)) {
            return true;
        }
        if (keyEvent.getKeyCode() == 4) {
            if (keyEvent.getAction() == 0) {
                if (keyEvent.getRepeatCount() == 0) {
                    this.s = true;
                    return false;
                }
            } else if (keyEvent.getAction() == 1) {
                if (this.s && !keyEvent.isCanceled()) {
                    hz hzVar = this.w;
                    if (hzVar.r(true)) {
                        post(new yy(hzVar, (byte) 4));
                    }
                }
                this.s = false;
            }
        }
        return false;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        try {
            return super.drawChild(canvas, view, j);
        } catch (Exception e) {
            zf4.g(e, true);
            return true;
        }
    }

    @Override
    public int getNestedScrollAxes() {
        return this.a.b();
    }

    @Override
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        setTag(2131296353, new dz(this, (byte) 0));
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        requestApplyInsets();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setTag(2131296353, null);
        hz hzVar = this.w;
        hzVar.s();
        VelocityTracker velocityTracker = hzVar.m0;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            hzVar.m0 = null;
        }
        hzVar.n0 = -1;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        hz hzVar = this.w;
        d22 d22Var = hzVar.d;
        if (d22Var != null) {
            float left = d22Var.getLeft() + hzVar.w;
            float right = hzVar.d.getRight() - hzVar.w;
            if (left > 0.0f) {
                canvas2 = canvas;
                hzVar.e(0.0f, 0.0f, left, getMeasuredHeight(), canvas2);
            } else {
                canvas2 = canvas;
            }
            if (right < getMeasuredWidth()) {
                hzVar.e(right, 0.0f, getMeasuredWidth(), getMeasuredHeight(), canvas2);
            }
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        p1 p1Var;
        boolean z2;
        boolean z3;
        boolean z4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int M;
        int measuredWidth;
        hz hzVar = this.w;
        Rect rect = hzVar.j0;
        boolean z5 = true;
        hzVar.Q--;
        d22 d22Var = hzVar.d;
        boolean z6 = false;
        if (d22Var != null) {
            int measuredHeight = (i4 - i2) - d22Var.getMeasuredHeight();
            gz gzVar = hzVar.T;
            int i10 = gzVar.b;
            int i11 = i3 - i;
            int measuredWidth2 = ((((i11 - i10) - gzVar.d) - hzVar.d.getMeasuredWidth()) / 2) + i10;
            if (hzVar.g(rect) && rect.width() < i11) {
                measuredWidth2 = u7f.b(rect.centerX() - (hzVar.d.getMeasuredWidth() / 2), 0, Math.max(0, i11 - hzVar.d.getMeasuredWidth()));
            }
            d22 d22Var2 = hzVar.d;
            d22Var2.layout(measuredWidth2, measuredHeight, d22Var2.getMeasuredWidth() + measuredWidth2, hzVar.d.getMeasuredHeight() + measuredHeight);
        }
        int childCount = getChildCount();
        int i12 = 0;
        while (i12 < childCount) {
            View childAt = getChildAt(i12);
            if (childAt.getVisibility() != 8 && childAt != hzVar.d) {
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = ((u22) hzVar).p1;
                eid eidVar = chatAttachAlertPhotoLayout.x0;
                kd kdVar = chatAttachAlertPhotoLayout.v0;
                s62 s62Var = chatAttachAlertPhotoLayout.K;
                TextView textView = chatAttachAlertPhotoLayout.B0;
                int i13 = i3 - i;
                int i14 = i4 - i2;
                if (i13 < i14) {
                    z4 = z5;
                } else {
                    z4 = z6;
                }
                gz gzVar2 = chatAttachAlertPhotoLayout.d.T;
                int i15 = gzVar2.e;
                if (!z4) {
                    i5 = i3 - gzVar2.d;
                } else {
                    i5 = i3;
                }
                if (childAt == kdVar) {
                    if (z4) {
                        if (s62Var.getVisibility() == 0) {
                            kdVar.layout(0, j47.x(222.0f, i4, i15), i13, j47.x(96.0f, i4, i15));
                        } else {
                            kdVar.layout(0, j47.x(126.0f, i4, i15), i13, i4 - i15);
                        }
                    } else if (s62Var.getVisibility() == 0) {
                        kdVar.layout(j47.x(222.0f, i5, i15), 0, i5 - bm.M(96.0f), i14 - i15);
                    } else {
                        kdVar.layout(j47.x(126.0f, i5, i15), 0, i5, i14 - i15);
                    }
                } else if (childAt == eidVar) {
                    if (z4) {
                        if (s62Var.getVisibility() == 0) {
                            eidVar.layout(0, j47.x(310.0f, i4, i15), i13, j47.x(260.0f, i4, i15));
                        } else {
                            eidVar.layout(0, j47.x(176.0f, i4, i15), i13, j47.x(126.0f, i4, i15));
                        }
                    } else if (s62Var.getVisibility() == 0) {
                        eidVar.layout(j47.x(310.0f, i5, i15), 0, i5 - bm.M(260.0f), i14 - i15);
                    } else {
                        eidVar.layout(j47.x(176.0f, i5, i15), 0, i5 - bm.M(126.0f), i14 - i15);
                    }
                } else if (childAt == textView) {
                    if (z4) {
                        M = (i13 - textView.getMeasuredWidth()) / 2;
                        int M2 = i4 - bm.M(167.0f);
                        textView.setRotation(0.0f);
                        if (s62Var.getVisibility() == 0) {
                            M2 -= bm.M(96.0f);
                        }
                        measuredWidth = M2 - i15;
                    } else {
                        M = i5 - bm.M(167.0f);
                        measuredWidth = (textView.getMeasuredWidth() / 2) + (i14 / 2);
                        textView.setRotation(-90.0f);
                        if (s62Var.getVisibility() == 0) {
                            M -= bm.M(96.0f);
                        }
                    }
                    textView.layout(M, measuredWidth, textView.getMeasuredWidth() + M, textView.getMeasuredHeight() + measuredWidth);
                } else if (childAt == s62Var) {
                    if (z4) {
                        int x = j47.x(88.0f, i14, i15);
                        z3 = false;
                        childAt.layout(0, x, childAt.getMeasuredWidth(), childAt.getMeasuredHeight() + x);
                    } else {
                        z3 = false;
                        int M3 = (i + i13) - bm.M(88.0f);
                        childAt.layout(M3, 0, childAt.getMeasuredWidth() + M3, childAt.getMeasuredHeight());
                    }
                    z2 = true;
                } else {
                    z3 = false;
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                    int measuredWidth3 = childAt.getMeasuredWidth();
                    int measuredHeight2 = childAt.getMeasuredHeight();
                    int i16 = layoutParams.gravity;
                    if (i16 == -1) {
                        i16 = 51;
                    }
                    int i17 = i16 & 7;
                    z2 = true;
                    if (i17 != 1) {
                        if (i17 != 5) {
                            i6 = layoutParams.leftMargin;
                        } else {
                            i6 = (i3 - measuredWidth3) - layoutParams.rightMargin;
                        }
                    } else {
                        i6 = (((i13 - measuredWidth3) / 2) + layoutParams.leftMargin) - layoutParams.rightMargin;
                    }
                    int i18 = i16 & 112;
                    if (i18 != 16) {
                        if (i18 != 80) {
                            i9 = layoutParams.topMargin;
                            childAt.layout(i6, i9, measuredWidth3 + i6, measuredHeight2 + i9);
                        } else {
                            i7 = i14 - measuredHeight2;
                            i8 = layoutParams.bottomMargin;
                        }
                    } else {
                        i7 = ((i14 - measuredHeight2) / 2) + layoutParams.topMargin;
                        i8 = layoutParams.bottomMargin;
                    }
                    i9 = i7 - i8;
                    childAt.layout(i6, i9, measuredWidth3 + i6, measuredHeight2 + i9);
                }
                z3 = false;
                z2 = true;
            } else {
                z2 = z5;
                z3 = z6;
            }
            i12++;
            z5 = z2;
            z6 = z3;
        }
        if (hzVar.Q == 0 && (p1Var = hzVar.O) != null) {
            bm.r(p1Var);
            p1Var.run();
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        boolean z;
        boolean z2;
        boolean z3;
        int i3;
        ez ezVar = this;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        hz hzVar = ezVar.w;
        Rect rect = hzVar.j0;
        int i4 = hzVar.g0;
        if (i4 != 0 && (i4 != size || hzVar.h0 != size2)) {
            z = true;
        } else {
            z = false;
        }
        hzVar.g0 = size;
        hzVar.h0 = size2;
        if (z) {
            u22 u22Var = (u22) hzVar;
            u22Var.B3 = 0;
            u22Var.C3 = 0;
            i22 i22Var = u22Var.H1;
            if (i22Var != null) {
                i22Var.S();
            }
            i22 i22Var2 = u22Var.I1;
            if (i22Var2 != null && i22Var2 != u22Var.H1) {
                i22Var2.S();
            }
            u22Var.J();
        }
        ezVar.setMeasuredDimension(size, size2);
        gz gzVar = hzVar.T;
        int i5 = (size - gzVar.b) - gzVar.d;
        if (i5 < size2) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (hzVar.d != null) {
            if (hzVar.m()) {
                i3 = (int) Math.min(bm.M(500.0f), Math.min(size, size2) * 0.8f);
            } else {
                if (!z2) {
                    i5 = (int) Math.max(i5 * 0.8f, Math.min(bm.M(480.0f), i5));
                }
                i3 = i5;
            }
            if (hzVar.g(rect) && rect.width() < size) {
                i3 = Math.min(i3, rect.width());
            }
            hzVar.d.measure(View.MeasureSpec.makeMeasureSpec(i3 + (hzVar.w << 1), 1073741824), View.MeasureSpec.makeMeasureSpec(size2, Integer.MIN_VALUE));
        }
        int childCount = ezVar.getChildCount();
        int i6 = 0;
        while (i6 < childCount) {
            View childAt = ezVar.getChildAt(i6);
            if (childAt.getVisibility() != 8 && childAt != hzVar.d) {
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = ((u22) hzVar).p1;
                i72 i72Var = chatAttachAlertPhotoLayout.M;
                s62 s62Var = chatAttachAlertPhotoLayout.K;
                ys ysVar = chatAttachAlertPhotoLayout.L;
                if (size < size2) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                d72 d72Var = chatAttachAlertPhotoLayout.e0;
                if (childAt == d72Var) {
                    if (chatAttachAlertPhotoLayout.n0 && !chatAttachAlertPhotoLayout.p0) {
                        d72Var.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
                    }
                    ezVar.measureChildWithMargins(childAt, View.MeasureSpec.makeMeasureSpec(size, 1073741824), 0, View.MeasureSpec.makeMeasureSpec(size2, 1073741824), 0);
                } else {
                    kd kdVar = chatAttachAlertPhotoLayout.v0;
                    if (childAt == kdVar) {
                        if (z3) {
                            kdVar.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(126.0f), 1073741824));
                        } else {
                            kdVar.measure(View.MeasureSpec.makeMeasureSpec(bm.M(126.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
                        }
                    } else {
                        eid eidVar = chatAttachAlertPhotoLayout.x0;
                        if (childAt == eidVar) {
                            if (z3) {
                                eidVar.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(50.0f), 1073741824));
                            } else {
                                eidVar.measure(View.MeasureSpec.makeMeasureSpec(bm.M(50.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
                            }
                        } else {
                            if (childAt == s62Var) {
                                chatAttachAlertPhotoLayout.V0 = true;
                                if (z3) {
                                    s62Var.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(80.0f), 1073741824));
                                    if (ysVar.o) {
                                        s62Var.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
                                        ysVar.i1(0);
                                        i72Var.f();
                                    }
                                } else {
                                    s62Var.measure(View.MeasureSpec.makeMeasureSpec(bm.M(80.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
                                    if (!ysVar.o) {
                                        s62Var.setPadding(0, bm.M(8.0f), 0, bm.M(8.0f));
                                        ysVar.i1(1);
                                        i72Var.f();
                                    }
                                }
                                chatAttachAlertPhotoLayout.V0 = false;
                            }
                            ezVar.measureChildWithMargins(childAt, View.MeasureSpec.makeMeasureSpec(size, 1073741824), 0, View.MeasureSpec.makeMeasureSpec(size2, 1073741824), 0);
                        }
                    }
                }
            }
            i6++;
            ezVar = this;
        }
    }

    @Override
    public final boolean onNestedFling(View view, float f, float f2, boolean z) {
        return false;
    }

    @Override
    public final boolean onNestedPreFling(View view, float f, float f2) {
        hz hzVar = this.w;
        if (!hzVar.N && ((u22) hzVar).L3 && f2 < 0.0f) {
            return true;
        }
        return false;
    }

    @Override
    public final void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
        i22 i22Var;
        int currentItemTop;
        int max;
        hz hzVar = this.w;
        if (!hzVar.N && i2 != 0) {
            u22 u22Var = (u22) hzVar;
            int i3 = 0;
            if (i2 < 0) {
                if (u22Var.L3) {
                    i3 = i2;
                } else if (u22Var.y0(view) && (currentItemTop = (i22Var = u22Var.H1).getCurrentItemTop()) != Integer.MAX_VALUE && (-i2) > (max = Math.max(0, u22Var.n0(i22Var) - currentItemTop))) {
                    u22Var.u0();
                    i3 = i2 + max;
                }
            }
            if (i3 != 0) {
                iArr[1] = i3;
                return;
            }
        }
        if (!hzVar.N && hzVar.J) {
            b();
            if (hzVar.d.getTranslationY() > 0.0f && i2 > 0) {
                iArr[1] = i2;
                ((u22) hzVar).c0();
                if (!this.n) {
                    this.n = true;
                    this.r = hzVar.d.getTranslationY();
                }
                d22 d22Var = hzVar.d;
                d22Var.setTranslationY(Math.max(0.0f, d22Var.getTranslationY() - i2));
                invalidate();
            }
        }
    }

    @Override
    public final void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        int i5;
        hz hzVar = this.w;
        if (!hzVar.N) {
            if (i4 < 0 && hzVar.d.getTranslationY() == 0.0f) {
                int i6 = -i4;
                u22 u22Var = (u22) hzVar;
                if (!u22Var.L3 && !u22Var.y0(view)) {
                    i5 = 0;
                } else {
                    if (!u22Var.L3) {
                        u22Var.u0();
                    }
                    i5 = i6;
                }
                i4 += Math.max(0, Math.min(i6, i5));
            }
            if (hzVar.J && !this.f) {
                b();
                if (i4 != 0) {
                    ((u22) hzVar).c0();
                    if (!this.n) {
                        this.n = true;
                        this.r = hzVar.d.getTranslationY();
                    }
                    d22 d22Var = hzVar.d;
                    d22Var.setTranslationY(Math.max(0.0f, d22Var.getTranslationY() - i4));
                    invalidate();
                }
            }
        }
    }

    @Override
    public final void onNestedScrollAccepted(View view, View view2, int i) {
        boolean z;
        this.a.b = i;
        hz hzVar = this.w;
        u22 u22Var = (u22) hzVar;
        boolean z2 = false;
        u22Var.L3 = false;
        if (!hzVar.N && u22Var.y0(view2)) {
            z = true;
        } else {
            z = false;
        }
        this.f = z;
        this.h = false;
        this.n = false;
        if (!hzVar.N && hzVar.J) {
            if (this.c != null) {
                z2 = true;
            }
            this.h = z2;
            b();
        }
    }

    @Override
    public final boolean onStartNestedScroll(View view, View view2, int i) {
        hz hzVar = this.w;
        if (!hzVar.N) {
            if (!hzVar.J) {
                u22 u22Var = (u22) hzVar;
                if (!u22Var.L3 && !u22Var.y0(view2)) {
                    return false;
                }
            }
            if (i == 2) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void onStopNestedScroll(View view) {
        boolean z;
        this.a.b = 0;
        boolean z2 = this.f;
        hz hzVar = this.w;
        float f = 0.0f;
        if (z2) {
            this.f = false;
            if (this.h && !hzVar.N && hzVar.J && hzVar.d.getTranslationY() > 0.0f) {
                a();
            }
        } else if (!hzVar.N && hzVar.J) {
            if (!this.n) {
                if (hzVar.y == null && this.c == null && hzVar.d.getTranslationY() > 0.0f) {
                    a();
                    return;
                }
                return;
            }
            float translationY = hzVar.d.getTranslationY() - this.r;
            float d1 = bm.d1(false, 0.8f);
            VelocityTracker velocityTracker = hzVar.m0;
            if (velocityTracker != null) {
                velocityTracker.computeCurrentVelocity(1000);
                int i = hzVar.n0;
                VelocityTracker velocityTracker2 = hzVar.m0;
                if (i >= 0) {
                    f = velocityTracker2.getYVelocity(i);
                } else {
                    f = velocityTracker2.getYVelocity();
                }
            }
            if (!hzVar.o0 && f >= bm.M(700.0f) && translationY >= bm.M(24.0f)) {
                z = true;
            } else {
                z = false;
            }
            if (f > (-bm.M(400.0f)) && (translationY >= d1 || z)) {
                boolean z3 = hzVar.K;
                hzVar.K = false;
                hzVar.dismiss();
                hzVar.K = z3;
                if (!hzVar.N) {
                    a();
                    return;
                }
                return;
            }
            a();
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return c(motionEvent);
    }

    @Override
    public final void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (!z) {
            this.s = false;
        }
    }

    @Override
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        if (this.d) {
            c(null);
        }
        super.requestDisallowInterceptTouchEvent(z);
    }

    @Override
    public final void updateColors() {
        u22 u22Var = (u22) this.w;
        try {
            u22Var.N();
            u22Var.o1();
            int u0 = p0c.u0(p0c.d5, u22Var.a);
            t7 t7Var = u22Var.w2;
            if (t7Var != null && u0 != u22Var.V3) {
                u22Var.V3 = u0;
                t7Var.setIconColor(u0);
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
