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
public final class l00 extends FrameLayout implements w6c {
    public final gh9 a;
    public final Paint b;
    public AnimatorSet c;
    public boolean d;
    public int e;
    public boolean f;
    public boolean h;
    public boolean n;
    public float r;
    public boolean s;
    public final o00 w;

    public l00(o00 o00Var, Context context) {
        super(context);
        this.w = o00Var;
        this.b = new Paint();
        this.e = -1;
        this.a = new gh9((byte) 3);
        setWillNotDraw(false);
    }

    public final void a() {
        o00 o00Var = this.w;
        float translationY = o00Var.d.getTranslationY();
        float d1 = cn.d1(false, 0.8f);
        b();
        this.d = false;
        this.c = new AnimatorSet();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new f0(this, (byte) 11));
        this.c.playTogether(ObjectAnimator.ofFloat(o00Var.d, View.TRANSLATION_Y, 0.0f), ofFloat);
        this.c.setDuration((int) (Math.min(1.0f, Math.max(0.0f, translationY) / d1) * 250.0f));
        this.c.setInterpolator(k93.f);
        this.c.addListener(new g0(this, (byte) 17));
        v28.e().k(v28.l1, 512);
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
        o00 o00Var = this.w;
        if (o00Var.Q) {
            return false;
        }
        y42 y42Var = (y42) o00Var;
        if (!y42Var.K1.v(motionEvent)) {
            if (y42Var.K1.d() && motionEvent != null && ((motionEvent.getAction() == 0 || motionEvent.getAction() == 2) && !this.d && motionEvent.getPointerCount() == 1)) {
                if (o00Var.n(motionEvent.getX(), motionEvent.getY())) {
                    if (y42Var.K1.A()) {
                        y42Var.dismiss();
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
                if (!o00Var.Q && this.c == null && o00Var.y == null && o00Var.d.getTranslationY() > 0.0f) {
                    a();
                }
            }
        }
        return true;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        o00 o00Var = this.w;
        if (o00Var.d != null && Build.VERSION.SDK_INT < 26) {
            n00 n00Var = o00Var.W;
            if (n00Var.g == 0 && n00Var.e > 0) {
                Paint paint = this.b;
                paint.setColor(-16777216);
                canvas.drawRect(0.0f, getMeasuredHeight() - o00Var.W.e, getMeasuredWidth(), getMeasuredHeight(), paint);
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
                    o00 o00Var = this.w;
                    if (o00Var.r(true)) {
                        post(new e00(o00Var, (byte) 4));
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
            rk4.g(e, true);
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
        setTag(2131296353, new k00(this, (byte) 0));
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
        o00 o00Var = this.w;
        o00Var.s();
        VelocityTracker velocityTracker = o00Var.p0;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            o00Var.p0 = null;
        }
        o00Var.q0 = -1;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        o00 o00Var = this.w;
        h42 h42Var = o00Var.d;
        if (h42Var != null) {
            float left = h42Var.getLeft() + o00Var.w;
            float right = o00Var.d.getRight() - o00Var.w;
            if (left > 0.0f) {
                canvas2 = canvas;
                o00Var.e(0.0f, 0.0f, left, getMeasuredHeight(), canvas2);
            } else {
                canvas2 = canvas;
            }
            if (right < getMeasuredWidth()) {
                o00Var.e(right, 0.0f, getMeasuredWidth(), getMeasuredHeight(), canvas2);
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
        o00 o00Var = this.w;
        Rect rect = o00Var.m0;
        boolean z5 = true;
        o00Var.T--;
        h42 h42Var = o00Var.d;
        boolean z6 = false;
        if (h42Var != null) {
            int measuredHeight = (i4 - i2) - h42Var.getMeasuredHeight();
            n00 n00Var = o00Var.W;
            int i10 = n00Var.b;
            int i11 = i3 - i;
            int measuredWidth2 = ((((i11 - i10) - n00Var.d) - o00Var.d.getMeasuredWidth()) / 2) + i10;
            if (o00Var.g(rect) && rect.width() < i11) {
                measuredWidth2 = igf.b(rect.centerX() - (o00Var.d.getMeasuredWidth() / 2), 0, Math.max(0, i11 - o00Var.d.getMeasuredWidth()));
            }
            h42 h42Var2 = o00Var.d;
            h42Var2.layout(measuredWidth2, measuredHeight, h42Var2.getMeasuredWidth() + measuredWidth2, o00Var.d.getMeasuredHeight() + measuredHeight);
        }
        int childCount = getChildCount();
        int i12 = 0;
        while (i12 < childCount) {
            View childAt = getChildAt(i12);
            if (childAt.getVisibility() != 8 && childAt != o00Var.d) {
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = ((y42) o00Var).s1;
                lqd lqdVar = chatAttachAlertPhotoLayout.A0;
                me meVar = chatAttachAlertPhotoLayout.y0;
                v82 v82Var = chatAttachAlertPhotoLayout.N;
                TextView textView = chatAttachAlertPhotoLayout.E0;
                int i13 = i3 - i;
                int i14 = i4 - i2;
                if (i13 < i14) {
                    z4 = z5;
                } else {
                    z4 = z6;
                }
                n00 n00Var2 = chatAttachAlertPhotoLayout.d.W;
                int i15 = n00Var2.e;
                if (!z4) {
                    i5 = i3 - n00Var2.d;
                } else {
                    i5 = i3;
                }
                if (childAt == meVar) {
                    if (z4) {
                        if (v82Var.getVisibility() == 0) {
                            meVar.layout(0, jz6.z(222.0f, i4, i15), i13, jz6.z(96.0f, i4, i15));
                        } else {
                            meVar.layout(0, jz6.z(126.0f, i4, i15), i13, i4 - i15);
                        }
                    } else if (v82Var.getVisibility() == 0) {
                        meVar.layout(jz6.z(222.0f, i5, i15), 0, i5 - cn.M(96.0f), i14 - i15);
                    } else {
                        meVar.layout(jz6.z(126.0f, i5, i15), 0, i5, i14 - i15);
                    }
                } else if (childAt == lqdVar) {
                    if (z4) {
                        if (v82Var.getVisibility() == 0) {
                            lqdVar.layout(0, jz6.z(310.0f, i4, i15), i13, jz6.z(260.0f, i4, i15));
                        } else {
                            lqdVar.layout(0, jz6.z(176.0f, i4, i15), i13, jz6.z(126.0f, i4, i15));
                        }
                    } else if (v82Var.getVisibility() == 0) {
                        lqdVar.layout(jz6.z(310.0f, i5, i15), 0, i5 - cn.M(260.0f), i14 - i15);
                    } else {
                        lqdVar.layout(jz6.z(176.0f, i5, i15), 0, i5 - cn.M(126.0f), i14 - i15);
                    }
                } else if (childAt == textView) {
                    if (z4) {
                        M = (i13 - textView.getMeasuredWidth()) / 2;
                        int M2 = i4 - cn.M(167.0f);
                        textView.setRotation(0.0f);
                        if (v82Var.getVisibility() == 0) {
                            M2 -= cn.M(96.0f);
                        }
                        measuredWidth = M2 - i15;
                    } else {
                        M = i5 - cn.M(167.0f);
                        measuredWidth = (textView.getMeasuredWidth() / 2) + (i14 / 2);
                        textView.setRotation(-90.0f);
                        if (v82Var.getVisibility() == 0) {
                            M -= cn.M(96.0f);
                        }
                    }
                    textView.layout(M, measuredWidth, textView.getMeasuredWidth() + M, textView.getMeasuredHeight() + measuredWidth);
                } else if (childAt == v82Var) {
                    if (z4) {
                        int z7 = jz6.z(88.0f, i14, i15);
                        z3 = false;
                        childAt.layout(0, z7, childAt.getMeasuredWidth(), childAt.getMeasuredHeight() + z7);
                    } else {
                        z3 = false;
                        int M3 = (i + i13) - cn.M(88.0f);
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
        if (o00Var.T == 0 && (o1Var = o00Var.R) != null) {
            cn.r(o1Var);
            o1Var.run();
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        boolean z;
        boolean z2;
        boolean z3;
        int i3;
        l00 l00Var = this;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        o00 o00Var = l00Var.w;
        Rect rect = o00Var.m0;
        int i4 = o00Var.j0;
        if (i4 != 0 && (i4 != size || o00Var.k0 != size2)) {
            z = true;
        } else {
            z = false;
        }
        o00Var.j0 = size;
        o00Var.k0 = size2;
        if (z) {
            y42 y42Var = (y42) o00Var;
            y42Var.E3 = 0;
            y42Var.F3 = 0;
            m42 m42Var = y42Var.K1;
            if (m42Var != null) {
                m42Var.S();
            }
            m42 m42Var2 = y42Var.L1;
            if (m42Var2 != null && m42Var2 != y42Var.K1) {
                m42Var2.S();
            }
            y42Var.J();
        }
        l00Var.setMeasuredDimension(size, size2);
        n00 n00Var = o00Var.W;
        int i5 = (size - n00Var.b) - n00Var.d;
        if (i5 < size2) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (o00Var.d != null) {
            if (o00Var.m()) {
                i3 = (int) Math.min(cn.M(500.0f), Math.min(size, size2) * 0.8f);
            } else {
                if (!z2) {
                    i5 = (int) Math.max(i5 * 0.8f, Math.min(cn.M(480.0f), i5));
                }
                i3 = i5;
            }
            if (o00Var.g(rect) && rect.width() < size) {
                i3 = Math.min(i3, rect.width());
            }
            o00Var.d.measure(View.MeasureSpec.makeMeasureSpec(i3 + (o00Var.w << 1), 1073741824), View.MeasureSpec.makeMeasureSpec(size2, Integer.MIN_VALUE));
        }
        int childCount = l00Var.getChildCount();
        int i6 = 0;
        while (i6 < childCount) {
            View childAt = l00Var.getChildAt(i6);
            if (childAt.getVisibility() != 8 && childAt != o00Var.d) {
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = ((y42) o00Var).s1;
                l92 l92Var = chatAttachAlertPhotoLayout.P;
                v82 v82Var = chatAttachAlertPhotoLayout.N;
                au auVar = chatAttachAlertPhotoLayout.O;
                if (size < size2) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                g92 g92Var = chatAttachAlertPhotoLayout.h0;
                if (childAt == g92Var) {
                    if (chatAttachAlertPhotoLayout.q0 && !chatAttachAlertPhotoLayout.s0) {
                        g92Var.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
                    }
                    l00Var.measureChildWithMargins(childAt, View.MeasureSpec.makeMeasureSpec(size, 1073741824), 0, View.MeasureSpec.makeMeasureSpec(size2, 1073741824), 0);
                } else {
                    me meVar = chatAttachAlertPhotoLayout.y0;
                    if (childAt == meVar) {
                        if (z3) {
                            meVar.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(cn.M(126.0f), 1073741824));
                        } else {
                            meVar.measure(View.MeasureSpec.makeMeasureSpec(cn.M(126.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
                        }
                    } else {
                        lqd lqdVar = chatAttachAlertPhotoLayout.A0;
                        if (childAt == lqdVar) {
                            if (z3) {
                                lqdVar.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(cn.M(50.0f), 1073741824));
                            } else {
                                lqdVar.measure(View.MeasureSpec.makeMeasureSpec(cn.M(50.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
                            }
                        } else {
                            if (childAt == v82Var) {
                                chatAttachAlertPhotoLayout.Y0 = true;
                                if (z3) {
                                    v82Var.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(cn.M(80.0f), 1073741824));
                                    if (auVar.o) {
                                        v82Var.setPadding(cn.M(8.0f), 0, cn.M(8.0f), 0);
                                        auVar.i1(0);
                                        l92Var.f();
                                    }
                                } else {
                                    v82Var.measure(View.MeasureSpec.makeMeasureSpec(cn.M(80.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
                                    if (!auVar.o) {
                                        v82Var.setPadding(0, cn.M(8.0f), 0, cn.M(8.0f));
                                        auVar.i1(1);
                                        l92Var.f();
                                    }
                                }
                                chatAttachAlertPhotoLayout.Y0 = false;
                            }
                            l00Var.measureChildWithMargins(childAt, View.MeasureSpec.makeMeasureSpec(size, 1073741824), 0, View.MeasureSpec.makeMeasureSpec(size2, 1073741824), 0);
                        }
                    }
                }
            }
            i6++;
            l00Var = this;
        }
    }

    @Override
    public final boolean onNestedFling(View view, float f, float f2, boolean z) {
        return false;
    }

    @Override
    public final boolean onNestedPreFling(View view, float f, float f2) {
        o00 o00Var = this.w;
        if (!o00Var.Q && ((y42) o00Var).O3 && f2 < 0.0f) {
            return true;
        }
        return false;
    }

    @Override
    public final void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
        m42 m42Var;
        int currentItemTop;
        int max;
        o00 o00Var = this.w;
        if (!o00Var.Q && i2 != 0) {
            y42 y42Var = (y42) o00Var;
            int i3 = 0;
            if (i2 < 0) {
                if (y42Var.O3) {
                    i3 = i2;
                } else if (y42Var.y0(view) && (currentItemTop = (m42Var = y42Var.K1).getCurrentItemTop()) != Integer.MAX_VALUE && (-i2) > (max = Math.max(0, y42Var.n0(m42Var) - currentItemTop))) {
                    y42Var.t0();
                    i3 = i2 + max;
                }
            }
            if (i3 != 0) {
                iArr[1] = i3;
                return;
            }
        }
        if (!o00Var.Q && o00Var.M) {
            b();
            if (o00Var.d.getTranslationY() > 0.0f && i2 > 0) {
                iArr[1] = i2;
                ((y42) o00Var).c0();
                if (!this.n) {
                    this.n = true;
                    this.r = o00Var.d.getTranslationY();
                }
                h42 h42Var = o00Var.d;
                h42Var.setTranslationY(Math.max(0.0f, h42Var.getTranslationY() - i2));
                invalidate();
            }
        }
    }

    @Override
    public final void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        int i5;
        o00 o00Var = this.w;
        if (!o00Var.Q) {
            if (i4 < 0 && o00Var.d.getTranslationY() == 0.0f) {
                int i6 = -i4;
                y42 y42Var = (y42) o00Var;
                if (!y42Var.O3 && !y42Var.y0(view)) {
                    i5 = 0;
                } else {
                    if (!y42Var.O3) {
                        y42Var.t0();
                    }
                    i5 = i6;
                }
                i4 += Math.max(0, Math.min(i6, i5));
            }
            if (o00Var.M && !this.f) {
                b();
                if (i4 != 0) {
                    ((y42) o00Var).c0();
                    if (!this.n) {
                        this.n = true;
                        this.r = o00Var.d.getTranslationY();
                    }
                    h42 h42Var = o00Var.d;
                    h42Var.setTranslationY(Math.max(0.0f, h42Var.getTranslationY() - i4));
                    invalidate();
                }
            }
        }
    }

    @Override
    public final void onNestedScrollAccepted(View view, View view2, int i) {
        boolean z;
        this.a.b = i;
        o00 o00Var = this.w;
        y42 y42Var = (y42) o00Var;
        boolean z2 = false;
        y42Var.O3 = false;
        if (!o00Var.Q && y42Var.y0(view2)) {
            z = true;
        } else {
            z = false;
        }
        this.f = z;
        this.h = false;
        this.n = false;
        if (!o00Var.Q && o00Var.M) {
            if (this.c != null) {
                z2 = true;
            }
            this.h = z2;
            b();
        }
    }

    @Override
    public final boolean onStartNestedScroll(View view, View view2, int i) {
        o00 o00Var = this.w;
        if (!o00Var.Q) {
            if (!o00Var.M) {
                y42 y42Var = (y42) o00Var;
                if (!y42Var.O3 && !y42Var.y0(view2)) {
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
        o00 o00Var = this.w;
        float f = 0.0f;
        if (z2) {
            this.f = false;
            if (this.h && !o00Var.Q && o00Var.M && o00Var.d.getTranslationY() > 0.0f) {
                a();
            }
        } else if (!o00Var.Q && o00Var.M) {
            if (!this.n) {
                if (o00Var.y == null && this.c == null && o00Var.d.getTranslationY() > 0.0f) {
                    a();
                    return;
                }
                return;
            }
            float translationY = o00Var.d.getTranslationY() - this.r;
            float d1 = cn.d1(false, 0.8f);
            VelocityTracker velocityTracker = o00Var.p0;
            if (velocityTracker != null) {
                velocityTracker.computeCurrentVelocity(1000);
                int i = o00Var.q0;
                VelocityTracker velocityTracker2 = o00Var.p0;
                if (i >= 0) {
                    f = velocityTracker2.getYVelocity(i);
                } else {
                    f = velocityTracker2.getYVelocity();
                }
            }
            if (!o00Var.r0 && f >= cn.M(700.0f) && translationY >= cn.M(24.0f)) {
                z = true;
            } else {
                z = false;
            }
            if (f > (-cn.M(400.0f)) && (translationY >= d1 || z)) {
                boolean z3 = o00Var.N;
                o00Var.N = false;
                o00Var.dismiss();
                o00Var.N = z3;
                if (!o00Var.Q) {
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
        y42 y42Var = (y42) this.w;
        try {
            y42Var.N();
            y42Var.o1();
            int u0 = d7c.u0(d7c.d5, y42Var.a);
            t7 t7Var = y42Var.z2;
            if (t7Var != null && u0 != y42Var.Y3) {
                y42Var.Y3 = u0;
                t7Var.setIconColor(u0);
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
