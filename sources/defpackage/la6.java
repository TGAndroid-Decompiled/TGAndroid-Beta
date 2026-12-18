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
public final class la6 extends FrameLayout {
    public final byte a;
    public final Object b;

    public la6(e2b e2bVar, Context context) {
        super(context);
        this.a = (byte) 26;
        this.b = e2bVar;
        setClipChildren(false);
        setClipToPadding(false);
    }

    @Override
    public final WindowInsets dispatchApplyWindowInsets(WindowInsets windowInsets) {
        switch (this.a) {
            case 1:
                Typeface typeface = cm.a;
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
        bf2 bf2Var;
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
                String str = LaunchActivity.G1;
                View view = launchActivity.I0;
                if (view != null && view.getBackground() != null) {
                    int[] iArr2 = launchActivity.C1;
                    if (iArr2 == null) {
                        iArr2 = new int[2];
                        launchActivity.C1 = iArr2;
                    }
                    launchActivity.I0.getLocationInWindow(iArr2);
                    int[] iArr3 = launchActivity.C1;
                    int i = iArr3[0];
                    int i2 = iArr3[1];
                    getLocationInWindow(iArr3);
                    int i3 = i2 - launchActivity.C1[1];
                    canvas3.save();
                    canvas3.translate(i - iArr[0], i3);
                    launchActivity.I0.getBackground().draw(canvas3);
                    canvas3.restore();
                    return;
                }
                return;
            case 3:
                iv6 iv6Var = (iv6) obj;
                int i4 = j6c.U6;
                int themedColor = iv6Var.getThemedColor(i4);
                int i5 = j6c.X5;
                int themedColor2 = iv6Var.getThemedColor(i5);
                b3d b3dVar = iv6Var.c;
                if (b3dVar != null) {
                    f = b3dVar.q(iv6Var.w ? 1 : 0);
                } else {
                    f = 1.0f;
                }
                int f5 = lq2.f(f, themedColor, themedColor2);
                int i6 = iv6Var.T;
                if (i6 != 0) {
                    canvas3.drawRect(0.0f, 0.0f, i6, getHeight(), j6c.j0(f5));
                }
                if (iv6Var.U != 0) {
                    canvas.drawRect(getWidth() - iv6Var.U, 0.0f, getWidth(), getHeight(), j6c.j0(f5));
                }
                super.dispatchDraw(canvas);
                iv6Var.k0();
                y95 y95Var = iv6Var.Z;
                int themedColor3 = iv6Var.getThemedColor(i4);
                int themedColor4 = iv6Var.getThemedColor(i5);
                b3d b3dVar2 = iv6Var.c;
                if (b3dVar2 != null) {
                    f4 = b3dVar2.q(iv6Var.w ? 1 : 0);
                }
                y95Var.a(lq2.f(f4, themedColor3, themedColor4));
                fv6 fv6Var = iv6Var.O;
                if (fv6Var != null) {
                    fv6Var.invalidate();
                    return;
                }
                return;
            case 19:
                cba cbaVar = (cba) obj;
                if (cbaVar.r > 0.0f && cbaVar.e != null) {
                    cbaVar.f.reset();
                    float width = getWidth() / cbaVar.c.getWidth();
                    cbaVar.f.postScale(width, width);
                    cbaVar.d.setLocalMatrix(cbaVar.f);
                    cbaVar.e.setAlpha((int) (cbaVar.r * 255.0f));
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), cbaVar.e);
                } else {
                    canvas2 = canvas;
                }
                super.dispatchDraw(canvas);
                Drawable drawable = cbaVar.I;
                if (drawable != null) {
                    drawable.setAlpha((int) (cbaVar.r * 255.0f));
                    canvas2.save();
                    float f6 = cbaVar.L;
                    float f7 = cbaVar.K;
                    float f8 = cbaVar.r;
                    canvas2.translate((f7 * f8) + f6, (0.0f * f8) + cbaVar.M);
                    float U1 = cm.U1(cm.U1(Math.min(cbaVar.N, cbaVar.O), Math.max(cbaVar.N, cbaVar.O), 0.75f), 1.0f, cbaVar.r);
                    canvas2.scale(U1, U1, ((cbaVar.I.getBounds().width() / 2.0f) * cbaVar.N) + (-cbaVar.L) + cbaVar.I.getBounds().left, ((cbaVar.I.getBounds().height() / 2.0f) * cbaVar.O) + (-cbaVar.M) + cbaVar.I.getBounds().top);
                    hn0 hn0Var = cbaVar.J;
                    if (hn0Var != null) {
                        hn0Var.setAlpha((int) (cbaVar.r * 255.0f));
                        cbaVar.J.draw(canvas2);
                    }
                    cbaVar.I.draw(canvas2);
                    canvas2.restore();
                    return;
                }
                return;
            case 21:
                zea zeaVar = (zea) obj;
                if (zeaVar.s > 0.0f && zeaVar.n != null) {
                    zeaVar.r.reset();
                    float width2 = getWidth() / zeaVar.f.getWidth();
                    zeaVar.r.postScale(width2, width2);
                    zeaVar.h.setLocalMatrix(zeaVar.r);
                    zeaVar.n.setAlpha((int) (zeaVar.s * 255.0f));
                    canvas3.drawRect(0.0f, 0.0f, getWidth(), getHeight(), zeaVar.n);
                }
                if (zeaVar.b0 && (bf2Var = zeaVar.S) != null) {
                    bf2Var.setVisibility(4);
                    zeaVar.b0 = false;
                }
                super.dispatchDraw(canvas);
                return;
            case 22:
                xga xgaVar = (xga) obj;
                ImageReceiver imageReceiver2 = xgaVar.b;
                Rect rect = xgaVar.e;
                iia iiaVar = xgaVar.T;
                rha rhaVar = xgaVar.a;
                if (xgaVar.n != null && xgaVar.r != null) {
                    canvas3.save();
                    canvas3.scale(12.0f, 12.0f);
                    xgaVar.r.setAlpha((int) (xgaVar.M * 255.0f));
                    canvas3.drawBitmap(xgaVar.n, 0.0f, 0.0f, xgaVar.r);
                    canvas3.restore();
                }
                super.dispatchDraw(canvas);
                if (rhaVar != null) {
                    Drawable drawable2 = rhaVar.H;
                    if (drawable2 != null) {
                        if (xgaVar.y) {
                            f3 = 2.0f;
                            f2 = 255.0f;
                            drawable2.setColorFilter(new PorterDuffColorFilter(lq2.f(xgaVar.M, iiaVar.r1, iiaVar.j1), PorterDuff.Mode.MULTIPLY));
                        } else {
                            f2 = 255.0f;
                            f3 = 2.0f;
                            drawable2.setColorFilter(iiaVar.o1);
                        }
                        drawable2.setAlpha((int) ((1.0f - xgaVar.M) * f2));
                        RectF rectF = cm.P;
                        rectF.set(rect);
                        float f9 = rhaVar.P;
                        if (f9 == 0.0f && rhaVar.U <= 0.0f) {
                            max = 1.0f;
                        } else {
                            max = (((1.0f - Math.max(rhaVar.U * 0.8f, f9)) * 0.2f) + 0.8f) * 1.0f;
                        }
                        Rect rect2 = cm.Q;
                        rect2.set((int) (rectF.centerX() - ((rectF.width() / f3) * max)), (int) (rectF.centerY() - ((rectF.height() / f3) * max)), (int) (((rectF.width() / f3) * max) + rectF.centerX()), (int) (((rectF.height() / f3) * max) + rectF.centerY()));
                        float f10 = 1.0f - ((1.0f - xgaVar.M) * (1.0f - rhaVar.Q));
                        canvas3.save();
                        if (f10 < 1.0f) {
                            canvas3.translate(rect2.left, rect2.top);
                            canvas3.scale(1.0f, f10, 0.0f, 0.0f);
                            canvas3.skew((1.0f - f10) * (1.0f - ((rhaVar.R * f3) / 8.0f)), 0.0f);
                            canvas3.translate(-rect2.left, -rect2.top);
                        }
                        canvas3.clipRect(0.0f, 0.0f, getWidth(), (xgaVar.M * cm.M(45.0f)) + xgaVar.J);
                        drawable2.setBounds(rect2);
                        drawable2.draw(canvas3);
                        canvas3.restore();
                        int i7 = rhaVar.R;
                        if (i7 == 0) {
                            rect2.offset(cm.M(f10 * 8.0f), 0);
                        } else if (i7 == 1) {
                            rect2.offset(cm.M(f10 * 4.0f), 0);
                        } else if (i7 == 6) {
                            rect2.offset(-cm.M(f10 * (-4.0f)), 0);
                        } else if (i7 == 7) {
                            rect2.offset(cm.M(f10 * (-8.0f)), 0);
                        }
                        canvas3.saveLayerAlpha(rect2.left, rect2.top, rect2.right, rect2.bottom, (int) ((1.0f - xgaVar.M) * f2), 31);
                        canvas3 = canvas3;
                        canvas3.clipRect(rect2);
                        canvas3.translate((int) (iiaVar.e0.getX() + iiaVar.s0.getX() + xgaVar.H), iiaVar.e0.getY() + ((int) iiaVar.s0.getY()) + xgaVar.I);
                        iiaVar.s0.draw(canvas3);
                        canvas3.restore();
                    } else if (rhaVar.r && (imageReceiver = rhaVar.f) != null) {
                        imageReceiver.setAlpha(1.0f - xgaVar.M);
                        rhaVar.f.i0(rect);
                        rhaVar.f.g(canvas3);
                    }
                }
                if (imageReceiver2 != null) {
                    imageReceiver2.setAlpha(xgaVar.M);
                    imageReceiver2.i0(rect);
                    imageReceiver2.g(canvas3);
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
                    for (ph4 ph4Var : ((pz7) this.b).c0) {
                        ph4Var.a.e();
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
                for (ph4 ph4Var : ((pz7) obj).c0) {
                    ph4Var.a.e();
                }
                return super.dispatchKeyEvent(keyEvent);
            case 23:
                oz1 oz1Var = (oz1) obj;
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && oz1Var.isShowing()) {
                    oz1Var.dismiss();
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
                    ((cba) obj).onBackPressed();
                    return true;
                }
                return super.dispatchKeyEventPreIme(keyEvent);
            case 20:
            default:
                return super.dispatchKeyEventPreIme(keyEvent);
            case 21:
                if (keyEvent != null && keyEvent.getKeyCode() == 4 && keyEvent.getAction() == 1) {
                    ((zea) obj).dismiss();
                    return true;
                }
                return super.dispatchKeyEventPreIme(keyEvent);
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 5:
                uy6 uy6Var = (uy6) obj;
                ty6 ty6Var = uy6Var.V;
                if (ty6Var != null && ty6Var.s0()) {
                    return uy6Var.V.J(motionEvent);
                }
                return super.dispatchTouchEvent(motionEvent);
            case 6:
                pz7 pz7Var = (pz7) obj;
                for (ph4 ph4Var : pz7Var.c0) {
                    ph4Var.a.e();
                }
                pz7Var.e0.d(motionEvent.getDownTime());
                return super.dispatchTouchEvent(motionEvent);
            case 26:
                e2b e2bVar = (e2b) obj;
                if (motionEvent.getActionMasked() == 0 && (e2bVar.h0 || motionEvent.getY() >= e2bVar.e0)) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            case 28:
                if (((fhb) obj).x0) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override
    public final boolean drawChild(android.graphics.Canvas r10, android.view.View r11, long r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.la6.drawChild(android.graphics.Canvas, android.view.View, long):boolean");
    }

    @Override
    public final void onAttachedToWindow() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 4:
                super.onAttachedToWindow();
                cm.g3(((fw6) obj).u0, 500L);
                return;
            case 22:
                super.onAttachedToWindow();
                ImageReceiver imageReceiver = ((xga) obj).b;
                if (imageReceiver != null) {
                    imageReceiver.H();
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
                cm.r(((fw6) obj).u0);
                return;
            case 22:
                super.onDetachedFromWindow();
                ImageReceiver imageReceiver = ((xga) obj).b;
                if (imageReceiver != null) {
                    imageReceiver.J();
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
        la6 la6Var;
        h07 h07Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                super.onDraw(canvas);
                sr8 sr8Var = (sr8) obj;
                Paint paint = sr8Var.f1;
                pa8 pa8Var = sr8Var.Y0;
                paint.setAlpha((int) ((1.0f - sr8Var.h1) * pa8Var.getAlpha() * 102.0f));
                RectF rectF = cm.P;
                pa8Var.b(rectF);
                na6 na6Var = sr8Var.G0;
                int top = na6Var.getTop();
                float translationY = pa8Var.getTranslationY() + na6Var.getTranslationY() + pa8Var.getTop() + top;
                float f = rectF.left;
                bb8 bb8Var = sr8Var.Z0;
                rectF.set(cm.U1(f, bb8Var.getLeft(), sr8Var.h1), cm.U1(rectF.top + translationY, bb8Var.getTop() - bb8Var.getTranslationY(), sr8Var.h1), cm.U1(rectF.right, bb8Var.getRight(), sr8Var.h1), cm.U1(translationY + rectF.bottom, bb8Var.getBottom() - bb8Var.getTranslationY(), sr8Var.h1));
                float M = cm.M(cm.X1(sr8Var.h1, 32, 16));
                Paint paint2 = sr8Var.g1;
                int alpha = paint2.getAlpha();
                paint2.setAlpha((int) (alpha * sr8Var.h1));
                canvas.drawRoundRect(rectF, M, M, paint2);
                paint2.setAlpha(alpha);
                canvas.drawRoundRect(rectF, M, M, paint);
                return;
            case 11:
                ep8 ep8Var = (ep8) obj;
                Rect rect = ep8Var.J0;
                Rect rect2 = ep8Var.I0;
                Paint paint3 = ep8Var.K0;
                g4b g4bVar = ep8Var.A0;
                Bitmap bitmap = ep8Var.F0;
                if (ep8Var.E0 != null) {
                    canvas.save();
                    float d = ep8Var.z0.d(ep8Var.y0);
                    canvas.scale(1.0f - (d * 2.0f), 1.0f, g4bVar.a / 2.0f, 0.0f);
                    canvas.skew(0.0f, nk4.h(1.0f, d, d * 4.0f, 0.25f));
                    float d2 = ep8Var.D0.d(ep8Var.C0);
                    if (!ep8Var.C0) {
                        canvas.save();
                        paint3.setAlpha((int) ((1.0f - d2) * 255.0f));
                        if (bitmap != null) {
                            canvas.translate(la6Var.getWidth() / 2.0f, la6Var.getHeight() / 2.0f);
                            canvas.rotate(ep8Var.B0);
                            float max = Math.max(g4bVar.a / bitmap.getWidth(), g4bVar.b / bitmap.getHeight());
                            canvas.scale(max, max);
                            if (ep8Var.M0 != null) {
                                canvas.rotate(-ep8Var.getOrientation());
                                int contentWidth = ep8Var.getContentWidth();
                                int contentHeight = ep8Var.getContentHeight();
                                if (((ep8Var.getOrientation() + ep8Var.M0.k) / 90) % 2 == 1) {
                                    contentWidth = ep8Var.getContentHeight();
                                    contentHeight = ep8Var.getContentWidth();
                                }
                                h07 h07Var2 = ep8Var.M0;
                                float f2 = h07Var2.e;
                                float f3 = h07Var2.f;
                                float f4 = contentWidth;
                                float f5 = contentHeight;
                                canvas.clipRect(((-contentWidth) * f2) / 2.0f, ((-contentHeight) * f3) / 2.0f, (f2 * f4) / 2.0f, (f3 * f5) / 2.0f);
                                float f6 = ep8Var.M0.c;
                                canvas.scale(f6, f6);
                                h07 h07Var3 = ep8Var.M0;
                                canvas.translate(h07Var3.a * f4, h07Var3.b * f5);
                                canvas.rotate(ep8Var.M0.d + h07Var.k);
                                if (ep8Var.M0.l) {
                                    canvas.scale(-1.0f, 1.0f);
                                }
                                canvas.rotate(ep8Var.getOrientation());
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
                j1b j1bVar = (j1b) obj;
                Drawable drawable = j1bVar.m1;
                drawable.setBounds(0, j1bVar.o1 - j1bVar.u0, getMeasuredWidth(), getMeasuredHeight());
                drawable.draw(canvas);
                return;
            case 29:
                olb olbVar = (olb) obj;
                ImageReceiver imageReceiver = olbVar.C0;
                g4b g4bVar2 = olbVar.A0;
                if (olbVar.B0 != null) {
                    canvas.save();
                    float d3 = olbVar.z0.d(olbVar.y0);
                    canvas.scale(1.0f - (d3 * 2.0f), 1.0f, g4bVar2.a / 2.0f, 0.0f);
                    canvas.skew(0.0f, nk4.h(1.0f, d3, 4.0f * d3, 0.25f));
                    imageReceiver.h0(0.0f, 0.0f, (int) g4bVar2.a, (int) g4bVar2.b);
                    imageReceiver.g(canvas);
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
                accessibilityNodeInfo.setText(on6.G(((fn8) obj).b.size(), "AccDescrSendPhotos", new Object[0]));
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
                accessibilityNodeInfo.setText(on6.G(((so8) obj).b.size(), "AccDescrSendPhotos", new Object[0]));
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
                j1b j1bVar = (j1b) obj;
                if (motionEvent.getAction() == 0 && j1bVar.o1 != 0 && motionEvent.getY() < j1bVar.o1) {
                    j1bVar.dismiss();
                    return true;
                }
                return super.onInterceptTouchEvent(motionEvent);
            default:
                return super.onInterceptTouchEvent(motionEvent);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        r4b[] r4bVarArr;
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
                ut6 ut6Var = (ut6) obj;
                for (r4b r4bVar : ut6Var.b) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) r4bVar.getLayoutParams();
                    int M2 = cm.M(16.0f) + getHeight();
                    if (!r4bVar.a() && ut6Var.c.getVisibility() == 0) {
                        M2 += cm.M(230.0f);
                    }
                    r4bVar.layout(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, getWidth() - marginLayoutParams.rightMargin, M2);
                }
                return;
            case 3:
                super.onLayout(z, i, i2, i3, i4);
                iv6 iv6Var = (iv6) obj;
                iv6Var.s0();
                iv6Var.q0();
                iv6Var.m0();
                return;
            case 19:
                super.onLayout(z, i, i2, i3, i4);
                cba cbaVar = (cba) obj;
                la6 la6Var = cbaVar.s;
                l4b l4bVar = cbaVar.w;
                Drawable drawable = cbaVar.I;
                if (drawable != null) {
                    Rect bounds = drawable.getBounds();
                    if (cbaVar.y != null) {
                        float f2 = cbaVar.L;
                        float f3 = bounds.left + f2;
                        float f4 = bounds.right + f2;
                        float f5 = cbaVar.M;
                        float f6 = bounds.top + f5;
                        float f7 = bounds.bottom + f5;
                        if (!cbaVar.P) {
                            int i7 = ((f4 - frameLayout.getMeasuredWidth()) > cm.M(8.0f) ? 1 : ((f4 - frameLayout.getMeasuredWidth()) == cm.M(8.0f) ? 0 : -1));
                            ViewGroup viewGroup = cbaVar.H;
                            if (i7 < 0) {
                                viewGroup.setPivotX(cm.M(6.0f));
                                cbaVar.y.setX(Math.min(l4bVar.getWidth() - cbaVar.y.getWidth(), f3 - cm.M(10.0f)) - l4bVar.getX());
                                z2 = false;
                                f = 16.0f;
                            } else {
                                viewGroup.setPivotX(viewGroup.getMeasuredWidth() - cm.M(6.0f));
                                f = 16.0f;
                                cbaVar.y.setX(Math.max(cm.M(8.0f), (cm.M(4.0f) + f4) - cbaVar.y.getMeasuredWidth()) - l4bVar.getX());
                                z2 = true;
                            }
                            float x = cbaVar.y.getX();
                            if (z2) {
                                M = ((x + cbaVar.y.getWidth()) - cm.M(6.0f)) - f4;
                            } else {
                                M = (x + cm.M(10.0f)) - f3;
                            }
                            cbaVar.K = M;
                        } else {
                            f = 16.0f;
                            z2 = false;
                        }
                        if (cbaVar.J != null) {
                            i5 = cm.M(21.0f);
                        } else {
                            i5 = 0;
                        }
                        float f8 = f7 + i5;
                        int i8 = ((cbaVar.y.getMeasuredHeight() + f8) > (la6Var.getMeasuredHeight() - cm.M(f)) ? 1 : ((cbaVar.y.getMeasuredHeight() + f8) == (la6Var.getMeasuredHeight() - cm.M(f)) ? 0 : -1));
                        ViewGroup viewGroup2 = cbaVar.H;
                        if (i8 > 0) {
                            viewGroup2.setPivotY(viewGroup2.getMeasuredHeight() - cm.M(6.0f));
                            cbaVar.y.setY(((f6 - cm.M(4.0f)) - cbaVar.y.getMeasuredHeight()) - l4bVar.getY());
                            z3 = true;
                        } else {
                            viewGroup2.setPivotY(cm.M(6.0f));
                            cbaVar.y.setY(Math.min((la6Var.getHeight() - cbaVar.y.getMeasuredHeight()) - cm.M(f), f8) - l4bVar.getY());
                        }
                        y56 y56Var = cbaVar.x;
                        y56Var.O = true;
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = y56Var.K;
                        actionBarPopupWindow$ActionBarPopupWindowLayout.c = z2;
                        actionBarPopupWindow$ActionBarPopupWindowLayout.d = z3;
                        return;
                    }
                    return;
                }
                return;
            case 20:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) obj;
                WindowInsets windowInsets = secretMediaViewer.i0;
                if (windowInsets != null) {
                    i6 = windowInsets.getSystemWindowInsetLeft();
                } else {
                    i6 = 0;
                }
                gfa gfaVar = secretMediaViewer.e;
                gfaVar.layout(i6, 0, gfaVar.getMeasuredWidth() + i6, secretMediaViewer.e.getMeasuredHeight());
                if (z) {
                    if (secretMediaViewer.M0 == null) {
                        secretMediaViewer.A0 = 1.0f;
                        secretMediaViewer.y0 = 0.0f;
                        secretMediaViewer.z0 = 0.0f;
                    }
                    secretMediaViewer.o(secretMediaViewer.A0);
                    return;
                }
                return;
            case 21:
                super.onLayout(z, i, i2, i3, i4);
                ((zea) obj).d();
                return;
            case 22:
                super.onLayout(z, i, i2, i3, i4);
                xga xgaVar = (xga) obj;
                Context context = xgaVar.getContext();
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
                    Bitmap bitmap = xgaVar.n;
                    if (bitmap == null || bitmap.getWidth() != decorView.getMeasuredWidth() || xgaVar.n.getHeight() != decorView.getMeasuredHeight()) {
                        xgaVar.f();
                        return;
                    }
                    return;
                }
                return;
            case 25:
                super.onLayout(z, i, i2, i3, i4);
                ((j1b) obj).y0();
                return;
            default:
                super.onLayout(z, i, i2, i3, i4);
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        r4b[] r4bVarArr;
        int U0;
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
                ut6 ut6Var = (ut6) obj;
                for (r4b r4bVar : ut6Var.b) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) r4bVar.getLayoutParams();
                    int M = cm.M(16.0f) + (measuredHeight2 - marginLayoutParams.topMargin);
                    if (!r4bVar.a() && ut6Var.c.getVisibility() == 0) {
                        M += cm.M(230.0f);
                    }
                    r4bVar.measure(View.MeasureSpec.makeMeasureSpec((measuredWidth - marginLayoutParams.rightMargin) - marginLayoutParams.leftMargin, 1073741824), View.MeasureSpec.makeMeasureSpec(M, 1073741824));
                }
                return;
            case 6:
                pz7 pz7Var = (pz7) obj;
                int U02 = pz7Var.U0();
                int i4 = 0;
                while (true) {
                    lz7[] lz7VarArr = pz7Var.b;
                    if (i4 < lz7VarArr.length) {
                        lz7 lz7Var = lz7VarArr[i4];
                        if (i4 == 2) {
                            U0 = pz7Var.X0();
                        } else {
                            U0 = pz7Var.U0() - cm.M(9.0f);
                        }
                        int M2 = cm.M(48.0f) + U0;
                        kz7 kz7Var = lz7Var.g;
                        if (kz7Var != null && kz7Var.getPaddingTop() != M2) {
                            kz7 kz7Var2 = lz7Var.g;
                            kz7Var2.setPadding(0, M2, 0, kz7Var2.getPaddingBottom());
                        }
                        ez7 ez7Var = lz7Var.i;
                        if (ez7Var != null) {
                            ez7Var.setIndicatorTop(M2);
                        }
                        i4++;
                    } else {
                        pz7Var.m2();
                        fz7 fz7Var = pz7Var.O;
                        if (fz7Var != null && fz7Var.getLayoutParams().height != cm.M(8.0f) + U02) {
                            pz7Var.O.getLayoutParams().height = cm.M(8.0f) + U02;
                            pz7Var.O.requestLayout();
                        }
                        super.onMeasure(i, i2);
                        return;
                    }
                }
                break;
            case 7:
                qj8 qj8Var = (qj8) obj;
                FrameLayout frameLayout = qj8Var.P;
                if (frameLayout != null) {
                    ((ViewGroup.MarginLayoutParams) frameLayout.getLayoutParams()).height = a.getCurrentActionBarHeight();
                    ((ViewGroup.MarginLayoutParams) qj8Var.P.getLayoutParams()).topMargin = cm.m;
                }
                super.onMeasure(i, i2);
                return;
            case 14:
                m09 m09Var = (m09) obj;
                if (m09Var.L0) {
                    m09Var.s1 = View.MeasureSpec.getSize(i);
                } else {
                    m09Var.s1 = (int) (Math.min(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2)) * 0.8f);
                }
                super.onMeasure(i, i2);
                return;
            case 15:
                super.onMeasure(i, i2);
                z09 z09Var = (z09) ((kz0) obj).d;
                tf4 tf4Var = z09Var.l2;
                if (tf4Var != null) {
                    top = tf4Var.getTop();
                    measuredHeight = z09Var.l2.getMeasuredHeight();
                } else {
                    View view = z09Var.v2;
                    if (view != null) {
                        top = view.getTop();
                        measuredHeight = z09Var.v2.getMeasuredHeight();
                    } else {
                        f = 0.0f;
                        z09Var.k2.setTranslationY(f - (ybVar.getMeasuredHeight() / 2.0f));
                        return;
                    }
                }
                f = (measuredHeight / 2.0f) + top;
                z09Var.k2.setTranslationY(f - (ybVar.getMeasuredHeight() / 2.0f));
                return;
            case 17:
                super.onMeasure(i, i2);
                RectF rectF = ProfileActivity.v7;
                ((ProfileActivity) obj).j4();
                return;
            case 20:
                int size = View.MeasureSpec.getSize(i);
                int size2 = View.MeasureSpec.getSize(i2);
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) obj;
                WindowInsets windowInsets = secretMediaViewer.i0;
                if (windowInsets != null) {
                    if (cm.y) {
                        int i5 = cm.q.y;
                        if (size2 > i5) {
                            size2 = i5;
                        }
                        size2 += cm.m;
                    }
                    size2 -= windowInsets.getSystemWindowInsetBottom();
                    size -= windowInsets.getSystemWindowInsetRight();
                } else {
                    int i6 = cm.q.y;
                    if (size2 > i6) {
                        size2 = i6;
                    }
                }
                setMeasuredDimension(size, size2);
                WindowInsets windowInsets2 = secretMediaViewer.i0;
                if (windowInsets2 != null) {
                    size -= windowInsets2.getSystemWindowInsetLeft();
                }
                secretMediaViewer.e.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
                return;
            case 22:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 1073741824));
                return;
            case 25:
                j1b j1bVar = (j1b) obj;
                mca mcaVar = j1bVar.k1;
                int size3 = View.MeasureSpec.getSize(i2) - cm.m;
                getMeasuredWidth();
                int y = le9.y(54.0f, jp6.g(), le9.w(56.0f, cm.M(56.0f), 1));
                int i7 = size3 / 5;
                if (y < i7 * 3) {
                    i3 = cm.M(8.0f);
                } else {
                    i3 = i7 << 1;
                    if (y < size3) {
                        i3 -= size3 - y;
                    }
                }
                if (mcaVar.getPaddingTop() != i3) {
                    j1bVar.p1 = true;
                    mcaVar.setPadding(0, i3, 0, cm.M(8.0f));
                    j1bVar.p1 = false;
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
                cba cbaVar = (cba) this.b;
                um0.d(cbaVar.h, cbaVar.s);
                ViewGroup viewGroup = cbaVar.H;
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
                    sr8 sr8Var = (sr8) obj;
                    if (sr8Var.i1) {
                        sr8Var.v0(false);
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
                ((c5d) obj).a0.onTouchEvent(motionEvent);
                return super.onTouchEvent(motionEvent);
            case 25:
                if (((j1b) obj).L || !super.onTouchEvent(motionEvent)) {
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
                bn9 bn9Var = (bn9) obj;
                super.requestLayout();
                try {
                    measure(View.MeasureSpec.makeMeasureSpec(bn9Var.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(bn9Var.getMeasuredHeight(), 1073741824));
                    layout(0, 0, bn9Var.f1.getMeasuredWidth(), bn9Var.f1.getMeasuredHeight());
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 25:
                if (!((j1b) obj).p1) {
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
                RectF rectF = ProfileActivity.v7;
                ((ProfileActivity) obj).j4();
                return;
            case 24:
                super.setScaleX(f);
                ((ata) obj).w0();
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
                Drawable[] drawableArr = PhotoViewer.i9;
                ((PhotoViewer) obj).H0();
                return;
            case 27:
                super.setTranslationY(f);
                yab yabVar = ((pcb) obj).Y1;
                if (yabVar != null && yabVar.getVisibility() == 0) {
                    yabVar.invalidate();
                    return;
                }
                return;
            default:
                super.setTranslationY(f);
                return;
        }
    }

    public la6(olb olbVar, Context context) {
        super(context);
        this.a = (byte) 29;
        this.b = olbVar;
        setWillNotDraw(false);
    }

    public la6(ep8 ep8Var, Context context) {
        super(context);
        this.a = (byte) 11;
        this.b = ep8Var;
        setWillNotDraw(false);
    }

    public la6(sr8 sr8Var, Context context) {
        super(context);
        this.a = (byte) 0;
        this.b = sr8Var;
        setWillNotDraw(false);
    }

    public la6(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }

    private final void a(Configuration configuration) {
    }
}
