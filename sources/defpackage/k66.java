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
public final class k66 extends FrameLayout {
    public final byte a;
    public final Object b;

    public k66(tra traVar, Context context) {
        super(context);
        this.a = (byte) 25;
        this.b = traVar;
        setClipChildren(false);
        setClipToPadding(false);
    }

    @Override
    public final WindowInsets dispatchApplyWindowInsets(WindowInsets windowInsets) {
        switch (this.a) {
            case 0:
                Typeface typeface = pl.a;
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
        nr5 nr5Var;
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
                qn6 qn6Var = (qn6) obj;
                int i4 = lvb.a7;
                int themedColor = qn6Var.getThemedColor(i4);
                int i5 = lvb.d6;
                int themedColor2 = qn6Var.getThemedColor(i5);
                xpc xpcVar = qn6Var.c;
                if (xpcVar != null) {
                    f = xpcVar.p(qn6Var.w ? 1 : 0);
                } else {
                    f = 1.0f;
                }
                int f5 = mo2.f(f, themedColor, themedColor2);
                int i6 = qn6Var.Q;
                if (i6 != 0) {
                    canvas3.drawRect(0.0f, 0.0f, i6, getHeight(), lvb.l0(f5));
                }
                if (qn6Var.R != 0) {
                    canvas.drawRect(getWidth() - qn6Var.R, 0.0f, getWidth(), getHeight(), lvb.l0(f5));
                }
                super.dispatchDraw(canvas);
                qn6Var.d0();
                h35 h35Var = qn6Var.W;
                int themedColor3 = qn6Var.getThemedColor(i4);
                int themedColor4 = qn6Var.getThemedColor(i5);
                xpc xpcVar2 = qn6Var.c;
                if (xpcVar2 != null) {
                    f4 = xpcVar2.p(qn6Var.w ? 1 : 0);
                }
                h35Var.a(mo2.f(f4, themedColor3, themedColor4));
                nn6 nn6Var = qn6Var.L;
                if (nn6Var != null) {
                    nn6Var.invalidate();
                    return;
                }
                return;
            case 18:
                d1a d1aVar = (d1a) obj;
                if (d1aVar.r > 0.0f && d1aVar.e != null) {
                    d1aVar.f.reset();
                    float width = getWidth() / d1aVar.c.getWidth();
                    d1aVar.f.postScale(width, width);
                    d1aVar.d.setLocalMatrix(d1aVar.f);
                    d1aVar.e.setAlpha((int) (d1aVar.r * 255.0f));
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), d1aVar.e);
                } else {
                    canvas2 = canvas;
                }
                super.dispatchDraw(canvas);
                Drawable drawable = d1aVar.F;
                if (drawable != null) {
                    drawable.setAlpha((int) (d1aVar.r * 255.0f));
                    canvas2.save();
                    float f6 = d1aVar.I;
                    float f7 = d1aVar.H;
                    float f8 = d1aVar.r;
                    canvas2.translate((f7 * f8) + f6, (0.0f * f8) + d1aVar.J);
                    float T1 = pl.T1(pl.T1(Math.min(d1aVar.K, d1aVar.L), Math.max(d1aVar.K, d1aVar.L), 0.75f), 1.0f, d1aVar.r);
                    canvas2.scale(T1, T1, ((d1aVar.F.getBounds().width() / 2.0f) * d1aVar.K) + (-d1aVar.I) + d1aVar.F.getBounds().left, ((d1aVar.F.getBounds().height() / 2.0f) * d1aVar.L) + (-d1aVar.J) + d1aVar.F.getBounds().top);
                    hm0 hm0Var = d1aVar.G;
                    if (hm0Var != null) {
                        hm0Var.setAlpha((int) (d1aVar.r * 255.0f));
                        d1aVar.G.draw(canvas2);
                    }
                    d1aVar.F.draw(canvas2);
                    canvas2.restore();
                    return;
                }
                return;
            case 20:
                d5a d5aVar = (d5a) obj;
                if (d5aVar.s > 0.0f && d5aVar.n != null) {
                    d5aVar.r.reset();
                    float width2 = getWidth() / d5aVar.f.getWidth();
                    d5aVar.r.postScale(width2, width2);
                    d5aVar.h.setLocalMatrix(d5aVar.r);
                    d5aVar.n.setAlpha((int) (d5aVar.s * 255.0f));
                    canvas3.drawRect(0.0f, 0.0f, getWidth(), getHeight(), d5aVar.n);
                }
                if (d5aVar.X && (ld2Var = d5aVar.P) != null) {
                    ld2Var.setVisibility(4);
                    d5aVar.X = false;
                }
                super.dispatchDraw(canvas);
                return;
            case 21:
                v6a v6aVar = (v6a) obj;
                ImageReceiver imageReceiver2 = v6aVar.b;
                Rect rect = v6aVar.e;
                g8a g8aVar = v6aVar.Q;
                p7a p7aVar = v6aVar.a;
                if (v6aVar.n != null && v6aVar.r != null) {
                    canvas3.save();
                    canvas3.scale(12.0f, 12.0f);
                    v6aVar.r.setAlpha((int) (v6aVar.J * 255.0f));
                    canvas3.drawBitmap(v6aVar.n, 0.0f, 0.0f, v6aVar.r);
                    canvas3.restore();
                }
                super.dispatchDraw(canvas);
                if (p7aVar != null) {
                    Drawable drawable2 = p7aVar.F;
                    if (drawable2 != null) {
                        if (v6aVar.y) {
                            f3 = 2.0f;
                            f2 = 255.0f;
                            drawable2.setColorFilter(new PorterDuffColorFilter(mo2.f(v6aVar.J, g8aVar.o1, g8aVar.g1), PorterDuff.Mode.MULTIPLY));
                        } else {
                            f2 = 255.0f;
                            f3 = 2.0f;
                            drawable2.setColorFilter(g8aVar.l1);
                        }
                        drawable2.setAlpha((int) ((1.0f - v6aVar.J) * f2));
                        RectF rectF = pl.P;
                        rectF.set(rect);
                        float f9 = p7aVar.O;
                        if (f9 == 0.0f && p7aVar.T <= 0.0f) {
                            max = 1.0f;
                        } else {
                            max = (((1.0f - Math.max(p7aVar.T * 0.8f, f9)) * 0.2f) + 0.8f) * 1.0f;
                        }
                        Rect rect2 = pl.Q;
                        rect2.set((int) (rectF.centerX() - ((rectF.width() / f3) * max)), (int) (rectF.centerY() - ((rectF.height() / f3) * max)), (int) (((rectF.width() / f3) * max) + rectF.centerX()), (int) (((rectF.height() / f3) * max) + rectF.centerY()));
                        float f10 = 1.0f - ((1.0f - v6aVar.J) * (1.0f - p7aVar.P));
                        canvas3.save();
                        if (f10 < 1.0f) {
                            canvas3.translate(rect2.left, rect2.top);
                            canvas3.scale(1.0f, f10, 0.0f, 0.0f);
                            canvas3.skew((1.0f - f10) * (1.0f - ((p7aVar.Q * f3) / 8.0f)), 0.0f);
                            canvas3.translate(-rect2.left, -rect2.top);
                        }
                        canvas3.clipRect(0.0f, 0.0f, getWidth(), (v6aVar.J * pl.M(45.0f)) + v6aVar.G);
                        drawable2.setBounds(rect2);
                        drawable2.draw(canvas3);
                        canvas3.restore();
                        int i7 = p7aVar.Q;
                        if (i7 == 0) {
                            rect2.offset(pl.M(f10 * 8.0f), 0);
                        } else if (i7 == 1) {
                            rect2.offset(pl.M(f10 * 4.0f), 0);
                        } else if (i7 == 6) {
                            rect2.offset(-pl.M(f10 * (-4.0f)), 0);
                        } else if (i7 == 7) {
                            rect2.offset(pl.M(f10 * (-8.0f)), 0);
                        }
                        nr5Var = null;
                        canvas3.saveLayerAlpha(rect2.left, rect2.top, rect2.right, rect2.bottom, (int) ((1.0f - v6aVar.J) * f2), 31);
                        canvas3 = canvas3;
                        canvas3.clipRect(rect2);
                        canvas3.translate((int) (g8aVar.b0.getX() + g8aVar.p0.getX() + v6aVar.E), g8aVar.b0.getY() + ((int) g8aVar.p0.getY()) + v6aVar.F);
                        g8aVar.p0.draw(canvas3);
                        canvas3.restore();
                    } else {
                        nr5Var = null;
                        if (p7aVar.s && (imageReceiver = p7aVar.h) != null) {
                            imageReceiver.setAlpha(1.0f - v6aVar.J);
                            p7aVar.h.j0(rect);
                            p7aVar.h.h(canvas3, null);
                        }
                    }
                } else {
                    nr5Var = null;
                }
                if (imageReceiver2 != null) {
                    imageReceiver2.setAlpha(v6aVar.J);
                    imageReceiver2.j0(rect);
                    imageReceiver2.h(canvas3, nr5Var);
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
                    for (fd4 fd4Var : ((lr7) this.b).Z) {
                        fd4Var.a.e();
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
                for (fd4 fd4Var : ((lr7) obj).Z) {
                    fd4Var.a.e();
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
                    ((d1a) obj).onBackPressed();
                    return true;
                }
                return super.dispatchKeyEventPreIme(keyEvent);
            case 19:
            default:
                return super.dispatchKeyEventPreIme(keyEvent);
            case 20:
                if (keyEvent != null && keyEvent.getKeyCode() == 4 && keyEvent.getAction() == 1) {
                    ((d5a) obj).dismiss();
                    return true;
                }
                return super.dispatchKeyEventPreIme(keyEvent);
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        xoa[] xoaVarArr;
        xoa xoaVar;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 4:
                pq6 pq6Var = (pq6) obj;
                oq6 oq6Var = pq6Var.S;
                if (oq6Var != null && (xoaVar = (xoaVarArr = oq6Var.n0)[0]) != null && xoaVar.h.getFastScroll() != null && xoaVarArr[0].h.getFastScroll().n) {
                    return pq6Var.S.K(motionEvent);
                }
                oq6 oq6Var2 = pq6Var.S;
                if (oq6Var2 != null && oq6Var2.B(motionEvent)) {
                    return true;
                }
                return super.dispatchTouchEvent(motionEvent);
            case 5:
                lr7 lr7Var = (lr7) obj;
                for (fd4 fd4Var : lr7Var.Z) {
                    fd4Var.a.e();
                }
                lr7Var.b0.d(motionEvent.getDownTime());
                return super.dispatchTouchEvent(motionEvent);
            case 25:
                tra traVar = (tra) obj;
                if (motionEvent.getActionMasked() == 0 && (traVar.e0 || motionEvent.getY() >= traVar.b0)) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            case 27:
                if (((t6b) obj).u0) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override
    public final boolean drawChild(android.graphics.Canvas r10, android.view.View r11, long r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k66.drawChild(android.graphics.Canvas, android.view.View, long):boolean");
    }

    @Override
    public final void onAttachedToWindow() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 3:
                super.onAttachedToWindow();
                pl.f3(((no6) obj).r0, 500L);
                return;
            case 21:
                super.onAttachedToWindow();
                ImageReceiver imageReceiver = ((v6a) obj).b;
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
                pl.r(((no6) obj).r0);
                return;
            case 21:
                super.onDetachedFromWindow();
                ImageReceiver imageReceiver = ((v6a) obj).b;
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
        k66 k66Var;
        os6 os6Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 10:
                eg8 eg8Var = (eg8) obj;
                Rect rect = eg8Var.G0;
                Rect rect2 = eg8Var.F0;
                Paint paint = eg8Var.H0;
                sta staVar = eg8Var.x0;
                Bitmap bitmap = eg8Var.C0;
                if (eg8Var.B0 != null) {
                    canvas.save();
                    float d = eg8Var.w0.d(eg8Var.v0);
                    canvas.scale(1.0f - (d * 2.0f), 1.0f, staVar.a / 2.0f, 0.0f);
                    canvas.skew(0.0f, tg4.z(1.0f, d, d * 4.0f, 0.25f));
                    float d2 = eg8Var.A0.d(eg8Var.z0);
                    if (!eg8Var.z0) {
                        canvas.save();
                        paint.setAlpha((int) ((1.0f - d2) * 255.0f));
                        if (bitmap != null) {
                            canvas.translate(k66Var.getWidth() / 2.0f, k66Var.getHeight() / 2.0f);
                            canvas.rotate(eg8Var.y0);
                            float max = Math.max(staVar.a / bitmap.getWidth(), staVar.b / bitmap.getHeight());
                            canvas.scale(max, max);
                            if (eg8Var.J0 != null) {
                                canvas.rotate(-eg8Var.getOrientation());
                                int contentWidth = eg8Var.getContentWidth();
                                int contentHeight = eg8Var.getContentHeight();
                                if (((eg8Var.getOrientation() + eg8Var.J0.k) / 90) % 2 == 1) {
                                    contentWidth = eg8Var.getContentHeight();
                                    contentHeight = eg8Var.getContentWidth();
                                }
                                os6 os6Var2 = eg8Var.J0;
                                float f = os6Var2.e;
                                float f2 = os6Var2.f;
                                float f3 = contentWidth;
                                float f4 = contentHeight;
                                canvas.clipRect(((-contentWidth) * f) / 2.0f, ((-contentHeight) * f2) / 2.0f, (f * f3) / 2.0f, (f2 * f4) / 2.0f);
                                float f5 = eg8Var.J0.c;
                                canvas.scale(f5, f5);
                                os6 os6Var3 = eg8Var.J0;
                                canvas.translate(os6Var3.a * f3, os6Var3.b * f4);
                                canvas.rotate(eg8Var.J0.d + os6Var.k);
                                if (eg8Var.J0.l) {
                                    canvas.scale(-1.0f, 1.0f);
                                }
                                canvas.rotate(eg8Var.getOrientation());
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
                ara araVar = (ara) obj;
                Drawable drawable = araVar.j1;
                drawable.setBounds(0, araVar.l1 - araVar.r0, getMeasuredWidth(), getMeasuredHeight());
                drawable.draw(canvas);
                return;
            case 28:
                dbb dbbVar = (dbb) obj;
                ImageReceiver imageReceiver = dbbVar.z0;
                sta staVar2 = dbbVar.x0;
                if (dbbVar.y0 != null) {
                    canvas.save();
                    float d3 = dbbVar.w0.d(dbbVar.v0);
                    canvas.scale(1.0f - (d3 * 2.0f), 1.0f, staVar2.a / 2.0f, 0.0f);
                    canvas.skew(0.0f, tg4.z(1.0f, d3, 4.0f * d3, 0.25f));
                    imageReceiver.i0(0.0f, 0.0f, (int) staVar2.a, (int) staVar2.b);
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
                accessibilityNodeInfo.setText(ag6.G(((ee8) obj).b.size(), "AccDescrSendPhotos", new Object[0]));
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
                accessibilityNodeInfo.setText(ag6.G(((sf8) obj).b.size(), "AccDescrSendPhotos", new Object[0]));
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
                ara araVar = (ara) obj;
                if (motionEvent.getAction() == 0 && araVar.l1 != 0 && motionEvent.getY() < araVar.l1) {
                    araVar.dismiss();
                    return true;
                }
                return super.onInterceptTouchEvent(motionEvent);
            default:
                return super.onInterceptTouchEvent(motionEvent);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        hua[] huaVarArr;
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
                dm6 dm6Var = (dm6) obj;
                for (hua huaVar : dm6Var.b) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) huaVar.getLayoutParams();
                    int M2 = pl.M(16.0f) + getHeight();
                    if (!huaVar.a() && dm6Var.c.getVisibility() == 0) {
                        M2 += pl.M(230.0f);
                    }
                    huaVar.layout(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, getWidth() - marginLayoutParams.rightMargin, M2);
                }
                return;
            case 2:
                super.onLayout(z, i, i2, i3, i4);
                qn6 qn6Var = (qn6) obj;
                qn6Var.l0();
                qn6Var.j0();
                qn6Var.f0();
                return;
            case 18:
                super.onLayout(z, i, i2, i3, i4);
                d1a d1aVar = (d1a) obj;
                k66 k66Var = d1aVar.s;
                bua buaVar = d1aVar.w;
                Drawable drawable = d1aVar.F;
                if (drawable != null) {
                    Rect bounds = drawable.getBounds();
                    if (d1aVar.y != null) {
                        float f2 = d1aVar.I;
                        float f3 = bounds.left + f2;
                        float f4 = bounds.right + f2;
                        float f5 = d1aVar.J;
                        float f6 = bounds.top + f5;
                        float f7 = bounds.bottom + f5;
                        if (!d1aVar.M) {
                            int i7 = ((f4 - frameLayout.getMeasuredWidth()) > pl.M(8.0f) ? 1 : ((f4 - frameLayout.getMeasuredWidth()) == pl.M(8.0f) ? 0 : -1));
                            ViewGroup viewGroup = d1aVar.E;
                            if (i7 < 0) {
                                viewGroup.setPivotX(pl.M(6.0f));
                                d1aVar.y.setX(Math.min(buaVar.getWidth() - d1aVar.y.getWidth(), f3 - pl.M(10.0f)) - buaVar.getX());
                                z2 = false;
                                f = 16.0f;
                            } else {
                                viewGroup.setPivotX(viewGroup.getMeasuredWidth() - pl.M(6.0f));
                                f = 16.0f;
                                d1aVar.y.setX(Math.max(pl.M(8.0f), (pl.M(4.0f) + f4) - d1aVar.y.getMeasuredWidth()) - buaVar.getX());
                                z2 = true;
                            }
                            float x = d1aVar.y.getX();
                            if (z2) {
                                M = ((x + d1aVar.y.getWidth()) - pl.M(6.0f)) - f4;
                            } else {
                                M = (x + pl.M(10.0f)) - f3;
                            }
                            d1aVar.H = M;
                        } else {
                            f = 16.0f;
                            z2 = false;
                        }
                        if (d1aVar.G != null) {
                            i5 = pl.M(21.0f);
                        } else {
                            i5 = 0;
                        }
                        float f8 = f7 + i5;
                        int i8 = ((d1aVar.y.getMeasuredHeight() + f8) > (k66Var.getMeasuredHeight() - pl.M(f)) ? 1 : ((d1aVar.y.getMeasuredHeight() + f8) == (k66Var.getMeasuredHeight() - pl.M(f)) ? 0 : -1));
                        ViewGroup viewGroup2 = d1aVar.E;
                        if (i8 > 0) {
                            viewGroup2.setPivotY(viewGroup2.getMeasuredHeight() - pl.M(6.0f));
                            d1aVar.y.setY(((f6 - pl.M(4.0f)) - d1aVar.y.getMeasuredHeight()) - buaVar.getY());
                            z3 = true;
                        } else {
                            viewGroup2.setPivotY(pl.M(6.0f));
                            d1aVar.y.setY(Math.min((k66Var.getHeight() - d1aVar.y.getMeasuredHeight()) - pl.M(f), f8) - buaVar.getY());
                        }
                        ny5 ny5Var = d1aVar.x;
                        ny5Var.N = true;
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = ny5Var.J;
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
                fu fuVar = secretMediaViewer.e;
                fuVar.layout(i6, 0, fuVar.getMeasuredWidth() + i6, secretMediaViewer.e.getMeasuredHeight());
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
                ((d5a) obj).d();
                return;
            case 21:
                super.onLayout(z, i, i2, i3, i4);
                v6a v6aVar = (v6a) obj;
                Context context = v6aVar.getContext();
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
                    Bitmap bitmap = v6aVar.n;
                    if (bitmap == null || bitmap.getWidth() != decorView.getMeasuredWidth() || v6aVar.n.getHeight() != decorView.getMeasuredHeight()) {
                        v6aVar.f();
                        return;
                    }
                    return;
                }
                return;
            case 24:
                super.onLayout(z, i, i2, i3, i4);
                ((ara) obj).z0();
                return;
            default:
                super.onLayout(z, i, i2, i3, i4);
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        hua[] huaVarArr;
        int J0;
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
                dm6 dm6Var = (dm6) obj;
                for (hua huaVar : dm6Var.b) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) huaVar.getLayoutParams();
                    int M = pl.M(16.0f) + (measuredHeight2 - marginLayoutParams.topMargin);
                    if (!huaVar.a() && dm6Var.c.getVisibility() == 0) {
                        M += pl.M(230.0f);
                    }
                    huaVar.measure(View.MeasureSpec.makeMeasureSpec((measuredWidth - marginLayoutParams.rightMargin) - marginLayoutParams.leftMargin, 1073741824), View.MeasureSpec.makeMeasureSpec(M, 1073741824));
                }
                return;
            case 5:
                lr7 lr7Var = (lr7) obj;
                int J02 = lr7Var.J0();
                int i4 = 0;
                while (true) {
                    hr7[] hr7VarArr = lr7Var.b;
                    if (i4 < hr7VarArr.length) {
                        hr7 hr7Var = hr7VarArr[i4];
                        if (i4 == 2) {
                            J0 = lr7Var.M0();
                        } else {
                            J0 = lr7Var.J0() - pl.M(9.0f);
                        }
                        int M2 = pl.M(48.0f) + J0;
                        gr7 gr7Var = hr7Var.g;
                        if (gr7Var != null && gr7Var.getPaddingTop() != M2) {
                            gr7 gr7Var2 = hr7Var.g;
                            gr7Var2.setPadding(0, M2, 0, gr7Var2.getPaddingBottom());
                        }
                        zq7 zq7Var = hr7Var.i;
                        if (zq7Var != null) {
                            zq7Var.setIndicatorTop(M2);
                        }
                        i4++;
                    } else {
                        lr7Var.Z1();
                        ar7 ar7Var = lr7Var.L;
                        if (ar7Var != null && ar7Var.getLayoutParams().height != pl.M(8.0f) + J02) {
                            lr7Var.L.getLayoutParams().height = pl.M(8.0f) + J02;
                            lr7Var.L.requestLayout();
                        }
                        super.onMeasure(i, i2);
                        return;
                    }
                }
                break;
            case 6:
                pa8 pa8Var = (pa8) obj;
                FrameLayout frameLayout = pa8Var.M;
                if (frameLayout != null) {
                    ((ViewGroup.MarginLayoutParams) frameLayout.getLayoutParams()).height = a.getCurrentActionBarHeight();
                    ((ViewGroup.MarginLayoutParams) pa8Var.M.getLayoutParams()).topMargin = pl.m;
                }
                super.onMeasure(i, i2);
                return;
            case 13:
                mr8 mr8Var = (mr8) obj;
                if (mr8Var.I0) {
                    mr8Var.p1 = View.MeasureSpec.getSize(i);
                } else {
                    mr8Var.p1 = (int) (Math.min(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2)) * 0.8f);
                }
                super.onMeasure(i, i2);
                return;
            case 14:
                super.onMeasure(i, i2);
                zr8 zr8Var = (zr8) ((my0) obj).d;
                ib4 ib4Var = zr8Var.i2;
                if (ib4Var != null) {
                    top = ib4Var.getTop();
                    measuredHeight = zr8Var.i2.getMeasuredHeight();
                } else {
                    View view = zr8Var.s2;
                    if (view != null) {
                        top = view.getTop();
                        measuredHeight = zr8Var.s2.getMeasuredHeight();
                    } else {
                        f = 0.0f;
                        zr8Var.h2.setTranslationY(f - (vbVar.getMeasuredHeight() / 2.0f));
                        return;
                    }
                }
                f = (measuredHeight / 2.0f) + top;
                zr8Var.h2.setTranslationY(f - (vbVar.getMeasuredHeight() / 2.0f));
                return;
            case 16:
                super.onMeasure(i, i2);
                RectF rectF = ProfileActivity.a7;
                ((ProfileActivity) obj).R3();
                return;
            case 19:
                int size = View.MeasureSpec.getSize(i);
                int size2 = View.MeasureSpec.getSize(i2);
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) obj;
                WindowInsets windowInsets = secretMediaViewer.f0;
                if (windowInsets != null) {
                    if (pl.y) {
                        int i5 = pl.q.y;
                        if (size2 > i5) {
                            size2 = i5;
                        }
                        size2 += pl.m;
                    }
                    size2 -= windowInsets.getSystemWindowInsetBottom();
                    size -= windowInsets.getSystemWindowInsetRight();
                } else {
                    int i6 = pl.q.y;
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
                ara araVar = (ara) obj;
                y2a y2aVar = araVar.h1;
                int size3 = View.MeasureSpec.getSize(i2) - pl.m;
                getMeasuredWidth();
                int y = io9.y(54.0f, uh6.g(), io9.v(56.0f, pl.M(56.0f), 1));
                int i7 = size3 / 5;
                if (y < i7 * 3) {
                    i3 = pl.M(8.0f);
                } else {
                    i3 = i7 << 1;
                    if (y < size3) {
                        i3 -= size3 - y;
                    }
                }
                if (y2aVar.getPaddingTop() != i3) {
                    araVar.m1 = true;
                    y2aVar.setPadding(0, i3, 0, pl.M(8.0f));
                    araVar.m1 = false;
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
                d1a d1aVar = (d1a) this.b;
                sl0.d(d1aVar.h, d1aVar.s);
                ViewGroup viewGroup = d1aVar.E;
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
                ((yrc) obj).U.onTouchEvent(motionEvent);
                return super.onTouchEvent(motionEvent);
            case 24:
                if (((ara) obj).I || !super.onTouchEvent(motionEvent)) {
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
                td9 td9Var = (td9) obj;
                super.requestLayout();
                try {
                    measure(View.MeasureSpec.makeMeasureSpec(td9Var.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(td9Var.getMeasuredHeight(), 1073741824));
                    layout(0, 0, td9Var.c1.getMeasuredWidth(), td9Var.c1.getMeasuredHeight());
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 24:
                if (!((ara) obj).m1) {
                    super.requestLayout();
                    return;
                }
                return;
            case 29:
                if (!((zbb) obj).W1) {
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
                RectF rectF = ProfileActivity.a7;
                ((ProfileActivity) obj).R3();
                return;
            case 23:
                super.setScaleX(f);
                ((nia) obj).p0();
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
                o0b o0bVar = ((d2b) obj).V1;
                if (o0bVar != null && o0bVar.getVisibility() == 0) {
                    o0bVar.invalidate();
                    return;
                }
                return;
            default:
                super.setTranslationY(f);
                return;
        }
    }

    public k66(dbb dbbVar, Context context) {
        super(context);
        this.a = (byte) 28;
        this.b = dbbVar;
        setWillNotDraw(false);
    }

    public k66(eg8 eg8Var, Context context) {
        super(context);
        this.a = (byte) 10;
        this.b = eg8Var;
        setWillNotDraw(false);
    }

    public k66(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }

    private final void a(Configuration configuration) {
    }
}
