package defpackage;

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
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.RadioButton;
import org.telegram.ui.Components.ShutterButton;
public final class jd extends FrameLayout {
    public final byte a;
    public Object b;

    public jd(ki4 ki4Var, Context context) {
        super(context);
        String M0;
        this.a = (byte) 21;
        this.b = ki4Var;
        ImageView imageView = new ImageView(context);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(2131232210);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        int M = am.M(22.0f);
        int i = jwb.Di;
        byte b = 0;
        ShapeDrawable b0 = jwb.b0(M, jwb.x0(null, i, false));
        dxb M2 = hxb.M(i);
        imageView.setBackground(b0);
        hxb.j(imageView, b0, M2, null, null);
        addView(imageView, b1f.d(54, 44.0f, 49, 0.0f, 22.0f, 0.0f, 0.0f));
        xxa xxaVar = new xxa(context);
        xxaVar.setTypeface(am.o());
        xxaVar.setTextSize(1, 20.0f);
        int i2 = jwb.j5;
        hxb.X(xxaVar, i2, null);
        xxaVar.setGravity(1);
        xxaVar.setText(ki4Var.U0(xxaVar));
        qh7 qh7Var = ki4Var.P1;
        if (qh7Var != null && qh7Var.n) {
            b = 26;
        }
        xxaVar.s = b;
        addView(xxaVar, b1f.d(-2, -2.0f, 49, 20.0f, 84.0f, 20.0f, 0.0f));
        TextView textView = new TextView(context);
        if (ki4Var.Q1.isEmpty()) {
            M0 = jh6.M0(2131750598, null);
        } else {
            M0 = jh6.M0(2131750599, null);
        }
        textView.setText(M0);
        textView.setLines(2);
        textView.setGravity(1);
        textView.setTextSize(1, 14.0f);
        hxb.X(textView, i2, null);
        addView(textView, b1f.d(-2, -2.0f, 49, 30.0f, 117.0f, 30.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(2131232106);
        hxb.s(imageView2, jwb.C6, null, PorterDuff.Mode.MULTIPLY);
        imageView2.setOnClickListener(new jh3(this, (byte) 13));
        addView(imageView2, b1f.d(48, 48.0f, 53, 0.0f, -4.0f, 2.0f, 0.0f));
    }

    public final ef2 a() {
        return ((ef2[]) this.b)[0];
    }

    @Override
    public final void addView(View view, int i, int i2) {
        switch (this.a) {
            case 13:
                super.addView(view, i, i2);
                ((wb2) this.b).e();
                return;
            default:
                super.addView(view, i, i2);
                return;
        }
    }

    public final void b(tm0 tm0Var, xm0 xm0Var) {
        q02 q02Var = (q02) this.b;
        q02Var.c(tm0Var, xm0Var);
        q02Var.setIgnoreFastWay(true);
        q02Var.setFadeHeightTop(am.M(48.0f));
        q02Var.setFadeHeightBottom(am.M(48.0f));
    }

    public final void c() {
        ef2[] ef2VarArr = (ef2[]) this.b;
        ef2 ef2Var = ef2VarArr[0];
        ef2 ef2Var2 = ef2VarArr[1];
        ef2VarArr[0] = ef2Var2;
        ef2VarArr[1] = ef2Var;
        ef2Var2.n = true;
        ef2Var2.setVisibility(0);
        ef2VarArr[0].setScaleX(0.8f);
        ef2VarArr[0].setScaleY(0.8f);
        ef2VarArr[0].setAlpha(0.0f);
        ef2VarArr[0].setTranslationY(am.M(20.0f));
        ViewPropertyAnimator translationY = ef2VarArr[0].animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).translationY(0.0f);
        r63 r63Var = r63.h;
        zr8.t(translationY, r63Var, 320L);
        ef2 ef2Var3 = ef2VarArr[1];
        ef2Var3.n = false;
        ef2Var3.setVisibility(0);
        ef2VarArr[1].animate().scaleX(0.8f).scaleY(0.8f).alpha(0.0f).translationY(-am.M(20.0f)).setInterpolator(r63Var).setDuration(320L).withEndAction(new je2(ef2Var3, (byte) 1)).start();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 6:
                int measuredWidth = getMeasuredWidth() - am.M(8.0f);
                x71 x71Var = (x71) this.b;
                ho hoVar = x71Var.c;
                ho hoVar2 = x71Var.b;
                int c = ((measuredWidth - ((int) hoVar.c())) + ((int) hoVar2.c())) / 2;
                if (jh6.a0) {
                    super.dispatchDraw(canvas);
                    return;
                }
                hoVar2.setBounds(0, 0, c, getHeight());
                hoVar2.draw(canvas);
                hoVar.setBounds(am.M(8.0f) + c, 0, getWidth(), getHeight());
                hoVar.draw(canvas);
                return;
            case 26:
                ei5 ei5Var = (ei5) this.b;
                ct3 ct3Var = ei5Var.q0;
                v45 v45Var = ei5Var.r0;
                if (Build.VERSION.SDK_INT >= 31 && ct3Var != null) {
                    ei5Var.h0();
                    int measuredWidth2 = getMeasuredWidth();
                    int measuredHeight = getMeasuredHeight();
                    if (v45Var != null && !v45Var.r && v45Var.j(measuredWidth2, measuredHeight)) {
                        ct3Var.b(v45Var.h(measuredWidth2, measuredHeight), -3);
                        v45Var.i();
                    }
                }
                super.dispatchDraw(canvas);
                am.P(canvas, this, ei5Var.getThemedColor(jwb.d6), ei5Var.n0, 1.0f);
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
                    vy2 vy2Var = (vy2) this.b;
                    if (!vy2Var.n && !vy2Var.K) {
                        vy2Var.b();
                        return true;
                    }
                    vy2Var.c();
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
                    ok1Var.y.X0.G0();
                    for (View view : ok1Var.b.getViewPages()) {
                        if (view instanceof mk1) {
                            ((mk1) view).a.G0();
                        }
                    }
                }
                return super.dispatchTouchEvent(motionEvent);
            case 10:
                i62 i62Var = (i62) this.b;
                if (motionEvent.getActionMasked() == 0 && (motionEvent.getY() < i62Var.N0 || motionEvent.getY() > i62Var.O0)) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            case 23:
                if (motionEvent.getActionMasked() == 0) {
                    float y = motionEvent.getY();
                    g05 g05Var = (g05) this.b;
                    if (y < g05Var.I1) {
                        g05Var.dismiss();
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
                i62 i62Var = (i62) this.b;
                canvas.clipRect(0, 0, measuredWidth, measuredHeight - i62Var.P0);
                if (!i62Var.O) {
                    z = super.drawChild(canvas, view, j);
                }
                canvas.restore();
                return z;
            case 23:
                g05 g05Var = (g05) this.b;
                GradientDrawable gradientDrawable = g05Var.H1;
                if (view == g05Var.q1) {
                    int i = g05Var.I1 + g05Var.D1;
                    canvas.save();
                    canvas.clipRect(0, i, getWidth(), getHeight());
                    boolean drawChild = super.drawChild(canvas, view, j);
                    canvas.restore();
                    if (g05Var.J1 > 0.0f && gradientDrawable != null) {
                        gradientDrawable.setBounds(0, i, getWidth(), am.M(14.0f) + i);
                        gradientDrawable.setAlpha((int) (g05Var.J1 * 255.0f));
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
                tx3 tx3Var = (tx3) this.b;
                g7d g7dVar = tx3Var.i1;
                px3 px3Var = tx3Var.h1;
                super.onDetachedFromWindow();
                try {
                    if ((!tx3Var.C0() || px3Var.getVisibility() != 0) && px3Var.getParent() != null) {
                        removeView(px3Var);
                        px3Var.stopLoading();
                        px3Var.loadUrl("about:blank");
                        px3Var.destroy();
                    }
                    if (!g7dVar.f() && !tx3Var.C0()) {
                        if (tx3.N1 == tx3Var) {
                            tx3.N1 = null;
                        }
                        g7dVar.b();
                        return;
                    }
                    return;
                } catch (Exception e) {
                    lf4.g(e, true);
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
                pf1 pf1Var = (pf1) this.b;
                if (pf1Var == null) {
                    pf1Var = new pf1();
                    this.b = pf1Var;
                    pf1Var.k = false;
                    pf1Var.m = 2.0f;
                }
                pf1Var.f = getMeasuredWidth();
                RectF rectF = am.P;
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                ((pf1) this.b).a(am.M(4.0f), canvas, rectF, null);
                invalidate();
                return;
            case 4:
                ((cm0) this.b).e.a(canvas);
                return;
            case 10:
                i62 i62Var = (i62) this.b;
                Paint paint = i62Var.r0;
                paint.setColor(jwb.w0(jwb.h5, i62Var.c));
                canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() - i62Var.P0, paint);
                return;
            case 12:
                super.onDraw(canvas);
                oa2 oa2Var = (oa2) this.b;
                if (oa2Var.y > 0) {
                    canvas.drawRect(0.0f, getHeight() - oa2Var.y, getWidth(), getHeight(), oa2Var.E);
                    return;
                }
                return;
            case 29:
                super.onDraw(canvas);
                vj8 vj8Var = (vj8) this.b;
                Paint paint2 = vj8Var.b1;
                t28 t28Var = vj8Var.U0;
                paint2.setAlpha((int) ((1.0f - vj8Var.d1) * t28Var.getAlpha() * 102.0f));
                RectF rectF2 = am.P;
                t28Var.b(rectF2);
                h46 h46Var = vj8Var.C0;
                int top = h46Var.getTop();
                float translationY = t28Var.getTranslationY() + h46Var.getTranslationY() + t28Var.getTop() + top;
                float f = rectF2.left;
                e38 e38Var = vj8Var.V0;
                rectF2.set(am.U1(f, e38Var.getLeft(), vj8Var.d1), am.U1(rectF2.top + translationY, e38Var.getTop() - e38Var.getTranslationY(), vj8Var.d1), am.U1(rectF2.right, e38Var.getRight(), vj8Var.d1), am.U1(translationY + rectF2.bottom, e38Var.getBottom() - e38Var.getTranslationY(), vj8Var.d1));
                float M = am.M(am.X1(vj8Var.d1, 32, 16));
                Paint paint3 = vj8Var.c1;
                int alpha = paint3.getAlpha();
                paint3.setAlpha((int) (alpha * vj8Var.d1));
                canvas.drawRoundRect(rectF2, M, M, paint3);
                paint3.setAlpha(alpha);
                canvas.drawRoundRect(rectF2, M, M, paint2);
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
                i62 i62Var = (i62) this.b;
                if (motionEvent.getActionMasked() == 0 && (motionEvent.getY() < i62Var.N0 || motionEvent.getY() > i62Var.O0)) {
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
                if (((ce) this.b).I0) {
                    View findViewWithTag = findViewWithTag(-3);
                    View findViewWithTag2 = findViewWithTag(-4);
                    View findViewWithTag3 = findViewWithTag(-2);
                    View findViewWithTag4 = findViewWithTag(-1);
                    int paddingLeft = getPaddingLeft();
                    int paddingRight = i11 - getPaddingRight();
                    int max = Math.max(0, ((paddingRight - paddingLeft) - am.M(8.0f)) / 2);
                    int i12 = paddingRight - max;
                    if (!jh6.a0) {
                        paddingLeft = i12;
                        i12 = paddingLeft;
                    }
                    int paddingTop = getPaddingTop();
                    int M2 = am.M(44.0f) + paddingTop;
                    if (findViewWithTag != null) {
                        findViewWithTag.layout(i12, paddingTop, i12 + max, am.M(40.0f) + paddingTop);
                    }
                    if (findViewWithTag2 != null) {
                        findViewWithTag2.layout(paddingLeft, paddingTop, paddingLeft + max, am.M(40.0f) + paddingTop);
                    }
                    if (findViewWithTag3 != null) {
                        findViewWithTag3.layout(i12, M2, i12 + max, am.M(40.0f) + M2);
                    }
                    if (findViewWithTag4 != null) {
                        findViewWithTag4.layout(paddingLeft, M2, max + paddingLeft, am.M(40.0f) + M2);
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
                            if (jh6.a0) {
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
                                if (jh6.a0) {
                                    int paddingLeft2 = getPaddingLeft();
                                    if (view != null) {
                                        paddingLeft2 = gp9.w(8.0f, view.getMeasuredWidth(), paddingLeft2);
                                    }
                                    childAt.layout(paddingLeft2, getPaddingTop(), childAt.getMeasuredWidth() + paddingLeft2, childAt.getMeasuredHeight() + getPaddingTop());
                                } else {
                                    int paddingRight2 = (i11 - getPaddingRight()) - childAt.getMeasuredWidth();
                                    if (view != null) {
                                        paddingRight2 = zr8.D(8.0f, view.getMeasuredWidth(), paddingRight2);
                                    }
                                    childAt.layout(paddingRight2, getPaddingTop(), childAt.getMeasuredWidth() + paddingRight2, childAt.getMeasuredHeight() + getPaddingTop());
                                }
                            } else if (num.intValue() == -4) {
                                View findViewWithTag5 = findViewWithTag(-3);
                                if (jh6.a0) {
                                    if (findViewWithTag5 == null) {
                                        left = i11 - getPaddingRight();
                                        measuredWidth = childAt.getMeasuredWidth();
                                    } else {
                                        left = findViewWithTag5.getLeft() - am.M(8.0f);
                                        measuredWidth = childAt.getMeasuredWidth();
                                    }
                                    int i14 = left - measuredWidth;
                                    childAt.layout(i14, getPaddingTop(), childAt.getMeasuredWidth() + i14, childAt.getMeasuredHeight() + getPaddingTop());
                                } else {
                                    if (findViewWithTag5 == null) {
                                        right = getPaddingLeft();
                                    } else {
                                        right = findViewWithTag5.getRight() + am.M(8.0f);
                                    }
                                    childAt.layout(right, getPaddingTop(), childAt.getMeasuredWidth() + right, childAt.getMeasuredHeight() + getPaddingTop());
                                }
                            } else if (num.intValue() == -3) {
                                if (jh6.a0) {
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
                int min = Math.min(paddingLeft3, paddingTop2) - am.M(24.0f);
                int min2 = Math.min(am.M(60.0f), min);
                int M3 = (paddingTop2 - min2) - am.M(48.0f);
                ld0 ld0Var = (ld0) this.b;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = ld0Var.d;
                actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft3, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(M3, Integer.MIN_VALUE));
                int b = i2f.b((paddingTop2 - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight()) - am.M(48.0f), min2, min);
                dd0 dd0Var = ld0Var.c;
                dd0Var.measure(View.MeasureSpec.makeMeasureSpec(b, 1073741824), View.MeasureSpec.makeMeasureSpec(b, 1073741824));
                int E = zr8.E(48.0f, (paddingTop2 - b) - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight(), 2);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) actionBarPopupWindow$ActionBarPopupWindowLayout.getLayoutParams();
                ((FrameLayout.LayoutParams) dd0Var.getLayoutParams()).topMargin = am.M(8.0f) + E;
                layoutParams.topMargin = am.M(4.0f) + gp9.w(8.0f, E, b);
                layoutParams.leftMargin = am.M(4.0f);
                layoutParams.rightMargin = am.M(4.0f);
                super.onLayout(z, i, i2, i3, i4);
                return;
            case 4:
                super.onLayout(z, i, i2, i3, i4);
                int M4 = am.M(36.0f);
                int i15 = ((i3 - i) - M4) / 2;
                int i16 = ((i4 - i2) - M4) / 2;
                ((cm0) this.b).e.f(i15, i16, i15 + M4, M4 + i16);
                return;
            case 11:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.b;
                ImageView[] imageViewArr = chatAttachAlertPhotoLayout.h0;
                ImageView imageView = chatAttachAlertPhotoLayout.D0;
                ShutterButton shutterButton = chatAttachAlertPhotoLayout.w0;
                TextView textView = chatAttachAlertPhotoLayout.C0;
                if (getMeasuredWidth() == am.M(126.0f)) {
                    measuredWidth2 = getMeasuredWidth() / 2;
                    measuredHeight = getMeasuredHeight() / 2;
                    i7 = getMeasuredWidth() / 2;
                    int i17 = measuredHeight / 2;
                    measuredHeight2 = am.M(17.0f) + measuredHeight + i17;
                    i8 = i17 - am.M(17.0f);
                    M = i7;
                } else {
                    measuredWidth2 = getMeasuredWidth() / 2;
                    measuredHeight = (getMeasuredHeight() / 2) - am.M(13.0f);
                    int i18 = measuredWidth2 / 2;
                    int M5 = measuredWidth2 + i18 + am.M(17.0f);
                    M = i18 - am.M(17.0f);
                    measuredHeight2 = (getMeasuredHeight() / 2) - am.M(13.0f);
                    i7 = M5;
                    i8 = measuredHeight2;
                }
                int measuredHeight4 = (getMeasuredHeight() - textView.getMeasuredHeight()) - am.M(12.0f);
                if (getMeasuredWidth() == am.M(126.0f)) {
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
                oa2 oa2Var = (oa2) this.b;
                if (oa2Var.P && z) {
                    oa2Var.k0(oa2Var.R.e);
                    return;
                }
                return;
            case 20:
                oc4 oc4Var = (oc4) this.b;
                for (int i19 = 0; i19 < getChildCount(); i19++) {
                    View childAt2 = getChildAt(i19);
                    if (childAt2.getVisibility() != 8) {
                        int intValue = ((Integer) childAt2.getTag()).intValue();
                        int n = oc4.n() + oc4Var.G0[intValue];
                        boolean z2 = childAt2 instanceof lf0;
                        int[] iArr = oc4Var.H0;
                        if (z2) {
                            childAt2.layout(n, 0, iArr[intValue] + n, oc4Var.E0);
                        } else {
                            int M6 = (n + iArr[intValue]) - am.M(6.0f);
                            childAt2.layout(M6 - childAt2.getMeasuredWidth(), oc4Var.E0 - am.M(22.0f), M6, oc4Var.E0 - am.M(6.0f));
                        }
                    }
                }
                return;
            case 23:
                g05 g05Var = (g05) this.b;
                l61 l61Var = g05Var.A1;
                if (l61Var != null) {
                    i9 = l61Var.getTop();
                } else {
                    i9 = 0;
                }
                super.onLayout(z, i, i2, i3, i4);
                if (l61Var != null && i9 != 0 && i9 != l61Var.getTop()) {
                    float translationY = l61Var.getTranslationY() + (i9 - l61Var.getTop());
                    View[] viewArr = {l61Var, g05Var.B1};
                    while (i10 < 2) {
                        View view2 = viewArr[i10];
                        view2.animate().cancel();
                        view2.setTranslationY(translationY);
                        view2.animate().translationY(0.0f).setStartDelay(0L).setDuration(250L).setInterpolator(jb.w).start();
                        i10++;
                    }
                    return;
                }
                return;
            case 25:
                super.onLayout(z, i, i2, i3, i4);
                fg5 fg5Var = (fg5) this.b;
                jd jdVar = fg5Var.b;
                int[] iArr2 = fg5Var.I;
                jdVar.getLocationOnScreen(iArr2);
                fg5Var.P = iArr2[0];
                fg5Var.O = iArr2[1] - am.M(25.0f);
                return;
            case 26:
                super.onLayout(z, i, i2, i3, i4);
                ei5 ei5Var = (ei5) this.b;
                ei5Var.j0();
                ei5Var.k0();
                zt4 zt4Var = ei5Var.f;
                ab4 ab4Var = ei5Var.b;
                zt4Var.setTranslationY(ab4Var.f);
                ei5Var.l0();
                ei5Var.e.setTranslationY(am.M(48.0f) + ab4Var.f);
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
                if (((ce) this.b).I0) {
                    int max = Math.max(0, (measuredWidth - am.M(8.0f)) / 2);
                    while (i6 < childCount) {
                        View childAt = getChildAt(i6);
                        if (childAt.getTag() != null) {
                            childAt.measure(View.MeasureSpec.makeMeasureSpec(max, 1073741824), View.MeasureSpec.makeMeasureSpec(am.M(40.0f), 1073741824));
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
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(am.M(48.0f), 1073741824));
                return;
            case 2:
                setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
                return;
            case 3:
                if (View.MeasureSpec.getSize(i) > am.M(260.0f)) {
                    super.onMeasure(View.MeasureSpec.makeMeasureSpec(am.M(320.0f), 1073741824), i2);
                    return;
                } else {
                    super.onMeasure(i, i2);
                    return;
                }
            case 17:
                int size = View.MeasureSpec.getSize(i);
                tx3 tx3Var = (tx3) this.b;
                int min = (int) Math.min(tx3Var.x1 / (tx3Var.w1 / size), am.q.y / 2);
                if (tx3Var.z1) {
                    i6 = 22;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(am.M(i6 + 84) + min + 1, 1073741824));
                return;
            case 18:
                y44 y44Var = ((y34) this.b).G;
                if (((View) y44Var.getParent()) != null) {
                    M = (int) (view.getMeasuredHeight() - y44Var.getY());
                } else {
                    M = am.M(120.0f);
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(M - y44Var.c1, 1073741824));
                return;
            case 19:
                y44 y44Var2 = ((t44) this.b).R;
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (zr8.E(8.0f, y44Var2.E0.getMeasuredHeight() - y44Var2.c1, 3) * 1.7f), 1073741824));
                return;
            case 20:
                oc4 oc4Var = (oc4) this.b;
                int n = oc4.n();
                if (jh6.a0) {
                    M2 = oc4.l();
                } else {
                    M2 = am.M(14.0f);
                }
                int i8 = n + M2;
                int i9 = 0;
                while (true) {
                    int[] iArr = oc4Var.H0;
                    if (i9 < iArr.length) {
                        int i10 = iArr[i9];
                        if (i9 > 0) {
                            i3 = am.M(4.0f);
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
                                boolean z = childAt3 instanceof lf0;
                                int[] iArr2 = oc4Var.H0;
                                if (z) {
                                    childAt3.measure(View.MeasureSpec.makeMeasureSpec(iArr2[intValue], 1073741824), View.MeasureSpec.makeMeasureSpec(oc4Var.E0, 1073741824));
                                } else {
                                    childAt3.measure(View.MeasureSpec.makeMeasureSpec(iArr2[intValue], Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(am.M(16.0f), 1073741824));
                                }
                            }
                            i6++;
                        }
                        setMeasuredDimension(i8, oc4Var.E0);
                        return;
                    }
                }
            case 21:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(am.M(171.0f), 1073741824));
                return;
            case 22:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(am.M(156.0f), 1073741824));
                return;
            case 23:
                g05 g05Var = (g05) this.b;
                if (g05Var.d) {
                    i4 = am.q.y - am.m;
                    i5 = g05Var.e;
                } else {
                    i4 = am.q.y;
                    i5 = am.m;
                }
                int i11 = i4 - i5;
                if (View.MeasureSpec.getMode(i2) != 0 && View.MeasureSpec.getSize(i2) > 0) {
                    i11 = Math.min(i11, View.MeasureSpec.getSize(i2));
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i11, 1073741824));
                if (g05Var.d && !g05Var.L1) {
                    am.f3(new wz4(g05Var, (byte) 1));
                }
                g05Var.L1 = g05Var.d;
                return;
            case 24:
                super.onMeasure(i, i2);
                ((u25) this.b).L.measure(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
                return;
            case 26:
                ei5 ei5Var = (ei5) this.b;
                int size2 = View.MeasureSpec.getSize(i);
                int size3 = View.MeasureSpec.getSize(i2);
                if (!am.R1() && size3 <= size2) {
                    ei5Var.d0 = am.M(56.0f);
                } else {
                    ei5Var.d0 = am.M(144.0f);
                }
                measureChildWithMargins(ei5.a0(ei5Var), i, 0, i2, 0);
                ((ViewGroup.MarginLayoutParams) ei5Var.s.getLayoutParams()).topMargin = am.M(48.0f) + ei5.b0(ei5Var).getMeasuredHeight();
                ((ViewGroup.MarginLayoutParams) ei5Var.e.getLayoutParams()).topMargin = ei5.c0(ei5Var).getMeasuredHeight();
                ((ViewGroup.MarginLayoutParams) ei5Var.f.getLayoutParams()).topMargin = ei5.d0(ei5Var).getMeasuredHeight();
                ((ViewGroup.MarginLayoutParams) ei5Var.h.getLayoutParams()).topMargin = ei5.e0(ei5Var).getMeasuredHeight();
                ei5Var.h.getLayoutParams().height = ei5Var.d0;
                ((ViewGroup.MarginLayoutParams) ei5Var.d.getLayoutParams()).height = am.M(53.0f) + ei5.f0(ei5Var).getMeasuredHeight() + ei5Var.d0;
                ei5Var.m0();
                super.onMeasure(i, i2);
                return;
            case 28:
                int size4 = View.MeasureSpec.getSize(i);
                int size5 = View.MeasureSpec.getSize(i2);
                ux5 ux5Var = (ux5) this.b;
                if (!am.R1() && size5 <= size4) {
                    M3 = am.M(78.0f);
                } else {
                    M3 = am.M(144.0f);
                }
                ux5Var.x = M3;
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
                vy2 vy2Var = (vy2) this.b;
                em0.d(vy2Var.s, vy2Var.y);
                vy2Var.t.d();
                return;
            default:
                super.onSizeChanged(i, i2, i3, i4);
                return;
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 29:
                if (motionEvent.getActionMasked() == 0) {
                    vj8 vj8Var = (vj8) this.b;
                    if (vj8Var.e1) {
                        vj8Var.v0(false);
                        return true;
                    }
                }
                return super.onTouchEvent(motionEvent);
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    @Override
    public final void onViewAdded(View view) {
        switch (this.a) {
            case 9:
                super.onViewAdded(view);
                bringChildToFront((q02) this.b);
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
                vy0 vy0Var = (vy0) this.b;
                FrameLayout frameLayout = vy0Var.E;
                if (frameLayout != null) {
                    frameLayout.setTranslationY((-(vy0Var.c.getHeight() - vy0Var.b.getY())) + vy0Var.r0);
                }
                vy0Var.a0(f);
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
                ((fg5) this.b).d.setVisibility(i);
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

    public jd(Context context, byte b) {
        super(context);
        this.a = b;
    }

    public jd(Context context) {
        super(context);
        this.a = (byte) 9;
        q02 q02Var = new q02(context);
        this.b = q02Var;
        addView(q02Var, b1f.g());
    }

    public jd(Context context, ewb ewbVar) {
        super(context);
        this.a = (byte) 14;
        this.b = new ef2[2];
        int i = 0;
        while (true) {
            ef2[] ef2VarArr = (ef2[]) this.b;
            if (i < ef2VarArr.length) {
                ef2VarArr[i] = new ef2(context, ewbVar);
                addView(((ef2[]) this.b)[i], b1f.e(-1, -1, 119));
                i++;
            } else {
                ef2VarArr[0].setVisibility(0);
                ((ef2[]) this.b)[1].setVisibility(8);
                return;
            }
        }
    }

    public jd(Context context, String str, e83 e83Var) {
        super(context);
        this.a = (byte) 27;
        int M = am.M(12.0f);
        int i = jwb.j5;
        Drawable b0 = jwb.b0(M, jwb.r1(0.06f, jwb.w0(i, e83Var)));
        dxb K = hxb.K(0.06f, i);
        setBackground(b0);
        hxb.j(this, b0, K, null, e83Var);
        LinearLayout j = gp9.j(context, 1);
        addView(j, b1f.d(-1, -2.0f, 17, 6.0f, 0.0f, 6.0f, 0.0f));
        io ioVar = new io(context, false, true, true);
        this.b = ioVar;
        ioVar.b(0.6f, 450L, r63.h);
        ioVar.setTextSize(am.M(17.0f));
        hxb.U(ioVar, i, e83Var);
        ioVar.setScaleProperty(0.7f);
        ioVar.setGravity(17);
        ioVar.setTypeface(am.o());
        ioVar.setAllowCancel(true);
        j.addView(ioVar, b1f.k(0.0f, 0.0f, 0.0f, 1.66f, -1, 20));
        TextView textView = new TextView(context);
        textView.setTextSize(1, 11.0f);
        hxb.X(textView, i, e83Var);
        textView.setGravity(17);
        j.addView(textView, b1f.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        textView.setText(str);
    }

    public jd(oa2 oa2Var, Context context) {
        super(context);
        this.a = (byte) 12;
        this.b = oa2Var;
        setWillNotDraw(false);
    }

    public jd(vj8 vj8Var, Context context) {
        super(context);
        this.a = (byte) 29;
        this.b = vj8Var;
        setWillNotDraw(false);
    }

    public jd(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }
}
