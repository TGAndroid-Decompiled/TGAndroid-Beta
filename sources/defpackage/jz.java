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
public final class jz extends FrameLayout implements c6c {
    public final mg9 a;
    public final Paint b;
    public AnimatorSet c;
    public boolean d;
    public int e;
    public boolean f;
    public boolean h;
    public boolean n;
    public float r;
    public boolean s;
    public final mz w;

    public jz(mz mzVar, Context context) {
        super(context);
        this.w = mzVar;
        this.b = new Paint();
        this.e = -1;
        this.a = new mg9((byte) 3);
        setWillNotDraw(false);
    }

    public final void a() {
        mz mzVar = this.w;
        float translationY = mzVar.d.getTranslationY();
        float c1 = cm.c1(false, 0.8f);
        b();
        this.d = false;
        this.c = new AnimatorSet();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new f0(this, (byte) 10));
        this.c.playTogether(ObjectAnimator.ofFloat(mzVar.d, View.TRANSLATION_Y, 0.0f), ofFloat);
        this.c.setDuration((int) (Math.min(1.0f, Math.max(0.0f, translationY) / c1) * 250.0f));
        this.c.setInterpolator(i83.f);
        this.c.addListener(new g0(this, (byte) 15));
        v18.e().k(v18.l1, 512);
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
        mz mzVar = this.w;
        if (mzVar.Q) {
            return false;
        }
        d42 d42Var = (d42) mzVar;
        if (!d42Var.K1.v(motionEvent)) {
            if (d42Var.K1.d() && motionEvent != null && ((motionEvent.getAction() == 0 || motionEvent.getAction() == 2) && !this.d && motionEvent.getPointerCount() == 1)) {
                if (mzVar.n(motionEvent.getX(), motionEvent.getY())) {
                    if (d42Var.K1.z()) {
                        d42Var.dismiss();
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
                if (!mzVar.Q && this.c == null && mzVar.y == null && mzVar.d.getTranslationY() > 0.0f) {
                    a();
                }
            }
        }
        return true;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        mz mzVar = this.w;
        if (mzVar.d != null && Build.VERSION.SDK_INT < 26) {
            lz lzVar = mzVar.W;
            if (lzVar.g == 0 && lzVar.e > 0) {
                Paint paint = this.b;
                paint.setColor(-16777216);
                canvas.drawRect(0.0f, getMeasuredHeight() - mzVar.W.e, getMeasuredWidth(), getMeasuredHeight(), paint);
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
                    mz mzVar = this.w;
                    if (mzVar.r(true)) {
                        post(new dz(mzVar, (byte) 4));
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
            pj4.g(e, true);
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
        setTag(2131296353, new iz(this, (byte) 0));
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
        mz mzVar = this.w;
        mzVar.s();
        VelocityTracker velocityTracker = mzVar.p0;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            mzVar.p0 = null;
        }
        mzVar.q0 = -1;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        mz mzVar = this.w;
        m32 m32Var = mzVar.d;
        if (m32Var != null) {
            float left = m32Var.getLeft() + mzVar.w;
            float right = mzVar.d.getRight() - mzVar.w;
            if (left > 0.0f) {
                canvas2 = canvas;
                mzVar.e(0.0f, 0.0f, left, getMeasuredHeight(), canvas2);
            } else {
                canvas2 = canvas;
            }
            if (right < getMeasuredWidth()) {
                mzVar.e(right, 0.0f, getMeasuredWidth(), getMeasuredHeight(), canvas2);
            }
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        o1 o1Var;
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
        mz mzVar = this.w;
        Rect rect = mzVar.m0;
        boolean z5 = true;
        mzVar.T--;
        m32 m32Var = mzVar.d;
        boolean z6 = false;
        if (m32Var != null) {
            int measuredHeight = (i4 - i2) - m32Var.getMeasuredHeight();
            lz lzVar = mzVar.W;
            int i10 = lzVar.b;
            int i11 = i3 - i;
            int measuredWidth2 = ((((i11 - i10) - lzVar.d) - mzVar.d.getMeasuredWidth()) / 2) + i10;
            if (mzVar.g(rect) && rect.width() < i11) {
                measuredWidth2 = dff.b(rect.centerX() - (mzVar.d.getMeasuredWidth() / 2), 0, Math.max(0, i11 - mzVar.d.getMeasuredWidth()));
            }
            m32 m32Var2 = mzVar.d;
            m32Var2.layout(measuredWidth2, measuredHeight, m32Var2.getMeasuredWidth() + measuredWidth2, mzVar.d.getMeasuredHeight() + measuredHeight);
        }
        int childCount = getChildCount();
        int i12 = 0;
        while (i12 < childCount) {
            View childAt = getChildAt(i12);
            if (childAt.getVisibility() != 8 && childAt != mzVar.d) {
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = ((d42) mzVar).s1;
                fpd fpdVar = chatAttachAlertPhotoLayout.A0;
                ld ldVar = chatAttachAlertPhotoLayout.y0;
                a82 a82Var = chatAttachAlertPhotoLayout.N;
                TextView textView = chatAttachAlertPhotoLayout.E0;
                int i13 = i3 - i;
                int i14 = i4 - i2;
                if (i13 < i14) {
                    z4 = z5;
                } else {
                    z4 = z6;
                }
                lz lzVar2 = chatAttachAlertPhotoLayout.d.W;
                int i15 = lzVar2.e;
                if (!z4) {
                    i5 = i3 - lzVar2.d;
                } else {
                    i5 = i3;
                }
                if (childAt == ldVar) {
                    if (z4) {
                        if (a82Var.getVisibility() == 0) {
                            ldVar.layout(0, ny6.y(222.0f, i4, i15), i13, ny6.y(96.0f, i4, i15));
                        } else {
                            ldVar.layout(0, ny6.y(126.0f, i4, i15), i13, i4 - i15);
                        }
                    } else if (a82Var.getVisibility() == 0) {
                        ldVar.layout(ny6.y(222.0f, i5, i15), 0, i5 - cm.M(96.0f), i14 - i15);
                    } else {
                        ldVar.layout(ny6.y(126.0f, i5, i15), 0, i5, i14 - i15);
                    }
                } else if (childAt == fpdVar) {
                    if (z4) {
                        if (a82Var.getVisibility() == 0) {
                            fpdVar.layout(0, ny6.y(310.0f, i4, i15), i13, ny6.y(260.0f, i4, i15));
                        } else {
                            fpdVar.layout(0, ny6.y(176.0f, i4, i15), i13, ny6.y(126.0f, i4, i15));
                        }
                    } else if (a82Var.getVisibility() == 0) {
                        fpdVar.layout(ny6.y(310.0f, i5, i15), 0, i5 - cm.M(260.0f), i14 - i15);
                    } else {
                        fpdVar.layout(ny6.y(176.0f, i5, i15), 0, i5 - cm.M(126.0f), i14 - i15);
                    }
                } else if (childAt == textView) {
                    if (z4) {
                        M = (i13 - textView.getMeasuredWidth()) / 2;
                        int M2 = i4 - cm.M(167.0f);
                        textView.setRotation(0.0f);
                        if (a82Var.getVisibility() == 0) {
                            M2 -= cm.M(96.0f);
                        }
                        measuredWidth = M2 - i15;
                    } else {
                        M = i5 - cm.M(167.0f);
                        measuredWidth = (textView.getMeasuredWidth() / 2) + (i14 / 2);
                        textView.setRotation(-90.0f);
                        if (a82Var.getVisibility() == 0) {
                            M -= cm.M(96.0f);
                        }
                    }
                    textView.layout(M, measuredWidth, textView.getMeasuredWidth() + M, textView.getMeasuredHeight() + measuredWidth);
                } else if (childAt == a82Var) {
                    if (z4) {
                        int y = ny6.y(88.0f, i14, i15);
                        z3 = false;
                        childAt.layout(0, y, childAt.getMeasuredWidth(), childAt.getMeasuredHeight() + y);
                    } else {
                        z3 = false;
                        int M3 = (i + i13) - cm.M(88.0f);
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
        if (mzVar.T == 0 && (o1Var = mzVar.R) != null) {
            cm.r(o1Var);
            o1Var.run();
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        boolean z;
        boolean z2;
        boolean z3;
        int i3;
        jz jzVar = this;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        mz mzVar = jzVar.w;
        Rect rect = mzVar.m0;
        int i4 = mzVar.j0;
        if (i4 != 0 && (i4 != size || mzVar.k0 != size2)) {
            z = true;
        } else {
            z = false;
        }
        mzVar.j0 = size;
        mzVar.k0 = size2;
        if (z) {
            d42 d42Var = (d42) mzVar;
            d42Var.E3 = 0;
            d42Var.F3 = 0;
            r32 r32Var = d42Var.K1;
            if (r32Var != null) {
                r32Var.S();
            }
            r32 r32Var2 = d42Var.L1;
            if (r32Var2 != null && r32Var2 != d42Var.K1) {
                r32Var2.S();
            }
            d42Var.I();
        }
        jzVar.setMeasuredDimension(size, size2);
        lz lzVar = mzVar.W;
        int i5 = (size - lzVar.b) - lzVar.d;
        if (i5 < size2) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (mzVar.d != null) {
            if (mzVar.m()) {
                i3 = (int) Math.min(cm.M(500.0f), Math.min(size, size2) * 0.8f);
            } else {
                if (!z2) {
                    i5 = (int) Math.max(i5 * 0.8f, Math.min(cm.M(480.0f), i5));
                }
                i3 = i5;
            }
            if (mzVar.g(rect) && rect.width() < size) {
                i3 = Math.min(i3, rect.width());
            }
            mzVar.d.measure(View.MeasureSpec.makeMeasureSpec(i3 + (mzVar.w << 1), 1073741824), View.MeasureSpec.makeMeasureSpec(size2, Integer.MIN_VALUE));
        }
        int childCount = jzVar.getChildCount();
        int i6 = 0;
        while (i6 < childCount) {
            View childAt = jzVar.getChildAt(i6);
            if (childAt.getVisibility() != 8 && childAt != mzVar.d) {
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = ((d42) mzVar).s1;
                q82 q82Var = chatAttachAlertPhotoLayout.P;
                a82 a82Var = chatAttachAlertPhotoLayout.N;
                zs zsVar = chatAttachAlertPhotoLayout.O;
                if (size < size2) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                l82 l82Var = chatAttachAlertPhotoLayout.h0;
                if (childAt == l82Var) {
                    if (chatAttachAlertPhotoLayout.q0 && !chatAttachAlertPhotoLayout.s0) {
                        l82Var.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
                    }
                    jzVar.measureChildWithMargins(childAt, View.MeasureSpec.makeMeasureSpec(size, 1073741824), 0, View.MeasureSpec.makeMeasureSpec(size2, 1073741824), 0);
                } else {
                    ld ldVar = chatAttachAlertPhotoLayout.y0;
                    if (childAt == ldVar) {
                        if (z3) {
                            ldVar.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(cm.M(126.0f), 1073741824));
                        } else {
                            ldVar.measure(View.MeasureSpec.makeMeasureSpec(cm.M(126.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
                        }
                    } else {
                        fpd fpdVar = chatAttachAlertPhotoLayout.A0;
                        if (childAt == fpdVar) {
                            if (z3) {
                                fpdVar.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(cm.M(50.0f), 1073741824));
                            } else {
                                fpdVar.measure(View.MeasureSpec.makeMeasureSpec(cm.M(50.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
                            }
                        } else {
                            if (childAt == a82Var) {
                                chatAttachAlertPhotoLayout.Y0 = true;
                                if (z3) {
                                    a82Var.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(cm.M(80.0f), 1073741824));
                                    if (zsVar.o) {
                                        a82Var.setPadding(cm.M(8.0f), 0, cm.M(8.0f), 0);
                                        zsVar.i1(0);
                                        q82Var.f();
                                    }
                                } else {
                                    a82Var.measure(View.MeasureSpec.makeMeasureSpec(cm.M(80.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
                                    if (!zsVar.o) {
                                        a82Var.setPadding(0, cm.M(8.0f), 0, cm.M(8.0f));
                                        zsVar.i1(1);
                                        q82Var.f();
                                    }
                                }
                                chatAttachAlertPhotoLayout.Y0 = false;
                            }
                            jzVar.measureChildWithMargins(childAt, View.MeasureSpec.makeMeasureSpec(size, 1073741824), 0, View.MeasureSpec.makeMeasureSpec(size2, 1073741824), 0);
                        }
                    }
                }
            }
            i6++;
            jzVar = this;
        }
    }

    @Override
    public final boolean onNestedFling(View view, float f, float f2, boolean z) {
        return false;
    }

    @Override
    public final boolean onNestedPreFling(View view, float f, float f2) {
        mz mzVar = this.w;
        if (!mzVar.Q && ((d42) mzVar).O3 && f2 < 0.0f) {
            return true;
        }
        return false;
    }

    @Override
    public final void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
        r32 r32Var;
        int currentItemTop;
        int max;
        mz mzVar = this.w;
        if (!mzVar.Q && i2 != 0) {
            d42 d42Var = (d42) mzVar;
            int i3 = 0;
            if (i2 < 0) {
                if (d42Var.O3) {
                    i3 = i2;
                } else if (d42Var.x0(view) && (currentItemTop = (r32Var = d42Var.K1).getCurrentItemTop()) != Integer.MAX_VALUE && (-i2) > (max = Math.max(0, d42Var.n0(r32Var) - currentItemTop))) {
                    d42Var.t0();
                    i3 = i2 + max;
                }
            }
            if (i3 != 0) {
                iArr[1] = i3;
                return;
            }
        }
        if (!mzVar.Q && mzVar.M) {
            b();
            if (mzVar.d.getTranslationY() > 0.0f && i2 > 0) {
                iArr[1] = i2;
                ((d42) mzVar).c0();
                if (!this.n) {
                    this.n = true;
                    this.r = mzVar.d.getTranslationY();
                }
                m32 m32Var = mzVar.d;
                m32Var.setTranslationY(Math.max(0.0f, m32Var.getTranslationY() - i2));
                invalidate();
            }
        }
    }

    @Override
    public final void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        int i5;
        mz mzVar = this.w;
        if (!mzVar.Q) {
            if (i4 < 0 && mzVar.d.getTranslationY() == 0.0f) {
                int i6 = -i4;
                d42 d42Var = (d42) mzVar;
                if (!d42Var.O3 && !d42Var.x0(view)) {
                    i5 = 0;
                } else {
                    if (!d42Var.O3) {
                        d42Var.t0();
                    }
                    i5 = i6;
                }
                i4 += Math.max(0, Math.min(i6, i5));
            }
            if (mzVar.M && !this.f) {
                b();
                if (i4 != 0) {
                    ((d42) mzVar).c0();
                    if (!this.n) {
                        this.n = true;
                        this.r = mzVar.d.getTranslationY();
                    }
                    m32 m32Var = mzVar.d;
                    m32Var.setTranslationY(Math.max(0.0f, m32Var.getTranslationY() - i4));
                    invalidate();
                }
            }
        }
    }

    @Override
    public final void onNestedScrollAccepted(View view, View view2, int i) {
        boolean z;
        this.a.b = i;
        mz mzVar = this.w;
        d42 d42Var = (d42) mzVar;
        boolean z2 = false;
        d42Var.O3 = false;
        if (!mzVar.Q && d42Var.x0(view2)) {
            z = true;
        } else {
            z = false;
        }
        this.f = z;
        this.h = false;
        this.n = false;
        if (!mzVar.Q && mzVar.M) {
            if (this.c != null) {
                z2 = true;
            }
            this.h = z2;
            b();
        }
    }

    @Override
    public final boolean onStartNestedScroll(View view, View view2, int i) {
        mz mzVar = this.w;
        if (!mzVar.Q) {
            if (!mzVar.M) {
                d42 d42Var = (d42) mzVar;
                if (!d42Var.O3 && !d42Var.x0(view2)) {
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
        mz mzVar = this.w;
        float f = 0.0f;
        if (z2) {
            this.f = false;
            if (this.h && !mzVar.Q && mzVar.M && mzVar.d.getTranslationY() > 0.0f) {
                a();
            }
        } else if (!mzVar.Q && mzVar.M) {
            if (!this.n) {
                if (mzVar.y == null && this.c == null && mzVar.d.getTranslationY() > 0.0f) {
                    a();
                    return;
                }
                return;
            }
            float translationY = mzVar.d.getTranslationY() - this.r;
            float c1 = cm.c1(false, 0.8f);
            VelocityTracker velocityTracker = mzVar.p0;
            if (velocityTracker != null) {
                velocityTracker.computeCurrentVelocity(1000);
                int i = mzVar.q0;
                VelocityTracker velocityTracker2 = mzVar.p0;
                if (i >= 0) {
                    f = velocityTracker2.getYVelocity(i);
                } else {
                    f = velocityTracker2.getYVelocity();
                }
            }
            if (!mzVar.r0 && f >= cm.M(700.0f) && translationY >= cm.M(24.0f)) {
                z = true;
            } else {
                z = false;
            }
            if (f > (-cm.M(400.0f)) && (translationY >= c1 || z)) {
                boolean z3 = mzVar.N;
                mzVar.N = false;
                mzVar.dismiss();
                mzVar.N = z3;
                if (!mzVar.Q) {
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
        d42 d42Var = (d42) this.w;
        try {
            d42Var.N();
            d42Var.o1();
            int u0 = j6c.u0(j6c.d5, d42Var.a);
            t7 t7Var = d42Var.z2;
            if (t7Var != null && u0 != d42Var.Y3) {
                d42Var.Y3 = u0;
                t7Var.setIconColor(u0);
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
