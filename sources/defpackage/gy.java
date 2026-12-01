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
public final class gy extends FrameLayout implements ssb {
    public final z49 a;
    public final Paint b;
    public AnimatorSet c;
    public boolean d;
    public int e;
    public boolean f;
    public boolean h;
    public boolean n;
    public float r;
    public boolean s;
    public final jy w;

    public gy(jy jyVar, Context context) {
        super(context);
        this.w = jyVar;
        this.b = new Paint();
        this.e = -1;
        this.a = new z49((byte) 3);
        setWillNotDraw(false);
    }

    public final void a() {
        jy jyVar = this.w;
        float translationY = jyVar.d.getTranslationY();
        float a1 = gl.a1(false, 0.8f);
        b();
        this.d = false;
        this.c = new AnimatorSet();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new g0(this, (byte) 9));
        this.c.playTogether(ObjectAnimator.ofFloat(jyVar.d, View.TRANSLATION_Y, 0.0f), ofFloat);
        this.c.setDuration((int) (Math.min(1.0f, Math.max(0.0f, translationY) / a1) * 250.0f));
        this.c.setInterpolator(q53.f);
        this.c.addListener(new h0(this, (byte) 15));
        kr7.e().k(kr7.j1, 512);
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
        jy jyVar = this.w;
        if (jyVar.N) {
            return false;
        }
        j22 j22Var = (j22) jyVar;
        if (!j22Var.H1.u(motionEvent)) {
            if (j22Var.H1.d() && motionEvent != null && ((motionEvent.getAction() == 0 || motionEvent.getAction() == 2) && !this.d && motionEvent.getPointerCount() == 1)) {
                if (jyVar.n(motionEvent.getX(), motionEvent.getY())) {
                    if (j22Var.H1.z()) {
                        j22Var.dismiss();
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
                if (!jyVar.N && this.c == null && jyVar.y == null && jyVar.d.getTranslationY() > 0.0f) {
                    a();
                }
            }
        }
        return true;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        jy jyVar = this.w;
        if (jyVar.d != null && Build.VERSION.SDK_INT < 26) {
            iy iyVar = jyVar.T;
            if (iyVar.g == 0 && iyVar.e > 0) {
                Paint paint = this.b;
                paint.setColor(-16777216);
                canvas.drawRect(0.0f, getMeasuredHeight() - jyVar.T.e, getMeasuredWidth(), getMeasuredHeight(), paint);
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
                    jy jyVar = this.w;
                    if (jyVar.r(true)) {
                        post(new zx(jyVar, (byte) 4));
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
            zd4.g(e, true);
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
        setTag(2131296353, new fy(this, (byte) 0));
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
        jy jyVar = this.w;
        jyVar.s();
        VelocityTracker velocityTracker = jyVar.m0;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            jyVar.m0 = null;
        }
        jyVar.n0 = -1;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        jy jyVar = this.w;
        s12 s12Var = jyVar.d;
        if (s12Var != null) {
            float left = s12Var.getLeft() + jyVar.w;
            float right = jyVar.d.getRight() - jyVar.w;
            if (left > 0.0f) {
                canvas2 = canvas;
                jyVar.e(0.0f, 0.0f, left, getMeasuredHeight(), canvas2);
            } else {
                canvas2 = canvas;
            }
            if (right < getMeasuredWidth()) {
                jyVar.e(right, 0.0f, getMeasuredWidth(), getMeasuredHeight(), canvas2);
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
        jy jyVar = this.w;
        Rect rect = jyVar.j0;
        boolean z5 = true;
        jyVar.Q--;
        s12 s12Var = jyVar.d;
        boolean z6 = false;
        if (s12Var != null) {
            int measuredHeight = (i4 - i2) - s12Var.getMeasuredHeight();
            iy iyVar = jyVar.T;
            int i10 = iyVar.b;
            int i11 = i3 - i;
            int measuredWidth2 = ((((i11 - i10) - iyVar.d) - jyVar.d.getMeasuredWidth()) / 2) + i10;
            if (jyVar.g(rect) && rect.width() < i11) {
                measuredWidth2 = xye.b(rect.centerX() - (jyVar.d.getMeasuredWidth() / 2), 0, Math.max(0, i11 - jyVar.d.getMeasuredWidth()));
            }
            s12 s12Var2 = jyVar.d;
            s12Var2.layout(measuredWidth2, measuredHeight, s12Var2.getMeasuredWidth() + measuredWidth2, jyVar.d.getMeasuredHeight() + measuredHeight);
        }
        int childCount = getChildCount();
        int i12 = 0;
        while (i12 < childCount) {
            View childAt = getChildAt(i12);
            if (childAt.getVisibility() != 8 && childAt != jyVar.d) {
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = ((j22) jyVar).p1;
                g9d g9dVar = chatAttachAlertPhotoLayout.x0;
                yc ycVar = chatAttachAlertPhotoLayout.v0;
                f62 f62Var = chatAttachAlertPhotoLayout.K;
                TextView textView = chatAttachAlertPhotoLayout.B0;
                int i13 = i3 - i;
                int i14 = i4 - i2;
                if (i13 < i14) {
                    z4 = z5;
                } else {
                    z4 = z6;
                }
                iy iyVar2 = chatAttachAlertPhotoLayout.d.T;
                int i15 = iyVar2.e;
                if (!z4) {
                    i5 = i3 - iyVar2.d;
                } else {
                    i5 = i3;
                }
                if (childAt == ycVar) {
                    if (z4) {
                        if (f62Var.getVisibility() == 0) {
                            ycVar.layout(0, rw6.y(222.0f, i4, i15), i13, rw6.y(96.0f, i4, i15));
                        } else {
                            ycVar.layout(0, rw6.y(126.0f, i4, i15), i13, i4 - i15);
                        }
                    } else if (f62Var.getVisibility() == 0) {
                        ycVar.layout(rw6.y(222.0f, i5, i15), 0, i5 - gl.M(96.0f), i14 - i15);
                    } else {
                        ycVar.layout(rw6.y(126.0f, i5, i15), 0, i5, i14 - i15);
                    }
                } else if (childAt == g9dVar) {
                    if (z4) {
                        if (f62Var.getVisibility() == 0) {
                            g9dVar.layout(0, rw6.y(310.0f, i4, i15), i13, rw6.y(260.0f, i4, i15));
                        } else {
                            g9dVar.layout(0, rw6.y(176.0f, i4, i15), i13, rw6.y(126.0f, i4, i15));
                        }
                    } else if (f62Var.getVisibility() == 0) {
                        g9dVar.layout(rw6.y(310.0f, i5, i15), 0, i5 - gl.M(260.0f), i14 - i15);
                    } else {
                        g9dVar.layout(rw6.y(176.0f, i5, i15), 0, i5 - gl.M(126.0f), i14 - i15);
                    }
                } else if (childAt == textView) {
                    if (z4) {
                        M = (i13 - textView.getMeasuredWidth()) / 2;
                        int M2 = i4 - gl.M(167.0f);
                        textView.setRotation(0.0f);
                        if (f62Var.getVisibility() == 0) {
                            M2 -= gl.M(96.0f);
                        }
                        measuredWidth = M2 - i15;
                    } else {
                        M = i5 - gl.M(167.0f);
                        measuredWidth = (textView.getMeasuredWidth() / 2) + (i14 / 2);
                        textView.setRotation(-90.0f);
                        if (f62Var.getVisibility() == 0) {
                            M -= gl.M(96.0f);
                        }
                    }
                    textView.layout(M, measuredWidth, textView.getMeasuredWidth() + M, textView.getMeasuredHeight() + measuredWidth);
                } else if (childAt == f62Var) {
                    if (z4) {
                        int y = rw6.y(88.0f, i14, i15);
                        z3 = false;
                        childAt.layout(0, y, childAt.getMeasuredWidth(), childAt.getMeasuredHeight() + y);
                    } else {
                        z3 = false;
                        int M3 = (i + i13) - gl.M(88.0f);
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
        if (jyVar.Q == 0 && (p1Var = jyVar.O) != null) {
            gl.r(p1Var);
            p1Var.run();
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        boolean z;
        boolean z2;
        boolean z3;
        int i3;
        gy gyVar = this;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        jy jyVar = gyVar.w;
        Rect rect = jyVar.j0;
        int i4 = jyVar.g0;
        if (i4 != 0 && (i4 != size || jyVar.h0 != size2)) {
            z = true;
        } else {
            z = false;
        }
        jyVar.g0 = size;
        jyVar.h0 = size2;
        if (z) {
            j22 j22Var = (j22) jyVar;
            j22Var.B3 = 0;
            j22Var.C3 = 0;
            x12 x12Var = j22Var.H1;
            if (x12Var != null) {
                x12Var.S();
            }
            x12 x12Var2 = j22Var.I1;
            if (x12Var2 != null && x12Var2 != j22Var.H1) {
                x12Var2.S();
            }
            j22Var.K();
        }
        gyVar.setMeasuredDimension(size, size2);
        iy iyVar = jyVar.T;
        int i5 = (size - iyVar.b) - iyVar.d;
        if (i5 < size2) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (jyVar.d != null) {
            if (jyVar.m()) {
                i3 = (int) Math.min(gl.M(500.0f), Math.min(size, size2) * 0.8f);
            } else {
                if (!z2) {
                    i5 = (int) Math.max(i5 * 0.8f, Math.min(gl.M(480.0f), i5));
                }
                i3 = i5;
            }
            if (jyVar.g(rect) && rect.width() < size) {
                i3 = Math.min(i3, rect.width());
            }
            jyVar.d.measure(View.MeasureSpec.makeMeasureSpec(i3 + (jyVar.w << 1), 1073741824), View.MeasureSpec.makeMeasureSpec(size2, Integer.MIN_VALUE));
        }
        int childCount = gyVar.getChildCount();
        int i6 = 0;
        while (i6 < childCount) {
            View childAt = gyVar.getChildAt(i6);
            if (childAt.getVisibility() != 8 && childAt != jyVar.d) {
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = ((j22) jyVar).p1;
                u62 u62Var = chatAttachAlertPhotoLayout.M;
                f62 f62Var = chatAttachAlertPhotoLayout.K;
                yr yrVar = chatAttachAlertPhotoLayout.L;
                if (size < size2) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                p62 p62Var = chatAttachAlertPhotoLayout.e0;
                if (childAt == p62Var) {
                    if (chatAttachAlertPhotoLayout.n0 && !chatAttachAlertPhotoLayout.p0) {
                        p62Var.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
                    }
                    gyVar.measureChildWithMargins(childAt, View.MeasureSpec.makeMeasureSpec(size, 1073741824), 0, View.MeasureSpec.makeMeasureSpec(size2, 1073741824), 0);
                } else {
                    yc ycVar = chatAttachAlertPhotoLayout.v0;
                    if (childAt == ycVar) {
                        if (z3) {
                            ycVar.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(126.0f), 1073741824));
                        } else {
                            ycVar.measure(View.MeasureSpec.makeMeasureSpec(gl.M(126.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
                        }
                    } else {
                        g9d g9dVar = chatAttachAlertPhotoLayout.x0;
                        if (childAt == g9dVar) {
                            if (z3) {
                                g9dVar.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(50.0f), 1073741824));
                            } else {
                                g9dVar.measure(View.MeasureSpec.makeMeasureSpec(gl.M(50.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
                            }
                        } else {
                            if (childAt == f62Var) {
                                chatAttachAlertPhotoLayout.V0 = true;
                                if (z3) {
                                    f62Var.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(80.0f), 1073741824));
                                    if (yrVar.o) {
                                        f62Var.setPadding(gl.M(8.0f), 0, gl.M(8.0f), 0);
                                        yrVar.i1(0);
                                        u62Var.f();
                                    }
                                } else {
                                    f62Var.measure(View.MeasureSpec.makeMeasureSpec(gl.M(80.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
                                    if (!yrVar.o) {
                                        f62Var.setPadding(0, gl.M(8.0f), 0, gl.M(8.0f));
                                        yrVar.i1(1);
                                        u62Var.f();
                                    }
                                }
                                chatAttachAlertPhotoLayout.V0 = false;
                            }
                            gyVar.measureChildWithMargins(childAt, View.MeasureSpec.makeMeasureSpec(size, 1073741824), 0, View.MeasureSpec.makeMeasureSpec(size2, 1073741824), 0);
                        }
                    }
                }
            }
            i6++;
            gyVar = this;
        }
    }

    @Override
    public final boolean onNestedFling(View view, float f, float f2, boolean z) {
        return false;
    }

    @Override
    public final boolean onNestedPreFling(View view, float f, float f2) {
        jy jyVar = this.w;
        if (!jyVar.N && ((j22) jyVar).L3 && f2 < 0.0f) {
            return true;
        }
        return false;
    }

    @Override
    public final void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
        x12 x12Var;
        int currentItemTop;
        int max;
        jy jyVar = this.w;
        if (!jyVar.N && i2 != 0) {
            j22 j22Var = (j22) jyVar;
            int i3 = 0;
            if (i2 < 0) {
                if (j22Var.L3) {
                    i3 = i2;
                } else if (j22Var.y0(view) && (currentItemTop = (x12Var = j22Var.H1).getCurrentItemTop()) != Integer.MAX_VALUE && (-i2) > (max = Math.max(0, j22Var.o0(x12Var) - currentItemTop))) {
                    j22Var.u0();
                    i3 = i2 + max;
                }
            }
            if (i3 != 0) {
                iArr[1] = i3;
                return;
            }
        }
        if (!jyVar.N && jyVar.J) {
            b();
            if (jyVar.d.getTranslationY() > 0.0f && i2 > 0) {
                iArr[1] = i2;
                ((j22) jyVar).d0();
                if (!this.n) {
                    this.n = true;
                    this.r = jyVar.d.getTranslationY();
                }
                s12 s12Var = jyVar.d;
                s12Var.setTranslationY(Math.max(0.0f, s12Var.getTranslationY() - i2));
                invalidate();
            }
        }
    }

    @Override
    public final void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        int i5;
        jy jyVar = this.w;
        if (!jyVar.N) {
            if (i4 < 0 && jyVar.d.getTranslationY() == 0.0f) {
                int i6 = -i4;
                j22 j22Var = (j22) jyVar;
                if (!j22Var.L3 && !j22Var.y0(view)) {
                    i5 = 0;
                } else {
                    if (!j22Var.L3) {
                        j22Var.u0();
                    }
                    i5 = i6;
                }
                i4 += Math.max(0, Math.min(i6, i5));
            }
            if (jyVar.J && !this.f) {
                b();
                if (i4 != 0) {
                    ((j22) jyVar).d0();
                    if (!this.n) {
                        this.n = true;
                        this.r = jyVar.d.getTranslationY();
                    }
                    s12 s12Var = jyVar.d;
                    s12Var.setTranslationY(Math.max(0.0f, s12Var.getTranslationY() - i4));
                    invalidate();
                }
            }
        }
    }

    @Override
    public final void onNestedScrollAccepted(View view, View view2, int i) {
        boolean z;
        this.a.b = i;
        jy jyVar = this.w;
        j22 j22Var = (j22) jyVar;
        boolean z2 = false;
        j22Var.L3 = false;
        if (!jyVar.N && j22Var.y0(view2)) {
            z = true;
        } else {
            z = false;
        }
        this.f = z;
        this.h = false;
        this.n = false;
        if (!jyVar.N && jyVar.J) {
            if (this.c != null) {
                z2 = true;
            }
            this.h = z2;
            b();
        }
    }

    @Override
    public final boolean onStartNestedScroll(View view, View view2, int i) {
        jy jyVar = this.w;
        if (!jyVar.N) {
            if (!jyVar.J) {
                j22 j22Var = (j22) jyVar;
                if (!j22Var.L3 && !j22Var.y0(view2)) {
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
        jy jyVar = this.w;
        float f = 0.0f;
        if (z2) {
            this.f = false;
            if (this.h && !jyVar.N && jyVar.J && jyVar.d.getTranslationY() > 0.0f) {
                a();
            }
        } else if (!jyVar.N && jyVar.J) {
            if (!this.n) {
                if (jyVar.y == null && this.c == null && jyVar.d.getTranslationY() > 0.0f) {
                    a();
                    return;
                }
                return;
            }
            float translationY = jyVar.d.getTranslationY() - this.r;
            float a1 = gl.a1(false, 0.8f);
            VelocityTracker velocityTracker = jyVar.m0;
            if (velocityTracker != null) {
                velocityTracker.computeCurrentVelocity(1000);
                int i = jyVar.n0;
                VelocityTracker velocityTracker2 = jyVar.m0;
                if (i >= 0) {
                    f = velocityTracker2.getYVelocity(i);
                } else {
                    f = velocityTracker2.getYVelocity();
                }
            }
            if (!jyVar.o0 && f >= gl.M(700.0f) && translationY >= gl.M(24.0f)) {
                z = true;
            } else {
                z = false;
            }
            if (f > (-gl.M(400.0f)) && (translationY >= a1 || z)) {
                boolean z3 = jyVar.K;
                jyVar.K = false;
                jyVar.dismiss();
                jyVar.K = z3;
                if (!jyVar.N) {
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
        j22 j22Var = (j22) this.w;
        try {
            j22Var.O();
            j22Var.o1();
            int v0 = zsb.v0(zsb.j5, j22Var.a);
            r7 r7Var = j22Var.w2;
            if (r7Var != null && v0 != j22Var.V3) {
                j22Var.V3 = v0;
                r7Var.setIconColor(v0);
            }
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
