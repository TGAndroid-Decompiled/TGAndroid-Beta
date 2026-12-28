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
public final class sx5 extends FrameLayout {
    public final byte a;
    public final Object b;

    public sx5(msa msaVar, Context context) {
        super(context);
        this.a = (byte) 29;
        this.b = msaVar;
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
        od2 od2Var;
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
                Matrix matrix = sVar.F1;
                RectF rectF = sVar.E1;
                Paint paint = sVar.G1;
                rx5 rx5Var = sVar.I;
                Bitmap bitmap = sVar.v1;
                if (bitmap != null && rx5Var != null) {
                    float min = Math.min(1.0f, ((float) (AnimationUtils.currentAnimationTimeMillis() - sVar.w1)) / 170.0f);
                    if (min >= 1.0f) {
                        sVar.v1 = null;
                        paint.setShader(null);
                        bitmap.recycle();
                        return;
                    }
                    float f5 = min * min;
                    float f6 = 1.0f - (0.4f * f5);
                    float width = rx5Var.getWidth();
                    float height = rx5Var.getHeight();
                    float left = (sVar.x1 * width) + rx5Var.getLeft();
                    float top = (sVar.y1 * height) + rx5Var.getTop();
                    float f7 = sVar.z1 * width * f6;
                    rectF.set(left - f7, top - f7, left + f7, f7 + top);
                    paint.setAlpha((int) ((1.0f - f5) * 255.0f));
                    matrix.setRectToRect(sVar.D1, rectF, Matrix.ScaleToFit.FILL);
                    paint.getShader().setLocalMatrix(matrix);
                    canvas3.drawCircle(((sVar.A1 - sVar.x1) * width * f6) + left, ((sVar.B1 - sVar.y1) * height * f6) + top, h50.y(sVar.C1, width, f6, 0.5f), paint);
                    sVar.H.postInvalidateOnAnimation();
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
                dq6 dq6Var = (dq6) obj;
                int i4 = aje.U6;
                int themedColor = dq6Var.getThemedColor(i4);
                int i5 = aje.X5;
                int themedColor2 = dq6Var.getThemedColor(i5);
                fff fffVar = dq6Var.c;
                if (fffVar != null) {
                    f = fffVar.p(dq6Var.w ? 1 : 0);
                } else {
                    f = 1.0f;
                }
                int f8 = ro2.f(f, themedColor, themedColor2);
                int i6 = dq6Var.T;
                if (i6 != 0) {
                    canvas3.drawRect(0.0f, 0.0f, i6, getHeight(), aje.k0(f8));
                }
                if (dq6Var.U != 0) {
                    canvas.drawRect(getWidth() - dq6Var.U, 0.0f, getWidth(), getHeight(), aje.k0(f8));
                }
                super.dispatchDraw(canvas);
                dq6Var.l0();
                z65 z65Var = dq6Var.Z;
                int themedColor3 = dq6Var.getThemedColor(i4);
                int themedColor4 = dq6Var.getThemedColor(i5);
                fff fffVar2 = dq6Var.c;
                if (fffVar2 != null) {
                    f4 = fffVar2.p(dq6Var.w ? 1 : 0);
                }
                z65Var.a(ro2.f(f4, themedColor3, themedColor4));
                aq6 aq6Var = dq6Var.O;
                if (aq6Var != null) {
                    aq6Var.invalidate();
                    return;
                }
                return;
            case 21:
                q2a q2aVar = (q2a) obj;
                if (q2aVar.r > 0.0f && q2aVar.e != null) {
                    q2aVar.f.reset();
                    float width2 = getWidth() / q2aVar.c.getWidth();
                    q2aVar.f.postScale(width2, width2);
                    q2aVar.d.setLocalMatrix(q2aVar.f);
                    q2aVar.e.setAlpha((int) (q2aVar.r * 255.0f));
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), q2aVar.e);
                } else {
                    canvas2 = canvas;
                }
                super.dispatchDraw(canvas);
                Drawable drawable = q2aVar.I;
                if (drawable != null) {
                    drawable.setAlpha((int) (q2aVar.r * 255.0f));
                    canvas2.save();
                    float f9 = q2aVar.L;
                    float f10 = q2aVar.K;
                    float f11 = q2aVar.r;
                    canvas2.translate((f10 * f11) + f9, (0.0f * f11) + q2aVar.M);
                    float V1 = nm.V1(nm.V1(Math.min(q2aVar.N, q2aVar.O), Math.max(q2aVar.N, q2aVar.O), 0.75f), 1.0f, q2aVar.r);
                    canvas2.scale(V1, V1, ((q2aVar.I.getBounds().width() / 2.0f) * q2aVar.N) + (-q2aVar.L) + q2aVar.I.getBounds().left, ((q2aVar.I.getBounds().height() / 2.0f) * q2aVar.O) + (-q2aVar.M) + q2aVar.I.getBounds().top);
                    in0 in0Var = q2aVar.J;
                    if (in0Var != null) {
                        in0Var.setAlpha((int) (q2aVar.r * 255.0f));
                        q2aVar.J.draw(canvas2);
                    }
                    q2aVar.I.draw(canvas2);
                    canvas2.restore();
                    return;
                }
                return;
            case 23:
                n6a n6aVar = (n6a) obj;
                if (n6aVar.s > 0.0f && n6aVar.n != null) {
                    n6aVar.r.reset();
                    float width3 = getWidth() / n6aVar.f.getWidth();
                    n6aVar.r.postScale(width3, width3);
                    n6aVar.h.setLocalMatrix(n6aVar.r);
                    n6aVar.n.setAlpha((int) (n6aVar.s * 255.0f));
                    canvas3.drawRect(0.0f, 0.0f, getWidth(), getHeight(), n6aVar.n);
                }
                if (n6aVar.b0 && (od2Var = n6aVar.S) != null) {
                    od2Var.setVisibility(4);
                    n6aVar.b0 = false;
                }
                super.dispatchDraw(canvas);
                return;
            case 24:
                l8a l8aVar = (l8a) obj;
                ImageReceiver imageReceiver2 = l8aVar.b;
                Rect rect = l8aVar.e;
                v9a v9aVar = l8aVar.T;
                f9a f9aVar = l8aVar.a;
                if (l8aVar.n != null && l8aVar.r != null) {
                    canvas3.save();
                    canvas3.scale(12.0f, 12.0f);
                    l8aVar.r.setAlpha((int) (l8aVar.M * 255.0f));
                    canvas3.drawBitmap(l8aVar.n, 0.0f, 0.0f, l8aVar.r);
                    canvas3.restore();
                }
                super.dispatchDraw(canvas);
                if (f9aVar != null) {
                    Drawable drawable2 = f9aVar.H;
                    if (drawable2 != null) {
                        if (l8aVar.y) {
                            f3 = 2.0f;
                            f2 = 255.0f;
                            drawable2.setColorFilter(new PorterDuffColorFilter(ro2.f(l8aVar.M, v9aVar.r1, v9aVar.j1), PorterDuff.Mode.MULTIPLY));
                        } else {
                            f2 = 255.0f;
                            f3 = 2.0f;
                            drawable2.setColorFilter(v9aVar.o1);
                        }
                        drawable2.setAlpha((int) ((1.0f - l8aVar.M) * f2));
                        RectF rectF2 = nm.P;
                        rectF2.set(rect);
                        float f12 = f9aVar.P;
                        if (f12 == 0.0f && f9aVar.U <= 0.0f) {
                            max = 1.0f;
                        } else {
                            max = (((1.0f - Math.max(f9aVar.U * 0.8f, f12)) * 0.2f) + 0.8f) * 1.0f;
                        }
                        Rect rect2 = nm.Q;
                        rect2.set((int) (rectF2.centerX() - ((rectF2.width() / f3) * max)), (int) (rectF2.centerY() - ((rectF2.height() / f3) * max)), (int) (((rectF2.width() / f3) * max) + rectF2.centerX()), (int) (((rectF2.height() / f3) * max) + rectF2.centerY()));
                        float f13 = 1.0f - ((1.0f - l8aVar.M) * (1.0f - f9aVar.Q));
                        canvas3.save();
                        if (f13 < 1.0f) {
                            canvas3.translate(rect2.left, rect2.top);
                            canvas3.scale(1.0f, f13, 0.0f, 0.0f);
                            canvas3.skew((1.0f - f13) * (1.0f - ((f9aVar.R * f3) / 8.0f)), 0.0f);
                            canvas3.translate(-rect2.left, -rect2.top);
                        }
                        canvas3.clipRect(0.0f, 0.0f, getWidth(), (l8aVar.M * nm.M(45.0f)) + l8aVar.J);
                        drawable2.setBounds(rect2);
                        drawable2.draw(canvas3);
                        canvas3.restore();
                        int i7 = f9aVar.R;
                        if (i7 == 0) {
                            rect2.offset(nm.M(f13 * 8.0f), 0);
                        } else if (i7 == 1) {
                            rect2.offset(nm.M(f13 * 4.0f), 0);
                        } else if (i7 == 6) {
                            rect2.offset(-nm.M(f13 * (-4.0f)), 0);
                        } else if (i7 == 7) {
                            rect2.offset(nm.M(f13 * (-8.0f)), 0);
                        }
                        canvas3.saveLayerAlpha(rect2.left, rect2.top, rect2.right, rect2.bottom, (int) ((1.0f - l8aVar.M) * f2), 31);
                        canvas3 = canvas3;
                        canvas3.clipRect(rect2);
                        canvas3.translate((int) (v9aVar.e0.getX() + v9aVar.s0.getX() + l8aVar.H), v9aVar.e0.getY() + ((int) v9aVar.s0.getY()) + l8aVar.I);
                        v9aVar.s0.draw(canvas3);
                        canvas3.restore();
                    } else if (f9aVar.r && (imageReceiver = f9aVar.f) != null) {
                        imageReceiver.setAlpha(1.0f - l8aVar.M);
                        f9aVar.f.h0(rect);
                        f9aVar.f.g(canvas3);
                    }
                }
                if (imageReceiver2 != null) {
                    imageReceiver2.setAlpha(l8aVar.M);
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
                    for (te4 te4Var : ((st7) this.b).c0) {
                        te4Var.a.e();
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
                for (te4 te4Var : ((st7) obj).c0) {
                    te4Var.a.e();
                }
                return super.dispatchKeyEvent(keyEvent);
            case 26:
                ky1 ky1Var = (ky1) obj;
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && ky1Var.isShowing()) {
                    ky1Var.dismiss();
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
                    ((q2a) obj).onBackPressed();
                    return true;
                }
                return super.dispatchKeyEventPreIme(keyEvent);
            case 22:
            default:
                return super.dispatchKeyEventPreIme(keyEvent);
            case 23:
                if (keyEvent != null && keyEvent.getKeyCode() == 4 && keyEvent.getAction() == 1) {
                    ((n6a) obj).dismiss();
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
                zs6 zs6Var = (zs6) obj;
                ys6 ys6Var = zs6Var.V;
                if (ys6Var != null && ys6Var.u0()) {
                    return zs6Var.V.K(motionEvent);
                }
                return super.dispatchTouchEvent(motionEvent);
            case 8:
                st7 st7Var = (st7) obj;
                for (te4 te4Var : st7Var.c0) {
                    te4Var.a.e();
                }
                st7Var.e0.d(motionEvent.getDownTime());
                return super.dispatchTouchEvent(motionEvent);
            case 29:
                msa msaVar = (msa) obj;
                if (motionEvent.getActionMasked() == 0 && (msaVar.h0 || motionEvent.getY() >= msaVar.e0)) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override
    public final boolean drawChild(android.graphics.Canvas r12, android.view.View r13, long r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sx5.drawChild(android.graphics.Canvas, android.view.View, long):boolean");
    }

    @Override
    public final void onAttachedToWindow() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 6:
                super.onAttachedToWindow();
                nm.i3(((xq6) obj).u0, 500L);
                return;
            case 24:
                super.onAttachedToWindow();
                ImageReceiver imageReceiver = ((l8a) obj).b;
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
                nm.r(((xq6) obj).u0);
                return;
            case 24:
                super.onDetachedFromWindow();
                ImageReceiver imageReceiver = ((l8a) obj).b;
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
        sx5 sx5Var;
        nu6 nu6Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 2:
                y26 y26Var = (y26) obj;
                Drawable drawable = y26Var.k1;
                drawable.setBounds(0, y26Var.t1 - y26Var.u0, getMeasuredWidth(), getMeasuredHeight());
                drawable.draw(canvas);
                return;
            case 13:
                ei8 ei8Var = (ei8) obj;
                Rect rect = ei8Var.J0;
                Rect rect2 = ei8Var.I0;
                Paint paint = ei8Var.K0;
                uua uuaVar = ei8Var.A0;
                Bitmap bitmap = ei8Var.F0;
                if (ei8Var.E0 != null) {
                    canvas.save();
                    float e = ei8Var.z0.e(ei8Var.y0);
                    canvas.scale(1.0f - (e * 2.0f), 1.0f, uuaVar.a / 2.0f, 0.0f);
                    canvas.skew(0.0f, rh4.h(1.0f, e, 4.0f * e, 0.25f));
                    float e2 = ei8Var.D0.e(ei8Var.C0);
                    if (!ei8Var.C0) {
                        canvas.save();
                        paint.setAlpha((int) ((1.0f - e2) * 255.0f));
                        if (bitmap != null) {
                            canvas.translate(sx5Var.getWidth() / 2.0f, sx5Var.getHeight() / 2.0f);
                            canvas.rotate(ei8Var.B0);
                            float max = Math.max(uuaVar.a / bitmap.getWidth(), uuaVar.b / bitmap.getHeight());
                            canvas.scale(max, max);
                            if (ei8Var.M0 != null) {
                                canvas.rotate(-ei8Var.getOrientation());
                                int contentWidth = ei8Var.getContentWidth();
                                int contentHeight = ei8Var.getContentHeight();
                                if (((ei8Var.getOrientation() + ei8Var.M0.k) / 90) % 2 == 1) {
                                    contentWidth = ei8Var.getContentHeight();
                                    contentHeight = ei8Var.getContentWidth();
                                }
                                nu6 nu6Var2 = ei8Var.M0;
                                float f = nu6Var2.e;
                                float f2 = nu6Var2.f;
                                float f3 = contentWidth;
                                float f4 = contentHeight;
                                canvas.clipRect(((-contentWidth) * f) / 2.0f, ((-contentHeight) * f2) / 2.0f, (f * f3) / 2.0f, (f2 * f4) / 2.0f);
                                float f5 = ei8Var.M0.c;
                                canvas.scale(f5, f5);
                                nu6 nu6Var3 = ei8Var.M0;
                                canvas.translate(nu6Var3.a * f3, nu6Var3.b * f4);
                                canvas.rotate(ei8Var.M0.d + nu6Var.k);
                                if (ei8Var.M0.l) {
                                    canvas.scale(-1.0f, 1.0f);
                                }
                                canvas.rotate(ei8Var.getOrientation());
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
                rra rraVar = (rra) obj;
                Drawable drawable2 = rraVar.m1;
                drawable2.setBounds(0, rraVar.o1 - rraVar.u0, getMeasuredWidth(), getMeasuredHeight());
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
                accessibilityNodeInfo.setText(ki6.G(((eg8) obj).b.size(), "AccDescrSendPhotos", new Object[0]));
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
                accessibilityNodeInfo.setText(ki6.G(((sh8) obj).b.size(), "AccDescrSendPhotos", new Object[0]));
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
                y26 y26Var = (y26) obj;
                if (motionEvent.getAction() == 0 && y26Var.t1 != 0 && motionEvent.getY() < y26Var.t1) {
                    y26Var.dismiss();
                    return true;
                }
                return super.onInterceptTouchEvent(motionEvent);
            case 15:
                if (((PopupNotificationActivity) obj).c() || ((PopupNotificationActivity) getContext()).j(motionEvent)) {
                    return true;
                }
                return false;
            case 28:
                rra rraVar = (rra) obj;
                if (motionEvent.getAction() == 0 && rraVar.o1 != 0 && motionEvent.getY() < rraVar.o1) {
                    rraVar.dismiss();
                    return true;
                }
                return super.onInterceptTouchEvent(motionEvent);
            default:
                return super.onInterceptTouchEvent(motionEvent);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        fva[] fvaVarArr;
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
                ((y26) obj).D0();
                return;
            case 4:
                super.onLayout(z, i, i2, i3, i4);
                po6 po6Var = (po6) obj;
                for (fva fvaVar : po6Var.b) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) fvaVar.getLayoutParams();
                    int M2 = nm.M(16.0f) + getHeight();
                    if (!fvaVar.a() && po6Var.c.getVisibility() == 0) {
                        M2 += nm.M(230.0f);
                    }
                    fvaVar.layout(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, getWidth() - marginLayoutParams.rightMargin, M2);
                }
                return;
            case 5:
                super.onLayout(z, i, i2, i3, i4);
                dq6 dq6Var = (dq6) obj;
                dq6Var.t0();
                dq6Var.r0();
                dq6Var.n0();
                return;
            case 21:
                super.onLayout(z, i, i2, i3, i4);
                q2a q2aVar = (q2a) obj;
                sx5 sx5Var = q2aVar.s;
                zua zuaVar = q2aVar.w;
                Drawable drawable = q2aVar.I;
                if (drawable != null) {
                    Rect bounds = drawable.getBounds();
                    if (q2aVar.y != null) {
                        float f2 = q2aVar.L;
                        float f3 = bounds.left + f2;
                        float f4 = bounds.right + f2;
                        float f5 = q2aVar.M;
                        float f6 = bounds.top + f5;
                        float f7 = bounds.bottom + f5;
                        if (!q2aVar.P) {
                            int i7 = ((f4 - frameLayout.getMeasuredWidth()) > nm.M(8.0f) ? 1 : ((f4 - frameLayout.getMeasuredWidth()) == nm.M(8.0f) ? 0 : -1));
                            ViewGroup viewGroup = q2aVar.H;
                            if (i7 < 0) {
                                viewGroup.setPivotX(nm.M(6.0f));
                                q2aVar.y.setX(Math.min(zuaVar.getWidth() - q2aVar.y.getWidth(), f3 - nm.M(10.0f)) - zuaVar.getX());
                                z2 = false;
                                f = 16.0f;
                            } else {
                                viewGroup.setPivotX(viewGroup.getMeasuredWidth() - nm.M(6.0f));
                                f = 16.0f;
                                q2aVar.y.setX(Math.max(nm.M(8.0f), (nm.M(4.0f) + f4) - q2aVar.y.getMeasuredWidth()) - zuaVar.getX());
                                z2 = true;
                            }
                            float x = q2aVar.y.getX();
                            if (z2) {
                                M = ((x + q2aVar.y.getWidth()) - nm.M(6.0f)) - f4;
                            } else {
                                M = (x + nm.M(10.0f)) - f3;
                            }
                            q2aVar.K = M;
                        } else {
                            f = 16.0f;
                            z2 = false;
                        }
                        if (q2aVar.J != null) {
                            i5 = nm.M(21.0f);
                        } else {
                            i5 = 0;
                        }
                        float f8 = f7 + i5;
                        int i8 = ((q2aVar.y.getMeasuredHeight() + f8) > (sx5Var.getMeasuredHeight() - nm.M(f)) ? 1 : ((q2aVar.y.getMeasuredHeight() + f8) == (sx5Var.getMeasuredHeight() - nm.M(f)) ? 0 : -1));
                        ViewGroup viewGroup2 = q2aVar.H;
                        if (i8 > 0) {
                            viewGroup2.setPivotY(viewGroup2.getMeasuredHeight() - nm.M(6.0f));
                            q2aVar.y.setY(((f6 - nm.M(4.0f)) - q2aVar.y.getMeasuredHeight()) - zuaVar.getY());
                            z3 = true;
                        } else {
                            viewGroup2.setPivotY(nm.M(6.0f));
                            q2aVar.y.setY(Math.min((sx5Var.getHeight() - q2aVar.y.getMeasuredHeight()) - nm.M(f), f8) - zuaVar.getY());
                        }
                        g16 g16Var = q2aVar.x;
                        g16Var.O = true;
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = g16Var.K;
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
                u6a u6aVar = secretMediaViewer.e;
                u6aVar.layout(i6, 0, u6aVar.getMeasuredWidth() + i6, secretMediaViewer.e.getMeasuredHeight());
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
                ((n6a) obj).d();
                return;
            case 24:
                super.onLayout(z, i, i2, i3, i4);
                l8a l8aVar = (l8a) obj;
                Context context = l8aVar.getContext();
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
                    Bitmap bitmap = l8aVar.n;
                    if (bitmap == null || bitmap.getWidth() != decorView.getMeasuredWidth() || l8aVar.n.getHeight() != decorView.getMeasuredHeight()) {
                        l8aVar.f();
                        return;
                    }
                    return;
                }
                return;
            case 28:
                super.onLayout(z, i, i2, i3, i4);
                ((rra) obj).A0();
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
        fva[] fvaVarArr;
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
                kz5 kz5Var = (kz5) obj;
                if (!nm.S1() && size2 <= size) {
                    f = 78.0f;
                } else {
                    f = 144.0f;
                }
                kz5Var.x = nm.M(f);
                super.onMeasure(i, i2);
                return;
            case 2:
                int size3 = View.MeasureSpec.getSize(i2) - nm.m;
                y26 y26Var = (y26) obj;
                TextView textView = y26Var.q1;
                measureChildWithMargins(textView, i, 0, i2, 0);
                int measuredHeight2 = textView.getMeasuredHeight();
                ov ovVar = y26Var.o1;
                ((FrameLayout.LayoutParams) ovVar.getLayoutParams()).topMargin = nm.M(65.0f) + measuredHeight2;
                getMeasuredWidth();
                int v = g59.v(55.0f, g59.x(58.0f, y26Var.r1.size(), nm.M(80.0f)) + y26Var.u0, measuredHeight2);
                int i5 = size3 / 5;
                if (v < i5 * 3) {
                    i3 = size3 - v;
                } else {
                    i3 = i5 << 1;
                }
                if (ovVar.getPaddingTop() != i3) {
                    y26Var.s1 = true;
                    ovVar.setPadding(0, i3, 0, 0);
                    y26Var.s1 = false;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size3, 1073741824));
                return;
            case 4:
                super.onMeasure(i, i2);
                int measuredWidth = getMeasuredWidth();
                int measuredHeight3 = getMeasuredHeight();
                po6 po6Var = (po6) obj;
                for (fva fvaVar : po6Var.b) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) fvaVar.getLayoutParams();
                    int M = nm.M(16.0f) + (measuredHeight3 - marginLayoutParams.topMargin);
                    if (!fvaVar.a() && po6Var.c.getVisibility() == 0) {
                        M += nm.M(230.0f);
                    }
                    fvaVar.measure(View.MeasureSpec.makeMeasureSpec((measuredWidth - marginLayoutParams.rightMargin) - marginLayoutParams.leftMargin, 1073741824), View.MeasureSpec.makeMeasureSpec(M, 1073741824));
                }
                return;
            case 8:
                st7 st7Var = (st7) obj;
                int R02 = st7Var.R0();
                int i6 = 0;
                while (true) {
                    ot7[] ot7VarArr = st7Var.b;
                    if (i6 < ot7VarArr.length) {
                        ot7 ot7Var = ot7VarArr[i6];
                        if (i6 == 2) {
                            R0 = st7Var.U0();
                        } else {
                            R0 = st7Var.R0() - nm.M(9.0f);
                        }
                        int M2 = nm.M(48.0f) + R0;
                        nt7 nt7Var = ot7Var.h;
                        if (nt7Var != null && nt7Var.getPaddingTop() != M2) {
                            nt7 nt7Var2 = ot7Var.h;
                            nt7Var2.setPadding(0, M2, 0, nt7Var2.getPaddingBottom());
                        }
                        ht7 ht7Var = ot7Var.j;
                        if (ht7Var != null) {
                            ht7Var.setIndicatorTop(M2);
                        }
                        i6++;
                    } else {
                        st7Var.m2();
                        it7 it7Var = st7Var.O;
                        if (it7Var != null && it7Var.getLayoutParams().height != nm.M(8.0f) + R02) {
                            st7Var.O.getLayoutParams().height = nm.M(8.0f) + R02;
                            st7Var.O.requestLayout();
                        }
                        super.onMeasure(i, i2);
                        return;
                    }
                }
                break;
            case 9:
                uc8 uc8Var = (uc8) obj;
                FrameLayout frameLayout = uc8Var.P;
                if (frameLayout != null) {
                    ((ViewGroup.MarginLayoutParams) frameLayout.getLayoutParams()).height = a.getCurrentActionBarHeight();
                    ((ViewGroup.MarginLayoutParams) uc8Var.P.getLayoutParams()).topMargin = nm.m;
                }
                super.onMeasure(i, i2);
                return;
            case 16:
                lt8 lt8Var = (lt8) obj;
                if (lt8Var.L0) {
                    lt8Var.s1 = View.MeasureSpec.getSize(i);
                } else {
                    lt8Var.s1 = (int) (Math.min(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2)) * 0.8f);
                }
                super.onMeasure(i, i2);
                return;
            case 17:
                super.onMeasure(i, i2);
                xt8 xt8Var = (xt8) ((vc) obj).d;
                yc4 yc4Var = xt8Var.l2;
                if (yc4Var != null) {
                    top = yc4Var.getTop();
                    measuredHeight = xt8Var.l2.getMeasuredHeight();
                } else {
                    View view = xt8Var.v2;
                    if (view != null) {
                        top = view.getTop();
                        measuredHeight = xt8Var.v2.getMeasuredHeight();
                    } else {
                        f2 = 0.0f;
                        xt8Var.k2.setTranslationY(f2 - (wbVar.getMeasuredHeight() / 2.0f));
                        return;
                    }
                }
                f2 = (measuredHeight / 2.0f) + top;
                xt8Var.k2.setTranslationY(f2 - (wbVar.getMeasuredHeight() / 2.0f));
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
                rra rraVar = (rra) obj;
                sc8 sc8Var = rraVar.k1;
                int size6 = View.MeasureSpec.getSize(i2) - nm.m;
                getMeasuredWidth();
                int x = g59.x(54.0f, ek6.g(), g59.v(56.0f, nm.M(56.0f), 1));
                int i9 = size6 / 5;
                if (x < i9 * 3) {
                    i4 = nm.M(8.0f);
                } else {
                    i4 = i9 << 1;
                    if (x < size6) {
                        i4 -= size6 - x;
                    }
                }
                if (sc8Var.getPaddingTop() != i4) {
                    rraVar.p1 = true;
                    sc8Var.setPadding(0, i4, 0, nm.M(8.0f));
                    rraVar.p1 = false;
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
                q2a q2aVar = (q2a) this.b;
                vm0.d(q2aVar.h, q2aVar.s);
                ViewGroup viewGroup = q2aVar.H;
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
                if (((y26) obj).L || !super.onTouchEvent(motionEvent)) {
                    return false;
                }
                return true;
            case 15:
                if (!((PopupNotificationActivity) obj).c() && !((PopupNotificationActivity) getContext()).j(motionEvent)) {
                    return false;
                }
                return true;
            case 18:
                ((hhf) obj).a0.onTouchEvent(motionEvent);
                return super.onTouchEvent(motionEvent);
            case 25:
                dga dgaVar = (dga) obj;
                View contentView = dgaVar.getContentView();
                contentView.getLocationInWindow(r5);
                int[] iArr = {iArr[0] + dgaVar.F, iArr[1] + dgaVar.G};
                int[] iArr2 = new int[2];
                getLocationInWindow(iArr2);
                if ((motionEvent.getAction() != 0 || motionEvent.getX() > iArr[0]) && motionEvent.getX() < contentView.getWidth() + iArr[0] && motionEvent.getY() > iArr[1] && motionEvent.getY() < contentView.getHeight() + iArr[1]) {
                    motionEvent.offsetLocation(iArr2[0] - iArr[0], (nm.m + iArr2[1]) - iArr[1]);
                    return contentView.dispatchTouchEvent(motionEvent);
                } else if (dgaVar.B || dgaVar.E) {
                    return true;
                } else {
                    dgaVar.E = true;
                    dgaVar.l(new xxa[0]);
                    return true;
                }
            case 28:
                if (((rra) obj).L || !super.onTouchEvent(motionEvent)) {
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
                if (!((y26) obj).s1) {
                    super.requestLayout();
                    return;
                }
                return;
            case 20:
                kf9 kf9Var = (kf9) obj;
                super.requestLayout();
                try {
                    measure(View.MeasureSpec.makeMeasureSpec(kf9Var.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(kf9Var.getMeasuredHeight(), 1073741824));
                    layout(0, 0, kf9Var.f1.getMeasuredWidth(), kf9Var.f1.getMeasuredHeight());
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 28:
                if (!((rra) obj).p1) {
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
                ((zja) obj).x0();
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
                Drawable[] drawableArr = PhotoViewer.i9;
                ((PhotoViewer) this.b).I0();
                return;
            default:
                super.setTranslationY(f);
                return;
        }
    }

    public sx5(ei8 ei8Var, Context context) {
        super(context);
        this.a = (byte) 13;
        this.b = ei8Var;
        setWillNotDraw(false);
    }

    public sx5(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }

    private final void a(Configuration configuration) {
    }
}
