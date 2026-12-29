package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.messenger.ImageReceiver;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.Components.s;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PopupNotificationActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.SecretMediaViewer;
public final class tx5 extends FrameLayout {
    public final byte a;
    public final Object b;

    public tx5(fua fuaVar, Context context) {
        super(context);
        this.a = (byte) 29;
        this.b = fuaVar;
        setClipChildren(false);
        setClipToPadding(false);
    }

    @Override
    public final WindowInsets dispatchApplyWindowInsets(WindowInsets windowInsets) {
        switch (this.a) {
            case 3:
                Typeface typeface = nm.a;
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
        int[] iArr;
        float f;
        Canvas canvas2;
        pd2 pd2Var;
        ImageReceiver imageReceiver;
        float f2;
        float f3;
        float max;
        Canvas canvas3 = canvas;
        byte b = this.a;
        float f4 = 1.0f;
        Object obj = this.b;
        switch (b) {
            case 0:
                super.dispatchDraw(canvas);
                s sVar = (s) obj;
                Matrix matrix = sVar.G1;
                RectF rectF = sVar.F1;
                Paint paint = sVar.H1;
                sx5 sx5Var = sVar.J;
                Bitmap bitmap = sVar.w1;
                if (bitmap != null && sx5Var != null) {
                    float min = Math.min(1.0f, ((float) (AnimationUtils.currentAnimationTimeMillis() - sVar.x1)) / 170.0f);
                    if (min >= 1.0f) {
                        sVar.w1 = null;
                        paint.setShader(null);
                        bitmap.recycle();
                        return;
                    }
                    float f5 = min * min;
                    float f6 = 1.0f - (0.4f * f5);
                    float width = sx5Var.getWidth();
                    float height = sx5Var.getHeight();
                    float left = (sVar.y1 * width) + sx5Var.getLeft();
                    float top = (sVar.z1 * height) + sx5Var.getTop();
                    float f7 = sVar.A1 * width * f6;
                    rectF.set(left - f7, top - f7, left + f7, f7 + top);
                    paint.setAlpha((int) ((1.0f - f5) * 255.0f));
                    matrix.setRectToRect(sVar.E1, rectF, Matrix.ScaleToFit.FILL);
                    paint.getShader().setLocalMatrix(matrix);
                    canvas3.drawCircle(((sVar.B1 - sVar.y1) * width * f6) + left, ((sVar.C1 - sVar.z1) * height * f6) + top, h50.y(sVar.D1, width, f6, 0.5f), paint);
                    sVar.I.postInvalidateOnAnimation();
                    return;
                }
                return;
            case 3:
                super.dispatchDraw(canvas);
                LaunchActivity launchActivity = (LaunchActivity) obj;
                String str = LaunchActivity.I1;
                View view = launchActivity.I0;
                if (view != null && view.getBackground() != null) {
                    int[] iArr2 = launchActivity.E1;
                    if (iArr2 == null) {
                        iArr2 = new int[2];
                        launchActivity.E1 = iArr2;
                    }
                    launchActivity.I0.getLocationInWindow(iArr2);
                    int[] iArr3 = launchActivity.E1;
                    int i = iArr3[0];
                    int i2 = iArr3[1];
                    getLocationInWindow(iArr3);
                    int i3 = i2 - launchActivity.E1[1];
                    canvas3.save();
                    canvas3.translate(i - iArr[0], i3);
                    launchActivity.I0.getBackground().draw(canvas3);
                    canvas3.restore();
                    return;
                }
                return;
            case 5:
                yq6 yq6Var = (yq6) obj;
                int i4 = yle.U6;
                int themedColor = yq6Var.getThemedColor(i4);
                int i5 = yle.X5;
                int themedColor2 = yq6Var.getThemedColor(i5);
                cjf cjfVar = yq6Var.c;
                if (cjfVar != null) {
                    f = cjfVar.p(yq6Var.w ? 1 : 0);
                } else {
                    f = 1.0f;
                }
                int f8 = so2.f(f, themedColor, themedColor2);
                int i6 = yq6Var.T;
                if (i6 != 0) {
                    canvas3.drawRect(0.0f, 0.0f, i6, getHeight(), yle.k0(f8));
                }
                if (yq6Var.U != 0) {
                    canvas.drawRect(getWidth() - yq6Var.U, 0.0f, getWidth(), getHeight(), yle.k0(f8));
                }
                super.dispatchDraw(canvas);
                yq6Var.l0();
                a75 a75Var = yq6Var.Z;
                int themedColor3 = yq6Var.getThemedColor(i4);
                int themedColor4 = yq6Var.getThemedColor(i5);
                cjf cjfVar2 = yq6Var.c;
                if (cjfVar2 != null) {
                    f4 = cjfVar2.p(yq6Var.w ? 1 : 0);
                }
                a75Var.a(so2.f(f4, themedColor3, themedColor4));
                vq6 vq6Var = yq6Var.O;
                if (vq6Var != null) {
                    vq6Var.invalidate();
                    return;
                }
                return;
            case 21:
                l4a l4aVar = (l4a) obj;
                if (l4aVar.r > 0.0f && l4aVar.e != null) {
                    l4aVar.f.reset();
                    float width2 = getWidth() / l4aVar.c.getWidth();
                    l4aVar.f.postScale(width2, width2);
                    l4aVar.d.setLocalMatrix(l4aVar.f);
                    l4aVar.e.setAlpha((int) (l4aVar.r * 255.0f));
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), l4aVar.e);
                } else {
                    canvas2 = canvas;
                }
                super.dispatchDraw(canvas);
                Drawable drawable = l4aVar.I;
                if (drawable != null) {
                    drawable.setAlpha((int) (l4aVar.r * 255.0f));
                    canvas2.save();
                    float f9 = l4aVar.L;
                    float f10 = l4aVar.K;
                    float f11 = l4aVar.r;
                    canvas2.translate((f10 * f11) + f9, (0.0f * f11) + l4aVar.M);
                    float V1 = nm.V1(nm.V1(Math.min(l4aVar.N, l4aVar.O), Math.max(l4aVar.N, l4aVar.O), 0.75f), 1.0f, l4aVar.r);
                    canvas2.scale(V1, V1, ((l4aVar.I.getBounds().width() / 2.0f) * l4aVar.N) + (-l4aVar.L) + l4aVar.I.getBounds().left, ((l4aVar.I.getBounds().height() / 2.0f) * l4aVar.O) + (-l4aVar.M) + l4aVar.I.getBounds().top);
                    in0 in0Var = l4aVar.J;
                    if (in0Var != null) {
                        in0Var.setAlpha((int) (l4aVar.r * 255.0f));
                        l4aVar.J.draw(canvas2);
                    }
                    l4aVar.I.draw(canvas2);
                    canvas2.restore();
                    return;
                }
                return;
            case 23:
                i8a i8aVar = (i8a) obj;
                if (i8aVar.s > 0.0f && i8aVar.n != null) {
                    i8aVar.r.reset();
                    float width3 = getWidth() / i8aVar.f.getWidth();
                    i8aVar.r.postScale(width3, width3);
                    i8aVar.h.setLocalMatrix(i8aVar.r);
                    i8aVar.n.setAlpha((int) (i8aVar.s * 255.0f));
                    canvas3.drawRect(0.0f, 0.0f, getWidth(), getHeight(), i8aVar.n);
                }
                if (i8aVar.b0 && (pd2Var = i8aVar.S) != null) {
                    pd2Var.setVisibility(4);
                    i8aVar.b0 = false;
                }
                super.dispatchDraw(canvas);
                return;
            case 24:
                gaa gaaVar = (gaa) obj;
                ImageReceiver imageReceiver2 = gaaVar.b;
                Rect rect = gaaVar.e;
                qba qbaVar = gaaVar.T;
                aba abaVar = gaaVar.a;
                if (gaaVar.n != null && gaaVar.r != null) {
                    canvas3.save();
                    canvas3.scale(12.0f, 12.0f);
                    gaaVar.r.setAlpha((int) (gaaVar.M * 255.0f));
                    canvas3.drawBitmap(gaaVar.n, 0.0f, 0.0f, gaaVar.r);
                    canvas3.restore();
                }
                super.dispatchDraw(canvas);
                if (abaVar != null) {
                    Drawable drawable2 = abaVar.H;
                    if (drawable2 != null) {
                        if (gaaVar.y) {
                            f3 = 2.0f;
                            f2 = 255.0f;
                            drawable2.setColorFilter(new PorterDuffColorFilter(so2.f(gaaVar.M, qbaVar.r1, qbaVar.j1), PorterDuff.Mode.MULTIPLY));
                        } else {
                            f2 = 255.0f;
                            f3 = 2.0f;
                            drawable2.setColorFilter(qbaVar.o1);
                        }
                        drawable2.setAlpha((int) ((1.0f - gaaVar.M) * f2));
                        RectF rectF2 = nm.P;
                        rectF2.set(rect);
                        float f12 = abaVar.P;
                        if (f12 == 0.0f && abaVar.U <= 0.0f) {
                            max = 1.0f;
                        } else {
                            max = (((1.0f - Math.max(abaVar.U * 0.8f, f12)) * 0.2f) + 0.8f) * 1.0f;
                        }
                        Rect rect2 = nm.Q;
                        rect2.set((int) (rectF2.centerX() - ((rectF2.width() / f3) * max)), (int) (rectF2.centerY() - ((rectF2.height() / f3) * max)), (int) (((rectF2.width() / f3) * max) + rectF2.centerX()), (int) (((rectF2.height() / f3) * max) + rectF2.centerY()));
                        float f13 = 1.0f - ((1.0f - gaaVar.M) * (1.0f - abaVar.Q));
                        canvas3.save();
                        if (f13 < 1.0f) {
                            canvas3.translate(rect2.left, rect2.top);
                            canvas3.scale(1.0f, f13, 0.0f, 0.0f);
                            canvas3.skew((1.0f - f13) * (1.0f - ((abaVar.R * f3) / 8.0f)), 0.0f);
                            canvas3.translate(-rect2.left, -rect2.top);
                        }
                        canvas3.clipRect(0.0f, 0.0f, getWidth(), (gaaVar.M * nm.M(45.0f)) + gaaVar.J);
                        drawable2.setBounds(rect2);
                        drawable2.draw(canvas3);
                        canvas3.restore();
                        int i7 = abaVar.R;
                        if (i7 == 0) {
                            rect2.offset(nm.M(f13 * 8.0f), 0);
                        } else if (i7 == 1) {
                            rect2.offset(nm.M(f13 * 4.0f), 0);
                        } else if (i7 == 6) {
                            rect2.offset(-nm.M(f13 * (-4.0f)), 0);
                        } else if (i7 == 7) {
                            rect2.offset(nm.M(f13 * (-8.0f)), 0);
                        }
                        canvas3.saveLayerAlpha(rect2.left, rect2.top, rect2.right, rect2.bottom, (int) ((1.0f - gaaVar.M) * f2), 31);
                        canvas3 = canvas3;
                        canvas3.clipRect(rect2);
                        canvas3.translate((int) (qbaVar.e0.getX() + qbaVar.s0.getX() + gaaVar.H), qbaVar.e0.getY() + ((int) qbaVar.s0.getY()) + gaaVar.I);
                        qbaVar.s0.draw(canvas3);
                        canvas3.restore();
                    } else if (abaVar.r && (imageReceiver = abaVar.f) != null) {
                        imageReceiver.setAlpha(1.0f - gaaVar.M);
                        abaVar.f.h0(rect);
                        abaVar.f.g(canvas3);
                    }
                }
                if (imageReceiver2 != null) {
                    imageReceiver2.setAlpha(gaaVar.M);
                    imageReceiver2.h0(rect);
                    imageReceiver2.g(canvas3);
                    return;
                }
                return;
            default:
                super.dispatchDraw(canvas);
                return;
        }
    }

    @Override
    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 8:
                if (motionEvent.getActionMasked() == 8) {
                    for (ue4 ue4Var : ((xu7) this.b).c0) {
                        ue4Var.a.e();
                    }
                }
                return super.dispatchGenericMotionEvent(motionEvent);
            default:
                return super.dispatchGenericMotionEvent(motionEvent);
        }
    }

    @Override
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 8:
                for (ue4 ue4Var : ((xu7) obj).c0) {
                    ue4Var.a.e();
                }
                return super.dispatchKeyEvent(keyEvent);
            case 26:
                ly1 ly1Var = (ly1) obj;
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && ly1Var.isShowing()) {
                    ly1Var.dismiss();
                }
                return super.dispatchKeyEvent(keyEvent);
            default:
                return super.dispatchKeyEvent(keyEvent);
        }
    }

    @Override
    public final boolean dispatchKeyEventPreIme(KeyEvent keyEvent) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 21:
                if (keyEvent != null && keyEvent.getKeyCode() == 4 && keyEvent.getAction() == 1) {
                    ((l4a) obj).onBackPressed();
                    return true;
                }
                return super.dispatchKeyEventPreIme(keyEvent);
            case 22:
            default:
                return super.dispatchKeyEventPreIme(keyEvent);
            case 23:
                if (keyEvent != null && keyEvent.getKeyCode() == 4 && keyEvent.getAction() == 1) {
                    ((i8a) obj).dismiss();
                    return true;
                }
                return super.dispatchKeyEventPreIme(keyEvent);
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 7:
                gu6 gu6Var = (gu6) obj;
                fu6 fu6Var = gu6Var.V;
                if (fu6Var != null && fu6Var.u0()) {
                    return gu6Var.V.K(motionEvent);
                }
                return super.dispatchTouchEvent(motionEvent);
            case 8:
                xu7 xu7Var = (xu7) obj;
                for (ue4 ue4Var : xu7Var.c0) {
                    ue4Var.a.e();
                }
                xu7Var.e0.d(motionEvent.getDownTime());
                return super.dispatchTouchEvent(motionEvent);
            case 29:
                fua fuaVar = (fua) obj;
                if (motionEvent.getActionMasked() == 0 && (fuaVar.h0 || motionEvent.getY() >= fuaVar.e0)) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override
    public final boolean drawChild(android.graphics.Canvas r12, android.view.View r13, long r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tx5.drawChild(android.graphics.Canvas, android.view.View, long):boolean");
    }

    @Override
    public final void onAttachedToWindow() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 6:
                super.onAttachedToWindow();
                nm.i3(((sr6) obj).u0, 500L);
                return;
            case 24:
                super.onAttachedToWindow();
                ImageReceiver imageReceiver = ((gaa) obj).b;
                if (imageReceiver != null) {
                    imageReceiver.H();
                    return;
                }
                return;
            default:
                super.onAttachedToWindow();
                return;
        }
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        switch (this.a) {
            case 24:
                return;
            default:
                super.onConfigurationChanged(configuration);
                return;
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 6:
                super.onDetachedFromWindow();
                nm.r(((sr6) obj).u0);
                return;
            case 24:
                super.onDetachedFromWindow();
                ImageReceiver imageReceiver = ((gaa) obj).b;
                if (imageReceiver != null) {
                    imageReceiver.J();
                    return;
                }
                return;
            default:
                super.onDetachedFromWindow();
                return;
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        tx5 tx5Var;
        tv6 tv6Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 2:
                z26 z26Var = (z26) obj;
                Drawable drawable = z26Var.k1;
                drawable.setBounds(0, z26Var.t1 - z26Var.u0, getMeasuredWidth(), getMeasuredHeight());
                drawable.draw(canvas);
                return;
            case 13:
                wj8 wj8Var = (wj8) obj;
                Rect rect = wj8Var.J0;
                Rect rect2 = wj8Var.I0;
                Paint paint = wj8Var.K0;
                owa owaVar = wj8Var.A0;
                Bitmap bitmap = wj8Var.F0;
                if (wj8Var.E0 != null) {
                    canvas.save();
                    float e = wj8Var.z0.e(wj8Var.y0);
                    canvas.scale(1.0f - (e * 2.0f), 1.0f, owaVar.a / 2.0f, 0.0f);
                    canvas.skew(0.0f, sh4.h(1.0f, e, 4.0f * e, 0.25f));
                    float e2 = wj8Var.D0.e(wj8Var.C0);
                    if (!wj8Var.C0) {
                        canvas.save();
                        paint.setAlpha((int) ((1.0f - e2) * 255.0f));
                        if (bitmap != null) {
                            canvas.translate(tx5Var.getWidth() / 2.0f, tx5Var.getHeight() / 2.0f);
                            canvas.rotate(wj8Var.B0);
                            float max = Math.max(owaVar.a / bitmap.getWidth(), owaVar.b / bitmap.getHeight());
                            canvas.scale(max, max);
                            if (wj8Var.M0 != null) {
                                canvas.rotate(-wj8Var.getOrientation());
                                int contentWidth = wj8Var.getContentWidth();
                                int contentHeight = wj8Var.getContentHeight();
                                if (((wj8Var.getOrientation() + wj8Var.M0.k) / 90) % 2 == 1) {
                                    contentWidth = wj8Var.getContentHeight();
                                    contentHeight = wj8Var.getContentWidth();
                                }
                                tv6 tv6Var2 = wj8Var.M0;
                                float f = tv6Var2.e;
                                float f2 = tv6Var2.f;
                                float f3 = contentWidth;
                                float f4 = contentHeight;
                                canvas.clipRect(((-contentWidth) * f) / 2.0f, ((-contentHeight) * f2) / 2.0f, (f * f3) / 2.0f, (f2 * f4) / 2.0f);
                                float f5 = wj8Var.M0.c;
                                canvas.scale(f5, f5);
                                tv6 tv6Var3 = wj8Var.M0;
                                canvas.translate(tv6Var3.a * f3, tv6Var3.b * f4);
                                canvas.rotate(wj8Var.M0.d + tv6Var.k);
                                if (wj8Var.M0.l) {
                                    canvas.scale(-1.0f, 1.0f);
                                }
                                canvas.rotate(wj8Var.getOrientation());
                            }
                            canvas.translate((-bitmap.getWidth()) / 2.0f, (-bitmap.getHeight()) / 2.0f);
                            rect2.set(0, 0, bitmap.getWidth(), bitmap.getHeight());
                            rect.set(0, 0, bitmap.getWidth(), bitmap.getHeight());
                            canvas.drawBitmap(bitmap, rect2, rect, paint);
                        }
                        canvas.restore();
                    }
                    canvas.restore();
                    return;
                }
                return;
            case 28:
                kta ktaVar = (kta) obj;
                Drawable drawable2 = ktaVar.m1;
                drawable2.setBounds(0, ktaVar.o1 - ktaVar.u0, getMeasuredWidth(), getMeasuredHeight());
                drawable2.draw(canvas);
                return;
            default:
                super.onDraw(canvas);
                return;
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 10:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                accessibilityNodeInfo.setText(fj6.G(((wh8) obj).b.size(), "AccDescrSendPhotos", new Object[0]));
                accessibilityNodeInfo.setClassName(Button.class.getName());
                accessibilityNodeInfo.setLongClickable(true);
                accessibilityNodeInfo.setClickable(true);
                return;
            case 11:
            default:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                return;
            case 12:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                accessibilityNodeInfo.setText(fj6.G(((kj8) obj).b.size(), "AccDescrSendPhotos", new Object[0]));
                accessibilityNodeInfo.setClassName(Button.class.getName());
                accessibilityNodeInfo.setLongClickable(true);
                accessibilityNodeInfo.setClickable(true);
                return;
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 2:
                z26 z26Var = (z26) obj;
                if (motionEvent.getAction() == 0 && z26Var.t1 != 0 && motionEvent.getY() < z26Var.t1) {
                    z26Var.dismiss();
                    return true;
                }
                return super.onInterceptTouchEvent(motionEvent);
            case 15:
                if (((PopupNotificationActivity) obj).c() || ((PopupNotificationActivity) getContext()).j(motionEvent)) {
                    return true;
                }
                return false;
            case 28:
                kta ktaVar = (kta) obj;
                if (motionEvent.getAction() == 0 && ktaVar.o1 != 0 && motionEvent.getY() < ktaVar.o1) {
                    ktaVar.dismiss();
                    return true;
                }
                return super.onInterceptTouchEvent(motionEvent);
            default:
                return super.onInterceptTouchEvent(motionEvent);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        axa[] axaVarArr;
        FrameLayout frameLayout;
        float f;
        boolean z2;
        int i5;
        float M;
        int i6;
        Activity activity;
        byte b = this.a;
        boolean z3 = false;
        Object obj = this.b;
        switch (b) {
            case 2:
                super.onLayout(z, i, i2, i3, i4);
                ((z26) obj).D0();
                return;
            case 4:
                super.onLayout(z, i, i2, i3, i4);
                kp6 kp6Var = (kp6) obj;
                for (axa axaVar : kp6Var.b) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) axaVar.getLayoutParams();
                    int M2 = nm.M(16.0f) + getHeight();
                    if (!axaVar.a() && kp6Var.c.getVisibility() == 0) {
                        M2 += nm.M(230.0f);
                    }
                    axaVar.layout(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, getWidth() - marginLayoutParams.rightMargin, M2);
                }
                return;
            case 5:
                super.onLayout(z, i, i2, i3, i4);
                yq6 yq6Var = (yq6) obj;
                yq6Var.t0();
                yq6Var.r0();
                yq6Var.n0();
                return;
            case 21:
                super.onLayout(z, i, i2, i3, i4);
                l4a l4aVar = (l4a) obj;
                tx5 tx5Var = l4aVar.s;
                uwa uwaVar = l4aVar.w;
                Drawable drawable = l4aVar.I;
                if (drawable != null) {
                    Rect bounds = drawable.getBounds();
                    if (l4aVar.y != null) {
                        float f2 = l4aVar.L;
                        float f3 = bounds.left + f2;
                        float f4 = bounds.right + f2;
                        float f5 = l4aVar.M;
                        float f6 = bounds.top + f5;
                        float f7 = bounds.bottom + f5;
                        if (!l4aVar.P) {
                            int i7 = ((f4 - frameLayout.getMeasuredWidth()) > nm.M(8.0f) ? 1 : ((f4 - frameLayout.getMeasuredWidth()) == nm.M(8.0f) ? 0 : -1));
                            ViewGroup viewGroup = l4aVar.H;
                            if (i7 < 0) {
                                viewGroup.setPivotX(nm.M(6.0f));
                                l4aVar.y.setX(Math.min(uwaVar.getWidth() - l4aVar.y.getWidth(), f3 - nm.M(10.0f)) - uwaVar.getX());
                                z2 = false;
                                f = 16.0f;
                            } else {
                                viewGroup.setPivotX(viewGroup.getMeasuredWidth() - nm.M(6.0f));
                                f = 16.0f;
                                l4aVar.y.setX(Math.max(nm.M(8.0f), (nm.M(4.0f) + f4) - l4aVar.y.getMeasuredWidth()) - uwaVar.getX());
                                z2 = true;
                            }
                            float x = l4aVar.y.getX();
                            if (z2) {
                                M = ((x + l4aVar.y.getWidth()) - nm.M(6.0f)) - f4;
                            } else {
                                M = (x + nm.M(10.0f)) - f3;
                            }
                            l4aVar.K = M;
                        } else {
                            f = 16.0f;
                            z2 = false;
                        }
                        if (l4aVar.J != null) {
                            i5 = nm.M(21.0f);
                        } else {
                            i5 = 0;
                        }
                        float f8 = f7 + i5;
                        int i8 = ((l4aVar.y.getMeasuredHeight() + f8) > (tx5Var.getMeasuredHeight() - nm.M(f)) ? 1 : ((l4aVar.y.getMeasuredHeight() + f8) == (tx5Var.getMeasuredHeight() - nm.M(f)) ? 0 : -1));
                        ViewGroup viewGroup2 = l4aVar.H;
                        if (i8 > 0) {
                            viewGroup2.setPivotY(viewGroup2.getMeasuredHeight() - nm.M(6.0f));
                            l4aVar.y.setY(((f6 - nm.M(4.0f)) - l4aVar.y.getMeasuredHeight()) - uwaVar.getY());
                            z3 = true;
                        } else {
                            viewGroup2.setPivotY(nm.M(6.0f));
                            l4aVar.y.setY(Math.min((tx5Var.getHeight() - l4aVar.y.getMeasuredHeight()) - nm.M(f), f8) - uwaVar.getY());
                        }
                        h16 h16Var = l4aVar.x;
                        h16Var.O = true;
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = h16Var.K;
                        actionBarPopupWindow$ActionBarPopupWindowLayout.c = z2;
                        actionBarPopupWindow$ActionBarPopupWindowLayout.d = z3;
                        return;
                    }
                    return;
                }
                return;
            case 22:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) obj;
                WindowInsets windowInsets = secretMediaViewer.i0;
                if (windowInsets != null) {
                    i6 = windowInsets.getSystemWindowInsetLeft();
                } else {
                    i6 = 0;
                }
                p8a p8aVar = secretMediaViewer.e;
                p8aVar.layout(i6, 0, p8aVar.getMeasuredWidth() + i6, secretMediaViewer.e.getMeasuredHeight());
                if (z) {
                    if (secretMediaViewer.M0 == null) {
                        secretMediaViewer.A0 = 1.0f;
                        secretMediaViewer.y0 = 0.0f;
                        secretMediaViewer.z0 = 0.0f;
                    }
                    secretMediaViewer.o(secretMediaViewer.A0);
                    return;
                }
                return;
            case 23:
                super.onLayout(z, i, i2, i3, i4);
                ((i8a) obj).d();
                return;
            case 24:
                super.onLayout(z, i, i2, i3, i4);
                gaa gaaVar = (gaa) obj;
                Context context = gaaVar.getContext();
                while (true) {
                    if (context instanceof ContextWrapper) {
                        if (context instanceof Activity) {
                            activity = (Activity) context;
                        } else {
                            context = ((ContextWrapper) context).getBaseContext();
                        }
                    } else {
                        activity = null;
                    }
                }
                if (activity != null) {
                    View decorView = activity.getWindow().getDecorView();
                    Bitmap bitmap = gaaVar.n;
                    if (bitmap == null || bitmap.getWidth() != decorView.getMeasuredWidth() || gaaVar.n.getHeight() != decorView.getMeasuredHeight()) {
                        gaaVar.f();
                        return;
                    }
                    return;
                }
                return;
            case 28:
                super.onLayout(z, i, i2, i3, i4);
                ((kta) obj).A0();
                return;
            default:
                super.onLayout(z, i, i2, i3, i4);
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float f;
        int i3;
        axa[] axaVarArr;
        int R0;
        float f2;
        float top;
        int measuredHeight;
        wb wbVar;
        int i4;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                int size = View.MeasureSpec.getSize(i);
                int size2 = View.MeasureSpec.getSize(i2);
                mz5 mz5Var = (mz5) obj;
                if (!nm.S1() && size2 <= size) {
                    f = 78.0f;
                } else {
                    f = 144.0f;
                }
                mz5Var.x = nm.M(f);
                super.onMeasure(i, i2);
                return;
            case 2:
                int size3 = View.MeasureSpec.getSize(i2) - nm.m;
                z26 z26Var = (z26) obj;
                TextView textView = z26Var.q1;
                measureChildWithMargins(textView, i, 0, i2, 0);
                int measuredHeight2 = textView.getMeasuredHeight();
                ov ovVar = z26Var.o1;
                ((FrameLayout.LayoutParams) ovVar.getLayoutParams()).topMargin = nm.M(65.0f) + measuredHeight2;
                getMeasuredWidth();
                int v = y69.v(55.0f, y69.x(58.0f, z26Var.r1.size(), nm.M(80.0f)) + z26Var.u0, measuredHeight2);
                int i5 = size3 / 5;
                if (v < i5 * 3) {
                    i3 = size3 - v;
                } else {
                    i3 = i5 << 1;
                }
                if (ovVar.getPaddingTop() != i3) {
                    z26Var.s1 = true;
                    ovVar.setPadding(0, i3, 0, 0);
                    z26Var.s1 = false;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size3, 1073741824));
                return;
            case 4:
                super.onMeasure(i, i2);
                int measuredWidth = getMeasuredWidth();
                int measuredHeight3 = getMeasuredHeight();
                kp6 kp6Var = (kp6) obj;
                for (axa axaVar : kp6Var.b) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) axaVar.getLayoutParams();
                    int M = nm.M(16.0f) + (measuredHeight3 - marginLayoutParams.topMargin);
                    if (!axaVar.a() && kp6Var.c.getVisibility() == 0) {
                        M += nm.M(230.0f);
                    }
                    axaVar.measure(View.MeasureSpec.makeMeasureSpec((measuredWidth - marginLayoutParams.rightMargin) - marginLayoutParams.leftMargin, 1073741824), View.MeasureSpec.makeMeasureSpec(M, 1073741824));
                }
                return;
            case 8:
                xu7 xu7Var = (xu7) obj;
                int R02 = xu7Var.R0();
                int i6 = 0;
                while (true) {
                    tu7[] tu7VarArr = xu7Var.b;
                    if (i6 < tu7VarArr.length) {
                        tu7 tu7Var = tu7VarArr[i6];
                        if (i6 == 2) {
                            R0 = xu7Var.U0();
                        } else {
                            R0 = xu7Var.R0() - nm.M(9.0f);
                        }
                        int M2 = nm.M(48.0f) + R0;
                        su7 su7Var = tu7Var.h;
                        if (su7Var != null && su7Var.getPaddingTop() != M2) {
                            su7 su7Var2 = tu7Var.h;
                            su7Var2.setPadding(0, M2, 0, su7Var2.getPaddingBottom());
                        }
                        mu7 mu7Var = tu7Var.j;
                        if (mu7Var != null) {
                            mu7Var.setIndicatorTop(M2);
                        }
                        i6++;
                    } else {
                        xu7Var.m2();
                        nu7 nu7Var = xu7Var.O;
                        if (nu7Var != null && nu7Var.getLayoutParams().height != nm.M(8.0f) + R02) {
                            xu7Var.O.getLayoutParams().height = nm.M(8.0f) + R02;
                            xu7Var.O.requestLayout();
                        }
                        super.onMeasure(i, i2);
                        return;
                    }
                }
                break;
            case 9:
                ne8 ne8Var = (ne8) obj;
                FrameLayout frameLayout = ne8Var.P;
                if (frameLayout != null) {
                    ((ViewGroup.MarginLayoutParams) frameLayout.getLayoutParams()).height = a.getCurrentActionBarHeight();
                    ((ViewGroup.MarginLayoutParams) ne8Var.P.getLayoutParams()).topMargin = nm.m;
                }
                super.onMeasure(i, i2);
                return;
            case 16:
                dv8 dv8Var = (dv8) obj;
                if (dv8Var.L0) {
                    dv8Var.s1 = View.MeasureSpec.getSize(i);
                } else {
                    dv8Var.s1 = (int) (Math.min(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2)) * 0.8f);
                }
                super.onMeasure(i, i2);
                return;
            case 17:
                super.onMeasure(i, i2);
                pv8 pv8Var = (pv8) ((vc) obj).d;
                zc4 zc4Var = pv8Var.l2;
                if (zc4Var != null) {
                    top = zc4Var.getTop();
                    measuredHeight = pv8Var.l2.getMeasuredHeight();
                } else {
                    View view = pv8Var.v2;
                    if (view != null) {
                        top = view.getTop();
                        measuredHeight = pv8Var.v2.getMeasuredHeight();
                    } else {
                        f2 = 0.0f;
                        pv8Var.k2.setTranslationY(f2 - (wbVar.getMeasuredHeight() / 2.0f));
                        return;
                    }
                }
                f2 = (measuredHeight / 2.0f) + top;
                pv8Var.k2.setTranslationY(f2 - (wbVar.getMeasuredHeight() / 2.0f));
                return;
            case 19:
                super.onMeasure(i, i2);
                RectF rectF = ProfileActivity.o7;
                ((ProfileActivity) obj).o4();
                return;
            case 22:
                int size4 = View.MeasureSpec.getSize(i);
                int size5 = View.MeasureSpec.getSize(i2);
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) obj;
                WindowInsets windowInsets = secretMediaViewer.i0;
                if (windowInsets != null) {
                    if (nm.y) {
                        int i7 = nm.q.y;
                        if (size5 > i7) {
                            size5 = i7;
                        }
                        size5 += nm.m;
                    }
                    size5 -= windowInsets.getSystemWindowInsetBottom();
                    size4 -= windowInsets.getSystemWindowInsetRight();
                } else {
                    int i8 = nm.q.y;
                    if (size5 > i8) {
                        size5 = i8;
                    }
                }
                setMeasuredDimension(size4, size5);
                WindowInsets windowInsets2 = secretMediaViewer.i0;
                if (windowInsets2 != null) {
                    size4 -= windowInsets2.getSystemWindowInsetLeft();
                }
                secretMediaViewer.e.measure(View.MeasureSpec.makeMeasureSpec(size4, 1073741824), View.MeasureSpec.makeMeasureSpec(size5, 1073741824));
                return;
            case 24:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 1073741824));
                return;
            case 28:
                kta ktaVar = (kta) obj;
                le8 le8Var = ktaVar.k1;
                int size6 = View.MeasureSpec.getSize(i2) - nm.m;
                getMeasuredWidth();
                int x = y69.x(54.0f, zk6.g(), y69.v(56.0f, nm.M(56.0f), 1));
                int i9 = size6 / 5;
                if (x < i9 * 3) {
                    i4 = nm.M(8.0f);
                } else {
                    i4 = i9 << 1;
                    if (x < size6) {
                        i4 -= size6 - x;
                    }
                }
                if (le8Var.getPaddingTop() != i4) {
                    ktaVar.p1 = true;
                    le8Var.setPadding(0, i4, 0, nm.M(8.0f));
                    ktaVar.p1 = false;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.min(x, size6), 1073741824));
                return;
            default:
                super.onMeasure(i, i2);
                return;
        }
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 21:
                super.onSizeChanged(i, i2, i3, i4);
                l4a l4aVar = (l4a) this.b;
                vm0.d(l4aVar.h, l4aVar.s);
                ViewGroup viewGroup = l4aVar.H;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                    return;
                }
                return;
            default:
                super.onSizeChanged(i, i2, i3, i4);
                return;
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 2:
                if (((z26) obj).L || !super.onTouchEvent(motionEvent)) {
                    return false;
                }
                return true;
            case 15:
                if (!((PopupNotificationActivity) obj).c() && !((PopupNotificationActivity) getContext()).j(motionEvent)) {
                    return false;
                }
                return true;
            case 18:
                ((flf) obj).a0.onTouchEvent(motionEvent);
                return super.onTouchEvent(motionEvent);
            case 25:
                wha whaVar = (wha) obj;
                View contentView = whaVar.getContentView();
                contentView.getLocationInWindow(r5);
                int[] iArr = {iArr[0] + whaVar.F, iArr[1] + whaVar.G};
                int[] iArr2 = new int[2];
                getLocationInWindow(iArr2);
                if ((motionEvent.getAction() != 0 || motionEvent.getX() > iArr[0]) && motionEvent.getX() < contentView.getWidth() + iArr[0] && motionEvent.getY() > iArr[1] && motionEvent.getY() < contentView.getHeight() + iArr[1]) {
                    motionEvent.offsetLocation(iArr2[0] - iArr[0], (nm.m + iArr2[1]) - iArr[1]);
                    return contentView.dispatchTouchEvent(motionEvent);
                } else if (whaVar.B || whaVar.E) {
                    return true;
                } else {
                    whaVar.E = true;
                    whaVar.l(new sza[0]);
                    return true;
                }
            case 28:
                if (((kta) obj).L || !super.onTouchEvent(motionEvent)) {
                    return false;
                }
                return true;
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    @Override
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        switch (this.a) {
            case 15:
                ((PopupNotificationActivity) getContext()).j(null);
                super.requestDisallowInterceptTouchEvent(z);
                return;
            default:
                super.requestDisallowInterceptTouchEvent(z);
                return;
        }
    }

    @Override
    public final void requestLayout() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 2:
                if (!((z26) obj).s1) {
                    super.requestLayout();
                    return;
                }
                return;
            case 20:
                ch9 ch9Var = (ch9) obj;
                super.requestLayout();
                try {
                    measure(View.MeasureSpec.makeMeasureSpec(ch9Var.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(ch9Var.getMeasuredHeight(), 1073741824));
                    layout(0, 0, ch9Var.f1.getMeasuredWidth(), ch9Var.f1.getMeasuredHeight());
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 28:
                if (!((kta) obj).p1) {
                    super.requestLayout();
                    return;
                }
                return;
            default:
                super.requestLayout();
                return;
        }
    }

    @Override
    public final void setScaleX(float f) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 19:
                super.setScaleX(f);
                RectF rectF = ProfileActivity.o7;
                ((ProfileActivity) obj).o4();
                return;
            case 27:
                super.setScaleX(f);
                ((ula) obj).x0();
                return;
            default:
                super.setScaleX(f);
                return;
        }
    }

    @Override
    public final void setTranslationY(float f) {
        switch (this.a) {
            case 14:
                super.setTranslationY(f);
                Drawable[] drawableArr = PhotoViewer.m9;
                ((PhotoViewer) this.b).I0();
                return;
            default:
                super.setTranslationY(f);
                return;
        }
    }

    public tx5(wj8 wj8Var, Context context) {
        super(context);
        this.a = (byte) 13;
        this.b = wj8Var;
        setWillNotDraw(false);
    }

    public tx5(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }

    private final void a(Configuration configuration) {
    }
}
