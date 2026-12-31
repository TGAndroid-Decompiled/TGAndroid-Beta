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
public final class qz extends FrameLayout implements tue {
    public final n59 a;
    public final Paint b;
    public AnimatorSet c;
    public boolean d;
    public int e;
    public boolean f;
    public boolean h;
    public boolean n;
    public float r;
    public boolean s;
    public final tz w;

    public qz(tz tzVar, Context context) {
        super(context);
        this.w = tzVar;
        this.b = new Paint();
        this.e = -1;
        this.a = new n59((byte) 3);
        setWillNotDraw(false);
    }

    public final void a() {
        tz tzVar = this.w;
        float translationY = tzVar.d.getTranslationY();
        float d1 = pm.d1(false, 0.8f);
        b();
        this.d = false;
        this.c = new AnimatorSet();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new f0(this, (byte) 11));
        this.c.playTogether(ObjectAnimator.ofFloat(tzVar.d, View.TRANSLATION_Y, 0.0f), ofFloat);
        this.c.setDuration((int) (Math.min(1.0f, Math.max(0.0f, translationY) / d1) * 250.0f));
        this.c.setInterpolator(t43.f);
        this.c.addListener(new g0(this, (byte) 16));
        ws7.e().k(ws7.l1, 512);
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
        tz tzVar = this.w;
        if (tzVar.Q) {
            return false;
        }
        s12 s12Var = (s12) tzVar;
        if (!s12Var.K1.v(motionEvent)) {
            if (s12Var.K1.d() && motionEvent != null && ((motionEvent.getAction() == 0 || motionEvent.getAction() == 2) && !this.d && motionEvent.getPointerCount() == 1)) {
                if (tzVar.n(motionEvent.getX(), motionEvent.getY())) {
                    if (s12Var.K1.z()) {
                        s12Var.dismiss();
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
                if (!tzVar.Q && this.c == null && tzVar.y == null && tzVar.d.getTranslationY() > 0.0f) {
                    a();
                }
            }
        }
        return true;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        tz tzVar = this.w;
        if (tzVar.d != null && Build.VERSION.SDK_INT < 26) {
            sz szVar = tzVar.W;
            if (szVar.g == 0 && szVar.e > 0) {
                Paint paint = this.b;
                paint.setColor(-16777216);
                canvas.drawRect(0.0f, getMeasuredHeight() - tzVar.W.e, getMeasuredWidth(), getMeasuredHeight(), paint);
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
                    tz tzVar = this.w;
                    if (tzVar.r(true)) {
                        post(new jz(tzVar, (byte) 4));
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
            qe4.g(e, true);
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
        setTag(2131296353, new pz(this, (byte) 0));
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
        tz tzVar = this.w;
        tzVar.s();
        VelocityTracker velocityTracker = tzVar.p0;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            tzVar.p0 = null;
        }
        tzVar.q0 = -1;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        tz tzVar = this.w;
        c12 c12Var = tzVar.d;
        if (c12Var != null) {
            float left = c12Var.getLeft() + tzVar.w;
            float right = tzVar.d.getRight() - tzVar.w;
            if (left > 0.0f) {
                canvas2 = canvas;
                tzVar.e(0.0f, 0.0f, left, getMeasuredHeight(), canvas2);
            } else {
                canvas2 = canvas;
            }
            if (right < getMeasuredWidth()) {
                tzVar.e(right, 0.0f, getMeasuredWidth(), getMeasuredHeight(), canvas2);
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
        tz tzVar = this.w;
        Rect rect = tzVar.m0;
        boolean z5 = true;
        tzVar.T--;
        c12 c12Var = tzVar.d;
        boolean z6 = false;
        if (c12Var != null) {
            int measuredHeight = (i4 - i2) - c12Var.getMeasuredHeight();
            sz szVar = tzVar.W;
            int i10 = szVar.b;
            int i11 = i3 - i;
            int measuredWidth2 = ((((i11 - i10) - szVar.d) - tzVar.d.getMeasuredWidth()) / 2) + i10;
            if (tzVar.g(rect) && rect.width() < i11) {
                measuredWidth2 = o3i.b(rect.centerX() - (tzVar.d.getMeasuredWidth() / 2), 0, Math.max(0, i11 - tzVar.d.getMeasuredWidth()));
            }
            c12 c12Var2 = tzVar.d;
            c12Var2.layout(measuredWidth2, measuredHeight, c12Var2.getMeasuredWidth() + measuredWidth2, tzVar.d.getMeasuredHeight() + measuredHeight);
        }
        int childCount = getChildCount();
        int i12 = 0;
        while (i12 < childCount) {
            View childAt = getChildAt(i12);
            if (childAt.getVisibility() != 8 && childAt != tzVar.d) {
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = ((s12) tzVar).s1;
                ucg ucgVar = chatAttachAlertPhotoLayout.A0;
                ke keVar = chatAttachAlertPhotoLayout.y0;
                n52 n52Var = chatAttachAlertPhotoLayout.N;
                TextView textView = chatAttachAlertPhotoLayout.E0;
                int i13 = i3 - i;
                int i14 = i4 - i2;
                if (i13 < i14) {
                    z4 = z5;
                } else {
                    z4 = z6;
                }
                sz szVar2 = chatAttachAlertPhotoLayout.d.W;
                int i15 = szVar2.e;
                if (!z4) {
                    i5 = i3 - szVar2.d;
                } else {
                    i5 = i3;
                }
                if (childAt == keVar) {
                    if (z4) {
                        if (n52Var.getVisibility() == 0) {
                            keVar.layout(0, zo6.A(222.0f, i4, i15), i13, zo6.A(96.0f, i4, i15));
                        } else {
                            keVar.layout(0, zo6.A(126.0f, i4, i15), i13, i4 - i15);
                        }
                    } else if (n52Var.getVisibility() == 0) {
                        keVar.layout(zo6.A(222.0f, i5, i15), 0, i5 - pm.M(96.0f), i14 - i15);
                    } else {
                        keVar.layout(zo6.A(126.0f, i5, i15), 0, i5, i14 - i15);
                    }
                } else if (childAt == ucgVar) {
                    if (z4) {
                        if (n52Var.getVisibility() == 0) {
                            ucgVar.layout(0, zo6.A(310.0f, i4, i15), i13, zo6.A(260.0f, i4, i15));
                        } else {
                            ucgVar.layout(0, zo6.A(176.0f, i4, i15), i13, zo6.A(126.0f, i4, i15));
                        }
                    } else if (n52Var.getVisibility() == 0) {
                        ucgVar.layout(zo6.A(310.0f, i5, i15), 0, i5 - pm.M(260.0f), i14 - i15);
                    } else {
                        ucgVar.layout(zo6.A(176.0f, i5, i15), 0, i5 - pm.M(126.0f), i14 - i15);
                    }
                } else if (childAt == textView) {
                    if (z4) {
                        M = (i13 - textView.getMeasuredWidth()) / 2;
                        int M2 = i4 - pm.M(167.0f);
                        textView.setRotation(0.0f);
                        if (n52Var.getVisibility() == 0) {
                            M2 -= pm.M(96.0f);
                        }
                        measuredWidth = M2 - i15;
                    } else {
                        M = i5 - pm.M(167.0f);
                        measuredWidth = (textView.getMeasuredWidth() / 2) + (i14 / 2);
                        textView.setRotation(-90.0f);
                        if (n52Var.getVisibility() == 0) {
                            M -= pm.M(96.0f);
                        }
                    }
                    textView.layout(M, measuredWidth, textView.getMeasuredWidth() + M, textView.getMeasuredHeight() + measuredWidth);
                } else if (childAt == n52Var) {
                    if (z4) {
                        int A = zo6.A(88.0f, i14, i15);
                        z3 = false;
                        childAt.layout(0, A, childAt.getMeasuredWidth(), childAt.getMeasuredHeight() + A);
                    } else {
                        z3 = false;
                        int M3 = (i + i13) - pm.M(88.0f);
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
        if (tzVar.T == 0 && (o1Var = tzVar.R) != null) {
            pm.r(o1Var);
            o1Var.run();
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        boolean z;
        boolean z2;
        boolean z3;
        int i3;
        qz qzVar = this;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        tz tzVar = qzVar.w;
        Rect rect = tzVar.m0;
        int i4 = tzVar.j0;
        if (i4 != 0 && (i4 != size || tzVar.k0 != size2)) {
            z = true;
        } else {
            z = false;
        }
        tzVar.j0 = size;
        tzVar.k0 = size2;
        if (z) {
            s12 s12Var = (s12) tzVar;
            s12Var.E3 = 0;
            s12Var.F3 = 0;
            g12 g12Var = s12Var.K1;
            if (g12Var != null) {
                g12Var.S();
            }
            g12 g12Var2 = s12Var.L1;
            if (g12Var2 != null && g12Var2 != s12Var.K1) {
                g12Var2.S();
            }
            s12Var.I();
        }
        qzVar.setMeasuredDimension(size, size2);
        sz szVar = tzVar.W;
        int i5 = (size - szVar.b) - szVar.d;
        if (i5 < size2) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (tzVar.d != null) {
            if (tzVar.m()) {
                i3 = (int) Math.min(pm.M(500.0f), Math.min(size, size2) * 0.8f);
            } else {
                if (!z2) {
                    i5 = (int) Math.max(i5 * 0.8f, Math.min(pm.M(480.0f), i5));
                }
                i3 = i5;
            }
            if (tzVar.g(rect) && rect.width() < size) {
                i3 = Math.min(i3, rect.width());
            }
            tzVar.d.measure(View.MeasureSpec.makeMeasureSpec(i3 + (tzVar.w << 1), 1073741824), View.MeasureSpec.makeMeasureSpec(size2, Integer.MIN_VALUE));
        }
        int childCount = qzVar.getChildCount();
        int i6 = 0;
        while (i6 < childCount) {
            View childAt = qzVar.getChildAt(i6);
            if (childAt.getVisibility() != 8 && childAt != tzVar.d) {
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = ((s12) tzVar).s1;
                c62 c62Var = chatAttachAlertPhotoLayout.P;
                n52 n52Var = chatAttachAlertPhotoLayout.N;
                nt ntVar = chatAttachAlertPhotoLayout.O;
                if (size < size2) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                x52 x52Var = chatAttachAlertPhotoLayout.h0;
                if (childAt == x52Var) {
                    if (chatAttachAlertPhotoLayout.q0 && !chatAttachAlertPhotoLayout.s0) {
                        x52Var.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
                    }
                    qzVar.measureChildWithMargins(childAt, View.MeasureSpec.makeMeasureSpec(size, 1073741824), 0, View.MeasureSpec.makeMeasureSpec(size2, 1073741824), 0);
                } else {
                    ke keVar = chatAttachAlertPhotoLayout.y0;
                    if (childAt == keVar) {
                        if (z3) {
                            keVar.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(pm.M(126.0f), 1073741824));
                        } else {
                            keVar.measure(View.MeasureSpec.makeMeasureSpec(pm.M(126.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
                        }
                    } else {
                        ucg ucgVar = chatAttachAlertPhotoLayout.A0;
                        if (childAt == ucgVar) {
                            if (z3) {
                                ucgVar.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(pm.M(50.0f), 1073741824));
                            } else {
                                ucgVar.measure(View.MeasureSpec.makeMeasureSpec(pm.M(50.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
                            }
                        } else {
                            if (childAt == n52Var) {
                                chatAttachAlertPhotoLayout.Y0 = true;
                                if (z3) {
                                    n52Var.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(pm.M(80.0f), 1073741824));
                                    if (ntVar.o) {
                                        n52Var.setPadding(pm.M(8.0f), 0, pm.M(8.0f), 0);
                                        ntVar.i1(0);
                                        c62Var.f();
                                    }
                                } else {
                                    n52Var.measure(View.MeasureSpec.makeMeasureSpec(pm.M(80.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
                                    if (!ntVar.o) {
                                        n52Var.setPadding(0, pm.M(8.0f), 0, pm.M(8.0f));
                                        ntVar.i1(1);
                                        c62Var.f();
                                    }
                                }
                                chatAttachAlertPhotoLayout.Y0 = false;
                            }
                            qzVar.measureChildWithMargins(childAt, View.MeasureSpec.makeMeasureSpec(size, 1073741824), 0, View.MeasureSpec.makeMeasureSpec(size2, 1073741824), 0);
                        }
                    }
                }
            }
            i6++;
            qzVar = this;
        }
    }

    @Override
    public final boolean onNestedFling(View view, float f, float f2, boolean z) {
        return false;
    }

    @Override
    public final boolean onNestedPreFling(View view, float f, float f2) {
        tz tzVar = this.w;
        if (!tzVar.Q && ((s12) tzVar).O3 && f2 < 0.0f) {
            return true;
        }
        return false;
    }

    @Override
    public final void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
        g12 g12Var;
        int currentItemTop;
        int max;
        tz tzVar = this.w;
        if (!tzVar.Q && i2 != 0) {
            s12 s12Var = (s12) tzVar;
            int i3 = 0;
            if (i2 < 0) {
                if (s12Var.O3) {
                    i3 = i2;
                } else if (s12Var.x0(view) && (currentItemTop = (g12Var = s12Var.K1).getCurrentItemTop()) != Integer.MAX_VALUE && (-i2) > (max = Math.max(0, s12Var.n0(g12Var) - currentItemTop))) {
                    s12Var.t0();
                    i3 = i2 + max;
                }
            }
            if (i3 != 0) {
                iArr[1] = i3;
                return;
            }
        }
        if (!tzVar.Q && tzVar.M) {
            b();
            if (tzVar.d.getTranslationY() > 0.0f && i2 > 0) {
                iArr[1] = i2;
                ((s12) tzVar).c0();
                if (!this.n) {
                    this.n = true;
                    this.r = tzVar.d.getTranslationY();
                }
                c12 c12Var = tzVar.d;
                c12Var.setTranslationY(Math.max(0.0f, c12Var.getTranslationY() - i2));
                invalidate();
            }
        }
    }

    @Override
    public final void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        int i5;
        tz tzVar = this.w;
        if (!tzVar.Q) {
            if (i4 < 0 && tzVar.d.getTranslationY() == 0.0f) {
                int i6 = -i4;
                s12 s12Var = (s12) tzVar;
                if (!s12Var.O3 && !s12Var.x0(view)) {
                    i5 = 0;
                } else {
                    if (!s12Var.O3) {
                        s12Var.t0();
                    }
                    i5 = i6;
                }
                i4 += Math.max(0, Math.min(i6, i5));
            }
            if (tzVar.M && !this.f) {
                b();
                if (i4 != 0) {
                    ((s12) tzVar).c0();
                    if (!this.n) {
                        this.n = true;
                        this.r = tzVar.d.getTranslationY();
                    }
                    c12 c12Var = tzVar.d;
                    c12Var.setTranslationY(Math.max(0.0f, c12Var.getTranslationY() - i4));
                    invalidate();
                }
            }
        }
    }

    @Override
    public final void onNestedScrollAccepted(View view, View view2, int i) {
        boolean z;
        this.a.b = i;
        tz tzVar = this.w;
        s12 s12Var = (s12) tzVar;
        boolean z2 = false;
        s12Var.O3 = false;
        if (!tzVar.Q && s12Var.x0(view2)) {
            z = true;
        } else {
            z = false;
        }
        this.f = z;
        this.h = false;
        this.n = false;
        if (!tzVar.Q && tzVar.M) {
            if (this.c != null) {
                z2 = true;
            }
            this.h = z2;
            b();
        }
    }

    @Override
    public final boolean onStartNestedScroll(View view, View view2, int i) {
        tz tzVar = this.w;
        if (!tzVar.Q) {
            if (!tzVar.M) {
                s12 s12Var = (s12) tzVar;
                if (!s12Var.O3 && !s12Var.x0(view2)) {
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
        tz tzVar = this.w;
        float f = 0.0f;
        if (z2) {
            this.f = false;
            if (this.h && !tzVar.Q && tzVar.M && tzVar.d.getTranslationY() > 0.0f) {
                a();
            }
        } else if (!tzVar.Q && tzVar.M) {
            if (!this.n) {
                if (tzVar.y == null && this.c == null && tzVar.d.getTranslationY() > 0.0f) {
                    a();
                    return;
                }
                return;
            }
            float translationY = tzVar.d.getTranslationY() - this.r;
            float d1 = pm.d1(false, 0.8f);
            VelocityTracker velocityTracker = tzVar.p0;
            if (velocityTracker != null) {
                velocityTracker.computeCurrentVelocity(1000);
                int i = tzVar.q0;
                VelocityTracker velocityTracker2 = tzVar.p0;
                if (i >= 0) {
                    f = velocityTracker2.getYVelocity(i);
                } else {
                    f = velocityTracker2.getYVelocity();
                }
            }
            if (!tzVar.r0 && f >= pm.M(700.0f) && translationY >= pm.M(24.0f)) {
                z = true;
            } else {
                z = false;
            }
            if (f > (-pm.M(400.0f)) && (translationY >= d1 || z)) {
                boolean z3 = tzVar.N;
                tzVar.N = false;
                tzVar.dismiss();
                tzVar.N = z3;
                if (!tzVar.Q) {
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
        s12 s12Var = (s12) this.w;
        try {
            s12Var.M();
            s12Var.o1();
            int u0 = ave.u0(ave.d5, s12Var.a);
            t7 t7Var = s12Var.z2;
            if (t7Var != null && u0 != s12Var.Y3) {
                s12Var.Y3 = u0;
                t7Var.setIconColor(u0);
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
