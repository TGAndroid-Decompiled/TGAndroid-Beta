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
public final class j00 extends FrameLayout implements hrd {
    public final ai9 a;
    public final Paint b;
    public AnimatorSet c;
    public boolean d;
    public int e;
    public boolean f;
    public boolean h;
    public boolean n;
    public float r;
    public boolean s;
    public final m00 w;

    public j00(m00 m00Var, Context context) {
        super(context);
        this.w = m00Var;
        this.b = new Paint();
        this.e = -1;
        this.a = new ai9((byte) 3);
        setWillNotDraw(false);
    }

    public final void a() {
        m00 m00Var = this.w;
        float translationY = m00Var.d.getTranslationY();
        float d1 = an.d1(false, 0.8f);
        b();
        this.d = false;
        this.c = new AnimatorSet();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new f0(this, (byte) 11));
        this.c.playTogether(ObjectAnimator.ofFloat(m00Var.d, View.TRANSLATION_Y, 0.0f), ofFloat);
        this.c.setDuration((int) (Math.min(1.0f, Math.max(0.0f, translationY) / d1) * 250.0f));
        this.c.setInterpolator(d93.f);
        this.c.addListener(new g0(this, (byte) 17));
        e38.e().k(e38.l1, 512);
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
        m00 m00Var = this.w;
        if (m00Var.Q) {
            return false;
        }
        t42 t42Var = (t42) m00Var;
        if (!t42Var.K1.v(motionEvent)) {
            if (t42Var.K1.d() && motionEvent != null && ((motionEvent.getAction() == 0 || motionEvent.getAction() == 2) && !this.d && motionEvent.getPointerCount() == 1)) {
                if (m00Var.n(motionEvent.getX(), motionEvent.getY())) {
                    if (t42Var.K1.z()) {
                        t42Var.dismiss();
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
                if (!m00Var.Q && this.c == null && m00Var.y == null && m00Var.d.getTranslationY() > 0.0f) {
                    a();
                }
            }
        }
        return true;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        m00 m00Var = this.w;
        if (m00Var.d != null && Build.VERSION.SDK_INT < 26) {
            l00 l00Var = m00Var.W;
            if (l00Var.g == 0 && l00Var.e > 0) {
                Paint paint = this.b;
                paint.setColor(-16777216);
                canvas.drawRect(0.0f, getMeasuredHeight() - m00Var.W.e, getMeasuredWidth(), getMeasuredHeight(), paint);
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
                    m00 m00Var = this.w;
                    if (m00Var.r(true)) {
                        post(new c00(m00Var, (byte) 4));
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
            mk4.g(e, true);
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
        setTag(2131296353, new i00(this, (byte) 0));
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
        m00 m00Var = this.w;
        m00Var.s();
        VelocityTracker velocityTracker = m00Var.p0;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            m00Var.p0 = null;
        }
        m00Var.q0 = -1;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        m00 m00Var = this.w;
        c42 c42Var = m00Var.d;
        if (c42Var != null) {
            float left = c42Var.getLeft() + m00Var.w;
            float right = m00Var.d.getRight() - m00Var.w;
            if (left > 0.0f) {
                canvas2 = canvas;
                m00Var.e(0.0f, 0.0f, left, getMeasuredHeight(), canvas2);
            } else {
                canvas2 = canvas;
            }
            if (right < getMeasuredWidth()) {
                m00Var.e(right, 0.0f, getMeasuredWidth(), getMeasuredHeight(), canvas2);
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
        m00 m00Var = this.w;
        Rect rect = m00Var.m0;
        boolean z5 = true;
        m00Var.T--;
        c42 c42Var = m00Var.d;
        boolean z6 = false;
        if (c42Var != null) {
            int measuredHeight = (i4 - i2) - c42Var.getMeasuredHeight();
            l00 l00Var = m00Var.W;
            int i10 = l00Var.b;
            int i11 = i3 - i;
            int measuredWidth2 = ((((i11 - i10) - l00Var.d) - m00Var.d.getMeasuredWidth()) / 2) + i10;
            if (m00Var.g(rect) && rect.width() < i11) {
                measuredWidth2 = x0h.b(rect.centerX() - (m00Var.d.getMeasuredWidth() / 2), 0, Math.max(0, i11 - m00Var.d.getMeasuredWidth()));
            }
            c42 c42Var2 = m00Var.d;
            c42Var2.layout(measuredWidth2, measuredHeight, c42Var2.getMeasuredWidth() + measuredWidth2, m00Var.d.getMeasuredHeight() + measuredHeight);
        }
        int childCount = getChildCount();
        int i12 = 0;
        while (i12 < childCount) {
            View childAt = getChildAt(i12);
            if (childAt.getVisibility() != 8 && childAt != m00Var.d) {
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = ((t42) m00Var).s1;
                abf abfVar = chatAttachAlertPhotoLayout.A0;
                me meVar = chatAttachAlertPhotoLayout.y0;
                q82 q82Var = chatAttachAlertPhotoLayout.N;
                TextView textView = chatAttachAlertPhotoLayout.E0;
                int i13 = i3 - i;
                int i14 = i4 - i2;
                if (i13 < i14) {
                    z4 = z5;
                } else {
                    z4 = z6;
                }
                l00 l00Var2 = chatAttachAlertPhotoLayout.d.W;
                int i15 = l00Var2.e;
                if (!z4) {
                    i5 = i3 - l00Var2.d;
                } else {
                    i5 = i3;
                }
                if (childAt == meVar) {
                    if (z4) {
                        if (q82Var.getVisibility() == 0) {
                            meVar.layout(0, qz6.z(222.0f, i4, i15), i13, qz6.z(96.0f, i4, i15));
                        } else {
                            meVar.layout(0, qz6.z(126.0f, i4, i15), i13, i4 - i15);
                        }
                    } else if (q82Var.getVisibility() == 0) {
                        meVar.layout(qz6.z(222.0f, i5, i15), 0, i5 - an.M(96.0f), i14 - i15);
                    } else {
                        meVar.layout(qz6.z(126.0f, i5, i15), 0, i5, i14 - i15);
                    }
                } else if (childAt == abfVar) {
                    if (z4) {
                        if (q82Var.getVisibility() == 0) {
                            abfVar.layout(0, qz6.z(310.0f, i4, i15), i13, qz6.z(260.0f, i4, i15));
                        } else {
                            abfVar.layout(0, qz6.z(176.0f, i4, i15), i13, qz6.z(126.0f, i4, i15));
                        }
                    } else if (q82Var.getVisibility() == 0) {
                        abfVar.layout(qz6.z(310.0f, i5, i15), 0, i5 - an.M(260.0f), i14 - i15);
                    } else {
                        abfVar.layout(qz6.z(176.0f, i5, i15), 0, i5 - an.M(126.0f), i14 - i15);
                    }
                } else if (childAt == textView) {
                    if (z4) {
                        M = (i13 - textView.getMeasuredWidth()) / 2;
                        int M2 = i4 - an.M(167.0f);
                        textView.setRotation(0.0f);
                        if (q82Var.getVisibility() == 0) {
                            M2 -= an.M(96.0f);
                        }
                        measuredWidth = M2 - i15;
                    } else {
                        M = i5 - an.M(167.0f);
                        measuredWidth = (textView.getMeasuredWidth() / 2) + (i14 / 2);
                        textView.setRotation(-90.0f);
                        if (q82Var.getVisibility() == 0) {
                            M -= an.M(96.0f);
                        }
                    }
                    textView.layout(M, measuredWidth, textView.getMeasuredWidth() + M, textView.getMeasuredHeight() + measuredWidth);
                } else if (childAt == q82Var) {
                    if (z4) {
                        int z7 = qz6.z(88.0f, i14, i15);
                        z3 = false;
                        childAt.layout(0, z7, childAt.getMeasuredWidth(), childAt.getMeasuredHeight() + z7);
                    } else {
                        z3 = false;
                        int M3 = (i + i13) - an.M(88.0f);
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
        if (m00Var.T == 0 && (o1Var = m00Var.R) != null) {
            an.r(o1Var);
            o1Var.run();
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        boolean z;
        boolean z2;
        boolean z3;
        int i3;
        j00 j00Var = this;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        m00 m00Var = j00Var.w;
        Rect rect = m00Var.m0;
        int i4 = m00Var.j0;
        if (i4 != 0 && (i4 != size || m00Var.k0 != size2)) {
            z = true;
        } else {
            z = false;
        }
        m00Var.j0 = size;
        m00Var.k0 = size2;
        if (z) {
            t42 t42Var = (t42) m00Var;
            t42Var.E3 = 0;
            t42Var.F3 = 0;
            h42 h42Var = t42Var.K1;
            if (h42Var != null) {
                h42Var.S();
            }
            h42 h42Var2 = t42Var.L1;
            if (h42Var2 != null && h42Var2 != t42Var.K1) {
                h42Var2.S();
            }
            t42Var.I();
        }
        j00Var.setMeasuredDimension(size, size2);
        l00 l00Var = m00Var.W;
        int i5 = (size - l00Var.b) - l00Var.d;
        if (i5 < size2) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (m00Var.d != null) {
            if (m00Var.m()) {
                i3 = (int) Math.min(an.M(500.0f), Math.min(size, size2) * 0.8f);
            } else {
                if (!z2) {
                    i5 = (int) Math.max(i5 * 0.8f, Math.min(an.M(480.0f), i5));
                }
                i3 = i5;
            }
            if (m00Var.g(rect) && rect.width() < size) {
                i3 = Math.min(i3, rect.width());
            }
            m00Var.d.measure(View.MeasureSpec.makeMeasureSpec(i3 + (m00Var.w << 1), 1073741824), View.MeasureSpec.makeMeasureSpec(size2, Integer.MIN_VALUE));
        }
        int childCount = j00Var.getChildCount();
        int i6 = 0;
        while (i6 < childCount) {
            View childAt = j00Var.getChildAt(i6);
            if (childAt.getVisibility() != 8 && childAt != m00Var.d) {
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = ((t42) m00Var).s1;
                g92 g92Var = chatAttachAlertPhotoLayout.P;
                q82 q82Var = chatAttachAlertPhotoLayout.N;
                yt ytVar = chatAttachAlertPhotoLayout.O;
                if (size < size2) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                b92 b92Var = chatAttachAlertPhotoLayout.h0;
                if (childAt == b92Var) {
                    if (chatAttachAlertPhotoLayout.q0 && !chatAttachAlertPhotoLayout.s0) {
                        b92Var.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
                    }
                    j00Var.measureChildWithMargins(childAt, View.MeasureSpec.makeMeasureSpec(size, 1073741824), 0, View.MeasureSpec.makeMeasureSpec(size2, 1073741824), 0);
                } else {
                    me meVar = chatAttachAlertPhotoLayout.y0;
                    if (childAt == meVar) {
                        if (z3) {
                            meVar.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(an.M(126.0f), 1073741824));
                        } else {
                            meVar.measure(View.MeasureSpec.makeMeasureSpec(an.M(126.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
                        }
                    } else {
                        abf abfVar = chatAttachAlertPhotoLayout.A0;
                        if (childAt == abfVar) {
                            if (z3) {
                                abfVar.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(an.M(50.0f), 1073741824));
                            } else {
                                abfVar.measure(View.MeasureSpec.makeMeasureSpec(an.M(50.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
                            }
                        } else {
                            if (childAt == q82Var) {
                                chatAttachAlertPhotoLayout.Y0 = true;
                                if (z3) {
                                    q82Var.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(an.M(80.0f), 1073741824));
                                    if (ytVar.o) {
                                        q82Var.setPadding(an.M(8.0f), 0, an.M(8.0f), 0);
                                        ytVar.i1(0);
                                        g92Var.f();
                                    }
                                } else {
                                    q82Var.measure(View.MeasureSpec.makeMeasureSpec(an.M(80.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
                                    if (!ytVar.o) {
                                        q82Var.setPadding(0, an.M(8.0f), 0, an.M(8.0f));
                                        ytVar.i1(1);
                                        g92Var.f();
                                    }
                                }
                                chatAttachAlertPhotoLayout.Y0 = false;
                            }
                            j00Var.measureChildWithMargins(childAt, View.MeasureSpec.makeMeasureSpec(size, 1073741824), 0, View.MeasureSpec.makeMeasureSpec(size2, 1073741824), 0);
                        }
                    }
                }
            }
            i6++;
            j00Var = this;
        }
    }

    @Override
    public final boolean onNestedFling(View view, float f, float f2, boolean z) {
        return false;
    }

    @Override
    public final boolean onNestedPreFling(View view, float f, float f2) {
        m00 m00Var = this.w;
        if (!m00Var.Q && ((t42) m00Var).O3 && f2 < 0.0f) {
            return true;
        }
        return false;
    }

    @Override
    public final void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
        h42 h42Var;
        int currentItemTop;
        int max;
        m00 m00Var = this.w;
        if (!m00Var.Q && i2 != 0) {
            t42 t42Var = (t42) m00Var;
            int i3 = 0;
            if (i2 < 0) {
                if (t42Var.O3) {
                    i3 = i2;
                } else if (t42Var.y0(view) && (currentItemTop = (h42Var = t42Var.K1).getCurrentItemTop()) != Integer.MAX_VALUE && (-i2) > (max = Math.max(0, t42Var.o0(h42Var) - currentItemTop))) {
                    t42Var.u0();
                    i3 = i2 + max;
                }
            }
            if (i3 != 0) {
                iArr[1] = i3;
                return;
            }
        }
        if (!m00Var.Q && m00Var.M) {
            b();
            if (m00Var.d.getTranslationY() > 0.0f && i2 > 0) {
                iArr[1] = i2;
                ((t42) m00Var).c0();
                if (!this.n) {
                    this.n = true;
                    this.r = m00Var.d.getTranslationY();
                }
                c42 c42Var = m00Var.d;
                c42Var.setTranslationY(Math.max(0.0f, c42Var.getTranslationY() - i2));
                invalidate();
            }
        }
    }

    @Override
    public final void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        int i5;
        m00 m00Var = this.w;
        if (!m00Var.Q) {
            if (i4 < 0 && m00Var.d.getTranslationY() == 0.0f) {
                int i6 = -i4;
                t42 t42Var = (t42) m00Var;
                if (!t42Var.O3 && !t42Var.y0(view)) {
                    i5 = 0;
                } else {
                    if (!t42Var.O3) {
                        t42Var.u0();
                    }
                    i5 = i6;
                }
                i4 += Math.max(0, Math.min(i6, i5));
            }
            if (m00Var.M && !this.f) {
                b();
                if (i4 != 0) {
                    ((t42) m00Var).c0();
                    if (!this.n) {
                        this.n = true;
                        this.r = m00Var.d.getTranslationY();
                    }
                    c42 c42Var = m00Var.d;
                    c42Var.setTranslationY(Math.max(0.0f, c42Var.getTranslationY() - i4));
                    invalidate();
                }
            }
        }
    }

    @Override
    public final void onNestedScrollAccepted(View view, View view2, int i) {
        boolean z;
        this.a.b = i;
        m00 m00Var = this.w;
        t42 t42Var = (t42) m00Var;
        boolean z2 = false;
        t42Var.O3 = false;
        if (!m00Var.Q && t42Var.y0(view2)) {
            z = true;
        } else {
            z = false;
        }
        this.f = z;
        this.h = false;
        this.n = false;
        if (!m00Var.Q && m00Var.M) {
            if (this.c != null) {
                z2 = true;
            }
            this.h = z2;
            b();
        }
    }

    @Override
    public final boolean onStartNestedScroll(View view, View view2, int i) {
        m00 m00Var = this.w;
        if (!m00Var.Q) {
            if (!m00Var.M) {
                t42 t42Var = (t42) m00Var;
                if (!t42Var.O3 && !t42Var.y0(view2)) {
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
        m00 m00Var = this.w;
        float f = 0.0f;
        if (z2) {
            this.f = false;
            if (this.h && !m00Var.Q && m00Var.M && m00Var.d.getTranslationY() > 0.0f) {
                a();
            }
        } else if (!m00Var.Q && m00Var.M) {
            if (!this.n) {
                if (m00Var.y == null && this.c == null && m00Var.d.getTranslationY() > 0.0f) {
                    a();
                    return;
                }
                return;
            }
            float translationY = m00Var.d.getTranslationY() - this.r;
            float d1 = an.d1(false, 0.8f);
            VelocityTracker velocityTracker = m00Var.p0;
            if (velocityTracker != null) {
                velocityTracker.computeCurrentVelocity(1000);
                int i = m00Var.q0;
                VelocityTracker velocityTracker2 = m00Var.p0;
                if (i >= 0) {
                    f = velocityTracker2.getYVelocity(i);
                } else {
                    f = velocityTracker2.getYVelocity();
                }
            }
            if (!m00Var.r0 && f >= an.M(700.0f) && translationY >= an.M(24.0f)) {
                z = true;
            } else {
                z = false;
            }
            if (f > (-an.M(400.0f)) && (translationY >= d1 || z)) {
                boolean z3 = m00Var.N;
                m00Var.N = false;
                m00Var.dismiss();
                m00Var.N = z3;
                if (!m00Var.Q) {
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
        t42 t42Var = (t42) this.w;
        try {
            t42Var.M();
            t42Var.o1();
            int u0 = ord.u0(ord.d5, t42Var.a);
            t7 t7Var = t42Var.z2;
            if (t7Var != null && u0 != t42Var.Y3) {
                t42Var.Y3 = u0;
                t7Var.setIconColor(u0);
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
