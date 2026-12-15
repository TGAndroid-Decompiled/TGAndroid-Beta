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
public final class q86 extends FrameLayout {
    public final byte a;
    public final Object b;

    public q86(eua euaVar, Context context) {
        super(context);
        this.a = (byte) 25;
        this.b = euaVar;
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
        st5 st5Var;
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
                wp6 wp6Var = (wp6) obj;
                int i4 = vxb.U6;
                int themedColor = wp6Var.getThemedColor(i4);
                int i5 = vxb.X5;
                int themedColor2 = wp6Var.getThemedColor(i5);
                hsc hscVar = wp6Var.c;
                if (hscVar != null) {
                    f = hscVar.o(wp6Var.w ? 1 : 0);
                } else {
                    f = 1.0f;
                }
                int f5 = hp2.f(f, themedColor, themedColor2);
                int i6 = wp6Var.Q;
                if (i6 != 0) {
                    canvas3.drawRect(0.0f, 0.0f, i6, getHeight(), vxb.j0(f5));
                }
                if (wp6Var.R != 0) {
                    canvas.drawRect(getWidth() - wp6Var.R, 0.0f, getWidth(), getHeight(), vxb.j0(f5));
                }
                super.dispatchDraw(canvas);
                wp6Var.e0();
                g55 g55Var = wp6Var.W;
                int themedColor3 = wp6Var.getThemedColor(i4);
                int themedColor4 = wp6Var.getThemedColor(i5);
                hsc hscVar2 = wp6Var.c;
                if (hscVar2 != null) {
                    f4 = hscVar2.o(wp6Var.w ? 1 : 0);
                }
                g55Var.a(hp2.f(f4, themedColor3, themedColor4));
                tp6 tp6Var = wp6Var.L;
                if (tp6Var != null) {
                    tp6Var.invalidate();
                    return;
                }
                return;
            case 18:
                g3a g3aVar = (g3a) obj;
                if (g3aVar.r > 0.0f && g3aVar.e != null) {
                    g3aVar.f.reset();
                    float width = getWidth() / g3aVar.c.getWidth();
                    g3aVar.f.postScale(width, width);
                    g3aVar.d.setLocalMatrix(g3aVar.f);
                    g3aVar.e.setAlpha((int) (g3aVar.r * 255.0f));
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), g3aVar.e);
                } else {
                    canvas2 = canvas;
                }
                super.dispatchDraw(canvas);
                Drawable drawable = g3aVar.F;
                if (drawable != null) {
                    drawable.setAlpha((int) (g3aVar.r * 255.0f));
                    canvas2.save();
                    float f6 = g3aVar.I;
                    float f7 = g3aVar.H;
                    float f8 = g3aVar.r;
                    canvas2.translate((f7 * f8) + f6, (0.0f * f8) + g3aVar.J);
                    float U1 = bm.U1(bm.U1(Math.min(g3aVar.K, g3aVar.L), Math.max(g3aVar.K, g3aVar.L), 0.75f), 1.0f, g3aVar.r);
                    canvas2.scale(U1, U1, ((g3aVar.F.getBounds().width() / 2.0f) * g3aVar.K) + (-g3aVar.I) + g3aVar.F.getBounds().left, ((g3aVar.F.getBounds().height() / 2.0f) * g3aVar.L) + (-g3aVar.J) + g3aVar.F.getBounds().top);
                    rm0 rm0Var = g3aVar.G;
                    if (rm0Var != null) {
                        rm0Var.setAlpha((int) (g3aVar.r * 255.0f));
                        g3aVar.G.draw(canvas2);
                    }
                    g3aVar.F.draw(canvas2);
                    canvas2.restore();
                    return;
                }
                return;
            case 20:
                d7a d7aVar = (d7a) obj;
                if (d7aVar.s > 0.0f && d7aVar.n != null) {
                    d7aVar.r.reset();
                    float width2 = getWidth() / d7aVar.f.getWidth();
                    d7aVar.r.postScale(width2, width2);
                    d7aVar.h.setLocalMatrix(d7aVar.r);
                    d7aVar.n.setAlpha((int) (d7aVar.s * 255.0f));
                    canvas3.drawRect(0.0f, 0.0f, getWidth(), getHeight(), d7aVar.n);
                }
                if (d7aVar.X && (yd2Var = d7aVar.P) != null) {
                    yd2Var.setVisibility(4);
                    d7aVar.X = false;
                }
                super.dispatchDraw(canvas);
                return;
            case 21:
                x8a x8aVar = (x8a) obj;
                ImageReceiver imageReceiver2 = x8aVar.b;
                Rect rect = x8aVar.e;
                jaa jaaVar = x8aVar.Q;
                r9a r9aVar = x8aVar.a;
                if (x8aVar.n != null && x8aVar.r != null) {
                    canvas3.save();
                    canvas3.scale(12.0f, 12.0f);
                    x8aVar.r.setAlpha((int) (x8aVar.J * 255.0f));
                    canvas3.drawBitmap(x8aVar.n, 0.0f, 0.0f, x8aVar.r);
                    canvas3.restore();
                }
                super.dispatchDraw(canvas);
                if (r9aVar != null) {
                    Drawable drawable2 = r9aVar.F;
                    if (drawable2 != null) {
                        if (x8aVar.y) {
                            f3 = 2.0f;
                            f2 = 255.0f;
                            drawable2.setColorFilter(new PorterDuffColorFilter(hp2.f(x8aVar.J, jaaVar.o1, jaaVar.g1), PorterDuff.Mode.MULTIPLY));
                        } else {
                            f2 = 255.0f;
                            f3 = 2.0f;
                            drawable2.setColorFilter(jaaVar.l1);
                        }
                        drawable2.setAlpha((int) ((1.0f - x8aVar.J) * f2));
                        RectF rectF = bm.P;
                        rectF.set(rect);
                        float f9 = r9aVar.O;
                        if (f9 == 0.0f && r9aVar.T <= 0.0f) {
                            max = 1.0f;
                        } else {
                            max = (((1.0f - Math.max(r9aVar.T * 0.8f, f9)) * 0.2f) + 0.8f) * 1.0f;
                        }
                        Rect rect2 = bm.Q;
                        rect2.set((int) (rectF.centerX() - ((rectF.width() / f3) * max)), (int) (rectF.centerY() - ((rectF.height() / f3) * max)), (int) (((rectF.width() / f3) * max) + rectF.centerX()), (int) (((rectF.height() / f3) * max) + rectF.centerY()));
                        float f10 = 1.0f - ((1.0f - x8aVar.J) * (1.0f - r9aVar.P));
                        canvas3.save();
                        if (f10 < 1.0f) {
                            canvas3.translate(rect2.left, rect2.top);
                            canvas3.scale(1.0f, f10, 0.0f, 0.0f);
                            canvas3.skew((1.0f - f10) * (1.0f - ((r9aVar.Q * f3) / 8.0f)), 0.0f);
                            canvas3.translate(-rect2.left, -rect2.top);
                        }
                        canvas3.clipRect(0.0f, 0.0f, getWidth(), (x8aVar.J * bm.M(45.0f)) + x8aVar.G);
                        drawable2.setBounds(rect2);
                        drawable2.draw(canvas3);
                        canvas3.restore();
                        int i7 = r9aVar.Q;
                        if (i7 == 0) {
                            rect2.offset(bm.M(f10 * 8.0f), 0);
                        } else if (i7 == 1) {
                            rect2.offset(bm.M(f10 * 4.0f), 0);
                        } else if (i7 == 6) {
                            rect2.offset(-bm.M(f10 * (-4.0f)), 0);
                        } else if (i7 == 7) {
                            rect2.offset(bm.M(f10 * (-8.0f)), 0);
                        }
                        st5Var = null;
                        canvas3.saveLayerAlpha(rect2.left, rect2.top, rect2.right, rect2.bottom, (int) ((1.0f - x8aVar.J) * f2), 31);
                        canvas3 = canvas3;
                        canvas3.clipRect(rect2);
                        canvas3.translate((int) (jaaVar.b0.getX() + jaaVar.p0.getX() + x8aVar.E), jaaVar.b0.getY() + ((int) jaaVar.p0.getY()) + x8aVar.F);
                        jaaVar.p0.draw(canvas3);
                        canvas3.restore();
                    } else {
                        st5Var = null;
                        if (r9aVar.s && (imageReceiver = r9aVar.h) != null) {
                            imageReceiver.setAlpha(1.0f - x8aVar.J);
                            r9aVar.h.j0(rect);
                            r9aVar.h.h(canvas3, null);
                        }
                    }
                } else {
                    st5Var = null;
                }
                if (imageReceiver2 != null) {
                    imageReceiver2.setAlpha(x8aVar.J);
                    imageReceiver2.j0(rect);
                    imageReceiver2.h(canvas3, st5Var);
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
                    for (ae4 ae4Var : ((jt7) this.b).Z) {
                        ae4Var.a.e();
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
                for (ae4 ae4Var : ((jt7) obj).Z) {
                    ae4Var.a.e();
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
                    ((g3a) obj).onBackPressed();
                    return true;
                }
                return super.dispatchKeyEventPreIme(keyEvent);
            case 19:
            default:
                return super.dispatchKeyEventPreIme(keyEvent);
            case 20:
                if (keyEvent != null && keyEvent.getKeyCode() == 4 && keyEvent.getAction() == 1) {
                    ((d7a) obj).dismiss();
                    return true;
                }
                return super.dispatchKeyEventPreIme(keyEvent);
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        gra[] graVarArr;
        gra graVar;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 4:
                us6 us6Var = (us6) obj;
                ts6 ts6Var = us6Var.S;
                if (ts6Var != null && (graVar = (graVarArr = ts6Var.n0)[0]) != null && graVar.h.getFastScroll() != null && graVarArr[0].h.getFastScroll().n) {
                    return us6Var.S.K(motionEvent);
                }
                ts6 ts6Var2 = us6Var.S;
                if (ts6Var2 != null && ts6Var2.B(motionEvent)) {
                    return true;
                }
                return super.dispatchTouchEvent(motionEvent);
            case 5:
                jt7 jt7Var = (jt7) obj;
                for (ae4 ae4Var : jt7Var.Z) {
                    ae4Var.a.e();
                }
                jt7Var.b0.d(motionEvent.getDownTime());
                return super.dispatchTouchEvent(motionEvent);
            case 25:
                eua euaVar = (eua) obj;
                if (motionEvent.getActionMasked() == 0 && (euaVar.e0 || motionEvent.getY() >= euaVar.b0)) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            case 27:
                if (((g9b) obj).u0) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override
    public final boolean drawChild(android.graphics.Canvas r10, android.view.View r11, long r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q86.drawChild(android.graphics.Canvas, android.view.View, long):boolean");
    }

    @Override
    public final void onAttachedToWindow() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 3:
                super.onAttachedToWindow();
                bm.g3(((tq6) obj).r0, 500L);
                return;
            case 21:
                super.onAttachedToWindow();
                ImageReceiver imageReceiver = ((x8a) obj).b;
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
                bm.r(((tq6) obj).r0);
                return;
            case 21:
                super.onDetachedFromWindow();
                ImageReceiver imageReceiver = ((x8a) obj).b;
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
        q86 q86Var;
        iu6 iu6Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 10:
                ii8 ii8Var = (ii8) obj;
                Rect rect = ii8Var.G0;
                Rect rect2 = ii8Var.F0;
                Paint paint = ii8Var.H0;
                ewa ewaVar = ii8Var.x0;
                Bitmap bitmap = ii8Var.C0;
                if (ii8Var.B0 != null) {
                    canvas.save();
                    float d = ii8Var.w0.d(ii8Var.v0);
                    canvas.scale(1.0f - (d * 2.0f), 1.0f, ewaVar.a / 2.0f, 0.0f);
                    canvas.skew(0.0f, go4.y(1.0f, d, d * 4.0f, 0.25f));
                    float d2 = ii8Var.A0.d(ii8Var.z0);
                    if (!ii8Var.z0) {
                        canvas.save();
                        paint.setAlpha((int) ((1.0f - d2) * 255.0f));
                        if (bitmap != null) {
                            canvas.translate(q86Var.getWidth() / 2.0f, q86Var.getHeight() / 2.0f);
                            canvas.rotate(ii8Var.y0);
                            float max = Math.max(ewaVar.a / bitmap.getWidth(), ewaVar.b / bitmap.getHeight());
                            canvas.scale(max, max);
                            if (ii8Var.J0 != null) {
                                canvas.rotate(-ii8Var.getOrientation());
                                int contentWidth = ii8Var.getContentWidth();
                                int contentHeight = ii8Var.getContentHeight();
                                if (((ii8Var.getOrientation() + ii8Var.J0.k) / 90) % 2 == 1) {
                                    contentWidth = ii8Var.getContentHeight();
                                    contentHeight = ii8Var.getContentWidth();
                                }
                                iu6 iu6Var2 = ii8Var.J0;
                                float f = iu6Var2.e;
                                float f2 = iu6Var2.f;
                                float f3 = contentWidth;
                                float f4 = contentHeight;
                                canvas.clipRect(((-contentWidth) * f) / 2.0f, ((-contentHeight) * f2) / 2.0f, (f * f3) / 2.0f, (f2 * f4) / 2.0f);
                                float f5 = ii8Var.J0.c;
                                canvas.scale(f5, f5);
                                iu6 iu6Var3 = ii8Var.J0;
                                canvas.translate(iu6Var3.a * f3, iu6Var3.b * f4);
                                canvas.rotate(ii8Var.J0.d + iu6Var.k);
                                if (ii8Var.J0.l) {
                                    canvas.scale(-1.0f, 1.0f);
                                }
                                canvas.rotate(ii8Var.getOrientation());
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
                kta ktaVar = (kta) obj;
                Drawable drawable = ktaVar.j1;
                drawable.setBounds(0, ktaVar.l1 - ktaVar.r0, getMeasuredWidth(), getMeasuredHeight());
                drawable.draw(canvas);
                return;
            case 28:
                qdb qdbVar = (qdb) obj;
                ImageReceiver imageReceiver = qdbVar.z0;
                ewa ewaVar2 = qdbVar.x0;
                if (qdbVar.y0 != null) {
                    canvas.save();
                    float d3 = qdbVar.w0.d(qdbVar.v0);
                    canvas.scale(1.0f - (d3 * 2.0f), 1.0f, ewaVar2.a / 2.0f, 0.0f);
                    canvas.skew(0.0f, go4.y(1.0f, d3, 4.0f * d3, 0.25f));
                    imageReceiver.i0(0.0f, 0.0f, (int) ewaVar2.a, (int) ewaVar2.b);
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
                accessibilityNodeInfo.setText(fi6.G(((jg8) obj).b.size(), "AccDescrSendPhotos", new Object[0]));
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
                accessibilityNodeInfo.setText(fi6.G(((wh8) obj).b.size(), "AccDescrSendPhotos", new Object[0]));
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
                kta ktaVar = (kta) obj;
                if (motionEvent.getAction() == 0 && ktaVar.l1 != 0 && motionEvent.getY() < ktaVar.l1) {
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
        pwa[] pwaVarArr;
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
                io6 io6Var = (io6) obj;
                for (pwa pwaVar : io6Var.b) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) pwaVar.getLayoutParams();
                    int M2 = bm.M(16.0f) + getHeight();
                    if (!pwaVar.a() && io6Var.c.getVisibility() == 0) {
                        M2 += bm.M(230.0f);
                    }
                    pwaVar.layout(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, getWidth() - marginLayoutParams.rightMargin, M2);
                }
                return;
            case 2:
                super.onLayout(z, i, i2, i3, i4);
                wp6 wp6Var = (wp6) obj;
                wp6Var.m0();
                wp6Var.k0();
                wp6Var.g0();
                return;
            case 18:
                super.onLayout(z, i, i2, i3, i4);
                g3a g3aVar = (g3a) obj;
                q86 q86Var = g3aVar.s;
                jwa jwaVar = g3aVar.w;
                Drawable drawable = g3aVar.F;
                if (drawable != null) {
                    Rect bounds = drawable.getBounds();
                    if (g3aVar.y != null) {
                        float f2 = g3aVar.I;
                        float f3 = bounds.left + f2;
                        float f4 = bounds.right + f2;
                        float f5 = g3aVar.J;
                        float f6 = bounds.top + f5;
                        float f7 = bounds.bottom + f5;
                        if (!g3aVar.M) {
                            int i7 = ((f4 - frameLayout.getMeasuredWidth()) > bm.M(8.0f) ? 1 : ((f4 - frameLayout.getMeasuredWidth()) == bm.M(8.0f) ? 0 : -1));
                            ViewGroup viewGroup = g3aVar.E;
                            if (i7 < 0) {
                                viewGroup.setPivotX(bm.M(6.0f));
                                g3aVar.y.setX(Math.min(jwaVar.getWidth() - g3aVar.y.getWidth(), f3 - bm.M(10.0f)) - jwaVar.getX());
                                z2 = false;
                                f = 16.0f;
                            } else {
                                viewGroup.setPivotX(viewGroup.getMeasuredWidth() - bm.M(6.0f));
                                f = 16.0f;
                                g3aVar.y.setX(Math.max(bm.M(8.0f), (bm.M(4.0f) + f4) - g3aVar.y.getMeasuredWidth()) - jwaVar.getX());
                                z2 = true;
                            }
                            float x = g3aVar.y.getX();
                            if (z2) {
                                M = ((x + g3aVar.y.getWidth()) - bm.M(6.0f)) - f4;
                            } else {
                                M = (x + bm.M(10.0f)) - f3;
                            }
                            g3aVar.H = M;
                        } else {
                            f = 16.0f;
                            z2 = false;
                        }
                        if (g3aVar.G != null) {
                            i5 = bm.M(21.0f);
                        } else {
                            i5 = 0;
                        }
                        float f8 = f7 + i5;
                        int i8 = ((g3aVar.y.getMeasuredHeight() + f8) > (q86Var.getMeasuredHeight() - bm.M(f)) ? 1 : ((g3aVar.y.getMeasuredHeight() + f8) == (q86Var.getMeasuredHeight() - bm.M(f)) ? 0 : -1));
                        ViewGroup viewGroup2 = g3aVar.E;
                        if (i8 > 0) {
                            viewGroup2.setPivotY(viewGroup2.getMeasuredHeight() - bm.M(6.0f));
                            g3aVar.y.setY(((f6 - bm.M(4.0f)) - g3aVar.y.getMeasuredHeight()) - jwaVar.getY());
                            z3 = true;
                        } else {
                            viewGroup2.setPivotY(bm.M(6.0f));
                            g3aVar.y.setY(Math.min((q86Var.getHeight() - g3aVar.y.getMeasuredHeight()) - bm.M(f), f8) - jwaVar.getY());
                        }
                        q06 q06Var = g3aVar.x;
                        q06Var.O = true;
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = q06Var.K;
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
                j7a j7aVar = secretMediaViewer.e;
                j7aVar.layout(i6, 0, j7aVar.getMeasuredWidth() + i6, secretMediaViewer.e.getMeasuredHeight());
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
                ((d7a) obj).d();
                return;
            case 21:
                super.onLayout(z, i, i2, i3, i4);
                x8a x8aVar = (x8a) obj;
                Context context = x8aVar.getContext();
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
                    Bitmap bitmap = x8aVar.n;
                    if (bitmap == null || bitmap.getWidth() != decorView.getMeasuredWidth() || x8aVar.n.getHeight() != decorView.getMeasuredHeight()) {
                        x8aVar.f();
                        return;
                    }
                    return;
                }
                return;
            case 24:
                super.onLayout(z, i, i2, i3, i4);
                ((kta) obj).z0();
                return;
            default:
                super.onLayout(z, i, i2, i3, i4);
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        pwa[] pwaVarArr;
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
                io6 io6Var = (io6) obj;
                for (pwa pwaVar : io6Var.b) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) pwaVar.getLayoutParams();
                    int M = bm.M(16.0f) + (measuredHeight2 - marginLayoutParams.topMargin);
                    if (!pwaVar.a() && io6Var.c.getVisibility() == 0) {
                        M += bm.M(230.0f);
                    }
                    pwaVar.measure(View.MeasureSpec.makeMeasureSpec((measuredWidth - marginLayoutParams.rightMargin) - marginLayoutParams.leftMargin, 1073741824), View.MeasureSpec.makeMeasureSpec(M, 1073741824));
                }
                return;
            case 5:
                jt7 jt7Var = (jt7) obj;
                int N02 = jt7Var.N0();
                int i4 = 0;
                while (true) {
                    ft7[] ft7VarArr = jt7Var.b;
                    if (i4 < ft7VarArr.length) {
                        ft7 ft7Var = ft7VarArr[i4];
                        if (i4 == 2) {
                            N0 = jt7Var.Q0();
                        } else {
                            N0 = jt7Var.N0() - bm.M(9.0f);
                        }
                        int M2 = bm.M(48.0f) + N0;
                        et7 et7Var = ft7Var.g;
                        if (et7Var != null && et7Var.getPaddingTop() != M2) {
                            et7 et7Var2 = ft7Var.g;
                            et7Var2.setPadding(0, M2, 0, et7Var2.getPaddingBottom());
                        }
                        ys7 ys7Var = ft7Var.i;
                        if (ys7Var != null) {
                            ys7Var.setIndicatorTop(M2);
                        }
                        i4++;
                    } else {
                        jt7Var.f2();
                        zs7 zs7Var = jt7Var.L;
                        if (zs7Var != null && zs7Var.getLayoutParams().height != bm.M(8.0f) + N02) {
                            jt7Var.L.getLayoutParams().height = bm.M(8.0f) + N02;
                            jt7Var.L.requestLayout();
                        }
                        super.onMeasure(i, i2);
                        return;
                    }
                }
                break;
            case 6:
                uc8 uc8Var = (uc8) obj;
                FrameLayout frameLayout = uc8Var.M;
                if (frameLayout != null) {
                    ((ViewGroup.MarginLayoutParams) frameLayout.getLayoutParams()).height = a.getCurrentActionBarHeight();
                    ((ViewGroup.MarginLayoutParams) uc8Var.M.getLayoutParams()).topMargin = bm.m;
                }
                super.onMeasure(i, i2);
                return;
            case 13:
                ot8 ot8Var = (ot8) obj;
                if (ot8Var.I0) {
                    ot8Var.p1 = View.MeasureSpec.getSize(i);
                } else {
                    ot8Var.p1 = (int) (Math.min(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2)) * 0.8f);
                }
                super.onMeasure(i, i2);
                return;
            case 14:
                super.onMeasure(i, i2);
                bu8 bu8Var = (bu8) ((wy0) obj).d;
                dc4 dc4Var = bu8Var.i2;
                if (dc4Var != null) {
                    top = dc4Var.getTop();
                    measuredHeight = bu8Var.i2.getMeasuredHeight();
                } else {
                    View view = bu8Var.s2;
                    if (view != null) {
                        top = view.getTop();
                        measuredHeight = bu8Var.s2.getMeasuredHeight();
                    } else {
                        f = 0.0f;
                        bu8Var.h2.setTranslationY(f - (ybVar.getMeasuredHeight() / 2.0f));
                        return;
                    }
                }
                f = (measuredHeight / 2.0f) + top;
                bu8Var.h2.setTranslationY(f - (ybVar.getMeasuredHeight() / 2.0f));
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
                kta ktaVar = (kta) obj;
                tc9 tc9Var = ktaVar.h1;
                int size3 = View.MeasureSpec.getSize(i2) - bm.m;
                getMeasuredWidth();
                int x = ms9.x(54.0f, zj6.g(), ms9.v(56.0f, bm.M(56.0f), 1));
                int i7 = size3 / 5;
                if (x < i7 * 3) {
                    i3 = bm.M(8.0f);
                } else {
                    i3 = i7 << 1;
                    if (x < size3) {
                        i3 -= size3 - x;
                    }
                }
                if (tc9Var.getPaddingTop() != i3) {
                    ktaVar.m1 = true;
                    tc9Var.setPadding(0, i3, 0, bm.M(8.0f));
                    ktaVar.m1 = false;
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
                g3a g3aVar = (g3a) this.b;
                em0.d(g3aVar.h, g3aVar.s);
                ViewGroup viewGroup = g3aVar.E;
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
                ((iuc) obj).U.onTouchEvent(motionEvent);
                return super.onTouchEvent(motionEvent);
            case 24:
                if (((kta) obj).I || !super.onTouchEvent(motionEvent)) {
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
                ag9 ag9Var = (ag9) obj;
                super.requestLayout();
                try {
                    measure(View.MeasureSpec.makeMeasureSpec(ag9Var.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(ag9Var.getMeasuredHeight(), 1073741824));
                    layout(0, 0, ag9Var.c1.getMeasuredWidth(), ag9Var.c1.getMeasuredHeight());
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 24:
                if (!((kta) obj).m1) {
                    super.requestLayout();
                    return;
                }
                return;
            case 29:
                if (!((meb) obj).W1) {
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
                ((wka) obj).q0();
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
                y2b y2bVar = ((p4b) obj).V1;
                if (y2bVar != null && y2bVar.getVisibility() == 0) {
                    y2bVar.invalidate();
                    return;
                }
                return;
            default:
                super.setTranslationY(f);
                return;
        }
    }

    public q86(qdb qdbVar, Context context) {
        super(context);
        this.a = (byte) 28;
        this.b = qdbVar;
        setWillNotDraw(false);
    }

    public q86(ii8 ii8Var, Context context) {
        super(context);
        this.a = (byte) 10;
        this.b = ii8Var;
        setWillNotDraw(false);
    }

    public q86(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }

    private final void a(Configuration configuration) {
    }
}
