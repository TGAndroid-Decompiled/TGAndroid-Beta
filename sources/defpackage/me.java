package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.os.Build;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.RadioButton;
import org.telegram.ui.Components.ShutterButton;
import org.telegram.ui.Components.s;
public final class me extends FrameLayout {
    public final byte a;
    public Object b;

    public me(un4 un4Var, Context context) {
        super(context);
        String M0;
        this.a = (byte) 21;
        this.b = un4Var;
        ImageView imageView = new ImageView(context);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(2131232215);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        int M = cn.M(22.0f);
        int i = l8c.xi;
        byte b = 0;
        ShapeDrawable Z = l8c.Z(M, l8c.v0(null, i, false));
        j9c M2 = n9c.M(i);
        imageView.setBackground(Z);
        n9c.j(imageView, Z, M2, null, null);
        addView(imageView, mgf.d(54, 44.0f, 49, 0.0f, 22.0f, 0.0f, 0.0f));
        e9b e9bVar = new e9b(context);
        e9bVar.setTypeface(cn.o());
        e9bVar.setTextSize(1, 20.0f);
        int i2 = l8c.d5;
        n9c.X(e9bVar, i2, null);
        e9bVar.setGravity(1);
        e9bVar.setText(un4Var.V0(e9bVar));
        vp7 vp7Var = un4Var.S1;
        if (vp7Var != null && vp7Var.n) {
            b = 26;
        }
        e9bVar.s = b;
        addView(e9bVar, mgf.d(-2, -2.0f, 49, 20.0f, 84.0f, 20.0f, 0.0f));
        TextView textView = new TextView(context);
        if (un4Var.T1.isEmpty()) {
            M0 = xo6.M0(2131750562, null);
        } else {
            M0 = xo6.M0(2131750563, null);
        }
        textView.setText(M0);
        textView.setLines(2);
        textView.setGravity(1);
        textView.setTextSize(1, 14.0f);
        n9c.X(textView, i2, null);
        addView(textView, mgf.d(-2, -2.0f, 49, 30.0f, 117.0f, 30.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(2131232111);
        n9c.s(imageView2, l8c.w6, null, PorterDuff.Mode.MULTIPLY);
        imageView2.setOnClickListener(new xk3(this, (byte) 14));
        addView(imageView2, mgf.d(48, 48.0f, 53, 0.0f, -4.0f, 2.0f, 0.0f));
    }

    public final th2 a() {
        return ((th2[]) this.b)[0];
    }

    @Override
    public final void addView(View view, int i, int i2) {
        switch (this.a) {
            case 13:
                super.addView(view, i, i2);
                ((ee2) this.b).e();
                return;
            default:
                super.addView(view, i, i2);
                return;
        }
    }

    public final void b(ko0 ko0Var, no0 no0Var) {
        p22 p22Var = (p22) this.b;
        p22Var.c(ko0Var, no0Var);
        p22Var.setIgnoreFastWay(true);
        p22Var.setFadeHeightTop(cn.M(48.0f));
        p22Var.setFadeHeightBottom(cn.M(48.0f));
    }

    public final void c() {
        th2[] th2VarArr = (th2[]) this.b;
        th2 th2Var = th2VarArr[0];
        th2 th2Var2 = th2VarArr[1];
        th2VarArr[0] = th2Var2;
        th2VarArr[1] = th2Var;
        th2Var2.n = true;
        th2Var2.setVisibility(0);
        th2VarArr[0].setScaleX(0.8f);
        th2VarArr[0].setScaleY(0.8f);
        th2VarArr[0].setAlpha(0.0f);
        th2VarArr[0].setTranslationY(cn.M(20.0f));
        ViewPropertyAnimator translationY = th2VarArr[0].animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).translationY(0.0f);
        m93 m93Var = m93.h;
        j19.u(translationY, m93Var, 320L);
        th2 th2Var3 = th2VarArr[1];
        th2Var3.n = false;
        th2Var3.setVisibility(0);
        th2VarArr[1].animate().scaleX(0.8f).scaleY(0.8f).alpha(0.0f).translationY(-cn.M(20.0f)).setInterpolator(m93Var).setDuration(320L).withEndAction(new mg2(th2Var3, (byte) 2)).start();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 6:
                int measuredWidth = getMeasuredWidth() - cn.M(8.0f);
                r91 r91Var = (r91) this.b;
                jp jpVar = r91Var.c;
                jp jpVar2 = r91Var.b;
                int c = ((measuredWidth - ((int) jpVar.c())) + ((int) jpVar2.c())) / 2;
                if (xo6.a0) {
                    super.dispatchDraw(canvas);
                    return;
                }
                jpVar2.setBounds(0, 0, c, getHeight());
                jpVar2.draw(canvas);
                jpVar.setBounds(cn.M(8.0f) + c, 0, getWidth(), getHeight());
                jpVar.draw(canvas);
                return;
            case 26:
                ep5 ep5Var = (ep5) this.b;
                qx3 qx3Var = ep5Var.t0;
                lb5 lb5Var = ep5Var.u0;
                if (Build.VERSION.SDK_INT >= 31 && qx3Var != null) {
                    ep5Var.n0();
                    int measuredWidth2 = getMeasuredWidth();
                    int measuredHeight = getMeasuredHeight();
                    if (lb5Var != null && !lb5Var.r && lb5Var.l(measuredWidth2, measuredHeight)) {
                        qx3Var.b(lb5Var.j(measuredWidth2, measuredHeight), -3);
                        lb5Var.k();
                    }
                }
                super.dispatchDraw(canvas);
                cn.P(canvas, this, ep5Var.getThemedColor(l8c.X5), ep5Var.q0, 1.0f);
                return;
            case 28:
                super.dispatchDraw(canvas);
                s sVar = (s) this.b;
                Matrix matrix = sVar.C1;
                RectF rectF = sVar.B1;
                Paint paint = sVar.D1;
                p36 p36Var = sVar.I;
                Bitmap bitmap = sVar.s1;
                if (bitmap != null && p36Var != null) {
                    float min = Math.min(1.0f, ((float) (AnimationUtils.currentAnimationTimeMillis() - sVar.t1)) / 170.0f);
                    if (min >= 1.0f) {
                        sVar.s1 = null;
                        paint.setShader(null);
                        bitmap.recycle();
                        return;
                    }
                    float f = min * min;
                    float f2 = 1.0f - (0.4f * f);
                    float width = p36Var.getWidth();
                    float height = p36Var.getHeight();
                    float left = (sVar.u1 * width) + p36Var.getLeft();
                    float top = (sVar.v1 * height) + p36Var.getTop();
                    float f3 = sVar.w1 * width * f2;
                    rectF.set(left - f3, top - f3, left + f3, f3 + top);
                    paint.setAlpha((int) ((1.0f - f) * 255.0f));
                    matrix.setRectToRect(sVar.A1, rectF, Matrix.ScaleToFit.FILL);
                    paint.getShader().setLocalMatrix(matrix);
                    canvas.drawCircle(((sVar.x1 - sVar.u1) * width * f2) + left, ((sVar.y1 - sVar.v1) * height * f2) + top, y50.y(sVar.z1, width, f2, 0.5f), paint);
                    sVar.H.postInvalidateOnAnimation();
                    return;
                }
                return;
            default:
                super.dispatchDraw(canvas);
                return;
        }
    }

