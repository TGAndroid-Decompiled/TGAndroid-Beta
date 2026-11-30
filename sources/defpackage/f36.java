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
public final class f36 extends FrameLayout {
    public final byte a;
    public final Object b;

    public f36(ina inaVar, Context context) {
        super(context);
        this.a = (byte) 25;
        this.b = inaVar;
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
        ec2 ec2Var;
        ko5 ko5Var;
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
                kk6 kk6Var = (kk6) obj;
                int i4 = pqb.a7;
                int themedColor = kk6Var.getThemedColor(i4);
                int i5 = pqb.d6;
                int themedColor2 = kk6Var.getThemedColor(i5);
                ykc ykcVar = kk6Var.c;
                if (ykcVar != null) {
                    f = ykcVar.p(kk6Var.w ? 1 : 0);
                } else {
                    f = 1.0f;
                }
                int f5 = en2.f(f, themedColor, themedColor2);
                int i6 = kk6Var.Q;
                if (i6 != 0) {
                    canvas3.drawRect(0.0f, 0.0f, i6, getHeight(), pqb.l0(f5));
                }
                if (kk6Var.R != 0) {
                    canvas.drawRect(getWidth() - kk6Var.R, 0.0f, getWidth(), getHeight(), pqb.l0(f5));
                }
                super.dispatchDraw(canvas);
                kk6Var.b0();
                l05 l05Var = kk6Var.W;
                int themedColor3 = kk6Var.getThemedColor(i4);
                int themedColor4 = kk6Var.getThemedColor(i5);
                ykc ykcVar2 = kk6Var.c;
                if (ykcVar2 != null) {
                    f4 = ykcVar2.p(kk6Var.w ? 1 : 0);
                }
                l05Var.a(en2.f(f4, themedColor3, themedColor4));
                hk6 hk6Var = kk6Var.L;
                if (hk6Var != null) {
                    hk6Var.invalidate();
                    return;
                }
                return;
            case 18:
                ww9 ww9Var = (ww9) obj;
                if (ww9Var.r > 0.0f && ww9Var.e != null) {
                    ww9Var.f.reset();
                    float width = getWidth() / ww9Var.c.getWidth();
                    ww9Var.f.postScale(width, width);
                    ww9Var.d.setLocalMatrix(ww9Var.f);
                    ww9Var.e.setAlpha((int) (ww9Var.r * 255.0f));
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), ww9Var.e);
                } else {
                    canvas2 = canvas;
                }
                super.dispatchDraw(canvas);
                Drawable drawable = ww9Var.F;
                if (drawable != null) {
                    drawable.setAlpha((int) (ww9Var.r * 255.0f));
                    canvas2.save();
                    float f6 = ww9Var.I;
                    float f7 = ww9Var.H;
                    float f8 = ww9Var.r;
                    canvas2.translate((f7 * f8) + f6, (0.0f * f8) + ww9Var.J);
                    float S1 = gl.S1(gl.S1(Math.min(ww9Var.K, ww9Var.L), Math.max(ww9Var.K, ww9Var.L), 0.75f), 1.0f, ww9Var.r);
                    canvas2.scale(S1, S1, ((ww9Var.F.getBounds().width() / 2.0f) * ww9Var.K) + (-ww9Var.I) + ww9Var.F.getBounds().left, ((ww9Var.F.getBounds().height() / 2.0f) * ww9Var.L) + (-ww9Var.J) + ww9Var.F.getBounds().top);
                    jl0 jl0Var = ww9Var.G;
                    if (jl0Var != null) {
                        jl0Var.setAlpha((int) (ww9Var.r * 255.0f));
                        ww9Var.G.draw(canvas2);
                    }
                    ww9Var.F.draw(canvas2);
                    canvas2.restore();
                    return;
                }
                return;
            case 20:
                v0a v0aVar = (v0a) obj;
                if (v0aVar.s > 0.0f && v0aVar.n != null) {
                    v0aVar.r.reset();
                    float width2 = getWidth() / v0aVar.f.getWidth();
                    v0aVar.r.postScale(width2, width2);
                    v0aVar.h.setLocalMatrix(v0aVar.r);
                    v0aVar.n.setAlpha((int) (v0aVar.s * 255.0f));
                    canvas3.drawRect(0.0f, 0.0f, getWidth(), getHeight(), v0aVar.n);
                }
                if (v0aVar.X && (ec2Var = v0aVar.P) != null) {
                    ec2Var.setVisibility(4);
                    v0aVar.X = false;
                }
                super.dispatchDraw(canvas);
                return;
            case 21:
                n2a n2aVar = (n2a) obj;
                ImageReceiver imageReceiver2 = n2aVar.b;
                Rect rect = n2aVar.e;
                y3a y3aVar = n2aVar.Q;
                h3a h3aVar = n2aVar.a;
                if (n2aVar.n != null && n2aVar.r != null) {
                    canvas3.save();
                    canvas3.scale(12.0f, 12.0f);
                    n2aVar.r.setAlpha((int) (n2aVar.J * 255.0f));
                    canvas3.drawBitmap(n2aVar.n, 0.0f, 0.0f, n2aVar.r);
                    canvas3.restore();
                }
                super.dispatchDraw(canvas);
                if (h3aVar != null) {
                    Drawable drawable2 = h3aVar.F;
                    if (drawable2 != null) {
                        if (n2aVar.y) {
                            f3 = 2.0f;
                            f2 = 255.0f;
                            drawable2.setColorFilter(new PorterDuffColorFilter(en2.f(n2aVar.J, y3aVar.o1, y3aVar.g1), PorterDuff.Mode.MULTIPLY));
                        } else {
                            f2 = 255.0f;
                            f3 = 2.0f;
                            drawable2.setColorFilter(y3aVar.l1);
                        }
                        drawable2.setAlpha((int) ((1.0f - n2aVar.J) * f2));
                        RectF rectF = gl.P;
                        rectF.set(rect);
                        float f9 = h3aVar.O;
                        if (f9 == 0.0f && h3aVar.T <= 0.0f) {
                            max = 1.0f;
                        } else {
                            max = (((1.0f - Math.max(h3aVar.T * 0.8f, f9)) * 0.2f) + 0.8f) * 1.0f;
                        }
                        Rect rect2 = gl.Q;
                        rect2.set((int) (rectF.centerX() - ((rectF.width() / f3) * max)), (int) (rectF.centerY() - ((rectF.height() / f3) * max)), (int) (((rectF.width() / f3) * max) + rectF.centerX()), (int) (((rectF.height() / f3) * max) + rectF.centerY()));
                        float f10 = 1.0f - ((1.0f - n2aVar.J) * (1.0f - h3aVar.P));
                        canvas3.save();
                        if (f10 < 1.0f) {
                            canvas3.translate(rect2.left, rect2.top);
                            canvas3.scale(1.0f, f10, 0.0f, 0.0f);
                            canvas3.skew((1.0f - f10) * (1.0f - ((h3aVar.Q * f3) / 8.0f)), 0.0f);
                            canvas3.translate(-rect2.left, -rect2.top);
                        }
                        canvas3.clipRect(0.0f, 0.0f, getWidth(), (n2aVar.J * gl.M(45.0f)) + n2aVar.G);
                        drawable2.setBounds(rect2);
                        drawable2.draw(canvas3);
                        canvas3.restore();
                        int i7 = h3aVar.Q;
                        if (i7 == 0) {
                            rect2.offset(gl.M(f10 * 8.0f), 0);
                        } else if (i7 == 1) {
                            rect2.offset(gl.M(f10 * 4.0f), 0);
                        } else if (i7 == 6) {
                            rect2.offset(-gl.M(f10 * (-4.0f)), 0);
                        } else if (i7 == 7) {
                            rect2.offset(gl.M(f10 * (-8.0f)), 0);
                        }
                        ko5Var = null;
                        canvas3.saveLayerAlpha(rect2.left, rect2.top, rect2.right, rect2.bottom, (int) ((1.0f - n2aVar.J) * f2), 31);
                        canvas3 = canvas3;
                        canvas3.clipRect(rect2);
                        canvas3.translate((int) (y3aVar.b0.getX() + y3aVar.p0.getX() + n2aVar.E), y3aVar.b0.getY() + ((int) y3aVar.p0.getY()) + n2aVar.F);
                        y3aVar.p0.draw(canvas3);
                        canvas3.restore();
                    } else {
                        ko5Var = null;
                        if (h3aVar.s && (imageReceiver = h3aVar.h) != null) {
                            imageReceiver.setAlpha(1.0f - n2aVar.J);
                            h3aVar.h.j0(rect);
                            h3aVar.h.h(canvas3, null);
                        }
                    }
                } else {
                    ko5Var = null;
                }
                if (imageReceiver2 != null) {
                    imageReceiver2.setAlpha(n2aVar.J);
                    imageReceiver2.j0(rect);
                    imageReceiver2.h(canvas3, ko5Var);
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
                    for (za4 za4Var : ((zn7) this.b).Y) {
                        za4Var.a.e();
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
                for (za4 za4Var : ((zn7) obj).Y) {
                    za4Var.a.e();
                }
                return super.dispatchKeyEvent(keyEvent);
            case 22:
                lx1 lx1Var = (lx1) obj;
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && lx1Var.isShowing()) {
                    lx1Var.dismiss();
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
                    ((ww9) obj).onBackPressed();
                    return true;
                }
                return super.dispatchKeyEventPreIme(keyEvent);
            case 19:
            default:
                return super.dispatchKeyEventPreIme(keyEvent);
            case 20:
                if (keyEvent != null && keyEvent.getKeyCode() == 4 && keyEvent.getAction() == 1) {
                    ((v0a) obj).dismiss();
                    return true;
                }
                return super.dispatchKeyEventPreIme(keyEvent);
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        nka[] nkaVarArr;
        nka nkaVar;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 4:
                jn6 jn6Var = (jn6) obj;
                in6 in6Var = jn6Var.S;
                if (in6Var != null && (nkaVar = (nkaVarArr = in6Var.n0)[0]) != null && nkaVar.h.getFastScroll() != null && nkaVarArr[0].h.getFastScroll().n) {
                    return jn6Var.S.I(motionEvent);
                }
                in6 in6Var2 = jn6Var.S;
                if (in6Var2 != null && in6Var2.A(motionEvent)) {
                    return true;
                }
                return super.dispatchTouchEvent(motionEvent);
            case 5:
                zn7 zn7Var = (zn7) obj;
                for (za4 za4Var : zn7Var.Y) {
                    za4Var.a.e();
                }
                zn7Var.a0.d(motionEvent.getDownTime());
                return super.dispatchTouchEvent(motionEvent);
            case 25:
                ina inaVar = (ina) obj;
                if (motionEvent.getActionMasked() == 0 && (inaVar.e0 || motionEvent.getY() >= inaVar.b0)) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            case 27:
                if (((b2b) obj).u0) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override
    public final boolean drawChild(android.graphics.Canvas r10, android.view.View r11, long r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f36.drawChild(android.graphics.Canvas, android.view.View, long):boolean");
    }

    @Override
    public final void onAttachedToWindow() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 3:
                super.onAttachedToWindow();
                gl.e3(((hl6) obj).r0, 500L);
                return;
            case 21:
                super.onAttachedToWindow();
                ImageReceiver imageReceiver = ((n2a) obj).b;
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
                gl.r(((hl6) obj).r0);
                return;
            case 21:
                super.onDetachedFromWindow();
                ImageReceiver imageReceiver = ((n2a) obj).b;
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
        f36 f36Var;
        jp6 jp6Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 10:
                vb8 vb8Var = (vb8) obj;
                Rect rect = vb8Var.G0;
                Rect rect2 = vb8Var.F0;
                Paint paint = vb8Var.H0;
                cpa cpaVar = vb8Var.x0;
                Bitmap bitmap = vb8Var.C0;
                if (vb8Var.B0 != null) {
                    canvas.save();
                    float d = vb8Var.w0.d(vb8Var.v0);
                    canvas.scale(1.0f - (d * 2.0f), 1.0f, cpaVar.a / 2.0f, 0.0f);
                    canvas.skew(0.0f, me4.z(1.0f, d, d * 4.0f, 0.25f));
                    float d2 = vb8Var.A0.d(vb8Var.z0);
                    if (!vb8Var.z0) {
                        canvas.save();
                        paint.setAlpha((int) ((1.0f - d2) * 255.0f));
                        if (bitmap != null) {
                            canvas.translate(f36Var.getWidth() / 2.0f, f36Var.getHeight() / 2.0f);
                            canvas.rotate(vb8Var.y0);
                            float max = Math.max(cpaVar.a / bitmap.getWidth(), cpaVar.b / bitmap.getHeight());
                            canvas.scale(max, max);
                            if (vb8Var.J0 != null) {
                                canvas.rotate(-vb8Var.getOrientation());
                                int contentWidth = vb8Var.getContentWidth();
                                int contentHeight = vb8Var.getContentHeight();
                                if (((vb8Var.getOrientation() + vb8Var.J0.k) / 90) % 2 == 1) {
                                    contentWidth = vb8Var.getContentHeight();
                                    contentHeight = vb8Var.getContentWidth();
                                }
                                jp6 jp6Var2 = vb8Var.J0;
                                float f = jp6Var2.e;
                                float f2 = jp6Var2.f;
                                float f3 = contentWidth;
                                float f4 = contentHeight;
                                canvas.clipRect(((-contentWidth) * f) / 2.0f, ((-contentHeight) * f2) / 2.0f, (f * f3) / 2.0f, (f2 * f4) / 2.0f);
                                float f5 = vb8Var.J0.c;
                                canvas.scale(f5, f5);
                                jp6 jp6Var3 = vb8Var.J0;
                                canvas.translate(jp6Var3.a * f3, jp6Var3.b * f4);
                                canvas.rotate(vb8Var.J0.d + jp6Var.k);
                                if (vb8Var.J0.l) {
                                    canvas.scale(-1.0f, 1.0f);
                                }
                                canvas.rotate(vb8Var.getOrientation());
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
                pma pmaVar = (pma) obj;
                Drawable drawable = pmaVar.n1;
                drawable.setBounds(0, pmaVar.p1 - pmaVar.t0, getMeasuredWidth(), getMeasuredHeight());
                drawable.draw(canvas);
                return;
            case 28:
                l6b l6bVar = (l6b) obj;
                ImageReceiver imageReceiver = l6bVar.z0;
                cpa cpaVar2 = l6bVar.x0;
                if (l6bVar.y0 != null) {
                    canvas.save();
                    float d3 = l6bVar.w0.d(l6bVar.v0);
                    canvas.scale(1.0f - (d3 * 2.0f), 1.0f, cpaVar2.a / 2.0f, 0.0f);
                    canvas.skew(0.0f, me4.z(1.0f, d3, 4.0f * d3, 0.25f));
                    imageReceiver.i0(0.0f, 0.0f, (int) cpaVar2.a, (int) cpaVar2.b);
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
                accessibilityNodeInfo.setText(sc6.G(((u98) obj).b.size(), "AccDescrSendPhotos", new Object[0]));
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
                accessibilityNodeInfo.setText(sc6.G(((jb8) obj).b.size(), "AccDescrSendPhotos", new Object[0]));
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
                pma pmaVar = (pma) obj;
                if (motionEvent.getAction() == 0 && pmaVar.p1 != 0 && motionEvent.getY() < pmaVar.p1) {
                    pmaVar.dismiss();
                    return true;
                }
                return super.onInterceptTouchEvent(motionEvent);
            default:
                return super.onInterceptTouchEvent(motionEvent);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        ppa[] ppaVarArr;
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
                vi6 vi6Var = (vi6) obj;
                for (ppa ppaVar : vi6Var.b) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ppaVar.getLayoutParams();
                    int M2 = gl.M(16.0f) + getHeight();
                    if (!ppaVar.a() && vi6Var.c.getVisibility() == 0) {
                        M2 += gl.M(230.0f);
                    }
                    ppaVar.layout(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, getWidth() - marginLayoutParams.rightMargin, M2);
                }
                return;
            case 2:
                super.onLayout(z, i, i2, i3, i4);
                kk6 kk6Var = (kk6) obj;
                kk6Var.j0();
                kk6Var.h0();
                kk6Var.d0();
                return;
            case 18:
                super.onLayout(z, i, i2, i3, i4);
                ww9 ww9Var = (ww9) obj;
                f36 f36Var = ww9Var.s;
                jpa jpaVar = ww9Var.w;
                Drawable drawable = ww9Var.F;
                if (drawable != null) {
                    Rect bounds = drawable.getBounds();
                    if (ww9Var.y != null) {
                        float f2 = ww9Var.I;
                        float f3 = bounds.left + f2;
                        float f4 = bounds.right + f2;
                        float f5 = ww9Var.J;
                        float f6 = bounds.top + f5;
                        float f7 = bounds.bottom + f5;
                        if (!ww9Var.M) {
                            int i7 = ((f4 - frameLayout.getMeasuredWidth()) > gl.M(8.0f) ? 1 : ((f4 - frameLayout.getMeasuredWidth()) == gl.M(8.0f) ? 0 : -1));
                            ViewGroup viewGroup = ww9Var.E;
                            if (i7 < 0) {
                                viewGroup.setPivotX(gl.M(6.0f));
                                ww9Var.y.setX(Math.min(jpaVar.getWidth() - ww9Var.y.getWidth(), f3 - gl.M(10.0f)) - jpaVar.getX());
                                z2 = false;
                                f = 16.0f;
                            } else {
                                viewGroup.setPivotX(viewGroup.getMeasuredWidth() - gl.M(6.0f));
                                f = 16.0f;
                                ww9Var.y.setX(Math.max(gl.M(8.0f), (gl.M(4.0f) + f4) - ww9Var.y.getMeasuredWidth()) - jpaVar.getX());
                                z2 = true;
                            }
                            float x = ww9Var.y.getX();
                            if (z2) {
                                M = ((x + ww9Var.y.getWidth()) - gl.M(6.0f)) - f4;
                            } else {
                                M = (x + gl.M(10.0f)) - f3;
                            }
                            ww9Var.H = M;
                        } else {
                            f = 16.0f;
                            z2 = false;
                        }
                        if (ww9Var.G != null) {
                            i5 = gl.M(21.0f);
                        } else {
                            i5 = 0;
                        }
                        float f8 = f7 + i5;
                        int i8 = ((ww9Var.y.getMeasuredHeight() + f8) > (f36Var.getMeasuredHeight() - gl.M(f)) ? 1 : ((ww9Var.y.getMeasuredHeight() + f8) == (f36Var.getMeasuredHeight() - gl.M(f)) ? 0 : -1));
                        ViewGroup viewGroup2 = ww9Var.E;
                        if (i8 > 0) {
                            viewGroup2.setPivotY(viewGroup2.getMeasuredHeight() - gl.M(6.0f));
                            ww9Var.y.setY(((f6 - gl.M(4.0f)) - ww9Var.y.getMeasuredHeight()) - jpaVar.getY());
                            z3 = true;
                        } else {
                            viewGroup2.setPivotY(gl.M(6.0f));
                            ww9Var.y.setY(Math.min((f36Var.getHeight() - ww9Var.y.getMeasuredHeight()) - gl.M(f), f8) - jpaVar.getY());
                        }
                        gv5 gv5Var = ww9Var.x;
                        gv5Var.M = true;
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = gv5Var.I;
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
                st stVar = secretMediaViewer.e;
                stVar.layout(i6, 0, stVar.getMeasuredWidth() + i6, secretMediaViewer.e.getMeasuredHeight());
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
                ((v0a) obj).d();
                return;
            case 21:
                super.onLayout(z, i, i2, i3, i4);
                n2a n2aVar = (n2a) obj;
                Context context = n2aVar.getContext();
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
                    Bitmap bitmap = n2aVar.n;
                    if (bitmap == null || bitmap.getWidth() != decorView.getMeasuredWidth() || n2aVar.n.getHeight() != decorView.getMeasuredHeight()) {
                        n2aVar.f();
                        return;
                    }
                    return;
                }
                return;
            case 24:
                super.onLayout(z, i, i2, i3, i4);
                ((pma) obj).F0();
                return;
            default:
                super.onLayout(z, i, i2, i3, i4);
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        ppa[] ppaVarArr;
        int p0;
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
                vi6 vi6Var = (vi6) obj;
                for (ppa ppaVar : vi6Var.b) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ppaVar.getLayoutParams();
                    int M = gl.M(16.0f) + (measuredHeight2 - marginLayoutParams.topMargin);
                    if (!ppaVar.a() && vi6Var.c.getVisibility() == 0) {
                        M += gl.M(230.0f);
                    }
                    ppaVar.measure(View.MeasureSpec.makeMeasureSpec((measuredWidth - marginLayoutParams.rightMargin) - marginLayoutParams.leftMargin, 1073741824), View.MeasureSpec.makeMeasureSpec(M, 1073741824));
                }
                return;
            case 5:
                zn7 zn7Var = (zn7) obj;
                int p02 = zn7Var.p0();
                int i4 = 0;
                while (true) {
                    wn7[] wn7VarArr = zn7Var.b;
                    if (i4 < wn7VarArr.length) {
                        wn7 wn7Var = wn7VarArr[i4];
                        if (i4 == 2) {
                            p0 = zn7Var.r0();
                        } else {
                            p0 = zn7Var.p0() - gl.M(9.0f);
                        }
                        int M2 = gl.M(48.0f) + p0;
                        vn7 vn7Var = wn7Var.f;
                        if (vn7Var != null && vn7Var.getPaddingTop() != M2) {
                            vn7 vn7Var2 = wn7Var.f;
                            vn7Var2.setPadding(0, M2, 0, vn7Var2.getPaddingBottom());
                        }
                        sa4 sa4Var = wn7Var.h;
                        if (sa4Var != null) {
                            sa4Var.setIndicatorTop(M2);
                        }
                        i4++;
                    } else {
                        zn7Var.T0();
                        qn7 qn7Var = zn7Var.K;
                        if (qn7Var != null && qn7Var.getLayoutParams().height != gl.M(8.0f) + p02) {
                            zn7Var.K.getLayoutParams().height = gl.M(8.0f) + p02;
                            zn7Var.K.requestLayout();
                        }
                        super.onMeasure(i, i2);
                        return;
                    }
                }
                break;
            case 6:
                g68 g68Var = (g68) obj;
                FrameLayout frameLayout = g68Var.M;
                if (frameLayout != null) {
                    ((ViewGroup.MarginLayoutParams) frameLayout.getLayoutParams()).height = a.getCurrentActionBarHeight();
                    ((ViewGroup.MarginLayoutParams) g68Var.M.getLayoutParams()).topMargin = gl.m;
                }
                super.onMeasure(i, i2);
                return;
            case 13:
                an8 an8Var = (an8) obj;
                if (an8Var.K0) {
                    an8Var.t1 = View.MeasureSpec.getSize(i);
                } else {
                    an8Var.t1 = (int) (Math.min(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2)) * 0.8f);
                }
                super.onMeasure(i, i2);
                return;
            case 14:
                super.onMeasure(i, i2);
                on8 on8Var = (on8) ((ox0) obj).d;
                r94 r94Var = on8Var.m2;
                if (r94Var != null) {
                    top = r94Var.getTop();
                    measuredHeight = on8Var.m2.getMeasuredHeight();
                } else {
                    View view = on8Var.w2;
                    if (view != null) {
                        top = view.getTop();
                        measuredHeight = on8Var.w2.getMeasuredHeight();
                    } else {
                        f = 0.0f;
                        on8Var.l2.setTranslationY(f - (ubVar.getMeasuredHeight() / 2.0f));
                        return;
                    }
                }
                f = (measuredHeight / 2.0f) + top;
                on8Var.l2.setTranslationY(f - (ubVar.getMeasuredHeight() / 2.0f));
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
                pma pmaVar = (pma) obj;
                ry9 ry9Var = pmaVar.l1;
                int size3 = View.MeasureSpec.getSize(i2) - gl.m;
                getMeasuredWidth();
                int y = ck9.y(54.0f, me6.g(), ck9.w(56.0f, gl.M(56.0f), 1));
                int i7 = size3 / 5;
                if (y < i7 * 3) {
                    i3 = gl.M(8.0f);
                } else {
                    i3 = i7 << 1;
                    if (y < size3) {
                        i3 -= size3 - y;
                    }
                }
                if (ry9Var.getPaddingTop() != i3) {
                    pmaVar.q1 = true;
                    ry9Var.setPadding(0, i3, 0, gl.M(8.0f));
                    pmaVar.q1 = false;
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
                ww9 ww9Var = (ww9) this.b;
                uk0.c(ww9Var.h, ww9Var.s);
                ViewGroup viewGroup = ww9Var.E;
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
                ((ymc) obj).U.onTouchEvent(motionEvent);
                return super.onTouchEvent(motionEvent);
            case 24:
                if (((pma) obj).J || !super.onTouchEvent(motionEvent)) {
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
                l99 l99Var = (l99) obj;
                super.requestLayout();
                try {
                    measure(View.MeasureSpec.makeMeasureSpec(l99Var.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(l99Var.getMeasuredHeight(), 1073741824));
                    layout(0, 0, l99Var.c1.getMeasuredWidth(), l99Var.c1.getMeasuredHeight());
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 24:
                if (!((pma) obj).q1) {
                    super.requestLayout();
                    return;
                }
                return;
            case 29:
                if (!((i7b) obj).a2) {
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
                ((gea) obj).n0();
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
                Drawable[] drawableArr = PhotoViewer.d9;
                ((PhotoViewer) obj).H0();
                return;
            case 26:
                super.setTranslationY(f);
                vva vvaVar = ((kxa) obj).Z1;
                if (vvaVar != null && vvaVar.getVisibility() == 0) {
                    vvaVar.invalidate();
                    return;
                }
                return;
            default:
                super.setTranslationY(f);
                return;
        }
    }

    public f36(l6b l6bVar, Context context) {
        super(context);
        this.a = (byte) 28;
        this.b = l6bVar;
        setWillNotDraw(false);
    }

    public f36(vb8 vb8Var, Context context) {
        super(context);
        this.a = (byte) 10;
        this.b = vb8Var;
        setWillNotDraw(false);
    }

    public f36(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }

    private final void a(Configuration configuration) {
    }
}
