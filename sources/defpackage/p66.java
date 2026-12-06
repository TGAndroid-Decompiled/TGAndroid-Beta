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
public final class p66 extends FrameLayout {
    public final byte a;
    public final Object b;

    public p66(gsa gsaVar, Context context) {
        super(context);
        this.a = (byte) 25;
        this.b = gsaVar;
        setClipChildren(false);
        setClipToPadding(false);
    }

    @Override
    public final WindowInsets dispatchApplyWindowInsets(WindowInsets windowInsets) {
        switch (this.a) {
            case 0:
                Typeface typeface = ul.a;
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
        qd2 qd2Var;
        ur5 ur5Var;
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
                wn6 wn6Var = (wn6) obj;
                int i4 = svb.a7;
                int themedColor = wn6Var.getThemedColor(i4);
                int i5 = svb.d6;
                int themedColor2 = wn6Var.getThemedColor(i5);
                eqc eqcVar = wn6Var.c;
                if (eqcVar != null) {
                    f = eqcVar.n(wn6Var.w ? 1 : 0);
                } else {
                    f = 1.0f;
                }
                int f5 = qo2.f(f, themedColor, themedColor2);
                int i6 = wn6Var.Q;
                if (i6 != 0) {
                    canvas3.drawRect(0.0f, 0.0f, i6, getHeight(), svb.l0(f5));
                }
                if (wn6Var.R != 0) {
                    canvas.drawRect(getWidth() - wn6Var.R, 0.0f, getWidth(), getHeight(), svb.l0(f5));
                }
                super.dispatchDraw(canvas);
                wn6Var.d0();
                n35 n35Var = wn6Var.W;
                int themedColor3 = wn6Var.getThemedColor(i4);
                int themedColor4 = wn6Var.getThemedColor(i5);
                eqc eqcVar2 = wn6Var.c;
                if (eqcVar2 != null) {
                    f4 = eqcVar2.n(wn6Var.w ? 1 : 0);
                }
                n35Var.a(qo2.f(f4, themedColor3, themedColor4));
                tn6 tn6Var = wn6Var.L;
                if (tn6Var != null) {
                    tn6Var.invalidate();
                    return;
                }
                return;
            case 18:
                o1a o1aVar = (o1a) obj;
                if (o1aVar.r > 0.0f && o1aVar.e != null) {
                    o1aVar.f.reset();
                    float width = getWidth() / o1aVar.c.getWidth();
                    o1aVar.f.postScale(width, width);
                    o1aVar.d.setLocalMatrix(o1aVar.f);
                    o1aVar.e.setAlpha((int) (o1aVar.r * 255.0f));
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), o1aVar.e);
                } else {
                    canvas2 = canvas;
                }
                super.dispatchDraw(canvas);
                Drawable drawable = o1aVar.F;
                if (drawable != null) {
                    drawable.setAlpha((int) (o1aVar.r * 255.0f));
                    canvas2.save();
                    float f6 = o1aVar.I;
                    float f7 = o1aVar.H;
                    float f8 = o1aVar.r;
                    canvas2.translate((f7 * f8) + f6, (0.0f * f8) + o1aVar.J);
                    float T1 = ul.T1(ul.T1(Math.min(o1aVar.K, o1aVar.L), Math.max(o1aVar.K, o1aVar.L), 0.75f), 1.0f, o1aVar.r);
                    canvas2.scale(T1, T1, ((o1aVar.F.getBounds().width() / 2.0f) * o1aVar.K) + (-o1aVar.I) + o1aVar.F.getBounds().left, ((o1aVar.F.getBounds().height() / 2.0f) * o1aVar.L) + (-o1aVar.J) + o1aVar.F.getBounds().top);
                    lm0 lm0Var = o1aVar.G;
                    if (lm0Var != null) {
                        lm0Var.setAlpha((int) (o1aVar.r * 255.0f));
                        o1aVar.G.draw(canvas2);
                    }
                    o1aVar.F.draw(canvas2);
                    canvas2.restore();
                    return;
                }
                return;
            case 20:
                n5a n5aVar = (n5a) obj;
                if (n5aVar.s > 0.0f && n5aVar.n != null) {
                    n5aVar.r.reset();
                    float width2 = getWidth() / n5aVar.f.getWidth();
                    n5aVar.r.postScale(width2, width2);
                    n5aVar.h.setLocalMatrix(n5aVar.r);
                    n5aVar.n.setAlpha((int) (n5aVar.s * 255.0f));
                    canvas3.drawRect(0.0f, 0.0f, getWidth(), getHeight(), n5aVar.n);
                }
                if (n5aVar.X && (qd2Var = n5aVar.P) != null) {
                    qd2Var.setVisibility(4);
                    n5aVar.X = false;
                }
                super.dispatchDraw(canvas);
                return;
            case 21:
                g7a g7aVar = (g7a) obj;
                ImageReceiver imageReceiver2 = g7aVar.b;
                Rect rect = g7aVar.e;
                r8a r8aVar = g7aVar.Q;
                a8a a8aVar = g7aVar.a;
                if (g7aVar.n != null && g7aVar.r != null) {
                    canvas3.save();
                    canvas3.scale(12.0f, 12.0f);
                    g7aVar.r.setAlpha((int) (g7aVar.J * 255.0f));
                    canvas3.drawBitmap(g7aVar.n, 0.0f, 0.0f, g7aVar.r);
                    canvas3.restore();
                }
                super.dispatchDraw(canvas);
                if (a8aVar != null) {
                    Drawable drawable2 = a8aVar.F;
                    if (drawable2 != null) {
                        if (g7aVar.y) {
                            f3 = 2.0f;
                            f2 = 255.0f;
                            drawable2.setColorFilter(new PorterDuffColorFilter(qo2.f(g7aVar.J, r8aVar.o1, r8aVar.g1), PorterDuff.Mode.MULTIPLY));
                        } else {
                            f2 = 255.0f;
                            f3 = 2.0f;
                            drawable2.setColorFilter(r8aVar.l1);
                        }
                        drawable2.setAlpha((int) ((1.0f - g7aVar.J) * f2));
                        RectF rectF = ul.P;
                        rectF.set(rect);
                        float f9 = a8aVar.O;
                        if (f9 == 0.0f && a8aVar.T <= 0.0f) {
                            max = 1.0f;
                        } else {
                            max = (((1.0f - Math.max(a8aVar.T * 0.8f, f9)) * 0.2f) + 0.8f) * 1.0f;
                        }
                        Rect rect2 = ul.Q;
                        rect2.set((int) (rectF.centerX() - ((rectF.width() / f3) * max)), (int) (rectF.centerY() - ((rectF.height() / f3) * max)), (int) (((rectF.width() / f3) * max) + rectF.centerX()), (int) (((rectF.height() / f3) * max) + rectF.centerY()));
                        float f10 = 1.0f - ((1.0f - g7aVar.J) * (1.0f - a8aVar.P));
                        canvas3.save();
                        if (f10 < 1.0f) {
                            canvas3.translate(rect2.left, rect2.top);
                            canvas3.scale(1.0f, f10, 0.0f, 0.0f);
                            canvas3.skew((1.0f - f10) * (1.0f - ((a8aVar.Q * f3) / 8.0f)), 0.0f);
                            canvas3.translate(-rect2.left, -rect2.top);
                        }
                        canvas3.clipRect(0.0f, 0.0f, getWidth(), (g7aVar.J * ul.M(45.0f)) + g7aVar.G);
                        drawable2.setBounds(rect2);
                        drawable2.draw(canvas3);
                        canvas3.restore();
                        int i7 = a8aVar.Q;
                        if (i7 == 0) {
                            rect2.offset(ul.M(f10 * 8.0f), 0);
                        } else if (i7 == 1) {
                            rect2.offset(ul.M(f10 * 4.0f), 0);
                        } else if (i7 == 6) {
                            rect2.offset(-ul.M(f10 * (-4.0f)), 0);
                        } else if (i7 == 7) {
                            rect2.offset(ul.M(f10 * (-8.0f)), 0);
                        }
                        ur5Var = null;
                        canvas3.saveLayerAlpha(rect2.left, rect2.top, rect2.right, rect2.bottom, (int) ((1.0f - g7aVar.J) * f2), 31);
                        canvas3 = canvas3;
                        canvas3.clipRect(rect2);
                        canvas3.translate((int) (r8aVar.b0.getX() + r8aVar.p0.getX() + g7aVar.E), r8aVar.b0.getY() + ((int) r8aVar.p0.getY()) + g7aVar.F);
                        r8aVar.p0.draw(canvas3);
                        canvas3.restore();
                    } else {
                        ur5Var = null;
                        if (a8aVar.s && (imageReceiver = a8aVar.h) != null) {
                            imageReceiver.setAlpha(1.0f - g7aVar.J);
                            a8aVar.h.j0(rect);
                            a8aVar.h.h(canvas3, null);
                        }
                    }
                } else {
                    ur5Var = null;
                }
                if (imageReceiver2 != null) {
                    imageReceiver2.setAlpha(g7aVar.J);
                    imageReceiver2.j0(rect);
                    imageReceiver2.h(canvas3, ur5Var);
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
                    for (jd4 jd4Var : ((rr7) this.b).Z) {
                        jd4Var.a.e();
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
                for (jd4 jd4Var : ((rr7) obj).Z) {
                    jd4Var.a.e();
                }
                return super.dispatchKeyEvent(keyEvent);
            case 22:
                py1 py1Var = (py1) obj;
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && py1Var.isShowing()) {
                    py1Var.dismiss();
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
                    ((o1a) obj).onBackPressed();
                    return true;
                }
                return super.dispatchKeyEventPreIme(keyEvent);
            case 19:
            default:
                return super.dispatchKeyEventPreIme(keyEvent);
            case 20:
                if (keyEvent != null && keyEvent.getKeyCode() == 4 && keyEvent.getAction() == 1) {
                    ((n5a) obj).dismiss();
                    return true;
                }
                return super.dispatchKeyEventPreIme(keyEvent);
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        jpa[] jpaVarArr;
        jpa jpaVar;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 4:
                vq6 vq6Var = (vq6) obj;
                uq6 uq6Var = vq6Var.S;
                if (uq6Var != null && (jpaVar = (jpaVarArr = uq6Var.n0)[0]) != null && jpaVar.h.getFastScroll() != null && jpaVarArr[0].h.getFastScroll().n) {
                    return vq6Var.S.K(motionEvent);
                }
                uq6 uq6Var2 = vq6Var.S;
                if (uq6Var2 != null && uq6Var2.B(motionEvent)) {
                    return true;
                }
                return super.dispatchTouchEvent(motionEvent);
            case 5:
                rr7 rr7Var = (rr7) obj;
                for (jd4 jd4Var : rr7Var.Z) {
                    jd4Var.a.e();
                }
                rr7Var.b0.d(motionEvent.getDownTime());
                return super.dispatchTouchEvent(motionEvent);
            case 25:
                gsa gsaVar = (gsa) obj;
                if (motionEvent.getActionMasked() == 0 && (gsaVar.e0 || motionEvent.getY() >= gsaVar.b0)) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            case 27:
                if (((c7b) obj).u0) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override
    public final boolean drawChild(android.graphics.Canvas r10, android.view.View r11, long r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p66.drawChild(android.graphics.Canvas, android.view.View, long):boolean");
    }

    @Override
    public final void onAttachedToWindow() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 3:
                super.onAttachedToWindow();
                ul.f3(((to6) obj).r0, 500L);
                return;
            case 21:
                super.onAttachedToWindow();
                ImageReceiver imageReceiver = ((g7a) obj).b;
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
                ul.r(((to6) obj).r0);
                return;
            case 21:
                super.onDetachedFromWindow();
                ImageReceiver imageReceiver = ((g7a) obj).b;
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
        p66 p66Var;
        us6 us6Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 10:
                lg8 lg8Var = (lg8) obj;
                Rect rect = lg8Var.G0;
                Rect rect2 = lg8Var.F0;
                Paint paint = lg8Var.H0;
                fua fuaVar = lg8Var.x0;
                Bitmap bitmap = lg8Var.C0;
                if (lg8Var.B0 != null) {
                    canvas.save();
                    float d = lg8Var.w0.d(lg8Var.v0);
                    canvas.scale(1.0f - (d * 2.0f), 1.0f, fuaVar.a / 2.0f, 0.0f);
                    canvas.skew(0.0f, xg4.z(1.0f, d, d * 4.0f, 0.25f));
                    float d2 = lg8Var.A0.d(lg8Var.z0);
                    if (!lg8Var.z0) {
                        canvas.save();
                        paint.setAlpha((int) ((1.0f - d2) * 255.0f));
                        if (bitmap != null) {
                            canvas.translate(p66Var.getWidth() / 2.0f, p66Var.getHeight() / 2.0f);
                            canvas.rotate(lg8Var.y0);
                            float max = Math.max(fuaVar.a / bitmap.getWidth(), fuaVar.b / bitmap.getHeight());
                            canvas.scale(max, max);
                            if (lg8Var.J0 != null) {
                                canvas.rotate(-lg8Var.getOrientation());
                                int contentWidth = lg8Var.getContentWidth();
                                int contentHeight = lg8Var.getContentHeight();
                                if (((lg8Var.getOrientation() + lg8Var.J0.k) / 90) % 2 == 1) {
                                    contentWidth = lg8Var.getContentHeight();
                                    contentHeight = lg8Var.getContentWidth();
                                }
                                us6 us6Var2 = lg8Var.J0;
                                float f = us6Var2.e;
                                float f2 = us6Var2.f;
                                float f3 = contentWidth;
                                float f4 = contentHeight;
                                canvas.clipRect(((-contentWidth) * f) / 2.0f, ((-contentHeight) * f2) / 2.0f, (f * f3) / 2.0f, (f2 * f4) / 2.0f);
                                float f5 = lg8Var.J0.c;
                                canvas.scale(f5, f5);
                                us6 us6Var3 = lg8Var.J0;
                                canvas.translate(us6Var3.a * f3, us6Var3.b * f4);
                                canvas.rotate(lg8Var.J0.d + us6Var.k);
                                if (lg8Var.J0.l) {
                                    canvas.scale(-1.0f, 1.0f);
                                }
                                canvas.rotate(lg8Var.getOrientation());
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
                nra nraVar = (nra) obj;
                Drawable drawable = nraVar.j1;
                drawable.setBounds(0, nraVar.l1 - nraVar.r0, getMeasuredWidth(), getMeasuredHeight());
                drawable.draw(canvas);
                return;
            case 28:
                mbb mbbVar = (mbb) obj;
                ImageReceiver imageReceiver = mbbVar.z0;
                fua fuaVar2 = mbbVar.x0;
                if (mbbVar.y0 != null) {
                    canvas.save();
                    float d3 = mbbVar.w0.d(mbbVar.v0);
                    canvas.scale(1.0f - (d3 * 2.0f), 1.0f, fuaVar2.a / 2.0f, 0.0f);
                    canvas.skew(0.0f, xg4.z(1.0f, d3, 4.0f * d3, 0.25f));
                    imageReceiver.i0(0.0f, 0.0f, (int) fuaVar2.a, (int) fuaVar2.b);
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
                accessibilityNodeInfo.setText(fg6.G(((le8) obj).b.size(), "AccDescrSendPhotos", new Object[0]));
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
                accessibilityNodeInfo.setText(fg6.G(((zf8) obj).b.size(), "AccDescrSendPhotos", new Object[0]));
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
                nra nraVar = (nra) obj;
                if (motionEvent.getAction() == 0 && nraVar.l1 != 0 && motionEvent.getY() < nraVar.l1) {
                    nraVar.dismiss();
                    return true;
                }
                return super.onInterceptTouchEvent(motionEvent);
            default:
                return super.onInterceptTouchEvent(motionEvent);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        qua[] quaVarArr;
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
                im6 im6Var = (im6) obj;
                for (qua quaVar : im6Var.b) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) quaVar.getLayoutParams();
                    int M2 = ul.M(16.0f) + getHeight();
                    if (!quaVar.a() && im6Var.c.getVisibility() == 0) {
                        M2 += ul.M(230.0f);
                    }
                    quaVar.layout(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, getWidth() - marginLayoutParams.rightMargin, M2);
                }
                return;
            case 2:
                super.onLayout(z, i, i2, i3, i4);
                wn6 wn6Var = (wn6) obj;
                wn6Var.l0();
                wn6Var.j0();
                wn6Var.f0();
                return;
            case 18:
                super.onLayout(z, i, i2, i3, i4);
                o1a o1aVar = (o1a) obj;
                p66 p66Var = o1aVar.s;
                kua kuaVar = o1aVar.w;
                Drawable drawable = o1aVar.F;
                if (drawable != null) {
                    Rect bounds = drawable.getBounds();
                    if (o1aVar.y != null) {
                        float f2 = o1aVar.I;
                        float f3 = bounds.left + f2;
                        float f4 = bounds.right + f2;
                        float f5 = o1aVar.J;
                        float f6 = bounds.top + f5;
                        float f7 = bounds.bottom + f5;
                        if (!o1aVar.M) {
                            int i7 = ((f4 - frameLayout.getMeasuredWidth()) > ul.M(8.0f) ? 1 : ((f4 - frameLayout.getMeasuredWidth()) == ul.M(8.0f) ? 0 : -1));
                            ViewGroup viewGroup = o1aVar.E;
                            if (i7 < 0) {
                                viewGroup.setPivotX(ul.M(6.0f));
                                o1aVar.y.setX(Math.min(kuaVar.getWidth() - o1aVar.y.getWidth(), f3 - ul.M(10.0f)) - kuaVar.getX());
                                z2 = false;
                                f = 16.0f;
                            } else {
                                viewGroup.setPivotX(viewGroup.getMeasuredWidth() - ul.M(6.0f));
                                f = 16.0f;
                                o1aVar.y.setX(Math.max(ul.M(8.0f), (ul.M(4.0f) + f4) - o1aVar.y.getMeasuredWidth()) - kuaVar.getX());
                                z2 = true;
                            }
                            float x = o1aVar.y.getX();
                            if (z2) {
                                M = ((x + o1aVar.y.getWidth()) - ul.M(6.0f)) - f4;
                            } else {
                                M = (x + ul.M(10.0f)) - f3;
                            }
                            o1aVar.H = M;
                        } else {
                            f = 16.0f;
                            z2 = false;
                        }
                        if (o1aVar.G != null) {
                            i5 = ul.M(21.0f);
                        } else {
                            i5 = 0;
                        }
                        float f8 = f7 + i5;
                        int i8 = ((o1aVar.y.getMeasuredHeight() + f8) > (p66Var.getMeasuredHeight() - ul.M(f)) ? 1 : ((o1aVar.y.getMeasuredHeight() + f8) == (p66Var.getMeasuredHeight() - ul.M(f)) ? 0 : -1));
                        ViewGroup viewGroup2 = o1aVar.E;
                        if (i8 > 0) {
                            viewGroup2.setPivotY(viewGroup2.getMeasuredHeight() - ul.M(6.0f));
                            o1aVar.y.setY(((f6 - ul.M(4.0f)) - o1aVar.y.getMeasuredHeight()) - kuaVar.getY());
                            z3 = true;
                        } else {
                            viewGroup2.setPivotY(ul.M(6.0f));
                            o1aVar.y.setY(Math.min((p66Var.getHeight() - o1aVar.y.getMeasuredHeight()) - ul.M(f), f8) - kuaVar.getY());
                        }
                        sy5 sy5Var = o1aVar.x;
                        sy5Var.O = true;
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = sy5Var.K;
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
                ku kuVar = secretMediaViewer.e;
                kuVar.layout(i6, 0, kuVar.getMeasuredWidth() + i6, secretMediaViewer.e.getMeasuredHeight());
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
                ((n5a) obj).d();
                return;
            case 21:
                super.onLayout(z, i, i2, i3, i4);
                g7a g7aVar = (g7a) obj;
                Context context = g7aVar.getContext();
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
                    Bitmap bitmap = g7aVar.n;
                    if (bitmap == null || bitmap.getWidth() != decorView.getMeasuredWidth() || g7aVar.n.getHeight() != decorView.getMeasuredHeight()) {
                        g7aVar.f();
                        return;
                    }
                    return;
                }
                return;
            case 24:
                super.onLayout(z, i, i2, i3, i4);
                ((nra) obj).z0();
                return;
            default:
                super.onLayout(z, i, i2, i3, i4);
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        qua[] quaVarArr;
        int J0;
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
                im6 im6Var = (im6) obj;
                for (qua quaVar : im6Var.b) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) quaVar.getLayoutParams();
                    int M = ul.M(16.0f) + (measuredHeight2 - marginLayoutParams.topMargin);
                    if (!quaVar.a() && im6Var.c.getVisibility() == 0) {
                        M += ul.M(230.0f);
                    }
                    quaVar.measure(View.MeasureSpec.makeMeasureSpec((measuredWidth - marginLayoutParams.rightMargin) - marginLayoutParams.leftMargin, 1073741824), View.MeasureSpec.makeMeasureSpec(M, 1073741824));
                }
                return;
            case 5:
                rr7 rr7Var = (rr7) obj;
                int J02 = rr7Var.J0();
                int i4 = 0;
                while (true) {
                    nr7[] nr7VarArr = rr7Var.b;
                    if (i4 < nr7VarArr.length) {
                        nr7 nr7Var = nr7VarArr[i4];
                        if (i4 == 2) {
                            J0 = rr7Var.M0();
                        } else {
                            J0 = rr7Var.J0() - ul.M(9.0f);
                        }
                        int M2 = ul.M(48.0f) + J0;
                        mr7 mr7Var = nr7Var.g;
                        if (mr7Var != null && mr7Var.getPaddingTop() != M2) {
                            mr7 mr7Var2 = nr7Var.g;
                            mr7Var2.setPadding(0, M2, 0, mr7Var2.getPaddingBottom());
                        }
                        fr7 fr7Var = nr7Var.i;
                        if (fr7Var != null) {
                            fr7Var.setIndicatorTop(M2);
                        }
                        i4++;
                    } else {
                        rr7Var.b2();
                        gr7 gr7Var = rr7Var.L;
                        if (gr7Var != null && gr7Var.getLayoutParams().height != ul.M(8.0f) + J02) {
                            rr7Var.L.getLayoutParams().height = ul.M(8.0f) + J02;
                            rr7Var.L.requestLayout();
                        }
                        super.onMeasure(i, i2);
                        return;
                    }
                }
                break;
            case 6:
                wa8 wa8Var = (wa8) obj;
                FrameLayout frameLayout = wa8Var.M;
                if (frameLayout != null) {
                    ((ViewGroup.MarginLayoutParams) frameLayout.getLayoutParams()).height = a.getCurrentActionBarHeight();
                    ((ViewGroup.MarginLayoutParams) wa8Var.M.getLayoutParams()).topMargin = ul.m;
                }
                super.onMeasure(i, i2);
                return;
            case 13:
                tr8 tr8Var = (tr8) obj;
                if (tr8Var.I0) {
                    tr8Var.p1 = View.MeasureSpec.getSize(i);
                } else {
                    tr8Var.p1 = (int) (Math.min(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2)) * 0.8f);
                }
                super.onMeasure(i, i2);
                return;
            case 14:
                super.onMeasure(i, i2);
                gs8 gs8Var = (gs8) ((ry0) obj).d;
                mb4 mb4Var = gs8Var.i2;
                if (mb4Var != null) {
                    top = mb4Var.getTop();
                    measuredHeight = gs8Var.i2.getMeasuredHeight();
                } else {
                    View view = gs8Var.s2;
                    if (view != null) {
                        top = view.getTop();
                        measuredHeight = gs8Var.s2.getMeasuredHeight();
                    } else {
                        f = 0.0f;
                        gs8Var.h2.setTranslationY(f - (xbVar.getMeasuredHeight() / 2.0f));
                        return;
                    }
                }
                f = (measuredHeight / 2.0f) + top;
                gs8Var.h2.setTranslationY(f - (xbVar.getMeasuredHeight() / 2.0f));
                return;
            case 16:
                super.onMeasure(i, i2);
                RectF rectF = ProfileActivity.s7;
                ((ProfileActivity) obj).b4();
                return;
            case 19:
                int size = View.MeasureSpec.getSize(i);
                int size2 = View.MeasureSpec.getSize(i2);
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) obj;
                WindowInsets windowInsets = secretMediaViewer.f0;
                if (windowInsets != null) {
                    if (ul.y) {
                        int i5 = ul.q.y;
                        if (size2 > i5) {
                            size2 = i5;
                        }
                        size2 += ul.m;
                    }
                    size2 -= windowInsets.getSystemWindowInsetBottom();
                    size -= windowInsets.getSystemWindowInsetRight();
                } else {
                    int i6 = ul.q.y;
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
                nra nraVar = (nra) obj;
                j3a j3aVar = nraVar.h1;
                int size3 = View.MeasureSpec.getSize(i2) - ul.m;
                getMeasuredWidth();
                int y = to9.y(54.0f, zh6.g(), to9.w(56.0f, ul.M(56.0f), 1));
                int i7 = size3 / 5;
                if (y < i7 * 3) {
                    i3 = ul.M(8.0f);
                } else {
                    i3 = i7 << 1;
                    if (y < size3) {
                        i3 -= size3 - y;
                    }
                }
                if (j3aVar.getPaddingTop() != i3) {
                    nraVar.m1 = true;
                    j3aVar.setPadding(0, i3, 0, ul.M(8.0f));
                    nraVar.m1 = false;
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
                o1a o1aVar = (o1a) this.b;
                yl0.d(o1aVar.h, o1aVar.s);
                ViewGroup viewGroup = o1aVar.E;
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
                ((gsc) obj).U.onTouchEvent(motionEvent);
                return super.onTouchEvent(motionEvent);
            case 24:
                if (((nra) obj).I || !super.onTouchEvent(motionEvent)) {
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
                ce9 ce9Var = (ce9) obj;
                super.requestLayout();
                try {
                    measure(View.MeasureSpec.makeMeasureSpec(ce9Var.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(ce9Var.getMeasuredHeight(), 1073741824));
                    layout(0, 0, ce9Var.c1.getMeasuredWidth(), ce9Var.c1.getMeasuredHeight());
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 24:
                if (!((nra) obj).m1) {
                    super.requestLayout();
                    return;
                }
                return;
            case 29:
                if (!((icb) obj).W1) {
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
                ((ProfileActivity) obj).b4();
                return;
            case 23:
                super.setScaleX(f);
                ((yia) obj).p0();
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
                x0b x0bVar = ((m2b) obj).V1;
                if (x0bVar != null && x0bVar.getVisibility() == 0) {
                    x0bVar.invalidate();
                    return;
                }
                return;
            default:
                super.setTranslationY(f);
                return;
        }
    }

    public p66(mbb mbbVar, Context context) {
        super(context);
        this.a = (byte) 28;
        this.b = mbbVar;
        setWillNotDraw(false);
    }

    public p66(lg8 lg8Var, Context context) {
        super(context);
        this.a = (byte) 10;
        this.b = lg8Var;
        setWillNotDraw(false);
    }

    public p66(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }

    private final void a(Configuration configuration) {
    }
}
