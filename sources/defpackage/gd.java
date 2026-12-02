package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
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
public final class gd extends FrameLayout {
    public final byte a;
    public Object b;

    public gd(th4 th4Var, Context context) {
        super(context);
        String M0;
        this.a = (byte) 21;
        this.b = th4Var;
        ImageView imageView = new ImageView(context);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(2131232208);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        int M = ol.M(22.0f);
        int i = xtb.Fi;
        byte b = 0;
        ShapeDrawable b0 = xtb.b0(M, xtb.w0(null, i, false));
        rub M2 = vub.M(i);
        imageView.setBackground(b0);
        vub.j(imageView, b0, M2, null, null);
        addView(imageView, tye.d(54, 44.0f, 49, 0.0f, 22.0f, 0.0f, 0.0f));
        lva lvaVar = new lva(context);
        lvaVar.setTypeface(ol.o());
        lvaVar.setTextSize(1, 20.0f);
        int i2 = xtb.j5;
        vub.X(lvaVar, i2, null);
        lvaVar.setGravity(1);
        lvaVar.setText(th4Var.U0(lvaVar));
        fg7 fg7Var = th4Var.P1;
        if (fg7Var != null && fg7Var.n) {
            b = 26;
        }
        lvaVar.s = b;
        addView(lvaVar, tye.d(-2, -2.0f, 49, 20.0f, 84.0f, 20.0f, 0.0f));
        TextView textView = new TextView(context);
        if (th4Var.Q1.isEmpty()) {
            M0 = pf6.M0(2131750596, null);
        } else {
            M0 = pf6.M0(2131750597, null);
        }
        textView.setText(M0);
        textView.setLines(2);
        textView.setGravity(1);
        textView.setTextSize(1, 14.0f);
        vub.X(textView, i2, null);
        addView(textView, tye.d(-2, -2.0f, 49, 30.0f, 117.0f, 30.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(2131232104);
        vub.s(imageView2, xtb.C6, null, PorterDuff.Mode.MULTIPLY);
        imageView2.setOnClickListener(new kj3(this, (byte) 12));
        addView(imageView2, tye.d(48, 48.0f, 53, 0.0f, -4.0f, 2.0f, 0.0f));
    }

    public final we2 a() {
        return ((we2[]) this.b)[0];
    }

    @Override
    public final void addView(View view, int i, int i2) {
        switch (this.a) {
            case 13:
                super.addView(view, i, i2);
                ((ob2) this.b).e();
                return;
            default:
                super.addView(view, i, i2);
                return;
        }
    }

    public final void b(im0 im0Var, lm0 lm0Var) {
        k02 k02Var = (k02) this.b;
        k02Var.c(im0Var, lm0Var);
        k02Var.setIgnoreFastWay(true);
        k02Var.setFadeHeightTop(ol.M(48.0f));
        k02Var.setFadeHeightBottom(ol.M(48.0f));
    }

    public final void c() {
        we2[] we2VarArr = (we2[]) this.b;
        we2 we2Var = we2VarArr[0];
        we2 we2Var2 = we2VarArr[1];
        we2VarArr[0] = we2Var2;
        we2VarArr[1] = we2Var;
        we2Var2.n = true;
        we2Var2.setVisibility(0);
        we2VarArr[0].setScaleX(0.8f);
        we2VarArr[0].setScaleY(0.8f);
        we2VarArr[0].setAlpha(0.0f);
        we2VarArr[0].setTranslationY(ol.M(20.0f));
        ViewPropertyAnimator translationY = we2VarArr[0].animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).translationY(0.0f);
        j63 j63Var = j63.h;
        op8.t(translationY, j63Var, 320L);
        we2 we2Var3 = we2VarArr[1];
        we2Var3.n = false;
        we2Var3.setVisibility(0);
        we2VarArr[1].animate().scaleX(0.8f).scaleY(0.8f).alpha(0.0f).translationY(-ol.M(20.0f)).setInterpolator(j63Var).setDuration(320L).withEndAction(new be2(we2Var3, (byte) 1)).start();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 6:
                int measuredWidth = getMeasuredWidth() - ol.M(8.0f);
                m71 m71Var = (m71) this.b;
                tn tnVar = m71Var.c;
                tn tnVar2 = m71Var.b;
                int c = ((measuredWidth - ((int) tnVar.c())) + ((int) tnVar2.c())) / 2;
                if (pf6.a0) {
                    super.dispatchDraw(canvas);
                    return;
                }
                tnVar2.setBounds(0, 0, c, getHeight());
                tnVar2.draw(canvas);
                tnVar.setBounds(ol.M(8.0f) + c, 0, getWidth(), getHeight());
                tnVar.draw(canvas);
                return;
            case 25:
                mg5 mg5Var = (mg5) this.b;
                us3 us3Var = mg5Var.q0;
                b35 b35Var = mg5Var.r0;
                if (Build.VERSION.SDK_INT >= 31 && us3Var != null) {
                    mg5Var.g0();
                    int measuredWidth2 = getMeasuredWidth();
                    int measuredHeight = getMeasuredHeight();
                    if (b35Var != null && !b35Var.r && b35Var.k(measuredWidth2, measuredHeight)) {
                        us3Var.b(b35Var.i(measuredWidth2, measuredHeight), -3);
                        b35Var.j();
                    }
                }
                super.dispatchDraw(canvas);
                ol.P(canvas, this, mg5Var.getThemedColor(xtb.d6), mg5Var.n0, 1.0f);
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
                    oy2 oy2Var = (oy2) this.b;
                    if (!oy2Var.n && !oy2Var.K) {
                        oy2Var.b();
                        return true;
                    }
                    oy2Var.c();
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
                fk1 fk1Var = (fk1) this.b;
                if (motionEvent.getActionMasked() == 0) {
                    fk1Var.x.X0.G0();
                    for (View view : fk1Var.b.getViewPages()) {
                        if (view instanceof dk1) {
                            ((dk1) view).a.G0();
                        }
                    }
                }
                return super.dispatchTouchEvent(motionEvent);
            case 9:
            default:
                return super.dispatchTouchEvent(motionEvent);
            case 10:
                c62 c62Var = (c62) this.b;
                if (motionEvent.getActionMasked() == 0 && (motionEvent.getY() < c62Var.N0 || motionEvent.getY() > c62Var.O0)) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        switch (this.a) {
            case 10:
                canvas.save();
                int measuredWidth = getMeasuredWidth();
                int measuredHeight = getMeasuredHeight();
                c62 c62Var = (c62) this.b;
                boolean z = false;
                canvas.clipRect(0, 0, measuredWidth, measuredHeight - c62Var.P0);
                if (!c62Var.O) {
                    z = super.drawChild(canvas, view, j);
                }
                canvas.restore();
                return z;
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
                lx3 lx3Var = (lx3) this.b;
                z4d z4dVar = lx3Var.i1;
                hx3 hx3Var = lx3Var.h1;
                super.onDetachedFromWindow();
                try {
                    if ((!lx3Var.C0() || hx3Var.getVisibility() != 0) && hx3Var.getParent() != null) {
                        removeView(hx3Var);
                        hx3Var.stopLoading();
                        hx3Var.loadUrl("about:blank");
                        hx3Var.destroy();
                    }
                    if (!z4dVar.f() && !lx3Var.C0()) {
                        if (lx3.N1 == lx3Var) {
                            lx3.N1 = null;
                        }
                        z4dVar.b();
                        return;
                    }
                    return;
                } catch (Exception e) {
                    ve4.g(e, true);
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
                RectF rectF = ol.P;
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                ((gf1) this.b).a(ol.M(4.0f), canvas, rectF, null);
                invalidate();
                return;
            case 4:
                ((pl0) this.b).e.a(canvas);
                return;
            case 10:
                c62 c62Var = (c62) this.b;
                Paint paint = c62Var.r0;
                paint.setColor(xtb.v0(xtb.h5, c62Var.c));
                canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() - c62Var.P0, paint);
                return;
            case 12:
                super.onDraw(canvas);
                ha2 ha2Var = (ha2) this.b;
                if (ha2Var.y > 0) {
                    canvas.drawRect(0.0f, getHeight() - ha2Var.y, getWidth(), getHeight(), ha2Var.E);
                    return;
                }
                return;
            case 29:
                super.onDraw(canvas);
                kh8 kh8Var = (kh8) this.b;
                Paint paint2 = kh8Var.v1;
                l08 l08Var = kh8Var.o1;
                paint2.setAlpha((int) ((1.0f - kh8Var.x1) * l08Var.getAlpha() * 102.0f));
                RectF rectF2 = ol.P;
                l08Var.b(rectF2);
                p26 p26Var = kh8Var.W0;
                int top = p26Var.getTop();
                float translationY = l08Var.getTranslationY() + p26Var.getTranslationY() + l08Var.getTop() + top;
                float f = rectF2.left;
                w08 w08Var = kh8Var.p1;
                rectF2.set(ol.S1(f, w08Var.getLeft(), kh8Var.x1), ol.S1(rectF2.top + translationY, w08Var.getTop() - w08Var.getTranslationY(), kh8Var.x1), ol.S1(rectF2.right, w08Var.getRight(), kh8Var.x1), ol.S1(translationY + rectF2.bottom, w08Var.getBottom() - w08Var.getTranslationY(), kh8Var.x1));
                float M = ol.M(ol.V1(kh8Var.x1, 32, 16));
                Paint paint3 = kh8Var.w1;
                int alpha = paint3.getAlpha();
                paint3.setAlpha((int) (alpha * kh8Var.x1));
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
        char c2 = 2;
        switch (this.a) {
            case 0:
                int childCount = getChildCount();
                int i9 = i3 - i;
                if (((pd) this.b).L0) {
                    View findViewWithTag = findViewWithTag(-3);
                    View findViewWithTag2 = findViewWithTag(-4);
                    View findViewWithTag3 = findViewWithTag(-2);
                    View findViewWithTag4 = findViewWithTag(-1);
                    int paddingLeft = getPaddingLeft();
                    int paddingRight = i9 - getPaddingRight();
                    int max = Math.max(0, ((paddingRight - paddingLeft) - ol.M(8.0f)) / 2);
                    int i10 = paddingRight - max;
                    if (!pf6.a0) {
                        paddingLeft = i10;
                        i10 = paddingLeft;
                    }
                    int paddingTop = getPaddingTop();
                    int M2 = ol.M(44.0f) + paddingTop;
                    if (findViewWithTag != null) {
                        findViewWithTag.layout(i10, paddingTop, i10 + max, ol.M(40.0f) + paddingTop);
                    }
                    if (findViewWithTag2 != null) {
                        findViewWithTag2.layout(paddingLeft, paddingTop, paddingLeft + max, ol.M(40.0f) + paddingTop);
                    }
                    if (findViewWithTag3 != null) {
                        findViewWithTag3.layout(i10, M2, i10 + max, ol.M(40.0f) + M2);
                    }
                    if (findViewWithTag4 != null) {
                        findViewWithTag4.layout(paddingLeft, M2, max + paddingLeft, ol.M(40.0f) + M2);
                        return;
                    }
                    return;
                }
                View view = null;
                int i11 = 0;
                while (i11 < childCount) {
                    View childAt = getChildAt(i11);
                    Integer num = (Integer) childAt.getTag();
                    if (num != null) {
                        if (num.intValue() == -1) {
                            if (pf6.a0) {
                                childAt.layout(getPaddingLeft(), getPaddingTop(), childAt.getMeasuredWidth() + getPaddingLeft(), childAt.getMeasuredHeight() + getPaddingTop());
                            } else {
                                childAt.layout((i9 - getPaddingRight()) - childAt.getMeasuredWidth(), getPaddingTop(), i9 - getPaddingRight(), childAt.getMeasuredHeight() + getPaddingTop());
                            }
                            c = c2;
                            view = childAt;
                        } else if (num.intValue() == -2) {
                            if (pf6.a0) {
                                int paddingLeft2 = getPaddingLeft();
                                if (view != null) {
                                    paddingLeft2 = dn9.w(8.0f, view.getMeasuredWidth(), paddingLeft2);
                                }
                                c = c2;
                                childAt.layout(paddingLeft2, getPaddingTop(), childAt.getMeasuredWidth() + paddingLeft2, childAt.getMeasuredHeight() + getPaddingTop());
                            } else {
                                c = c2;
                                int paddingRight2 = (i9 - getPaddingRight()) - childAt.getMeasuredWidth();
                                if (view != null) {
                                    paddingRight2 = op8.B(8.0f, view.getMeasuredWidth(), paddingRight2);
                                }
                                childAt.layout(paddingRight2, getPaddingTop(), childAt.getMeasuredWidth() + paddingRight2, childAt.getMeasuredHeight() + getPaddingTop());
                            }
                        } else {
                            c = c2;
                            if (num.intValue() == -4) {
                                View findViewWithTag5 = findViewWithTag(-3);
                                if (pf6.a0) {
                                    if (findViewWithTag5 == null) {
                                        left = i9 - getPaddingRight();
                                        measuredWidth = childAt.getMeasuredWidth();
                                    } else {
                                        left = findViewWithTag5.getLeft() - ol.M(8.0f);
                                        measuredWidth = childAt.getMeasuredWidth();
                                    }
                                    int i12 = left - measuredWidth;
                                    childAt.layout(i12, getPaddingTop(), childAt.getMeasuredWidth() + i12, childAt.getMeasuredHeight() + getPaddingTop());
                                } else {
                                    if (findViewWithTag5 == null) {
                                        right = getPaddingLeft();
                                    } else {
                                        right = findViewWithTag5.getRight() + ol.M(8.0f);
                                    }
                                    childAt.layout(right, getPaddingTop(), childAt.getMeasuredWidth() + right, childAt.getMeasuredHeight() + getPaddingTop());
                                }
                            } else if (num.intValue() == -3) {
                                if (pf6.a0) {
                                    childAt.layout((i9 - getPaddingRight()) - childAt.getMeasuredWidth(), getPaddingTop(), i9 - getPaddingRight(), childAt.getMeasuredHeight() + getPaddingTop());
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
                    i11++;
                    c2 = c;
                }
                return;
            case 2:
                int paddingLeft3 = ((i3 - i) - getPaddingLeft()) - getPaddingRight();
                int paddingTop2 = ((i4 - i2) - getPaddingTop()) - getPaddingBottom();
                int min = Math.min(paddingLeft3, paddingTop2) - ol.M(24.0f);
                int min2 = Math.min(ol.M(60.0f), min);
                int M3 = (paddingTop2 - min2) - ol.M(48.0f);
                ad0 ad0Var = (ad0) this.b;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = ad0Var.d;
                actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft3, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(M3, Integer.MIN_VALUE));
                int b = zze.b((paddingTop2 - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight()) - ol.M(48.0f), min2, min);
                sc0 sc0Var = ad0Var.c;
                sc0Var.measure(View.MeasureSpec.makeMeasureSpec(b, 1073741824), View.MeasureSpec.makeMeasureSpec(b, 1073741824));
                int D = op8.D(48.0f, (paddingTop2 - b) - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight(), 2);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) actionBarPopupWindow$ActionBarPopupWindowLayout.getLayoutParams();
                ((FrameLayout.LayoutParams) sc0Var.getLayoutParams()).topMargin = ol.M(8.0f) + D;
                layoutParams.topMargin = ol.M(4.0f) + dn9.w(8.0f, D, b);
                layoutParams.leftMargin = ol.M(4.0f);
                layoutParams.rightMargin = ol.M(4.0f);
                super.onLayout(z, i, i2, i3, i4);
                return;
            case 4:
                super.onLayout(z, i, i2, i3, i4);
                int M4 = ol.M(36.0f);
                int i13 = ((i3 - i) - M4) / 2;
                int i14 = ((i4 - i2) - M4) / 2;
                ((pl0) this.b).e.f(i13, i14, i13 + M4, M4 + i14);
                return;
            case 11:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.b;
                ImageView[] imageViewArr = chatAttachAlertPhotoLayout.h0;
                ImageView imageView = chatAttachAlertPhotoLayout.D0;
                ShutterButton shutterButton = chatAttachAlertPhotoLayout.w0;
                TextView textView = chatAttachAlertPhotoLayout.C0;
                if (getMeasuredWidth() == ol.M(126.0f)) {
                    measuredWidth2 = getMeasuredWidth() / 2;
                    measuredHeight = getMeasuredHeight() / 2;
                    i7 = getMeasuredWidth() / 2;
                    int i15 = measuredHeight / 2;
                    measuredHeight2 = ol.M(17.0f) + measuredHeight + i15;
                    i8 = i15 - ol.M(17.0f);
                    M = i7;
                } else {
                    measuredWidth2 = getMeasuredWidth() / 2;
                    measuredHeight = (getMeasuredHeight() / 2) - ol.M(13.0f);
                    int i16 = measuredWidth2 / 2;
                    int M5 = measuredWidth2 + i16 + ol.M(17.0f);
                    M = i16 - ol.M(17.0f);
                    measuredHeight2 = (getMeasuredHeight() / 2) - ol.M(13.0f);
                    i7 = M5;
                    i8 = measuredHeight2;
                }
                int measuredHeight4 = (getMeasuredHeight() - textView.getMeasuredHeight()) - ol.M(12.0f);
                if (getMeasuredWidth() == ol.M(126.0f)) {
                    textView.layout(measuredWidth2 - (textView.getMeasuredWidth() / 2), getMeasuredHeight(), (textView.getMeasuredWidth() / 2) + measuredWidth2, textView.getMeasuredHeight() + getMeasuredHeight());
                } else {
                    textView.layout(measuredWidth2 - (textView.getMeasuredWidth() / 2), measuredHeight4, (textView.getMeasuredWidth() / 2) + measuredWidth2, textView.getMeasuredHeight() + measuredHeight4);
                }
                shutterButton.layout(measuredWidth2 - (shutterButton.getMeasuredWidth() / 2), measuredHeight - (shutterButton.getMeasuredHeight() / 2), (shutterButton.getMeasuredWidth() / 2) + measuredWidth2, (shutterButton.getMeasuredHeight() / 2) + measuredHeight);
                imageView.layout(i7 - (imageView.getMeasuredWidth() / 2), measuredHeight2 - (imageView.getMeasuredHeight() / 2), (imageView.getMeasuredWidth() / 2) + i7, (imageView.getMeasuredHeight() / 2) + measuredHeight2);
                for (int i17 = 0; i17 < 2; i17++) {
                    ImageView imageView2 = imageViewArr[i17];
                    imageView2.layout(M - (imageView2.getMeasuredWidth() / 2), i8 - (imageViewArr[i17].getMeasuredHeight() / 2), (imageViewArr[i17].getMeasuredWidth() / 2) + M, (imageViewArr[i17].getMeasuredHeight() / 2) + i8);
                }
                return;
            case 12:
                super.onLayout(z, i, i2, i3, i4);
                ha2 ha2Var = (ha2) this.b;
                if (ha2Var.P && z) {
                    ha2Var.j0(ha2Var.R.e);
                    return;
                }
                return;
            case 20:
                hc4 hc4Var = (hc4) this.b;
                for (int i18 = 0; i18 < getChildCount(); i18++) {
                    View childAt2 = getChildAt(i18);
                    if (childAt2.getVisibility() != 8) {
                        int intValue = ((Integer) childAt2.getTag()).intValue();
                        int j = hc4.j() + hc4Var.h0[intValue];
                        boolean z2 = childAt2 instanceof af0;
                        int[] iArr = hc4Var.i0;
                        if (z2) {
                            childAt2.layout(j, 0, iArr[intValue] + j, hc4Var.f0);
                        } else {
                            int M6 = (j + iArr[intValue]) - ol.M(6.0f);
                            childAt2.layout(M6 - childAt2.getMeasuredWidth(), hc4Var.f0 - ol.M(22.0f), M6, hc4Var.f0 - ol.M(6.0f));
                        }
                    }
                }
                return;
            case 24:
                super.onLayout(z, i, i2, i3, i4);
                me5 me5Var = (me5) this.b;
                gd gdVar = me5Var.b;
                int[] iArr2 = me5Var.I;
                gdVar.getLocationOnScreen(iArr2);
                me5Var.P = iArr2[0];
                me5Var.O = iArr2[1] - ol.M(25.0f);
                return;
            case 25:
                super.onLayout(z, i, i2, i3, i4);
                mg5 mg5Var = (mg5) this.b;
                mg5Var.i0();
                mg5Var.j0();
                jt4 jt4Var = mg5Var.f;
                ua4 ua4Var = mg5Var.b;
                jt4Var.setTranslationY(ua4Var.f);
                mg5Var.k0();
                mg5Var.e.setTranslationY(ol.M(48.0f) + ua4Var.f);
                return;
            case 27:
                super.onLayout(z, i, i2, i3, i4);
                up5 up5Var = (up5) this.b;
                TextView textView2 = up5Var.b;
                if (textView2 != null) {
                    int measuredWidth4 = ((up5Var.b.getMeasuredWidth() / 2) + textView2.getLeft()) - (up5Var.c.getMeasuredWidth() / 2);
                    int top = (up5Var.e.getTop() + ((up5Var.b.getMeasuredHeight() - up5Var.c.getMeasuredHeight()) / 2)) - ol.M(16.0f);
                    TextView textView3 = up5Var.c;
                    textView3.layout(measuredWidth4, top, textView3.getMeasuredWidth() + measuredWidth4, up5Var.c.getMeasuredHeight() + top);
                    return;
                }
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
        int M3;
        int i4 = 0;
        switch (this.a) {
            case 0:
                super.onMeasure(i, i2);
                int measuredWidth = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
                int childCount = getChildCount();
                if (((pd) this.b).L0) {
                    int max = Math.max(0, (measuredWidth - ol.M(8.0f)) / 2);
                    while (i4 < childCount) {
                        View childAt = getChildAt(i4);
                        if (childAt.getTag() != null) {
                            childAt.measure(View.MeasureSpec.makeMeasureSpec(max, 1073741824), View.MeasureSpec.makeMeasureSpec(ol.M(40.0f), 1073741824));
                        }
                        i4++;
                    }
                    return;
                }
                int i5 = 0;
                while (i4 < childCount) {
                    View childAt2 = getChildAt(i4);
                    if ((childAt2 instanceof TextView) && childAt2.getTag() != null) {
                        i5 = childAt2.getMeasuredWidth() + i5;
                    }
                    i4++;
                }
                if (i5 > measuredWidth) {
                    View findViewWithTag = findViewWithTag(-2);
                    View findViewWithTag2 = findViewWithTag(-4);
                    View findViewWithTag3 = findViewWithTag(-3);
                    if (findViewWithTag != null && findViewWithTag3 != null) {
                        if (findViewWithTag.getMeasuredWidth() < findViewWithTag3.getMeasuredWidth()) {
                            findViewWithTag3.measure(View.MeasureSpec.makeMeasureSpec(findViewWithTag3.getMeasuredWidth() - (i5 - measuredWidth), 1073741824), View.MeasureSpec.makeMeasureSpec(findViewWithTag3.getMeasuredHeight(), 1073741824));
                            return;
                        } else {
                            findViewWithTag.measure(View.MeasureSpec.makeMeasureSpec(findViewWithTag.getMeasuredWidth() - (i5 - measuredWidth), 1073741824), View.MeasureSpec.makeMeasureSpec(findViewWithTag.getMeasuredHeight(), 1073741824));
                            return;
                        }
                    } else if (findViewWithTag2 != null && findViewWithTag3 != null) {
                        if (findViewWithTag2.getMeasuredWidth() < findViewWithTag3.getMeasuredWidth()) {
                            findViewWithTag3.measure(View.MeasureSpec.makeMeasureSpec(findViewWithTag3.getMeasuredWidth() - (i5 - measuredWidth), 1073741824), View.MeasureSpec.makeMeasureSpec(findViewWithTag3.getMeasuredHeight(), 1073741824));
                            return;
                        } else {
                            findViewWithTag2.measure(View.MeasureSpec.makeMeasureSpec(findViewWithTag2.getMeasuredWidth() - (i5 - measuredWidth), 1073741824), View.MeasureSpec.makeMeasureSpec(findViewWithTag2.getMeasuredHeight(), 1073741824));
                            return;
                        }
                    } else {
                        return;
                    }
                }
                return;
            case 1:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(ol.M(48.0f), 1073741824));
                return;
            case 2:
                setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
                return;
            case 3:
                if (View.MeasureSpec.getSize(i) > ol.M(260.0f)) {
                    super.onMeasure(View.MeasureSpec.makeMeasureSpec(ol.M(320.0f), 1073741824), i2);
                    return;
                } else {
                    super.onMeasure(i, i2);
                    return;
                }
            case 17:
                int size = View.MeasureSpec.getSize(i);
                lx3 lx3Var = (lx3) this.b;
                int min = (int) Math.min(lx3Var.x1 / (lx3Var.w1 / size), ol.q.y / 2);
                if (lx3Var.z1) {
                    i4 = 22;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(ol.M(i4 + 84) + min + 1, 1073741824));
                return;
            case 18:
                r44 r44Var = ((r34) this.b).G;
                if (((View) r44Var.getParent()) != null) {
                    M = (int) (view.getMeasuredHeight() - r44Var.getY());
                } else {
                    M = ol.M(120.0f);
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(M - r44Var.c1, 1073741824));
                return;
            case 19:
                r44 r44Var2 = ((m44) this.b).R;
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (op8.D(8.0f, r44Var2.E0.getMeasuredHeight() - r44Var2.c1, 3) * 1.7f), 1073741824));
                return;
            case 20:
                hc4 hc4Var = (hc4) this.b;
                int j = hc4.j();
                if (pf6.a0) {
                    M2 = hc4.i();
                } else {
                    M2 = ol.M(14.0f);
                }
                int i6 = j + M2;
                int i7 = 0;
                while (true) {
                    int[] iArr = hc4Var.i0;
                    if (i7 < iArr.length) {
                        int i8 = iArr[i7];
                        if (i7 > 0) {
                            i3 = ol.M(4.0f);
                        } else {
                            i3 = 0;
                        }
                        i6 += i8 + i3;
                        i7++;
                    } else {
                        while (i4 < getChildCount()) {
                            View childAt3 = getChildAt(i4);
                            if (childAt3.getVisibility() != 8) {
                                int intValue = ((Integer) childAt3.getTag()).intValue();
                                boolean z = childAt3 instanceof af0;
                                int[] iArr2 = hc4Var.i0;
                                if (z) {
                                    childAt3.measure(View.MeasureSpec.makeMeasureSpec(iArr2[intValue], 1073741824), View.MeasureSpec.makeMeasureSpec(hc4Var.f0, 1073741824));
                                } else {
                                    childAt3.measure(View.MeasureSpec.makeMeasureSpec(iArr2[intValue], Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(ol.M(16.0f), 1073741824));
                                }
                            }
                            i4++;
                        }
                        setMeasuredDimension(i6, hc4Var.f0);
                        return;
                    }
                }
            case 21:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(ol.M(171.0f), 1073741824));
                return;
            case 22:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(ol.M(156.0f), 1073741824));
                return;
            case 23:
                super.onMeasure(i, i2);
                ((b15) this.b).L.measure(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
                return;
            case 25:
                mg5 mg5Var = (mg5) this.b;
                int size2 = View.MeasureSpec.getSize(i);
                int size3 = View.MeasureSpec.getSize(i2);
                if (!ol.P1() && size3 <= size2) {
                    mg5Var.d0 = ol.M(56.0f);
                } else {
                    mg5Var.d0 = ol.M(144.0f);
                }
                measureChildWithMargins(mg5.Z(mg5Var), i, 0, i2, 0);
                ((ViewGroup.MarginLayoutParams) mg5Var.s.getLayoutParams()).topMargin = ol.M(48.0f) + mg5.a0(mg5Var).getMeasuredHeight();
                ((ViewGroup.MarginLayoutParams) mg5Var.e.getLayoutParams()).topMargin = mg5.b0(mg5Var).getMeasuredHeight();
                ((ViewGroup.MarginLayoutParams) mg5Var.f.getLayoutParams()).topMargin = mg5.c0(mg5Var).getMeasuredHeight();
                ((ViewGroup.MarginLayoutParams) mg5Var.h.getLayoutParams()).topMargin = mg5.d0(mg5Var).getMeasuredHeight();
                mg5Var.h.getLayoutParams().height = mg5Var.d0;
                ((ViewGroup.MarginLayoutParams) mg5Var.d.getLayoutParams()).height = ol.M(53.0f) + mg5.e0(mg5Var).getMeasuredHeight() + mg5Var.d0;
                mg5Var.l0();
                super.onMeasure(i, i2);
                return;
            case 28:
                int size4 = View.MeasureSpec.getSize(i);
                int size5 = View.MeasureSpec.getSize(i2);
                dw5 dw5Var = (dw5) this.b;
                if (!ol.P1() && size5 <= size4) {
                    M3 = ol.M(78.0f);
                } else {
                    M3 = ol.M(144.0f);
                }
                dw5Var.x = M3;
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
                oy2 oy2Var = (oy2) this.b;
                rl0.d(oy2Var.s, oy2Var.y);
                oy2Var.t.d();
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
                    kh8 kh8Var = (kh8) this.b;
                    if (kh8Var.y1) {
                        kh8Var.D0(false);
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
                bringChildToFront((k02) this.b);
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
                ky0 ky0Var = (ky0) this.b;
                FrameLayout frameLayout = ky0Var.E;
                if (frameLayout != null) {
                    frameLayout.setTranslationY((-(ky0Var.c.getHeight() - ky0Var.b.getY())) + ky0Var.r0);
                }
                ky0Var.a0(f);
                return;
            case 6:
            default:
                super.setTranslationY(f);
                return;
            case 7:
                super.setTranslationY(f);
                ((xg1) this.b).Y.invalidate();
                return;
        }
    }

    @Override
    public final void setVisibility(int i) {
        switch (this.a) {
            case 24:
                super.setVisibility(i);
                ((me5) this.b).d.setVisibility(i);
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
                m71 m71Var = (m71) this.b;
                if (drawable != m71Var.c && drawable != m71Var.b && !super.verifyDrawable(drawable)) {
                    return false;
                }
                return true;
            default:
                return super.verifyDrawable(drawable);
        }
    }

    public gd(Context context, byte b) {
        super(context);
        this.a = b;
    }

    public gd(Context context) {
        super(context);
        this.a = (byte) 9;
        k02 k02Var = new k02(context);
        this.b = k02Var;
        addView(k02Var, tye.g());
    }

    public gd(Context context, stb stbVar) {
        super(context);
        this.a = (byte) 14;
        this.b = new we2[2];
        int i = 0;
        while (true) {
            we2[] we2VarArr = (we2[]) this.b;
            if (i < we2VarArr.length) {
                we2VarArr[i] = new we2(context, stbVar);
                addView(((we2[]) this.b)[i], tye.e(-1, -1, 119));
                i++;
            } else {
                we2VarArr[0].setVisibility(0);
                ((we2[]) this.b)[1].setVisibility(8);
                return;
            }
        }
    }

    public gd(Context context, String str, w73 w73Var) {
        super(context);
        this.a = (byte) 26;
        int M = ol.M(12.0f);
        int i = xtb.j5;
        Drawable b0 = xtb.b0(M, xtb.p1(0.06f, xtb.v0(i, w73Var)));
        rub K = vub.K(0.06f, i);
        setBackground(b0);
        vub.j(this, b0, K, null, w73Var);
        LinearLayout j = dn9.j(context, 1);
        addView(j, tye.d(-1, -2.0f, 17, 6.0f, 0.0f, 6.0f, 0.0f));
        un unVar = new un(context, false, true, true);
        this.b = unVar;
        unVar.b(0.6f, 450L, j63.h);
        unVar.setTextSize(ol.M(17.0f));
        vub.U(unVar, i, w73Var);
        unVar.setScaleProperty(0.7f);
        unVar.setGravity(17);
        unVar.setTypeface(ol.o());
        unVar.setAllowCancel(true);
        j.addView(unVar, tye.k(0.0f, 0.0f, 0.0f, 1.66f, -1, 20));
        TextView textView = new TextView(context);
        textView.setTextSize(1, 11.0f);
        vub.X(textView, i, w73Var);
        textView.setGravity(17);
        j.addView(textView, tye.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        textView.setText(str);
    }

    public gd(ha2 ha2Var, Context context) {
        super(context);
        this.a = (byte) 12;
        this.b = ha2Var;
        setWillNotDraw(false);
    }

    public gd(kh8 kh8Var, Context context) {
        super(context);
        this.a = (byte) 29;
        this.b = kh8Var;
        setWillNotDraw(false);
    }

    public gd(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }
}
