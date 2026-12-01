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

    public f56(xpa xpaVar, Context context) {
        super(context);
        this.a = (byte) 25;
        this.b = xpaVar;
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
                int i4 = etb.a7;
                int themedColor = lm6Var.getThemedColor(i4);
                int i5 = etb.d6;
                int themedColor2 = lm6Var.getThemedColor(i5);
                nnc nncVar = lm6Var.c;
                if (nncVar != null) {
                    f = nncVar.o(lm6Var.w ? 1 : 0);
                } else {
                    f = 1.0f;
                }
                int f5 = yn2.f(f, themedColor, themedColor2);
                int i6 = lm6Var.Q;
                if (i6 != 0) {
                    canvas3.drawRect(0.0f, 0.0f, i6, getHeight(), etb.l0(f5));
                }
                if (lm6Var.R != 0) {
                    canvas.drawRect(getWidth() - lm6Var.R, 0.0f, getWidth(), getHeight(), etb.l0(f5));
                }
                super.dispatchDraw(canvas);
                lm6Var.d0();
                d25 d25Var = lm6Var.W;
                int themedColor3 = lm6Var.getThemedColor(i4);
                int themedColor4 = lm6Var.getThemedColor(i5);
                nnc nncVar2 = lm6Var.c;
                if (nncVar2 != null) {
                    f4 = nncVar2.o(lm6Var.w ? 1 : 0);
                }
                d25Var.a(yn2.f(f4, themedColor3, themedColor4));
                im6 im6Var = lm6Var.L;
                if (im6Var != null) {
                    im6Var.invalidate();
                    return;
                }
                return;
            case 18:
                gz9 gz9Var = (gz9) obj;
                if (gz9Var.r > 0.0f && gz9Var.e != null) {
                    gz9Var.f.reset();
                    float width = getWidth() / gz9Var.c.getWidth();
                    gz9Var.f.postScale(width, width);
                    gz9Var.d.setLocalMatrix(gz9Var.f);
                    gz9Var.e.setAlpha((int) (gz9Var.r * 255.0f));
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), gz9Var.e);
                } else {
                    canvas2 = canvas;
                }
                super.dispatchDraw(canvas);
                Drawable drawable = gz9Var.F;
                if (drawable != null) {
                    drawable.setAlpha((int) (gz9Var.r * 255.0f));
                    canvas2.save();
                    float f6 = gz9Var.I;
                    float f7 = gz9Var.H;
                    float f8 = gz9Var.r;
                    canvas2.translate((f7 * f8) + f6, (0.0f * f8) + gz9Var.J);
                    float S1 = gl.S1(gl.S1(Math.min(gz9Var.K, gz9Var.L), Math.max(gz9Var.K, gz9Var.L), 0.75f), 1.0f, gz9Var.r);
                    canvas2.scale(S1, S1, ((gz9Var.F.getBounds().width() / 2.0f) * gz9Var.K) + (-gz9Var.I) + gz9Var.F.getBounds().left, ((gz9Var.F.getBounds().height() / 2.0f) * gz9Var.L) + (-gz9Var.J) + gz9Var.F.getBounds().top);
                    ul0 ul0Var = gz9Var.G;
                    if (ul0Var != null) {
                        ul0Var.setAlpha((int) (gz9Var.r * 255.0f));
                        gz9Var.G.draw(canvas2);
                    }
                    gz9Var.F.draw(canvas2);
                    canvas2.restore();
                    return;
                }
                return;
            case 20:
                f3a f3aVar = (f3a) obj;
                if (f3aVar.s > 0.0f && f3aVar.n != null) {
                    f3aVar.r.reset();
                    float width2 = getWidth() / f3aVar.f.getWidth();
                    f3aVar.r.postScale(width2, width2);
                    f3aVar.h.setLocalMatrix(f3aVar.r);
                    f3aVar.n.setAlpha((int) (f3aVar.s * 255.0f));
                    canvas3.drawRect(0.0f, 0.0f, getWidth(), getHeight(), f3aVar.n);
                }
                if (f3aVar.X && (yc2Var = f3aVar.P) != null) {
                    yc2Var.setVisibility(4);
                    f3aVar.X = false;
                }
                super.dispatchDraw(canvas);
                return;
            case 21:
                x4a x4aVar = (x4a) obj;
                ImageReceiver imageReceiver2 = x4aVar.b;
                Rect rect = x4aVar.e;
                i6a i6aVar = x4aVar.Q;
                r5a r5aVar = x4aVar.a;
                if (x4aVar.n != null && x4aVar.r != null) {
                    canvas3.save();
                    canvas3.scale(12.0f, 12.0f);
                    x4aVar.r.setAlpha((int) (x4aVar.J * 255.0f));
                    canvas3.drawBitmap(x4aVar.n, 0.0f, 0.0f, x4aVar.r);
                    canvas3.restore();
                }
                super.dispatchDraw(canvas);
                if (r5aVar != null) {
                    Drawable drawable2 = r5aVar.F;
                    if (drawable2 != null) {
                        if (x4aVar.y) {
                            f3 = 2.0f;
                            f2 = 255.0f;
                            drawable2.setColorFilter(new PorterDuffColorFilter(yn2.f(x4aVar.J, i6aVar.o1, i6aVar.g1), PorterDuff.Mode.MULTIPLY));
                        } else {
                            f2 = 255.0f;
                            f3 = 2.0f;
                            drawable2.setColorFilter(i6aVar.l1);
                        }
                        drawable2.setAlpha((int) ((1.0f - x4aVar.J) * f2));
                        RectF rectF = gl.P;
                        rectF.set(rect);
                        float f9 = r5aVar.O;
                        if (f9 == 0.0f && r5aVar.T <= 0.0f) {
                            max = 1.0f;
                        } else {
                            max = (((1.0f - Math.max(r5aVar.T * 0.8f, f9)) * 0.2f) + 0.8f) * 1.0f;
                        }
                        Rect rect2 = gl.Q;
                        rect2.set((int) (rectF.centerX() - ((rectF.width() / f3) * max)), (int) (rectF.centerY() - ((rectF.height() / f3) * max)), (int) (((rectF.width() / f3) * max) + rectF.centerX()), (int) (((rectF.height() / f3) * max) + rectF.centerY()));
                        float f10 = 1.0f - ((1.0f - x4aVar.J) * (1.0f - r5aVar.P));
                        canvas3.save();
                        if (f10 < 1.0f) {
                            canvas3.translate(rect2.left, rect2.top);
                            canvas3.scale(1.0f, f10, 0.0f, 0.0f);
                            canvas3.skew((1.0f - f10) * (1.0f - ((r5aVar.Q * f3) / 8.0f)), 0.0f);
                            canvas3.translate(-rect2.left, -rect2.top);
                        }
                        canvas3.clipRect(0.0f, 0.0f, getWidth(), (x4aVar.J * gl.M(45.0f)) + x4aVar.G);
                        drawable2.setBounds(rect2);
                        drawable2.draw(canvas3);
                        canvas3.restore();
                        int i7 = r5aVar.Q;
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
                        canvas3.saveLayerAlpha(rect2.left, rect2.top, rect2.right, rect2.bottom, (int) ((1.0f - x4aVar.J) * f2), 31);
                        canvas3 = canvas3;
                        canvas3.clipRect(rect2);
                        canvas3.translate((int) (i6aVar.b0.getX() + i6aVar.p0.getX() + x4aVar.E), i6aVar.b0.getY() + ((int) i6aVar.p0.getY()) + x4aVar.F);
                        i6aVar.p0.draw(canvas3);
                        canvas3.restore();
                    } else {
                        kq5Var = null;
                        if (r5aVar.s && (imageReceiver = r5aVar.h) != null) {
                            imageReceiver.setAlpha(1.0f - x4aVar.J);
                            r5aVar.h.j0(rect);
                            r5aVar.h.h(canvas3, null);
                        }
                    }
                } else {
                    kq5Var = null;
                }
                if (imageReceiver2 != null) {
                    imageReceiver2.setAlpha(x4aVar.J);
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
                    for (ac4 ac4Var : ((hq7) this.b).Y) {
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
                for (ac4 ac4Var : ((hq7) obj).Y) {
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
                    ((gz9) obj).onBackPressed();
                    return true;
                }
                return super.dispatchKeyEventPreIme(keyEvent);
            case 19:
            default:
                return super.dispatchKeyEventPreIme(keyEvent);
            case 20:
                if (keyEvent != null && keyEvent.getKeyCode() == 4 && keyEvent.getAction() == 1) {
                    ((f3a) obj).dismiss();
                    return true;
                }
                return super.dispatchKeyEventPreIme(keyEvent);
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        zma[] zmaVarArr;
        zma zmaVar;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 4:
                jp6 jp6Var = (jp6) obj;
                ip6 ip6Var = jp6Var.S;
                if (ip6Var != null && (zmaVar = (zmaVarArr = ip6Var.n0)[0]) != null && zmaVar.h.getFastScroll() != null && zmaVarArr[0].h.getFastScroll().n) {
                    return jp6Var.S.I(motionEvent);
                }
                ip6 ip6Var2 = jp6Var.S;
                if (ip6Var2 != null && ip6Var2.A(motionEvent)) {
                    return true;
                }
                return super.dispatchTouchEvent(motionEvent);
            case 5:
                hq7 hq7Var = (hq7) obj;
                for (ac4 ac4Var : hq7Var.Y) {
                    ac4Var.a.e();
                }
                hq7Var.a0.d(motionEvent.getDownTime());
                return super.dispatchTouchEvent(motionEvent);
            case 25:
                xpa xpaVar = (xpa) obj;
                if (motionEvent.getActionMasked() == 0 && (xpaVar.e0 || motionEvent.getY() >= xpaVar.b0)) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            case 27:
                if (((m4b) obj).u0) {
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
                ImageReceiver imageReceiver = ((x4a) obj).b;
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
                ImageReceiver imageReceiver = ((x4a) obj).b;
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
                ge8 ge8Var = (ge8) obj;
                Rect rect = ge8Var.G0;
                Rect rect2 = ge8Var.F0;
                Paint paint = ge8Var.H0;
                qra qraVar = ge8Var.x0;
                Bitmap bitmap = ge8Var.C0;
                if (ge8Var.B0 != null) {
                    canvas.save();
                    float d = ge8Var.w0.d(ge8Var.v0);
                    canvas.scale(1.0f - (d * 2.0f), 1.0f, qraVar.a / 2.0f, 0.0f);
                    canvas.skew(0.0f, nf4.z(1.0f, d, d * 4.0f, 0.25f));
                    float d2 = ge8Var.A0.d(ge8Var.z0);
                    if (!ge8Var.z0) {
                        canvas.save();
                        paint.setAlpha((int) ((1.0f - d2) * 255.0f));
                        if (bitmap != null) {
                            canvas.translate(f56Var.getWidth() / 2.0f, f56Var.getHeight() / 2.0f);
                            canvas.rotate(ge8Var.y0);
                            float max = Math.max(qraVar.a / bitmap.getWidth(), qraVar.b / bitmap.getHeight());
                            canvas.scale(max, max);
                            if (ge8Var.J0 != null) {
                                canvas.rotate(-ge8Var.getOrientation());
                                int contentWidth = ge8Var.getContentWidth();
                                int contentHeight = ge8Var.getContentHeight();
                                if (((ge8Var.getOrientation() + ge8Var.J0.k) / 90) % 2 == 1) {
                                    contentWidth = ge8Var.getContentHeight();
                                    contentHeight = ge8Var.getContentWidth();
                                }
                                jr6 jr6Var2 = ge8Var.J0;
                                float f = jr6Var2.e;
                                float f2 = jr6Var2.f;
                                float f3 = contentWidth;
                                float f4 = contentHeight;
                                canvas.clipRect(((-contentWidth) * f) / 2.0f, ((-contentHeight) * f2) / 2.0f, (f * f3) / 2.0f, (f2 * f4) / 2.0f);
                                float f5 = ge8Var.J0.c;
                                canvas.scale(f5, f5);
                                jr6 jr6Var3 = ge8Var.J0;
                                canvas.translate(jr6Var3.a * f3, jr6Var3.b * f4);
                                canvas.rotate(ge8Var.J0.d + jr6Var.k);
                                if (ge8Var.J0.l) {
                                    canvas.scale(-1.0f, 1.0f);
                                }
                                canvas.rotate(ge8Var.getOrientation());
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
                epa epaVar = (epa) obj;
                Drawable drawable = epaVar.j1;
                drawable.setBounds(0, epaVar.l1 - epaVar.r0, getMeasuredWidth(), getMeasuredHeight());
                drawable.draw(canvas);
                return;
            case 28:
                x8b x8bVar = (x8b) obj;
                ImageReceiver imageReceiver = x8bVar.z0;
                qra qraVar2 = x8bVar.x0;
                if (x8bVar.y0 != null) {
                    canvas.save();
                    float d3 = x8bVar.w0.d(x8bVar.v0);
                    canvas.scale(1.0f - (d3 * 2.0f), 1.0f, qraVar2.a / 2.0f, 0.0f);
                    canvas.skew(0.0f, nf4.z(1.0f, d3, 4.0f * d3, 0.25f));
                    imageReceiver.i0(0.0f, 0.0f, (int) qraVar2.a, (int) qraVar2.b);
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
                accessibilityNodeInfo.setText(ue6.G(((gc8) obj).b.size(), "AccDescrSendPhotos", new Object[0]));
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
                accessibilityNodeInfo.setText(ue6.G(((ud8) obj).b.size(), "AccDescrSendPhotos", new Object[0]));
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
                epa epaVar = (epa) obj;
                if (motionEvent.getAction() == 0 && epaVar.l1 != 0 && motionEvent.getY() < epaVar.l1) {
                    epaVar.dismiss();
                    return true;
                }
                return super.onInterceptTouchEvent(motionEvent);
            default:
                return super.onInterceptTouchEvent(motionEvent);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        csa[] csaVarArr;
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
                for (csa csaVar : xk6Var.b) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) csaVar.getLayoutParams();
                    int M2 = gl.M(16.0f) + getHeight();
                    if (!csaVar.a() && xk6Var.c.getVisibility() == 0) {
                        M2 += gl.M(230.0f);
                    }
                    csaVar.layout(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, getWidth() - marginLayoutParams.rightMargin, M2);
                }
                return;
            case 2:
                super.onLayout(z, i, i2, i3, i4);
                lm6 lm6Var = (lm6) obj;
                lm6Var.l0();
                lm6Var.j0();
                lm6Var.f0();
                return;
            case 18:
                super.onLayout(z, i, i2, i3, i4);
                gz9 gz9Var = (gz9) obj;
                f56 f56Var = gz9Var.s;
                wra wraVar = gz9Var.w;
                Drawable drawable = gz9Var.F;
                if (drawable != null) {
                    Rect bounds = drawable.getBounds();
                    if (gz9Var.y != null) {
                        float f2 = gz9Var.I;
                        float f3 = bounds.left + f2;
                        float f4 = bounds.right + f2;
                        float f5 = gz9Var.J;
                        float f6 = bounds.top + f5;
                        float f7 = bounds.bottom + f5;
                        if (!gz9Var.M) {
                            int i7 = ((f4 - frameLayout.getMeasuredWidth()) > gl.M(8.0f) ? 1 : ((f4 - frameLayout.getMeasuredWidth()) == gl.M(8.0f) ? 0 : -1));
                            ViewGroup viewGroup = gz9Var.E;
                            if (i7 < 0) {
                                viewGroup.setPivotX(gl.M(6.0f));
                                gz9Var.y.setX(Math.min(wraVar.getWidth() - gz9Var.y.getWidth(), f3 - gl.M(10.0f)) - wraVar.getX());
                                z2 = false;
                                f = 16.0f;
                            } else {
                                viewGroup.setPivotX(viewGroup.getMeasuredWidth() - gl.M(6.0f));
                                f = 16.0f;
                                gz9Var.y.setX(Math.max(gl.M(8.0f), (gl.M(4.0f) + f4) - gz9Var.y.getMeasuredWidth()) - wraVar.getX());
                                z2 = true;
                            }
                            float x = gz9Var.y.getX();
                            if (z2) {
                                M = ((x + gz9Var.y.getWidth()) - gl.M(6.0f)) - f4;
                            } else {
                                M = (x + gl.M(10.0f)) - f3;
                            }
                            gz9Var.H = M;
                        } else {
                            f = 16.0f;
                            z2 = false;
                        }
                        if (gz9Var.G != null) {
                            i5 = gl.M(21.0f);
                        } else {
                            i5 = 0;
                        }
                        float f8 = f7 + i5;
                        int i8 = ((gz9Var.y.getMeasuredHeight() + f8) > (f56Var.getMeasuredHeight() - gl.M(f)) ? 1 : ((gz9Var.y.getMeasuredHeight() + f8) == (f56Var.getMeasuredHeight() - gl.M(f)) ? 0 : -1));
                        ViewGroup viewGroup2 = gz9Var.E;
                        if (i8 > 0) {
                            viewGroup2.setPivotY(viewGroup2.getMeasuredHeight() - gl.M(6.0f));
                            gz9Var.y.setY(((f6 - gl.M(4.0f)) - gz9Var.y.getMeasuredHeight()) - wraVar.getY());
                            z3 = true;
                        } else {
                            viewGroup2.setPivotY(gl.M(6.0f));
                            gz9Var.y.setY(Math.min((f56Var.getHeight() - gz9Var.y.getMeasuredHeight()) - gl.M(f), f8) - wraVar.getY());
                        }
                        hx5 hx5Var = gz9Var.x;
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
                ((f3a) obj).d();
                return;
            case 21:
                super.onLayout(z, i, i2, i3, i4);
                x4a x4aVar = (x4a) obj;
                Context context = x4aVar.getContext();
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
                    Bitmap bitmap = x4aVar.n;
                    if (bitmap == null || bitmap.getWidth() != decorView.getMeasuredWidth() || x4aVar.n.getHeight() != decorView.getMeasuredHeight()) {
                        x4aVar.f();
                        return;
                    }
                    return;
                }
                return;
            case 24:
                super.onLayout(z, i, i2, i3, i4);
                ((epa) obj).z0();
                return;
            default:
                super.onLayout(z, i, i2, i3, i4);
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        csa[] csaVarArr;
        int w0;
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
                for (csa csaVar : xk6Var.b) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) csaVar.getLayoutParams();
                    int M = gl.M(16.0f) + (measuredHeight2 - marginLayoutParams.topMargin);
                    if (!csaVar.a() && xk6Var.c.getVisibility() == 0) {
                        M += gl.M(230.0f);
                    }
                    csaVar.measure(View.MeasureSpec.makeMeasureSpec((measuredWidth - marginLayoutParams.rightMargin) - marginLayoutParams.leftMargin, 1073741824), View.MeasureSpec.makeMeasureSpec(M, 1073741824));
                }
                return;
            case 5:
                hq7 hq7Var = (hq7) obj;
                int w02 = hq7Var.w0();
                int i4 = 0;
                while (true) {
                    eq7[] eq7VarArr = hq7Var.b;
                    if (i4 < eq7VarArr.length) {
                        eq7 eq7Var = eq7VarArr[i4];
                        if (i4 == 2) {
                            w0 = hq7Var.z0();
                        } else {
                            w0 = hq7Var.w0() - gl.M(9.0f);
                        }
                        int M2 = gl.M(48.0f) + w0;
                        dq7 dq7Var = eq7Var.g;
                        if (dq7Var != null && dq7Var.getPaddingTop() != M2) {
                            dq7 dq7Var2 = eq7Var.g;
                            dq7Var2.setPadding(0, M2, 0, dq7Var2.getPaddingBottom());
                        }
                        wp7 wp7Var = eq7Var.i;
                        if (wp7Var != null) {
                            wp7Var.setIndicatorTop(M2);
                        }
                        i4++;
                    } else {
                        hq7Var.v1();
                        xp7 xp7Var = hq7Var.K;
                        if (xp7Var != null && xp7Var.getLayoutParams().height != gl.M(8.0f) + w02) {
                            hq7Var.K.getLayoutParams().height = gl.M(8.0f) + w02;
                            hq7Var.K.requestLayout();
                        }
                        super.onMeasure(i, i2);
                        return;
                    }
                }
                break;
            case 6:
                r88 r88Var = (r88) obj;
                FrameLayout frameLayout = r88Var.M;
                if (frameLayout != null) {
                    ((ViewGroup.MarginLayoutParams) frameLayout.getLayoutParams()).height = a.getCurrentActionBarHeight();
                    ((ViewGroup.MarginLayoutParams) r88Var.M.getLayoutParams()).topMargin = gl.m;
                }
                super.onMeasure(i, i2);
                return;
            case 13:
                op8 op8Var = (op8) obj;
                if (op8Var.I0) {
                    op8Var.p1 = View.MeasureSpec.getSize(i);
                } else {
                    op8Var.p1 = (int) (Math.min(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2)) * 0.8f);
                }
                super.onMeasure(i, i2);
                return;
            case 14:
                super.onMeasure(i, i2);
                bq8 bq8Var = (bq8) ((zx0) obj).d;
                oa4 oa4Var = bq8Var.i2;
                if (oa4Var != null) {
                    top = oa4Var.getTop();
                    measuredHeight = bq8Var.i2.getMeasuredHeight();
                } else {
                    View view = bq8Var.s2;
                    if (view != null) {
                        top = view.getTop();
                        measuredHeight = bq8Var.s2.getMeasuredHeight();
                    } else {
                        f = 0.0f;
                        bq8Var.h2.setTranslationY(f - (ubVar.getMeasuredHeight() / 2.0f));
                        return;
                    }
                }
                f = (measuredHeight / 2.0f) + top;
                bq8Var.h2.setTranslationY(f - (ubVar.getMeasuredHeight() / 2.0f));
                return;
            case 16:
                super.onMeasure(i, i2);
                RectF rectF = ProfileActivity.Z6;
                ((ProfileActivity) obj).R3();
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
                epa epaVar = (epa) obj;
                c1a c1aVar = epaVar.h1;
                int size3 = View.MeasureSpec.getSize(i2) - gl.m;
                getMeasuredWidth();
                int y = nm9.y(54.0f, og6.g(), nm9.v(56.0f, gl.M(56.0f), 1));
                int i7 = size3 / 5;
                if (y < i7 * 3) {
                    i3 = gl.M(8.0f);
                } else {
                    i3 = i7 << 1;
                    if (y < size3) {
                        i3 -= size3 - y;
                    }
                }
                if (c1aVar.getPaddingTop() != i3) {
                    epaVar.m1 = true;
                    c1aVar.setPadding(0, i3, 0, gl.M(8.0f));
                    epaVar.m1 = false;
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
                gz9 gz9Var = (gz9) this.b;
                fl0.d(gz9Var.h, gz9Var.s);
                ViewGroup viewGroup = gz9Var.E;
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
                ((ppc) obj).U.onTouchEvent(motionEvent);
                return super.onTouchEvent(motionEvent);
            case 24:
                if (((epa) obj).I || !super.onTouchEvent(motionEvent)) {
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
                ub9 ub9Var = (ub9) obj;
                super.requestLayout();
                try {
                    measure(View.MeasureSpec.makeMeasureSpec(ub9Var.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(ub9Var.getMeasuredHeight(), 1073741824));
                    layout(0, 0, ub9Var.c1.getMeasuredWidth(), ub9Var.c1.getMeasuredHeight());
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 24:
                if (!((epa) obj).m1) {
                    super.requestLayout();
                    return;
                }
                return;
            case 29:
                if (!((u9b) obj).W1) {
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
                ((ProfileActivity) obj).R3();
                return;
            case 23:
                super.setScaleX(f);
                ((rga) obj).p0();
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
                iya iyaVar = ((xza) obj).V1;
                if (iyaVar != null && iyaVar.getVisibility() == 0) {
                    iyaVar.invalidate();
                    return;
                }
                return;
            default:
                super.setTranslationY(f);
                return;
        }
    }

    public f56(x8b x8bVar, Context context) {
        super(context);
        this.a = (byte) 28;
        this.b = x8bVar;
        setWillNotDraw(false);
    }

    public f56(ge8 ge8Var, Context context) {
        super(context);
        this.a = (byte) 10;
        this.b = ge8Var;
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
