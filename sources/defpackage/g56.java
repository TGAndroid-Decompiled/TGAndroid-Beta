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
public final class g56 extends FrameLayout {
    public final byte a;
    public final Object b;

    public g56(wpa wpaVar, Context context) {
        super(context);
        this.a = (byte) 25;
        this.b = wpaVar;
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
        lq5 lq5Var;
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
                mm6 mm6Var = (mm6) obj;
                int i4 = ctb.a7;
                int themedColor = mm6Var.getThemedColor(i4);
                int i5 = ctb.d6;
                int themedColor2 = mm6Var.getThemedColor(i5);
                jnc jncVar = mm6Var.c;
                if (jncVar != null) {
                    f = jncVar.o(mm6Var.w ? 1 : 0);
                } else {
                    f = 1.0f;
                }
                int f5 = yn2.f(f, themedColor, themedColor2);
                int i6 = mm6Var.Q;
                if (i6 != 0) {
                    canvas3.drawRect(0.0f, 0.0f, i6, getHeight(), ctb.l0(f5));
                }
                if (mm6Var.R != 0) {
                    canvas.drawRect(getWidth() - mm6Var.R, 0.0f, getWidth(), getHeight(), ctb.l0(f5));
                }
                super.dispatchDraw(canvas);
                mm6Var.c0();
                e25 e25Var = mm6Var.W;
                int themedColor3 = mm6Var.getThemedColor(i4);
                int themedColor4 = mm6Var.getThemedColor(i5);
                jnc jncVar2 = mm6Var.c;
                if (jncVar2 != null) {
                    f4 = jncVar2.o(mm6Var.w ? 1 : 0);
                }
                e25Var.a(yn2.f(f4, themedColor3, themedColor4));
                jm6 jm6Var = mm6Var.L;
                if (jm6Var != null) {
                    jm6Var.invalidate();
                    return;
                }
                return;
            case 18:
                fz9 fz9Var = (fz9) obj;
                if (fz9Var.r > 0.0f && fz9Var.e != null) {
                    fz9Var.f.reset();
                    float width = getWidth() / fz9Var.c.getWidth();
                    fz9Var.f.postScale(width, width);
                    fz9Var.d.setLocalMatrix(fz9Var.f);
                    fz9Var.e.setAlpha((int) (fz9Var.r * 255.0f));
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), fz9Var.e);
                } else {
                    canvas2 = canvas;
                }
                super.dispatchDraw(canvas);
                Drawable drawable = fz9Var.F;
                if (drawable != null) {
                    drawable.setAlpha((int) (fz9Var.r * 255.0f));
                    canvas2.save();
                    float f6 = fz9Var.I;
                    float f7 = fz9Var.H;
                    float f8 = fz9Var.r;
                    canvas2.translate((f7 * f8) + f6, (0.0f * f8) + fz9Var.J);
                    float S1 = gl.S1(gl.S1(Math.min(fz9Var.K, fz9Var.L), Math.max(fz9Var.K, fz9Var.L), 0.75f), 1.0f, fz9Var.r);
                    canvas2.scale(S1, S1, ((fz9Var.F.getBounds().width() / 2.0f) * fz9Var.K) + (-fz9Var.I) + fz9Var.F.getBounds().left, ((fz9Var.F.getBounds().height() / 2.0f) * fz9Var.L) + (-fz9Var.J) + fz9Var.F.getBounds().top);
                    ul0 ul0Var = fz9Var.G;
                    if (ul0Var != null) {
                        ul0Var.setAlpha((int) (fz9Var.r * 255.0f));
                        fz9Var.G.draw(canvas2);
                    }
                    fz9Var.F.draw(canvas2);
                    canvas2.restore();
                    return;
                }
                return;
            case 20:
                e3a e3aVar = (e3a) obj;
                if (e3aVar.s > 0.0f && e3aVar.n != null) {
                    e3aVar.r.reset();
                    float width2 = getWidth() / e3aVar.f.getWidth();
                    e3aVar.r.postScale(width2, width2);
                    e3aVar.h.setLocalMatrix(e3aVar.r);
                    e3aVar.n.setAlpha((int) (e3aVar.s * 255.0f));
                    canvas3.drawRect(0.0f, 0.0f, getWidth(), getHeight(), e3aVar.n);
                }
                if (e3aVar.X && (yc2Var = e3aVar.P) != null) {
                    yc2Var.setVisibility(4);
                    e3aVar.X = false;
                }
                super.dispatchDraw(canvas);
                return;
            case 21:
                w4a w4aVar = (w4a) obj;
                ImageReceiver imageReceiver2 = w4aVar.b;
                Rect rect = w4aVar.e;
                h6a h6aVar = w4aVar.Q;
                q5a q5aVar = w4aVar.a;
                if (w4aVar.n != null && w4aVar.r != null) {
                    canvas3.save();
                    canvas3.scale(12.0f, 12.0f);
                    w4aVar.r.setAlpha((int) (w4aVar.J * 255.0f));
                    canvas3.drawBitmap(w4aVar.n, 0.0f, 0.0f, w4aVar.r);
                    canvas3.restore();
                }
                super.dispatchDraw(canvas);
                if (q5aVar != null) {
                    Drawable drawable2 = q5aVar.F;
                    if (drawable2 != null) {
                        if (w4aVar.y) {
                            f3 = 2.0f;
                            f2 = 255.0f;
                            drawable2.setColorFilter(new PorterDuffColorFilter(yn2.f(w4aVar.J, h6aVar.o1, h6aVar.g1), PorterDuff.Mode.MULTIPLY));
                        } else {
                            f2 = 255.0f;
                            f3 = 2.0f;
                            drawable2.setColorFilter(h6aVar.l1);
                        }
                        drawable2.setAlpha((int) ((1.0f - w4aVar.J) * f2));
                        RectF rectF = gl.P;
                        rectF.set(rect);
                        float f9 = q5aVar.O;
                        if (f9 == 0.0f && q5aVar.T <= 0.0f) {
                            max = 1.0f;
                        } else {
                            max = (((1.0f - Math.max(q5aVar.T * 0.8f, f9)) * 0.2f) + 0.8f) * 1.0f;
                        }
                        Rect rect2 = gl.Q;
                        rect2.set((int) (rectF.centerX() - ((rectF.width() / f3) * max)), (int) (rectF.centerY() - ((rectF.height() / f3) * max)), (int) (((rectF.width() / f3) * max) + rectF.centerX()), (int) (((rectF.height() / f3) * max) + rectF.centerY()));
                        float f10 = 1.0f - ((1.0f - w4aVar.J) * (1.0f - q5aVar.P));
                        canvas3.save();
                        if (f10 < 1.0f) {
                            canvas3.translate(rect2.left, rect2.top);
                            canvas3.scale(1.0f, f10, 0.0f, 0.0f);
                            canvas3.skew((1.0f - f10) * (1.0f - ((q5aVar.Q * f3) / 8.0f)), 0.0f);
                            canvas3.translate(-rect2.left, -rect2.top);
                        }
                        canvas3.clipRect(0.0f, 0.0f, getWidth(), (w4aVar.J * gl.M(45.0f)) + w4aVar.G);
                        drawable2.setBounds(rect2);
                        drawable2.draw(canvas3);
                        canvas3.restore();
                        int i7 = q5aVar.Q;
                        if (i7 == 0) {
                            rect2.offset(gl.M(f10 * 8.0f), 0);
                        } else if (i7 == 1) {
                            rect2.offset(gl.M(f10 * 4.0f), 0);
                        } else if (i7 == 6) {
                            rect2.offset(-gl.M(f10 * (-4.0f)), 0);
                        } else if (i7 == 7) {
                            rect2.offset(gl.M(f10 * (-8.0f)), 0);
                        }
                        lq5Var = null;
                        canvas3.saveLayerAlpha(rect2.left, rect2.top, rect2.right, rect2.bottom, (int) ((1.0f - w4aVar.J) * f2), 31);
                        canvas3 = canvas3;
                        canvas3.clipRect(rect2);
                        canvas3.translate((int) (h6aVar.b0.getX() + h6aVar.p0.getX() + w4aVar.E), h6aVar.b0.getY() + ((int) h6aVar.p0.getY()) + w4aVar.F);
                        h6aVar.p0.draw(canvas3);
                        canvas3.restore();
                    } else {
                        lq5Var = null;
                        if (q5aVar.s && (imageReceiver = q5aVar.h) != null) {
                            imageReceiver.setAlpha(1.0f - w4aVar.J);
                            q5aVar.h.j0(rect);
                            q5aVar.h.h(canvas3, null);
                        }
                    }
                } else {
                    lq5Var = null;
                }
                if (imageReceiver2 != null) {
                    imageReceiver2.setAlpha(w4aVar.J);
                    imageReceiver2.j0(rect);
                    imageReceiver2.h(canvas3, lq5Var);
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
                    for (bc4 bc4Var : ((gq7) this.b).Y) {
                        bc4Var.a.e();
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
                for (bc4 bc4Var : ((gq7) obj).Y) {
                    bc4Var.a.e();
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
                    ((fz9) obj).onBackPressed();
                    return true;
                }
                return super.dispatchKeyEventPreIme(keyEvent);
            case 19:
            default:
                return super.dispatchKeyEventPreIme(keyEvent);
            case 20:
                if (keyEvent != null && keyEvent.getKeyCode() == 4 && keyEvent.getAction() == 1) {
                    ((e3a) obj).dismiss();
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
                kp6 kp6Var = (kp6) obj;
                jp6 jp6Var = kp6Var.S;
                if (jp6Var != null && (zmaVar = (zmaVarArr = jp6Var.n0)[0]) != null && zmaVar.h.getFastScroll() != null && zmaVarArr[0].h.getFastScroll().n) {
                    return kp6Var.S.I(motionEvent);
                }
                jp6 jp6Var2 = kp6Var.S;
                if (jp6Var2 != null && jp6Var2.A(motionEvent)) {
                    return true;
                }
                return super.dispatchTouchEvent(motionEvent);
            case 5:
                gq7 gq7Var = (gq7) obj;
                for (bc4 bc4Var : gq7Var.Y) {
                    bc4Var.a.e();
                }
                gq7Var.a0.d(motionEvent.getDownTime());
                return super.dispatchTouchEvent(motionEvent);
            case 25:
                wpa wpaVar = (wpa) obj;
                if (motionEvent.getActionMasked() == 0 && (wpaVar.e0 || motionEvent.getY() >= wpaVar.b0)) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            case 27:
                if (((l4b) obj).u0) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override
    public final boolean drawChild(android.graphics.Canvas r10, android.view.View r11, long r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g56.drawChild(android.graphics.Canvas, android.view.View, long):boolean");
    }

    @Override
    public final void onAttachedToWindow() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 3:
                super.onAttachedToWindow();
                gl.e3(((jn6) obj).r0, 500L);
                return;
            case 21:
                super.onAttachedToWindow();
                ImageReceiver imageReceiver = ((w4a) obj).b;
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
                gl.r(((jn6) obj).r0);
                return;
            case 21:
                super.onDetachedFromWindow();
                ImageReceiver imageReceiver = ((w4a) obj).b;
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
        g56 g56Var;
        kr6 kr6Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 10:
                fe8 fe8Var = (fe8) obj;
                Rect rect = fe8Var.G0;
                Rect rect2 = fe8Var.F0;
                Paint paint = fe8Var.H0;
                pra praVar = fe8Var.x0;
                Bitmap bitmap = fe8Var.C0;
                if (fe8Var.B0 != null) {
                    canvas.save();
                    float d = fe8Var.w0.d(fe8Var.v0);
                    canvas.scale(1.0f - (d * 2.0f), 1.0f, praVar.a / 2.0f, 0.0f);
                    canvas.skew(0.0f, of4.z(1.0f, d, d * 4.0f, 0.25f));
                    float d2 = fe8Var.A0.d(fe8Var.z0);
                    if (!fe8Var.z0) {
                        canvas.save();
                        paint.setAlpha((int) ((1.0f - d2) * 255.0f));
                        if (bitmap != null) {
                            canvas.translate(g56Var.getWidth() / 2.0f, g56Var.getHeight() / 2.0f);
                            canvas.rotate(fe8Var.y0);
                            float max = Math.max(praVar.a / bitmap.getWidth(), praVar.b / bitmap.getHeight());
                            canvas.scale(max, max);
                            if (fe8Var.J0 != null) {
                                canvas.rotate(-fe8Var.getOrientation());
                                int contentWidth = fe8Var.getContentWidth();
                                int contentHeight = fe8Var.getContentHeight();
                                if (((fe8Var.getOrientation() + fe8Var.J0.k) / 90) % 2 == 1) {
                                    contentWidth = fe8Var.getContentHeight();
                                    contentHeight = fe8Var.getContentWidth();
                                }
                                kr6 kr6Var2 = fe8Var.J0;
                                float f = kr6Var2.e;
                                float f2 = kr6Var2.f;
                                float f3 = contentWidth;
                                float f4 = contentHeight;
                                canvas.clipRect(((-contentWidth) * f) / 2.0f, ((-contentHeight) * f2) / 2.0f, (f * f3) / 2.0f, (f2 * f4) / 2.0f);
                                float f5 = fe8Var.J0.c;
                                canvas.scale(f5, f5);
                                kr6 kr6Var3 = fe8Var.J0;
                                canvas.translate(kr6Var3.a * f3, kr6Var3.b * f4);
                                canvas.rotate(fe8Var.J0.d + kr6Var.k);
                                if (fe8Var.J0.l) {
                                    canvas.scale(-1.0f, 1.0f);
                                }
                                canvas.rotate(fe8Var.getOrientation());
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
                dpa dpaVar = (dpa) obj;
                Drawable drawable = dpaVar.j1;
                drawable.setBounds(0, dpaVar.l1 - dpaVar.r0, getMeasuredWidth(), getMeasuredHeight());
                drawable.draw(canvas);
                return;
            case 28:
                w8b w8bVar = (w8b) obj;
                ImageReceiver imageReceiver = w8bVar.z0;
                pra praVar2 = w8bVar.x0;
                if (w8bVar.y0 != null) {
                    canvas.save();
                    float d3 = w8bVar.w0.d(w8bVar.v0);
                    canvas.scale(1.0f - (d3 * 2.0f), 1.0f, praVar2.a / 2.0f, 0.0f);
                    canvas.skew(0.0f, of4.z(1.0f, d3, 4.0f * d3, 0.25f));
                    imageReceiver.i0(0.0f, 0.0f, (int) praVar2.a, (int) praVar2.b);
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
                accessibilityNodeInfo.setText(ve6.G(((fc8) obj).b.size(), "AccDescrSendPhotos", new Object[0]));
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
                accessibilityNodeInfo.setText(ve6.G(((td8) obj).b.size(), "AccDescrSendPhotos", new Object[0]));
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
                dpa dpaVar = (dpa) obj;
                if (motionEvent.getAction() == 0 && dpaVar.l1 != 0 && motionEvent.getY() < dpaVar.l1) {
                    dpaVar.dismiss();
                    return true;
                }
                return super.onInterceptTouchEvent(motionEvent);
            default:
                return super.onInterceptTouchEvent(motionEvent);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        bsa[] bsaVarArr;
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
                yk6 yk6Var = (yk6) obj;
                for (bsa bsaVar : yk6Var.b) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) bsaVar.getLayoutParams();
                    int M2 = gl.M(16.0f) + getHeight();
                    if (!bsaVar.a() && yk6Var.c.getVisibility() == 0) {
                        M2 += gl.M(230.0f);
                    }
                    bsaVar.layout(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, getWidth() - marginLayoutParams.rightMargin, M2);
                }
                return;
            case 2:
                super.onLayout(z, i, i2, i3, i4);
                mm6 mm6Var = (mm6) obj;
                mm6Var.k0();
                mm6Var.i0();
                mm6Var.e0();
                return;
            case 18:
                super.onLayout(z, i, i2, i3, i4);
                fz9 fz9Var = (fz9) obj;
                g56 g56Var = fz9Var.s;
                vra vraVar = fz9Var.w;
                Drawable drawable = fz9Var.F;
                if (drawable != null) {
                    Rect bounds = drawable.getBounds();
                    if (fz9Var.y != null) {
                        float f2 = fz9Var.I;
                        float f3 = bounds.left + f2;
                        float f4 = bounds.right + f2;
                        float f5 = fz9Var.J;
                        float f6 = bounds.top + f5;
                        float f7 = bounds.bottom + f5;
                        if (!fz9Var.M) {
                            int i7 = ((f4 - frameLayout.getMeasuredWidth()) > gl.M(8.0f) ? 1 : ((f4 - frameLayout.getMeasuredWidth()) == gl.M(8.0f) ? 0 : -1));
                            ViewGroup viewGroup = fz9Var.E;
                            if (i7 < 0) {
                                viewGroup.setPivotX(gl.M(6.0f));
                                fz9Var.y.setX(Math.min(vraVar.getWidth() - fz9Var.y.getWidth(), f3 - gl.M(10.0f)) - vraVar.getX());
                                z2 = false;
                                f = 16.0f;
                            } else {
                                viewGroup.setPivotX(viewGroup.getMeasuredWidth() - gl.M(6.0f));
                                f = 16.0f;
                                fz9Var.y.setX(Math.max(gl.M(8.0f), (gl.M(4.0f) + f4) - fz9Var.y.getMeasuredWidth()) - vraVar.getX());
                                z2 = true;
                            }
                            float x = fz9Var.y.getX();
                            if (z2) {
                                M = ((x + fz9Var.y.getWidth()) - gl.M(6.0f)) - f4;
                            } else {
                                M = (x + gl.M(10.0f)) - f3;
                            }
                            fz9Var.H = M;
                        } else {
                            f = 16.0f;
                            z2 = false;
                        }
                        if (fz9Var.G != null) {
                            i5 = gl.M(21.0f);
                        } else {
                            i5 = 0;
                        }
                        float f8 = f7 + i5;
                        int i8 = ((fz9Var.y.getMeasuredHeight() + f8) > (g56Var.getMeasuredHeight() - gl.M(f)) ? 1 : ((fz9Var.y.getMeasuredHeight() + f8) == (g56Var.getMeasuredHeight() - gl.M(f)) ? 0 : -1));
                        ViewGroup viewGroup2 = fz9Var.E;
                        if (i8 > 0) {
                            viewGroup2.setPivotY(viewGroup2.getMeasuredHeight() - gl.M(6.0f));
                            fz9Var.y.setY(((f6 - gl.M(4.0f)) - fz9Var.y.getMeasuredHeight()) - vraVar.getY());
                            z3 = true;
                        } else {
                            viewGroup2.setPivotY(gl.M(6.0f));
                            fz9Var.y.setY(Math.min((g56Var.getHeight() - fz9Var.y.getMeasuredHeight()) - gl.M(f), f8) - vraVar.getY());
                        }
                        ix5 ix5Var = fz9Var.x;
                        ix5Var.M = true;
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = ix5Var.I;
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
                ((e3a) obj).d();
                return;
            case 21:
                super.onLayout(z, i, i2, i3, i4);
                w4a w4aVar = (w4a) obj;
                Context context = w4aVar.getContext();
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
                    Bitmap bitmap = w4aVar.n;
                    if (bitmap == null || bitmap.getWidth() != decorView.getMeasuredWidth() || w4aVar.n.getHeight() != decorView.getMeasuredHeight()) {
                        w4aVar.f();
                        return;
                    }
                    return;
                }
                return;
            case 24:
                super.onLayout(z, i, i2, i3, i4);
                ((dpa) obj).z0();
                return;
            default:
                super.onLayout(z, i, i2, i3, i4);
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        bsa[] bsaVarArr;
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
                yk6 yk6Var = (yk6) obj;
                for (bsa bsaVar : yk6Var.b) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) bsaVar.getLayoutParams();
                    int M = gl.M(16.0f) + (measuredHeight2 - marginLayoutParams.topMargin);
                    if (!bsaVar.a() && yk6Var.c.getVisibility() == 0) {
                        M += gl.M(230.0f);
                    }
                    bsaVar.measure(View.MeasureSpec.makeMeasureSpec((measuredWidth - marginLayoutParams.rightMargin) - marginLayoutParams.leftMargin, 1073741824), View.MeasureSpec.makeMeasureSpec(M, 1073741824));
                }
                return;
            case 5:
                gq7 gq7Var = (gq7) obj;
                int s02 = gq7Var.s0();
                int i4 = 0;
                while (true) {
                    dq7[] dq7VarArr = gq7Var.b;
                    if (i4 < dq7VarArr.length) {
                        dq7 dq7Var = dq7VarArr[i4];
                        if (i4 == 2) {
                            s0 = gq7Var.u0();
                        } else {
                            s0 = gq7Var.s0() - gl.M(9.0f);
                        }
                        int M2 = gl.M(48.0f) + s0;
                        cq7 cq7Var = dq7Var.f;
                        if (cq7Var != null && cq7Var.getPaddingTop() != M2) {
                            cq7 cq7Var2 = dq7Var.f;
                            cq7Var2.setPadding(0, M2, 0, cq7Var2.getPaddingBottom());
                        }
                        vp7 vp7Var = dq7Var.h;
                        if (vp7Var != null) {
                            vp7Var.setIndicatorTop(M2);
                        }
                        i4++;
                    } else {
                        gq7Var.g1();
                        wp7 wp7Var = gq7Var.K;
                        if (wp7Var != null && wp7Var.getLayoutParams().height != gl.M(8.0f) + s02) {
                            gq7Var.K.getLayoutParams().height = gl.M(8.0f) + s02;
                            gq7Var.K.requestLayout();
                        }
                        super.onMeasure(i, i2);
                        return;
                    }
                }
                break;
            case 6:
                q88 q88Var = (q88) obj;
                FrameLayout frameLayout = q88Var.M;
                if (frameLayout != null) {
                    ((ViewGroup.MarginLayoutParams) frameLayout.getLayoutParams()).height = a.getCurrentActionBarHeight();
                    ((ViewGroup.MarginLayoutParams) q88Var.M.getLayoutParams()).topMargin = gl.m;
                }
                super.onMeasure(i, i2);
                return;
            case 13:
                np8 np8Var = (np8) obj;
                if (np8Var.I0) {
                    np8Var.p1 = View.MeasureSpec.getSize(i);
                } else {
                    np8Var.p1 = (int) (Math.min(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2)) * 0.8f);
                }
                super.onMeasure(i, i2);
                return;
            case 14:
                super.onMeasure(i, i2);
                aq8 aq8Var = (aq8) ((zx0) obj).d;
                pa4 pa4Var = aq8Var.i2;
                if (pa4Var != null) {
                    top = pa4Var.getTop();
                    measuredHeight = aq8Var.i2.getMeasuredHeight();
                } else {
                    View view = aq8Var.s2;
                    if (view != null) {
                        top = view.getTop();
                        measuredHeight = aq8Var.s2.getMeasuredHeight();
                    } else {
                        f = 0.0f;
                        aq8Var.h2.setTranslationY(f - (ubVar.getMeasuredHeight() / 2.0f));
                        return;
                    }
                }
                f = (measuredHeight / 2.0f) + top;
                aq8Var.h2.setTranslationY(f - (ubVar.getMeasuredHeight() / 2.0f));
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
                dpa dpaVar = (dpa) obj;
                b1a b1aVar = dpaVar.h1;
                int size3 = View.MeasureSpec.getSize(i2) - gl.m;
                getMeasuredWidth();
                int y = mm9.y(54.0f, pg6.g(), mm9.v(56.0f, gl.M(56.0f), 1));
                int i7 = size3 / 5;
                if (y < i7 * 3) {
                    i3 = gl.M(8.0f);
                } else {
                    i3 = i7 << 1;
                    if (y < size3) {
                        i3 -= size3 - y;
                    }
                }
                if (b1aVar.getPaddingTop() != i3) {
                    dpaVar.m1 = true;
                    b1aVar.setPadding(0, i3, 0, gl.M(8.0f));
                    dpaVar.m1 = false;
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
                fz9 fz9Var = (fz9) this.b;
                fl0.d(fz9Var.h, fz9Var.s);
                ViewGroup viewGroup = fz9Var.E;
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
                ((mpc) obj).U.onTouchEvent(motionEvent);
                return super.onTouchEvent(motionEvent);
            case 24:
                if (((dpa) obj).I || !super.onTouchEvent(motionEvent)) {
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
                tb9 tb9Var = (tb9) obj;
                super.requestLayout();
                try {
                    measure(View.MeasureSpec.makeMeasureSpec(tb9Var.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(tb9Var.getMeasuredHeight(), 1073741824));
                    layout(0, 0, tb9Var.c1.getMeasuredWidth(), tb9Var.c1.getMeasuredHeight());
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 24:
                if (!((dpa) obj).m1) {
                    super.requestLayout();
                    return;
                }
                return;
            case 29:
                if (!((t9b) obj).W1) {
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
                ((qga) obj).o0();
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
                hya hyaVar = ((wza) obj).V1;
                if (hyaVar != null && hyaVar.getVisibility() == 0) {
                    hyaVar.invalidate();
                    return;
                }
                return;
            default:
                super.setTranslationY(f);
                return;
        }
    }

    public g56(w8b w8bVar, Context context) {
        super(context);
        this.a = (byte) 28;
        this.b = w8bVar;
        setWillNotDraw(false);
    }

    public g56(fe8 fe8Var, Context context) {
        super(context);
        this.a = (byte) 10;
        this.b = fe8Var;
        setWillNotDraw(false);
    }

    public g56(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }

    private final void a(Configuration configuration) {
    }
}
