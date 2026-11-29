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
public final class a46 extends FrameLayout {
    public final byte a;
    public final Object b;

    public a46(rna rnaVar, Context context) {
        super(context);
        this.a = (byte) 25;
        this.b = rnaVar;
        setClipChildren(false);
        setClipToPadding(false);
    }

    @Override
    public final WindowInsets dispatchApplyWindowInsets(WindowInsets windowInsets) {
        switch (this.a) {
            case 0:
                Typeface typeface = hm.a;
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
        bd2 bd2Var;
        gp5 gp5Var;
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
                fl6 fl6Var = (fl6) obj;
                int i4 = brb.a7;
                int themedColor = fl6Var.getThemedColor(i4);
                int i5 = brb.d6;
                int themedColor2 = fl6Var.getThemedColor(i5);
                jlc jlcVar = fl6Var.c;
                if (jlcVar != null) {
                    f = jlcVar.p(0);
                } else {
                    f = 1.0f;
                }
                int f5 = co2.f(f, themedColor, themedColor2);
                int i6 = fl6Var.P;
                if (i6 != 0) {
                    canvas3.drawRect(0.0f, 0.0f, i6, getHeight(), brb.l0(f5));
                }
                if (fl6Var.Q != 0) {
                    canvas.drawRect(getWidth() - fl6Var.Q, 0.0f, getWidth(), getHeight(), brb.l0(f5));
                }
                super.dispatchDraw(canvas);
                fl6Var.d0();
                h15 h15Var = fl6Var.U;
                int themedColor3 = fl6Var.getThemedColor(i4);
                int themedColor4 = fl6Var.getThemedColor(i5);
                jlc jlcVar2 = fl6Var.c;
                if (jlcVar2 != null) {
                    f4 = jlcVar2.p(0);
                }
                h15Var.a(co2.f(f4, themedColor3, themedColor4));
                cl6 cl6Var = fl6Var.K;
                if (cl6Var != null) {
                    cl6Var.invalidate();
                    return;
                }
                return;
            case 18:
                ex9 ex9Var = (ex9) obj;
                if (ex9Var.r > 0.0f && ex9Var.e != null) {
                    ex9Var.f.reset();
                    float width = getWidth() / ex9Var.c.getWidth();
                    ex9Var.f.postScale(width, width);
                    ex9Var.d.setLocalMatrix(ex9Var.f);
                    ex9Var.e.setAlpha((int) (ex9Var.r * 255.0f));
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), ex9Var.e);
                } else {
                    canvas2 = canvas;
                }
                super.dispatchDraw(canvas);
                Drawable drawable = ex9Var.F;
                if (drawable != null) {
                    drawable.setAlpha((int) (ex9Var.r * 255.0f));
                    canvas2.save();
                    float f6 = ex9Var.I;
                    float f7 = ex9Var.H;
                    float f8 = ex9Var.r;
                    canvas2.translate((f7 * f8) + f6, (0.0f * f8) + ex9Var.J);
                    float R1 = hm.R1(hm.R1(Math.min(ex9Var.K, ex9Var.L), Math.max(ex9Var.K, ex9Var.L), 0.75f), 1.0f, ex9Var.r);
                    canvas2.scale(R1, R1, ((ex9Var.F.getBounds().width() / 2.0f) * ex9Var.K) + (-ex9Var.I) + ex9Var.F.getBounds().left, ((ex9Var.F.getBounds().height() / 2.0f) * ex9Var.L) + (-ex9Var.J) + ex9Var.F.getBounds().top);
                    jm0 jm0Var = ex9Var.G;
                    if (jm0Var != null) {
                        jm0Var.setAlpha((int) (ex9Var.r * 255.0f));
                        ex9Var.G.draw(canvas2);
                    }
                    ex9Var.F.draw(canvas2);
                    canvas2.restore();
                    return;
                }
                return;
            case 20:
                d1a d1aVar = (d1a) obj;
                if (d1aVar.s > 0.0f && d1aVar.n != null) {
                    d1aVar.r.reset();
                    float width2 = getWidth() / d1aVar.f.getWidth();
                    d1aVar.r.postScale(width2, width2);
                    d1aVar.h.setLocalMatrix(d1aVar.r);
                    d1aVar.n.setAlpha((int) (d1aVar.s * 255.0f));
                    canvas3.drawRect(0.0f, 0.0f, getWidth(), getHeight(), d1aVar.n);
                }
                if (d1aVar.X && (bd2Var = d1aVar.P) != null) {
                    bd2Var.setVisibility(4);
                    d1aVar.X = false;
                }
                super.dispatchDraw(canvas);
                return;
            case 21:
                v2a v2aVar = (v2a) obj;
                ImageReceiver imageReceiver2 = v2aVar.b;
                Rect rect = v2aVar.e;
                g4a g4aVar = v2aVar.Q;
                p3a p3aVar = v2aVar.a;
                if (v2aVar.n != null && v2aVar.r != null) {
                    canvas3.save();
                    canvas3.scale(12.0f, 12.0f);
                    v2aVar.r.setAlpha((int) (v2aVar.J * 255.0f));
                    canvas3.drawBitmap(v2aVar.n, 0.0f, 0.0f, v2aVar.r);
                    canvas3.restore();
                }
                super.dispatchDraw(canvas);
                if (p3aVar != null) {
                    Drawable drawable2 = p3aVar.F;
                    if (drawable2 != null) {
                        if (v2aVar.y) {
                            f3 = 2.0f;
                            f2 = 255.0f;
                            drawable2.setColorFilter(new PorterDuffColorFilter(co2.f(v2aVar.J, g4aVar.o1, g4aVar.g1), PorterDuff.Mode.MULTIPLY));
                        } else {
                            f2 = 255.0f;
                            f3 = 2.0f;
                            drawable2.setColorFilter(g4aVar.l1);
                        }
                        drawable2.setAlpha((int) ((1.0f - v2aVar.J) * f2));
                        RectF rectF = hm.P;
                        rectF.set(rect);
                        float f9 = p3aVar.O;
                        if (f9 == 0.0f && p3aVar.T <= 0.0f) {
                            max = 1.0f;
                        } else {
                            max = (((1.0f - Math.max(p3aVar.T * 0.8f, f9)) * 0.2f) + 0.8f) * 1.0f;
                        }
                        Rect rect2 = hm.Q;
                        rect2.set((int) (rectF.centerX() - ((rectF.width() / f3) * max)), (int) (rectF.centerY() - ((rectF.height() / f3) * max)), (int) (((rectF.width() / f3) * max) + rectF.centerX()), (int) (((rectF.height() / f3) * max) + rectF.centerY()));
                        float f10 = 1.0f - ((1.0f - v2aVar.J) * (1.0f - p3aVar.P));
                        canvas3.save();
                        if (f10 < 1.0f) {
                            canvas3.translate(rect2.left, rect2.top);
                            canvas3.scale(1.0f, f10, 0.0f, 0.0f);
                            canvas3.skew((1.0f - f10) * (1.0f - ((p3aVar.Q * f3) / 8.0f)), 0.0f);
                            canvas3.translate(-rect2.left, -rect2.top);
                        }
                        canvas3.clipRect(0.0f, 0.0f, getWidth(), (v2aVar.J * hm.L(45.0f)) + v2aVar.G);
                        drawable2.setBounds(rect2);
                        drawable2.draw(canvas3);
                        canvas3.restore();
                        int i7 = p3aVar.Q;
                        if (i7 == 0) {
                            rect2.offset(hm.L(f10 * 8.0f), 0);
                        } else if (i7 == 1) {
                            rect2.offset(hm.L(f10 * 4.0f), 0);
                        } else if (i7 == 6) {
                            rect2.offset(-hm.L(f10 * (-4.0f)), 0);
                        } else if (i7 == 7) {
                            rect2.offset(hm.L(f10 * (-8.0f)), 0);
                        }
                        gp5Var = null;
                        canvas3.saveLayerAlpha(rect2.left, rect2.top, rect2.right, rect2.bottom, (int) ((1.0f - v2aVar.J) * f2), 31);
                        canvas3 = canvas3;
                        canvas3.clipRect(rect2);
                        canvas3.translate((int) (g4aVar.b0.getX() + g4aVar.p0.getX() + v2aVar.E), g4aVar.b0.getY() + ((int) g4aVar.p0.getY()) + v2aVar.F);
                        g4aVar.p0.draw(canvas3);
                        canvas3.restore();
                    } else {
                        gp5Var = null;
                        if (p3aVar.s && (imageReceiver = p3aVar.h) != null) {
                            imageReceiver.setAlpha(1.0f - v2aVar.J);
                            p3aVar.h.j0(rect);
                            p3aVar.h.h(canvas3, null);
                        }
                    }
                } else {
                    gp5Var = null;
                }
                if (imageReceiver2 != null) {
                    imageReceiver2.setAlpha(v2aVar.J);
                    imageReceiver2.j0(rect);
                    imageReceiver2.h(canvas3, gp5Var);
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
                    for (gb4 gb4Var : ((qo7) this.b).Y) {
                        gb4Var.a.e();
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
                for (gb4 gb4Var : ((qo7) obj).Y) {
                    gb4Var.a.e();
                }
                return super.dispatchKeyEvent(keyEvent);
            case 22:
                jy1 jy1Var = (jy1) obj;
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && jy1Var.isShowing()) {
                    jy1Var.dismiss();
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
                    ((ex9) obj).onBackPressed();
                    return true;
                }
                return super.dispatchKeyEventPreIme(keyEvent);
            case 19:
            default:
                return super.dispatchKeyEventPreIme(keyEvent);
            case 20:
                if (keyEvent != null && keyEvent.getKeyCode() == 4 && keyEvent.getAction() == 1) {
                    ((d1a) obj).dismiss();
                    return true;
                }
                return super.dispatchKeyEventPreIme(keyEvent);
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        uka[] ukaVarArr;
        uka ukaVar;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 4:
                co6 co6Var = (co6) obj;
                bo6 bo6Var = co6Var.S;
                if (bo6Var != null && (ukaVar = (ukaVarArr = bo6Var.n0)[0]) != null && ukaVar.h.getFastScroll() != null && ukaVarArr[0].h.getFastScroll().n) {
                    return co6Var.S.I(motionEvent);
                }
                bo6 bo6Var2 = co6Var.S;
                if (bo6Var2 != null && bo6Var2.A(motionEvent)) {
                    return true;
                }
                return super.dispatchTouchEvent(motionEvent);
            case 5:
                qo7 qo7Var = (qo7) obj;
                for (gb4 gb4Var : qo7Var.Y) {
                    gb4Var.a.e();
                }
                qo7Var.a0.d(motionEvent.getDownTime());
                return super.dispatchTouchEvent(motionEvent);
            case 25:
                rna rnaVar = (rna) obj;
                if (motionEvent.getActionMasked() == 0 && (rnaVar.e0 || motionEvent.getY() >= rnaVar.b0)) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            case 27:
                if (((h2b) obj).u0) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override
    public final boolean drawChild(android.graphics.Canvas r10, android.view.View r11, long r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a46.drawChild(android.graphics.Canvas, android.view.View, long):boolean");
    }

    @Override
    public final void onAttachedToWindow() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 3:
                super.onAttachedToWindow();
                hm.d3(((cm6) obj).r0, 500L);
                return;
            case 21:
                super.onAttachedToWindow();
                ImageReceiver imageReceiver = ((v2a) obj).b;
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
                hm.r(((cm6) obj).r0);
                return;
            case 21:
                super.onDetachedFromWindow();
                ImageReceiver imageReceiver = ((v2a) obj).b;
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
        a46 a46Var;
        dq6 dq6Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 10:
                ec8 ec8Var = (ec8) obj;
                Rect rect = ec8Var.G0;
                Rect rect2 = ec8Var.F0;
                Paint paint = ec8Var.H0;
                kpa kpaVar = ec8Var.x0;
                Bitmap bitmap = ec8Var.C0;
                if (ec8Var.B0 != null) {
                    canvas.save();
                    float d = ec8Var.w0.d(ec8Var.v0);
                    canvas.scale(1.0f - (d * 2.0f), 1.0f, kpaVar.a / 2.0f, 0.0f);
                    canvas.skew(0.0f, te4.z(1.0f, d, d * 4.0f, 0.25f));
                    float d2 = ec8Var.A0.d(ec8Var.z0);
                    if (!ec8Var.z0) {
                        canvas.save();
                        paint.setAlpha((int) ((1.0f - d2) * 255.0f));
                        if (bitmap != null) {
                            canvas.translate(a46Var.getWidth() / 2.0f, a46Var.getHeight() / 2.0f);
                            canvas.rotate(ec8Var.y0);
                            float max = Math.max(kpaVar.a / bitmap.getWidth(), kpaVar.b / bitmap.getHeight());
                            canvas.scale(max, max);
                            if (ec8Var.J0 != null) {
                                canvas.rotate(-ec8Var.getOrientation());
                                int contentWidth = ec8Var.getContentWidth();
                                int contentHeight = ec8Var.getContentHeight();
                                if (((ec8Var.getOrientation() + ec8Var.J0.k) / 90) % 2 == 1) {
                                    contentWidth = ec8Var.getContentHeight();
                                    contentHeight = ec8Var.getContentWidth();
                                }
                                dq6 dq6Var2 = ec8Var.J0;
                                float f = dq6Var2.e;
                                float f2 = dq6Var2.f;
                                float f3 = contentWidth;
                                float f4 = contentHeight;
                                canvas.clipRect(((-contentWidth) * f) / 2.0f, ((-contentHeight) * f2) / 2.0f, (f * f3) / 2.0f, (f2 * f4) / 2.0f);
                                float f5 = ec8Var.J0.c;
                                canvas.scale(f5, f5);
                                dq6 dq6Var3 = ec8Var.J0;
                                canvas.translate(dq6Var3.a * f3, dq6Var3.b * f4);
                                canvas.rotate(ec8Var.J0.d + dq6Var.k);
                                if (ec8Var.J0.l) {
                                    canvas.scale(-1.0f, 1.0f);
                                }
                                canvas.rotate(ec8Var.getOrientation());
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
                yma ymaVar = (yma) obj;
                Drawable drawable = ymaVar.n1;
                drawable.setBounds(0, ymaVar.p1 - ymaVar.t0, getMeasuredWidth(), getMeasuredHeight());
                drawable.draw(canvas);
                return;
            case 28:
                s6b s6bVar = (s6b) obj;
                ImageReceiver imageReceiver = s6bVar.z0;
                kpa kpaVar2 = s6bVar.x0;
                if (s6bVar.y0 != null) {
                    canvas.save();
                    float d3 = s6bVar.w0.d(s6bVar.v0);
                    canvas.scale(1.0f - (d3 * 2.0f), 1.0f, kpaVar2.a / 2.0f, 0.0f);
                    canvas.skew(0.0f, te4.z(1.0f, d3, 4.0f * d3, 0.25f));
                    imageReceiver.i0(0.0f, 0.0f, (int) kpaVar2.a, (int) kpaVar2.b);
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
                accessibilityNodeInfo.setText(nd6.G(((fa8) obj).b.size(), "AccDescrSendPhotos", new Object[0]));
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
                accessibilityNodeInfo.setText(nd6.G(((sb8) obj).b.size(), "AccDescrSendPhotos", new Object[0]));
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
                yma ymaVar = (yma) obj;
                if (motionEvent.getAction() == 0 && ymaVar.p1 != 0 && motionEvent.getY() < ymaVar.p1) {
                    ymaVar.dismiss();
                    return true;
                }
                return super.onInterceptTouchEvent(motionEvent);
            default:
                return super.onInterceptTouchEvent(motionEvent);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        ypa[] ypaVarArr;
        FrameLayout frameLayout;
        float f;
        boolean z2;
        int i5;
        float L;
        int i6;
        Activity activity;
        byte b = this.a;
        boolean z3 = false;
        Object obj = this.b;
        switch (b) {
            case 1:
                super.onLayout(z, i, i2, i3, i4);
                rj6 rj6Var = (rj6) obj;
                for (ypa ypaVar : rj6Var.b) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ypaVar.getLayoutParams();
                    int L2 = hm.L(16.0f) + getHeight();
                    if (!ypaVar.a() && rj6Var.c.getVisibility() == 0) {
                        L2 += hm.L(230.0f);
                    }
                    ypaVar.layout(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, getWidth() - marginLayoutParams.rightMargin, L2);
                }
                return;
            case 2:
                super.onLayout(z, i, i2, i3, i4);
                fl6 fl6Var = (fl6) obj;
                fl6Var.l0();
                fl6Var.j0();
                fl6Var.f0();
                return;
            case 18:
                super.onLayout(z, i, i2, i3, i4);
                ex9 ex9Var = (ex9) obj;
                a46 a46Var = ex9Var.s;
                rpa rpaVar = ex9Var.w;
                Drawable drawable = ex9Var.F;
                if (drawable != null) {
                    Rect bounds = drawable.getBounds();
                    if (ex9Var.y != null) {
                        float f2 = ex9Var.I;
                        float f3 = bounds.left + f2;
                        float f4 = bounds.right + f2;
                        float f5 = ex9Var.J;
                        float f6 = bounds.top + f5;
                        float f7 = bounds.bottom + f5;
                        if (!ex9Var.M) {
                            int i7 = ((f4 - frameLayout.getMeasuredWidth()) > hm.L(8.0f) ? 1 : ((f4 - frameLayout.getMeasuredWidth()) == hm.L(8.0f) ? 0 : -1));
                            ViewGroup viewGroup = ex9Var.E;
                            if (i7 < 0) {
                                viewGroup.setPivotX(hm.L(6.0f));
                                ex9Var.y.setX(Math.min(rpaVar.getWidth() - ex9Var.y.getWidth(), f3 - hm.L(10.0f)) - rpaVar.getX());
                                z2 = false;
                                f = 16.0f;
                            } else {
                                viewGroup.setPivotX(viewGroup.getMeasuredWidth() - hm.L(6.0f));
                                f = 16.0f;
                                ex9Var.y.setX(Math.max(hm.L(8.0f), (hm.L(4.0f) + f4) - ex9Var.y.getMeasuredWidth()) - rpaVar.getX());
                                z2 = true;
                            }
                            float x = ex9Var.y.getX();
                            if (z2) {
                                L = ((x + ex9Var.y.getWidth()) - hm.L(6.0f)) - f4;
                            } else {
                                L = (x + hm.L(10.0f)) - f3;
                            }
                            ex9Var.H = L;
                        } else {
                            f = 16.0f;
                            z2 = false;
                        }
                        if (ex9Var.G != null) {
                            i5 = hm.L(21.0f);
                        } else {
                            i5 = 0;
                        }
                        float f8 = f7 + i5;
                        int i8 = ((ex9Var.y.getMeasuredHeight() + f8) > (a46Var.getMeasuredHeight() - hm.L(f)) ? 1 : ((ex9Var.y.getMeasuredHeight() + f8) == (a46Var.getMeasuredHeight() - hm.L(f)) ? 0 : -1));
                        ViewGroup viewGroup2 = ex9Var.E;
                        if (i8 > 0) {
                            viewGroup2.setPivotY(viewGroup2.getMeasuredHeight() - hm.L(6.0f));
                            ex9Var.y.setY(((f6 - hm.L(4.0f)) - ex9Var.y.getMeasuredHeight()) - rpaVar.getY());
                            z3 = true;
                        } else {
                            viewGroup2.setPivotY(hm.L(6.0f));
                            ex9Var.y.setY(Math.min((a46Var.getHeight() - ex9Var.y.getMeasuredHeight()) - hm.L(f), f8) - rpaVar.getY());
                        }
                        bw5 bw5Var = ex9Var.x;
                        bw5Var.H = true;
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = bw5Var.D;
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
                su suVar = secretMediaViewer.e;
                suVar.layout(i6, 0, suVar.getMeasuredWidth() + i6, secretMediaViewer.e.getMeasuredHeight());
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
                ((d1a) obj).d();
                return;
            case 21:
                super.onLayout(z, i, i2, i3, i4);
                v2a v2aVar = (v2a) obj;
                Context context = v2aVar.getContext();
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
                    Bitmap bitmap = v2aVar.n;
                    if (bitmap == null || bitmap.getWidth() != decorView.getMeasuredWidth() || v2aVar.n.getHeight() != decorView.getMeasuredHeight()) {
                        v2aVar.f();
                        return;
                    }
                    return;
                }
                return;
            case 24:
                super.onLayout(z, i, i2, i3, i4);
                ((yma) obj).F0();
                return;
            default:
                super.onLayout(z, i, i2, i3, i4);
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        ypa[] ypaVarArr;
        int p0;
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
                rj6 rj6Var = (rj6) obj;
                for (ypa ypaVar : rj6Var.b) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ypaVar.getLayoutParams();
                    int L = hm.L(16.0f) + (measuredHeight2 - marginLayoutParams.topMargin);
                    if (!ypaVar.a() && rj6Var.c.getVisibility() == 0) {
                        L += hm.L(230.0f);
                    }
                    ypaVar.measure(View.MeasureSpec.makeMeasureSpec((measuredWidth - marginLayoutParams.rightMargin) - marginLayoutParams.leftMargin, 1073741824), View.MeasureSpec.makeMeasureSpec(L, 1073741824));
                }
                return;
            case 5:
                qo7 qo7Var = (qo7) obj;
                int p02 = qo7Var.p0();
                int i4 = 0;
                while (true) {
                    oo7[] oo7VarArr = qo7Var.b;
                    if (i4 < oo7VarArr.length) {
                        oo7 oo7Var = oo7VarArr[i4];
                        if (i4 == 2) {
                            p0 = qo7Var.r0();
                        } else {
                            p0 = qo7Var.p0() - hm.L(9.0f);
                        }
                        int L2 = hm.L(48.0f) + p0;
                        no7 no7Var = oo7Var.f;
                        if (no7Var != null && no7Var.getPaddingTop() != L2) {
                            no7 no7Var2 = oo7Var.f;
                            no7Var2.setPadding(0, L2, 0, no7Var2.getPaddingBottom());
                        }
                        za4 za4Var = oo7Var.h;
                        if (za4Var != null) {
                            za4Var.setIndicatorTop(L2);
                        }
                        i4++;
                    } else {
                        qo7Var.N0();
                        ho7 ho7Var = qo7Var.K;
                        if (ho7Var != null && ho7Var.getLayoutParams().height != hm.L(8.0f) + p02) {
                            qo7Var.K.getLayoutParams().height = hm.L(8.0f) + p02;
                            qo7Var.K.requestLayout();
                        }
                        super.onMeasure(i, i2);
                        return;
                    }
                }
                break;
            case 6:
                p68 p68Var = (p68) obj;
                FrameLayout frameLayout = p68Var.M;
                if (frameLayout != null) {
                    ((ViewGroup.MarginLayoutParams) frameLayout.getLayoutParams()).height = a.getCurrentActionBarHeight();
                    ((ViewGroup.MarginLayoutParams) p68Var.M.getLayoutParams()).topMargin = hm.m;
                }
                super.onMeasure(i, i2);
                return;
            case 13:
                jn8 jn8Var = (jn8) obj;
                if (jn8Var.K0) {
                    jn8Var.t1 = View.MeasureSpec.getSize(i);
                } else {
                    jn8Var.t1 = (int) (Math.min(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2)) * 0.8f);
                }
                super.onMeasure(i, i2);
                return;
            case 14:
                super.onMeasure(i, i2);
                wn8 wn8Var = (wn8) ((ny0) obj).d;
                la4 la4Var = wn8Var.m2;
                if (la4Var != null) {
                    top = la4Var.getTop();
                    measuredHeight = wn8Var.m2.getMeasuredHeight();
                } else {
                    View view = wn8Var.w2;
                    if (view != null) {
                        top = view.getTop();
                        measuredHeight = wn8Var.w2.getMeasuredHeight();
                    } else {
                        f = 0.0f;
                        wn8Var.l2.setTranslationY(f - (vbVar.getMeasuredHeight() / 2.0f));
                        return;
                    }
                }
                f = (measuredHeight / 2.0f) + top;
                wn8Var.l2.setTranslationY(f - (vbVar.getMeasuredHeight() / 2.0f));
                return;
            case 16:
                super.onMeasure(i, i2);
                RectF rectF = ProfileActivity.e7;
                ((ProfileActivity) obj).U3();
                return;
            case 19:
                int size = View.MeasureSpec.getSize(i);
                int size2 = View.MeasureSpec.getSize(i2);
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) obj;
                WindowInsets windowInsets = secretMediaViewer.f0;
                if (windowInsets != null) {
                    if (hm.y) {
                        int i5 = hm.q.y;
                        if (size2 > i5) {
                            size2 = i5;
                        }
                        size2 += hm.m;
                    }
                    size2 -= windowInsets.getSystemWindowInsetBottom();
                    size -= windowInsets.getSystemWindowInsetRight();
                } else {
                    int i6 = hm.q.y;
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
                yma ymaVar = (yma) obj;
                az9 az9Var = ymaVar.l1;
                int size3 = View.MeasureSpec.getSize(i2) - hm.m;
                getMeasuredWidth();
                int y = mk9.y(54.0f, hf6.g(), mk9.w(56.0f, hm.L(56.0f), 1));
                int i7 = size3 / 5;
                if (y < i7 * 3) {
                    i3 = hm.L(8.0f);
                } else {
                    i3 = i7 << 1;
                    if (y < size3) {
                        i3 -= size3 - y;
                    }
                }
                if (az9Var.getPaddingTop() != i3) {
                    ymaVar.q1 = true;
                    az9Var.setPadding(0, i3, 0, hm.L(8.0f));
                    ymaVar.q1 = false;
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
                ex9 ex9Var = (ex9) this.b;
                ul0.c(ex9Var.h, ex9Var.s);
                ViewGroup viewGroup = ex9Var.E;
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
                ((jnc) obj).U.onTouchEvent(motionEvent);
                return super.onTouchEvent(motionEvent);
            case 24:
                if (((yma) obj).J || !super.onTouchEvent(motionEvent)) {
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
                u99 u99Var = (u99) obj;
                super.requestLayout();
                try {
                    measure(View.MeasureSpec.makeMeasureSpec(u99Var.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(u99Var.getMeasuredHeight(), 1073741824));
                    layout(0, 0, u99Var.c1.getMeasuredWidth(), u99Var.c1.getMeasuredHeight());
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 24:
                if (!((yma) obj).q1) {
                    super.requestLayout();
                    return;
                }
                return;
            case 29:
                if (!((p7b) obj).a2) {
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
                RectF rectF = ProfileActivity.e7;
                ((ProfileActivity) obj).U3();
                return;
            case 23:
                super.setScaleX(f);
                ((mea) obj).p0();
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
                cwa cwaVar = ((sxa) obj).Z1;
                if (cwaVar != null && cwaVar.getVisibility() == 0) {
                    cwaVar.invalidate();
                    return;
                }
                return;
            default:
                super.setTranslationY(f);
                return;
        }
    }

    public a46(s6b s6bVar, Context context) {
        super(context);
        this.a = (byte) 28;
        this.b = s6bVar;
        setWillNotDraw(false);
    }

    public a46(ec8 ec8Var, Context context) {
        super(context);
        this.a = (byte) 10;
        this.b = ec8Var;
        setWillNotDraw(false);
    }

    public a46(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }

    private final void a(Configuration configuration) {
    }
}
