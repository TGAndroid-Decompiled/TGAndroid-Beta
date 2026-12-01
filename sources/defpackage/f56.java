package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Canvas;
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
import android.widget.Button;
import android.widget.FrameLayout;
import org.telegram.messenger.ImageReceiver;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PopupNotificationActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.SecretMediaViewer;
public final class f56 extends FrameLayout {
    public final byte a;
    public final Object b;

    public f56(tpa tpaVar, Context context) {
        super(context);
        this.a = (byte) 25;
        this.b = tpaVar;
        setClipChildren(false);
        setClipToPadding(false);
    }

    @Override
    public final WindowInsets dispatchApplyWindowInsets(WindowInsets windowInsets) {
        switch (this.a) {
            case 0:
                Typeface typeface = gl.a;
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
        yc2 yc2Var;
        kq5 kq5Var;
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
                LaunchActivity launchActivity = (LaunchActivity) obj;
                String str = LaunchActivity.C1;
                View view = launchActivity.F0;
                if (view != null && view.getBackground() != null) {
                    int[] iArr2 = launchActivity.y1;
                    if (iArr2 == null) {
                        iArr2 = new int[2];
                        launchActivity.y1 = iArr2;
                    }
                    launchActivity.F0.getLocationInWindow(iArr2);
                    int[] iArr3 = launchActivity.y1;
                    int i = iArr3[0];
                    int i2 = iArr3[1];
                    getLocationInWindow(iArr3);
                    int i3 = i2 - launchActivity.y1[1];
                    canvas3.save();
                    canvas3.translate(i - iArr[0], i3);
                    launchActivity.F0.getBackground().draw(canvas3);
                    canvas3.restore();
                    return;
                }
                return;
            case 2:
                lm6 lm6Var = (lm6) obj;
                int i4 = zsb.a7;
                int themedColor = lm6Var.getThemedColor(i4);
                int i5 = zsb.d6;
                int themedColor2 = lm6Var.getThemedColor(i5);
                gnc gncVar = lm6Var.c;
                if (gncVar != null) {
                    f = gncVar.o(lm6Var.w ? 1 : 0);
                } else {
                    f = 1.0f;
                }
                int f5 = yn2.f(f, themedColor, themedColor2);
                int i6 = lm6Var.Q;
                if (i6 != 0) {
                    canvas3.drawRect(0.0f, 0.0f, i6, getHeight(), zsb.l0(f5));
                }
                if (lm6Var.R != 0) {
                    canvas.drawRect(getWidth() - lm6Var.R, 0.0f, getWidth(), getHeight(), zsb.l0(f5));
                }
                super.dispatchDraw(canvas);
                lm6Var.c0();
                d25 d25Var = lm6Var.W;
                int themedColor3 = lm6Var.getThemedColor(i4);
                int themedColor4 = lm6Var.getThemedColor(i5);
                gnc gncVar2 = lm6Var.c;
                if (gncVar2 != null) {
                    f4 = gncVar2.o(lm6Var.w ? 1 : 0);
                }
                d25Var.a(yn2.f(f4, themedColor3, themedColor4));
                im6 im6Var = lm6Var.L;
                if (im6Var != null) {
                    im6Var.invalidate();
                    return;
                }
                return;
            case 18:
                cz9 cz9Var = (cz9) obj;
                if (cz9Var.r > 0.0f && cz9Var.e != null) {
                    cz9Var.f.reset();
                    float width = getWidth() / cz9Var.c.getWidth();
                    cz9Var.f.postScale(width, width);
                    cz9Var.d.setLocalMatrix(cz9Var.f);
                    cz9Var.e.setAlpha((int) (cz9Var.r * 255.0f));
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), cz9Var.e);
                } else {
                    canvas2 = canvas;
                }
                super.dispatchDraw(canvas);
                Drawable drawable = cz9Var.F;
                if (drawable != null) {
                    drawable.setAlpha((int) (cz9Var.r * 255.0f));
                    canvas2.save();
                    float f6 = cz9Var.I;
                    float f7 = cz9Var.H;
                    float f8 = cz9Var.r;
                    canvas2.translate((f7 * f8) + f6, (0.0f * f8) + cz9Var.J);
                    float S1 = gl.S1(gl.S1(Math.min(cz9Var.K, cz9Var.L), Math.max(cz9Var.K, cz9Var.L), 0.75f), 1.0f, cz9Var.r);
                    canvas2.scale(S1, S1, ((cz9Var.F.getBounds().width() / 2.0f) * cz9Var.K) + (-cz9Var.I) + cz9Var.F.getBounds().left, ((cz9Var.F.getBounds().height() / 2.0f) * cz9Var.L) + (-cz9Var.J) + cz9Var.F.getBounds().top);
                    ul0 ul0Var = cz9Var.G;
                    if (ul0Var != null) {
                        ul0Var.setAlpha((int) (cz9Var.r * 255.0f));
                        cz9Var.G.draw(canvas2);
                    }
                    cz9Var.F.draw(canvas2);
                    canvas2.restore();
                    return;
                }
                return;
            case 20:
                b3a b3aVar = (b3a) obj;
                if (b3aVar.s > 0.0f && b3aVar.n != null) {
                    b3aVar.r.reset();
                    float width2 = getWidth() / b3aVar.f.getWidth();
                    b3aVar.r.postScale(width2, width2);
                    b3aVar.h.setLocalMatrix(b3aVar.r);
                    b3aVar.n.setAlpha((int) (b3aVar.s * 255.0f));
                    canvas3.drawRect(0.0f, 0.0f, getWidth(), getHeight(), b3aVar.n);
                }
                if (b3aVar.X && (yc2Var = b3aVar.P) != null) {
                    yc2Var.setVisibility(4);
                    b3aVar.X = false;
                }
                super.dispatchDraw(canvas);
                return;
            case 21:
                t4a t4aVar = (t4a) obj;
                ImageReceiver imageReceiver2 = t4aVar.b;
                Rect rect = t4aVar.e;
                e6a e6aVar = t4aVar.Q;
                n5a n5aVar = t4aVar.a;
                if (t4aVar.n != null && t4aVar.r != null) {
                    canvas3.save();
                    canvas3.scale(12.0f, 12.0f);
                    t4aVar.r.setAlpha((int) (t4aVar.J * 255.0f));
                    canvas3.drawBitmap(t4aVar.n, 0.0f, 0.0f, t4aVar.r);
                    canvas3.restore();
                }
                super.dispatchDraw(canvas);
                if (n5aVar != null) {
                    Drawable drawable2 = n5aVar.F;
                    if (drawable2 != null) {
                        if (t4aVar.y) {
                            f3 = 2.0f;
                            f2 = 255.0f;
                            drawable2.setColorFilter(new PorterDuffColorFilter(yn2.f(t4aVar.J, e6aVar.o1, e6aVar.g1), PorterDuff.Mode.MULTIPLY));
                        } else {
                            f2 = 255.0f;
                            f3 = 2.0f;
                            drawable2.setColorFilter(e6aVar.l1);
                        }
                        drawable2.setAlpha((int) ((1.0f - t4aVar.J) * f2));
                        RectF rectF = gl.P;
                        rectF.set(rect);
                        float f9 = n5aVar.O;
                        if (f9 == 0.0f && n5aVar.T <= 0.0f) {
                            max = 1.0f;
                        } else {
                            max = (((1.0f - Math.max(n5aVar.T * 0.8f, f9)) * 0.2f) + 0.8f) * 1.0f;
                        }
                        Rect rect2 = gl.Q;
                        rect2.set((int) (rectF.centerX() - ((rectF.width() / f3) * max)), (int) (rectF.centerY() - ((rectF.height() / f3) * max)), (int) (((rectF.width() / f3) * max) + rectF.centerX()), (int) (((rectF.height() / f3) * max) + rectF.centerY()));
                        float f10 = 1.0f - ((1.0f - t4aVar.J) * (1.0f - n5aVar.P));
                        canvas3.save();
                        if (f10 < 1.0f) {
                            canvas3.translate(rect2.left, rect2.top);
                            canvas3.scale(1.0f, f10, 0.0f, 0.0f);
                            canvas3.skew((1.0f - f10) * (1.0f - ((n5aVar.Q * f3) / 8.0f)), 0.0f);
                            canvas3.translate(-rect2.left, -rect2.top);
                        }
                        canvas3.clipRect(0.0f, 0.0f, getWidth(), (t4aVar.J * gl.M(45.0f)) + t4aVar.G);
                        drawable2.setBounds(rect2);
                        drawable2.draw(canvas3);
                        canvas3.restore();
                        int i7 = n5aVar.Q;
                        if (i7 == 0) {
                            rect2.offset(gl.M(f10 * 8.0f), 0);
                        } else if (i7 == 1) {
                            rect2.offset(gl.M(f10 * 4.0f), 0);
                        } else if (i7 == 6) {
                            rect2.offset(-gl.M(f10 * (-4.0f)), 0);
                        } else if (i7 == 7) {
                            rect2.offset(gl.M(f10 * (-8.0f)), 0);
                        }
                        kq5Var = null;
                        canvas3.saveLayerAlpha(rect2.left, rect2.top, rect2.right, rect2.bottom, (int) ((1.0f - t4aVar.J) * f2), 31);
                        canvas3 = canvas3;
                        canvas3.clipRect(rect2);
                        canvas3.translate((int) (e6aVar.b0.getX() + e6aVar.p0.getX() + t4aVar.E), e6aVar.b0.getY() + ((int) e6aVar.p0.getY()) + t4aVar.F);
                        e6aVar.p0.draw(canvas3);
                        canvas3.restore();
                    } else {
                        kq5Var = null;
                        if (n5aVar.s && (imageReceiver = n5aVar.h) != null) {
                            imageReceiver.setAlpha(1.0f - t4aVar.J);
                            n5aVar.h.j0(rect);
                            n5aVar.h.h(canvas3, null);
                        }
                    }
                } else {
                    kq5Var = null;
                }
                if (imageReceiver2 != null) {
                    imageReceiver2.setAlpha(t4aVar.J);
                    imageReceiver2.j0(rect);
                    imageReceiver2.h(canvas3, kq5Var);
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
            case 5:
                if (motionEvent.getActionMasked() == 8) {
                    for (ac4 ac4Var : ((dq7) this.b).Y) {
                        ac4Var.a.e();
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
            case 5:
                for (ac4 ac4Var : ((dq7) obj).Y) {
                    ac4Var.a.e();
                }
                return super.dispatchKeyEvent(keyEvent);
            case 22:
                xx1 xx1Var = (xx1) obj;
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && xx1Var.isShowing()) {
                    xx1Var.dismiss();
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
            case 18:
                if (keyEvent != null && keyEvent.getKeyCode() == 4 && keyEvent.getAction() == 1) {
                    ((cz9) obj).onBackPressed();
                    return true;
                }
                return super.dispatchKeyEventPreIme(keyEvent);
            case 19:
            default:
                return super.dispatchKeyEventPreIme(keyEvent);
            case 20:
                if (keyEvent != null && keyEvent.getKeyCode() == 4 && keyEvent.getAction() == 1) {
                    ((b3a) obj).dismiss();
                    return true;
                }
                return super.dispatchKeyEventPreIme(keyEvent);
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        wma[] wmaVarArr;
        wma wmaVar;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 4:
                jp6 jp6Var = (jp6) obj;
                ip6 ip6Var = jp6Var.S;
                if (ip6Var != null && (wmaVar = (wmaVarArr = ip6Var.n0)[0]) != null && wmaVar.h.getFastScroll() != null && wmaVarArr[0].h.getFastScroll().n) {
                    return jp6Var.S.I(motionEvent);
                }
                ip6 ip6Var2 = jp6Var.S;
                if (ip6Var2 != null && ip6Var2.A(motionEvent)) {
                    return true;
                }
                return super.dispatchTouchEvent(motionEvent);
            case 5:
                dq7 dq7Var = (dq7) obj;
                for (ac4 ac4Var : dq7Var.Y) {
                    ac4Var.a.e();
                }
                dq7Var.a0.d(motionEvent.getDownTime());
                return super.dispatchTouchEvent(motionEvent);
            case 25:
                tpa tpaVar = (tpa) obj;
                if (motionEvent.getActionMasked() == 0 && (tpaVar.e0 || motionEvent.getY() >= tpaVar.b0)) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            case 27:
                if (((i4b) obj).u0) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override
    public final boolean drawChild(android.graphics.Canvas r10, android.view.View r11, long r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f56.drawChild(android.graphics.Canvas, android.view.View, long):boolean");
    }

    @Override
    public final void onAttachedToWindow() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 3:
                super.onAttachedToWindow();
                gl.e3(((in6) obj).r0, 500L);
                return;
            case 21:
                super.onAttachedToWindow();
                ImageReceiver imageReceiver = ((t4a) obj).b;
                if (imageReceiver != null) {
                    imageReceiver.I();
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
            case 21:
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
            case 3:
                super.onDetachedFromWindow();
                gl.r(((in6) obj).r0);
                return;
            case 21:
                super.onDetachedFromWindow();
                ImageReceiver imageReceiver = ((t4a) obj).b;
                if (imageReceiver != null) {
                    imageReceiver.K();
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
        f56 f56Var;
        jr6 jr6Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 10:
                ce8 ce8Var = (ce8) obj;
                Rect rect = ce8Var.G0;
                Rect rect2 = ce8Var.F0;
                Paint paint = ce8Var.H0;
                mra mraVar = ce8Var.x0;
                Bitmap bitmap = ce8Var.C0;
                if (ce8Var.B0 != null) {
                    canvas.save();
                    float d = ce8Var.w0.d(ce8Var.v0);
                    canvas.scale(1.0f - (d * 2.0f), 1.0f, mraVar.a / 2.0f, 0.0f);
                    canvas.skew(0.0f, nf4.z(1.0f, d, d * 4.0f, 0.25f));
                    float d2 = ce8Var.A0.d(ce8Var.z0);
                    if (!ce8Var.z0) {
                        canvas.save();
                        paint.setAlpha((int) ((1.0f - d2) * 255.0f));
                        if (bitmap != null) {
                            canvas.translate(f56Var.getWidth() / 2.0f, f56Var.getHeight() / 2.0f);
                            canvas.rotate(ce8Var.y0);
                            float max = Math.max(mraVar.a / bitmap.getWidth(), mraVar.b / bitmap.getHeight());
                            canvas.scale(max, max);
                            if (ce8Var.J0 != null) {
                                canvas.rotate(-ce8Var.getOrientation());
                                int contentWidth = ce8Var.getContentWidth();
                                int contentHeight = ce8Var.getContentHeight();
                                if (((ce8Var.getOrientation() + ce8Var.J0.k) / 90) % 2 == 1) {
                                    contentWidth = ce8Var.getContentHeight();
                                    contentHeight = ce8Var.getContentWidth();
                                }
                                jr6 jr6Var2 = ce8Var.J0;
                                float f = jr6Var2.e;
                                float f2 = jr6Var2.f;
                                float f3 = contentWidth;
                                float f4 = contentHeight;
                                canvas.clipRect(((-contentWidth) * f) / 2.0f, ((-contentHeight) * f2) / 2.0f, (f * f3) / 2.0f, (f2 * f4) / 2.0f);
                                float f5 = ce8Var.J0.c;
                                canvas.scale(f5, f5);
                                jr6 jr6Var3 = ce8Var.J0;
                                canvas.translate(jr6Var3.a * f3, jr6Var3.b * f4);
                                canvas.rotate(ce8Var.J0.d + jr6Var.k);
                                if (ce8Var.J0.l) {
                                    canvas.scale(-1.0f, 1.0f);
                                }
                                canvas.rotate(ce8Var.getOrientation());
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
            case 24:
                apa apaVar = (apa) obj;
                Drawable drawable = apaVar.j1;
                drawable.setBounds(0, apaVar.l1 - apaVar.r0, getMeasuredWidth(), getMeasuredHeight());
                drawable.draw(canvas);
                return;
            case 28:
                t8b t8bVar = (t8b) obj;
                ImageReceiver imageReceiver = t8bVar.z0;
                mra mraVar2 = t8bVar.x0;
                if (t8bVar.y0 != null) {
                    canvas.save();
                    float d3 = t8bVar.w0.d(t8bVar.v0);
                    canvas.scale(1.0f - (d3 * 2.0f), 1.0f, mraVar2.a / 2.0f, 0.0f);
                    canvas.skew(0.0f, nf4.z(1.0f, d3, 4.0f * d3, 0.25f));
                    imageReceiver.i0(0.0f, 0.0f, (int) mraVar2.a, (int) mraVar2.b);
                    imageReceiver.h(canvas, null);
                    canvas.restore();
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
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 7:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                accessibilityNodeInfo.setText(ue6.G(((cc8) obj).b.size(), "AccDescrSendPhotos", new Object[0]));
                accessibilityNodeInfo.setClassName(Button.class.getName());
                accessibilityNodeInfo.setLongClickable(true);
                accessibilityNodeInfo.setClickable(true);
                return;
            case 8:
            default:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                return;
            case 9:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                accessibilityNodeInfo.setText(ue6.G(((qd8) obj).b.size(), "AccDescrSendPhotos", new Object[0]));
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
            case 12:
                if (((PopupNotificationActivity) obj).c() || ((PopupNotificationActivity) getContext()).j(motionEvent)) {
                    return true;
                }
                return false;
            case 24:
                apa apaVar = (apa) obj;
                if (motionEvent.getAction() == 0 && apaVar.l1 != 0 && motionEvent.getY() < apaVar.l1) {
                    apaVar.dismiss();
                    return true;
                }
                return super.onInterceptTouchEvent(motionEvent);
            default:
                return super.onInterceptTouchEvent(motionEvent);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        yra[] yraVarArr;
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
            case 1:
                super.onLayout(z, i, i2, i3, i4);
                xk6 xk6Var = (xk6) obj;
                for (yra yraVar : xk6Var.b) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) yraVar.getLayoutParams();
                    int M2 = gl.M(16.0f) + getHeight();
                    if (!yraVar.a() && xk6Var.c.getVisibility() == 0) {
                        M2 += gl.M(230.0f);
                    }
                    yraVar.layout(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, getWidth() - marginLayoutParams.rightMargin, M2);
                }
                return;
            case 2:
                super.onLayout(z, i, i2, i3, i4);
                lm6 lm6Var = (lm6) obj;
                lm6Var.k0();
                lm6Var.i0();
                lm6Var.e0();
                return;
            case 18:
                super.onLayout(z, i, i2, i3, i4);
                cz9 cz9Var = (cz9) obj;
                f56 f56Var = cz9Var.s;
                sra sraVar = cz9Var.w;
                Drawable drawable = cz9Var.F;
                if (drawable != null) {
                    Rect bounds = drawable.getBounds();
                    if (cz9Var.y != null) {
                        float f2 = cz9Var.I;
                        float f3 = bounds.left + f2;
                        float f4 = bounds.right + f2;
                        float f5 = cz9Var.J;
                        float f6 = bounds.top + f5;
                        float f7 = bounds.bottom + f5;
                        if (!cz9Var.M) {
                            int i7 = ((f4 - frameLayout.getMeasuredWidth()) > gl.M(8.0f) ? 1 : ((f4 - frameLayout.getMeasuredWidth()) == gl.M(8.0f) ? 0 : -1));
                            ViewGroup viewGroup = cz9Var.E;
                            if (i7 < 0) {
                                viewGroup.setPivotX(gl.M(6.0f));
                                cz9Var.y.setX(Math.min(sraVar.getWidth() - cz9Var.y.getWidth(), f3 - gl.M(10.0f)) - sraVar.getX());
                                z2 = false;
                                f = 16.0f;
                            } else {
                                viewGroup.setPivotX(viewGroup.getMeasuredWidth() - gl.M(6.0f));
                                f = 16.0f;
                                cz9Var.y.setX(Math.max(gl.M(8.0f), (gl.M(4.0f) + f4) - cz9Var.y.getMeasuredWidth()) - sraVar.getX());
                                z2 = true;
                            }
                            float x = cz9Var.y.getX();
                            if (z2) {
                                M = ((x + cz9Var.y.getWidth()) - gl.M(6.0f)) - f4;
                            } else {
                                M = (x + gl.M(10.0f)) - f3;
                            }
                            cz9Var.H = M;
                        } else {
                            f = 16.0f;
                            z2 = false;
                        }
                        if (cz9Var.G != null) {
                            i5 = gl.M(21.0f);
                        } else {
                            i5 = 0;
                        }
                        float f8 = f7 + i5;
                        int i8 = ((cz9Var.y.getMeasuredHeight() + f8) > (f56Var.getMeasuredHeight() - gl.M(f)) ? 1 : ((cz9Var.y.getMeasuredHeight() + f8) == (f56Var.getMeasuredHeight() - gl.M(f)) ? 0 : -1));
                        ViewGroup viewGroup2 = cz9Var.E;
                        if (i8 > 0) {
                            viewGroup2.setPivotY(viewGroup2.getMeasuredHeight() - gl.M(6.0f));
                            cz9Var.y.setY(((f6 - gl.M(4.0f)) - cz9Var.y.getMeasuredHeight()) - sraVar.getY());
                            z3 = true;
                        } else {
                            viewGroup2.setPivotY(gl.M(6.0f));
                            cz9Var.y.setY(Math.min((f56Var.getHeight() - cz9Var.y.getMeasuredHeight()) - gl.M(f), f8) - sraVar.getY());
                        }
                        hx5 hx5Var = cz9Var.x;
                        hx5Var.M = true;
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = hx5Var.I;
                        actionBarPopupWindow$ActionBarPopupWindowLayout.c = z2;
                        actionBarPopupWindow$ActionBarPopupWindowLayout.d = z3;
                        return;
                    }
                    return;
                }
                return;
            case 19:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) obj;
                WindowInsets windowInsets = secretMediaViewer.f0;
                if (windowInsets != null) {
                    i6 = windowInsets.getSystemWindowInsetLeft();
                } else {
                    i6 = 0;
                }
                rt rtVar = secretMediaViewer.e;
                rtVar.layout(i6, 0, rtVar.getMeasuredWidth() + i6, secretMediaViewer.e.getMeasuredHeight());
                if (z) {
                    if (secretMediaViewer.J0 == null) {
                        secretMediaViewer.x0 = 1.0f;
                        secretMediaViewer.v0 = 0.0f;
                        secretMediaViewer.w0 = 0.0f;
                    }
                    secretMediaViewer.o(secretMediaViewer.x0);
                    return;
                }
                return;
            case 20:
                super.onLayout(z, i, i2, i3, i4);
                ((b3a) obj).d();
                return;
            case 21:
                super.onLayout(z, i, i2, i3, i4);
                t4a t4aVar = (t4a) obj;
                Context context = t4aVar.getContext();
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
                    Bitmap bitmap = t4aVar.n;
                    if (bitmap == null || bitmap.getWidth() != decorView.getMeasuredWidth() || t4aVar.n.getHeight() != decorView.getMeasuredHeight()) {
                        t4aVar.f();
                        return;
                    }
                    return;
                }
                return;
            case 24:
                super.onLayout(z, i, i2, i3, i4);
                ((apa) obj).z0();
                return;
            default:
                super.onLayout(z, i, i2, i3, i4);
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        yra[] yraVarArr;
        int s0;
        float f;
        float top;
        int measuredHeight;
        ub ubVar;
        int i3;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                super.onMeasure(i, i2);
                int measuredWidth = getMeasuredWidth();
                int measuredHeight2 = getMeasuredHeight();
                xk6 xk6Var = (xk6) obj;
                for (yra yraVar : xk6Var.b) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) yraVar.getLayoutParams();
                    int M = gl.M(16.0f) + (measuredHeight2 - marginLayoutParams.topMargin);
                    if (!yraVar.a() && xk6Var.c.getVisibility() == 0) {
                        M += gl.M(230.0f);
                    }
                    yraVar.measure(View.MeasureSpec.makeMeasureSpec((measuredWidth - marginLayoutParams.rightMargin) - marginLayoutParams.leftMargin, 1073741824), View.MeasureSpec.makeMeasureSpec(M, 1073741824));
                }
                return;
            case 5:
                dq7 dq7Var = (dq7) obj;
                int s02 = dq7Var.s0();
                int i4 = 0;
                while (true) {
                    aq7[] aq7VarArr = dq7Var.b;
                    if (i4 < aq7VarArr.length) {
                        aq7 aq7Var = aq7VarArr[i4];
                        if (i4 == 2) {
                            s0 = dq7Var.u0();
                        } else {
                            s0 = dq7Var.s0() - gl.M(9.0f);
                        }
                        int M2 = gl.M(48.0f) + s0;
                        zp7 zp7Var = aq7Var.f;
                        if (zp7Var != null && zp7Var.getPaddingTop() != M2) {
                            zp7 zp7Var2 = aq7Var.f;
                            zp7Var2.setPadding(0, M2, 0, zp7Var2.getPaddingBottom());
                        }
                        tb4 tb4Var = aq7Var.h;
                        if (tb4Var != null) {
                            tb4Var.setIndicatorTop(M2);
                        }
                        i4++;
                    } else {
                        dq7Var.e1();
                        up7 up7Var = dq7Var.K;
                        if (up7Var != null && up7Var.getLayoutParams().height != gl.M(8.0f) + s02) {
                            dq7Var.K.getLayoutParams().height = gl.M(8.0f) + s02;
                            dq7Var.K.requestLayout();
                        }
                        super.onMeasure(i, i2);
                        return;
                    }
                }
                break;
            case 6:
                n88 n88Var = (n88) obj;
                FrameLayout frameLayout = n88Var.M;
                if (frameLayout != null) {
                    ((ViewGroup.MarginLayoutParams) frameLayout.getLayoutParams()).height = a.getCurrentActionBarHeight();
                    ((ViewGroup.MarginLayoutParams) n88Var.M.getLayoutParams()).topMargin = gl.m;
                }
                super.onMeasure(i, i2);
                return;
            case 13:
                kp8 kp8Var = (kp8) obj;
                if (kp8Var.I0) {
                    kp8Var.p1 = View.MeasureSpec.getSize(i);
                } else {
                    kp8Var.p1 = (int) (Math.min(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2)) * 0.8f);
                }
                super.onMeasure(i, i2);
                return;
            case 14:
                super.onMeasure(i, i2);
                xp8 xp8Var = (xp8) ((zx0) obj).d;
                oa4 oa4Var = xp8Var.i2;
                if (oa4Var != null) {
                    top = oa4Var.getTop();
                    measuredHeight = xp8Var.i2.getMeasuredHeight();
                } else {
                    View view = xp8Var.s2;
                    if (view != null) {
                        top = view.getTop();
                        measuredHeight = xp8Var.s2.getMeasuredHeight();
                    } else {
                        f = 0.0f;
                        xp8Var.h2.setTranslationY(f - (ubVar.getMeasuredHeight() / 2.0f));
                        return;
                    }
                }
                f = (measuredHeight / 2.0f) + top;
                xp8Var.h2.setTranslationY(f - (ubVar.getMeasuredHeight() / 2.0f));
                return;
            case 16:
                super.onMeasure(i, i2);
                RectF rectF = ProfileActivity.Z6;
                ((ProfileActivity) obj).Q3();
                return;
            case 19:
                int size = View.MeasureSpec.getSize(i);
                int size2 = View.MeasureSpec.getSize(i2);
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) obj;
                WindowInsets windowInsets = secretMediaViewer.f0;
                if (windowInsets != null) {
                    if (gl.y) {
                        int i5 = gl.q.y;
                        if (size2 > i5) {
                            size2 = i5;
                        }
                        size2 += gl.m;
                    }
                    size2 -= windowInsets.getSystemWindowInsetBottom();
                    size -= windowInsets.getSystemWindowInsetRight();
                } else {
                    int i6 = gl.q.y;
                    if (size2 > i6) {
                        size2 = i6;
                    }
                }
                setMeasuredDimension(size, size2);
                WindowInsets windowInsets2 = secretMediaViewer.f0;
                if (windowInsets2 != null) {
                    size -= windowInsets2.getSystemWindowInsetLeft();
                }
                secretMediaViewer.e.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
                return;
            case 21:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 1073741824));
                return;
            case 24:
                apa apaVar = (apa) obj;
                y0a y0aVar = apaVar.h1;
                int size3 = View.MeasureSpec.getSize(i2) - gl.m;
                getMeasuredWidth();
                int y = jm9.y(54.0f, og6.g(), jm9.v(56.0f, gl.M(56.0f), 1));
                int i7 = size3 / 5;
                if (y < i7 * 3) {
                    i3 = gl.M(8.0f);
                } else {
                    i3 = i7 << 1;
                    if (y < size3) {
                        i3 -= size3 - y;
                    }
                }
                if (y0aVar.getPaddingTop() != i3) {
                    apaVar.m1 = true;
                    y0aVar.setPadding(0, i3, 0, gl.M(8.0f));
                    apaVar.m1 = false;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.min(y, size3), 1073741824));
                return;
            default:
                super.onMeasure(i, i2);
                return;
        }
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 18:
                super.onSizeChanged(i, i2, i3, i4);
                cz9 cz9Var = (cz9) this.b;
                fl0.d(cz9Var.h, cz9Var.s);
                ViewGroup viewGroup = cz9Var.E;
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
            case 12:
                if (!((PopupNotificationActivity) obj).c() && !((PopupNotificationActivity) getContext()).j(motionEvent)) {
                    return false;
                }
                return true;
            case 15:
                ((jpc) obj).U.onTouchEvent(motionEvent);
                return super.onTouchEvent(motionEvent);
            case 24:
                if (((apa) obj).I || !super.onTouchEvent(motionEvent)) {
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
            case 12:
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
            case 17:
                qb9 qb9Var = (qb9) obj;
                super.requestLayout();
                try {
                    measure(View.MeasureSpec.makeMeasureSpec(qb9Var.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(qb9Var.getMeasuredHeight(), 1073741824));
                    layout(0, 0, qb9Var.c1.getMeasuredWidth(), qb9Var.c1.getMeasuredHeight());
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 24:
                if (!((apa) obj).m1) {
                    super.requestLayout();
                    return;
                }
                return;
            case 29:
                if (!((q9b) obj).W1) {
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
            case 16:
                super.setScaleX(f);
                RectF rectF = ProfileActivity.Z6;
                ((ProfileActivity) obj).Q3();
                return;
            case 23:
                super.setScaleX(f);
                ((nga) obj).o0();
                return;
            default:
                super.setScaleX(f);
                return;
        }
    }

    @Override
    public final void setTranslationY(float f) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 11:
                super.setTranslationY(f);
                Drawable[] drawableArr = PhotoViewer.e9;
                ((PhotoViewer) obj).H0();
                return;
            case 26:
                super.setTranslationY(f);
                eya eyaVar = ((tza) obj).V1;
                if (eyaVar != null && eyaVar.getVisibility() == 0) {
                    eyaVar.invalidate();
                    return;
                }
                return;
            default:
                super.setTranslationY(f);
                return;
        }
    }

    public f56(t8b t8bVar, Context context) {
        super(context);
        this.a = (byte) 28;
        this.b = t8bVar;
        setWillNotDraw(false);
    }

    public f56(ce8 ce8Var, Context context) {
        super(context);
        this.a = (byte) 10;
        this.b = ce8Var;
        setWillNotDraw(false);
    }

    public f56(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }

    private final void a(Configuration configuration) {
    }
}
