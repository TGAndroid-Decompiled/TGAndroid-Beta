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
public final class u76 extends FrameLayout {
    public final byte a;
    public final Object b;

    public u76(vsa vsaVar, Context context) {
        super(context);
        this.a = (byte) 25;
        this.b = vsaVar;
        setClipChildren(false);
        setClipToPadding(false);
    }

    @Override
    public final WindowInsets dispatchApplyWindowInsets(WindowInsets windowInsets) {
        switch (this.a) {
            case 0:
                Typeface typeface = am.a;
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
        td2 td2Var;
        xs5 xs5Var;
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
                bp6 bp6Var = (bp6) obj;
                int i4 = jwb.a7;
                int themedColor = bp6Var.getThemedColor(i4);
                int i5 = jwb.d6;
                int themedColor2 = bp6Var.getThemedColor(i5);
                oqc oqcVar = bp6Var.c;
                if (oqcVar != null) {
                    f = oqcVar.n(bp6Var.w ? 1 : 0);
                } else {
                    f = 1.0f;
                }
                int f5 = vo2.f(f, themedColor, themedColor2);
                int i6 = bp6Var.Q;
                if (i6 != 0) {
                    canvas3.drawRect(0.0f, 0.0f, i6, getHeight(), jwb.l0(f5));
                }
                if (bp6Var.R != 0) {
                    canvas.drawRect(getWidth() - bp6Var.R, 0.0f, getWidth(), getHeight(), jwb.l0(f5));
                }
                super.dispatchDraw(canvas);
                bp6Var.e0();
                s45 s45Var = bp6Var.W;
                int themedColor3 = bp6Var.getThemedColor(i4);
                int themedColor4 = bp6Var.getThemedColor(i5);
                oqc oqcVar2 = bp6Var.c;
                if (oqcVar2 != null) {
                    f4 = oqcVar2.n(bp6Var.w ? 1 : 0);
                }
                s45Var.a(vo2.f(f4, themedColor3, themedColor4));
                yo6 yo6Var = bp6Var.L;
                if (yo6Var != null) {
                    yo6Var.invalidate();
                    return;
                }
                return;
            case 18:
                a2a a2aVar = (a2a) obj;
                if (a2aVar.r > 0.0f && a2aVar.e != null) {
                    a2aVar.f.reset();
                    float width = getWidth() / a2aVar.c.getWidth();
                    a2aVar.f.postScale(width, width);
                    a2aVar.d.setLocalMatrix(a2aVar.f);
                    a2aVar.e.setAlpha((int) (a2aVar.r * 255.0f));
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), a2aVar.e);
                } else {
                    canvas2 = canvas;
                }
                super.dispatchDraw(canvas);
                Drawable drawable = a2aVar.F;
                if (drawable != null) {
                    drawable.setAlpha((int) (a2aVar.r * 255.0f));
                    canvas2.save();
                    float f6 = a2aVar.I;
                    float f7 = a2aVar.H;
                    float f8 = a2aVar.r;
                    canvas2.translate((f7 * f8) + f6, (0.0f * f8) + a2aVar.J);
                    float U1 = am.U1(am.U1(Math.min(a2aVar.K, a2aVar.L), Math.max(a2aVar.K, a2aVar.L), 0.75f), 1.0f, a2aVar.r);
                    canvas2.scale(U1, U1, ((a2aVar.F.getBounds().width() / 2.0f) * a2aVar.K) + (-a2aVar.I) + a2aVar.F.getBounds().left, ((a2aVar.F.getBounds().height() / 2.0f) * a2aVar.L) + (-a2aVar.J) + a2aVar.F.getBounds().top);
                    rm0 rm0Var = a2aVar.G;
                    if (rm0Var != null) {
                        rm0Var.setAlpha((int) (a2aVar.r * 255.0f));
                        a2aVar.G.draw(canvas2);
                    }
                    a2aVar.F.draw(canvas2);
                    canvas2.restore();
                    return;
                }
                return;
            case 20:
                z5a z5aVar = (z5a) obj;
                if (z5aVar.s > 0.0f && z5aVar.n != null) {
                    z5aVar.r.reset();
                    float width2 = getWidth() / z5aVar.f.getWidth();
                    z5aVar.r.postScale(width2, width2);
                    z5aVar.h.setLocalMatrix(z5aVar.r);
                    z5aVar.n.setAlpha((int) (z5aVar.s * 255.0f));
                    canvas3.drawRect(0.0f, 0.0f, getWidth(), getHeight(), z5aVar.n);
                }
                if (z5aVar.X && (td2Var = z5aVar.P) != null) {
                    td2Var.setVisibility(4);
                    z5aVar.X = false;
                }
                super.dispatchDraw(canvas);
                return;
            case 21:
                t7a t7aVar = (t7a) obj;
                ImageReceiver imageReceiver2 = t7aVar.b;
                Rect rect = t7aVar.e;
                e9a e9aVar = t7aVar.Q;
                n8a n8aVar = t7aVar.a;
                if (t7aVar.n != null && t7aVar.r != null) {
                    canvas3.save();
                    canvas3.scale(12.0f, 12.0f);
                    t7aVar.r.setAlpha((int) (t7aVar.J * 255.0f));
                    canvas3.drawBitmap(t7aVar.n, 0.0f, 0.0f, t7aVar.r);
                    canvas3.restore();
                }
                super.dispatchDraw(canvas);
                if (n8aVar != null) {
                    Drawable drawable2 = n8aVar.F;
                    if (drawable2 != null) {
                        if (t7aVar.y) {
                            f3 = 2.0f;
                            f2 = 255.0f;
                            drawable2.setColorFilter(new PorterDuffColorFilter(vo2.f(t7aVar.J, e9aVar.o1, e9aVar.g1), PorterDuff.Mode.MULTIPLY));
                        } else {
                            f2 = 255.0f;
                            f3 = 2.0f;
                            drawable2.setColorFilter(e9aVar.l1);
                        }
                        drawable2.setAlpha((int) ((1.0f - t7aVar.J) * f2));
                        RectF rectF = am.P;
                        rectF.set(rect);
                        float f9 = n8aVar.O;
                        if (f9 == 0.0f && n8aVar.T <= 0.0f) {
                            max = 1.0f;
                        } else {
                            max = (((1.0f - Math.max(n8aVar.T * 0.8f, f9)) * 0.2f) + 0.8f) * 1.0f;
                        }
                        Rect rect2 = am.Q;
                        rect2.set((int) (rectF.centerX() - ((rectF.width() / f3) * max)), (int) (rectF.centerY() - ((rectF.height() / f3) * max)), (int) (((rectF.width() / f3) * max) + rectF.centerX()), (int) (((rectF.height() / f3) * max) + rectF.centerY()));
                        float f10 = 1.0f - ((1.0f - t7aVar.J) * (1.0f - n8aVar.P));
                        canvas3.save();
                        if (f10 < 1.0f) {
                            canvas3.translate(rect2.left, rect2.top);
                            canvas3.scale(1.0f, f10, 0.0f, 0.0f);
                            canvas3.skew((1.0f - f10) * (1.0f - ((n8aVar.Q * f3) / 8.0f)), 0.0f);
                            canvas3.translate(-rect2.left, -rect2.top);
                        }
                        canvas3.clipRect(0.0f, 0.0f, getWidth(), (t7aVar.J * am.M(45.0f)) + t7aVar.G);
                        drawable2.setBounds(rect2);
                        drawable2.draw(canvas3);
                        canvas3.restore();
                        int i7 = n8aVar.Q;
                        if (i7 == 0) {
                            rect2.offset(am.M(f10 * 8.0f), 0);
                        } else if (i7 == 1) {
                            rect2.offset(am.M(f10 * 4.0f), 0);
                        } else if (i7 == 6) {
                            rect2.offset(-am.M(f10 * (-4.0f)), 0);
                        } else if (i7 == 7) {
                            rect2.offset(am.M(f10 * (-8.0f)), 0);
                        }
                        xs5Var = null;
                        canvas3.saveLayerAlpha(rect2.left, rect2.top, rect2.right, rect2.bottom, (int) ((1.0f - t7aVar.J) * f2), 31);
                        canvas3 = canvas3;
                        canvas3.clipRect(rect2);
                        canvas3.translate((int) (e9aVar.b0.getX() + e9aVar.p0.getX() + t7aVar.E), e9aVar.b0.getY() + ((int) e9aVar.p0.getY()) + t7aVar.F);
                        e9aVar.p0.draw(canvas3);
                        canvas3.restore();
                    } else {
                        xs5Var = null;
                        if (n8aVar.s && (imageReceiver = n8aVar.h) != null) {
                            imageReceiver.setAlpha(1.0f - t7aVar.J);
                            n8aVar.h.j0(rect);
                            n8aVar.h.h(canvas3, null);
                        }
                    }
                } else {
                    xs5Var = null;
                }
                if (imageReceiver2 != null) {
                    imageReceiver2.setAlpha(t7aVar.J);
                    imageReceiver2.j0(rect);
                    imageReceiver2.h(canvas3, xs5Var);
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
                    for (md4 md4Var : ((ms7) this.b).Z) {
                        md4Var.a.e();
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
                for (md4 md4Var : ((ms7) obj).Z) {
                    md4Var.a.e();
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
                    ((a2a) obj).onBackPressed();
                    return true;
                }
                return super.dispatchKeyEventPreIme(keyEvent);
            case 19:
            default:
                return super.dispatchKeyEventPreIme(keyEvent);
            case 20:
                if (keyEvent != null && keyEvent.getKeyCode() == 4 && keyEvent.getAction() == 1) {
                    ((z5a) obj).dismiss();
                    return true;
                }
                return super.dispatchKeyEventPreIme(keyEvent);
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        ypa[] ypaVarArr;
        ypa ypaVar;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 4:
                zr6 zr6Var = (zr6) obj;
                yr6 yr6Var = zr6Var.S;
                if (yr6Var != null && (ypaVar = (ypaVarArr = yr6Var.n0)[0]) != null && ypaVar.h.getFastScroll() != null && ypaVarArr[0].h.getFastScroll().n) {
                    return zr6Var.S.K(motionEvent);
                }
                yr6 yr6Var2 = zr6Var.S;
                if (yr6Var2 != null && yr6Var2.B(motionEvent)) {
                    return true;
                }
                return super.dispatchTouchEvent(motionEvent);
            case 5:
                ms7 ms7Var = (ms7) obj;
                for (md4 md4Var : ms7Var.Z) {
                    md4Var.a.e();
                }
                ms7Var.b0.d(motionEvent.getDownTime());
                return super.dispatchTouchEvent(motionEvent);
            case 25:
                vsa vsaVar = (vsa) obj;
                if (motionEvent.getActionMasked() == 0 && (vsaVar.e0 || motionEvent.getY() >= vsaVar.b0)) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            case 27:
                if (((t7b) obj).u0) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override
    public final boolean drawChild(android.graphics.Canvas r10, android.view.View r11, long r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u76.drawChild(android.graphics.Canvas, android.view.View, long):boolean");
    }

    @Override
    public final void onAttachedToWindow() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 3:
                super.onAttachedToWindow();
                am.g3(((zp6) obj).r0, 500L);
                return;
            case 21:
                super.onAttachedToWindow();
                ImageReceiver imageReceiver = ((t7a) obj).b;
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
                am.r(((zp6) obj).r0);
                return;
            case 21:
                super.onDetachedFromWindow();
                ImageReceiver imageReceiver = ((t7a) obj).b;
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
        u76 u76Var;
        nt6 nt6Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 10:
                hh8 hh8Var = (hh8) obj;
                Rect rect = hh8Var.G0;
                Rect rect2 = hh8Var.F0;
                Paint paint = hh8Var.H0;
                wua wuaVar = hh8Var.x0;
                Bitmap bitmap = hh8Var.C0;
                if (hh8Var.B0 != null) {
                    canvas.save();
                    float d = hh8Var.w0.d(hh8Var.v0);
                    canvas.scale(1.0f - (d * 2.0f), 1.0f, wuaVar.a / 2.0f, 0.0f);
                    canvas.skew(0.0f, ah4.z(1.0f, d, d * 4.0f, 0.25f));
                    float d2 = hh8Var.A0.d(hh8Var.z0);
                    if (!hh8Var.z0) {
                        canvas.save();
                        paint.setAlpha((int) ((1.0f - d2) * 255.0f));
                        if (bitmap != null) {
                            canvas.translate(u76Var.getWidth() / 2.0f, u76Var.getHeight() / 2.0f);
                            canvas.rotate(hh8Var.y0);
                            float max = Math.max(wuaVar.a / bitmap.getWidth(), wuaVar.b / bitmap.getHeight());
                            canvas.scale(max, max);
                            if (hh8Var.J0 != null) {
                                canvas.rotate(-hh8Var.getOrientation());
                                int contentWidth = hh8Var.getContentWidth();
                                int contentHeight = hh8Var.getContentHeight();
                                if (((hh8Var.getOrientation() + hh8Var.J0.k) / 90) % 2 == 1) {
                                    contentWidth = hh8Var.getContentHeight();
                                    contentHeight = hh8Var.getContentWidth();
                                }
                                nt6 nt6Var2 = hh8Var.J0;
                                float f = nt6Var2.e;
                                float f2 = nt6Var2.f;
                                float f3 = contentWidth;
                                float f4 = contentHeight;
                                canvas.clipRect(((-contentWidth) * f) / 2.0f, ((-contentHeight) * f2) / 2.0f, (f * f3) / 2.0f, (f2 * f4) / 2.0f);
                                float f5 = hh8Var.J0.c;
                                canvas.scale(f5, f5);
                                nt6 nt6Var3 = hh8Var.J0;
                                canvas.translate(nt6Var3.a * f3, nt6Var3.b * f4);
                                canvas.rotate(hh8Var.J0.d + nt6Var.k);
                                if (hh8Var.J0.l) {
                                    canvas.scale(-1.0f, 1.0f);
                                }
                                canvas.rotate(hh8Var.getOrientation());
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
                bsa bsaVar = (bsa) obj;
                Drawable drawable = bsaVar.j1;
                drawable.setBounds(0, bsaVar.l1 - bsaVar.r0, getMeasuredWidth(), getMeasuredHeight());
                drawable.draw(canvas);
                return;
            case 28:
                dcb dcbVar = (dcb) obj;
                ImageReceiver imageReceiver = dcbVar.z0;
                wua wuaVar2 = dcbVar.x0;
                if (dcbVar.y0 != null) {
                    canvas.save();
                    float d3 = dcbVar.w0.d(dcbVar.v0);
                    canvas.scale(1.0f - (d3 * 2.0f), 1.0f, wuaVar2.a / 2.0f, 0.0f);
                    canvas.skew(0.0f, ah4.z(1.0f, d3, 4.0f * d3, 0.25f));
                    imageReceiver.i0(0.0f, 0.0f, (int) wuaVar2.a, (int) wuaVar2.b);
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
                accessibilityNodeInfo.setText(jh6.G(((hf8) obj).b.size(), "AccDescrSendPhotos", new Object[0]));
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
                accessibilityNodeInfo.setText(jh6.G(((vg8) obj).b.size(), "AccDescrSendPhotos", new Object[0]));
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
                bsa bsaVar = (bsa) obj;
                if (motionEvent.getAction() == 0 && bsaVar.l1 != 0 && motionEvent.getY() < bsaVar.l1) {
                    bsaVar.dismiss();
                    return true;
                }
                return super.onInterceptTouchEvent(motionEvent);
            default:
                return super.onInterceptTouchEvent(motionEvent);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        hva[] hvaVarArr;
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
                nn6 nn6Var = (nn6) obj;
                for (hva hvaVar : nn6Var.b) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) hvaVar.getLayoutParams();
                    int M2 = am.M(16.0f) + getHeight();
                    if (!hvaVar.a() && nn6Var.c.getVisibility() == 0) {
                        M2 += am.M(230.0f);
                    }
                    hvaVar.layout(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, getWidth() - marginLayoutParams.rightMargin, M2);
                }
                return;
            case 2:
                super.onLayout(z, i, i2, i3, i4);
                bp6 bp6Var = (bp6) obj;
                bp6Var.m0();
                bp6Var.k0();
                bp6Var.g0();
                return;
            case 18:
                super.onLayout(z, i, i2, i3, i4);
                a2a a2aVar = (a2a) obj;
                u76 u76Var = a2aVar.s;
                bva bvaVar = a2aVar.w;
                Drawable drawable = a2aVar.F;
                if (drawable != null) {
                    Rect bounds = drawable.getBounds();
                    if (a2aVar.y != null) {
                        float f2 = a2aVar.I;
                        float f3 = bounds.left + f2;
                        float f4 = bounds.right + f2;
                        float f5 = a2aVar.J;
                        float f6 = bounds.top + f5;
                        float f7 = bounds.bottom + f5;
                        if (!a2aVar.M) {
                            int i7 = ((f4 - frameLayout.getMeasuredWidth()) > am.M(8.0f) ? 1 : ((f4 - frameLayout.getMeasuredWidth()) == am.M(8.0f) ? 0 : -1));
                            ViewGroup viewGroup = a2aVar.E;
                            if (i7 < 0) {
                                viewGroup.setPivotX(am.M(6.0f));
                                a2aVar.y.setX(Math.min(bvaVar.getWidth() - a2aVar.y.getWidth(), f3 - am.M(10.0f)) - bvaVar.getX());
                                z2 = false;
                                f = 16.0f;
                            } else {
                                viewGroup.setPivotX(viewGroup.getMeasuredWidth() - am.M(6.0f));
                                f = 16.0f;
                                a2aVar.y.setX(Math.max(am.M(8.0f), (am.M(4.0f) + f4) - a2aVar.y.getMeasuredWidth()) - bvaVar.getX());
                                z2 = true;
                            }
                            float x = a2aVar.y.getX();
                            if (z2) {
                                M = ((x + a2aVar.y.getWidth()) - am.M(6.0f)) - f4;
                            } else {
                                M = (x + am.M(10.0f)) - f3;
                            }
                            a2aVar.H = M;
                        } else {
                            f = 16.0f;
                            z2 = false;
                        }
                        if (a2aVar.G != null) {
                            i5 = am.M(21.0f);
                        } else {
                            i5 = 0;
                        }
                        float f8 = f7 + i5;
                        int i8 = ((a2aVar.y.getMeasuredHeight() + f8) > (u76Var.getMeasuredHeight() - am.M(f)) ? 1 : ((a2aVar.y.getMeasuredHeight() + f8) == (u76Var.getMeasuredHeight() - am.M(f)) ? 0 : -1));
                        ViewGroup viewGroup2 = a2aVar.E;
                        if (i8 > 0) {
                            viewGroup2.setPivotY(viewGroup2.getMeasuredHeight() - am.M(6.0f));
                            a2aVar.y.setY(((f6 - am.M(4.0f)) - a2aVar.y.getMeasuredHeight()) - bvaVar.getY());
                            z3 = true;
                        } else {
                            viewGroup2.setPivotY(am.M(6.0f));
                            a2aVar.y.setY(Math.min((u76Var.getHeight() - a2aVar.y.getMeasuredHeight()) - am.M(f), f8) - bvaVar.getY());
                        }
                        uz5 uz5Var = a2aVar.x;
                        uz5Var.O = true;
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = uz5Var.K;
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
                f6a f6aVar = secretMediaViewer.e;
                f6aVar.layout(i6, 0, f6aVar.getMeasuredWidth() + i6, secretMediaViewer.e.getMeasuredHeight());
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
                ((z5a) obj).d();
                return;
            case 21:
                super.onLayout(z, i, i2, i3, i4);
                t7a t7aVar = (t7a) obj;
                Context context = t7aVar.getContext();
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
                    Bitmap bitmap = t7aVar.n;
                    if (bitmap == null || bitmap.getWidth() != decorView.getMeasuredWidth() || t7aVar.n.getHeight() != decorView.getMeasuredHeight()) {
                        t7aVar.f();
                        return;
                    }
                    return;
                }
                return;
            case 24:
                super.onLayout(z, i, i2, i3, i4);
                ((bsa) obj).z0();
                return;
            default:
                super.onLayout(z, i, i2, i3, i4);
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        hva[] hvaVarArr;
        int N0;
        float f;
        float top;
        int measuredHeight;
        xb xbVar;
        int i3;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                super.onMeasure(i, i2);
                int measuredWidth = getMeasuredWidth();
                int measuredHeight2 = getMeasuredHeight();
                nn6 nn6Var = (nn6) obj;
                for (hva hvaVar : nn6Var.b) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) hvaVar.getLayoutParams();
                    int M = am.M(16.0f) + (measuredHeight2 - marginLayoutParams.topMargin);
                    if (!hvaVar.a() && nn6Var.c.getVisibility() == 0) {
                        M += am.M(230.0f);
                    }
                    hvaVar.measure(View.MeasureSpec.makeMeasureSpec((measuredWidth - marginLayoutParams.rightMargin) - marginLayoutParams.leftMargin, 1073741824), View.MeasureSpec.makeMeasureSpec(M, 1073741824));
                }
                return;
            case 5:
                ms7 ms7Var = (ms7) obj;
                int N02 = ms7Var.N0();
                int i4 = 0;
                while (true) {
                    is7[] is7VarArr = ms7Var.b;
                    if (i4 < is7VarArr.length) {
                        is7 is7Var = is7VarArr[i4];
                        if (i4 == 2) {
                            N0 = ms7Var.Q0();
                        } else {
                            N0 = ms7Var.N0() - am.M(9.0f);
                        }
                        int M2 = am.M(48.0f) + N0;
                        hs7 hs7Var = is7Var.g;
                        if (hs7Var != null && hs7Var.getPaddingTop() != M2) {
                            hs7 hs7Var2 = is7Var.g;
                            hs7Var2.setPadding(0, M2, 0, hs7Var2.getPaddingBottom());
                        }
                        bs7 bs7Var = is7Var.i;
                        if (bs7Var != null) {
                            bs7Var.setIndicatorTop(M2);
                        }
                        i4++;
                    } else {
                        ms7Var.g2();
                        cs7 cs7Var = ms7Var.L;
                        if (cs7Var != null && cs7Var.getLayoutParams().height != am.M(8.0f) + N02) {
                            ms7Var.L.getLayoutParams().height = am.M(8.0f) + N02;
                            ms7Var.L.requestLayout();
                        }
                        super.onMeasure(i, i2);
                        return;
                    }
                }
                break;
            case 6:
                sb8 sb8Var = (sb8) obj;
                FrameLayout frameLayout = sb8Var.M;
                if (frameLayout != null) {
                    ((ViewGroup.MarginLayoutParams) frameLayout.getLayoutParams()).height = a.getCurrentActionBarHeight();
                    ((ViewGroup.MarginLayoutParams) sb8Var.M.getLayoutParams()).topMargin = am.m;
                }
                super.onMeasure(i, i2);
                return;
            case 13:
                os8 os8Var = (os8) obj;
                if (os8Var.I0) {
                    os8Var.p1 = View.MeasureSpec.getSize(i);
                } else {
                    os8Var.p1 = (int) (Math.min(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2)) * 0.8f);
                }
                super.onMeasure(i, i2);
                return;
            case 14:
                super.onMeasure(i, i2);
                bt8 bt8Var = (bt8) ((wy0) obj).d;
                pb4 pb4Var = bt8Var.i2;
                if (pb4Var != null) {
                    top = pb4Var.getTop();
                    measuredHeight = bt8Var.i2.getMeasuredHeight();
                } else {
                    View view = bt8Var.s2;
                    if (view != null) {
                        top = view.getTop();
                        measuredHeight = bt8Var.s2.getMeasuredHeight();
                    } else {
                        f = 0.0f;
                        bt8Var.h2.setTranslationY(f - (xbVar.getMeasuredHeight() / 2.0f));
                        return;
                    }
                }
                f = (measuredHeight / 2.0f) + top;
                bt8Var.h2.setTranslationY(f - (xbVar.getMeasuredHeight() / 2.0f));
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
                    if (am.y) {
                        int i5 = am.q.y;
                        if (size2 > i5) {
                            size2 = i5;
                        }
                        size2 += am.m;
                    }
                    size2 -= windowInsets.getSystemWindowInsetBottom();
                    size -= windowInsets.getSystemWindowInsetRight();
                } else {
                    int i6 = am.q.y;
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
                bsa bsaVar = (bsa) obj;
                k3a k3aVar = bsaVar.h1;
                int size3 = View.MeasureSpec.getSize(i2) - am.m;
                getMeasuredWidth();
                int y = gp9.y(54.0f, dj6.g(), gp9.w(56.0f, am.M(56.0f), 1));
                int i7 = size3 / 5;
                if (y < i7 * 3) {
                    i3 = am.M(8.0f);
                } else {
                    i3 = i7 << 1;
                    if (y < size3) {
                        i3 -= size3 - y;
                    }
                }
                if (k3aVar.getPaddingTop() != i3) {
                    bsaVar.m1 = true;
                    k3aVar.setPadding(0, i3, 0, am.M(8.0f));
                    bsaVar.m1 = false;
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
                a2a a2aVar = (a2a) this.b;
                em0.d(a2aVar.h, a2aVar.s);
                ViewGroup viewGroup = a2aVar.E;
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
                ((psc) obj).U.onTouchEvent(motionEvent);
                return super.onTouchEvent(motionEvent);
            case 24:
                if (((bsa) obj).I || !super.onTouchEvent(motionEvent)) {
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
                ye9 ye9Var = (ye9) obj;
                super.requestLayout();
                try {
                    measure(View.MeasureSpec.makeMeasureSpec(ye9Var.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(ye9Var.getMeasuredHeight(), 1073741824));
                    layout(0, 0, ye9Var.c1.getMeasuredWidth(), ye9Var.c1.getMeasuredHeight());
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 24:
                if (!((bsa) obj).m1) {
                    super.requestLayout();
                    return;
                }
                return;
            case 29:
                if (!((adb) obj).W1) {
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
                ((mja) obj).q0();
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
                n1b n1bVar = ((d3b) obj).V1;
                if (n1bVar != null && n1bVar.getVisibility() == 0) {
                    n1bVar.invalidate();
                    return;
                }
                return;
            default:
                super.setTranslationY(f);
                return;
        }
    }

    public u76(dcb dcbVar, Context context) {
        super(context);
        this.a = (byte) 28;
        this.b = dcbVar;
        setWillNotDraw(false);
    }

    public u76(hh8 hh8Var, Context context) {
        super(context);
        this.a = (byte) 10;
        this.b = hh8Var;
        setWillNotDraw(false);
    }

    public u76(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }

    private final void a(Configuration configuration) {
    }
}
