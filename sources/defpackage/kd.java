package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.os.Build;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.RadioButton;
import org.telegram.ui.Components.ShutterButton;
import org.telegram.ui.LaunchActivity;
public final class kd extends FrameLayout {
    public final byte a;
    public Object b;

    public kd(yi4 yi4Var, Context context) {
        super(context);
        String M0;
        this.a = (byte) 21;
        this.b = yi4Var;
        ImageView imageView = new ImageView(context);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(2131232214);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        int M = bm.M(22.0f);
        int i = p0c.xi;
        byte b = 0;
        ShapeDrawable Z = p0c.Z(M, p0c.v0(null, i, false));
        n1c M2 = r1c.M(i);
        imageView.setBackground(Z);
        r1c.j(imageView, Z, M2, null, null);
        addView(imageView, n6f.d(54, 44.0f, 49, 0.0f, 22.0f, 0.0f, 0.0f));
        j1b j1bVar = new j1b(context);
        j1bVar.setTypeface(bm.o());
        j1bVar.setTextSize(1, 20.0f);
        int i2 = p0c.d5;
        r1c.X(j1bVar, i2, null);
        j1bVar.setGravity(1);
        j1bVar.setText(yi4Var.V0(j1bVar));
        vj7 vj7Var = yi4Var.P1;
        if (vj7Var != null && vj7Var.n) {
            b = 26;
        }
        j1bVar.s = b;
        addView(j1bVar, n6f.d(-2, -2.0f, 49, 20.0f, 84.0f, 20.0f, 0.0f));
        TextView textView = new TextView(context);
        if (yi4Var.Q1.isEmpty()) {
            M0 = wi6.M0(2131750595, null);
        } else {
            M0 = wi6.M0(2131750596, null);
        }
        textView.setText(M0);
        textView.setLines(2);
        textView.setGravity(1);
        textView.setTextSize(1, 14.0f);
        r1c.X(textView, i2, null);
        addView(textView, n6f.d(-2, -2.0f, 49, 30.0f, 117.0f, 30.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(2131232110);
        r1c.s(imageView2, p0c.w6, null, PorterDuff.Mode.MULTIPLY);
        imageView2.setOnClickListener(new th3(this, (byte) 13));
        addView(imageView2, n6f.d(48, 48.0f, 53, 0.0f, -4.0f, 2.0f, 0.0f));
    }

    public final nf2 a() {
        return ((nf2[]) this.b)[0];
    }

    @Override
    public final void addView(View view, int i, int i2) {
        switch (this.a) {
            case 13:
                super.addView(view, i, i2);
                ((zb2) this.b).e();
                return;
            default:
                super.addView(view, i, i2);
                return;
        }
    }

    public final void b(sm0 sm0Var, vm0 vm0Var) {
        j02 j02Var = (j02) this.b;
        j02Var.c(sm0Var, vm0Var);
        j02Var.setIgnoreFastWay(true);
        j02Var.setFadeHeightTop(bm.M(48.0f));
        j02Var.setFadeHeightBottom(bm.M(48.0f));
    }

    public final void c() {
        nf2[] nf2VarArr = (nf2[]) this.b;
        nf2 nf2Var = nf2VarArr[0];
        nf2 nf2Var2 = nf2VarArr[1];
        nf2VarArr[0] = nf2Var2;
        nf2VarArr[1] = nf2Var;
        nf2Var2.n = true;
        nf2Var2.setVisibility(0);
        nf2VarArr[0].setScaleX(0.8f);
        nf2VarArr[0].setScaleY(0.8f);
        nf2VarArr[0].setAlpha(0.0f);
        nf2VarArr[0].setTranslationY(bm.M(20.0f));
        ViewPropertyAnimator translationY = nf2VarArr[0].animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).translationY(0.0f);
        a73 a73Var = a73.h;
        vu8.u(translationY, a73Var, 320L);
        nf2 nf2Var3 = nf2VarArr[1];
        nf2Var3.n = false;
        nf2Var3.setVisibility(0);
        nf2VarArr[1].animate().scaleX(0.8f).scaleY(0.8f).alpha(0.0f).translationY(-bm.M(20.0f)).setInterpolator(a73Var).setDuration(320L).withEndAction(new pe2(nf2Var3, (byte) 1)).start();
    }

    @Override
    public final WindowInsets dispatchApplyWindowInsets(WindowInsets windowInsets) {
        switch (this.a) {
            case 29:
                Typeface typeface = bm.a;
                int childCount = getChildCount();
                for (int i = 0; i < childCount; i++) {
                    getChildAt(i).dispatchApplyWindowInsets(windowInsets);
                }
                return windowInsets;
            default:
                return super.dispatchApplyWindowInsets(windowInsets);
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 6:
                int measuredWidth = getMeasuredWidth() - bm.M(8.0f);
                x71 x71Var = (x71) this.b;
                io ioVar = x71Var.c;
                io ioVar2 = x71Var.b;
                int c = ((measuredWidth - ((int) ioVar.c())) + ((int) ioVar2.c())) / 2;
                if (wi6.a0) {
                    super.dispatchDraw(canvas);
                    return;
                }
                ioVar2.setBounds(0, 0, c, getHeight());
                ioVar2.draw(canvas);
                ioVar.setBounds(bm.M(8.0f) + c, 0, getWidth(), getHeight());
                ioVar.draw(canvas);
                return;
            case 26:
                pj5 pj5Var = (pj5) this.b;
                wt3 wt3Var = pj5Var.q0;
                y55 y55Var = pj5Var.r0;
                if (Build.VERSION.SDK_INT >= 31 && wt3Var != null) {
                    pj5Var.g0();
                    int measuredWidth2 = getMeasuredWidth();
                    int measuredHeight = getMeasuredHeight();
                    if (y55Var != null && !y55Var.r && y55Var.l(measuredWidth2, measuredHeight)) {
                        wt3Var.b(y55Var.j(measuredWidth2, measuredHeight), -3);
                        y55Var.k();
                    }
                }
                super.dispatchDraw(canvas);
                bm.P(canvas, this, pj5Var.getThemedColor(p0c.X5), pj5Var.n0, 1.0f);
                return;
            case 29:
                super.dispatchDraw(canvas);
                LaunchActivity launchActivity = (LaunchActivity) this.b;
                String str = LaunchActivity.G1;
                View view = launchActivity.F0;
                if (view != null && view.getBackground() != null) {
                    int[] iArr = launchActivity.C1;
                    if (iArr == null) {
                        iArr = new int[2];
                        launchActivity.C1 = iArr;
                    }
                    launchActivity.F0.getLocationInWindow(iArr);
                    int[] iArr2 = launchActivity.C1;
                    int i = iArr2[0];
                    int i2 = iArr2[1];
                    getLocationInWindow(iArr2);
                    int[] iArr3 = launchActivity.C1;
                    int i3 = i2 - iArr3[1];
                    canvas.save();
                    canvas.translate(i - iArr3[0], i3);
                    launchActivity.F0.getBackground().draw(canvas);
                    canvas.restore();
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
                    fz2 fz2Var = (fz2) this.b;
                    if (!fz2Var.n && !fz2Var.K) {
                        fz2Var.b();
                        return true;
                    }
                    fz2Var.c();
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
                ok1 ok1Var = (ok1) this.b;
                if (motionEvent.getActionMasked() == 0) {
                    ok1Var.y.X0.I0();
                    for (View view : ok1Var.b.getViewPages()) {
                        if (view instanceof mk1) {
                            ((mk1) view).a.I0();
                        }
                    }
                }
                return super.dispatchTouchEvent(motionEvent);
            case 10:
                c62 c62Var = (c62) this.b;
                if (motionEvent.getActionMasked() == 0 && (motionEvent.getY() < c62Var.N0 || motionEvent.getY() > c62Var.O0)) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            case 23:
                if (motionEvent.getActionMasked() == 0) {
                    float y = motionEvent.getY();
                    i15 i15Var = (i15) this.b;
                    if (y < i15Var.I1) {
                        i15Var.dismiss();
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
        boolean z = false;
        switch (this.a) {
            case 10:
                canvas.save();
                int measuredWidth = getMeasuredWidth();
                int measuredHeight = getMeasuredHeight();
                c62 c62Var = (c62) this.b;
                canvas.clipRect(0, 0, measuredWidth, measuredHeight - c62Var.P0);
                if (!c62Var.O) {
                    z = super.drawChild(canvas, view, j);
                }
                canvas.restore();
                return z;
            case 23:
                i15 i15Var = (i15) this.b;
                GradientDrawable gradientDrawable = i15Var.H1;
                if (view == i15Var.q1) {
                    int i = i15Var.I1 + i15Var.D1;
                    canvas.save();
                    canvas.clipRect(0, i, getWidth(), getHeight());
                    boolean drawChild = super.drawChild(canvas, view, j);
                    canvas.restore();
                    if (i15Var.J1 > 0.0f && gradientDrawable != null) {
                        gradientDrawable.setBounds(0, i, getWidth(), bm.M(14.0f) + i);
                        gradientDrawable.setAlpha((int) (i15Var.J1 * 255.0f));
                        gradientDrawable.draw(canvas);
                        return drawChild;
                    }
                    return drawChild;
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
                ly3 ly3Var = (ly3) this.b;
                tcd tcdVar = ly3Var.i1;
                hy3 hy3Var = ly3Var.h1;
                super.onDetachedFromWindow();
                try {
                    if ((!ly3Var.D0() || hy3Var.getVisibility() != 0) && hy3Var.getParent() != null) {
                        removeView(hy3Var);
                        hy3Var.stopLoading();
                        hy3Var.loadUrl("about:blank");
                        hy3Var.destroy();
                    }
                    if (!tcdVar.f() && !ly3Var.D0()) {
                        if (ly3.N1 == ly3Var) {
                            ly3.N1 = null;
                        }
                        tcdVar.b();
                        return;
                    }
                    return;
                } catch (Exception e) {
                    zf4.g(e, true);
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
                qf1 qf1Var = (qf1) this.b;
                if (qf1Var == null) {
                    qf1Var = new qf1();
                    this.b = qf1Var;
                    qf1Var.k = false;
                    qf1Var.m = 2.0f;
                }
                qf1Var.f = getMeasuredWidth();
                RectF rectF = bm.P;
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                ((qf1) this.b).a(bm.M(4.0f), canvas, rectF, null);
                invalidate();
                return;
            case 4:
                ((bm0) this.b).e.a(canvas);
                return;
            case 10:
                c62 c62Var = (c62) this.b;
                Paint paint = c62Var.r0;
                paint.setColor(p0c.u0(p0c.b5, c62Var.c));
                canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() - c62Var.P0, paint);
                return;
            case 12:
                super.onDraw(canvas);
                qa2 qa2Var = (qa2) this.b;
                if (qa2Var.y > 0) {
                    canvas.drawRect(0.0f, getHeight() - qa2Var.y, getWidth(), getHeight(), qa2Var.E);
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
                c62 c62Var = (c62) this.b;
                if (motionEvent.getActionMasked() == 0 && (motionEvent.getY() < c62Var.N0 || motionEvent.getY() > c62Var.O0)) {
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
                if (((de) this.b).I0) {
                    View findViewWithTag = findViewWithTag(-3);
                    View findViewWithTag2 = findViewWithTag(-4);
                    View findViewWithTag3 = findViewWithTag(-2);
                    View findViewWithTag4 = findViewWithTag(-1);
                    int paddingLeft = getPaddingLeft();
                    int paddingRight = i11 - getPaddingRight();
                    int max = Math.max(0, ((paddingRight - paddingLeft) - bm.M(8.0f)) / 2);
                    int i12 = paddingRight - max;
                    if (!wi6.a0) {
                        paddingLeft = i12;
                        i12 = paddingLeft;
                    }
                    int paddingTop = getPaddingTop();
                    int M2 = bm.M(44.0f) + paddingTop;
                    if (findViewWithTag != null) {
                        findViewWithTag.layout(i12, paddingTop, i12 + max, bm.M(40.0f) + paddingTop);
                    }
                    if (findViewWithTag2 != null) {
                        findViewWithTag2.layout(paddingLeft, paddingTop, paddingLeft + max, bm.M(40.0f) + paddingTop);
                    }
                    if (findViewWithTag3 != null) {
                        findViewWithTag3.layout(i12, M2, i12 + max, bm.M(40.0f) + M2);
                    }
                    if (findViewWithTag4 != null) {
                        findViewWithTag4.layout(paddingLeft, M2, max + paddingLeft, bm.M(40.0f) + M2);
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
                            if (wi6.a0) {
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
                                if (wi6.a0) {
                                    int paddingLeft2 = getPaddingLeft();
                                    if (view != null) {
                                        paddingLeft2 = nu9.w(8.0f, view.getMeasuredWidth(), paddingLeft2);
                                    }
                                    childAt.layout(paddingLeft2, getPaddingTop(), childAt.getMeasuredWidth() + paddingLeft2, childAt.getMeasuredHeight() + getPaddingTop());
                                } else {
                                    int paddingRight2 = (i11 - getPaddingRight()) - childAt.getMeasuredWidth();
                                    if (view != null) {
                                        paddingRight2 = vu8.C(8.0f, view.getMeasuredWidth(), paddingRight2);
                                    }
                                    childAt.layout(paddingRight2, getPaddingTop(), childAt.getMeasuredWidth() + paddingRight2, childAt.getMeasuredHeight() + getPaddingTop());
                                }
                            } else if (num.intValue() == -4) {
                                View findViewWithTag5 = findViewWithTag(-3);
                                if (wi6.a0) {
                                    if (findViewWithTag5 == null) {
                                        left = i11 - getPaddingRight();
                                        measuredWidth = childAt.getMeasuredWidth();
                                    } else {
                                        left = findViewWithTag5.getLeft() - bm.M(8.0f);
                                        measuredWidth = childAt.getMeasuredWidth();
                                    }
                                    int i14 = left - measuredWidth;
                                    childAt.layout(i14, getPaddingTop(), childAt.getMeasuredWidth() + i14, childAt.getMeasuredHeight() + getPaddingTop());
                                } else {
                                    if (findViewWithTag5 == null) {
                                        right = getPaddingLeft();
                                    } else {
                                        right = findViewWithTag5.getRight() + bm.M(8.0f);
                                    }
                                    childAt.layout(right, getPaddingTop(), childAt.getMeasuredWidth() + right, childAt.getMeasuredHeight() + getPaddingTop());
                                }
                            } else if (num.intValue() == -3) {
                                if (wi6.a0) {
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
                int min = Math.min(paddingLeft3, paddingTop2) - bm.M(24.0f);
                int min2 = Math.min(bm.M(60.0f), min);
                int M3 = (paddingTop2 - min2) - bm.M(48.0f);
                md0 md0Var = (md0) this.b;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = md0Var.d;
                actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft3, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(M3, Integer.MIN_VALUE));
                int b = t7f.b((paddingTop2 - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight()) - bm.M(48.0f), min2, min);
                ed0 ed0Var = md0Var.c;
                ed0Var.measure(View.MeasureSpec.makeMeasureSpec(b, 1073741824), View.MeasureSpec.makeMeasureSpec(b, 1073741824));
                int E = vu8.E(48.0f, (paddingTop2 - b) - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight(), 2);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) actionBarPopupWindow$ActionBarPopupWindowLayout.getLayoutParams();
                ((FrameLayout.LayoutParams) ed0Var.getLayoutParams()).topMargin = bm.M(8.0f) + E;
                layoutParams.topMargin = bm.M(4.0f) + nu9.w(8.0f, E, b);
                layoutParams.leftMargin = bm.M(4.0f);
                layoutParams.rightMargin = bm.M(4.0f);
                super.onLayout(z, i, i2, i3, i4);
                return;
            case 4:
                super.onLayout(z, i, i2, i3, i4);
                int M4 = bm.M(36.0f);
                int i15 = ((i3 - i) - M4) / 2;
                int i16 = ((i4 - i2) - M4) / 2;
                ((bm0) this.b).e.f(i15, i16, i15 + M4, M4 + i16);
                return;
            case 11:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.b;
                ImageView[] imageViewArr = chatAttachAlertPhotoLayout.h0;
                ImageView imageView = chatAttachAlertPhotoLayout.D0;
                ShutterButton shutterButton = chatAttachAlertPhotoLayout.w0;
                TextView textView = chatAttachAlertPhotoLayout.C0;
                if (getMeasuredWidth() == bm.M(126.0f)) {
                    measuredWidth2 = getMeasuredWidth() / 2;
                    measuredHeight = getMeasuredHeight() / 2;
                    i7 = getMeasuredWidth() / 2;
                    int i17 = measuredHeight / 2;
                    measuredHeight2 = bm.M(17.0f) + measuredHeight + i17;
                    i8 = i17 - bm.M(17.0f);
                    M = i7;
                } else {
                    measuredWidth2 = getMeasuredWidth() / 2;
                    measuredHeight = (getMeasuredHeight() / 2) - bm.M(13.0f);
                    int i18 = measuredWidth2 / 2;
                    int M5 = measuredWidth2 + i18 + bm.M(17.0f);
                    M = i18 - bm.M(17.0f);
                    measuredHeight2 = (getMeasuredHeight() / 2) - bm.M(13.0f);
                    i7 = M5;
                    i8 = measuredHeight2;
                }
                int measuredHeight4 = (getMeasuredHeight() - textView.getMeasuredHeight()) - bm.M(12.0f);
                if (getMeasuredWidth() == bm.M(126.0f)) {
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
                qa2 qa2Var = (qa2) this.b;
                if (qa2Var.P && z) {
                    qa2Var.j0(qa2Var.R.e);
                    return;
                }
                return;
            case 20:
                cd4 cd4Var = (cd4) this.b;
                for (int i19 = 0; i19 < getChildCount(); i19++) {
                    View childAt2 = getChildAt(i19);
                    if (childAt2.getVisibility() != 8) {
                        int intValue = ((Integer) childAt2.getTag()).intValue();
                        int n = cd4.n() + cd4Var.H0[intValue];
                        boolean z2 = childAt2 instanceof mf0;
                        int[] iArr = cd4Var.I0;
                        if (z2) {
                            childAt2.layout(n, 0, iArr[intValue] + n, cd4Var.F0);
                        } else {
                            int M6 = (n + iArr[intValue]) - bm.M(6.0f);
                            childAt2.layout(M6 - childAt2.getMeasuredWidth(), cd4Var.F0 - bm.M(22.0f), M6, cd4Var.F0 - bm.M(6.0f));
                        }
                    }
                }
                return;
            case 23:
                i15 i15Var = (i15) this.b;
                l61 l61Var = i15Var.A1;
                if (l61Var != null) {
                    i9 = l61Var.getTop();
                } else {
                    i9 = 0;
                }
                super.onLayout(z, i, i2, i3, i4);
                if (l61Var != null && i9 != 0 && i9 != l61Var.getTop()) {
                    float translationY = l61Var.getTranslationY() + (i9 - l61Var.getTop());
                    View[] viewArr = {l61Var, i15Var.B1};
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
                qh5 qh5Var = (qh5) this.b;
                kd kdVar = qh5Var.b;
                int[] iArr2 = qh5Var.I;
                kdVar.getLocationOnScreen(iArr2);
                qh5Var.P = iArr2[0];
                qh5Var.O = iArr2[1] - bm.M(25.0f);
                return;
            case 26:
                super.onLayout(z, i, i2, i3, i4);
                pj5 pj5Var = (pj5) this.b;
                pj5Var.i0();
                pj5Var.j0();
                ou4 ou4Var = pj5Var.f;
                ob4 ob4Var = pj5Var.b;
                ou4Var.setTranslationY(ob4Var.f);
                pj5Var.k0();
                pj5Var.e.setTranslationY(bm.M(48.0f) + ob4Var.f);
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
                if (((de) this.b).I0) {
                    int max = Math.max(0, (measuredWidth - bm.M(8.0f)) / 2);
                    while (i6 < childCount) {
                        View childAt = getChildAt(i6);
                        if (childAt.getTag() != null) {
                            childAt.measure(View.MeasureSpec.makeMeasureSpec(max, 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(40.0f), 1073741824));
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
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(48.0f), 1073741824));
                return;
            case 2:
                setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
                return;
            case 3:
                if (View.MeasureSpec.getSize(i) > bm.M(260.0f)) {
                    super.onMeasure(View.MeasureSpec.makeMeasureSpec(bm.M(320.0f), 1073741824), i2);
                    return;
                } else {
                    super.onMeasure(i, i2);
                    return;
                }
            case 17:
                int size = View.MeasureSpec.getSize(i);
                ly3 ly3Var = (ly3) this.b;
                int min = (int) Math.min(ly3Var.x1 / (ly3Var.w1 / size), bm.q.y / 2);
                if (ly3Var.z1) {
                    i6 = 22;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M(i6 + 84) + min + 1, 1073741824));
                return;
            case 18:
                n54 n54Var = ((n44) this.b).G;
                if (((View) n54Var.getParent()) != null) {
                    M = (int) (view.getMeasuredHeight() - n54Var.getY());
                } else {
                    M = bm.M(120.0f);
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(M - n54Var.c1, 1073741824));
                return;
            case 19:
                n54 n54Var2 = ((i54) this.b).R;
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (vu8.E(8.0f, n54Var2.E0.getMeasuredHeight() - n54Var2.c1, 3) * 1.7f), 1073741824));
                return;
            case 20:
                cd4 cd4Var = (cd4) this.b;
                int n = cd4.n();
                if (wi6.a0) {
                    M2 = cd4.l();
                } else {
                    M2 = bm.M(14.0f);
                }
                int i8 = n + M2;
                int i9 = 0;
                while (true) {
                    int[] iArr = cd4Var.I0;
                    if (i9 < iArr.length) {
                        int i10 = iArr[i9];
                        if (i9 > 0) {
                            i3 = bm.M(4.0f);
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
                                boolean z = childAt3 instanceof mf0;
                                int[] iArr2 = cd4Var.I0;
                                if (z) {
                                    childAt3.measure(View.MeasureSpec.makeMeasureSpec(iArr2[intValue], 1073741824), View.MeasureSpec.makeMeasureSpec(cd4Var.F0, 1073741824));
                                } else {
                                    childAt3.measure(View.MeasureSpec.makeMeasureSpec(iArr2[intValue], Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(bm.M(16.0f), 1073741824));
                                }
                            }
                            i6++;
                        }
                        setMeasuredDimension(i8, cd4Var.F0);
                        return;
                    }
                }
            case 21:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(171.0f), 1073741824));
                return;
            case 22:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(156.0f), 1073741824));
                return;
            case 23:
                i15 i15Var = (i15) this.b;
                if (i15Var.d) {
                    i4 = bm.q.y - bm.m;
                    i5 = i15Var.e;
                } else {
                    i4 = bm.q.y;
                    i5 = bm.m;
                }
                int i11 = i4 - i5;
                if (View.MeasureSpec.getMode(i2) != 0 && View.MeasureSpec.getSize(i2) > 0) {
                    i11 = Math.min(i11, View.MeasureSpec.getSize(i2));
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i11, 1073741824));
                if (i15Var.d && !i15Var.L1) {
                    bm.g3(new y05(i15Var, (byte) 1));
                }
                i15Var.L1 = i15Var.d;
                return;
            case 24:
                super.onMeasure(i, i2);
                ((u35) this.b).L.measure(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
                return;
            case 26:
                pj5 pj5Var = (pj5) this.b;
                int size2 = View.MeasureSpec.getSize(i);
                int size3 = View.MeasureSpec.getSize(i2);
                if (!bm.S1() && size3 <= size2) {
                    pj5Var.d0 = bm.M(56.0f);
                } else {
                    pj5Var.d0 = bm.M(144.0f);
                }
                measureChildWithMargins(pj5.Z(pj5Var), i, 0, i2, 0);
                ((ViewGroup.MarginLayoutParams) pj5Var.s.getLayoutParams()).topMargin = bm.M(48.0f) + pj5.a0(pj5Var).getMeasuredHeight();
                ((ViewGroup.MarginLayoutParams) pj5Var.e.getLayoutParams()).topMargin = pj5.b0(pj5Var).getMeasuredHeight();
                ((ViewGroup.MarginLayoutParams) pj5Var.f.getLayoutParams()).topMargin = pj5.c0(pj5Var).getMeasuredHeight();
                ((ViewGroup.MarginLayoutParams) pj5Var.h.getLayoutParams()).topMargin = pj5.d0(pj5Var).getMeasuredHeight();
                pj5Var.h.getLayoutParams().height = pj5Var.d0;
                ((ViewGroup.MarginLayoutParams) pj5Var.d.getLayoutParams()).height = bm.M(53.0f) + pj5.e0(pj5Var).getMeasuredHeight() + pj5Var.d0;
                pj5Var.l0();
                super.onMeasure(i, i2);
                return;
            case 28:
                int size4 = View.MeasureSpec.getSize(i);
                int size5 = View.MeasureSpec.getSize(i2);
                gz5 gz5Var = (gz5) this.b;
                if (!bm.S1() && size5 <= size4) {
                    M3 = bm.M(78.0f);
                } else {
                    M3 = bm.M(144.0f);
                }
                gz5Var.x = M3;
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
                fz2 fz2Var = (fz2) this.b;
                dm0.d(fz2Var.s, fz2Var.y);
                fz2Var.t.d();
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
                bringChildToFront((j02) this.b);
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
                ry0 ry0Var = (ry0) this.b;
                FrameLayout frameLayout = ry0Var.E;
                if (frameLayout != null) {
                    frameLayout.setTranslationY((-(ry0Var.c.getHeight() - ry0Var.b.getY())) + ry0Var.r0);
                }
                ry0Var.a0(f);
                return;
            case 6:
            default:
                super.setTranslationY(f);
                return;
            case 7:
                super.setTranslationY(f);
                ((fh1) this.b).Y.invalidate();
                return;
        }
    }

    @Override
    public final void setVisibility(int i) {
        switch (this.a) {
            case 25:
                super.setVisibility(i);
                ((qh5) this.b).d.setVisibility(i);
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
                x71 x71Var = (x71) this.b;
                if (drawable != x71Var.c && drawable != x71Var.b && !super.verifyDrawable(drawable)) {
                    return false;
                }
                return true;
            default:
                return super.verifyDrawable(drawable);
        }
    }

    public kd(Context context, byte b) {
        super(context);
        this.a = b;
    }

    public kd(Context context) {
        super(context);
        this.a = (byte) 9;
        j02 j02Var = new j02(context);
        this.b = j02Var;
        addView(j02Var, n6f.g());
    }

    public kd(Context context, k0c k0cVar) {
        super(context);
        this.a = (byte) 14;
        this.b = new nf2[2];
        int i = 0;
        while (true) {
            nf2[] nf2VarArr = (nf2[]) this.b;
            if (i < nf2VarArr.length) {
                nf2VarArr[i] = new nf2(context, k0cVar);
                addView(((nf2[]) this.b)[i], n6f.e(-1, -1, 119));
                i++;
            } else {
                nf2VarArr[0].setVisibility(0);
                ((nf2[]) this.b)[1].setVisibility(8);
                return;
            }
        }
    }

    public kd(Context context, String str, n83 n83Var) {
        super(context);
        this.a = (byte) 27;
        int M = bm.M(12.0f);
        int i = p0c.d5;
        Drawable Z = p0c.Z(M, p0c.p1(0.06f, p0c.u0(i, n83Var)));
        n1c K = r1c.K(0.06f, i);
        setBackground(Z);
        r1c.j(this, Z, K, null, n83Var);
        LinearLayout i2 = nu9.i(context, 1);
        addView(i2, n6f.d(-1, -2.0f, 17, 6.0f, 0.0f, 6.0f, 0.0f));
        jo joVar = new jo(context, false, true, true);
        this.b = joVar;
        joVar.b(0.6f, 450L, a73.h);
        joVar.setTextSize(bm.M(17.0f));
        r1c.U(joVar, i, n83Var);
        joVar.setScaleProperty(0.7f);
        joVar.setGravity(17);
        joVar.setTypeface(bm.o());
        joVar.setAllowCancel(true);
        i2.addView(joVar, n6f.k(0.0f, 0.0f, 0.0f, 1.66f, -1, 20));
        TextView textView = new TextView(context);
        textView.setTextSize(1, 11.0f);
        r1c.X(textView, i, n83Var);
        textView.setGravity(17);
        i2.addView(textView, n6f.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        textView.setText(str);
    }

    public kd(qa2 qa2Var, Context context) {
        super(context);
        this.a = (byte) 12;
        this.b = qa2Var;
        setWillNotDraw(false);
    }

    public kd(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }
}
