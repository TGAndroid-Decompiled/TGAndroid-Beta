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

    public i46(poa poaVar, Context context) {
        super(context);
        this.a = (byte) 25;
        this.b = poaVar;
        setClipChildren(false);
        setClipToPadding(false);
    }

    @Override
    public final WindowInsets dispatchApplyWindowInsets(WindowInsets windowInsets) {
        switch (this.a) {
            case 0:
                Typeface typeface = hl.a;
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
        fc2 fc2Var;
        op5 op5Var;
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
                ol6 ol6Var = (ol6) obj;
                int i4 = xrb.a7;
                int themedColor = ol6Var.getThemedColor(i4);
                int i5 = xrb.d6;
                int themedColor2 = ol6Var.getThemedColor(i5);
                gmc gmcVar = ol6Var.c;
                if (gmcVar != null) {
                    f = gmcVar.p(ol6Var.w ? 1 : 0);
                } else {
                    f = 1.0f;
                }
                int f5 = fn2.f(f, themedColor, themedColor2);
                int i6 = ol6Var.Q;
                if (i6 != 0) {
                    canvas3.drawRect(0.0f, 0.0f, i6, getHeight(), xrb.l0(f5));
                }
                if (ol6Var.R != 0) {
                    canvas.drawRect(getWidth() - ol6Var.R, 0.0f, getWidth(), getHeight(), xrb.l0(f5));
                }
                super.dispatchDraw(canvas);
                ol6Var.c0();
                g15 g15Var = ol6Var.W;
                int themedColor3 = ol6Var.getThemedColor(i4);
                int themedColor4 = ol6Var.getThemedColor(i5);
                gmc gmcVar2 = ol6Var.c;
                if (gmcVar2 != null) {
                    f4 = gmcVar2.p(ol6Var.w ? 1 : 0);
                }
                g15Var.a(fn2.f(f4, themedColor3, themedColor4));
                ll6 ll6Var = ol6Var.L;
                if (ll6Var != null) {
                    ll6Var.invalidate();
                    return;
                }
                return;
            case 18:
                dy9 dy9Var = (dy9) obj;
                if (dy9Var.r > 0.0f && dy9Var.e != null) {
                    dy9Var.f.reset();
                    float width = getWidth() / dy9Var.c.getWidth();
                    dy9Var.f.postScale(width, width);
                    dy9Var.d.setLocalMatrix(dy9Var.f);
                    dy9Var.e.setAlpha((int) (dy9Var.r * 255.0f));
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), dy9Var.e);
                } else {
                    canvas2 = canvas;
                }
                super.dispatchDraw(canvas);
                Drawable drawable = dy9Var.F;
                if (drawable != null) {
                    drawable.setAlpha((int) (dy9Var.r * 255.0f));
                    canvas2.save();
                    float f6 = dy9Var.I;
                    float f7 = dy9Var.H;
                    float f8 = dy9Var.r;
                    canvas2.translate((f7 * f8) + f6, (0.0f * f8) + dy9Var.J);
                    float S1 = hl.S1(hl.S1(Math.min(dy9Var.K, dy9Var.L), Math.max(dy9Var.K, dy9Var.L), 0.75f), 1.0f, dy9Var.r);
                    canvas2.scale(S1, S1, ((dy9Var.F.getBounds().width() / 2.0f) * dy9Var.K) + (-dy9Var.I) + dy9Var.F.getBounds().left, ((dy9Var.F.getBounds().height() / 2.0f) * dy9Var.L) + (-dy9Var.J) + dy9Var.F.getBounds().top);
                    jl0 jl0Var = dy9Var.G;
                    if (jl0Var != null) {
                        jl0Var.setAlpha((int) (dy9Var.r * 255.0f));
                        dy9Var.G.draw(canvas2);
                    }
                    dy9Var.F.draw(canvas2);
                    canvas2.restore();
                    return;
                }
                return;
            case 20:
                c2a c2aVar = (c2a) obj;
                if (c2aVar.s > 0.0f && c2aVar.n != null) {
                    c2aVar.r.reset();
                    float width2 = getWidth() / c2aVar.f.getWidth();
                    c2aVar.r.postScale(width2, width2);
                    c2aVar.h.setLocalMatrix(c2aVar.r);
                    c2aVar.n.setAlpha((int) (c2aVar.s * 255.0f));
                    canvas3.drawRect(0.0f, 0.0f, getWidth(), getHeight(), c2aVar.n);
                }
                if (c2aVar.X && (fc2Var = c2aVar.P) != null) {
                    fc2Var.setVisibility(4);
                    c2aVar.X = false;
                }
                super.dispatchDraw(canvas);
                return;
            case 21:
                u3a u3aVar = (u3a) obj;
                ImageReceiver imageReceiver2 = u3aVar.b;
                Rect rect = u3aVar.e;
                f5a f5aVar = u3aVar.Q;
                o4a o4aVar = u3aVar.a;
                if (u3aVar.n != null && u3aVar.r != null) {
                    canvas3.save();
                    canvas3.scale(12.0f, 12.0f);
                    u3aVar.r.setAlpha((int) (u3aVar.J * 255.0f));
                    canvas3.drawBitmap(u3aVar.n, 0.0f, 0.0f, u3aVar.r);
                    canvas3.restore();
                }
                super.dispatchDraw(canvas);
                if (o4aVar != null) {
                    Drawable drawable2 = o4aVar.F;
                    if (drawable2 != null) {
                        if (u3aVar.y) {
                            f3 = 2.0f;
                            f2 = 255.0f;
                            drawable2.setColorFilter(new PorterDuffColorFilter(fn2.f(u3aVar.J, f5aVar.o1, f5aVar.g1), PorterDuff.Mode.MULTIPLY));
                        } else {
                            f2 = 255.0f;
                            f3 = 2.0f;
                            drawable2.setColorFilter(f5aVar.l1);
                        }
                        drawable2.setAlpha((int) ((1.0f - u3aVar.J) * f2));
                        RectF rectF = hl.P;
                        rectF.set(rect);
                        float f9 = o4aVar.O;
                        if (f9 == 0.0f && o4aVar.T <= 0.0f) {
                            max = 1.0f;
                        } else {
                            max = (((1.0f - Math.max(o4aVar.T * 0.8f, f9)) * 0.2f) + 0.8f) * 1.0f;
                        }
                        Rect rect2 = hl.Q;
                        rect2.set((int) (rectF.centerX() - ((rectF.width() / f3) * max)), (int) (rectF.centerY() - ((rectF.height() / f3) * max)), (int) (((rectF.width() / f3) * max) + rectF.centerX()), (int) (((rectF.height() / f3) * max) + rectF.centerY()));
                        float f10 = 1.0f - ((1.0f - u3aVar.J) * (1.0f - o4aVar.P));
                        canvas3.save();
                        if (f10 < 1.0f) {
                            canvas3.translate(rect2.left, rect2.top);
                            canvas3.scale(1.0f, f10, 0.0f, 0.0f);
                            canvas3.skew((1.0f - f10) * (1.0f - ((o4aVar.Q * f3) / 8.0f)), 0.0f);
                            canvas3.translate(-rect2.left, -rect2.top);
                        }
                        canvas3.clipRect(0.0f, 0.0f, getWidth(), (u3aVar.J * hl.M(45.0f)) + u3aVar.G);
                        drawable2.setBounds(rect2);
                        drawable2.draw(canvas3);
                        canvas3.restore();
                        int i7 = o4aVar.Q;
                        if (i7 == 0) {
                            rect2.offset(hl.M(f10 * 8.0f), 0);
                        } else if (i7 == 1) {
                            rect2.offset(hl.M(f10 * 4.0f), 0);
                        } else if (i7 == 6) {
                            rect2.offset(-hl.M(f10 * (-4.0f)), 0);
                        } else if (i7 == 7) {
                            rect2.offset(hl.M(f10 * (-8.0f)), 0);
                        }
                        op5Var = null;
                        canvas3.saveLayerAlpha(rect2.left, rect2.top, rect2.right, rect2.bottom, (int) ((1.0f - u3aVar.J) * f2), 31);
                        canvas3 = canvas3;
                        canvas3.clipRect(rect2);
                        canvas3.translate((int) (f5aVar.b0.getX() + f5aVar.p0.getX() + u3aVar.E), f5aVar.b0.getY() + ((int) f5aVar.p0.getY()) + u3aVar.F);
                        f5aVar.p0.draw(canvas3);
                        canvas3.restore();
                    } else {
                        op5Var = null;
                        if (o4aVar.s && (imageReceiver = o4aVar.h) != null) {
                            imageReceiver.setAlpha(1.0f - u3aVar.J);
                            o4aVar.h.j0(rect);
                            o4aVar.h.h(canvas3, null);
                        }
                    }
                } else {
                    op5Var = null;
                }
                if (imageReceiver2 != null) {
                    imageReceiver2.setAlpha(u3aVar.J);
                    imageReceiver2.j0(rect);
                    imageReceiver2.h(canvas3, op5Var);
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
                    for (fb4 fb4Var : ((ep7) this.b).Y) {
                        fb4Var.a.e();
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
                for (fb4 fb4Var : ((ep7) obj).Y) {
                    fb4Var.a.e();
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
                    ((dy9) obj).onBackPressed();
                    return true;
                }
                return super.dispatchKeyEventPreIme(keyEvent);
            case 19:
            default:
                return super.dispatchKeyEventPreIme(keyEvent);
            case 20:
                if (keyEvent != null && keyEvent.getKeyCode() == 4 && keyEvent.getAction() == 1) {
                    ((c2a) obj).dismiss();
                    return true;
                }
                return super.dispatchKeyEventPreIme(keyEvent);
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        tla[] tlaVarArr;
        tla tlaVar;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 4:
                lo6 lo6Var = (lo6) obj;
                ko6 ko6Var = lo6Var.S;
                if (ko6Var != null && (tlaVar = (tlaVarArr = ko6Var.n0)[0]) != null && tlaVar.h.getFastScroll() != null && tlaVarArr[0].h.getFastScroll().n) {
                    return lo6Var.S.I(motionEvent);
                }
                ko6 ko6Var2 = lo6Var.S;
                if (ko6Var2 != null && ko6Var2.A(motionEvent)) {
                    return true;
                }
                return super.dispatchTouchEvent(motionEvent);
            case 5:
                ep7 ep7Var = (ep7) obj;
                for (fb4 fb4Var : ep7Var.Y) {
                    fb4Var.a.e();
                }
                ep7Var.a0.d(motionEvent.getDownTime());
                return super.dispatchTouchEvent(motionEvent);
            case 25:
                poa poaVar = (poa) obj;
                if (motionEvent.getActionMasked() == 0 && (poaVar.e0 || motionEvent.getY() >= poaVar.b0)) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            case 27:
                if (((h3b) obj).u0) {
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
            case 3:
                super.onAttachedToWindow();
                hl.e3(((lm6) obj).r0, 500L);
                return;
            case 21:
                super.onAttachedToWindow();
                ImageReceiver imageReceiver = ((u3a) obj).b;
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
                hl.r(((lm6) obj).r0);
                return;
            case 21:
                super.onDetachedFromWindow();
                ImageReceiver imageReceiver = ((u3a) obj).b;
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
        mq6 mq6Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 10:
                cd8 cd8Var = (cd8) obj;
                Rect rect = cd8Var.G0;
                Rect rect2 = cd8Var.F0;
                Paint paint = cd8Var.H0;
                jqa jqaVar = cd8Var.x0;
                Bitmap bitmap = cd8Var.C0;
                if (cd8Var.B0 != null) {
                    canvas.save();
                    float d = cd8Var.w0.d(cd8Var.v0);
                    canvas.scale(1.0f - (d * 2.0f), 1.0f, jqaVar.a / 2.0f, 0.0f);
                    canvas.skew(0.0f, se4.z(1.0f, d, d * 4.0f, 0.25f));
                    float d2 = cd8Var.A0.d(cd8Var.z0);
                    if (!cd8Var.z0) {
                        canvas.save();
                        paint.setAlpha((int) ((1.0f - d2) * 255.0f));
                        if (bitmap != null) {
                            canvas.translate(i46Var.getWidth() / 2.0f, i46Var.getHeight() / 2.0f);
                            canvas.rotate(cd8Var.y0);
                            float max = Math.max(jqaVar.a / bitmap.getWidth(), jqaVar.b / bitmap.getHeight());
                            canvas.scale(max, max);
                            if (cd8Var.J0 != null) {
                                canvas.rotate(-cd8Var.getOrientation());
                                int contentWidth = cd8Var.getContentWidth();
                                int contentHeight = cd8Var.getContentHeight();
                                if (((cd8Var.getOrientation() + cd8Var.J0.k) / 90) % 2 == 1) {
                                    contentWidth = cd8Var.getContentHeight();
                                    contentHeight = cd8Var.getContentWidth();
                                }
                                mq6 mq6Var2 = cd8Var.J0;
                                float f = mq6Var2.e;
                                float f2 = mq6Var2.f;
                                float f3 = contentWidth;
                                float f4 = contentHeight;
                                canvas.clipRect(((-contentWidth) * f) / 2.0f, ((-contentHeight) * f2) / 2.0f, (f * f3) / 2.0f, (f2 * f4) / 2.0f);
                                float f5 = cd8Var.J0.c;
                                canvas.scale(f5, f5);
                                mq6 mq6Var3 = cd8Var.J0;
                                canvas.translate(mq6Var3.a * f3, mq6Var3.b * f4);
                                canvas.rotate(cd8Var.J0.d + mq6Var.k);
                                if (cd8Var.J0.l) {
                                    canvas.scale(-1.0f, 1.0f);
                                }
                                canvas.rotate(cd8Var.getOrientation());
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
                wna wnaVar = (wna) obj;
                Drawable drawable = wnaVar.n1;
                drawable.setBounds(0, wnaVar.p1 - wnaVar.t0, getMeasuredWidth(), getMeasuredHeight());
                drawable.draw(canvas);
                return;
            case 28:
                r7b r7bVar = (r7b) obj;
                ImageReceiver imageReceiver = r7bVar.z0;
                jqa jqaVar2 = r7bVar.x0;
                if (r7bVar.y0 != null) {
                    canvas.save();
                    float d3 = r7bVar.w0.d(r7bVar.v0);
                    canvas.scale(1.0f - (d3 * 2.0f), 1.0f, jqaVar2.a / 2.0f, 0.0f);
                    canvas.skew(0.0f, se4.z(1.0f, d3, 4.0f * d3, 0.25f));
                    imageReceiver.i0(0.0f, 0.0f, (int) jqaVar2.a, (int) jqaVar2.b);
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
                accessibilityNodeInfo.setText(xd6.G(((bb8) obj).b.size(), "AccDescrSendPhotos", new Object[0]));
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
                accessibilityNodeInfo.setText(xd6.G(((qc8) obj).b.size(), "AccDescrSendPhotos", new Object[0]));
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
                wna wnaVar = (wna) obj;
                if (motionEvent.getAction() == 0 && wnaVar.p1 != 0 && motionEvent.getY() < wnaVar.p1) {
                    wnaVar.dismiss();
                    return true;
                }
                return super.onInterceptTouchEvent(motionEvent);
            default:
                return super.onInterceptTouchEvent(motionEvent);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        xqa[] xqaVarArr;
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
                ak6 ak6Var = (ak6) obj;
                for (xqa xqaVar : ak6Var.b) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) xqaVar.getLayoutParams();
                    int M2 = hl.M(16.0f) + getHeight();
                    if (!xqaVar.a() && ak6Var.c.getVisibility() == 0) {
                        M2 += hl.M(230.0f);
                    }
                    xqaVar.layout(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, getWidth() - marginLayoutParams.rightMargin, M2);
                }
                return;
            case 2:
                super.onLayout(z, i, i2, i3, i4);
                ol6 ol6Var = (ol6) obj;
                ol6Var.k0();
                ol6Var.i0();
                ol6Var.e0();
                return;
            case 18:
                super.onLayout(z, i, i2, i3, i4);
                dy9 dy9Var = (dy9) obj;
                i46 i46Var = dy9Var.s;
                rqa rqaVar = dy9Var.w;
                Drawable drawable = dy9Var.F;
                if (drawable != null) {
                    Rect bounds = drawable.getBounds();
                    if (dy9Var.y != null) {
                        float f2 = dy9Var.I;
                        float f3 = bounds.left + f2;
                        float f4 = bounds.right + f2;
                        float f5 = dy9Var.J;
                        float f6 = bounds.top + f5;
                        float f7 = bounds.bottom + f5;
                        if (!dy9Var.M) {
                            int i7 = ((f4 - frameLayout.getMeasuredWidth()) > hl.M(8.0f) ? 1 : ((f4 - frameLayout.getMeasuredWidth()) == hl.M(8.0f) ? 0 : -1));
                            ViewGroup viewGroup = dy9Var.E;
                            if (i7 < 0) {
                                viewGroup.setPivotX(hl.M(6.0f));
                                dy9Var.y.setX(Math.min(rqaVar.getWidth() - dy9Var.y.getWidth(), f3 - hl.M(10.0f)) - rqaVar.getX());
                                z2 = false;
                                f = 16.0f;
                            } else {
                                viewGroup.setPivotX(viewGroup.getMeasuredWidth() - hl.M(6.0f));
                                f = 16.0f;
                                dy9Var.y.setX(Math.max(hl.M(8.0f), (hl.M(4.0f) + f4) - dy9Var.y.getMeasuredWidth()) - rqaVar.getX());
                                z2 = true;
                            }
                            float x = dy9Var.y.getX();
                            if (z2) {
                                M = ((x + dy9Var.y.getWidth()) - hl.M(6.0f)) - f4;
                            } else {
                                M = (x + hl.M(10.0f)) - f3;
                            }
                            dy9Var.H = M;
                        } else {
                            f = 16.0f;
                            z2 = false;
                        }
                        if (dy9Var.G != null) {
                            i5 = hl.M(21.0f);
                        } else {
                            i5 = 0;
                        }
                        float f8 = f7 + i5;
                        int i8 = ((dy9Var.y.getMeasuredHeight() + f8) > (i46Var.getMeasuredHeight() - hl.M(f)) ? 1 : ((dy9Var.y.getMeasuredHeight() + f8) == (i46Var.getMeasuredHeight() - hl.M(f)) ? 0 : -1));
                        ViewGroup viewGroup2 = dy9Var.E;
                        if (i8 > 0) {
                            viewGroup2.setPivotY(viewGroup2.getMeasuredHeight() - hl.M(6.0f));
                            dy9Var.y.setY(((f6 - hl.M(4.0f)) - dy9Var.y.getMeasuredHeight()) - rqaVar.getY());
                            z3 = true;
                        } else {
                            viewGroup2.setPivotY(hl.M(6.0f));
                            dy9Var.y.setY(Math.min((i46Var.getHeight() - dy9Var.y.getMeasuredHeight()) - hl.M(f), f8) - rqaVar.getY());
                        }
                        jw5 jw5Var = dy9Var.x;
                        jw5Var.M = true;
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = jw5Var.I;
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
                ((c2a) obj).d();
                return;
            case 21:
                super.onLayout(z, i, i2, i3, i4);
                u3a u3aVar = (u3a) obj;
                Context context = u3aVar.getContext();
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
                    Bitmap bitmap = u3aVar.n;
                    if (bitmap == null || bitmap.getWidth() != decorView.getMeasuredWidth() || u3aVar.n.getHeight() != decorView.getMeasuredHeight()) {
                        u3aVar.f();
                        return;
                    }
                    return;
                }
                return;
            case 24:
                super.onLayout(z, i, i2, i3, i4);
                ((wna) obj).F0();
                return;
            default:
                super.onLayout(z, i, i2, i3, i4);
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        xqa[] xqaVarArr;
        int s0;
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
                ak6 ak6Var = (ak6) obj;
                for (xqa xqaVar : ak6Var.b) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) xqaVar.getLayoutParams();
                    int M = hl.M(16.0f) + (measuredHeight2 - marginLayoutParams.topMargin);
                    if (!xqaVar.a() && ak6Var.c.getVisibility() == 0) {
                        M += hl.M(230.0f);
                    }
                    xqaVar.measure(View.MeasureSpec.makeMeasureSpec((measuredWidth - marginLayoutParams.rightMargin) - marginLayoutParams.leftMargin, 1073741824), View.MeasureSpec.makeMeasureSpec(M, 1073741824));
                }
                return;
            case 5:
                ep7 ep7Var = (ep7) obj;
                int s02 = ep7Var.s0();
                int i4 = 0;
                while (true) {
                    bp7[] bp7VarArr = ep7Var.b;
                    if (i4 < bp7VarArr.length) {
                        bp7 bp7Var = bp7VarArr[i4];
                        if (i4 == 2) {
                            s0 = ep7Var.u0();
                        } else {
                            s0 = ep7Var.s0() - hl.M(9.0f);
                        }
                        int M2 = hl.M(48.0f) + s0;
                        ap7 ap7Var = bp7Var.f;
                        if (ap7Var != null && ap7Var.getPaddingTop() != M2) {
                            ap7 ap7Var2 = bp7Var.f;
                            ap7Var2.setPadding(0, M2, 0, ap7Var2.getPaddingBottom());
                        }
                        ya4 ya4Var = bp7Var.h;
                        if (ya4Var != null) {
                            ya4Var.setIndicatorTop(M2);
                        }
                        i4++;
                    } else {
                        ep7Var.e1();
                        vo7 vo7Var = ep7Var.K;
                        if (vo7Var != null && vo7Var.getLayoutParams().height != hl.M(8.0f) + s02) {
                            ep7Var.K.getLayoutParams().height = hl.M(8.0f) + s02;
                            ep7Var.K.requestLayout();
                        }
                        super.onMeasure(i, i2);
                        return;
                    }
                }
                break;
            case 6:
                n78 n78Var = (n78) obj;
                FrameLayout frameLayout = n78Var.M;
                if (frameLayout != null) {
                    ((ViewGroup.MarginLayoutParams) frameLayout.getLayoutParams()).height = a.getCurrentActionBarHeight();
                    ((ViewGroup.MarginLayoutParams) n78Var.M.getLayoutParams()).topMargin = hl.m;
                }
                super.onMeasure(i, i2);
                return;
            case 13:
                io8 io8Var = (io8) obj;
                if (io8Var.K0) {
                    io8Var.t1 = View.MeasureSpec.getSize(i);
                } else {
                    io8Var.t1 = (int) (Math.min(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2)) * 0.8f);
                }
                super.onMeasure(i, i2);
                return;
            case 14:
                super.onMeasure(i, i2);
                wo8 wo8Var = (wo8) ((ox0) obj).d;
                t94 t94Var = wo8Var.m2;
                if (t94Var != null) {
                    top = t94Var.getTop();
                    measuredHeight = wo8Var.m2.getMeasuredHeight();
                } else {
                    View view = wo8Var.w2;
                    if (view != null) {
                        top = view.getTop();
                        measuredHeight = wo8Var.w2.getMeasuredHeight();
                    } else {
                        f = 0.0f;
                        wo8Var.l2.setTranslationY(f - (vbVar.getMeasuredHeight() / 2.0f));
                        return;
                    }
                }
                f = (measuredHeight / 2.0f) + top;
                wo8Var.l2.setTranslationY(f - (vbVar.getMeasuredHeight() / 2.0f));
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
                    if (hl.y) {
                        int i5 = hl.q.y;
                        if (size2 > i5) {
                            size2 = i5;
                        }
                        size2 += hl.m;
                    }
                    size2 -= windowInsets.getSystemWindowInsetBottom();
                    size -= windowInsets.getSystemWindowInsetRight();
                } else {
                    int i6 = hl.q.y;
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
                wna wnaVar = (wna) obj;
                yz9 yz9Var = wnaVar.l1;
                int size3 = View.MeasureSpec.getSize(i2) - hl.m;
                getMeasuredWidth();
                int y = jl9.y(54.0f, rf6.g(), jl9.v(56.0f, hl.M(56.0f), 1));
                int i7 = size3 / 5;
                if (y < i7 * 3) {
                    i3 = hl.M(8.0f);
                } else {
                    i3 = i7 << 1;
                    if (y < size3) {
                        i3 -= size3 - y;
                    }
                }
                if (yz9Var.getPaddingTop() != i3) {
                    wnaVar.q1 = true;
                    yz9Var.setPadding(0, i3, 0, hl.M(8.0f));
                    wnaVar.q1 = false;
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
                dy9 dy9Var = (dy9) this.b;
                uk0.c(dy9Var.h, dy9Var.s);
                ViewGroup viewGroup = dy9Var.E;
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
                ((hoc) obj).U.onTouchEvent(motionEvent);
                return super.onTouchEvent(motionEvent);
            case 24:
                if (((wna) obj).J || !super.onTouchEvent(motionEvent)) {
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
                ra9 ra9Var = (ra9) obj;
                super.requestLayout();
                try {
                    measure(View.MeasureSpec.makeMeasureSpec(ra9Var.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(ra9Var.getMeasuredHeight(), 1073741824));
                    layout(0, 0, ra9Var.c1.getMeasuredWidth(), ra9Var.c1.getMeasuredHeight());
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 24:
                if (!((wna) obj).q1) {
                    super.requestLayout();
                    return;
                }
                return;
            case 29:
                if (!((p8b) obj).a2) {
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
                ((mfa) obj).o0();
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
                dxa dxaVar = ((sya) obj).Z1;
                if (dxaVar != null && dxaVar.getVisibility() == 0) {
                    dxaVar.invalidate();
                    return;
                }
                return;
            default:
                super.setTranslationY(f);
                return;
        }
    }

    public i46(r7b r7bVar, Context context) {
        super(context);
        this.a = (byte) 28;
        this.b = r7bVar;
        setWillNotDraw(false);
    }

    public i46(cd8 cd8Var, Context context) {
        super(context);
        this.a = (byte) 10;
        this.b = cd8Var;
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