    @Override
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        switch (this.a) {
            case 16:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getAction() == 1) {
                    p13 p13Var = (p13) this.b;
                    if (!p13Var.n && !p13Var.K) {
                        p13Var.b();
                        return true;
                    }
                    p13Var.c();
                    return true;
                }
                return super.dispatchKeyEvent(keyEvent);
            default:
                return super.dispatchKeyEvent(keyEvent);
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        View[] viewPages;
        switch (this.a) {
            case 8:
                lm1 lm1Var = (lm1) this.b;
                if (motionEvent.getActionMasked() == 0) {
                    lm1Var.y.a1.I0();
                    for (View view : lm1Var.b.getViewPages()) {
                        if (view instanceof jm1) {
                            ((jm1) view).a.I0();
                        }
                    }
                }
                return super.dispatchTouchEvent(motionEvent);
            case 10:
                h82 h82Var = (h82) this.b;
                if (motionEvent.getActionMasked() == 0 && (motionEvent.getY() < h82Var.Q0 || motionEvent.getY() > h82Var.R0)) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            case 23:
                if (motionEvent.getActionMasked() == 0) {
                    float y = motionEvent.getY();
                    j65 j65Var = (j65) this.b;
                    if (y < j65Var.L1) {
                        j65Var.dismiss();
                        return true;
                    }
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        f7a f7aVar;
        f7a f7aVar2;
        boolean z = false;
        switch (this.a) {
            case 10:
                canvas.save();
                int measuredWidth = getMeasuredWidth();
                int measuredHeight = getMeasuredHeight();
                h82 h82Var = (h82) this.b;
                canvas.clipRect(0, 0, measuredWidth, measuredHeight - h82Var.S0);
                if (!h82Var.R) {
                    z = super.drawChild(canvas, view, j);
                }
                canvas.restore();
                return z;
            case 23:
                j65 j65Var = (j65) this.b;
                GradientDrawable gradientDrawable = j65Var.K1;
                if (view == j65Var.t1) {
                    int i = j65Var.L1 + j65Var.G1;
                    canvas.save();
                    canvas.clipRect(0, i, getWidth(), getHeight());
                    boolean drawChild = super.drawChild(canvas, view, j);
                    canvas.restore();
                    if (j65Var.M1 > 0.0f && gradientDrawable != null) {
                        gradientDrawable.setBounds(0, i, getWidth(), cn.M(14.0f) + i);
                        gradientDrawable.setAlpha((int) (j65Var.M1 * 255.0f));
                        gradientDrawable.draw(canvas);
                        return drawChild;
                    }
                    return drawChild;
                }
                return super.drawChild(canvas, view, j);
            case 28:
                float[] fArr = ((s) this.b).V1;
                if (view == ((s) this.b).I && view.getWidth() > 0) {
                    boolean U = ((s) this.b).U();
                    if (U && (f7aVar2 = ((s) this.b).V) != null && f7aVar2.i0 && f7aVar2.k0 == 5) {
                        return super.drawChild(canvas, view, j);
                    }
                    if (!U && (f7aVar = ((s) this.b).V) != null && f7aVar.p()) {
                        return super.drawChild(canvas, view, j);
                    }
                    if (!U && ((s) this.b).u()) {
                        return super.drawChild(canvas, view, j);
                    }
                    float width = view.getWidth();
                    float height = view.getHeight();
                    float left = view.getLeft();
                    float top = view.getTop();
                    if (U) {
                        fArr = null;
                    }
                    s.d((s) this.b).rewind();
                    s sVar = (s) this.b;
                    if (fArr != null) {
                        float f = width / 2.0f;
                        i7a.c(s.d(sVar), fArr, left + f, (height / 2.0f) + top, f);
                    } else {
                        Path d = s.d(sVar);
                        float f2 = width / 2.0f;
                        d.addCircle(left + f2, (height / 2.0f) + top, f2, Path.Direction.CW);
                    }
                    if (!U) {
                        s sVar2 = (s) this.b;
                        if ((sVar2.Z0 > 0.001f || sVar2.f1 > 0.001f) && sVar2.K1 > 0.0f) {
                            s.c(sVar2).rewind();
                            Path c = s.c((s) this.b);
                            s sVar3 = (s) this.b;
                            float f3 = sVar3.J1;
                            float f4 = sVar3.K1;
                            Path.Direction direction = Path.Direction.CW;
                            c.addCircle((sVar3.I1 * width) + left, ds1.g(f4, 0.06f, f3, height, top), f4 * 1.1f * width, direction);
                            Path c2 = s.c((s) this.b);
                            s sVar4 = (s) this.b;
                            c2.addCircle((sVar4.I1 * width) + left, (sVar4.J1 * height) + top, (sVar4.K1 * width) + 1.0f, direction);
                            s.d((s) this.b).op(s.c((s) this.b), Path.Op.UNION);
                        }
                    }
                    canvas.save();
                    canvas.clipPath(s.d((s) this.b));
                    boolean drawChild2 = super.drawChild(canvas, view, j);
                    canvas.restore();
                    return drawChild2;
                }
                if (fArr != null && view.getWidth() != 0) {
                    s sVar5 = (s) this.b;
                    if (view == sVar5.J) {
                        i7a.c(s.d(sVar5), fArr, (view.getWidth() / 2.0f) + view.getLeft(), (view.getHeight() / 2.0f) + view.getTop(), view.getWidth() / 2.0f);
                        canvas.save();
                        canvas.clipPath(s.d((s) this.b));
                        boolean drawChild3 = super.drawChild(canvas, view, j);
                        canvas.restore();
                        return drawChild3;
                    }
                }
                return super.drawChild(canvas, view, j);
            default:
                return super.drawChild(canvas, view, j);
        }
    }

    @Override
    public final boolean hasOverlappingRendering() {
        switch (this.a) {
            case 5:
                return false;
            default:
                return super.hasOverlappingRendering();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        switch (this.a) {
            case 17:
                n24 n24Var = (n24) this.b;
                kmd kmdVar = n24Var.l1;
                i24 i24Var = n24Var.k1;
                super.onDetachedFromWindow();
                try {
                    if ((!n24Var.D0() || i24Var.getVisibility() != 0) && i24Var.getParent() != null) {
                        removeView(i24Var);
                        i24Var.stopLoading();
                        i24Var.loadUrl("about:blank");
                        i24Var.destroy();
                    }
                    if (!kmdVar.f() && !n24Var.D0()) {
                        if (n24.Q1 == n24Var) {
                            n24.Q1 = null;
                        }
                        kmdVar.b();
                        return;
                    }
                    return;
                } catch (Exception e) {
                    tk4.g(e, true);
                    return;
                }
            default:
                super.onDetachedFromWindow();
                return;
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        switch (this.a) {
            case 3:
                super.onDraw(canvas);
                jh1 jh1Var = (jh1) this.b;
                if (jh1Var == null) {
                    jh1Var = new jh1();
                    this.b = jh1Var;
                    jh1Var.k = false;
                    jh1Var.m = 2.0f;
                }
                jh1Var.f = getMeasuredWidth();
                RectF rectF = cn.P;
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                ((jh1) this.b).a(cn.M(4.0f), canvas, rectF, null);
                invalidate();
                return;
            case 4:
                ((tn0) this.b).e.a(canvas);
                return;
            case 10:
                h82 h82Var = (h82) this.b;
                Paint paint = h82Var.u0;
                paint.setColor(l8c.u0(l8c.b5, h82Var.c));
                canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() - h82Var.S0, paint);
                return;
            case 12:
                super.onDraw(canvas);
                vc2 vc2Var = (vc2) this.b;
                if (vc2Var.y > 0) {
                    canvas.drawRect(0.0f, getHeight() - vc2Var.y, getWidth(), getHeight(), vc2Var.H);
                    return;
                }
                return;
            default:
                super.onDraw(canvas);
                return;
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        switch (this.a) {
            case 1:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                accessibilityNodeInfo.setClassName(RadioButton.class.getName());
                accessibilityNodeInfo.setChecked(((RadioButton) this.b).f);
                accessibilityNodeInfo.setCheckable(true);
                return;
            case 6:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                accessibilityNodeInfo.setClassName("android.widget.Button");
                return;
            default:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                return;
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 6:
                super.onInterceptTouchEvent(motionEvent);
                return true;
            case 10:
                h82 h82Var = (h82) this.b;
                if (motionEvent.getActionMasked() == 0 && (motionEvent.getY() < h82Var.Q0 || motionEvent.getY() > h82Var.R0)) {
                    return false;
                }
                return super.onInterceptTouchEvent(motionEvent);
            default:
                return super.onInterceptTouchEvent(motionEvent);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        char c;
        int i5;
        int i6;
        int right;
        int left;
        int measuredWidth;
        int measuredWidth2;
        int measuredHeight;
        int M;
        int measuredHeight2;
        int i7;
        int i8;
        int i9;
        char c2 = 2;
        int i10 = 0;
        switch (this.a) {
            case 0:
                int childCount = getChildCount();
                int i11 = i3 - i;
                if (((ef) this.b).L0) {
                    View findViewWithTag = findViewWithTag(-3);
                    View findViewWithTag2 = findViewWithTag(-4);
                    View findViewWithTag3 = findViewWithTag(-2);
                    View findViewWithTag4 = findViewWithTag(-1);
                    int paddingLeft = getPaddingLeft();
                    int paddingRight = i11 - getPaddingRight();
                    int max = Math.max(0, ((paddingRight - paddingLeft) - cn.M(8.0f)) / 2);
                    int i12 = paddingRight - max;
                    if (!xo6.a0) {
                        paddingLeft = i12;
                        i12 = paddingLeft;
                    }
                    int paddingTop = getPaddingTop();
                    int M2 = cn.M(44.0f) + paddingTop;
                    if (findViewWithTag != null) {
                        findViewWithTag.layout(i12, paddingTop, i12 + max, cn.M(40.0f) + paddingTop);
                    }
                    if (findViewWithTag2 != null) {
                        findViewWithTag2.layout(paddingLeft, paddingTop, paddingLeft + max, cn.M(40.0f) + paddingTop);
                    }
                    if (findViewWithTag3 != null) {
                        findViewWithTag3.layout(i12, M2, i12 + max, cn.M(40.0f) + M2);
                    }
                    if (findViewWithTag4 != null) {
                        findViewWithTag4.layout(paddingLeft, M2, max + paddingLeft, cn.M(40.0f) + M2);
                        return;
                    }
                    return;
                }
                View view = null;
                int i13 = 0;
                while (i13 < childCount) {
                    View childAt = getChildAt(i13);
                    Integer num = (Integer) childAt.getTag();
                    if (num != null) {
                        if (num.intValue() == -1) {
                            if (xo6.a0) {
                                c = c2;
                                childAt.layout(getPaddingLeft(), getPaddingTop(), childAt.getMeasuredWidth() + getPaddingLeft(), childAt.getMeasuredHeight() + getPaddingTop());
                            } else {
                                c = c2;
                                childAt.layout((i11 - getPaddingRight()) - childAt.getMeasuredWidth(), getPaddingTop(), i11 - getPaddingRight(), childAt.getMeasuredHeight() + getPaddingTop());
                            }
                            view = childAt;
                        } else {
                            c = c2;
                            if (num.intValue() == -2) {
                                if (xo6.a0) {
                                    int paddingLeft2 = getPaddingLeft();
                                    if (view != null) {
                                        paddingLeft2 = dg9.w(8.0f, view.getMeasuredWidth(), paddingLeft2);
                                    }
                                    childAt.layout(paddingLeft2, getPaddingTop(), childAt.getMeasuredWidth() + paddingLeft2, childAt.getMeasuredHeight() + getPaddingTop());
                                } else {
                                    int paddingRight2 = (i11 - getPaddingRight()) - childAt.getMeasuredWidth();
                                    if (view != null) {
                                        paddingRight2 = j19.C(8.0f, view.getMeasuredWidth(), paddingRight2);
                                    }
                                    childAt.layout(paddingRight2, getPaddingTop(), childAt.getMeasuredWidth() + paddingRight2, childAt.getMeasuredHeight() + getPaddingTop());
                                }
                            } else if (num.intValue() == -4) {
                                View findViewWithTag5 = findViewWithTag(-3);
                                if (xo6.a0) {
                                    if (findViewWithTag5 == null) {
                                        left = i11 - getPaddingRight();
                                        measuredWidth = childAt.getMeasuredWidth();
                                    } else {
                                        left = findViewWithTag5.getLeft() - cn.M(8.0f);
                                        measuredWidth = childAt.getMeasuredWidth();
                                    }
                                    int i14 = left - measuredWidth;
                                    childAt.layout(i14, getPaddingTop(), childAt.getMeasuredWidth() + i14, childAt.getMeasuredHeight() + getPaddingTop());
                                } else {
                                    if (findViewWithTag5 == null) {
                                        right = getPaddingLeft();
                                    } else {
                                        right = findViewWithTag5.getRight() + cn.M(8.0f);
                                    }
                                    childAt.layout(right, getPaddingTop(), childAt.getMeasuredWidth() + right, childAt.getMeasuredHeight() + getPaddingTop());
                                }
                            } else if (num.intValue() == -3) {
                                if (xo6.a0) {
                                    childAt.layout((i11 - getPaddingRight()) - childAt.getMeasuredWidth(), getPaddingTop(), i11 - getPaddingRight(), childAt.getMeasuredHeight() + getPaddingTop());
                                } else {
                                    childAt.layout(getPaddingLeft(), getPaddingTop(), childAt.getMeasuredWidth() + getPaddingLeft(), childAt.getMeasuredHeight() + getPaddingTop());
                                }
                            }
                        }
                    } else {
                        c = c2;
                        int measuredWidth3 = childAt.getMeasuredWidth();
                        int measuredHeight3 = childAt.getMeasuredHeight();
                        if (view != null) {
                            i6 = ((view.getMeasuredWidth() - measuredWidth3) / 2) + view.getLeft();
                            i5 = ((view.getMeasuredHeight() - measuredHeight3) / 2) + view.getTop();
                        } else {
                            i5 = 0;
                            i6 = 0;
                        }
                        childAt.layout(i6, i5, measuredWidth3 + i6, measuredHeight3 + i5);
                    }
                    i13++;
                    c2 = c;
                }
                return;
            case 2:
                int paddingLeft3 = ((i3 - i) - getPaddingLeft()) - getPaddingRight();
                int paddingTop2 = ((i4 - i2) - getPaddingTop()) - getPaddingBottom();
                int min = Math.min(paddingLeft3, paddingTop2) - cn.M(24.0f);
                int min2 = Math.min(cn.M(60.0f), min);
                int M3 = (paddingTop2 - min2) - cn.M(48.0f);
                xe0 xe0Var = (xe0) this.b;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = xe0Var.d;
                actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft3, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(M3, Integer.MIN_VALUE));
                int b = qhf.b((paddingTop2 - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight()) - cn.M(48.0f), min2, min);
                pe0 pe0Var = xe0Var.c;
                pe0Var.measure(View.MeasureSpec.makeMeasureSpec(b, 1073741824), View.MeasureSpec.makeMeasureSpec(b, 1073741824));
                int E = j19.E(48.0f, (paddingTop2 - b) - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight(), 2);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) actionBarPopupWindow$ActionBarPopupWindowLayout.getLayoutParams();
                ((FrameLayout.LayoutParams) pe0Var.getLayoutParams()).topMargin = cn.M(8.0f) + E;
                layoutParams.topMargin = cn.M(4.0f) + dg9.w(8.0f, E, b);
                layoutParams.leftMargin = cn.M(4.0f);
                layoutParams.rightMargin = cn.M(4.0f);
                super.onLayout(z, i, i2, i3, i4);
                return;
            case 4:
                super.onLayout(z, i, i2, i3, i4);
                int M4 = cn.M(36.0f);
                int i15 = ((i3 - i) - M4) / 2;
                int i16 = ((i4 - i2) - M4) / 2;
                ((tn0) this.b).e.f(i15, i16, i15 + M4, M4 + i16);
                return;
            case 11:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.b;
                ImageView[] imageViewArr = chatAttachAlertPhotoLayout.k0;
                ImageView imageView = chatAttachAlertPhotoLayout.G0;
                ShutterButton shutterButton = chatAttachAlertPhotoLayout.z0;
                TextView textView = chatAttachAlertPhotoLayout.F0;
                if (getMeasuredWidth() == cn.M(126.0f)) {
                    measuredWidth2 = getMeasuredWidth() / 2;
                    measuredHeight = getMeasuredHeight() / 2;
                    i7 = getMeasuredWidth() / 2;
                    int i17 = measuredHeight / 2;
                    measuredHeight2 = cn.M(17.0f) + measuredHeight + i17;
                    i8 = i17 - cn.M(17.0f);
                    M = i7;
                } else {
                    measuredWidth2 = getMeasuredWidth() / 2;
                    measuredHeight = (getMeasuredHeight() / 2) - cn.M(13.0f);
                    int i18 = measuredWidth2 / 2;
                    int M5 = measuredWidth2 + i18 + cn.M(17.0f);
                    M = i18 - cn.M(17.0f);
                    measuredHeight2 = (getMeasuredHeight() / 2) - cn.M(13.0f);
                    i7 = M5;
                    i8 = measuredHeight2;
                }
                int measuredHeight4 = (getMeasuredHeight() - textView.getMeasuredHeight()) - cn.M(12.0f);
                if (getMeasuredWidth() == cn.M(126.0f)) {
                    textView.layout(measuredWidth2 - (textView.getMeasuredWidth() / 2), getMeasuredHeight(), (textView.getMeasuredWidth() / 2) + measuredWidth2, textView.getMeasuredHeight() + getMeasuredHeight());
                } else {
                    textView.layout(measuredWidth2 - (textView.getMeasuredWidth() / 2), measuredHeight4, (textView.getMeasuredWidth() / 2) + measuredWidth2, textView.getMeasuredHeight() + measuredHeight4);
                }
                shutterButton.layout(measuredWidth2 - (shutterButton.getMeasuredWidth() / 2), measuredHeight - (shutterButton.getMeasuredHeight() / 2), (shutterButton.getMeasuredWidth() / 2) + measuredWidth2, (shutterButton.getMeasuredHeight() / 2) + measuredHeight);
                imageView.layout(i7 - (imageView.getMeasuredWidth() / 2), measuredHeight2 - (imageView.getMeasuredHeight() / 2), (imageView.getMeasuredWidth() / 2) + i7, (imageView.getMeasuredHeight() / 2) + measuredHeight2);
                while (i10 < 2) {
                    ImageView imageView2 = imageViewArr[i10];
                    imageView2.layout(M - (imageView2.getMeasuredWidth() / 2), i8 - (imageViewArr[i10].getMeasuredHeight() / 2), (imageViewArr[i10].getMeasuredWidth() / 2) + M, (imageViewArr[i10].getMeasuredHeight() / 2) + i8);
                    i10++;
                }
                return;
            case 12:
                super.onLayout(z, i, i2, i3, i4);
                vc2 vc2Var = (vc2) this.b;
                if (vc2Var.S && z) {
                    vc2Var.q0(vc2Var.U.e);
                    return;
                }
                return;
            case 20:
                xh4 xh4Var = (xh4) this.b;
                for (int i19 = 0; i19 < getChildCount(); i19++) {
                    View childAt2 = getChildAt(i19);
                    if (childAt2.getVisibility() != 8) {
                        int intValue = ((Integer) childAt2.getTag()).intValue();
                        int n = xh4.n() + xh4Var.K0[intValue];
                        boolean z2 = childAt2 instanceof yg0;
                        int[] iArr = xh4Var.L0;
                        if (z2) {
                            childAt2.layout(n, 0, iArr[intValue] + n, xh4Var.I0);
                        } else {
                            int M6 = (n + iArr[intValue]) - cn.M(6.0f);
                            childAt2.layout(M6 - childAt2.getMeasuredWidth(), xh4Var.I0 - cn.M(22.0f), M6, xh4Var.I0 - cn.M(6.0f));
                        }
                    }
                }
                return;
            case 23:
                j65 j65Var = (j65) this.b;
                f81 f81Var = j65Var.D1;
                if (f81Var != null) {
                    i9 = f81Var.getTop();
                } else {
                    i9 = 0;
                }
                super.onLayout(z, i, i2, i3, i4);
                if (f81Var != null && i9 != 0 && i9 != f81Var.getTop()) {
                    float translationY = f81Var.getTranslationY() + (i9 - f81Var.getTop());
                    View[] viewArr = {f81Var, j65Var.E1};
                    while (i10 < 2) {
                        View view2 = viewArr[i10];
                        view2.animate().cancel();
                        view2.setTranslationY(translationY);
                        view2.animate().translationY(0.0f).setStartDelay(0L).setDuration(250L).setInterpolator(kb.w).start();
                        i10++;
                    }
                    return;
                }
                return;
            case 25:
                super.onLayout(z, i, i2, i3, i4);
                fn5 fn5Var = (fn5) this.b;
                me meVar = fn5Var.b;
                int[] iArr2 = fn5Var.L;
                meVar.getLocationOnScreen(iArr2);
                fn5Var.S = iArr2[0];
                fn5Var.R = iArr2[1] - cn.M(25.0f);
                return;
            case 26:
                super.onLayout(z, i, i2, i3, i4);
                ep5 ep5Var = (ep5) this.b;
                ep5Var.p0();
                ep5Var.q0();
                oz4 oz4Var = ep5Var.f;
                ig4 ig4Var = ep5Var.b;
                oz4Var.setTranslationY(ig4Var.f);
                ep5Var.r0();
                ep5Var.e.setTranslationY(cn.M(48.0f) + ig4Var.f);
                return;
            default:
                super.onLayout(z, i, i2, i3, i4);
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        View view;
        int M;
        int M2;
        int i3;
        int i4;
        int i5;
        int M3;
        int i6 = 0;
        switch (this.a) {
            case 0:
                super.onMeasure(i, i2);
                int measuredWidth = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
                int childCount = getChildCount();
                if (((ef) this.b).L0) {
                    int max = Math.max(0, (measuredWidth - cn.M(8.0f)) / 2);
                    while (i6 < childCount) {
                        View childAt = getChildAt(i6);
                        if (childAt.getTag() != null) {
                            childAt.measure(View.MeasureSpec.makeMeasureSpec(max, 1073741824), View.MeasureSpec.makeMeasureSpec(cn.M(40.0f), 1073741824));
                        }
                        i6++;
                    }
                    return;
                }
                int i7 = 0;
                while (i6 < childCount) {
                    View childAt2 = getChildAt(i6);
                    if ((childAt2 instanceof TextView) && childAt2.getTag() != null) {
                        i7 = childAt2.getMeasuredWidth() + i7;
                    }
                    i6++;
                }
                if (i7 > measuredWidth) {
                    View findViewWithTag = findViewWithTag(-2);
                    View findViewWithTag2 = findViewWithTag(-4);
                    View findViewWithTag3 = findViewWithTag(-3);
                    if (findViewWithTag != null && findViewWithTag3 != null) {
                        if (findViewWithTag.getMeasuredWidth() < findViewWithTag3.getMeasuredWidth()) {
                            findViewWithTag3.measure(View.MeasureSpec.makeMeasureSpec(findViewWithTag3.getMeasuredWidth() - (i7 - measuredWidth), 1073741824), View.MeasureSpec.makeMeasureSpec(findViewWithTag3.getMeasuredHeight(), 1073741824));
                            return;
                        } else {
                            findViewWithTag.measure(View.MeasureSpec.makeMeasureSpec(findViewWithTag.getMeasuredWidth() - (i7 - measuredWidth), 1073741824), View.MeasureSpec.makeMeasureSpec(findViewWithTag.getMeasuredHeight(), 1073741824));
                            return;
                        }
                    } else if (findViewWithTag2 != null && findViewWithTag3 != null) {
                        if (findViewWithTag2.getMeasuredWidth() < findViewWithTag3.getMeasuredWidth()) {
                            findViewWithTag3.measure(View.MeasureSpec.makeMeasureSpec(findViewWithTag3.getMeasuredWidth() - (i7 - measuredWidth), 1073741824), View.MeasureSpec.makeMeasureSpec(findViewWithTag3.getMeasuredHeight(), 1073741824));
                            return;
                        } else {
                            findViewWithTag2.measure(View.MeasureSpec.makeMeasureSpec(findViewWithTag2.getMeasuredWidth() - (i7 - measuredWidth), 1073741824), View.MeasureSpec.makeMeasureSpec(findViewWithTag2.getMeasuredHeight(), 1073741824));
                            return;
                        }
                    } else {
                        return;
                    }
                }
                return;
            case 1:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(cn.M(48.0f), 1073741824));
                return;
            case 2:
                setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
                return;
            case 3:
                if (View.MeasureSpec.getSize(i) > cn.M(260.0f)) {
                    super.onMeasure(View.MeasureSpec.makeMeasureSpec(cn.M(320.0f), 1073741824), i2);
                    return;
                } else {
                    super.onMeasure(i, i2);
                    return;
                }
            case 17:
                int size = View.MeasureSpec.getSize(i);
                n24 n24Var = (n24) this.b;
                int min = (int) Math.min(n24Var.A1 / (n24Var.z1 / size), cn.q.y / 2);
                if (n24Var.C1) {
                    i6 = 22;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cn.M(i6 + 84) + min + 1, 1073741824));
                return;
            case 18:
                p94 p94Var = ((p84) this.b).J;
                if (((View) p94Var.getParent()) != null) {
                    M = (int) (view.getMeasuredHeight() - p94Var.getY());
                } else {
                    M = cn.M(120.0f);
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(M - p94Var.f1, 1073741824));
                return;
            case 19:
                p94 p94Var2 = ((k94) this.b).U;
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (j19.E(8.0f, p94Var2.H0.getMeasuredHeight() - p94Var2.f1, 3) * 1.7f), 1073741824));
                return;
            case 20:
                xh4 xh4Var = (xh4) this.b;
                int n = xh4.n();
                if (xo6.a0) {
                    M2 = xh4.l();
                } else {
                    M2 = cn.M(14.0f);
                }
                int i8 = n + M2;
                int i9 = 0;
                while (true) {
                    int[] iArr = xh4Var.L0;
                    if (i9 < iArr.length) {
                        int i10 = iArr[i9];
                        if (i9 > 0) {
                            i3 = cn.M(4.0f);
                        } else {
                            i3 = 0;
                        }
                        i8 += i10 + i3;
                        i9++;
                    } else {
                        while (i6 < getChildCount()) {
                            View childAt3 = getChildAt(i6);
                            if (childAt3.getVisibility() != 8) {
                                int intValue = ((Integer) childAt3.getTag()).intValue();
                                boolean z = childAt3 instanceof yg0;
                                int[] iArr2 = xh4Var.L0;
                                if (z) {
                                    childAt3.measure(View.MeasureSpec.makeMeasureSpec(iArr2[intValue], 1073741824), View.MeasureSpec.makeMeasureSpec(xh4Var.I0, 1073741824));
                                } else {
                                    childAt3.measure(View.MeasureSpec.makeMeasureSpec(iArr2[intValue], Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(cn.M(16.0f), 1073741824));
                                }
                            }
                            i6++;
                        }
                        setMeasuredDimension(i8, xh4Var.I0);
                        return;
                    }
                }
            case 21:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(cn.M(171.0f), 1073741824));
                return;
            case 22:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(cn.M(156.0f), 1073741824));
                return;
            case 23:
                j65 j65Var = (j65) this.b;
                if (j65Var.d) {
                    i4 = cn.q.y - cn.m;
                    i5 = j65Var.e;
                } else {
                    i4 = cn.q.y;
                    i5 = cn.m;
                }
                int i11 = i4 - i5;
                if (View.MeasureSpec.getMode(i2) != 0 && View.MeasureSpec.getSize(i2) > 0) {
                    i11 = Math.min(i11, View.MeasureSpec.getSize(i2));
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i11, 1073741824));
                if (j65Var.d && !j65Var.O1) {
                    cn.g3(new z55(j65Var, (byte) 1));
                }
                j65Var.O1 = j65Var.d;
                return;
            case 24:
                super.onMeasure(i, i2);
                ((w85) this.b).O.measure(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
                return;
            case 26:
                ep5 ep5Var = (ep5) this.b;
                int size2 = View.MeasureSpec.getSize(i);
                int size3 = View.MeasureSpec.getSize(i2);
                if (!cn.S1() && size3 <= size2) {
                    ep5Var.g0 = cn.M(56.0f);
                } else {
                    ep5Var.g0 = cn.M(144.0f);
                }
                measureChildWithMargins(ep5.g0(ep5Var), i, 0, i2, 0);
                ((ViewGroup.MarginLayoutParams) ep5Var.s.getLayoutParams()).topMargin = cn.M(48.0f) + ep5.h0(ep5Var).getMeasuredHeight();
                ((ViewGroup.MarginLayoutParams) ep5Var.e.getLayoutParams()).topMargin = ep5.i0(ep5Var).getMeasuredHeight();
                ((ViewGroup.MarginLayoutParams) ep5Var.f.getLayoutParams()).topMargin = ep5.j0(ep5Var).getMeasuredHeight();
                ((ViewGroup.MarginLayoutParams) ep5Var.h.getLayoutParams()).topMargin = ep5.k0(ep5Var).getMeasuredHeight();
                ep5Var.h.getLayoutParams().height = ep5Var.g0;
                ((ViewGroup.MarginLayoutParams) ep5Var.d.getLayoutParams()).height = cn.M(53.0f) + ep5.l0(ep5Var).getMeasuredHeight() + ep5Var.g0;
                ep5Var.s0();
                super.onMeasure(i, i2);
                return;
            case 29:
                int size4 = View.MeasureSpec.getSize(i);
                int size5 = View.MeasureSpec.getSize(i2);
                g56 g56Var = (g56) this.b;
                if (!cn.S1() && size5 <= size4) {
                    M3 = cn.M(78.0f);
                } else {
                    M3 = cn.M(144.0f);
                }
                g56Var.x = M3;
                super.onMeasure(i, i2);
                return;
            default:
                super.onMeasure(i, i2);
                return;
        }
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 16:
                super.onSizeChanged(i, i2, i3, i4);
                p13 p13Var = (p13) this.b;
                vn0.d(p13Var.s, p13Var.y);
                p13Var.t.d();
                return;
            default:
                super.onSizeChanged(i, i2, i3, i4);
                return;
        }
    }

    @Override
    public final void onViewAdded(View view) {
        switch (this.a) {
            case 9:
                super.onViewAdded(view);
                bringChildToFront((p22) this.b);
                return;
            default:
                super.onViewAdded(view);
                return;
        }
    }

    @Override
    public final void setTranslationY(float f) {
        switch (this.a) {
            case 5:
                super.setTranslationY(f);
                i01 i01Var = (i01) this.b;
                FrameLayout frameLayout = i01Var.H;
                if (frameLayout != null) {
                    frameLayout.setTranslationY((-(i01Var.c.getHeight() - i01Var.b.getY())) + i01Var.u0);
                }
                i01Var.a0(f);
                return;
            case 6:
            default:
                super.setTranslationY(f);
                return;
            case 7:
                super.setTranslationY(f);
                ((aj1) this.b).b0.invalidate();
                return;
        }
    }

    @Override
    public final void setVisibility(int i) {
        switch (this.a) {
            case 25:
                super.setVisibility(i);
                ((fn5) this.b).d.setVisibility(i);
                return;
            default:
                super.setVisibility(i);
                return;
        }
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        switch (this.a) {
            case 6:
                r91 r91Var = (r91) this.b;
                if (drawable != r91Var.c && drawable != r91Var.b && !super.verifyDrawable(drawable)) {
                    return false;
                }
                return true;
            default:
                return super.verifyDrawable(drawable);
        }
    }

    public me(Context context, byte b) {
        super(context);
        this.a = b;
    }

    public me(Context context) {
        super(context);
        this.a = (byte) 9;
        p22 p22Var = new p22(context);
        this.b = p22Var;
        addView(p22Var, mgf.g());
    }

    public me(Context context, h8c h8cVar) {
        super(context);
        this.a = (byte) 14;
        this.b = new th2[2];
        int i = 0;
        while (true) {
            th2[] th2VarArr = (th2[]) this.b;
            if (i < th2VarArr.length) {
                th2VarArr[i] = new th2(context, h8cVar);
                addView(((th2[]) this.b)[i], mgf.e(-1, -1, 119));
                i++;
            } else {
                th2VarArr[0].setVisibility(0);
                ((th2[]) this.b)[1].setVisibility(8);
                return;
            }
        }
    }

    public me(Context context, String str, cb3 cb3Var) {
        super(context);
        this.a = (byte) 27;
        int M = cn.M(12.0f);
        int i = l8c.d5;
        Drawable Z = l8c.Z(M, l8c.q1(0.06f, l8c.u0(i, cb3Var)));
        j9c K = n9c.K(0.06f, i);
        setBackground(Z);
        n9c.j(this, Z, K, null, cb3Var);
        LinearLayout j = dg9.j(context, 1);
        addView(j, mgf.d(-1, -2.0f, 17, 6.0f, 0.0f, 6.0f, 0.0f));
        kp kpVar = new kp(context, false, true, true);
        this.b = kpVar;
        kpVar.b(0.6f, 450L, m93.h);
        kpVar.setTextSize(cn.M(17.0f));
        n9c.U(kpVar, i, cb3Var);
        kpVar.setScaleProperty(0.7f);
        kpVar.setGravity(17);
        kpVar.setTypeface(cn.o());
        kpVar.setAllowCancel(true);
        j.addView(kpVar, mgf.k(0.0f, 0.0f, 0.0f, 1.66f, -1, 20));
        TextView textView = new TextView(context);
        textView.setTextSize(1, 11.0f);
        n9c.X(textView, i, cb3Var);
        textView.setGravity(17);
        j.addView(textView, mgf.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        textView.setText(str);
    }

    public me(vc2 vc2Var, Context context) {
        super(context);
        this.a = (byte) 12;
        this.b = vc2Var;
        setWillNotDraw(false);
    }

    public me(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }
}
