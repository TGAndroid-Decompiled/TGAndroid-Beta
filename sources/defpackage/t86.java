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
public final class t86 extends FrameLayout {
    public final byte a;
    public final Object b;

    public t86(iua iuaVar, Context context) {
        super(context);
        this.a = (byte) 25;
        this.b = iuaVar;
        setClipChildren(false);
        setClipToPadding(false);
    }

    @Override
    public final WindowInsets dispatchApplyWindowInsets(WindowInsets windowInsets) {
        switch (this.a) {
            case 0:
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
        int[] iArr;
        float f;
        Canvas canvas2;
        yd2 yd2Var;
        vt5 vt5Var;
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
                String str = LaunchActivity.D1;
                View view = launchActivity.F0;
                if (view != null && view.getBackground() != null) {
                    int[] iArr2 = launchActivity.z1;
                    if (iArr2 == null) {
                        iArr2 = new int[2];
                        launchActivity.z1 = iArr2;
                    }
                    launchActivity.F0.getLocationInWindow(iArr2);
                    int[] iArr3 = launchActivity.z1;
                    int i = iArr3[0];
                    int i2 = iArr3[1];
                    getLocationInWindow(iArr3);
                    int i3 = i2 - launchActivity.z1[1];
                    canvas3.save();
                    canvas3.translate(i - iArr[0], i3);
                    launchActivity.F0.getBackground().draw(canvas3);
                    canvas3.restore();
                    return;
                }
                return;
            case 2:
                zp6 zp6Var = (zp6) obj;
                int i4 = eyb.U6;
                int themedColor = zp6Var.getThemedColor(i4);
                int i5 = eyb.X5;
                int themedColor2 = zp6Var.getThemedColor(i5);
                rsc rscVar = zp6Var.c;
                if (rscVar != null) {
                    f = rscVar.o(zp6Var.w ? 1 : 0);
                } else {
                    f = 1.0f;
                }
                int f5 = hp2.f(f, themedColor, themedColor2);
                int i6 = zp6Var.Q;
                if (i6 != 0) {
                    canvas3.drawRect(0.0f, 0.0f, i6, getHeight(), eyb.j0(f5));
                }
                if (zp6Var.R != 0) {
                    canvas.drawRect(getWidth() - zp6Var.R, 0.0f, getWidth(), getHeight(), eyb.j0(f5));
                }
                super.dispatchDraw(canvas);
                zp6Var.e0();
                j55 j55Var = zp6Var.W;
                int themedColor3 = zp6Var.getThemedColor(i4);
                int themedColor4 = zp6Var.getThemedColor(i5);
                rsc rscVar2 = zp6Var.c;
                if (rscVar2 != null) {
                    f4 = rscVar2.o(zp6Var.w ? 1 : 0);
                }
                j55Var.a(hp2.f(f4, themedColor3, themedColor4));
                wp6 wp6Var = zp6Var.L;
                if (wp6Var != null) {
                    wp6Var.invalidate();
                    return;
                }
                return;
            case 18:
                k3a k3aVar = (k3a) obj;
                if (k3aVar.r > 0.0f && k3aVar.e != null) {
                    k3aVar.f.reset();
                    float width = getWidth() / k3aVar.c.getWidth();
                    k3aVar.f.postScale(width, width);
                    k3aVar.d.setLocalMatrix(k3aVar.f);
                    k3aVar.e.setAlpha((int) (k3aVar.r * 255.0f));
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), k3aVar.e);
                } else {
                    canvas2 = canvas;
                }
                super.dispatchDraw(canvas);
                Drawable drawable = k3aVar.F;
                if (drawable != null) {
                    drawable.setAlpha((int) (k3aVar.r * 255.0f));
                    canvas2.save();
                    float f6 = k3aVar.I;
                    float f7 = k3aVar.H;
                    float f8 = k3aVar.r;
                    canvas2.translate((f7 * f8) + f6, (0.0f * f8) + k3aVar.J);
                    float U1 = bm.U1(bm.U1(Math.min(k3aVar.K, k3aVar.L), Math.max(k3aVar.K, k3aVar.L), 0.75f), 1.0f, k3aVar.r);
                    canvas2.scale(U1, U1, ((k3aVar.F.getBounds().width() / 2.0f) * k3aVar.K) + (-k3aVar.I) + k3aVar.F.getBounds().left, ((k3aVar.F.getBounds().height() / 2.0f) * k3aVar.L) + (-k3aVar.J) + k3aVar.F.getBounds().top);
                    rm0 rm0Var = k3aVar.G;
                    if (rm0Var != null) {
                        rm0Var.setAlpha((int) (k3aVar.r * 255.0f));
                        k3aVar.G.draw(canvas2);
                    }
                    k3aVar.F.draw(canvas2);
                    canvas2.restore();
                    return;
                }
                return;
            case 20:
                h7a h7aVar = (h7a) obj;
                if (h7aVar.s > 0.0f && h7aVar.n != null) {
                    h7aVar.r.reset();
                    float width2 = getWidth() / h7aVar.f.getWidth();
                    h7aVar.r.postScale(width2, width2);
                    h7aVar.h.setLocalMatrix(h7aVar.r);
                    h7aVar.n.setAlpha((int) (h7aVar.s * 255.0f));
                    canvas3.drawRect(0.0f, 0.0f, getWidth(), getHeight(), h7aVar.n);
                }
                if (h7aVar.X && (yd2Var = h7aVar.P) != null) {
                    yd2Var.setVisibility(4);
                    h7aVar.X = false;
                }
                super.dispatchDraw(canvas);
                return;
            case 21:
                b9a b9aVar = (b9a) obj;
                ImageReceiver imageReceiver2 = b9aVar.b;
                Rect rect = b9aVar.e;
                naa naaVar = b9aVar.Q;
                v9a v9aVar = b9aVar.a;
                if (b9aVar.n != null && b9aVar.r != null) {
                    canvas3.save();
                    canvas3.scale(12.0f, 12.0f);
                    b9aVar.r.setAlpha((int) (b9aVar.J * 255.0f));
                    canvas3.drawBitmap(b9aVar.n, 0.0f, 0.0f, b9aVar.r);
                    canvas3.restore();
                }
                super.dispatchDraw(canvas);
                if (v9aVar != null) {
                    Drawable drawable2 = v9aVar.F;
                    if (drawable2 != null) {
                        if (b9aVar.y) {
                            f3 = 2.0f;
                            f2 = 255.0f;
                            drawable2.setColorFilter(new PorterDuffColorFilter(hp2.f(b9aVar.J, naaVar.o1, naaVar.g1), PorterDuff.Mode.MULTIPLY));
                        } else {
                            f2 = 255.0f;
                            f3 = 2.0f;
                            drawable2.setColorFilter(naaVar.l1);
                        }
                        drawable2.setAlpha((int) ((1.0f - b9aVar.J) * f2));
                        RectF rectF = bm.P;
                        rectF.set(rect);
                        float f9 = v9aVar.O;
                        if (f9 == 0.0f && v9aVar.T <= 0.0f) {
                            max = 1.0f;
                        } else {
                            max = (((1.0f - Math.max(v9aVar.T * 0.8f, f9)) * 0.2f) + 0.8f) * 1.0f;
                        }
                        Rect rect2 = bm.Q;
                        rect2.set((int) (rectF.centerX() - ((rectF.width() / f3) * max)), (int) (rectF.centerY() - ((rectF.height() / f3) * max)), (int) (((rectF.width() / f3) * max) + rectF.centerX()), (int) (((rectF.height() / f3) * max) + rectF.centerY()));
                        float f10 = 1.0f - ((1.0f - b9aVar.J) * (1.0f - v9aVar.P));
                        canvas3.save();
                        if (f10 < 1.0f) {
                            canvas3.translate(rect2.left, rect2.top);
                            canvas3.scale(1.0f, f10, 0.0f, 0.0f);
                            canvas3.skew((1.0f - f10) * (1.0f - ((v9aVar.Q * f3) / 8.0f)), 0.0f);
                            canvas3.translate(-rect2.left, -rect2.top);
                        }
                        canvas3.clipRect(0.0f, 0.0f, getWidth(), (b9aVar.J * bm.M(45.0f)) + b9aVar.G);
                        drawable2.setBounds(rect2);
                        drawable2.draw(canvas3);
                        canvas3.restore();
                        int i7 = v9aVar.Q;
                        if (i7 == 0) {
                            rect2.offset(bm.M(f10 * 8.0f), 0);
                        } else if (i7 == 1) {
                            rect2.offset(bm.M(f10 * 4.0f), 0);
                        } else if (i7 == 6) {
                            rect2.offset(-bm.M(f10 * (-4.0f)), 0);
                        } else if (i7 == 7) {
                            rect2.offset(bm.M(f10 * (-8.0f)), 0);
                        }
                        vt5Var = null;
                        canvas3.saveLayerAlpha(rect2.left, rect2.top, rect2.right, rect2.bottom, (int) ((1.0f - b9aVar.J) * f2), 31);
                        canvas3 = canvas3;
                        canvas3.clipRect(rect2);
                        canvas3.translate((int) (naaVar.b0.getX() + naaVar.p0.getX() + b9aVar.E), naaVar.b0.getY() + ((int) naaVar.p0.getY()) + b9aVar.F);
                        naaVar.p0.draw(canvas3);
                        canvas3.restore();
                    } else {
                        vt5Var = null;
                        if (v9aVar.s && (imageReceiver = v9aVar.h) != null) {
                            imageReceiver.setAlpha(1.0f - b9aVar.J);
                            v9aVar.h.j0(rect);
                            v9aVar.h.h(canvas3, null);
                        }
                    }
                } else {
                    vt5Var = null;
                }
                if (imageReceiver2 != null) {
                    imageReceiver2.setAlpha(b9aVar.J);
                    imageReceiver2.j0(rect);
                    imageReceiver2.h(canvas3, vt5Var);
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
                    for (de4 de4Var : ((nt7) this.b).Z) {
                        de4Var.a.e();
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
                for (de4 de4Var : ((nt7) obj).Z) {
                    de4Var.a.e();
                }
                return super.dispatchKeyEvent(keyEvent);
            case 22:
                qy1 qy1Var = (qy1) obj;
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && qy1Var.isShowing()) {
                    qy1Var.dismiss();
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
                    ((k3a) obj).onBackPressed();
                    return true;
                }
                return super.dispatchKeyEventPreIme(keyEvent);
            case 19:
            default:
                return super.dispatchKeyEventPreIme(keyEvent);
            case 20:
                if (keyEvent != null && keyEvent.getKeyCode() == 4 && keyEvent.getAction() == 1) {
                    ((h7a) obj).dismiss();
                    return true;
                }
                return super.dispatchKeyEventPreIme(keyEvent);
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        lra[] lraVarArr;
        lra lraVar;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 4:
                xs6 xs6Var = (xs6) obj;
                ws6 ws6Var = xs6Var.S;
                if (ws6Var != null && (lraVar = (lraVarArr = ws6Var.n0)[0]) != null && lraVar.h.getFastScroll() != null && lraVarArr[0].h.getFastScroll().n) {
                    return xs6Var.S.K(motionEvent);
                }
                ws6 ws6Var2 = xs6Var.S;
                if (ws6Var2 != null && ws6Var2.B(motionEvent)) {
                    return true;
                }
                return super.dispatchTouchEvent(motionEvent);
            case 5:
                nt7 nt7Var = (nt7) obj;
                for (de4 de4Var : nt7Var.Z) {
                    de4Var.a.e();
                }
                nt7Var.b0.d(motionEvent.getDownTime());
                return super.dispatchTouchEvent(motionEvent);
            case 25:
                iua iuaVar = (iua) obj;
                if (motionEvent.getActionMasked() == 0 && (iuaVar.e0 || motionEvent.getY() >= iuaVar.b0)) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            case 27:
                if (((k9b) obj).u0) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override
    public final boolean drawChild(android.graphics.Canvas r10, android.view.View r11, long r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t86.drawChild(android.graphics.Canvas, android.view.View, long):boolean");
    }

    @Override
    public final void onAttachedToWindow() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 3:
                super.onAttachedToWindow();
                bm.g3(((wq6) obj).r0, 500L);
                return;
            case 21:
                super.onAttachedToWindow();
                ImageReceiver imageReceiver = ((b9a) obj).b;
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
                bm.r(((wq6) obj).r0);
                return;
            case 21:
                super.onDetachedFromWindow();
                ImageReceiver imageReceiver = ((b9a) obj).b;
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
        t86 t86Var;
        lu6 lu6Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 10:
                mi8 mi8Var = (mi8) obj;
                Rect rect = mi8Var.G0;
                Rect rect2 = mi8Var.F0;
                Paint paint = mi8Var.H0;
                iwa iwaVar = mi8Var.x0;
                Bitmap bitmap = mi8Var.C0;
                if (mi8Var.B0 != null) {
                    canvas.save();
                    float d = mi8Var.w0.d(mi8Var.v0);
                    canvas.scale(1.0f - (d * 2.0f), 1.0f, iwaVar.a / 2.0f, 0.0f);
                    canvas.skew(0.0f, jo4.y(1.0f, d, d * 4.0f, 0.25f));
                    float d2 = mi8Var.A0.d(mi8Var.z0);
                    if (!mi8Var.z0) {
                        canvas.save();
                        paint.setAlpha((int) ((1.0f - d2) * 255.0f));
                        if (bitmap != null) {
                            canvas.translate(t86Var.getWidth() / 2.0f, t86Var.getHeight() / 2.0f);
                            canvas.rotate(mi8Var.y0);
                            float max = Math.max(iwaVar.a / bitmap.getWidth(), iwaVar.b / bitmap.getHeight());
                            canvas.scale(max, max);
                            if (mi8Var.J0 != null) {
                                canvas.rotate(-mi8Var.getOrientation());
                                int contentWidth = mi8Var.getContentWidth();
                                int contentHeight = mi8Var.getContentHeight();
                                if (((mi8Var.getOrientation() + mi8Var.J0.k) / 90) % 2 == 1) {
                                    contentWidth = mi8Var.getContentHeight();
                                    contentHeight = mi8Var.getContentWidth();
                                }
                                lu6 lu6Var2 = mi8Var.J0;
                                float f = lu6Var2.e;
                                float f2 = lu6Var2.f;
                                float f3 = contentWidth;
                                float f4 = contentHeight;
                                canvas.clipRect(((-contentWidth) * f) / 2.0f, ((-contentHeight) * f2) / 2.0f, (f * f3) / 2.0f, (f2 * f4) / 2.0f);
                                float f5 = mi8Var.J0.c;
                                canvas.scale(f5, f5);
                                lu6 lu6Var3 = mi8Var.J0;
                                canvas.translate(lu6Var3.a * f3, lu6Var3.b * f4);
                                canvas.rotate(mi8Var.J0.d + lu6Var.k);
                                if (mi8Var.J0.l) {
                                    canvas.scale(-1.0f, 1.0f);
                                }
                                canvas.rotate(mi8Var.getOrientation());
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
                ota otaVar = (ota) obj;
                Drawable drawable = otaVar.j1;
                drawable.setBounds(0, otaVar.l1 - otaVar.r0, getMeasuredWidth(), getMeasuredHeight());
                drawable.draw(canvas);
                return;
            case 28:
                udb udbVar = (udb) obj;
                ImageReceiver imageReceiver = udbVar.z0;
                iwa iwaVar2 = udbVar.x0;
                if (udbVar.y0 != null) {
                    canvas.save();
                    float d3 = udbVar.w0.d(udbVar.v0);
                    canvas.scale(1.0f - (d3 * 2.0f), 1.0f, iwaVar2.a / 2.0f, 0.0f);
                    canvas.skew(0.0f, jo4.y(1.0f, d3, 4.0f * d3, 0.25f));
                    imageReceiver.i0(0.0f, 0.0f, (int) iwaVar2.a, (int) iwaVar2.b);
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
                accessibilityNodeInfo.setText(ii6.G(((ng8) obj).b.size(), "AccDescrSendPhotos", new Object[0]));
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
                accessibilityNodeInfo.setText(ii6.G(((ai8) obj).b.size(), "AccDescrSendPhotos", new Object[0]));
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
                ota otaVar = (ota) obj;
                if (motionEvent.getAction() == 0 && otaVar.l1 != 0 && motionEvent.getY() < otaVar.l1) {
                    otaVar.dismiss();
                    return true;
                }
                return super.onInterceptTouchEvent(motionEvent);
            default:
                return super.onInterceptTouchEvent(motionEvent);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        twa[] twaVarArr;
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
                lo6 lo6Var = (lo6) obj;
                for (twa twaVar : lo6Var.b) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) twaVar.getLayoutParams();
                    int M2 = bm.M(16.0f) + getHeight();
                    if (!twaVar.a() && lo6Var.c.getVisibility() == 0) {
                        M2 += bm.M(230.0f);
                    }
                    twaVar.layout(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, getWidth() - marginLayoutParams.rightMargin, M2);
                }
                return;
            case 2:
                super.onLayout(z, i, i2, i3, i4);
                zp6 zp6Var = (zp6) obj;
                zp6Var.m0();
                zp6Var.k0();
                zp6Var.g0();
                return;
            case 18:
                super.onLayout(z, i, i2, i3, i4);
                k3a k3aVar = (k3a) obj;
                t86 t86Var = k3aVar.s;
                nwa nwaVar = k3aVar.w;
                Drawable drawable = k3aVar.F;
                if (drawable != null) {
                    Rect bounds = drawable.getBounds();
                    if (k3aVar.y != null) {
                        float f2 = k3aVar.I;
                        float f3 = bounds.left + f2;
                        float f4 = bounds.right + f2;
                        float f5 = k3aVar.J;
                        float f6 = bounds.top + f5;
                        float f7 = bounds.bottom + f5;
                        if (!k3aVar.M) {
                            int i7 = ((f4 - frameLayout.getMeasuredWidth()) > bm.M(8.0f) ? 1 : ((f4 - frameLayout.getMeasuredWidth()) == bm.M(8.0f) ? 0 : -1));
                            ViewGroup viewGroup = k3aVar.E;
                            if (i7 < 0) {
                                viewGroup.setPivotX(bm.M(6.0f));
                                k3aVar.y.setX(Math.min(nwaVar.getWidth() - k3aVar.y.getWidth(), f3 - bm.M(10.0f)) - nwaVar.getX());
                                z2 = false;
                                f = 16.0f;
                            } else {
                                viewGroup.setPivotX(viewGroup.getMeasuredWidth() - bm.M(6.0f));
                                f = 16.0f;
                                k3aVar.y.setX(Math.max(bm.M(8.0f), (bm.M(4.0f) + f4) - k3aVar.y.getMeasuredWidth()) - nwaVar.getX());
                                z2 = true;
                            }
                            float x = k3aVar.y.getX();
                            if (z2) {
                                M = ((x + k3aVar.y.getWidth()) - bm.M(6.0f)) - f4;
                            } else {
                                M = (x + bm.M(10.0f)) - f3;
                            }
                            k3aVar.H = M;
                        } else {
                            f = 16.0f;
                            z2 = false;
                        }
                        if (k3aVar.G != null) {
                            i5 = bm.M(21.0f);
                        } else {
                            i5 = 0;
                        }
                        float f8 = f7 + i5;
                        int i8 = ((k3aVar.y.getMeasuredHeight() + f8) > (t86Var.getMeasuredHeight() - bm.M(f)) ? 1 : ((k3aVar.y.getMeasuredHeight() + f8) == (t86Var.getMeasuredHeight() - bm.M(f)) ? 0 : -1));
                        ViewGroup viewGroup2 = k3aVar.E;
                        if (i8 > 0) {
                            viewGroup2.setPivotY(viewGroup2.getMeasuredHeight() - bm.M(6.0f));
                            k3aVar.y.setY(((f6 - bm.M(4.0f)) - k3aVar.y.getMeasuredHeight()) - nwaVar.getY());
                            z3 = true;
                        } else {
                            viewGroup2.setPivotY(bm.M(6.0f));
                            k3aVar.y.setY(Math.min((t86Var.getHeight() - k3aVar.y.getMeasuredHeight()) - bm.M(f), f8) - nwaVar.getY());
                        }
                        t06 t06Var = k3aVar.x;
                        t06Var.O = true;
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = t06Var.K;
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
                n7a n7aVar = secretMediaViewer.e;
                n7aVar.layout(i6, 0, n7aVar.getMeasuredWidth() + i6, secretMediaViewer.e.getMeasuredHeight());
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
                ((h7a) obj).d();
                return;
            case 21:
                super.onLayout(z, i, i2, i3, i4);
                b9a b9aVar = (b9a) obj;
                Context context = b9aVar.getContext();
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
                    Bitmap bitmap = b9aVar.n;
                    if (bitmap == null || bitmap.getWidth() != decorView.getMeasuredWidth() || b9aVar.n.getHeight() != decorView.getMeasuredHeight()) {
                        b9aVar.f();
                        return;
                    }
                    return;
                }
                return;
            case 24:
                super.onLayout(z, i, i2, i3, i4);
                ((ota) obj).z0();
                return;
            default:
                super.onLayout(z, i, i2, i3, i4);
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        twa[] twaVarArr;
        int N0;
        float f;
        float top;
        int measuredHeight;
        yb ybVar;
        int i3;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                super.onMeasure(i, i2);
                int measuredWidth = getMeasuredWidth();
                int measuredHeight2 = getMeasuredHeight();
                lo6 lo6Var = (lo6) obj;
                for (twa twaVar : lo6Var.b) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) twaVar.getLayoutParams();
                    int M = bm.M(16.0f) + (measuredHeight2 - marginLayoutParams.topMargin);
                    if (!twaVar.a() && lo6Var.c.getVisibility() == 0) {
                        M += bm.M(230.0f);
                    }
                    twaVar.measure(View.MeasureSpec.makeMeasureSpec((measuredWidth - marginLayoutParams.rightMargin) - marginLayoutParams.leftMargin, 1073741824), View.MeasureSpec.makeMeasureSpec(M, 1073741824));
                }
                return;
            case 5:
                nt7 nt7Var = (nt7) obj;
                int N02 = nt7Var.N0();
                int i4 = 0;
                while (true) {
                    jt7[] jt7VarArr = nt7Var.b;
                    if (i4 < jt7VarArr.length) {
                        jt7 jt7Var = jt7VarArr[i4];
                        if (i4 == 2) {
                            N0 = nt7Var.Q0();
                        } else {
                            N0 = nt7Var.N0() - bm.M(9.0f);
                        }
                        int M2 = bm.M(48.0f) + N0;
                        it7 it7Var = jt7Var.g;
                        if (it7Var != null && it7Var.getPaddingTop() != M2) {
                            it7 it7Var2 = jt7Var.g;
                            it7Var2.setPadding(0, M2, 0, it7Var2.getPaddingBottom());
                        }
                        ct7 ct7Var = jt7Var.i;
                        if (ct7Var != null) {
                            ct7Var.setIndicatorTop(M2);
                        }
                        i4++;
                    } else {
                        nt7Var.f2();
                        dt7 dt7Var = nt7Var.L;
                        if (dt7Var != null && dt7Var.getLayoutParams().height != bm.M(8.0f) + N02) {
                            nt7Var.L.getLayoutParams().height = bm.M(8.0f) + N02;
                            nt7Var.L.requestLayout();
                        }
                        super.onMeasure(i, i2);
                        return;
                    }
                }
                break;
            case 6:
                yc8 yc8Var = (yc8) obj;
                FrameLayout frameLayout = yc8Var.M;
                if (frameLayout != null) {
                    ((ViewGroup.MarginLayoutParams) frameLayout.getLayoutParams()).height = a.getCurrentActionBarHeight();
                    ((ViewGroup.MarginLayoutParams) yc8Var.M.getLayoutParams()).topMargin = bm.m;
                }
                super.onMeasure(i, i2);
                return;
            case 13:
                st8 st8Var = (st8) obj;
                if (st8Var.I0) {
                    st8Var.p1 = View.MeasureSpec.getSize(i);
                } else {
                    st8Var.p1 = (int) (Math.min(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2)) * 0.8f);
                }
                super.onMeasure(i, i2);
                return;
            case 14:
                super.onMeasure(i, i2);
                fu8 fu8Var = (fu8) ((wy0) obj).d;
                gc4 gc4Var = fu8Var.i2;
                if (gc4Var != null) {
                    top = gc4Var.getTop();
                    measuredHeight = fu8Var.i2.getMeasuredHeight();
                } else {
                    View view = fu8Var.s2;
                    if (view != null) {
                        top = view.getTop();
                        measuredHeight = fu8Var.s2.getMeasuredHeight();
                    } else {
                        f = 0.0f;
                        fu8Var.h2.setTranslationY(f - (ybVar.getMeasuredHeight() / 2.0f));
                        return;
                    }
                }
                f = (measuredHeight / 2.0f) + top;
                fu8Var.h2.setTranslationY(f - (ybVar.getMeasuredHeight() / 2.0f));
                return;
            case 16:
                super.onMeasure(i, i2);
                RectF rectF = ProfileActivity.s7;
                ((ProfileActivity) obj).c4();
                return;
            case 19:
                int size = View.MeasureSpec.getSize(i);
                int size2 = View.MeasureSpec.getSize(i2);
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) obj;
                WindowInsets windowInsets = secretMediaViewer.f0;
                if (windowInsets != null) {
                    if (bm.y) {
                        int i5 = bm.q.y;
                        if (size2 > i5) {
                            size2 = i5;
                        }
                        size2 += bm.m;
                    }
                    size2 -= windowInsets.getSystemWindowInsetBottom();
                    size -= windowInsets.getSystemWindowInsetRight();
                } else {
                    int i6 = bm.q.y;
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
                ota otaVar = (ota) obj;
                xc9 xc9Var = otaVar.h1;
                int size3 = View.MeasureSpec.getSize(i2) - bm.m;
                getMeasuredWidth();
                int x = qs9.x(54.0f, ck6.g(), qs9.v(56.0f, bm.M(56.0f), 1));
                int i7 = size3 / 5;
                if (x < i7 * 3) {
                    i3 = bm.M(8.0f);
                } else {
                    i3 = i7 << 1;
                    if (x < size3) {
                        i3 -= size3 - x;
                    }
                }
                if (xc9Var.getPaddingTop() != i3) {
                    otaVar.m1 = true;
                    xc9Var.setPadding(0, i3, 0, bm.M(8.0f));
                    otaVar.m1 = false;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.min(x, size3), 1073741824));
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
                k3a k3aVar = (k3a) this.b;
                em0.d(k3aVar.h, k3aVar.s);
                ViewGroup viewGroup = k3aVar.E;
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
                ((suc) obj).U.onTouchEvent(motionEvent);
                return super.onTouchEvent(motionEvent);
            case 24:
                if (((ota) obj).I || !super.onTouchEvent(motionEvent)) {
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
                eg9 eg9Var = (eg9) obj;
                super.requestLayout();
                try {
                    measure(View.MeasureSpec.makeMeasureSpec(eg9Var.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(eg9Var.getMeasuredHeight(), 1073741824));
                    layout(0, 0, eg9Var.c1.getMeasuredWidth(), eg9Var.c1.getMeasuredHeight());
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 24:
                if (!((ota) obj).m1) {
                    super.requestLayout();
                    return;
                }
                return;
            case 29:
                if (!((qeb) obj).W1) {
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
                RectF rectF = ProfileActivity.s7;
                ((ProfileActivity) obj).c4();
                return;
            case 23:
                super.setScaleX(f);
                ((ala) obj).q0();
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
                Drawable[] drawableArr = PhotoViewer.f9;
                ((PhotoViewer) obj).H0();
                return;
            case 26:
                super.setTranslationY(f);
                c3b c3bVar = ((t4b) obj).V1;
                if (c3bVar != null && c3bVar.getVisibility() == 0) {
                    c3bVar.invalidate();
                    return;
                }
                return;
            default:
                super.setTranslationY(f);
                return;
        }
    }

    public t86(udb udbVar, Context context) {
        super(context);
        this.a = (byte) 28;
        this.b = udbVar;
        setWillNotDraw(false);
    }

    public t86(mi8 mi8Var, Context context) {
        super(context);
        this.a = (byte) 10;
        this.b = mi8Var;
        setWillNotDraw(false);
    }

    public t86(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }

    private final void a(Configuration configuration) {
    }
}
