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
public final class af6 extends FrameLayout {
    public final byte a;
    public final Object b;

    public af6(k3b k3bVar, Context context) {
        super(context);
        this.a = (byte) 25;
        this.b = k3bVar;
        setClipChildren(false);
        setClipToPadding(false);
    }

    @Override
    public final WindowInsets dispatchApplyWindowInsets(WindowInsets windowInsets) {
        switch (this.a) {
            case 0:
                Typeface typeface = an.a;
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
        wf2 wf2Var;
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
                String str = LaunchActivity.I1;
                View view = launchActivity.I0;
                if (view != null && view.getBackground() != null) {
                    int[] iArr2 = launchActivity.E1;
                    if (iArr2 == null) {
                        iArr2 = new int[2];
                        launchActivity.E1 = iArr2;
                    }
                    launchActivity.I0.getLocationInWindow(iArr2);
                    int[] iArr3 = launchActivity.E1;
                    int i = iArr3[0];
                    int i2 = iArr3[1];
                    getLocationInWindow(iArr3);
                    int i3 = i2 - launchActivity.E1[1];
                    canvas3.save();
                    canvas3.translate(i - iArr[0], i3);
                    launchActivity.I0.getBackground().draw(canvas3);
                    canvas3.restore();
                    return;
                }
                return;
            case 2:
                lw6 lw6Var = (lw6) obj;
                int i4 = ord.U6;
                int themedColor = lw6Var.getThemedColor(i4);
                int i5 = ord.X5;
                int themedColor2 = lw6Var.getThemedColor(i5);
                roe roeVar = lw6Var.c;
                if (roeVar != null) {
                    f = roeVar.o(lw6Var.w ? 1 : 0);
                } else {
                    f = 1.0f;
                }
                int f5 = gr2.f(f, themedColor, themedColor2);
                int i6 = lw6Var.T;
                if (i6 != 0) {
                    canvas3.drawRect(0.0f, 0.0f, i6, getHeight(), ord.k0(f5));
                }
                if (lw6Var.U != 0) {
                    canvas.drawRect(getWidth() - lw6Var.U, 0.0f, getWidth(), getHeight(), ord.k0(f5));
                }
                super.dispatchDraw(canvas);
                lw6Var.l0();
                bb5 bb5Var = lw6Var.Z;
                int themedColor3 = lw6Var.getThemedColor(i4);
                int themedColor4 = lw6Var.getThemedColor(i5);
                roe roeVar2 = lw6Var.c;
                if (roeVar2 != null) {
                    f4 = roeVar2.o(lw6Var.w ? 1 : 0);
                }
                bb5Var.a(gr2.f(f4, themedColor3, themedColor4));
                iw6 iw6Var = lw6Var.O;
                if (iw6Var != null) {
                    iw6Var.invalidate();
                    return;
                }
                return;
            case 18:
                ica icaVar = (ica) obj;
                if (icaVar.r > 0.0f && icaVar.e != null) {
                    icaVar.f.reset();
                    float width = getWidth() / icaVar.c.getWidth();
                    icaVar.f.postScale(width, width);
                    icaVar.d.setLocalMatrix(icaVar.f);
                    icaVar.e.setAlpha((int) (icaVar.r * 255.0f));
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), icaVar.e);
                } else {
                    canvas2 = canvas;
                }
                super.dispatchDraw(canvas);
                Drawable drawable = icaVar.I;
                if (drawable != null) {
                    drawable.setAlpha((int) (icaVar.r * 255.0f));
                    canvas2.save();
                    float f6 = icaVar.L;
                    float f7 = icaVar.K;
                    float f8 = icaVar.r;
                    canvas2.translate((f7 * f8) + f6, (0.0f * f8) + icaVar.M);
                    float V1 = an.V1(an.V1(Math.min(icaVar.N, icaVar.O), Math.max(icaVar.N, icaVar.O), 0.75f), 1.0f, icaVar.r);
                    canvas2.scale(V1, V1, ((icaVar.I.getBounds().width() / 2.0f) * icaVar.N) + (-icaVar.L) + icaVar.I.getBounds().left, ((icaVar.I.getBounds().height() / 2.0f) * icaVar.O) + (-icaVar.M) + icaVar.I.getBounds().top);
                    eo0 eo0Var = icaVar.J;
                    if (eo0Var != null) {
                        eo0Var.setAlpha((int) (icaVar.r * 255.0f));
                        icaVar.J.draw(canvas2);
                    }
                    icaVar.I.draw(canvas2);
                    canvas2.restore();
                    return;
                }
                return;
            case 20:
                iga igaVar = (iga) obj;
                if (igaVar.s > 0.0f && igaVar.n != null) {
                    igaVar.r.reset();
                    float width2 = getWidth() / igaVar.f.getWidth();
                    igaVar.r.postScale(width2, width2);
                    igaVar.h.setLocalMatrix(igaVar.r);
                    igaVar.n.setAlpha((int) (igaVar.s * 255.0f));
                    canvas3.drawRect(0.0f, 0.0f, getWidth(), getHeight(), igaVar.n);
                }
                if (igaVar.b0 && (wf2Var = igaVar.S) != null) {
                    wf2Var.setVisibility(4);
                    igaVar.b0 = false;
                }
                super.dispatchDraw(canvas);
                return;
            case 21:
                fia fiaVar = (fia) obj;
                ImageReceiver imageReceiver2 = fiaVar.b;
                Rect rect = fiaVar.e;
                pja pjaVar = fiaVar.T;
                zia ziaVar = fiaVar.a;
                if (fiaVar.n != null && fiaVar.r != null) {
                    canvas3.save();
                    canvas3.scale(12.0f, 12.0f);
                    fiaVar.r.setAlpha((int) (fiaVar.M * 255.0f));
                    canvas3.drawBitmap(fiaVar.n, 0.0f, 0.0f, fiaVar.r);
                    canvas3.restore();
                }
                super.dispatchDraw(canvas);
                if (ziaVar != null) {
                    Drawable drawable2 = ziaVar.H;
                    if (drawable2 != null) {
                        if (fiaVar.y) {
                            f3 = 2.0f;
                            f2 = 255.0f;
                            drawable2.setColorFilter(new PorterDuffColorFilter(gr2.f(fiaVar.M, pjaVar.r1, pjaVar.j1), PorterDuff.Mode.MULTIPLY));
                        } else {
                            f2 = 255.0f;
                            f3 = 2.0f;
                            drawable2.setColorFilter(pjaVar.o1);
                        }
                        drawable2.setAlpha((int) ((1.0f - fiaVar.M) * f2));
                        RectF rectF = an.P;
                        rectF.set(rect);
                        float f9 = ziaVar.P;
                        if (f9 == 0.0f && ziaVar.U <= 0.0f) {
                            max = 1.0f;
                        } else {
                            max = (((1.0f - Math.max(ziaVar.U * 0.8f, f9)) * 0.2f) + 0.8f) * 1.0f;
                        }
                        Rect rect2 = an.Q;
                        rect2.set((int) (rectF.centerX() - ((rectF.width() / f3) * max)), (int) (rectF.centerY() - ((rectF.height() / f3) * max)), (int) (((rectF.width() / f3) * max) + rectF.centerX()), (int) (((rectF.height() / f3) * max) + rectF.centerY()));
                        float f10 = 1.0f - ((1.0f - fiaVar.M) * (1.0f - ziaVar.Q));
                        canvas3.save();
                        if (f10 < 1.0f) {
                            canvas3.translate(rect2.left, rect2.top);
                            canvas3.scale(1.0f, f10, 0.0f, 0.0f);
                            canvas3.skew((1.0f - f10) * (1.0f - ((ziaVar.R * f3) / 8.0f)), 0.0f);
                            canvas3.translate(-rect2.left, -rect2.top);
                        }
                        canvas3.clipRect(0.0f, 0.0f, getWidth(), (fiaVar.M * an.M(45.0f)) + fiaVar.J);
                        drawable2.setBounds(rect2);
                        drawable2.draw(canvas3);
                        canvas3.restore();
                        int i7 = ziaVar.R;
                        if (i7 == 0) {
                            rect2.offset(an.M(f10 * 8.0f), 0);
                        } else if (i7 == 1) {
                            rect2.offset(an.M(f10 * 4.0f), 0);
                        } else if (i7 == 6) {
                            rect2.offset(-an.M(f10 * (-4.0f)), 0);
                        } else if (i7 == 7) {
                            rect2.offset(an.M(f10 * (-8.0f)), 0);
                        }
                        canvas3.saveLayerAlpha(rect2.left, rect2.top, rect2.right, rect2.bottom, (int) ((1.0f - fiaVar.M) * f2), 31);
                        canvas3 = canvas3;
                        canvas3.clipRect(rect2);
                        canvas3.translate((int) (pjaVar.e0.getX() + pjaVar.s0.getX() + fiaVar.H), pjaVar.e0.getY() + ((int) pjaVar.s0.getY()) + fiaVar.I);
                        pjaVar.s0.draw(canvas3);
                        canvas3.restore();
                    } else if (ziaVar.r && (imageReceiver = ziaVar.f) != null) {
                        imageReceiver.setAlpha(1.0f - fiaVar.M);
                        ziaVar.f.i0(rect);
                        ziaVar.f.g(canvas3);
                    }
                }
                if (imageReceiver2 != null) {
                    imageReceiver2.setAlpha(fiaVar.M);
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
            case 5:
                if (motionEvent.getActionMasked() == 8) {
                    for (mi4 mi4Var : ((y08) this.b).c0) {
                        mi4Var.a.e();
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
                for (mi4 mi4Var : ((y08) obj).c0) {
                    mi4Var.a.e();
                }
                return super.dispatchKeyEvent(keyEvent);
            case 22:
                f02 f02Var = (f02) obj;
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && f02Var.isShowing()) {
                    f02Var.dismiss();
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
                    ((ica) obj).onBackPressed();
                    return true;
                }
                return super.dispatchKeyEventPreIme(keyEvent);
            case 19:
            default:
                return super.dispatchKeyEventPreIme(keyEvent);
            case 20:
                if (keyEvent != null && keyEvent.getKeyCode() == 4 && keyEvent.getAction() == 1) {
                    ((iga) obj).dismiss();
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
            case 4:
                xz6 xz6Var = (xz6) obj;
                wz6 wz6Var = xz6Var.V;
                if (wz6Var != null && wz6Var.t0()) {
                    return xz6Var.V.K(motionEvent);
                }
                return super.dispatchTouchEvent(motionEvent);
            case 5:
                y08 y08Var = (y08) obj;
                for (mi4 mi4Var : y08Var.c0) {
                    mi4Var.a.e();
                }
                y08Var.e0.d(motionEvent.getDownTime());
                return super.dispatchTouchEvent(motionEvent);
            case 25:
                k3b k3bVar = (k3b) obj;
                if (motionEvent.getActionMasked() == 0 && (k3bVar.h0 || motionEvent.getY() >= k3bVar.e0)) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            case 27:
                if (((wib) obj).x0) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override
    public final boolean drawChild(android.graphics.Canvas r10, android.view.View r11, long r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.af6.drawChild(android.graphics.Canvas, android.view.View, long):boolean");
    }

    @Override
    public final void onAttachedToWindow() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 3:
                super.onAttachedToWindow();
                an.i3(((jx6) obj).u0, 500L);
                return;
            case 21:
                super.onAttachedToWindow();
                ImageReceiver imageReceiver = ((fia) obj).b;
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
                an.r(((jx6) obj).u0);
                return;
            case 21:
                super.onDetachedFromWindow();
                ImageReceiver imageReceiver = ((fia) obj).b;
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
        af6 af6Var;
        l17 l17Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 10:
                nq8 nq8Var = (nq8) obj;
                Rect rect = nq8Var.J0;
                Rect rect2 = nq8Var.I0;
                Paint paint = nq8Var.K0;
                v5b v5bVar = nq8Var.A0;
                Bitmap bitmap = nq8Var.F0;
                if (nq8Var.E0 != null) {
                    canvas.save();
                    float e = nq8Var.z0.e(nq8Var.y0);
                    canvas.scale(1.0f - (e * 2.0f), 1.0f, v5bVar.a / 2.0f, 0.0f);
                    canvas.skew(0.0f, kl4.h(1.0f, e, e * 4.0f, 0.25f));
                    float e2 = nq8Var.D0.e(nq8Var.C0);
                    if (!nq8Var.C0) {
                        canvas.save();
                        paint.setAlpha((int) ((1.0f - e2) * 255.0f));
                        if (bitmap != null) {
                            canvas.translate(af6Var.getWidth() / 2.0f, af6Var.getHeight() / 2.0f);
                            canvas.rotate(nq8Var.B0);
                            float max = Math.max(v5bVar.a / bitmap.getWidth(), v5bVar.b / bitmap.getHeight());
                            canvas.scale(max, max);
                            if (nq8Var.M0 != null) {
                                canvas.rotate(-nq8Var.getOrientation());
                                int contentWidth = nq8Var.getContentWidth();
                                int contentHeight = nq8Var.getContentHeight();
                                if (((nq8Var.getOrientation() + nq8Var.M0.k) / 90) % 2 == 1) {
                                    contentWidth = nq8Var.getContentHeight();
                                    contentHeight = nq8Var.getContentWidth();
                                }
                                l17 l17Var2 = nq8Var.M0;
                                float f = l17Var2.e;
                                float f2 = l17Var2.f;
                                float f3 = contentWidth;
                                float f4 = contentHeight;
                                canvas.clipRect(((-contentWidth) * f) / 2.0f, ((-contentHeight) * f2) / 2.0f, (f * f3) / 2.0f, (f2 * f4) / 2.0f);
                                float f5 = nq8Var.M0.c;
                                canvas.scale(f5, f5);
                                l17 l17Var3 = nq8Var.M0;
                                canvas.translate(l17Var3.a * f3, l17Var3.b * f4);
                                canvas.rotate(nq8Var.M0.d + l17Var.k);
                                if (nq8Var.M0.l) {
                                    canvas.scale(-1.0f, 1.0f);
                                }
                                canvas.rotate(nq8Var.getOrientation());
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
                p2b p2bVar = (p2b) obj;
                Drawable drawable = p2bVar.m1;
                drawable.setBounds(0, p2bVar.o1 - p2bVar.u0, getMeasuredWidth(), getMeasuredHeight());
                drawable.draw(canvas);
                return;
            case 28:
                fnb fnbVar = (fnb) obj;
                ImageReceiver imageReceiver = fnbVar.C0;
                v5b v5bVar2 = fnbVar.A0;
                if (fnbVar.B0 != null) {
                    canvas.save();
                    float e3 = fnbVar.z0.e(fnbVar.y0);
                    canvas.scale(1.0f - (e3 * 2.0f), 1.0f, v5bVar2.a / 2.0f, 0.0f);
                    canvas.skew(0.0f, kl4.h(1.0f, e3, 4.0f * e3, 0.25f));
                    imageReceiver.h0(0.0f, 0.0f, (int) v5bVar2.a, (int) v5bVar2.b);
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
            case 7:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                accessibilityNodeInfo.setText(qo6.G(((no8) obj).b.size(), "AccDescrSendPhotos", new Object[0]));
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
                accessibilityNodeInfo.setText(qo6.G(((bq8) obj).b.size(), "AccDescrSendPhotos", new Object[0]));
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
                p2b p2bVar = (p2b) obj;
                if (motionEvent.getAction() == 0 && p2bVar.o1 != 0 && motionEvent.getY() < p2bVar.o1) {
                    p2bVar.dismiss();
                    return true;
                }
                return super.onInterceptTouchEvent(motionEvent);
            default:
                return super.onInterceptTouchEvent(motionEvent);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        h6b[] h6bVarArr;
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
                xu6 xu6Var = (xu6) obj;
                for (h6b h6bVar : xu6Var.b) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) h6bVar.getLayoutParams();
                    int M2 = an.M(16.0f) + getHeight();
                    if (!h6bVar.a() && xu6Var.c.getVisibility() == 0) {
                        M2 += an.M(230.0f);
                    }
                    h6bVar.layout(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, getWidth() - marginLayoutParams.rightMargin, M2);
                }
                return;
            case 2:
                super.onLayout(z, i, i2, i3, i4);
                lw6 lw6Var = (lw6) obj;
                lw6Var.t0();
                lw6Var.r0();
                lw6Var.n0();
                return;
            case 18:
                super.onLayout(z, i, i2, i3, i4);
                ica icaVar = (ica) obj;
                af6 af6Var = icaVar.s;
                b6b b6bVar = icaVar.w;
                Drawable drawable = icaVar.I;
                if (drawable != null) {
                    Rect bounds = drawable.getBounds();
                    if (icaVar.y != null) {
                        float f2 = icaVar.L;
                        float f3 = bounds.left + f2;
                        float f4 = bounds.right + f2;
                        float f5 = icaVar.M;
                        float f6 = bounds.top + f5;
                        float f7 = bounds.bottom + f5;
                        if (!icaVar.P) {
                            int i7 = ((f4 - frameLayout.getMeasuredWidth()) > an.M(8.0f) ? 1 : ((f4 - frameLayout.getMeasuredWidth()) == an.M(8.0f) ? 0 : -1));
                            ViewGroup viewGroup = icaVar.H;
                            if (i7 < 0) {
                                viewGroup.setPivotX(an.M(6.0f));
                                icaVar.y.setX(Math.min(b6bVar.getWidth() - icaVar.y.getWidth(), f3 - an.M(10.0f)) - b6bVar.getX());
                                z2 = false;
                                f = 16.0f;
                            } else {
                                viewGroup.setPivotX(viewGroup.getMeasuredWidth() - an.M(6.0f));
                                f = 16.0f;
                                icaVar.y.setX(Math.max(an.M(8.0f), (an.M(4.0f) + f4) - icaVar.y.getMeasuredWidth()) - b6bVar.getX());
                                z2 = true;
                            }
                            float x = icaVar.y.getX();
                            if (z2) {
                                M = ((x + icaVar.y.getWidth()) - an.M(6.0f)) - f4;
                            } else {
                                M = (x + an.M(10.0f)) - f3;
                            }
                            icaVar.K = M;
                        } else {
                            f = 16.0f;
                            z2 = false;
                        }
                        if (icaVar.J != null) {
                            i5 = an.M(21.0f);
                        } else {
                            i5 = 0;
                        }
                        float f8 = f7 + i5;
                        int i8 = ((icaVar.y.getMeasuredHeight() + f8) > (af6Var.getMeasuredHeight() - an.M(f)) ? 1 : ((icaVar.y.getMeasuredHeight() + f8) == (af6Var.getMeasuredHeight() - an.M(f)) ? 0 : -1));
                        ViewGroup viewGroup2 = icaVar.H;
                        if (i8 > 0) {
                            viewGroup2.setPivotY(viewGroup2.getMeasuredHeight() - an.M(6.0f));
                            icaVar.y.setY(((f6 - an.M(4.0f)) - icaVar.y.getMeasuredHeight()) - b6bVar.getY());
                            z3 = true;
                        } else {
                            viewGroup2.setPivotY(an.M(6.0f));
                            icaVar.y.setY(Math.min((af6Var.getHeight() - icaVar.y.getMeasuredHeight()) - an.M(f), f8) - b6bVar.getY());
                        }
                        y66 y66Var = icaVar.x;
                        y66Var.O = true;
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = y66Var.K;
                        actionBarPopupWindow$ActionBarPopupWindowLayout.c = z2;
                        actionBarPopupWindow$ActionBarPopupWindowLayout.d = z3;
                        return;
                    }
                    return;
                }
                return;
            case 19:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) obj;
                WindowInsets windowInsets = secretMediaViewer.i0;
                if (windowInsets != null) {
                    i6 = windowInsets.getSystemWindowInsetLeft();
                } else {
                    i6 = 0;
                }
                pga pgaVar = secretMediaViewer.e;
                pgaVar.layout(i6, 0, pgaVar.getMeasuredWidth() + i6, secretMediaViewer.e.getMeasuredHeight());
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
            case 20:
                super.onLayout(z, i, i2, i3, i4);
                ((iga) obj).d();
                return;
            case 21:
                super.onLayout(z, i, i2, i3, i4);
                fia fiaVar = (fia) obj;
                Context context = fiaVar.getContext();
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
                    Bitmap bitmap = fiaVar.n;
                    if (bitmap == null || bitmap.getWidth() != decorView.getMeasuredWidth() || fiaVar.n.getHeight() != decorView.getMeasuredHeight()) {
                        fiaVar.f();
                        return;
                    }
                    return;
                }
                return;
            case 24:
                super.onLayout(z, i, i2, i3, i4);
                ((p2b) obj).A0();
                return;
            default:
                super.onLayout(z, i, i2, i3, i4);
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        h6b[] h6bVarArr;
        int R0;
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
                xu6 xu6Var = (xu6) obj;
                for (h6b h6bVar : xu6Var.b) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) h6bVar.getLayoutParams();
                    int M = an.M(16.0f) + (measuredHeight2 - marginLayoutParams.topMargin);
                    if (!h6bVar.a() && xu6Var.c.getVisibility() == 0) {
                        M += an.M(230.0f);
                    }
                    h6bVar.measure(View.MeasureSpec.makeMeasureSpec((measuredWidth - marginLayoutParams.rightMargin) - marginLayoutParams.leftMargin, 1073741824), View.MeasureSpec.makeMeasureSpec(M, 1073741824));
                }
                return;
            case 5:
                y08 y08Var = (y08) obj;
                int R02 = y08Var.R0();
                int i4 = 0;
                while (true) {
                    u08[] u08VarArr = y08Var.b;
                    if (i4 < u08VarArr.length) {
                        u08 u08Var = u08VarArr[i4];
                        if (i4 == 2) {
                            R0 = y08Var.U0();
                        } else {
                            R0 = y08Var.R0() - an.M(9.0f);
                        }
                        int M2 = an.M(48.0f) + R0;
                        t08 t08Var = u08Var.h;
                        if (t08Var != null && t08Var.getPaddingTop() != M2) {
                            t08 t08Var2 = u08Var.h;
                            t08Var2.setPadding(0, M2, 0, t08Var2.getPaddingBottom());
                        }
                        n08 n08Var = u08Var.j;
                        if (n08Var != null) {
                            n08Var.setIndicatorTop(M2);
                        }
                        i4++;
                    } else {
                        y08Var.m2();
                        o08 o08Var = y08Var.O;
                        if (o08Var != null && o08Var.getLayoutParams().height != an.M(8.0f) + R02) {
                            y08Var.O.getLayoutParams().height = an.M(8.0f) + R02;
                            y08Var.O.requestLayout();
                        }
                        super.onMeasure(i, i2);
                        return;
                    }
                }
                break;
            case 6:
                yk8 yk8Var = (yk8) obj;
                FrameLayout frameLayout = yk8Var.P;
                if (frameLayout != null) {
                    ((ViewGroup.MarginLayoutParams) frameLayout.getLayoutParams()).height = a.getCurrentActionBarHeight();
                    ((ViewGroup.MarginLayoutParams) yk8Var.P.getLayoutParams()).topMargin = an.m;
                }
                super.onMeasure(i, i2);
                return;
            case 13:
                w19 w19Var = (w19) obj;
                if (w19Var.L0) {
                    w19Var.s1 = View.MeasureSpec.getSize(i);
                } else {
                    w19Var.s1 = (int) (Math.min(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2)) * 0.8f);
                }
                super.onMeasure(i, i2);
                return;
            case 14:
                super.onMeasure(i, i2);
                j29 j29Var = (j29) ((zc) obj).d;
                qg4 qg4Var = j29Var.l2;
                if (qg4Var != null) {
                    top = qg4Var.getTop();
                    measuredHeight = j29Var.l2.getMeasuredHeight();
                } else {
                    View view = j29Var.v2;
                    if (view != null) {
                        top = view.getTop();
                        measuredHeight = j29Var.v2.getMeasuredHeight();
                    } else {
                        f = 0.0f;
                        j29Var.k2.setTranslationY(f - (ybVar.getMeasuredHeight() / 2.0f));
                        return;
                    }
                }
                f = (measuredHeight / 2.0f) + top;
                j29Var.k2.setTranslationY(f - (ybVar.getMeasuredHeight() / 2.0f));
                return;
            case 16:
                super.onMeasure(i, i2);
                RectF rectF = ProfileActivity.o7;
                ((ProfileActivity) obj).o4();
                return;
            case 19:
                int size = View.MeasureSpec.getSize(i);
                int size2 = View.MeasureSpec.getSize(i2);
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) obj;
                WindowInsets windowInsets = secretMediaViewer.i0;
                if (windowInsets != null) {
                    if (an.y) {
                        int i5 = an.q.y;
                        if (size2 > i5) {
                            size2 = i5;
                        }
                        size2 += an.m;
                    }
                    size2 -= windowInsets.getSystemWindowInsetBottom();
                    size -= windowInsets.getSystemWindowInsetRight();
                } else {
                    int i6 = an.q.y;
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
            case 21:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 1073741824));
                return;
            case 24:
                p2b p2bVar = (p2b) obj;
                tda tdaVar = p2bVar.k1;
                int size3 = View.MeasureSpec.getSize(i2) - an.m;
                getMeasuredWidth();
                int x = de9.x(54.0f, lq6.g(), de9.v(56.0f, an.M(56.0f), 1));
                int i7 = size3 / 5;
                if (x < i7 * 3) {
                    i3 = an.M(8.0f);
                } else {
                    i3 = i7 << 1;
                    if (x < size3) {
                        i3 -= size3 - x;
                    }
                }
                if (tdaVar.getPaddingTop() != i3) {
                    p2bVar.p1 = true;
                    tdaVar.setPadding(0, i3, 0, an.M(8.0f));
                    p2bVar.p1 = false;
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
                ica icaVar = (ica) this.b;
                rn0.d(icaVar.h, icaVar.s);
                ViewGroup viewGroup = icaVar.H;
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
                ((sqe) obj).a0.onTouchEvent(motionEvent);
                return super.onTouchEvent(motionEvent);
            case 24:
                if (((p2b) obj).L || !super.onTouchEvent(motionEvent)) {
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
                oo9 oo9Var = (oo9) obj;
                super.requestLayout();
                try {
                    measure(View.MeasureSpec.makeMeasureSpec(oo9Var.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(oo9Var.getMeasuredHeight(), 1073741824));
                    layout(0, 0, oo9Var.f1.getMeasuredWidth(), oo9Var.f1.getMeasuredHeight());
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 24:
                if (!((p2b) obj).p1) {
                    super.requestLayout();
                    return;
                }
                return;
            case 29:
                if (!((bob) obj).Z1) {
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
                RectF rectF = ProfileActivity.o7;
                ((ProfileActivity) obj).o4();
                return;
            case 23:
                super.setScaleX(f);
                ((jua) obj).x0();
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
                Drawable[] drawableArr = PhotoViewer.i9;
                ((PhotoViewer) obj).I0();
                return;
            case 26:
                super.setTranslationY(f);
                ocb ocbVar = ((geb) obj).Y1;
                if (ocbVar != null && ocbVar.getVisibility() == 0) {
                    ocbVar.invalidate();
                    return;
                }
                return;
            default:
                super.setTranslationY(f);
                return;
        }
    }

    public af6(fnb fnbVar, Context context) {
        super(context);
        this.a = (byte) 28;
        this.b = fnbVar;
        setWillNotDraw(false);
    }

    public af6(nq8 nq8Var, Context context) {
        super(context);
        this.a = (byte) 10;
        this.b = nq8Var;
        setWillNotDraw(false);
    }

    public af6(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }

    private final void a(Configuration configuration) {
    }
}
