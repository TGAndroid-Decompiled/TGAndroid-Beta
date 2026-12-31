package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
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
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.RadioButton;
import org.telegram.ui.Components.ShutterButton;
public final class ke extends FrameLayout {
    public final byte a;
    public Object b;

    public ke(ph4 ph4Var, Context context) {
        super(context);
        String M0;
        this.a = (byte) 22;
        this.b = ph4Var;
        ImageView imageView = new ImageView(context);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(2131232215);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        int M = pm.M(22.0f);
        int i = ave.xi;
        byte b = 0;
        ShapeDrawable Z = ave.Z(M, ave.v0(null, i, false));
        xve M2 = bwe.M(i);
        imageView.setBackground(Z);
        bwe.j(imageView, Z, M2, null, null);
        addView(imageView, g2i.d(54, 44.0f, 49, 0.0f, 22.0f, 0.0f, 0.0f));
        ysa ysaVar = new ysa(context);
        ysaVar.setTypeface(pm.o());
        ysaVar.setTextSize(1, 20.0f);
        int i2 = ave.d5;
        bwe.X(ysaVar, i2, null);
        ysaVar.setGravity(1);
        ysaVar.setText(ph4Var.V0(ysaVar));
        mf7 mf7Var = ph4Var.S1;
        if (mf7Var != null && mf7Var.n) {
            b = 26;
        }
        ysaVar.s = b;
        addView(ysaVar, g2i.d(-2, -2.0f, 49, 20.0f, 84.0f, 20.0f, 0.0f));
        TextView textView = new TextView(context);
        if (ph4Var.T1.isEmpty()) {
            M0 = rf6.M0(2131750562, null);
        } else {
            M0 = rf6.M0(2131750563, null);
        }
        textView.setText(M0);
        textView.setLines(2);
        textView.setGravity(1);
        textView.setTextSize(1, 14.0f);
        bwe.X(textView, i2, null);
        addView(textView, g2i.d(-2, -2.0f, 49, 30.0f, 117.0f, 30.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(2131232111);
        bwe.s(imageView2, ave.w6, null, PorterDuff.Mode.MULTIPLY);
        imageView2.setOnClickListener(new dg3(this, (byte) 14));
        addView(imageView2, g2i.d(48, 48.0f, 53, 0.0f, -4.0f, 2.0f, 0.0f));
    }

    public final sd2 a() {
        return ((sd2[]) this.b)[0];
    }

    @Override
    public final void addView(View view, int i, int i2) {
        switch (this.a) {
            case 14:
                super.addView(view, i, i2);
                ((ma2) this.b).e();
                return;
            default:
                super.addView(view, i, i2);
                return;
        }
    }

    public final void b(en0 en0Var, hn0 hn0Var) {
        kz1 kz1Var = (kz1) this.b;
        kz1Var.c(en0Var, hn0Var);
        kz1Var.setIgnoreFastWay(true);
        kz1Var.setFadeHeightTop(pm.M(48.0f));
        kz1Var.setFadeHeightBottom(pm.M(48.0f));
    }

    public final void c() {
        sd2[] sd2VarArr = (sd2[]) this.b;
        sd2 sd2Var = sd2VarArr[0];
        sd2 sd2Var2 = sd2VarArr[1];
        sd2VarArr[0] = sd2Var2;
        sd2VarArr[1] = sd2Var;
        sd2Var2.n = true;
        sd2Var2.setVisibility(0);
        sd2VarArr[0].setScaleX(0.8f);
        sd2VarArr[0].setScaleY(0.8f);
        sd2VarArr[0].setAlpha(0.0f);
        sd2VarArr[0].setTranslationY(pm.M(20.0f));
        ViewPropertyAnimator translationY = sd2VarArr[0].animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).translationY(0.0f);
        t43 t43Var = t43.h;
        qp8.u(translationY, t43Var, 320L);
        sd2 sd2Var3 = sd2VarArr[1];
        sd2Var3.n = false;
        sd2Var3.setVisibility(0);
        sd2VarArr[1].animate().scaleX(0.8f).scaleY(0.8f).alpha(0.0f).translationY(-pm.M(20.0f)).setInterpolator(t43Var).setDuration(320L).withEndAction(new p92(sd2Var3, (byte) 3)).start();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 7:
                int measuredWidth = getMeasuredWidth() - pm.M(8.0f);
                v71 v71Var = (v71) this.b;
                wo woVar = v71Var.c;
                wo woVar2 = v71Var.b;
                int c = ((measuredWidth - ((int) woVar.c())) + ((int) woVar2.c())) / 2;
                if (rf6.a0) {
                    super.dispatchDraw(canvas);
                    return;
                }
                woVar2.setBounds(0, 0, c, getHeight());
                woVar2.draw(canvas);
                woVar.setBounds(pm.M(8.0f) + c, 0, getWidth(), getHeight());
                woVar.draw(canvas);
                return;
            case 28:
                mg5 mg5Var = (mg5) this.b;
                ts3 ts3Var = mg5Var.t0;
                k45 k45Var = mg5Var.u0;
                if (Build.VERSION.SDK_INT >= 31 && ts3Var != null) {
                    mg5Var.n0();
                    int measuredWidth2 = getMeasuredWidth();
                    int measuredHeight = getMeasuredHeight();
                    if (k45Var != null && !k45Var.r && k45Var.l(measuredWidth2, measuredHeight)) {
                        ts3Var.b(k45Var.j(measuredWidth2, measuredHeight), -3);
                        k45Var.k();
                    }
                }
                super.dispatchDraw(canvas);
                pm.P(canvas, this, mg5Var.getThemedColor(ave.X5), mg5Var.q0, 1.0f);
                return;
            default:
                super.dispatchDraw(canvas);
                return;
        }
    }

