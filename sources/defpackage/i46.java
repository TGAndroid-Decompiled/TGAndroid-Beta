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
public final class i46 extends FrameLayout {
    public final byte a;
    public final Object b;

    public i46(cta ctaVar, Context context) {
        super(context);
        this.a = (byte) 26;
        this.b = ctaVar;
        setClipChildren(false);
        setClipToPadding(false);
    }

    @Override
    public final WindowInsets dispatchApplyWindowInsets(WindowInsets windowInsets) {
        switch (this.a) {
            case 1:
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
        vd2 vd2Var;
        ys5 ys5Var;
        ImageReceiver imageReceiver;
        float f2;
        float f3;
        float max;
        Canvas canvas3 = canvas;
        byte b = this.a;
        float f4 = 1.0f;
        Object obj = this.b;
        switch (b) {
            case 1:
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
            case 3:
                cp6 cp6Var = (cp6) obj;
                int i4 = nwb.a7;
                int themedColor = cp6Var.getThemedColor(i4);
                int i5 = nwb.d6;
                int themedColor2 = cp6Var.getThemedColor(i5);
                yqc yqcVar = cp6Var.c;
                if (yqcVar != null) {
                    f = yqcVar.o(cp6Var.w ? 1 : 0);
                } else {
                    f = 1.0f;
                }
                int f5 = vo2.f(f, themedColor, themedColor2);
                int i6 = cp6Var.Q;
                if (i6 != 0) {
                    canvas3.drawRect(0.0f, 0.0f, i6, getHeight(), nwb.l0(f5));
                }
                if (cp6Var.R != 0) {
                    canvas.drawRect(getWidth() - cp6Var.R, 0.0f, getWidth(), getHeight(), nwb.l0(f5));
                }
                super.dispatchDraw(canvas);
                cp6Var.d0();
                s45 s45Var = cp6Var.W;
                int themedColor3 = cp6Var.getThemedColor(i4);
                int themedColor4 = cp6Var.getThemedColor(i5);
                yqc yqcVar2 = cp6Var.c;
                if (yqcVar2 != null) {
                    f4 = yqcVar2.o(cp6Var.w ? 1 : 0);
                }
                s45Var.a(vo2.f(f4, themedColor3, themedColor4));
                zo6 zo6Var = cp6Var.L;
                if (zo6Var != null) {
                    zo6Var.invalidate();
                    return;
                }
                return;
            case 19:
                j2a j2aVar = (j2a) obj;
                if (j2aVar.r > 0.0f && j2aVar.e != null) {
                    j2aVar.f.reset();
                    float width = getWidth() / j2aVar.c.getWidth();
                    j2aVar.f.postScale(width, width);
                    j2aVar.d.setLocalMatrix(j2aVar.f);
                    j2aVar.e.setAlpha((int) (j2aVar.r * 255.0f));
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), j2aVar.e);
                } else {
                    canvas2 = canvas;
                }
                super.dispatchDraw(canvas);
                Drawable drawable = j2aVar.F;
                if (drawable != null) {
                    drawable.setAlpha((int) (j2aVar.r * 255.0f));
                    canvas2.save();
                    float f6 = j2aVar.I;
                    float f7 = j2aVar.H;
                    float f8 = j2aVar.r;
                    canvas2.translate((f7 * f8) + f6, (0.0f * f8) + j2aVar.J);
                    float U1 = bm.U1(bm.U1(Math.min(j2aVar.K, j2aVar.L), Math.max(j2aVar.K, j2aVar.L), 0.75f), 1.0f, j2aVar.r);
                    canvas2.scale(U1, U1, ((j2aVar.F.getBounds().width() / 2.0f) * j2aVar.K) + (-j2aVar.I) + j2aVar.F.getBounds().left, ((j2aVar.F.getBounds().height() / 2.0f) * j2aVar.L) + (-j2aVar.J) + j2aVar.F.getBounds().top);
                    qm0 qm0Var = j2aVar.G;
                    if (qm0Var != null) {
                        qm0Var.setAlpha((int) (j2aVar.r * 255.0f));
                        j2aVar.G.draw(canvas2);
                    }
                    j2aVar.F.draw(canvas2);
                    canvas2.restore();
                    return;
                }
                return;
            case 21:
                h6a h6aVar = (h6a) obj;
                if (h6aVar.s > 0.0f && h6aVar.n != null) {
                    h6aVar.r.reset();
                    float width2 = getWidth() / h6aVar.f.getWidth();
                    h6aVar.r.postScale(width2, width2);
                    h6aVar.h.setLocalMatrix(h6aVar.r);
                    h6aVar.n.setAlpha((int) (h6aVar.s * 255.0f));
                    canvas3.drawRect(0.0f, 0.0f, getWidth(), getHeight(), h6aVar.n);
                }
                if (h6aVar.X && (vd2Var = h6aVar.P) != null) {
                    vd2Var.setVisibility(4);
                    h6aVar.X = false;
                }
                super.dispatchDraw(canvas);
                return;
            case 22:
                a8a a8aVar = (a8a) obj;
                ImageReceiver imageReceiver2 = a8aVar.b;
                Rect rect = a8aVar.e;
                m9a m9aVar = a8aVar.Q;
                u8a u8aVar = a8aVar.a;
                if (a8aVar.n != null && a8aVar.r != null) {
                    canvas3.save();
                    canvas3.scale(12.0f, 12.0f);
                    a8aVar.r.setAlpha((int) (a8aVar.J * 255.0f));
                    canvas3.drawBitmap(a8aVar.n, 0.0f, 0.0f, a8aVar.r);
                    canvas3.restore();
                }
                super.dispatchDraw(canvas);
                if (u8aVar != null) {
                    Drawable drawable2 = u8aVar.F;
                    if (drawable2 != null) {
                        if (a8aVar.y) {
                            f3 = 2.0f;
                            f2 = 255.0f;
                            drawable2.setColorFilter(new PorterDuffColorFilter(vo2.f(a8aVar.J, m9aVar.o1, m9aVar.g1), PorterDuff.Mode.MULTIPLY));
                        } else {
                            f2 = 255.0f;
                            f3 = 2.0f;
                            drawable2.setColorFilter(m9aVar.l1);
                        }
                        drawable2.setAlpha((int) ((1.0f - a8aVar.J) * f2));
                        RectF rectF = bm.P;
                        rectF.set(rect);
                        float f9 = u8aVar.O;
                        if (f9 == 0.0f && u8aVar.T <= 0.0f) {
                            max = 1.0f;
                        } else {
                            max = (((1.0f - Math.max(u8aVar.T * 0.8f, f9)) * 0.2f) + 0.8f) * 1.0f;
                        }
                        Rect rect2 = bm.Q;
                        rect2.set((int) (rectF.centerX() - ((rectF.width() / f3) * max)), (int) (rectF.centerY() - ((rectF.height() / f3) * max)), (int) (((rectF.width() / f3) * max) + rectF.centerX()), (int) (((rectF.height() / f3) * max) + rectF.centerY()));
                        float f10 = 1.0f - ((1.0f - a8aVar.J) * (1.0f - u8aVar.P));
                        canvas3.save();
                        if (f10 < 1.0f) {
                            canvas3.translate(rect2.left, rect2.top);
                            canvas3.scale(1.0f, f10, 0.0f, 0.0f);
                            canvas3.skew((1.0f - f10) * (1.0f - ((u8aVar.Q * f3) / 8.0f)), 0.0f);
                            canvas3.translate(-rect2.left, -rect2.top);
                        }
                        canvas3.clipRect(0.0f, 0.0f, getWidth(), (a8aVar.J * bm.M(45.0f)) + a8aVar.G);
                        drawable2.setBounds(rect2);
                        drawable2.draw(canvas3);
                        canvas3.restore();
                        int i7 = u8aVar.Q;
                        if (i7 == 0) {
                            rect2.offset(bm.M(f10 * 8.0f), 0);
                        } else if (i7 == 1) {
                            rect2.offset(bm.M(f10 * 4.0f), 0);
                        } else if (i7 == 6) {
                            rect2.offset(-bm.M(f10 * (-4.0f)), 0);
                        } else if (i7 == 7) {
                            rect2.offset(bm.M(f10 * (-8.0f)), 0);
                        }
                        ys5Var = null;
                        canvas3.saveLayerAlpha(rect2.left, rect2.top, rect2.right, rect2.bottom, (int) ((1.0f - a8aVar.J) * f2), 31);
                        canvas3 = canvas3;
                        canvas3.clipRect(rect2);
                        canvas3.translate((int) (m9aVar.b0.getX() + m9aVar.p0.getX() + a8aVar.E), m9aVar.b0.getY() + ((int) m9aVar.p0.getY()) + a8aVar.F);
                        m9aVar.p0.draw(canvas3);
                        canvas3.restore();
                    } else {
                        ys5Var = null;
                        if (u8aVar.s && (imageReceiver = u8aVar.h) != null) {
                            imageReceiver.setAlpha(1.0f - a8aVar.J);
                            u8aVar.h.j0(rect);
                            u8aVar.h.h(canvas3, null);
                        }
                    }
                } else {
                    ys5Var = null;
                }
                if (imageReceiver2 != null) {
                    imageReceiver2.setAlpha(a8aVar.J);
                    imageReceiver2.j0(rect);
                    imageReceiver2.h(canvas3, ys5Var);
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
            case 6:
                if (motionEvent.getActionMasked() == 8) {
                    for (nd4 nd4Var : ((zs7) this.b).Z) {
                        nd4Var.a.e();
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
            case 6:
                for (nd4 nd4Var : ((zs7) obj).Z) {
                    nd4Var.a.e();
                }
                return super.dispatchKeyEvent(keyEvent);
            case 23:
                uy1 uy1Var = (uy1) obj;
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && uy1Var.isShowing()) {
                    uy1Var.dismiss();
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
            case 19:
                if (keyEvent != null && keyEvent.getKeyCode() == 4 && keyEvent.getAction() == 1) {
                    ((j2a) obj).onBackPressed();
                    return true;
                }
                return super.dispatchKeyEventPreIme(keyEvent);
            case 20:
            default:
                return super.dispatchKeyEventPreIme(keyEvent);
            case 21:
                if (keyEvent != null && keyEvent.getKeyCode() == 4 && keyEvent.getAction() == 1) {
                    ((h6a) obj).dismiss();
                    return true;
                }
                return super.dispatchKeyEventPreIme(keyEvent);
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        eqa[] eqaVarArr;
        eqa eqaVar;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 5:
                as6 as6Var = (as6) obj;
                zr6 zr6Var = as6Var.S;
                if (zr6Var != null && (eqaVar = (eqaVarArr = zr6Var.n0)[0]) != null && eqaVar.h.getFastScroll() != null && eqaVarArr[0].h.getFastScroll().n) {
                    return as6Var.S.K(motionEvent);
                }
                zr6 zr6Var2 = as6Var.S;
                if (zr6Var2 != null && zr6Var2.B(motionEvent)) {
                    return true;
                }
                return super.dispatchTouchEvent(motionEvent);
            case 6:
                zs7 zs7Var = (zs7) obj;
                for (nd4 nd4Var : zs7Var.Z) {
                    nd4Var.a.e();
                }
                zs7Var.b0.d(motionEvent.getDownTime());
                return super.dispatchTouchEvent(motionEvent);
            case 26:
                cta ctaVar = (cta) obj;
                if (motionEvent.getActionMasked() == 0 && (ctaVar.e0 || motionEvent.getY() >= ctaVar.b0)) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            case 28:
                if (((y7b) obj).u0) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override
    public final boolean drawChild(android.graphics.Canvas r10, android.view.View r11, long r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i46.drawChild(android.graphics.Canvas, android.view.View, long):boolean");
    }

    @Override
    public final void onAttachedToWindow() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 4:
                super.onAttachedToWindow();
                bm.g3(((aq6) obj).r0, 500L);
                return;
            case 22:
                super.onAttachedToWindow();
                ImageReceiver imageReceiver = ((a8a) obj).b;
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
            case 22:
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
            case 4:
                super.onDetachedFromWindow();
                bm.r(((aq6) obj).r0);
                return;
            case 22:
                super.onDetachedFromWindow();
                ImageReceiver imageReceiver = ((a8a) obj).b;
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
        i46 i46Var;
        zt6 zt6Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                super.onDraw(canvas);
                ek8 ek8Var = (ek8) obj;
                Paint paint = ek8Var.b1;
                f38 f38Var = ek8Var.U0;
                paint.setAlpha((int) ((1.0f - ek8Var.d1) * f38Var.getAlpha() * 102.0f));
                RectF rectF = bm.P;
                f38Var.b(rectF);
                k46 k46Var = ek8Var.C0;
                int top = k46Var.getTop();
                float translationY = f38Var.getTranslationY() + k46Var.getTranslationY() + f38Var.getTop() + top;
                float f = rectF.left;
                q38 q38Var = ek8Var.V0;
                rectF.set(bm.U1(f, q38Var.getLeft(), ek8Var.d1), bm.U1(rectF.top + translationY, q38Var.getTop() - q38Var.getTranslationY(), ek8Var.d1), bm.U1(rectF.right, q38Var.getRight(), ek8Var.d1), bm.U1(translationY + rectF.bottom, q38Var.getBottom() - q38Var.getTranslationY(), ek8Var.d1));
                float M = bm.M(bm.X1(ek8Var.d1, 32, 16));
                Paint paint2 = ek8Var.c1;
                int alpha = paint2.getAlpha();
                paint2.setAlpha((int) (alpha * ek8Var.d1));
                canvas.drawRoundRect(rectF, M, M, paint2);
                paint2.setAlpha(alpha);
                canvas.drawRoundRect(rectF, M, M, paint);
                return;
            case 11:
                qh8 qh8Var = (qh8) obj;
                Rect rect = qh8Var.G0;
                Rect rect2 = qh8Var.F0;
                Paint paint3 = qh8Var.H0;
                cva cvaVar = qh8Var.x0;
                Bitmap bitmap = qh8Var.C0;
                if (qh8Var.B0 != null) {
                    canvas.save();
                    float d = qh8Var.w0.d(qh8Var.v0);
                    canvas.scale(1.0f - (d * 2.0f), 1.0f, cvaVar.a / 2.0f, 0.0f);
                    canvas.skew(0.0f, bh4.z(1.0f, d, d * 4.0f, 0.25f));
                    float d2 = qh8Var.A0.d(qh8Var.z0);
                    if (!qh8Var.z0) {
                        canvas.save();
                        paint3.setAlpha((int) ((1.0f - d2) * 255.0f));
                        if (bitmap != null) {
                            canvas.translate(i46Var.getWidth() / 2.0f, i46Var.getHeight() / 2.0f);
                            canvas.rotate(qh8Var.y0);
                            float max = Math.max(cvaVar.a / bitmap.getWidth(), cvaVar.b / bitmap.getHeight());
                            canvas.scale(max, max);
                            if (qh8Var.J0 != null) {
                                canvas.rotate(-qh8Var.getOrientation());
                                int contentWidth = qh8Var.getContentWidth();
                                int contentHeight = qh8Var.getContentHeight();
                                if (((qh8Var.getOrientation() + qh8Var.J0.k) / 90) % 2 == 1) {
                                    contentWidth = qh8Var.getContentHeight();
                                    contentHeight = qh8Var.getContentWidth();
                                }
                                zt6 zt6Var2 = qh8Var.J0;
                                float f2 = zt6Var2.e;
                                float f3 = zt6Var2.f;
                                float f4 = contentWidth;
                                float f5 = contentHeight;
                                canvas.clipRect(((-contentWidth) * f2) / 2.0f, ((-contentHeight) * f3) / 2.0f, (f2 * f4) / 2.0f, (f3 * f5) / 2.0f);
                                float f6 = qh8Var.J0.c;
                                canvas.scale(f6, f6);
                                zt6 zt6Var3 = qh8Var.J0;
                                canvas.translate(zt6Var3.a * f4, zt6Var3.b * f5);
                                canvas.rotate(qh8Var.J0.d + zt6Var.k);
                                if (qh8Var.J0.l) {
                                    canvas.scale(-1.0f, 1.0f);
                                }
                                canvas.rotate(qh8Var.getOrientation());
                            }
                            canvas.translate((-bitmap.getWidth()) / 2.0f, (-bitmap.getHeight()) / 2.0f);
                            rect2.set(0, 0, bitmap.getWidth(), bitmap.getHeight());
                            rect.set(0, 0, bitmap.getWidth(), bitmap.getHeight());
                            canvas.drawBitmap(bitmap, rect2, rect, paint3);
                        }
                        canvas.restore();
                    }
                    canvas.restore();
                    return;
                }
                return;
            case 25:
                jsa jsaVar = (jsa) obj;
                Drawable drawable = jsaVar.j1;
                drawable.setBounds(0, jsaVar.l1 - jsaVar.r0, getMeasuredWidth(), getMeasuredHeight());
                drawable.draw(canvas);
                return;
            case 29:
                hcb hcbVar = (hcb) obj;
                ImageReceiver imageReceiver = hcbVar.z0;
                cva cvaVar2 = hcbVar.x0;
                if (hcbVar.y0 != null) {
                    canvas.save();
                    float d3 = hcbVar.w0.d(hcbVar.v0);
                    canvas.scale(1.0f - (d3 * 2.0f), 1.0f, cvaVar2.a / 2.0f, 0.0f);
                    canvas.skew(0.0f, bh4.z(1.0f, d3, 4.0f * d3, 0.25f));
                    imageReceiver.i0(0.0f, 0.0f, (int) cvaVar2.a, (int) cvaVar2.b);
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
            case 8:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                accessibilityNodeInfo.setText(kh6.G(((qf8) obj).b.size(), "AccDescrSendPhotos", new Object[0]));
                accessibilityNodeInfo.setClassName(Button.class.getName());
                accessibilityNodeInfo.setLongClickable(true);
                accessibilityNodeInfo.setClickable(true);
                return;
            case 9:
            default:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                return;
            case 10:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                accessibilityNodeInfo.setText(kh6.G(((eh8) obj).b.size(), "AccDescrSendPhotos", new Object[0]));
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
            case 13:
                if (((PopupNotificationActivity) obj).c() || ((PopupNotificationActivity) getContext()).j(motionEvent)) {
                    return true;
                }
                return false;
            case 25:
                jsa jsaVar = (jsa) obj;
                if (motionEvent.getAction() == 0 && jsaVar.l1 != 0 && motionEvent.getY() < jsaVar.l1) {
                    jsaVar.dismiss();
                    return true;
                }
                return super.onInterceptTouchEvent(motionEvent);
            default:
                return super.onInterceptTouchEvent(motionEvent);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        nva[] nvaVarArr;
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
            case 2:
                super.onLayout(z, i, i2, i3, i4);
                nn6 nn6Var = (nn6) obj;
                for (nva nvaVar : nn6Var.b) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) nvaVar.getLayoutParams();
                    int M2 = bm.M(16.0f) + getHeight();
                    if (!nvaVar.a() && nn6Var.c.getVisibility() == 0) {
                        M2 += bm.M(230.0f);
                    }
                    nvaVar.layout(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, getWidth() - marginLayoutParams.rightMargin, M2);
                }
                return;
            case 3:
                super.onLayout(z, i, i2, i3, i4);
                cp6 cp6Var = (cp6) obj;
                cp6Var.l0();
                cp6Var.j0();
                cp6Var.f0();
                return;
            case 19:
                super.onLayout(z, i, i2, i3, i4);
                j2a j2aVar = (j2a) obj;
                i46 i46Var = j2aVar.s;
                hva hvaVar = j2aVar.w;
                Drawable drawable = j2aVar.F;
                if (drawable != null) {
                    Rect bounds = drawable.getBounds();
                    if (j2aVar.y != null) {
                        float f2 = j2aVar.I;
                        float f3 = bounds.left + f2;
                        float f4 = bounds.right + f2;
                        float f5 = j2aVar.J;
                        float f6 = bounds.top + f5;
                        float f7 = bounds.bottom + f5;
                        if (!j2aVar.M) {
                            int i7 = ((f4 - frameLayout.getMeasuredWidth()) > bm.M(8.0f) ? 1 : ((f4 - frameLayout.getMeasuredWidth()) == bm.M(8.0f) ? 0 : -1));
                            ViewGroup viewGroup = j2aVar.E;
                            if (i7 < 0) {
                                viewGroup.setPivotX(bm.M(6.0f));
                                j2aVar.y.setX(Math.min(hvaVar.getWidth() - j2aVar.y.getWidth(), f3 - bm.M(10.0f)) - hvaVar.getX());
                                z2 = false;
                                f = 16.0f;
                            } else {
                                viewGroup.setPivotX(viewGroup.getMeasuredWidth() - bm.M(6.0f));
                                f = 16.0f;
                                j2aVar.y.setX(Math.max(bm.M(8.0f), (bm.M(4.0f) + f4) - j2aVar.y.getMeasuredWidth()) - hvaVar.getX());
                                z2 = true;
                            }
                            float x = j2aVar.y.getX();
                            if (z2) {
                                M = ((x + j2aVar.y.getWidth()) - bm.M(6.0f)) - f4;
                            } else {
                                M = (x + bm.M(10.0f)) - f3;
                            }
                            j2aVar.H = M;
                        } else {
                            f = 16.0f;
                            z2 = false;
                        }
                        if (j2aVar.G != null) {
                            i5 = bm.M(21.0f);
                        } else {
                            i5 = 0;
                        }
                        float f8 = f7 + i5;
                        int i8 = ((j2aVar.y.getMeasuredHeight() + f8) > (i46Var.getMeasuredHeight() - bm.M(f)) ? 1 : ((j2aVar.y.getMeasuredHeight() + f8) == (i46Var.getMeasuredHeight() - bm.M(f)) ? 0 : -1));
                        ViewGroup viewGroup2 = j2aVar.E;
                        if (i8 > 0) {
                            viewGroup2.setPivotY(viewGroup2.getMeasuredHeight() - bm.M(6.0f));
                            j2aVar.y.setY(((f6 - bm.M(4.0f)) - j2aVar.y.getMeasuredHeight()) - hvaVar.getY());
                            z3 = true;
                        } else {
                            viewGroup2.setPivotY(bm.M(6.0f));
                            j2aVar.y.setY(Math.min((i46Var.getHeight() - j2aVar.y.getMeasuredHeight()) - bm.M(f), f8) - hvaVar.getY());
                        }
                        wz5 wz5Var = j2aVar.x;
                        wz5Var.O = true;
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = wz5Var.K;
                        actionBarPopupWindow$ActionBarPopupWindowLayout.c = z2;
                        actionBarPopupWindow$ActionBarPopupWindowLayout.d = z3;
                        return;
                    }
                    return;
                }
                return;
            case 20:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) obj;
                WindowInsets windowInsets = secretMediaViewer.f0;
                if (windowInsets != null) {
                    i6 = windowInsets.getSystemWindowInsetLeft();
                } else {
                    i6 = 0;
                }
                pu puVar = secretMediaViewer.e;
                puVar.layout(i6, 0, puVar.getMeasuredWidth() + i6, secretMediaViewer.e.getMeasuredHeight());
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
            case 21:
                super.onLayout(z, i, i2, i3, i4);
                ((h6a) obj).d();
                return;
            case 22:
                super.onLayout(z, i, i2, i3, i4);
                a8a a8aVar = (a8a) obj;
                Context context = a8aVar.getContext();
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
                    Bitmap bitmap = a8aVar.n;
                    if (bitmap == null || bitmap.getWidth() != decorView.getMeasuredWidth() || a8aVar.n.getHeight() != decorView.getMeasuredHeight()) {
                        a8aVar.f();
                        return;
                    }
                    return;
                }
                return;
            case 25:
                super.onLayout(z, i, i2, i3, i4);
                ((jsa) obj).z0();
                return;
            default:
                super.onLayout(z, i, i2, i3, i4);
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        nva[] nvaVarArr;
        int M0;
        float f;
        float top;
        int measuredHeight;
        yb ybVar;
        int i3;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 2:
                super.onMeasure(i, i2);
                int measuredWidth = getMeasuredWidth();
                int measuredHeight2 = getMeasuredHeight();
                nn6 nn6Var = (nn6) obj;
                for (nva nvaVar : nn6Var.b) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) nvaVar.getLayoutParams();
                    int M = bm.M(16.0f) + (measuredHeight2 - marginLayoutParams.topMargin);
                    if (!nvaVar.a() && nn6Var.c.getVisibility() == 0) {
                        M += bm.M(230.0f);
                    }
                    nvaVar.measure(View.MeasureSpec.makeMeasureSpec((measuredWidth - marginLayoutParams.rightMargin) - marginLayoutParams.leftMargin, 1073741824), View.MeasureSpec.makeMeasureSpec(M, 1073741824));
                }
                return;
            case 6:
                zs7 zs7Var = (zs7) obj;
                int M02 = zs7Var.M0();
                int i4 = 0;
                while (true) {
                    vs7[] vs7VarArr = zs7Var.b;
                    if (i4 < vs7VarArr.length) {
                        vs7 vs7Var = vs7VarArr[i4];
                        if (i4 == 2) {
                            M0 = zs7Var.P0();
                        } else {
                            M0 = zs7Var.M0() - bm.M(9.0f);
                        }
                        int M2 = bm.M(48.0f) + M0;
                        us7 us7Var = vs7Var.g;
                        if (us7Var != null && us7Var.getPaddingTop() != M2) {
                            us7 us7Var2 = vs7Var.g;
                            us7Var2.setPadding(0, M2, 0, us7Var2.getPaddingBottom());
                        }
                        os7 os7Var = vs7Var.i;
                        if (os7Var != null) {
                            os7Var.setIndicatorTop(M2);
                        }
                        i4++;
                    } else {
                        zs7Var.e2();
                        ps7 ps7Var = zs7Var.L;
                        if (ps7Var != null && ps7Var.getLayoutParams().height != bm.M(8.0f) + M02) {
                            zs7Var.L.getLayoutParams().height = bm.M(8.0f) + M02;
                            zs7Var.L.requestLayout();
                        }
                        super.onMeasure(i, i2);
                        return;
                    }
                }
                break;
            case 7:
                bc8 bc8Var = (bc8) obj;
                FrameLayout frameLayout = bc8Var.M;
                if (frameLayout != null) {
                    ((ViewGroup.MarginLayoutParams) frameLayout.getLayoutParams()).height = a.getCurrentActionBarHeight();
                    ((ViewGroup.MarginLayoutParams) bc8Var.M.getLayoutParams()).topMargin = bm.m;
                }
                super.onMeasure(i, i2);
                return;
            case 14:
                ys8 ys8Var = (ys8) obj;
                if (ys8Var.I0) {
                    ys8Var.p1 = View.MeasureSpec.getSize(i);
                } else {
                    ys8Var.p1 = (int) (Math.min(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2)) * 0.8f);
                }
                super.onMeasure(i, i2);
                return;
            case 15:
                super.onMeasure(i, i2);
                lt8 lt8Var = (lt8) ((wy0) obj).d;
                qb4 qb4Var = lt8Var.i2;
                if (qb4Var != null) {
                    top = qb4Var.getTop();
                    measuredHeight = lt8Var.i2.getMeasuredHeight();
                } else {
                    View view = lt8Var.s2;
                    if (view != null) {
                        top = view.getTop();
                        measuredHeight = lt8Var.s2.getMeasuredHeight();
                    } else {
                        f = 0.0f;
                        lt8Var.h2.setTranslationY(f - (ybVar.getMeasuredHeight() / 2.0f));
                        return;
                    }
                }
                f = (measuredHeight / 2.0f) + top;
                lt8Var.h2.setTranslationY(f - (ybVar.getMeasuredHeight() / 2.0f));
                return;
            case 17:
                super.onMeasure(i, i2);
                RectF rectF = ProfileActivity.s7;
                ((ProfileActivity) obj).b4();
                return;
            case 20:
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
            case 22:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 1073741824));
                return;
            case 25:
                jsa jsaVar = (jsa) obj;
                t3a t3aVar = jsaVar.h1;
                int size3 = View.MeasureSpec.getSize(i2) - bm.m;
                getMeasuredWidth();
                int y = op9.y(54.0f, ej6.g(), op9.w(56.0f, bm.M(56.0f), 1));
                int i7 = size3 / 5;
                if (y < i7 * 3) {
                    i3 = bm.M(8.0f);
                } else {
                    i3 = i7 << 1;
                    if (y < size3) {
                        i3 -= size3 - y;
                    }
                }
                if (t3aVar.getPaddingTop() != i3) {
                    jsaVar.m1 = true;
                    t3aVar.setPadding(0, i3, 0, bm.M(8.0f));
                    jsaVar.m1 = false;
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
            case 19:
                super.onSizeChanged(i, i2, i3, i4);
                j2a j2aVar = (j2a) this.b;
                dm0.d(j2aVar.h, j2aVar.s);
                ViewGroup viewGroup = j2aVar.E;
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
            case 0:
                if (motionEvent.getActionMasked() == 0) {
                    ek8 ek8Var = (ek8) obj;
                    if (ek8Var.e1) {
                        ek8Var.v0(false);
                        return true;
                    }
                }
                return super.onTouchEvent(motionEvent);
            case 13:
                if (!((PopupNotificationActivity) obj).c() && !((PopupNotificationActivity) getContext()).j(motionEvent)) {
                    return false;
                }
                return true;
            case 16:
                ((ysc) obj).U.onTouchEvent(motionEvent);
                return super.onTouchEvent(motionEvent);
            case 25:
                if (((jsa) obj).I || !super.onTouchEvent(motionEvent)) {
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
            case 13:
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
            case 18:
                hf9 hf9Var = (hf9) obj;
                super.requestLayout();
                try {
                    measure(View.MeasureSpec.makeMeasureSpec(hf9Var.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(hf9Var.getMeasuredHeight(), 1073741824));
                    layout(0, 0, hf9Var.c1.getMeasuredWidth(), hf9Var.c1.getMeasuredHeight());
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 25:
                if (!((jsa) obj).m1) {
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
            case 17:
                super.setScaleX(f);
                RectF rectF = ProfileActivity.s7;
                ((ProfileActivity) obj).b4();
                return;
            case 24:
                super.setScaleX(f);
                ((tja) obj).p0();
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
            case 12:
                super.setTranslationY(f);
                Drawable[] drawableArr = PhotoViewer.f9;
                ((PhotoViewer) obj).H0();
                return;
            case 27:
                super.setTranslationY(f);
                s1b s1bVar = ((h3b) obj).V1;
                if (s1bVar != null && s1bVar.getVisibility() == 0) {
                    s1bVar.invalidate();
                    return;
                }
                return;
            default:
                super.setTranslationY(f);
                return;
        }
    }

    public i46(hcb hcbVar, Context context) {
        super(context);
        this.a = (byte) 29;
        this.b = hcbVar;
        setWillNotDraw(false);
    }

    public i46(qh8 qh8Var, Context context) {
        super(context);
        this.a = (byte) 11;
        this.b = qh8Var;
        setWillNotDraw(false);
    }

    public i46(ek8 ek8Var, Context context) {
        super(context);
        this.a = (byte) 0;
        this.b = ek8Var;
        setWillNotDraw(false);
    }

    public i46(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }

    private final void a(Configuration configuration) {
    }
}
