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
public final class uy extends FrameLayout implements ptb {
    public final w59 a;
    public final Paint b;
    public AnimatorSet c;
    public boolean d;
    public int e;
    public boolean f;
    public boolean h;
    public boolean n;
    public float r;
    public boolean s;
    public final xy w;

    public uy(xy xyVar, Context context) {
        super(context);
        this.w = xyVar;
        this.b = new Paint();
        this.e = -1;
        this.a = new w59((byte) 3);
        setWillNotDraw(false);
    }

    public final void a() {
        xy xyVar = this.w;
        float translationY = xyVar.d.getTranslationY();
        float b1 = pl.b1(false, 0.8f);
        b();
        this.d = false;
        this.c = new AnimatorSet();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new g0(this, (byte) 9));
        this.c.playTogether(ObjectAnimator.ofFloat(xyVar.d, View.TRANSLATION_Y, 0.0f), ofFloat);
        this.c.setDuration((int) (Math.min(1.0f, Math.max(0.0f, translationY) / b1) * 250.0f));
        this.c.setInterpolator(k63.f);
        this.c.addListener(new h0(this, (byte) 15));
        es7.e().k(es7.j1, 512);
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
        xy xyVar = this.w;
        if (xyVar.N) {
            return false;
        }
        x22 x22Var = (x22) xyVar;
        if (!x22Var.H1.u(motionEvent)) {
            if (x22Var.H1.d() && motionEvent != null && ((motionEvent.getAction() == 0 || motionEvent.getAction() == 2) && !this.d && motionEvent.getPointerCount() == 1)) {
                if (xyVar.n(motionEvent.getX(), motionEvent.getY())) {
                    if (x22Var.H1.y()) {
                        x22Var.dismiss();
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
                if (!xyVar.N && this.c == null && xyVar.y == null && xyVar.d.getTranslationY() > 0.0f) {
                    a();
                }
            }
        }
        return true;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        xy xyVar = this.w;
        if (xyVar.d != null && Build.VERSION.SDK_INT < 26) {
            wy wyVar = xyVar.T;
            if (wyVar.g == 0 && wyVar.e > 0) {
                Paint paint = this.b;
                paint.setColor(-16777216);
                canvas.drawRect(0.0f, getMeasuredHeight() - xyVar.T.e, getMeasuredWidth(), getMeasuredHeight(), paint);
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
                    xy xyVar = this.w;
                    if (xyVar.r(true)) {
                        post(new oy(xyVar, (byte) 4));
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
            ve4.g(e, true);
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
        setTag(2131296353, new ty(this, (byte) 0));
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
        xy xyVar = this.w;
        xyVar.s();
        VelocityTracker velocityTracker = xyVar.m0;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            xyVar.m0 = null;
        }
        xyVar.n0 = -1;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        xy xyVar = this.w;
        g22 g22Var = xyVar.d;
        if (g22Var != null) {
            float left = g22Var.getLeft() + xyVar.w;
            float right = xyVar.d.getRight() - xyVar.w;
            if (left > 0.0f) {
                canvas2 = canvas;
                xyVar.e(0.0f, 0.0f, left, getMeasuredHeight(), canvas2);
            } else {
                canvas2 = canvas;
            }
            if (right < getMeasuredWidth()) {
                xyVar.e(right, 0.0f, getMeasuredWidth(), getMeasuredHeight(), canvas2);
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
        xy xyVar = this.w;
        Rect rect = xyVar.j0;
        boolean z5 = true;
        xyVar.Q--;
        g22 g22Var = xyVar.d;
        boolean z6 = false;
        if (g22Var != null) {
            int measuredHeight = (i4 - i2) - g22Var.getMeasuredHeight();
            wy wyVar = xyVar.T;
            int i10 = wyVar.b;
            int i11 = i3 - i;
            int measuredWidth2 = ((((i11 - i10) - wyVar.d) - xyVar.d.getMeasuredWidth()) / 2) + i10;
            if (xyVar.g(rect) && rect.width() < i11) {
                measuredWidth2 = yze.b(rect.centerX() - (xyVar.d.getMeasuredWidth() / 2), 0, Math.max(0, i11 - xyVar.d.getMeasuredWidth()));
            }
            g22 g22Var2 = xyVar.d;
            g22Var2.layout(measuredWidth2, measuredHeight, g22Var2.getMeasuredWidth() + measuredWidth2, xyVar.d.getMeasuredHeight() + measuredHeight);
        }
        int childCount = getChildCount();
        int i12 = 0;
        while (i12 < childCount) {
            View childAt = getChildAt(i12);
            if (childAt.getVisibility() != 8 && childAt != xyVar.d) {
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = ((x22) xyVar).p1;
                iad iadVar = chatAttachAlertPhotoLayout.x0;
                hd hdVar = chatAttachAlertPhotoLayout.v0;
                t62 t62Var = chatAttachAlertPhotoLayout.K;
                TextView textView = chatAttachAlertPhotoLayout.B0;
                int i13 = i3 - i;
                int i14 = i4 - i2;
                if (i13 < i14) {
                    z4 = z5;
                } else {
                    z4 = z6;
                }
                wy wyVar2 = chatAttachAlertPhotoLayout.d.T;
                int i15 = wyVar2.e;
                if (!z4) {
                    i5 = i3 - wyVar2.d;
                } else {
                    i5 = i3;
                }
                if (childAt == hdVar) {
                    if (z4) {
                        if (t62Var.getVisibility() == 0) {
                            hdVar.layout(0, x07.x(222.0f, i4, i15), i13, x07.x(96.0f, i4, i15));
                        } else {
                            hdVar.layout(0, x07.x(126.0f, i4, i15), i13, i4 - i15);
                        }
                    } else if (t62Var.getVisibility() == 0) {
                        hdVar.layout(x07.x(222.0f, i5, i15), 0, i5 - pl.M(96.0f), i14 - i15);
                    } else {
                        hdVar.layout(x07.x(126.0f, i5, i15), 0, i5, i14 - i15);
                    }
                } else if (childAt == iadVar) {
                    if (z4) {
                        if (t62Var.getVisibility() == 0) {
                            iadVar.layout(0, x07.x(310.0f, i4, i15), i13, x07.x(260.0f, i4, i15));
                        } else {
                            iadVar.layout(0, x07.x(176.0f, i4, i15), i13, x07.x(126.0f, i4, i15));
                        }
                    } else if (t62Var.getVisibility() == 0) {
                        iadVar.layout(x07.x(310.0f, i5, i15), 0, i5 - pl.M(260.0f), i14 - i15);
                    } else {
                        iadVar.layout(x07.x(176.0f, i5, i15), 0, i5 - pl.M(126.0f), i14 - i15);
                    }
                } else if (childAt == textView) {
                    if (z4) {
                        M = (i13 - textView.getMeasuredWidth()) / 2;
                        int M2 = i4 - pl.M(167.0f);
                        textView.setRotation(0.0f);
                        if (t62Var.getVisibility() == 0) {
                            M2 -= pl.M(96.0f);
                        }
                        measuredWidth = M2 - i15;
                    } else {
                        M = i5 - pl.M(167.0f);
                        measuredWidth = (textView.getMeasuredWidth() / 2) + (i14 / 2);
                        textView.setRotation(-90.0f);
                        if (t62Var.getVisibility() == 0) {
                            M -= pl.M(96.0f);
                        }
                    }
                    textView.layout(M, measuredWidth, textView.getMeasuredWidth() + M, textView.getMeasuredHeight() + measuredWidth);
                } else if (childAt == t62Var) {
                    if (z4) {
                        int x = x07.x(88.0f, i14, i15);
                        z3 = false;
                        childAt.layout(0, x, childAt.getMeasuredWidth(), childAt.getMeasuredHeight() + x);
                    } else {
                        z3 = false;
                        int M3 = (i + i13) - pl.M(88.0f);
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
        if (xyVar.Q == 0 && (p1Var = xyVar.O) != null) {
            pl.r(p1Var);
            p1Var.run();
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        boolean z;
        boolean z2;
        boolean z3;
        int i3;
        uy uyVar = this;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        xy xyVar = uyVar.w;
        Rect rect = xyVar.j0;
        int i4 = xyVar.g0;
        if (i4 != 0 && (i4 != size || xyVar.h0 != size2)) {
            z = true;
        } else {
            z = false;
        }
        xyVar.g0 = size;
        xyVar.h0 = size2;
        if (z) {
            x22 x22Var = (x22) xyVar;
            x22Var.B3 = 0;
            x22Var.C3 = 0;
            l22 l22Var = x22Var.H1;
            if (l22Var != null) {
                l22Var.S();
            }
            l22 l22Var2 = x22Var.I1;
            if (l22Var2 != null && l22Var2 != x22Var.H1) {
                l22Var2.S();
            }
            x22Var.K();
        }
        uyVar.setMeasuredDimension(size, size2);
        wy wyVar = xyVar.T;
        int i5 = (size - wyVar.b) - wyVar.d;
        if (i5 < size2) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (xyVar.d != null) {
            if (xyVar.m()) {
                i3 = (int) Math.min(pl.M(500.0f), Math.min(size, size2) * 0.8f);
            } else {
                if (!z2) {
                    i5 = (int) Math.max(i5 * 0.8f, Math.min(pl.M(480.0f), i5));
                }
                i3 = i5;
            }
            if (xyVar.g(rect) && rect.width() < size) {
                i3 = Math.min(i3, rect.width());
            }
            xyVar.d.measure(View.MeasureSpec.makeMeasureSpec(i3 + (xyVar.w << 1), 1073741824), View.MeasureSpec.makeMeasureSpec(size2, Integer.MIN_VALUE));
        }
        int childCount = uyVar.getChildCount();
        int i6 = 0;
        while (i6 < childCount) {
            View childAt = uyVar.getChildAt(i6);
            if (childAt.getVisibility() != 8 && childAt != xyVar.d) {
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = ((x22) xyVar).p1;
                i72 i72Var = chatAttachAlertPhotoLayout.M;
                t62 t62Var = chatAttachAlertPhotoLayout.K;
                ms msVar = chatAttachAlertPhotoLayout.L;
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
                    uyVar.measureChildWithMargins(childAt, View.MeasureSpec.makeMeasureSpec(size, 1073741824), 0, View.MeasureSpec.makeMeasureSpec(size2, 1073741824), 0);
                } else {
                    hd hdVar = chatAttachAlertPhotoLayout.v0;
                    if (childAt == hdVar) {
                        if (z3) {
                            hdVar.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(pl.M(126.0f), 1073741824));
                        } else {
                            hdVar.measure(View.MeasureSpec.makeMeasureSpec(pl.M(126.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
                        }
                    } else {
                        iad iadVar = chatAttachAlertPhotoLayout.x0;
                        if (childAt == iadVar) {
                            if (z3) {
                                iadVar.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(pl.M(50.0f), 1073741824));
                            } else {
                                iadVar.measure(View.MeasureSpec.makeMeasureSpec(pl.M(50.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
                            }
                        } else {
                            if (childAt == t62Var) {
                                chatAttachAlertPhotoLayout.V0 = true;
                                if (z3) {
                                    t62Var.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(pl.M(80.0f), 1073741824));
                                    if (msVar.o) {
                                        t62Var.setPadding(pl.M(8.0f), 0, pl.M(8.0f), 0);
                                        msVar.i1(0);
                                        i72Var.f();
                                    }
                                } else {
                                    t62Var.measure(View.MeasureSpec.makeMeasureSpec(pl.M(80.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
                                    if (!msVar.o) {
                                        t62Var.setPadding(0, pl.M(8.0f), 0, pl.M(8.0f));
                                        msVar.i1(1);
                                        i72Var.f();
                                    }
                                }
                                chatAttachAlertPhotoLayout.V0 = false;
                            }
                            uyVar.measureChildWithMargins(childAt, View.MeasureSpec.makeMeasureSpec(size, 1073741824), 0, View.MeasureSpec.makeMeasureSpec(size2, 1073741824), 0);
                        }
                    }
                }
            }
            i6++;
            uyVar = this;
        }
    }

    @Override
    public final boolean onNestedFling(View view, float f, float f2, boolean z) {
        return false;
    }

    @Override
    public final boolean onNestedPreFling(View view, float f, float f2) {
        xy xyVar = this.w;
        if (!xyVar.N && ((x22) xyVar).L3 && f2 < 0.0f) {
            return true;
        }
        return false;
    }

    @Override
    public final void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
        l22 l22Var;
        int currentItemTop;
        int max;
        xy xyVar = this.w;
        if (!xyVar.N && i2 != 0) {
            x22 x22Var = (x22) xyVar;
            int i3 = 0;
            if (i2 < 0) {
                if (x22Var.L3) {
                    i3 = i2;
                } else if (x22Var.y0(view) && (currentItemTop = (l22Var = x22Var.H1).getCurrentItemTop()) != Integer.MAX_VALUE && (-i2) > (max = Math.max(0, x22Var.o0(l22Var) - currentItemTop))) {
                    x22Var.u0();
                    i3 = i2 + max;
                }
            }
            if (i3 != 0) {
                iArr[1] = i3;
                return;
            }
        }
        if (!xyVar.N && xyVar.J) {
            b();
            if (xyVar.d.getTranslationY() > 0.0f && i2 > 0) {
                iArr[1] = i2;
                ((x22) xyVar).d0();
                if (!this.n) {
                    this.n = true;
                    this.r = xyVar.d.getTranslationY();
                }
                g22 g22Var = xyVar.d;
                g22Var.setTranslationY(Math.max(0.0f, g22Var.getTranslationY() - i2));
                invalidate();
            }
        }
    }

    @Override
    public final void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        int i5;
        xy xyVar = this.w;
        if (!xyVar.N) {
            if (i4 < 0 && xyVar.d.getTranslationY() == 0.0f) {
                int i6 = -i4;
                x22 x22Var = (x22) xyVar;
                if (!x22Var.L3 && !x22Var.y0(view)) {
                    i5 = 0;
                } else {
                    if (!x22Var.L3) {
                        x22Var.u0();
                    }
                    i5 = i6;
                }
                i4 += Math.max(0, Math.min(i6, i5));
            }
            if (xyVar.J && !this.f) {
                b();
                if (i4 != 0) {
                    ((x22) xyVar).d0();
                    if (!this.n) {
                        this.n = true;
                        this.r = xyVar.d.getTranslationY();
                    }
                    g22 g22Var = xyVar.d;
                    g22Var.setTranslationY(Math.max(0.0f, g22Var.getTranslationY() - i4));
                    invalidate();
                }
            }
        }
    }

    @Override
    public final void onNestedScrollAccepted(View view, View view2, int i) {
        boolean z;
        this.a.b = i;
        xy xyVar = this.w;
        x22 x22Var = (x22) xyVar;
        boolean z2 = false;
        x22Var.L3 = false;
        if (!xyVar.N && x22Var.y0(view2)) {
            z = true;
        } else {
            z = false;
        }
        this.f = z;
        this.h = false;
        this.n = false;
        if (!xyVar.N && xyVar.J) {
            if (this.c != null) {
                z2 = true;
            }
            this.h = z2;
            b();
        }
    }

    @Override
    public final boolean onStartNestedScroll(View view, View view2, int i) {
        xy xyVar = this.w;
        if (!xyVar.N) {
            if (!xyVar.J) {
                x22 x22Var = (x22) xyVar;
                if (!x22Var.L3 && !x22Var.y0(view2)) {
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
        xy xyVar = this.w;
        float f = 0.0f;
        if (z2) {
            this.f = false;
            if (this.h && !xyVar.N && xyVar.J && xyVar.d.getTranslationY() > 0.0f) {
                a();
            }
        } else if (!xyVar.N && xyVar.J) {
            if (!this.n) {
                if (xyVar.y == null && this.c == null && xyVar.d.getTranslationY() > 0.0f) {
                    a();
                    return;
                }
                return;
            }
            float translationY = xyVar.d.getTranslationY() - this.r;
            float b1 = pl.b1(false, 0.8f);
            VelocityTracker velocityTracker = xyVar.m0;
            if (velocityTracker != null) {
                velocityTracker.computeCurrentVelocity(1000);
                int i = xyVar.n0;
                VelocityTracker velocityTracker2 = xyVar.m0;
                if (i >= 0) {
                    f = velocityTracker2.getYVelocity(i);
                } else {
                    f = velocityTracker2.getYVelocity();
                }
            }
            if (!xyVar.o0 && f >= pl.M(700.0f) && translationY >= pl.M(24.0f)) {
                z = true;
            } else {
                z = false;
            }
            if (f > (-pl.M(400.0f)) && (translationY >= b1 || z)) {
                boolean z3 = xyVar.K;
                xyVar.K = false;
                xyVar.dismiss();
                xyVar.K = z3;
                if (!xyVar.N) {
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
        x22 x22Var = (x22) this.w;
        try {
            x22Var.O();
            x22Var.o1();
            int v0 = wtb.v0(wtb.j5, x22Var.a);
            r7 r7Var = x22Var.w2;
            if (r7Var != null && v0 != x22Var.V3) {
                x22Var.V3 = v0;
                r7Var.setIconColor(v0);
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