    @Override
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        switch (this.a) {
            case 17:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getAction() == 1) {
                    zw2 zw2Var = (zw2) this.b;
                    if (!zw2Var.n && !zw2Var.K) {
                        zw2Var.b();
                        return true;
                    }
                    zw2Var.c();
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
            case 9:
                dk1 dk1Var = (dk1) this.b;
                if (motionEvent.getActionMasked() == 0) {
                    dk1Var.y.a1.I0();
                    for (View view : dk1Var.b.getViewPages()) {
                        if (view instanceof bk1) {
                            ((bk1) view).a.I0();
                        }
                    }
                }
                return super.dispatchTouchEvent(motionEvent);
            case 11:
                x42 x42Var = (x42) this.b;
                if (motionEvent.getActionMasked() == 0 && (motionEvent.getY() < x42Var.Q0 || motionEvent.getY() > x42Var.R0)) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            case 24:
                if (motionEvent.getActionMasked() == 0) {
                    float y = motionEvent.getY();
                    nz4 nz4Var = (nz4) this.b;
                    if (y < nz4Var.O1) {
                        nz4Var.dismiss();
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
            case 11:
                canvas.save();
                int measuredWidth = getMeasuredWidth();
                int measuredHeight = getMeasuredHeight();
                x42 x42Var = (x42) this.b;
                canvas.clipRect(0, 0, measuredWidth, measuredHeight - x42Var.S0);
                if (!x42Var.R) {
                    z = super.drawChild(canvas, view, j);
                }
                canvas.restore();
                return z;
            case 24:
                nz4 nz4Var = (nz4) this.b;
                GradientDrawable gradientDrawable = nz4Var.N1;
                if (view == nz4Var.q1) {
                    int A0 = nz4Var.A0() + nz4Var.O1;
                    canvas.save();
                    canvas.clipRect(0, A0, getWidth(), getHeight());
                    boolean drawChild = super.drawChild(canvas, view, j);
                    canvas.restore();
                    if (nz4Var.P1 > 0.0f && gradientDrawable != null) {
                        gradientDrawable.setBounds(0, A0, getWidth(), pm.M(14.0f) + A0);
                        gradientDrawable.setAlpha((int) (nz4Var.P1 * 255.0f));
                        gradientDrawable.draw(canvas);
                    }
                    return drawChild;
                } else if (view == nz4Var.E1) {
                    if (nz4Var.H1 <= 0) {
                        return false;
                    }
                    int M = pm.M(96.0f) + nz4Var.O1;
                    canvas.save();
                    canvas.clipRect(0, M, getWidth(), nz4Var.H1 + M);
                    boolean drawChild2 = super.drawChild(canvas, view, j);
                    canvas.restore();
                    return drawChild2;
                } else {
                    return super.drawChild(canvas, view, j);
                }
            default:
                return super.drawChild(canvas, view, j);
        }
    }

    @Override
    public final boolean hasOverlappingRendering() {
        switch (this.a) {
            case 6:
                return false;
            default:
                return super.hasOverlappingRendering();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        switch (this.a) {
            case 18:
                px3 px3Var = (px3) this.b;
                n7g n7gVar = px3Var.l1;
                lx3 lx3Var = px3Var.k1;
                super.onDetachedFromWindow();
                try {
                    if ((!px3Var.C0() || lx3Var.getVisibility() != 0) && lx3Var.getParent() != null) {
                        removeView(lx3Var);
                        lx3Var.stopLoading();
                        lx3Var.loadUrl("about:blank");
                        lx3Var.destroy();
                    }
                    if (!n7gVar.f() && !px3Var.C0()) {
                        if (px3.Q1 == px3Var) {
                            px3.Q1 = null;
                        }
                        n7gVar.b();
                        return;
                    }
                    return;
                } catch (Exception e) {
                    qe4.g(e, true);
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
                gf1 gf1Var = (gf1) this.b;
                if (gf1Var == null) {
                    gf1Var = new gf1();
                    this.b = gf1Var;
                    gf1Var.k = false;
                    gf1Var.m = 2.0f;
                }
                gf1Var.f = getMeasuredWidth();
                RectF rectF = pm.P;
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                ((gf1) this.b).a(pm.M(4.0f), canvas, rectF, null);
                invalidate();
                return;
            case 4:
                ((nm0) this.b).e.a(canvas);
                return;
            case 11:
                x42 x42Var = (x42) this.b;
                Paint paint = x42Var.u0;
                paint.setColor(ave.u0(ave.b5, x42Var.c));
                canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() - x42Var.S0, paint);
                return;
            case 13:
                super.onDraw(canvas);
                f92 f92Var = (f92) this.b;
                if (f92Var.y > 0) {
                    canvas.drawRect(0.0f, getHeight() - f92Var.y, getWidth(), getHeight(), f92Var.H);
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
            case 7:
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
            case 7:
                super.onInterceptTouchEvent(motionEvent);
                return true;
            case 11:
                x42 x42Var = (x42) this.b;
                if (motionEvent.getActionMasked() == 0 && (motionEvent.getY() < x42Var.Q0 || motionEvent.getY() > x42Var.R0)) {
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
                if (((bf) this.b).L0) {
                    View findViewWithTag = findViewWithTag(-3);
                    View findViewWithTag2 = findViewWithTag(-4);
                    View findViewWithTag3 = findViewWithTag(-2);
                    View findViewWithTag4 = findViewWithTag(-1);
                    int paddingLeft = getPaddingLeft();
                    int paddingRight = i11 - getPaddingRight();
                    int max = Math.max(0, ((paddingRight - paddingLeft) - pm.M(8.0f)) / 2);
                    int i12 = paddingRight - max;
                    if (!rf6.a0) {
                        paddingLeft = i12;
                        i12 = paddingLeft;
                    }
                    int paddingTop = getPaddingTop();
                    int M2 = pm.M(44.0f) + paddingTop;
                    if (findViewWithTag != null) {
                        findViewWithTag.layout(i12, paddingTop, i12 + max, pm.M(40.0f) + paddingTop);
                    }
                    if (findViewWithTag2 != null) {
                        findViewWithTag2.layout(paddingLeft, paddingTop, paddingLeft + max, pm.M(40.0f) + paddingTop);
                    }
                    if (findViewWithTag3 != null) {
                        findViewWithTag3.layout(i12, M2, i12 + max, pm.M(40.0f) + M2);
                    }
                    if (findViewWithTag4 != null) {
                        findViewWithTag4.layout(paddingLeft, M2, max + paddingLeft, pm.M(40.0f) + M2);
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
                            if (rf6.a0) {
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
                                if (rf6.a0) {
                                    int paddingLeft2 = getPaddingLeft();
                                    if (view != null) {
                                        paddingLeft2 = dd8.v(8.0f, view.getMeasuredWidth(), paddingLeft2);
                                    }
                                    childAt.layout(paddingLeft2, getPaddingTop(), childAt.getMeasuredWidth() + paddingLeft2, childAt.getMeasuredHeight() + getPaddingTop());
                                } else {
                                    int paddingRight2 = (i11 - getPaddingRight()) - childAt.getMeasuredWidth();
                                    if (view != null) {
                                        paddingRight2 = qp8.C(8.0f, view.getMeasuredWidth(), paddingRight2);
                                    }
                                    childAt.layout(paddingRight2, getPaddingTop(), childAt.getMeasuredWidth() + paddingRight2, childAt.getMeasuredHeight() + getPaddingTop());
                                }
                            } else if (num.intValue() == -4) {
                                View findViewWithTag5 = findViewWithTag(-3);
                                if (rf6.a0) {
                                    if (findViewWithTag5 == null) {
                                        left = i11 - getPaddingRight();
                                        measuredWidth = childAt.getMeasuredWidth();
                                    } else {
                                        left = findViewWithTag5.getLeft() - pm.M(8.0f);
                                        measuredWidth = childAt.getMeasuredWidth();
                                    }
                                    int i14 = left - measuredWidth;
                                    childAt.layout(i14, getPaddingTop(), childAt.getMeasuredWidth() + i14, childAt.getMeasuredHeight() + getPaddingTop());
                                } else {
                                    if (findViewWithTag5 == null) {
                                        right = getPaddingLeft();
                                    } else {
                                        right = findViewWithTag5.getRight() + pm.M(8.0f);
                                    }
                                    childAt.layout(right, getPaddingTop(), childAt.getMeasuredWidth() + right, childAt.getMeasuredHeight() + getPaddingTop());
                                }
                            } else if (num.intValue() == -3) {
                                if (rf6.a0) {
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
                int min = Math.min(paddingLeft3, paddingTop2) - pm.M(24.0f);
                int min2 = Math.min(pm.M(60.0f), min);
                int M3 = (paddingTop2 - min2) - pm.M(48.0f);
                yd0 yd0Var = (yd0) this.b;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = yd0Var.d;
                actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft3, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(M3, Integer.MIN_VALUE));
                int b = o3i.b((paddingTop2 - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight()) - pm.M(48.0f), min2, min);
                rd0 rd0Var = yd0Var.c;
                rd0Var.measure(View.MeasureSpec.makeMeasureSpec(b, 1073741824), View.MeasureSpec.makeMeasureSpec(b, 1073741824));
                int E = qp8.E(48.0f, (paddingTop2 - b) - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight(), 2);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) actionBarPopupWindow$ActionBarPopupWindowLayout.getLayoutParams();
                ((FrameLayout.LayoutParams) rd0Var.getLayoutParams()).topMargin = pm.M(8.0f) + E;
                layoutParams.topMargin = pm.M(4.0f) + dd8.v(8.0f, E, b);
                layoutParams.leftMargin = pm.M(4.0f);
                layoutParams.rightMargin = pm.M(4.0f);
                super.onLayout(z, i, i2, i3, i4);
                return;
            case 4:
                super.onLayout(z, i, i2, i3, i4);
                int M4 = pm.M(36.0f);
                int i15 = ((i3 - i) - M4) / 2;
                int i16 = ((i4 - i2) - M4) / 2;
                ((nm0) this.b).e.f(i15, i16, i15 + M4, M4 + i16);
                return;
            case 12:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.b;
                ImageView[] imageViewArr = chatAttachAlertPhotoLayout.k0;
                ImageView imageView = chatAttachAlertPhotoLayout.G0;
                ShutterButton shutterButton = chatAttachAlertPhotoLayout.z0;
                TextView textView = chatAttachAlertPhotoLayout.F0;
                if (getMeasuredWidth() == pm.M(126.0f)) {
                    measuredWidth2 = getMeasuredWidth() / 2;
                    measuredHeight = getMeasuredHeight() / 2;
                    i7 = getMeasuredWidth() / 2;
                    int i17 = measuredHeight / 2;
                    measuredHeight2 = pm.M(17.0f) + measuredHeight + i17;
                    i8 = i17 - pm.M(17.0f);
                    M = i7;
                } else {
                    measuredWidth2 = getMeasuredWidth() / 2;
                    measuredHeight = (getMeasuredHeight() / 2) - pm.M(13.0f);
                    int i18 = measuredWidth2 / 2;
                    int M5 = measuredWidth2 + i18 + pm.M(17.0f);
                    M = i18 - pm.M(17.0f);
                    measuredHeight2 = (getMeasuredHeight() / 2) - pm.M(13.0f);
                    i7 = M5;
                    i8 = measuredHeight2;
                }
                int measuredHeight4 = (getMeasuredHeight() - textView.getMeasuredHeight()) - pm.M(12.0f);
                if (getMeasuredWidth() == pm.M(126.0f)) {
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
            case 13:
                super.onLayout(z, i, i2, i3, i4);
                f92 f92Var = (f92) this.b;
                if (f92Var.S && z) {
                    f92Var.q0(f92Var.U.e);
                    return;
                }
                return;
            case 21:
                xb4 xb4Var = (xb4) this.b;
                for (int i19 = 0; i19 < getChildCount(); i19++) {
                    View childAt2 = getChildAt(i19);
                    if (childAt2.getVisibility() != 8) {
                        int intValue = ((Integer) childAt2.getTag()).intValue();
                        int n = xb4.n() + xb4Var.K0[intValue];
                        boolean z2 = childAt2 instanceof wf0;
                        int[] iArr = xb4Var.L0;
                        if (z2) {
                            childAt2.layout(n, 0, iArr[intValue] + n, xb4Var.I0);
                        } else {
                            int M6 = (n + iArr[intValue]) - pm.M(6.0f);
                            childAt2.layout(M6 - childAt2.getMeasuredWidth(), xb4Var.I0 - pm.M(22.0f), M6, xb4Var.I0 - pm.M(6.0f));
                        }
                    }
                }
                return;
            case 24:
                nz4 nz4Var = (nz4) this.b;
                k61 k61Var = nz4Var.A1;
                if (k61Var != null) {
                    i9 = k61Var.getTop();
                } else {
                    i9 = 0;
                }
                super.onLayout(z, i, i2, i3, i4);
                if (k61Var != null && i9 != 0 && i9 != k61Var.getTop()) {
                    float translationY = k61Var.getTranslationY() + (i9 - k61Var.getTop());
                    View[] viewArr = {k61Var, nz4Var.B1};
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
            case 26:
                super.onLayout(z, i, i2, i3, i4);
                we5 we5Var = (we5) this.b;
                ke keVar = we5Var.b;
                int[] iArr2 = we5Var.L;
                keVar.getLocationOnScreen(iArr2);
                we5Var.S = iArr2[0];
                we5Var.R = iArr2[1] - pm.M(25.0f);
                return;
            case 27:
                super.onLayout(z, i, i2, i3, i4);
                ((uc5) this.b).z0();
                return;
            case 28:
                super.onLayout(z, i, i2, i3, i4);
                mg5 mg5Var = (mg5) this.b;
                mg5Var.p0();
                mg5Var.q0();
                vs4 vs4Var = mg5Var.f;
                la4 la4Var = mg5Var.b;
                vs4Var.setTranslationY(la4Var.f);
                mg5Var.r0();
                mg5Var.e.setTranslationY(pm.M(48.0f) + la4Var.f);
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
        boolean z = true;
        int i6 = 0;
        switch (this.a) {
            case 0:
                super.onMeasure(i, i2);
                int measuredWidth = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
                int childCount = getChildCount();
                if (((bf) this.b).L0) {
                    int max = Math.max(0, (measuredWidth - pm.M(8.0f)) / 2);
                    while (i6 < childCount) {
                        View childAt = getChildAt(i6);
                        if (childAt.getTag() != null) {
                            childAt.measure(View.MeasureSpec.makeMeasureSpec(max, 1073741824), View.MeasureSpec.makeMeasureSpec(pm.M(40.0f), 1073741824));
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
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(pm.M(48.0f), 1073741824));
                return;
            case 2:
                setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
                return;
            case 3:
                if (View.MeasureSpec.getSize(i) > pm.M(260.0f)) {
                    super.onMeasure(View.MeasureSpec.makeMeasureSpec(pm.M(320.0f), 1073741824), i2);
                    return;
                } else {
                    super.onMeasure(i, i2);
                    return;
                }
            case 18:
                int size = View.MeasureSpec.getSize(i);
                px3 px3Var = (px3) this.b;
                int min = (int) Math.min(px3Var.A1 / (px3Var.z1 / size), pm.q.y / 2);
                if (px3Var.C1) {
                    i6 = 22;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pm.M(i6 + 84) + min + 1, 1073741824));
                return;
            case 19:
                w34 w34Var = ((z24) this.b).J;
                if (((View) w34Var.getParent()) != null) {
                    M = (int) (view.getMeasuredHeight() - w34Var.getY());
                } else {
                    M = pm.M(120.0f);
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(M - w34Var.f1, 1073741824));
                return;
            case 20:
                w34 w34Var2 = ((s34) this.b).U;
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (qp8.E(8.0f, w34Var2.H0.getMeasuredHeight() - w34Var2.f1, 3) * 1.7f), 1073741824));
                return;
            case 21:
                xb4 xb4Var = (xb4) this.b;
                int n = xb4.n();
                if (rf6.a0) {
                    M2 = xb4.l();
                } else {
                    M2 = pm.M(14.0f);
                }
                int i8 = n + M2;
                int i9 = 0;
                while (true) {
                    int[] iArr = xb4Var.L0;
                    if (i9 < iArr.length) {
                        int i10 = iArr[i9];
                        if (i9 > 0) {
                            i3 = pm.M(4.0f);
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
                                boolean z2 = childAt3 instanceof wf0;
                                int[] iArr2 = xb4Var.L0;
                                if (z2) {
                                    childAt3.measure(View.MeasureSpec.makeMeasureSpec(iArr2[intValue], 1073741824), View.MeasureSpec.makeMeasureSpec(xb4Var.I0, 1073741824));
                                } else {
                                    childAt3.measure(View.MeasureSpec.makeMeasureSpec(iArr2[intValue], Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(pm.M(16.0f), 1073741824));
                                }
                            }
                            i6++;
                        }
                        setMeasuredDimension(i8, xb4Var.I0);
                        return;
                    }
                }
            case 22:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(pm.M(171.0f), 1073741824));
                return;
            case 23:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(pm.M(156.0f), 1073741824));
                return;
            case 24:
                nz4 nz4Var = (nz4) this.b;
                if (nz4Var.d) {
                    i4 = pm.q.y - pm.m;
                    i5 = nz4Var.e;
                } else {
                    i4 = pm.q.y;
                    i5 = pm.m;
                }
                int i11 = i4 - i5;
                if (View.MeasureSpec.getMode(i2) != 0 && View.MeasureSpec.getSize(i2) > 0) {
                    i11 = Math.min(i11, View.MeasureSpec.getSize(i2));
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i11, 1073741824));
                if (nz4Var.d && !nz4Var.R1) {
                    pm.h3(new lj4(nz4Var, (byte) 21));
                }
                nz4Var.R1 = nz4Var.d;
                return;
            case 25:
                super.onMeasure(i, i2);
                ((x15) this.b).O.measure(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
                return;
            case 27:
                uc5 uc5Var = (uc5) this.b;
                if (View.MeasureSpec.getSize(i) <= View.MeasureSpec.getSize(i2)) {
                    z = false;
                }
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) uc5Var.l1.getLayoutParams();
                if (z) {
                    int M3 = pm.M(80.0f);
                    marginLayoutParams.leftMargin = M3;
                    marginLayoutParams.rightMargin = M3;
                } else {
                    int M4 = pm.M(16.0f);
                    marginLayoutParams.leftMargin = M4;
                    marginLayoutParams.rightMargin = M4;
                }
                int E = qp8.E(200.0f, View.MeasureSpec.getSize(i), 2);
                uc5Var.k1.setPadding(E, 0, E, 0);
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pm.M(370.0f), 1073741824));
                measureChildWithMargins(uc5Var.m1, 0, 0, View.MeasureSpec.makeMeasureSpec(pm.M(64.0f), 1073741824), 0);
                return;
            case 28:
                mg5 mg5Var = (mg5) this.b;
                int size2 = View.MeasureSpec.getSize(i);
                int size3 = View.MeasureSpec.getSize(i2);
                if (!pm.S1() && size3 <= size2) {
                    mg5Var.g0 = pm.M(56.0f);
                } else {
                    mg5Var.g0 = pm.M(144.0f);
                }
                measureChildWithMargins(mg5.e0(mg5Var), i, 0, i2, 0);
                ((ViewGroup.MarginLayoutParams) mg5Var.s.getLayoutParams()).topMargin = pm.M(48.0f) + mg5.f0(mg5Var).getMeasuredHeight();
                ((ViewGroup.MarginLayoutParams) mg5Var.e.getLayoutParams()).topMargin = mg5.i0(mg5Var).getMeasuredHeight();
                ((ViewGroup.MarginLayoutParams) mg5Var.f.getLayoutParams()).topMargin = mg5.j0(mg5Var).getMeasuredHeight();
                ((ViewGroup.MarginLayoutParams) mg5Var.h.getLayoutParams()).topMargin = mg5.k0(mg5Var).getMeasuredHeight();
                mg5Var.h.getLayoutParams().height = mg5Var.g0;
                ((ViewGroup.MarginLayoutParams) mg5Var.d.getLayoutParams()).height = pm.M(53.0f) + mg5.l0(mg5Var).getMeasuredHeight() + mg5Var.g0;
                mg5Var.s0();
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
            case 17:
                super.onSizeChanged(i, i2, i3, i4);
                zw2 zw2Var = (zw2) this.b;
                pm0.d(zw2Var.s, zw2Var.y);
                zw2Var.t.d();
                return;
            default:
                super.onSizeChanged(i, i2, i3, i4);
                return;
        }
    }

    @Override
    public final void onViewAdded(View view) {
        switch (this.a) {
            case 10:
                super.onViewAdded(view);
                bringChildToFront((kz1) this.b);
                return;
            default:
                super.onViewAdded(view);
                return;
        }
    }

    @Override
    public final void setTranslationY(float f) {
        switch (this.a) {
            case 6:
                super.setTranslationY(f);
                sy0 sy0Var = (sy0) this.b;
                FrameLayout frameLayout = sy0Var.H;
                if (frameLayout != null) {
                    frameLayout.setTranslationY((-(sy0Var.c.getHeight() - sy0Var.b.getY())) + sy0Var.u0);
                }
                sy0Var.a0(f);
                return;
            case 7:
            default:
                super.setTranslationY(f);
                return;
            case 8:
                super.setTranslationY(f);
                ((vg1) this.b).b0.invalidate();
                return;
        }
    }

    @Override
    public final void setVisibility(int i) {
        switch (this.a) {
            case 26:
                super.setVisibility(i);
                ((we5) this.b).d.setVisibility(i);
                return;
            default:
                super.setVisibility(i);
                return;
        }
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        switch (this.a) {
            case 7:
                v71 v71Var = (v71) this.b;
                if (drawable != v71Var.c && drawable != v71Var.b && !super.verifyDrawable(drawable)) {
                    return false;
                }
                return true;
            default:
                return super.verifyDrawable(drawable);
        }
    }

    public ke(Context context, byte b) {
        super(context);
        this.a = b;
    }

    public ke(Context context) {
        super(context);
        this.a = (byte) 10;
        kz1 kz1Var = new kz1(context);
        this.b = kz1Var;
        addView(kz1Var, g2i.g());
    }

    public ke(Context context, wue wueVar) {
        super(context);
        this.a = (byte) 15;
        this.b = new sd2[2];
        int i = 0;
        while (true) {
            sd2[] sd2VarArr = (sd2[]) this.b;
            if (i < sd2VarArr.length) {
                sd2VarArr[i] = new sd2(context, wueVar);
                addView(((sd2[]) this.b)[i], g2i.e(-1, -1, 119));
                i++;
            } else {
                sd2VarArr[0].setVisibility(0);
                ((sd2[]) this.b)[1].setVisibility(8);
                return;
            }
        }
    }

    public ke(Context context, String str, j63 j63Var) {
        super(context);
        this.a = (byte) 29;
        int M = pm.M(12.0f);
        int i = ave.d5;
        Drawable Z = ave.Z(M, ave.q1(0.06f, ave.u0(i, j63Var)));
        xve K = bwe.K(0.06f, i);
        setBackground(Z);
        bwe.j(this, Z, K, null, j63Var);
        LinearLayout j = dd8.j(context, 1);
        addView(j, g2i.d(-1, -2.0f, 17, 6.0f, 0.0f, 6.0f, 0.0f));
        xo xoVar = new xo(context, false, true, true);
        this.b = xoVar;
        xoVar.b(0.6f, 450L, t43.h);
        xoVar.setTextSize(pm.M(17.0f));
        bwe.U(xoVar, i, j63Var);
        xoVar.setScaleProperty(0.7f);
        xoVar.setGravity(17);
        xoVar.setTypeface(pm.o());
        xoVar.setAllowCancel(true);
        j.addView(xoVar, g2i.k(0.0f, 0.0f, 0.0f, 1.66f, -1, 20));
        TextView textView = new TextView(context);
        textView.setTextSize(1, 11.0f);
        bwe.X(textView, i, j63Var);
        textView.setGravity(17);
        j.addView(textView, g2i.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        textView.setText(str);
    }

    public ke(f92 f92Var, Context context) {
        super(context);
        this.a = (byte) 13;
        this.b = f92Var;
        setWillNotDraw(false);
    }

    public ke(zp0 zp0Var, Activity activity) {
        super(activity);
        this.a = (byte) 5;
        this.b = zp0Var;
        setWillNotDraw(false);
        xp0 xp0Var = new xp0(zp0Var, getContext());
        xp0 xp0Var2 = new xp0(zp0Var, getContext());
        xp0 xp0Var3 = new xp0(zp0Var, getContext());
        xp0Var.b(2131231089, rf6.M0(2131753619, null));
        xp0Var2.b(2131231122, rf6.M0(2131749212, null));
        xp0Var3.b(2131231132, rf6.M0(2131750753, null));
        xp0Var.setOnClickListener(new View.OnClickListener(this) {
            public final ke b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                wue wueVar;
                byte b = r2;
                ke keVar = this.b;
                switch (b) {
                    case 0:
                        zp0 zp0Var2 = (zp0) keVar.b;
                        long j = zp0Var2.V;
                        vh1 vh1Var = zp0Var2.Y;
                        osd osdVar = zp0Var2.X;
                        int i = z76.Q2;
                        if (vh1Var != null && osdVar != null && zp0Var2.getParentActivity() != null) {
                            z76 z76Var = new z76(19, zp0Var2.getCurrentAccount(), zp0Var2.getResourceProvider(), zp0Var2.getParentActivity(), zp0Var2);
                            z76Var.n1(vh1Var);
                            z76Var.m1(osdVar, true);
                            z76Var.o1(j);
                            z76Var.a2 = null;
                            zp0Var2.showDialog(z76Var);
                            return;
                        }
                        return;
                    case 1:
                        zp0 zp0Var3 = (zp0) keVar.b;
                        zp0Var3.F0(true);
                        long j2 = zp0Var3.V;
                        wueVar = ((e) zp0Var3).resourceProvider;
                        uo0.y0(zp0Var3, wueVar, j2, null);
                        uo0.n1.J0 = new n1(keVar, (byte) 5);
                        return;
                    default:
                        zp0 zp0Var4 = (zp0) keVar.b;
                        z76 z76Var2 = new z76(31, zp0Var4.W, zp0Var4.getResourceProvider(), keVar.getContext(), zp0Var4);
                        z76Var2.m1(zp0Var4.X, true);
                        z76Var2.o1(zp0Var4.V);
                        zp0Var4.showDialog(z76Var2);
                        return;
                }
            }
        });
        xp0Var2.setOnClickListener(new View.OnClickListener(this) {
            public final ke b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                wue wueVar;
                byte b = r2;
                ke keVar = this.b;
                switch (b) {
                    case 0:
                        zp0 zp0Var2 = (zp0) keVar.b;
                        long j = zp0Var2.V;
                        vh1 vh1Var = zp0Var2.Y;
                        osd osdVar = zp0Var2.X;
                        int i = z76.Q2;
                        if (vh1Var != null && osdVar != null && zp0Var2.getParentActivity() != null) {
                            z76 z76Var = new z76(19, zp0Var2.getCurrentAccount(), zp0Var2.getResourceProvider(), zp0Var2.getParentActivity(), zp0Var2);
                            z76Var.n1(vh1Var);
                            z76Var.m1(osdVar, true);
                            z76Var.o1(j);
                            z76Var.a2 = null;
                            zp0Var2.showDialog(z76Var);
                            return;
                        }
                        return;
                    case 1:
                        zp0 zp0Var3 = (zp0) keVar.b;
                        zp0Var3.F0(true);
                        long j2 = zp0Var3.V;
                        wueVar = ((e) zp0Var3).resourceProvider;
                        uo0.y0(zp0Var3, wueVar, j2, null);
                        uo0.n1.J0 = new n1(keVar, (byte) 5);
                        return;
                    default:
                        zp0 zp0Var4 = (zp0) keVar.b;
                        z76 z76Var2 = new z76(31, zp0Var4.W, zp0Var4.getResourceProvider(), keVar.getContext(), zp0Var4);
                        z76Var2.m1(zp0Var4.X, true);
                        z76Var2.o1(zp0Var4.V);
                        zp0Var4.showDialog(z76Var2);
                        return;
                }
            }
        });
        xp0Var3.setOnClickListener(new View.OnClickListener(this) {
            public final ke b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                wue wueVar;
                byte b = r2;
                ke keVar = this.b;
                switch (b) {
                    case 0:
                        zp0 zp0Var2 = (zp0) keVar.b;
                        long j = zp0Var2.V;
                        vh1 vh1Var = zp0Var2.Y;
                        osd osdVar = zp0Var2.X;
                        int i = z76.Q2;
                        if (vh1Var != null && osdVar != null && zp0Var2.getParentActivity() != null) {
                            z76 z76Var = new z76(19, zp0Var2.getCurrentAccount(), zp0Var2.getResourceProvider(), zp0Var2.getParentActivity(), zp0Var2);
                            z76Var.n1(vh1Var);
                            z76Var.m1(osdVar, true);
                            z76Var.o1(j);
                            z76Var.a2 = null;
                            zp0Var2.showDialog(z76Var);
                            return;
                        }
                        return;
                    case 1:
                        zp0 zp0Var3 = (zp0) keVar.b;
                        zp0Var3.F0(true);
                        long j2 = zp0Var3.V;
                        wueVar = ((e) zp0Var3).resourceProvider;
                        uo0.y0(zp0Var3, wueVar, j2, null);
                        uo0.n1.J0 = new n1(keVar, (byte) 5);
                        return;
                    default:
                        zp0 zp0Var4 = (zp0) keVar.b;
                        z76 z76Var2 = new z76(31, zp0Var4.W, zp0Var4.getResourceProvider(), keVar.getContext(), zp0Var4);
                        z76Var2.m1(zp0Var4.X, true);
                        z76Var2.o1(zp0Var4.V);
                        zp0Var4.showDialog(z76Var2);
                        return;
                }
            }
        });
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(0);
        linearLayout.addView(xp0Var, g2i.k(6.0f, 0.0f, 6.0f, 0.0f, -2, -2));
        if (gg7.w1(zp0Var.W).r4.g2.f && gd2.N(zp0Var.m0)) {
            linearLayout.addView(xp0Var2, g2i.k(6.0f, 0.0f, 6.0f, 0.0f, -2, -2));
        }
        linearLayout.addView(xp0Var3, g2i.k(6.0f, 0.0f, 6.0f, 0.0f, -2, -2));
        addView(linearLayout, g2i.d(-2, -2.0f, 1, 0.0f, 19.0f, 0.0f, 0.0f));
    }

    public ke(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }
}
