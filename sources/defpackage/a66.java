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
public final class a66 extends FrameLayout {
    public final byte a;
    public final Object b;

    public a66(nqa nqaVar, Context context) {
        super(context);
        this.a = (byte) 25;
        this.b = nqaVar;
        setClipChildren(false);
        setClipToPadding(false);
    }

    @Override
    public final WindowInsets dispatchApplyWindowInsets(WindowInsets windowInsets) {
        switch (this.a) {
            case 0:
                Typeface typeface = ol.a;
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
        ld2 ld2Var;
        fr5 fr5Var;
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
                fn6 fn6Var = (fn6) obj;
                int i4 = xtb.a7;
                int themedColor = fn6Var.getThemedColor(i4);
                int i5 = xtb.d6;
                int themedColor2 = fn6Var.getThemedColor(i5);
                ioc iocVar = fn6Var.c;
                if (iocVar != null) {
                    f = iocVar.o(fn6Var.w ? 1 : 0);
                } else {
                    f = 1.0f;
                }
                int f5 = lo2.f(f, themedColor, themedColor2);
                int i6 = fn6Var.Q;
                if (i6 != 0) {
                    canvas3.drawRect(0.0f, 0.0f, i6, getHeight(), xtb.l0(f5));
                }
                if (fn6Var.R != 0) {
                    canvas.drawRect(getWidth() - fn6Var.R, 0.0f, getWidth(), getHeight(), xtb.l0(f5));
                }
                super.dispatchDraw(canvas);
                fn6Var.d0();
                y25 y25Var = fn6Var.W;
                int themedColor3 = fn6Var.getThemedColor(i4);
                int themedColor4 = fn6Var.getThemedColor(i5);
                ioc iocVar2 = fn6Var.c;
                if (iocVar2 != null) {
                    f4 = iocVar2.o(fn6Var.w ? 1 : 0);
                }
                y25Var.a(lo2.f(f4, themedColor3, themedColor4));
                cn6 cn6Var = fn6Var.L;
                if (cn6Var != null) {
                    cn6Var.invalidate();
                    return;
                }
                return;
            case 18:
                wz9 wz9Var = (wz9) obj;
                if (wz9Var.r > 0.0f && wz9Var.e != null) {
                    wz9Var.f.reset();
                    float width = getWidth() / wz9Var.c.getWidth();
                    wz9Var.f.postScale(width, width);
                    wz9Var.d.setLocalMatrix(wz9Var.f);
                    wz9Var.e.setAlpha((int) (wz9Var.r * 255.0f));
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), wz9Var.e);
                } else {
                    canvas2 = canvas;
                }
                super.dispatchDraw(canvas);
                Drawable drawable = wz9Var.F;
                if (drawable != null) {
                    drawable.setAlpha((int) (wz9Var.r * 255.0f));
                    canvas2.save();
                    float f6 = wz9Var.I;
                    float f7 = wz9Var.H;
                    float f8 = wz9Var.r;
                    canvas2.translate((f7 * f8) + f6, (0.0f * f8) + wz9Var.J);
                    float S1 = ol.S1(ol.S1(Math.min(wz9Var.K, wz9Var.L), Math.max(wz9Var.K, wz9Var.L), 0.75f), 1.0f, wz9Var.r);
                    canvas2.scale(S1, S1, ((wz9Var.F.getBounds().width() / 2.0f) * wz9Var.K) + (-wz9Var.I) + wz9Var.F.getBounds().left, ((wz9Var.F.getBounds().height() / 2.0f) * wz9Var.L) + (-wz9Var.J) + wz9Var.F.getBounds().top);
                    gm0 gm0Var = wz9Var.G;
                    if (gm0Var != null) {
                        gm0Var.setAlpha((int) (wz9Var.r * 255.0f));
                        wz9Var.G.draw(canvas2);
                    }
                    wz9Var.F.draw(canvas2);
                    canvas2.restore();
                    return;
                }
                return;
            case 20:
                v3a v3aVar = (v3a) obj;
                if (v3aVar.s > 0.0f && v3aVar.n != null) {
                    v3aVar.r.reset();
                    float width2 = getWidth() / v3aVar.f.getWidth();
                    v3aVar.r.postScale(width2, width2);
                    v3aVar.h.setLocalMatrix(v3aVar.r);
                    v3aVar.n.setAlpha((int) (v3aVar.s * 255.0f));
                    canvas3.drawRect(0.0f, 0.0f, getWidth(), getHeight(), v3aVar.n);
                }
                if (v3aVar.X && (ld2Var = v3aVar.P) != null) {
                    ld2Var.setVisibility(4);
                    v3aVar.X = false;
                }
                super.dispatchDraw(canvas);
                return;
            case 21:
                n5a n5aVar = (n5a) obj;
                ImageReceiver imageReceiver2 = n5aVar.b;
                Rect rect = n5aVar.e;
                y6a y6aVar = n5aVar.Q;
                h6a h6aVar = n5aVar.a;
                if (n5aVar.n != null && n5aVar.r != null) {
                    canvas3.save();
                    canvas3.scale(12.0f, 12.0f);
                    n5aVar.r.setAlpha((int) (n5aVar.J * 255.0f));
                    canvas3.drawBitmap(n5aVar.n, 0.0f, 0.0f, n5aVar.r);
                    canvas3.restore();
                }
                super.dispatchDraw(canvas);
                if (h6aVar != null) {
                    Drawable drawable2 = h6aVar.F;
                    if (drawable2 != null) {
                        if (n5aVar.y) {
                            f3 = 2.0f;
                            f2 = 255.0f;
                            drawable2.setColorFilter(new PorterDuffColorFilter(lo2.f(n5aVar.J, y6aVar.o1, y6aVar.g1), PorterDuff.Mode.MULTIPLY));
                        } else {
                            f2 = 255.0f;
                            f3 = 2.0f;
                            drawable2.setColorFilter(y6aVar.l1);
                        }
                        drawable2.setAlpha((int) ((1.0f - n5aVar.J) * f2));
                        RectF rectF = ol.P;
                        rectF.set(rect);
                        float f9 = h6aVar.O;
                        if (f9 == 0.0f && h6aVar.T <= 0.0f) {
                            max = 1.0f;
                        } else {
                            max = (((1.0f - Math.max(h6aVar.T * 0.8f, f9)) * 0.2f) + 0.8f) * 1.0f;
                        }
                        Rect rect2 = ol.Q;
                        rect2.set((int) (rectF.centerX() - ((rectF.width() / f3) * max)), (int) (rectF.centerY() - ((rectF.height() / f3) * max)), (int) (((rectF.width() / f3) * max) + rectF.centerX()), (int) (((rectF.height() / f3) * max) + rectF.centerY()));
                        float f10 = 1.0f - ((1.0f - n5aVar.J) * (1.0f - h6aVar.P));
                        canvas3.save();
                        if (f10 < 1.0f) {
                            canvas3.translate(rect2.left, rect2.top);
                            canvas3.scale(1.0f, f10, 0.0f, 0.0f);
                            canvas3.skew((1.0f - f10) * (1.0f - ((h6aVar.Q * f3) / 8.0f)), 0.0f);
                            canvas3.translate(-rect2.left, -rect2.top);
                        }
                        canvas3.clipRect(0.0f, 0.0f, getWidth(), (n5aVar.J * ol.M(45.0f)) + n5aVar.G);
                        drawable2.setBounds(rect2);
                        drawable2.draw(canvas3);
                        canvas3.restore();
                        int i7 = h6aVar.Q;
                        if (i7 == 0) {
                            rect2.offset(ol.M(f10 * 8.0f), 0);
                        } else if (i7 == 1) {
                            rect2.offset(ol.M(f10 * 4.0f), 0);
                        } else if (i7 == 6) {
                            rect2.offset(-ol.M(f10 * (-4.0f)), 0);
                        } else if (i7 == 7) {
                            rect2.offset(ol.M(f10 * (-8.0f)), 0);
                        }
                        fr5Var = null;
                        canvas3.saveLayerAlpha(rect2.left, rect2.top, rect2.right, rect2.bottom, (int) ((1.0f - n5aVar.J) * f2), 31);
                        canvas3 = canvas3;
                        canvas3.clipRect(rect2);
                        canvas3.translate((int) (y6aVar.b0.getX() + y6aVar.p0.getX() + n5aVar.E), y6aVar.b0.getY() + ((int) y6aVar.p0.getY()) + n5aVar.F);
                        y6aVar.p0.draw(canvas3);
                        canvas3.restore();
                    } else {
                        fr5Var = null;
                        if (h6aVar.s && (imageReceiver = h6aVar.h) != null) {
                            imageReceiver.setAlpha(1.0f - n5aVar.J);
                            h6aVar.h.j0(rect);
                            h6aVar.h.h(canvas3, null);
                        }
                    }
                } else {
                    fr5Var = null;
                }
                if (imageReceiver2 != null) {
                    imageReceiver2.setAlpha(n5aVar.J);
                    imageReceiver2.j0(rect);
                    imageReceiver2.h(canvas3, fr5Var);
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
                    for (vc4 vc4Var : ((xq7) this.b).Z) {
                        vc4Var.a.e();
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
                for (vc4 vc4Var : ((xq7) obj).Z) {
                    vc4Var.a.e();
                }
                return super.dispatchKeyEvent(keyEvent);
            case 22:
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
            case 18:
                if (keyEvent != null && keyEvent.getKeyCode() == 4 && keyEvent.getAction() == 1) {
                    ((wz9) obj).onBackPressed();
                    return true;
                }
                return super.dispatchKeyEventPreIme(keyEvent);
            case 19:
            default:
                return super.dispatchKeyEventPreIme(keyEvent);
            case 20:
                if (keyEvent != null && keyEvent.getKeyCode() == 4 && keyEvent.getAction() == 1) {
                    ((v3a) obj).dismiss();
                    return true;
                }
                return super.dispatchKeyEventPreIme(keyEvent);
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        ona[] onaVarArr;
        ona onaVar;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 4:
                dq6 dq6Var = (dq6) obj;
                cq6 cq6Var = dq6Var.S;
                if (cq6Var != null && (onaVar = (onaVarArr = cq6Var.n0)[0]) != null && onaVar.h.getFastScroll() != null && onaVarArr[0].h.getFastScroll().n) {
                    return dq6Var.S.I(motionEvent);
                }
                cq6 cq6Var2 = dq6Var.S;
                if (cq6Var2 != null && cq6Var2.A(motionEvent)) {
                    return true;
                }
                return super.dispatchTouchEvent(motionEvent);
            case 5:
                xq7 xq7Var = (xq7) obj;
                for (vc4 vc4Var : xq7Var.Z) {
                    vc4Var.a.e();
                }
                xq7Var.b0.d(motionEvent.getDownTime());
                return super.dispatchTouchEvent(motionEvent);
            case 25:
                nqa nqaVar = (nqa) obj;
                if (motionEvent.getActionMasked() == 0 && (nqaVar.e0 || motionEvent.getY() >= nqaVar.b0)) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            case 27:
                if (((f5b) obj).u0) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override
    public final boolean drawChild(android.graphics.Canvas r10, android.view.View r11, long r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a66.drawChild(android.graphics.Canvas, android.view.View, long):boolean");
    }

    @Override
    public final void onAttachedToWindow() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 3:
                super.onAttachedToWindow();
                ol.e3(((co6) obj).r0, 500L);
                return;
            case 21:
                super.onAttachedToWindow();
                ImageReceiver imageReceiver = ((n5a) obj).b;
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
                ol.r(((co6) obj).r0);
                return;
            case 21:
                super.onDetachedFromWindow();
                ImageReceiver imageReceiver = ((n5a) obj).b;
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
        a66 a66Var;
        ds6 ds6Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 10:
                we8 we8Var = (we8) obj;
                Rect rect = we8Var.G0;
                Rect rect2 = we8Var.F0;
                Paint paint = we8Var.H0;
                gsa gsaVar = we8Var.x0;
                Bitmap bitmap = we8Var.C0;
                if (we8Var.B0 != null) {
                    canvas.save();
                    float d = we8Var.w0.d(we8Var.v0);
                    canvas.scale(1.0f - (d * 2.0f), 1.0f, gsaVar.a / 2.0f, 0.0f);
                    canvas.skew(0.0f, jg4.z(1.0f, d, d * 4.0f, 0.25f));
                    float d2 = we8Var.A0.d(we8Var.z0);
                    if (!we8Var.z0) {
                        canvas.save();
                        paint.setAlpha((int) ((1.0f - d2) * 255.0f));
                        if (bitmap != null) {
                            canvas.translate(a66Var.getWidth() / 2.0f, a66Var.getHeight() / 2.0f);
                            canvas.rotate(we8Var.y0);
                            float max = Math.max(gsaVar.a / bitmap.getWidth(), gsaVar.b / bitmap.getHeight());
                            canvas.scale(max, max);
                            if (we8Var.J0 != null) {
                                canvas.rotate(-we8Var.getOrientation());
                                int contentWidth = we8Var.getContentWidth();
                                int contentHeight = we8Var.getContentHeight();
                                if (((we8Var.getOrientation() + we8Var.J0.k) / 90) % 2 == 1) {
                                    contentWidth = we8Var.getContentHeight();
                                    contentHeight = we8Var.getContentWidth();
                                }
                                ds6 ds6Var2 = we8Var.J0;
                                float f = ds6Var2.e;
                                float f2 = ds6Var2.f;
                                float f3 = contentWidth;
                                float f4 = contentHeight;
                                canvas.clipRect(((-contentWidth) * f) / 2.0f, ((-contentHeight) * f2) / 2.0f, (f * f3) / 2.0f, (f2 * f4) / 2.0f);
                                float f5 = we8Var.J0.c;
                                canvas.scale(f5, f5);
                                ds6 ds6Var3 = we8Var.J0;
                                canvas.translate(ds6Var3.a * f3, ds6Var3.b * f4);
                                canvas.rotate(we8Var.J0.d + ds6Var.k);
                                if (we8Var.J0.l) {
                                    canvas.scale(-1.0f, 1.0f);
                                }
                                canvas.rotate(we8Var.getOrientation());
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
                tpa tpaVar = (tpa) obj;
                Drawable drawable = tpaVar.j1;
                drawable.setBounds(0, tpaVar.l1 - tpaVar.r0, getMeasuredWidth(), getMeasuredHeight());
                drawable.draw(canvas);
                return;
            case 28:
                q9b q9bVar = (q9b) obj;
                ImageReceiver imageReceiver = q9bVar.z0;
                gsa gsaVar2 = q9bVar.x0;
                if (q9bVar.y0 != null) {
                    canvas.save();
                    float d3 = q9bVar.w0.d(q9bVar.v0);
                    canvas.scale(1.0f - (d3 * 2.0f), 1.0f, gsaVar2.a / 2.0f, 0.0f);
                    canvas.skew(0.0f, jg4.z(1.0f, d3, 4.0f * d3, 0.25f));
                    imageReceiver.i0(0.0f, 0.0f, (int) gsaVar2.a, (int) gsaVar2.b);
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
                accessibilityNodeInfo.setText(pf6.G(((wc8) obj).b.size(), "AccDescrSendPhotos", new Object[0]));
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
                accessibilityNodeInfo.setText(pf6.G(((ke8) obj).b.size(), "AccDescrSendPhotos", new Object[0]));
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
                tpa tpaVar = (tpa) obj;
                if (motionEvent.getAction() == 0 && tpaVar.l1 != 0 && motionEvent.getY() < tpaVar.l1) {
                    tpaVar.dismiss();
                    return true;
                }
                return super.onInterceptTouchEvent(motionEvent);
            default:
                return super.onInterceptTouchEvent(motionEvent);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        vsa[] vsaVarArr;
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
                sl6 sl6Var = (sl6) obj;
                for (vsa vsaVar : sl6Var.b) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) vsaVar.getLayoutParams();
                    int M2 = ol.M(16.0f) + getHeight();
                    if (!vsaVar.a() && sl6Var.c.getVisibility() == 0) {
                        M2 += ol.M(230.0f);
                    }
                    vsaVar.layout(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, getWidth() - marginLayoutParams.rightMargin, M2);
                }
                return;
            case 2:
                super.onLayout(z, i, i2, i3, i4);
                fn6 fn6Var = (fn6) obj;
                fn6Var.l0();
                fn6Var.j0();
                fn6Var.f0();
                return;
            case 18:
                super.onLayout(z, i, i2, i3, i4);
                wz9 wz9Var = (wz9) obj;
                a66 a66Var = wz9Var.s;
                psa psaVar = wz9Var.w;
                Drawable drawable = wz9Var.F;
                if (drawable != null) {
                    Rect bounds = drawable.getBounds();
                    if (wz9Var.y != null) {
                        float f2 = wz9Var.I;
                        float f3 = bounds.left + f2;
                        float f4 = bounds.right + f2;
                        float f5 = wz9Var.J;
                        float f6 = bounds.top + f5;
                        float f7 = bounds.bottom + f5;
                        if (!wz9Var.M) {
                            int i7 = ((f4 - frameLayout.getMeasuredWidth()) > ol.M(8.0f) ? 1 : ((f4 - frameLayout.getMeasuredWidth()) == ol.M(8.0f) ? 0 : -1));
                            ViewGroup viewGroup = wz9Var.E;
                            if (i7 < 0) {
                                viewGroup.setPivotX(ol.M(6.0f));
                                wz9Var.y.setX(Math.min(psaVar.getWidth() - wz9Var.y.getWidth(), f3 - ol.M(10.0f)) - psaVar.getX());
                                z2 = false;
                                f = 16.0f;
                            } else {
                                viewGroup.setPivotX(viewGroup.getMeasuredWidth() - ol.M(6.0f));
                                f = 16.0f;
                                wz9Var.y.setX(Math.max(ol.M(8.0f), (ol.M(4.0f) + f4) - wz9Var.y.getMeasuredWidth()) - psaVar.getX());
                                z2 = true;
                            }
                            float x = wz9Var.y.getX();
                            if (z2) {
                                M = ((x + wz9Var.y.getWidth()) - ol.M(6.0f)) - f4;
                            } else {
                                M = (x + ol.M(10.0f)) - f3;
                            }
                            wz9Var.H = M;
                        } else {
                            f = 16.0f;
                            z2 = false;
                        }
                        if (wz9Var.G != null) {
                            i5 = ol.M(21.0f);
                        } else {
                            i5 = 0;
                        }
                        float f8 = f7 + i5;
                        int i8 = ((wz9Var.y.getMeasuredHeight() + f8) > (a66Var.getMeasuredHeight() - ol.M(f)) ? 1 : ((wz9Var.y.getMeasuredHeight() + f8) == (a66Var.getMeasuredHeight() - ol.M(f)) ? 0 : -1));
                        ViewGroup viewGroup2 = wz9Var.E;
                        if (i8 > 0) {
                            viewGroup2.setPivotY(viewGroup2.getMeasuredHeight() - ol.M(6.0f));
                            wz9Var.y.setY(((f6 - ol.M(4.0f)) - wz9Var.y.getMeasuredHeight()) - psaVar.getY());
                            z3 = true;
                        } else {
                            viewGroup2.setPivotY(ol.M(6.0f));
                            wz9Var.y.setY(Math.min((a66Var.getHeight() - wz9Var.y.getMeasuredHeight()) - ol.M(f), f8) - psaVar.getY());
                        }
                        cy5 cy5Var = wz9Var.x;
                        cy5Var.M = true;
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = cy5Var.I;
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
                eu euVar = secretMediaViewer.e;
                euVar.layout(i6, 0, euVar.getMeasuredWidth() + i6, secretMediaViewer.e.getMeasuredHeight());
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
                ((v3a) obj).d();
                return;
            case 21:
                super.onLayout(z, i, i2, i3, i4);
                n5a n5aVar = (n5a) obj;
                Context context = n5aVar.getContext();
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
                    Bitmap bitmap = n5aVar.n;
                    if (bitmap == null || bitmap.getWidth() != decorView.getMeasuredWidth() || n5aVar.n.getHeight() != decorView.getMeasuredHeight()) {
                        n5aVar.f();
                        return;
                    }
                    return;
                }
                return;
            case 24:
                super.onLayout(z, i, i2, i3, i4);
                ((tpa) obj).z0();
                return;
            default:
                super.onLayout(z, i, i2, i3, i4);
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        vsa[] vsaVarArr;
        int x0;
        float f;
        float top;
        int measuredHeight;
        vb vbVar;
        int i3;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                super.onMeasure(i, i2);
                int measuredWidth = getMeasuredWidth();
                int measuredHeight2 = getMeasuredHeight();
                sl6 sl6Var = (sl6) obj;
                for (vsa vsaVar : sl6Var.b) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) vsaVar.getLayoutParams();
                    int M = ol.M(16.0f) + (measuredHeight2 - marginLayoutParams.topMargin);
                    if (!vsaVar.a() && sl6Var.c.getVisibility() == 0) {
                        M += ol.M(230.0f);
                    }
                    vsaVar.measure(View.MeasureSpec.makeMeasureSpec((measuredWidth - marginLayoutParams.rightMargin) - marginLayoutParams.leftMargin, 1073741824), View.MeasureSpec.makeMeasureSpec(M, 1073741824));
                }
                return;
            case 5:
                xq7 xq7Var = (xq7) obj;
                int x02 = xq7Var.x0();
                int i4 = 0;
                while (true) {
                    uq7[] uq7VarArr = xq7Var.b;
                    if (i4 < uq7VarArr.length) {
                        uq7 uq7Var = uq7VarArr[i4];
                        if (i4 == 2) {
                            x0 = xq7Var.A0();
                        } else {
                            x0 = xq7Var.x0() - ol.M(9.0f);
                        }
                        int M2 = ol.M(48.0f) + x0;
                        tq7 tq7Var = uq7Var.g;
                        if (tq7Var != null && tq7Var.getPaddingTop() != M2) {
                            tq7 tq7Var2 = uq7Var.g;
                            tq7Var2.setPadding(0, M2, 0, tq7Var2.getPaddingBottom());
                        }
                        mq7 mq7Var = uq7Var.i;
                        if (mq7Var != null) {
                            mq7Var.setIndicatorTop(M2);
                        }
                        i4++;
                    } else {
                        xq7Var.x1();
                        nq7 nq7Var = xq7Var.L;
                        if (nq7Var != null && nq7Var.getLayoutParams().height != ol.M(8.0f) + x02) {
                            xq7Var.L.getLayoutParams().height = ol.M(8.0f) + x02;
                            xq7Var.L.requestLayout();
                        }
                        super.onMeasure(i, i2);
                        return;
                    }
                }
                break;
            case 6:
                h98 h98Var = (h98) obj;
                FrameLayout frameLayout = h98Var.M;
                if (frameLayout != null) {
                    ((ViewGroup.MarginLayoutParams) frameLayout.getLayoutParams()).height = a.getCurrentActionBarHeight();
                    ((ViewGroup.MarginLayoutParams) h98Var.M.getLayoutParams()).topMargin = ol.m;
                }
                super.onMeasure(i, i2);
                return;
            case 13:
                dq8 dq8Var = (dq8) obj;
                if (dq8Var.I0) {
                    dq8Var.p1 = View.MeasureSpec.getSize(i);
                } else {
                    dq8Var.p1 = (int) (Math.min(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2)) * 0.8f);
                }
                super.onMeasure(i, i2);
                return;
            case 14:
                super.onMeasure(i, i2);
                qq8 qq8Var = (qq8) ((ly0) obj).d;
                jb4 jb4Var = qq8Var.i2;
                if (jb4Var != null) {
                    top = jb4Var.getTop();
                    measuredHeight = qq8Var.i2.getMeasuredHeight();
                } else {
                    View view = qq8Var.s2;
                    if (view != null) {
                        top = view.getTop();
                        measuredHeight = qq8Var.s2.getMeasuredHeight();
                    } else {
                        f = 0.0f;
                        qq8Var.h2.setTranslationY(f - (vbVar.getMeasuredHeight() / 2.0f));
                        return;
                    }
                }
                f = (measuredHeight / 2.0f) + top;
                qq8Var.h2.setTranslationY(f - (vbVar.getMeasuredHeight() / 2.0f));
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
                    if (ol.y) {
                        int i5 = ol.q.y;
                        if (size2 > i5) {
                            size2 = i5;
                        }
                        size2 += ol.m;
                    }
                    size2 -= windowInsets.getSystemWindowInsetBottom();
                    size -= windowInsets.getSystemWindowInsetRight();
                } else {
                    int i6 = ol.q.y;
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
                tpa tpaVar = (tpa) obj;
                s1a s1aVar = tpaVar.h1;
                int size3 = View.MeasureSpec.getSize(i2) - ol.m;
                getMeasuredWidth();
                int y = dn9.y(54.0f, jh6.g(), dn9.w(56.0f, ol.M(56.0f), 1));
                int i7 = size3 / 5;
                if (y < i7 * 3) {
                    i3 = ol.M(8.0f);
                } else {
                    i3 = i7 << 1;
                    if (y < size3) {
                        i3 -= size3 - y;
                    }
                }
                if (s1aVar.getPaddingTop() != i3) {
                    tpaVar.m1 = true;
                    s1aVar.setPadding(0, i3, 0, ol.M(8.0f));
                    tpaVar.m1 = false;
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
                wz9 wz9Var = (wz9) this.b;
                rl0.d(wz9Var.h, wz9Var.s);
                ViewGroup viewGroup = wz9Var.E;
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
                ((kqc) obj).U.onTouchEvent(motionEvent);
                return super.onTouchEvent(motionEvent);
            case 24:
                if (((tpa) obj).I || !super.onTouchEvent(motionEvent)) {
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
                mc9 mc9Var = (mc9) obj;
                super.requestLayout();
                try {
                    measure(View.MeasureSpec.makeMeasureSpec(mc9Var.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(mc9Var.getMeasuredHeight(), 1073741824));
                    layout(0, 0, mc9Var.c1.getMeasuredWidth(), mc9Var.c1.getMeasuredHeight());
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 24:
                if (!((tpa) obj).m1) {
                    super.requestLayout();
                    return;
                }
                return;
            case 29:
                if (!((nab) obj).W1) {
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
                ((gha) obj).p0();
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
                bza bzaVar = ((q0b) obj).V1;
                if (bzaVar != null && bzaVar.getVisibility() == 0) {
                    bzaVar.invalidate();
                    return;
                }
                return;
            default:
                super.setTranslationY(f);
                return;
        }
    }

    public a66(q9b q9bVar, Context context) {
        super(context);
        this.a = (byte) 28;
        this.b = q9bVar;
        setWillNotDraw(false);
    }

    public a66(we8 we8Var, Context context) {
        super(context);
        this.a = (byte) 10;
        this.b = we8Var;
        setWillNotDraw(false);
    }

    public a66(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }

    private final void a(Configuration configuration) {
    }
}
