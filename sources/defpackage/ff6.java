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
public final class ff6 extends FrameLayout {
    public final byte a;
    public final Object b;

    public ff6(s2b s2bVar, Context context) {
        super(context);
        this.a = (byte) 25;
        this.b = s2bVar;
        setClipChildren(false);
        setClipToPadding(false);
    }

    @Override
    public final WindowInsets dispatchApplyWindowInsets(WindowInsets windowInsets) {
        switch (this.a) {
            case 0:
                Typeface typeface = cn.a;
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
        dg2 dg2Var;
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
                pw6 pw6Var = (pw6) obj;
                int i4 = d7c.U6;
                int themedColor = pw6Var.getThemedColor(i4);
                int i5 = d7c.X5;
                int themedColor2 = pw6Var.getThemedColor(i5);
                a4d a4dVar = pw6Var.c;
                if (a4dVar != null) {
                    f = a4dVar.p(pw6Var.w ? 1 : 0);
                } else {
                    f = 1.0f;
                }
                int f5 = mr2.f(f, themedColor, themedColor2);
                int i6 = pw6Var.T;
                if (i6 != 0) {
                    canvas3.drawRect(0.0f, 0.0f, i6, getHeight(), d7c.k0(f5));
                }
                if (pw6Var.U != 0) {
                    canvas.drawRect(getWidth() - pw6Var.U, 0.0f, getWidth(), getHeight(), d7c.k0(f5));
                }
                super.dispatchDraw(canvas);
                pw6Var.k0();
                fb5 fb5Var = pw6Var.Z;
                int themedColor3 = pw6Var.getThemedColor(i4);
                int themedColor4 = pw6Var.getThemedColor(i5);
                a4d a4dVar2 = pw6Var.c;
                if (a4dVar2 != null) {
                    f4 = a4dVar2.p(pw6Var.w ? 1 : 0);
                }
                fb5Var.a(mr2.f(f4, themedColor3, themedColor4));
                mw6 mw6Var = pw6Var.O;
                if (mw6Var != null) {
                    mw6Var.invalidate();
                    return;
                }
                return;
            case 18:
                qba qbaVar = (qba) obj;
                if (qbaVar.r > 0.0f && qbaVar.e != null) {
                    qbaVar.f.reset();
                    float width = getWidth() / qbaVar.c.getWidth();
                    qbaVar.f.postScale(width, width);
                    qbaVar.d.setLocalMatrix(qbaVar.f);
                    qbaVar.e.setAlpha((int) (qbaVar.r * 255.0f));
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), qbaVar.e);
                } else {
                    canvas2 = canvas;
                }
                super.dispatchDraw(canvas);
                Drawable drawable = qbaVar.I;
                if (drawable != null) {
                    drawable.setAlpha((int) (qbaVar.r * 255.0f));
                    canvas2.save();
                    float f6 = qbaVar.L;
                    float f7 = qbaVar.K;
                    float f8 = qbaVar.r;
                    canvas2.translate((f7 * f8) + f6, (0.0f * f8) + qbaVar.M);
                    float V1 = cn.V1(cn.V1(Math.min(qbaVar.N, qbaVar.O), Math.max(qbaVar.N, qbaVar.O), 0.75f), 1.0f, qbaVar.r);
                    canvas2.scale(V1, V1, ((qbaVar.I.getBounds().width() / 2.0f) * qbaVar.N) + (-qbaVar.L) + qbaVar.I.getBounds().left, ((qbaVar.I.getBounds().height() / 2.0f) * qbaVar.O) + (-qbaVar.M) + qbaVar.I.getBounds().top);
                    ho0 ho0Var = qbaVar.J;
                    if (ho0Var != null) {
                        ho0Var.setAlpha((int) (qbaVar.r * 255.0f));
                        qbaVar.J.draw(canvas2);
                    }
                    qbaVar.I.draw(canvas2);
                    canvas2.restore();
                    return;
                }
                return;
            case 20:
                qfa qfaVar = (qfa) obj;
                if (qfaVar.s > 0.0f && qfaVar.n != null) {
                    qfaVar.r.reset();
                    float width2 = getWidth() / qfaVar.f.getWidth();
                    qfaVar.r.postScale(width2, width2);
                    qfaVar.h.setLocalMatrix(qfaVar.r);
                    qfaVar.n.setAlpha((int) (qfaVar.s * 255.0f));
                    canvas3.drawRect(0.0f, 0.0f, getWidth(), getHeight(), qfaVar.n);
                }
                if (qfaVar.b0 && (dg2Var = qfaVar.S) != null) {
                    dg2Var.setVisibility(4);
                    qfaVar.b0 = false;
                }
                super.dispatchDraw(canvas);
                return;
            case 21:
                mha mhaVar = (mha) obj;
                ImageReceiver imageReceiver2 = mhaVar.b;
                Rect rect = mhaVar.e;
                xia xiaVar = mhaVar.T;
                gia giaVar = mhaVar.a;
                if (mhaVar.n != null && mhaVar.r != null) {
                    canvas3.save();
                    canvas3.scale(12.0f, 12.0f);
                    mhaVar.r.setAlpha((int) (mhaVar.M * 255.0f));
                    canvas3.drawBitmap(mhaVar.n, 0.0f, 0.0f, mhaVar.r);
                    canvas3.restore();
                }
                super.dispatchDraw(canvas);
                if (giaVar != null) {
                    Drawable drawable2 = giaVar.H;
                    if (drawable2 != null) {
                        if (mhaVar.y) {
                            f3 = 2.0f;
                            f2 = 255.0f;
                            drawable2.setColorFilter(new PorterDuffColorFilter(mr2.f(mhaVar.M, xiaVar.r1, xiaVar.j1), PorterDuff.Mode.MULTIPLY));
                        } else {
                            f2 = 255.0f;
                            f3 = 2.0f;
                            drawable2.setColorFilter(xiaVar.o1);
                        }
                        drawable2.setAlpha((int) ((1.0f - mhaVar.M) * f2));
                        RectF rectF = cn.P;
                        rectF.set(rect);
                        float f9 = giaVar.P;
                        if (f9 == 0.0f && giaVar.U <= 0.0f) {
                            max = 1.0f;
                        } else {
                            max = (((1.0f - Math.max(giaVar.U * 0.8f, f9)) * 0.2f) + 0.8f) * 1.0f;
                        }
                        Rect rect2 = cn.Q;
                        rect2.set((int) (rectF.centerX() - ((rectF.width() / f3) * max)), (int) (rectF.centerY() - ((rectF.height() / f3) * max)), (int) (((rectF.width() / f3) * max) + rectF.centerX()), (int) (((rectF.height() / f3) * max) + rectF.centerY()));
                        float f10 = 1.0f - ((1.0f - mhaVar.M) * (1.0f - giaVar.Q));
                        canvas3.save();
                        if (f10 < 1.0f) {
                            canvas3.translate(rect2.left, rect2.top);
                            canvas3.scale(1.0f, f10, 0.0f, 0.0f);
                            canvas3.skew((1.0f - f10) * (1.0f - ((giaVar.R * f3) / 8.0f)), 0.0f);
                            canvas3.translate(-rect2.left, -rect2.top);
                        }
                        canvas3.clipRect(0.0f, 0.0f, getWidth(), (mhaVar.M * cn.M(45.0f)) + mhaVar.J);
                        drawable2.setBounds(rect2);
                        drawable2.draw(canvas3);
                        canvas3.restore();
                        int i7 = giaVar.R;
                        if (i7 == 0) {
                            rect2.offset(cn.M(f10 * 8.0f), 0);
                        } else if (i7 == 1) {
                            rect2.offset(cn.M(f10 * 4.0f), 0);
                        } else if (i7 == 6) {
                            rect2.offset(-cn.M(f10 * (-4.0f)), 0);
                        } else if (i7 == 7) {
                            rect2.offset(cn.M(f10 * (-8.0f)), 0);
                        }
                        canvas3.saveLayerAlpha(rect2.left, rect2.top, rect2.right, rect2.bottom, (int) ((1.0f - mhaVar.M) * f2), 31);
                        canvas3 = canvas3;
                        canvas3.clipRect(rect2);
                        canvas3.translate((int) (xiaVar.e0.getX() + xiaVar.s0.getX() + mhaVar.H), xiaVar.e0.getY() + ((int) xiaVar.s0.getY()) + mhaVar.I);
                        xiaVar.s0.draw(canvas3);
                        canvas3.restore();
                    } else if (giaVar.r && (imageReceiver = giaVar.f) != null) {
                        imageReceiver.setAlpha(1.0f - mhaVar.M);
                        giaVar.f.i0(rect);
                        giaVar.f.g(canvas3);
                    }
                }
                if (imageReceiver2 != null) {
                    imageReceiver2.setAlpha(mhaVar.M);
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
                    for (ri4 ri4Var : ((o08) this.b).c0) {
                        ri4Var.a.e();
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
                for (ri4 ri4Var : ((o08) obj).c0) {
                    ri4Var.a.e();
                }
                return super.dispatchKeyEvent(keyEvent);
            case 22:
                k02 k02Var = (k02) obj;
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && k02Var.isShowing()) {
                    k02Var.dismiss();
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
                    ((qba) obj).onBackPressed();
                    return true;
                }
                return super.dispatchKeyEventPreIme(keyEvent);
            case 19:
            default:
                return super.dispatchKeyEventPreIme(keyEvent);
            case 20:
                if (keyEvent != null && keyEvent.getKeyCode() == 4 && keyEvent.getAction() == 1) {
                    ((qfa) obj).dismiss();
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
                qz6 qz6Var = (qz6) obj;
                pz6 pz6Var = qz6Var.V;
                if (pz6Var != null && pz6Var.t0()) {
                    return qz6Var.V.K(motionEvent);
                }
                return super.dispatchTouchEvent(motionEvent);
            case 5:
                o08 o08Var = (o08) obj;
                for (ri4 ri4Var : o08Var.c0) {
                    ri4Var.a.e();
                }
                o08Var.e0.d(motionEvent.getDownTime());
                return super.dispatchTouchEvent(motionEvent);
            case 25:
                s2b s2bVar = (s2b) obj;
                if (motionEvent.getActionMasked() == 0 && (s2bVar.h0 || motionEvent.getY() >= s2bVar.e0)) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            case 27:
                if (((eib) obj).x0) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override
    public final boolean drawChild(android.graphics.Canvas r10, android.view.View r11, long r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ff6.drawChild(android.graphics.Canvas, android.view.View, long):boolean");
    }

    @Override
    public final void onAttachedToWindow() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 3:
                super.onAttachedToWindow();
                cn.h3(((nx6) obj).u0, 500L);
                return;
            case 21:
                super.onAttachedToWindow();
                ImageReceiver imageReceiver = ((mha) obj).b;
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
                cn.r(((nx6) obj).u0);
                return;
            case 21:
                super.onDetachedFromWindow();
                ImageReceiver imageReceiver = ((mha) obj).b;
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
        ff6 ff6Var;
        d17 d17Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 10:
                sp8 sp8Var = (sp8) obj;
                Rect rect = sp8Var.J0;
                Rect rect2 = sp8Var.I0;
                Paint paint = sp8Var.K0;
                d5b d5bVar = sp8Var.A0;
                Bitmap bitmap = sp8Var.F0;
                if (sp8Var.E0 != null) {
                    canvas.save();
                    float e = sp8Var.z0.e(sp8Var.y0);
                    canvas.scale(1.0f - (e * 2.0f), 1.0f, d5bVar.a / 2.0f, 0.0f);
                    canvas.skew(0.0f, pl4.h(1.0f, e, e * 4.0f, 0.25f));
                    float e2 = sp8Var.D0.e(sp8Var.C0);
                    if (!sp8Var.C0) {
                        canvas.save();
                        paint.setAlpha((int) ((1.0f - e2) * 255.0f));
                        if (bitmap != null) {
                            canvas.translate(ff6Var.getWidth() / 2.0f, ff6Var.getHeight() / 2.0f);
                            canvas.rotate(sp8Var.B0);
                            float max = Math.max(d5bVar.a / bitmap.getWidth(), d5bVar.b / bitmap.getHeight());
                            canvas.scale(max, max);
                            if (sp8Var.M0 != null) {
                                canvas.rotate(-sp8Var.getOrientation());
                                int contentWidth = sp8Var.getContentWidth();
                                int contentHeight = sp8Var.getContentHeight();
                                if (((sp8Var.getOrientation() + sp8Var.M0.k) / 90) % 2 == 1) {
                                    contentWidth = sp8Var.getContentHeight();
                                    contentHeight = sp8Var.getContentWidth();
                                }
                                d17 d17Var2 = sp8Var.M0;
                                float f = d17Var2.e;
                                float f2 = d17Var2.f;
                                float f3 = contentWidth;
                                float f4 = contentHeight;
                                canvas.clipRect(((-contentWidth) * f) / 2.0f, ((-contentHeight) * f2) / 2.0f, (f * f3) / 2.0f, (f2 * f4) / 2.0f);
                                float f5 = sp8Var.M0.c;
                                canvas.scale(f5, f5);
                                d17 d17Var3 = sp8Var.M0;
                                canvas.translate(d17Var3.a * f3, d17Var3.b * f4);
                                canvas.rotate(sp8Var.M0.d + d17Var.k);
                                if (sp8Var.M0.l) {
                                    canvas.scale(-1.0f, 1.0f);
                                }
                                canvas.rotate(sp8Var.getOrientation());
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
                x1b x1bVar = (x1b) obj;
                Drawable drawable = x1bVar.m1;
                drawable.setBounds(0, x1bVar.o1 - x1bVar.u0, getMeasuredWidth(), getMeasuredHeight());
                drawable.draw(canvas);
                return;
            case 28:
                nmb nmbVar = (nmb) obj;
                ImageReceiver imageReceiver = nmbVar.C0;
                d5b d5bVar2 = nmbVar.A0;
                if (nmbVar.B0 != null) {
                    canvas.save();
                    float e3 = nmbVar.z0.e(nmbVar.y0);
                    canvas.scale(1.0f - (e3 * 2.0f), 1.0f, d5bVar2.a / 2.0f, 0.0f);
                    canvas.skew(0.0f, pl4.h(1.0f, e3, 4.0f * e3, 0.25f));
                    imageReceiver.h0(0.0f, 0.0f, (int) d5bVar2.a, (int) d5bVar2.b);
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
                accessibilityNodeInfo.setText(uo6.G(((rn8) obj).b.size(), "AccDescrSendPhotos", new Object[0]));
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
                accessibilityNodeInfo.setText(uo6.G(((gp8) obj).b.size(), "AccDescrSendPhotos", new Object[0]));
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
                x1b x1bVar = (x1b) obj;
                if (motionEvent.getAction() == 0 && x1bVar.o1 != 0 && motionEvent.getY() < x1bVar.o1) {
                    x1bVar.dismiss();
                    return true;
                }
                return super.onInterceptTouchEvent(motionEvent);
            default:
                return super.onInterceptTouchEvent(motionEvent);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        p5b[] p5bVarArr;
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
                bv6 bv6Var = (bv6) obj;
                for (p5b p5bVar : bv6Var.b) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) p5bVar.getLayoutParams();
                    int M2 = cn.M(16.0f) + getHeight();
                    if (!p5bVar.a() && bv6Var.c.getVisibility() == 0) {
                        M2 += cn.M(230.0f);
                    }
                    p5bVar.layout(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, getWidth() - marginLayoutParams.rightMargin, M2);
                }
                return;
            case 2:
                super.onLayout(z, i, i2, i3, i4);
                pw6 pw6Var = (pw6) obj;
                pw6Var.s0();
                pw6Var.q0();
                pw6Var.m0();
                return;
            case 18:
                super.onLayout(z, i, i2, i3, i4);
                qba qbaVar = (qba) obj;
                ff6 ff6Var = qbaVar.s;
                j5b j5bVar = qbaVar.w;
                Drawable drawable = qbaVar.I;
                if (drawable != null) {
                    Rect bounds = drawable.getBounds();
                    if (qbaVar.y != null) {
                        float f2 = qbaVar.L;
                        float f3 = bounds.left + f2;
                        float f4 = bounds.right + f2;
                        float f5 = qbaVar.M;
                        float f6 = bounds.top + f5;
                        float f7 = bounds.bottom + f5;
                        if (!qbaVar.P) {
                            int i7 = ((f4 - frameLayout.getMeasuredWidth()) > cn.M(8.0f) ? 1 : ((f4 - frameLayout.getMeasuredWidth()) == cn.M(8.0f) ? 0 : -1));
                            ViewGroup viewGroup = qbaVar.H;
                            if (i7 < 0) {
                                viewGroup.setPivotX(cn.M(6.0f));
                                qbaVar.y.setX(Math.min(j5bVar.getWidth() - qbaVar.y.getWidth(), f3 - cn.M(10.0f)) - j5bVar.getX());
                                z2 = false;
                                f = 16.0f;
                            } else {
                                viewGroup.setPivotX(viewGroup.getMeasuredWidth() - cn.M(6.0f));
                                f = 16.0f;
                                qbaVar.y.setX(Math.max(cn.M(8.0f), (cn.M(4.0f) + f4) - qbaVar.y.getMeasuredWidth()) - j5bVar.getX());
                                z2 = true;
                            }
                            float x = qbaVar.y.getX();
                            if (z2) {
                                M = ((x + qbaVar.y.getWidth()) - cn.M(6.0f)) - f4;
                            } else {
                                M = (x + cn.M(10.0f)) - f3;
                            }
                            qbaVar.K = M;
                        } else {
                            f = 16.0f;
                            z2 = false;
                        }
                        if (qbaVar.J != null) {
                            i5 = cn.M(21.0f);
                        } else {
                            i5 = 0;
                        }
                        float f8 = f7 + i5;
                        int i8 = ((qbaVar.y.getMeasuredHeight() + f8) > (ff6Var.getMeasuredHeight() - cn.M(f)) ? 1 : ((qbaVar.y.getMeasuredHeight() + f8) == (ff6Var.getMeasuredHeight() - cn.M(f)) ? 0 : -1));
                        ViewGroup viewGroup2 = qbaVar.H;
                        if (i8 > 0) {
                            viewGroup2.setPivotY(viewGroup2.getMeasuredHeight() - cn.M(6.0f));
                            qbaVar.y.setY(((f6 - cn.M(4.0f)) - qbaVar.y.getMeasuredHeight()) - j5bVar.getY());
                            z3 = true;
                        } else {
                            viewGroup2.setPivotY(cn.M(6.0f));
                            qbaVar.y.setY(Math.min((ff6Var.getHeight() - qbaVar.y.getMeasuredHeight()) - cn.M(f), f8) - j5bVar.getY());
                        }
                        d76 d76Var = qbaVar.x;
                        d76Var.O = true;
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = d76Var.K;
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
                xfa xfaVar = secretMediaViewer.e;
                xfaVar.layout(i6, 0, xfaVar.getMeasuredWidth() + i6, secretMediaViewer.e.getMeasuredHeight());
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
                ((qfa) obj).d();
                return;
            case 21:
                super.onLayout(z, i, i2, i3, i4);
                mha mhaVar = (mha) obj;
                Context context = mhaVar.getContext();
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
                    Bitmap bitmap = mhaVar.n;
                    if (bitmap == null || bitmap.getWidth() != decorView.getMeasuredWidth() || mhaVar.n.getHeight() != decorView.getMeasuredHeight()) {
                        mhaVar.f();
                        return;
                    }
                    return;
                }
                return;
            case 24:
                super.onLayout(z, i, i2, i3, i4);
                ((x1b) obj).A0();
                return;
            default:
                super.onLayout(z, i, i2, i3, i4);
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        p5b[] p5bVarArr;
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
                bv6 bv6Var = (bv6) obj;
                for (p5b p5bVar : bv6Var.b) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) p5bVar.getLayoutParams();
                    int M = cn.M(16.0f) + (measuredHeight2 - marginLayoutParams.topMargin);
                    if (!p5bVar.a() && bv6Var.c.getVisibility() == 0) {
                        M += cn.M(230.0f);
                    }
                    p5bVar.measure(View.MeasureSpec.makeMeasureSpec((measuredWidth - marginLayoutParams.rightMargin) - marginLayoutParams.leftMargin, 1073741824), View.MeasureSpec.makeMeasureSpec(M, 1073741824));
                }
                return;
            case 5:
                o08 o08Var = (o08) obj;
                int R02 = o08Var.R0();
                int i4 = 0;
                while (true) {
                    k08[] k08VarArr = o08Var.b;
                    if (i4 < k08VarArr.length) {
                        k08 k08Var = k08VarArr[i4];
                        if (i4 == 2) {
                            R0 = o08Var.U0();
                        } else {
                            R0 = o08Var.R0() - cn.M(9.0f);
                        }
                        int M2 = cn.M(48.0f) + R0;
                        j08 j08Var = k08Var.h;
                        if (j08Var != null && j08Var.getPaddingTop() != M2) {
                            j08 j08Var2 = k08Var.h;
                            j08Var2.setPadding(0, M2, 0, j08Var2.getPaddingBottom());
                        }
                        d08 d08Var = k08Var.j;
                        if (d08Var != null) {
                            d08Var.setIndicatorTop(M2);
                        }
                        i4++;
                    } else {
                        o08Var.m2();
                        e08 e08Var = o08Var.O;
                        if (e08Var != null && e08Var.getLayoutParams().height != cn.M(8.0f) + R02) {
                            o08Var.O.getLayoutParams().height = cn.M(8.0f) + R02;
                            o08Var.O.requestLayout();
                        }
                        super.onMeasure(i, i2);
                        return;
                    }
                }
                break;
            case 6:
                ck8 ck8Var = (ck8) obj;
                FrameLayout frameLayout = ck8Var.P;
                if (frameLayout != null) {
                    ((ViewGroup.MarginLayoutParams) frameLayout.getLayoutParams()).height = a.getCurrentActionBarHeight();
                    ((ViewGroup.MarginLayoutParams) ck8Var.P.getLayoutParams()).topMargin = cn.m;
                }
                super.onMeasure(i, i2);
                return;
            case 13:
                a19 a19Var = (a19) obj;
                if (a19Var.L0) {
                    a19Var.s1 = View.MeasureSpec.getSize(i);
                } else {
                    a19Var.s1 = (int) (Math.min(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2)) * 0.8f);
                }
                super.onMeasure(i, i2);
                return;
            case 14:
                super.onMeasure(i, i2);
                n19 n19Var = (n19) ((i01) obj).d;
                vg4 vg4Var = n19Var.l2;
                if (vg4Var != null) {
                    top = vg4Var.getTop();
                    measuredHeight = n19Var.l2.getMeasuredHeight();
                } else {
                    View view = n19Var.v2;
                    if (view != null) {
                        top = view.getTop();
                        measuredHeight = n19Var.v2.getMeasuredHeight();
                    } else {
                        f = 0.0f;
                        n19Var.k2.setTranslationY(f - (ybVar.getMeasuredHeight() / 2.0f));
                        return;
                    }
                }
                f = (measuredHeight / 2.0f) + top;
                n19Var.k2.setTranslationY(f - (ybVar.getMeasuredHeight() / 2.0f));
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
                    if (cn.y) {
                        int i5 = cn.q.y;
                        if (size2 > i5) {
                            size2 = i5;
                        }
                        size2 += cn.m;
                    }
                    size2 -= windowInsets.getSystemWindowInsetBottom();
                    size -= windowInsets.getSystemWindowInsetRight();
                } else {
                    int i6 = cn.q.y;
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
                x1b x1bVar = (x1b) obj;
                bda bdaVar = x1bVar.k1;
                int size3 = View.MeasureSpec.getSize(i2) - cn.m;
                getMeasuredWidth();
                int x = hd9.x(54.0f, pq6.g(), hd9.v(56.0f, cn.M(56.0f), 1));
                int i7 = size3 / 5;
                if (x < i7 * 3) {
                    i3 = cn.M(8.0f);
                } else {
                    i3 = i7 << 1;
                    if (x < size3) {
                        i3 -= size3 - x;
                    }
                }
                if (bdaVar.getPaddingTop() != i3) {
                    x1bVar.p1 = true;
                    bdaVar.setPadding(0, i3, 0, cn.M(8.0f));
                    x1bVar.p1 = false;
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
                qba qbaVar = (qba) this.b;
                un0.d(qbaVar.h, qbaVar.s);
                ViewGroup viewGroup = qbaVar.H;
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
                ((b6d) obj).a0.onTouchEvent(motionEvent);
                return super.onTouchEvent(motionEvent);
            case 24:
                if (((x1b) obj).L || !super.onTouchEvent(motionEvent)) {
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
                un9 un9Var = (un9) obj;
                super.requestLayout();
                try {
                    measure(View.MeasureSpec.makeMeasureSpec(un9Var.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(un9Var.getMeasuredHeight(), 1073741824));
                    layout(0, 0, un9Var.f1.getMeasuredWidth(), un9Var.f1.getMeasuredHeight());
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 24:
                if (!((x1b) obj).p1) {
                    super.requestLayout();
                    return;
                }
                return;
            case 29:
                if (!((jnb) obj).Z1) {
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
                ((rta) obj).x0();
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
                xbb xbbVar = ((ndb) obj).Y1;
                if (xbbVar != null && xbbVar.getVisibility() == 0) {
                    xbbVar.invalidate();
                    return;
                }
                return;
            default:
                super.setTranslationY(f);
                return;
        }
    }

    public ff6(nmb nmbVar, Context context) {
        super(context);
        this.a = (byte) 28;
        this.b = nmbVar;
        setWillNotDraw(false);
    }

    public ff6(sp8 sp8Var, Context context) {
        super(context);
        this.a = (byte) 10;
        this.b = sp8Var;
        setWillNotDraw(false);
    }

    public ff6(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }

    private final void a(Configuration configuration) {
    }
}
