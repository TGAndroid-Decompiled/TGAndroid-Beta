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
public final class s86 extends FrameLayout {
    public final byte a;
    public final Object b;

    public s86(hua huaVar, Context context) {
        super(context);
        this.a = (byte) 25;
        this.b = huaVar;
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
        ut5 ut5Var;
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
                yp6 yp6Var = (yp6) obj;
                int i4 = cyb.U6;
                int themedColor = yp6Var.getThemedColor(i4);
                int i5 = cyb.X5;
                int themedColor2 = yp6Var.getThemedColor(i5);
                psc pscVar = yp6Var.c;
                if (pscVar != null) {
                    f = pscVar.o(yp6Var.w ? 1 : 0);
                } else {
                    f = 1.0f;
                }
                int f5 = hp2.f(f, themedColor, themedColor2);
                int i6 = yp6Var.Q;
                if (i6 != 0) {
                    canvas3.drawRect(0.0f, 0.0f, i6, getHeight(), cyb.j0(f5));
                }
                if (yp6Var.R != 0) {
                    canvas.drawRect(getWidth() - yp6Var.R, 0.0f, getWidth(), getHeight(), cyb.j0(f5));
                }
                super.dispatchDraw(canvas);
                yp6Var.e0();
                i55 i55Var = yp6Var.W;
                int themedColor3 = yp6Var.getThemedColor(i4);
                int themedColor4 = yp6Var.getThemedColor(i5);
                psc pscVar2 = yp6Var.c;
                if (pscVar2 != null) {
                    f4 = pscVar2.o(yp6Var.w ? 1 : 0);
                }
                i55Var.a(hp2.f(f4, themedColor3, themedColor4));
                vp6 vp6Var = yp6Var.L;
                if (vp6Var != null) {
                    vp6Var.invalidate();
                    return;
                }
                return;
            case 18:
                j3a j3aVar = (j3a) obj;
                if (j3aVar.r > 0.0f && j3aVar.e != null) {
                    j3aVar.f.reset();
                    float width = getWidth() / j3aVar.c.getWidth();
                    j3aVar.f.postScale(width, width);
                    j3aVar.d.setLocalMatrix(j3aVar.f);
                    j3aVar.e.setAlpha((int) (j3aVar.r * 255.0f));
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), j3aVar.e);
                } else {
                    canvas2 = canvas;
                }
                super.dispatchDraw(canvas);
                Drawable drawable = j3aVar.F;
                if (drawable != null) {
                    drawable.setAlpha((int) (j3aVar.r * 255.0f));
                    canvas2.save();
                    float f6 = j3aVar.I;
                    float f7 = j3aVar.H;
                    float f8 = j3aVar.r;
                    canvas2.translate((f7 * f8) + f6, (0.0f * f8) + j3aVar.J);
                    float U1 = bm.U1(bm.U1(Math.min(j3aVar.K, j3aVar.L), Math.max(j3aVar.K, j3aVar.L), 0.75f), 1.0f, j3aVar.r);
                    canvas2.scale(U1, U1, ((j3aVar.F.getBounds().width() / 2.0f) * j3aVar.K) + (-j3aVar.I) + j3aVar.F.getBounds().left, ((j3aVar.F.getBounds().height() / 2.0f) * j3aVar.L) + (-j3aVar.J) + j3aVar.F.getBounds().top);
                    rm0 rm0Var = j3aVar.G;
                    if (rm0Var != null) {
                        rm0Var.setAlpha((int) (j3aVar.r * 255.0f));
                        j3aVar.G.draw(canvas2);
                    }
                    j3aVar.F.draw(canvas2);
                    canvas2.restore();
                    return;
                }
                return;
            case 20:
                g7a g7aVar = (g7a) obj;
                if (g7aVar.s > 0.0f && g7aVar.n != null) {
                    g7aVar.r.reset();
                    float width2 = getWidth() / g7aVar.f.getWidth();
                    g7aVar.r.postScale(width2, width2);
                    g7aVar.h.setLocalMatrix(g7aVar.r);
                    g7aVar.n.setAlpha((int) (g7aVar.s * 255.0f));
                    canvas3.drawRect(0.0f, 0.0f, getWidth(), getHeight(), g7aVar.n);
                }
                if (g7aVar.X && (yd2Var = g7aVar.P) != null) {
                    yd2Var.setVisibility(4);
                    g7aVar.X = false;
                }
                super.dispatchDraw(canvas);
                return;
            case 21:
                a9a a9aVar = (a9a) obj;
                ImageReceiver imageReceiver2 = a9aVar.b;
                Rect rect = a9aVar.e;
                maa maaVar = a9aVar.Q;
                u9a u9aVar = a9aVar.a;
                if (a9aVar.n != null && a9aVar.r != null) {
                    canvas3.save();
                    canvas3.scale(12.0f, 12.0f);
                    a9aVar.r.setAlpha((int) (a9aVar.J * 255.0f));
                    canvas3.drawBitmap(a9aVar.n, 0.0f, 0.0f, a9aVar.r);
                    canvas3.restore();
                }
                super.dispatchDraw(canvas);
                if (u9aVar != null) {
                    Drawable drawable2 = u9aVar.F;
                    if (drawable2 != null) {
                        if (a9aVar.y) {
                            f3 = 2.0f;
                            f2 = 255.0f;
                            drawable2.setColorFilter(new PorterDuffColorFilter(hp2.f(a9aVar.J, maaVar.o1, maaVar.g1), PorterDuff.Mode.MULTIPLY));
                        } else {
                            f2 = 255.0f;
                            f3 = 2.0f;
                            drawable2.setColorFilter(maaVar.l1);
                        }
                        drawable2.setAlpha((int) ((1.0f - a9aVar.J) * f2));
                        RectF rectF = bm.P;
                        rectF.set(rect);
                        float f9 = u9aVar.O;
                        if (f9 == 0.0f && u9aVar.T <= 0.0f) {
                            max = 1.0f;
                        } else {
                            max = (((1.0f - Math.max(u9aVar.T * 0.8f, f9)) * 0.2f) + 0.8f) * 1.0f;
                        }
                        Rect rect2 = bm.Q;
                        rect2.set((int) (rectF.centerX() - ((rectF.width() / f3) * max)), (int) (rectF.centerY() - ((rectF.height() / f3) * max)), (int) (((rectF.width() / f3) * max) + rectF.centerX()), (int) (((rectF.height() / f3) * max) + rectF.centerY()));
                        float f10 = 1.0f - ((1.0f - a9aVar.J) * (1.0f - u9aVar.P));
                        canvas3.save();
                        if (f10 < 1.0f) {
                            canvas3.translate(rect2.left, rect2.top);
                            canvas3.scale(1.0f, f10, 0.0f, 0.0f);
                            canvas3.skew((1.0f - f10) * (1.0f - ((u9aVar.Q * f3) / 8.0f)), 0.0f);
                            canvas3.translate(-rect2.left, -rect2.top);
                        }
                        canvas3.clipRect(0.0f, 0.0f, getWidth(), (a9aVar.J * bm.M(45.0f)) + a9aVar.G);
                        drawable2.setBounds(rect2);
                        drawable2.draw(canvas3);
                        canvas3.restore();
                        int i7 = u9aVar.Q;
                        if (i7 == 0) {
                            rect2.offset(bm.M(f10 * 8.0f), 0);
                        } else if (i7 == 1) {
                            rect2.offset(bm.M(f10 * 4.0f), 0);
                        } else if (i7 == 6) {
                            rect2.offset(-bm.M(f10 * (-4.0f)), 0);
                        } else if (i7 == 7) {
                            rect2.offset(bm.M(f10 * (-8.0f)), 0);
                        }
                        ut5Var = null;
                        canvas3.saveLayerAlpha(rect2.left, rect2.top, rect2.right, rect2.bottom, (int) ((1.0f - a9aVar.J) * f2), 31);
                        canvas3 = canvas3;
                        canvas3.clipRect(rect2);
                        canvas3.translate((int) (maaVar.b0.getX() + maaVar.p0.getX() + a9aVar.E), maaVar.b0.getY() + ((int) maaVar.p0.getY()) + a9aVar.F);
                        maaVar.p0.draw(canvas3);
                        canvas3.restore();
                    } else {
                        ut5Var = null;
                        if (u9aVar.s && (imageReceiver = u9aVar.h) != null) {
                            imageReceiver.setAlpha(1.0f - a9aVar.J);
                            u9aVar.h.j0(rect);
                            u9aVar.h.h(canvas3, null);
                        }
                    }
                } else {
                    ut5Var = null;
                }
                if (imageReceiver2 != null) {
                    imageReceiver2.setAlpha(a9aVar.J);
                    imageReceiver2.j0(rect);
                    imageReceiver2.h(canvas3, ut5Var);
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
                    for (ce4 ce4Var : ((mt7) this.b).Z) {
                        ce4Var.a.e();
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
                for (ce4 ce4Var : ((mt7) obj).Z) {
                    ce4Var.a.e();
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
                    ((j3a) obj).onBackPressed();
                    return true;
                }
                return super.dispatchKeyEventPreIme(keyEvent);
            case 19:
            default:
                return super.dispatchKeyEventPreIme(keyEvent);
            case 20:
                if (keyEvent != null && keyEvent.getKeyCode() == 4 && keyEvent.getAction() == 1) {
                    ((g7a) obj).dismiss();
                    return true;
                }
                return super.dispatchKeyEventPreIme(keyEvent);
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        kra[] kraVarArr;
        kra kraVar;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 4:
                ws6 ws6Var = (ws6) obj;
                vs6 vs6Var = ws6Var.S;
                if (vs6Var != null && (kraVar = (kraVarArr = vs6Var.n0)[0]) != null && kraVar.h.getFastScroll() != null && kraVarArr[0].h.getFastScroll().n) {
                    return ws6Var.S.K(motionEvent);
                }
                vs6 vs6Var2 = ws6Var.S;
                if (vs6Var2 != null && vs6Var2.B(motionEvent)) {
                    return true;
                }
                return super.dispatchTouchEvent(motionEvent);
            case 5:
                mt7 mt7Var = (mt7) obj;
                for (ce4 ce4Var : mt7Var.Z) {
                    ce4Var.a.e();
                }
                mt7Var.b0.d(motionEvent.getDownTime());
                return super.dispatchTouchEvent(motionEvent);
            case 25:
                hua huaVar = (hua) obj;
                if (motionEvent.getActionMasked() == 0 && (huaVar.e0 || motionEvent.getY() >= huaVar.b0)) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            case 27:
                if (((j9b) obj).u0) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override
    public final boolean drawChild(android.graphics.Canvas r10, android.view.View r11, long r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s86.drawChild(android.graphics.Canvas, android.view.View, long):boolean");
    }

    @Override
    public final void onAttachedToWindow() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 3:
                super.onAttachedToWindow();
                bm.g3(((vq6) obj).r0, 500L);
                return;
            case 21:
                super.onAttachedToWindow();
                ImageReceiver imageReceiver = ((a9a) obj).b;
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
                bm.r(((vq6) obj).r0);
                return;
            case 21:
                super.onDetachedFromWindow();
                ImageReceiver imageReceiver = ((a9a) obj).b;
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
        s86 s86Var;
        ku6 ku6Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 10:
                li8 li8Var = (li8) obj;
                Rect rect = li8Var.G0;
                Rect rect2 = li8Var.F0;
                Paint paint = li8Var.H0;
                hwa hwaVar = li8Var.x0;
                Bitmap bitmap = li8Var.C0;
                if (li8Var.B0 != null) {
                    canvas.save();
                    float d = li8Var.w0.d(li8Var.v0);
                    canvas.scale(1.0f - (d * 2.0f), 1.0f, hwaVar.a / 2.0f, 0.0f);
                    canvas.skew(0.0f, io4.y(1.0f, d, d * 4.0f, 0.25f));
                    float d2 = li8Var.A0.d(li8Var.z0);
                    if (!li8Var.z0) {
                        canvas.save();
                        paint.setAlpha((int) ((1.0f - d2) * 255.0f));
                        if (bitmap != null) {
                            canvas.translate(s86Var.getWidth() / 2.0f, s86Var.getHeight() / 2.0f);
                            canvas.rotate(li8Var.y0);
                            float max = Math.max(hwaVar.a / bitmap.getWidth(), hwaVar.b / bitmap.getHeight());
                            canvas.scale(max, max);
                            if (li8Var.J0 != null) {
                                canvas.rotate(-li8Var.getOrientation());
                                int contentWidth = li8Var.getContentWidth();
                                int contentHeight = li8Var.getContentHeight();
                                if (((li8Var.getOrientation() + li8Var.J0.k) / 90) % 2 == 1) {
                                    contentWidth = li8Var.getContentHeight();
                                    contentHeight = li8Var.getContentWidth();
                                }
                                ku6 ku6Var2 = li8Var.J0;
                                float f = ku6Var2.e;
                                float f2 = ku6Var2.f;
                                float f3 = contentWidth;
                                float f4 = contentHeight;
                                canvas.clipRect(((-contentWidth) * f) / 2.0f, ((-contentHeight) * f2) / 2.0f, (f * f3) / 2.0f, (f2 * f4) / 2.0f);
                                float f5 = li8Var.J0.c;
                                canvas.scale(f5, f5);
                                ku6 ku6Var3 = li8Var.J0;
                                canvas.translate(ku6Var3.a * f3, ku6Var3.b * f4);
                                canvas.rotate(li8Var.J0.d + ku6Var.k);
                                if (li8Var.J0.l) {
                                    canvas.scale(-1.0f, 1.0f);
                                }
                                canvas.rotate(li8Var.getOrientation());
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
                nta ntaVar = (nta) obj;
                Drawable drawable = ntaVar.j1;
                drawable.setBounds(0, ntaVar.l1 - ntaVar.r0, getMeasuredWidth(), getMeasuredHeight());
                drawable.draw(canvas);
                return;
            case 28:
                tdb tdbVar = (tdb) obj;
                ImageReceiver imageReceiver = tdbVar.z0;
                hwa hwaVar2 = tdbVar.x0;
                if (tdbVar.y0 != null) {
                    canvas.save();
                    float d3 = tdbVar.w0.d(tdbVar.v0);
                    canvas.scale(1.0f - (d3 * 2.0f), 1.0f, hwaVar2.a / 2.0f, 0.0f);
                    canvas.skew(0.0f, io4.y(1.0f, d3, 4.0f * d3, 0.25f));
                    imageReceiver.i0(0.0f, 0.0f, (int) hwaVar2.a, (int) hwaVar2.b);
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
                accessibilityNodeInfo.setText(hi6.G(((mg8) obj).b.size(), "AccDescrSendPhotos", new Object[0]));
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
                accessibilityNodeInfo.setText(hi6.G(((zh8) obj).b.size(), "AccDescrSendPhotos", new Object[0]));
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
                nta ntaVar = (nta) obj;
                if (motionEvent.getAction() == 0 && ntaVar.l1 != 0 && motionEvent.getY() < ntaVar.l1) {
                    ntaVar.dismiss();
                    return true;
                }
                return super.onInterceptTouchEvent(motionEvent);
            default:
                return super.onInterceptTouchEvent(motionEvent);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        swa[] swaVarArr;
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
                ko6 ko6Var = (ko6) obj;
                for (swa swaVar : ko6Var.b) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) swaVar.getLayoutParams();
                    int M2 = bm.M(16.0f) + getHeight();
                    if (!swaVar.a() && ko6Var.c.getVisibility() == 0) {
                        M2 += bm.M(230.0f);
                    }
                    swaVar.layout(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, getWidth() - marginLayoutParams.rightMargin, M2);
                }
                return;
            case 2:
                super.onLayout(z, i, i2, i3, i4);
                yp6 yp6Var = (yp6) obj;
                yp6Var.m0();
                yp6Var.k0();
                yp6Var.g0();
                return;
            case 18:
                super.onLayout(z, i, i2, i3, i4);
                j3a j3aVar = (j3a) obj;
                s86 s86Var = j3aVar.s;
                mwa mwaVar = j3aVar.w;
                Drawable drawable = j3aVar.F;
                if (drawable != null) {
                    Rect bounds = drawable.getBounds();
                    if (j3aVar.y != null) {
                        float f2 = j3aVar.I;
                        float f3 = bounds.left + f2;
                        float f4 = bounds.right + f2;
                        float f5 = j3aVar.J;
                        float f6 = bounds.top + f5;
                        float f7 = bounds.bottom + f5;
                        if (!j3aVar.M) {
                            int i7 = ((f4 - frameLayout.getMeasuredWidth()) > bm.M(8.0f) ? 1 : ((f4 - frameLayout.getMeasuredWidth()) == bm.M(8.0f) ? 0 : -1));
                            ViewGroup viewGroup = j3aVar.E;
                            if (i7 < 0) {
                                viewGroup.setPivotX(bm.M(6.0f));
                                j3aVar.y.setX(Math.min(mwaVar.getWidth() - j3aVar.y.getWidth(), f3 - bm.M(10.0f)) - mwaVar.getX());
                                z2 = false;
                                f = 16.0f;
                            } else {
                                viewGroup.setPivotX(viewGroup.getMeasuredWidth() - bm.M(6.0f));
                                f = 16.0f;
                                j3aVar.y.setX(Math.max(bm.M(8.0f), (bm.M(4.0f) + f4) - j3aVar.y.getMeasuredWidth()) - mwaVar.getX());
                                z2 = true;
                            }
                            float x = j3aVar.y.getX();
                            if (z2) {
                                M = ((x + j3aVar.y.getWidth()) - bm.M(6.0f)) - f4;
                            } else {
                                M = (x + bm.M(10.0f)) - f3;
                            }
                            j3aVar.H = M;
                        } else {
                            f = 16.0f;
                            z2 = false;
                        }
                        if (j3aVar.G != null) {
                            i5 = bm.M(21.0f);
                        } else {
                            i5 = 0;
                        }
                        float f8 = f7 + i5;
                        int i8 = ((j3aVar.y.getMeasuredHeight() + f8) > (s86Var.getMeasuredHeight() - bm.M(f)) ? 1 : ((j3aVar.y.getMeasuredHeight() + f8) == (s86Var.getMeasuredHeight() - bm.M(f)) ? 0 : -1));
                        ViewGroup viewGroup2 = j3aVar.E;
                        if (i8 > 0) {
                            viewGroup2.setPivotY(viewGroup2.getMeasuredHeight() - bm.M(6.0f));
                            j3aVar.y.setY(((f6 - bm.M(4.0f)) - j3aVar.y.getMeasuredHeight()) - mwaVar.getY());
                            z3 = true;
                        } else {
                            viewGroup2.setPivotY(bm.M(6.0f));
                            j3aVar.y.setY(Math.min((s86Var.getHeight() - j3aVar.y.getMeasuredHeight()) - bm.M(f), f8) - mwaVar.getY());
                        }
                        s06 s06Var = j3aVar.x;
                        s06Var.O = true;
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = s06Var.K;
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
                m7a m7aVar = secretMediaViewer.e;
                m7aVar.layout(i6, 0, m7aVar.getMeasuredWidth() + i6, secretMediaViewer.e.getMeasuredHeight());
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
                ((g7a) obj).d();
                return;
            case 21:
                super.onLayout(z, i, i2, i3, i4);
                a9a a9aVar = (a9a) obj;
                Context context = a9aVar.getContext();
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
                    Bitmap bitmap = a9aVar.n;
                    if (bitmap == null || bitmap.getWidth() != decorView.getMeasuredWidth() || a9aVar.n.getHeight() != decorView.getMeasuredHeight()) {
                        a9aVar.f();
                        return;
                    }
                    return;
                }
                return;
            case 24:
                super.onLayout(z, i, i2, i3, i4);
                ((nta) obj).z0();
                return;
            default:
                super.onLayout(z, i, i2, i3, i4);
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        swa[] swaVarArr;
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
                ko6 ko6Var = (ko6) obj;
                for (swa swaVar : ko6Var.b) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) swaVar.getLayoutParams();
                    int M = bm.M(16.0f) + (measuredHeight2 - marginLayoutParams.topMargin);
                    if (!swaVar.a() && ko6Var.c.getVisibility() == 0) {
                        M += bm.M(230.0f);
                    }
                    swaVar.measure(View.MeasureSpec.makeMeasureSpec((measuredWidth - marginLayoutParams.rightMargin) - marginLayoutParams.leftMargin, 1073741824), View.MeasureSpec.makeMeasureSpec(M, 1073741824));
                }
                return;
            case 5:
                mt7 mt7Var = (mt7) obj;
                int N02 = mt7Var.N0();
                int i4 = 0;
                while (true) {
                    it7[] it7VarArr = mt7Var.b;
                    if (i4 < it7VarArr.length) {
                        it7 it7Var = it7VarArr[i4];
                        if (i4 == 2) {
                            N0 = mt7Var.Q0();
                        } else {
                            N0 = mt7Var.N0() - bm.M(9.0f);
                        }
                        int M2 = bm.M(48.0f) + N0;
                        ht7 ht7Var = it7Var.g;
                        if (ht7Var != null && ht7Var.getPaddingTop() != M2) {
                            ht7 ht7Var2 = it7Var.g;
                            ht7Var2.setPadding(0, M2, 0, ht7Var2.getPaddingBottom());
                        }
                        bt7 bt7Var = it7Var.i;
                        if (bt7Var != null) {
                            bt7Var.setIndicatorTop(M2);
                        }
                        i4++;
                    } else {
                        mt7Var.f2();
                        ct7 ct7Var = mt7Var.L;
                        if (ct7Var != null && ct7Var.getLayoutParams().height != bm.M(8.0f) + N02) {
                            mt7Var.L.getLayoutParams().height = bm.M(8.0f) + N02;
                            mt7Var.L.requestLayout();
                        }
                        super.onMeasure(i, i2);
                        return;
                    }
                }
                break;
            case 6:
                xc8 xc8Var = (xc8) obj;
                FrameLayout frameLayout = xc8Var.M;
                if (frameLayout != null) {
                    ((ViewGroup.MarginLayoutParams) frameLayout.getLayoutParams()).height = a.getCurrentActionBarHeight();
                    ((ViewGroup.MarginLayoutParams) xc8Var.M.getLayoutParams()).topMargin = bm.m;
                }
                super.onMeasure(i, i2);
                return;
            case 13:
                rt8 rt8Var = (rt8) obj;
                if (rt8Var.I0) {
                    rt8Var.p1 = View.MeasureSpec.getSize(i);
                } else {
                    rt8Var.p1 = (int) (Math.min(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2)) * 0.8f);
                }
                super.onMeasure(i, i2);
                return;
            case 14:
                super.onMeasure(i, i2);
                eu8 eu8Var = (eu8) ((wy0) obj).d;
                fc4 fc4Var = eu8Var.i2;
                if (fc4Var != null) {
                    top = fc4Var.getTop();
                    measuredHeight = eu8Var.i2.getMeasuredHeight();
                } else {
                    View view = eu8Var.s2;
                    if (view != null) {
                        top = view.getTop();
                        measuredHeight = eu8Var.s2.getMeasuredHeight();
                    } else {
                        f = 0.0f;
                        eu8Var.h2.setTranslationY(f - (ybVar.getMeasuredHeight() / 2.0f));
                        return;
                    }
                }
                f = (measuredHeight / 2.0f) + top;
                eu8Var.h2.setTranslationY(f - (ybVar.getMeasuredHeight() / 2.0f));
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
                nta ntaVar = (nta) obj;
                wc9 wc9Var = ntaVar.h1;
                int size3 = View.MeasureSpec.getSize(i2) - bm.m;
                getMeasuredWidth();
                int x = ps9.x(54.0f, bk6.g(), ps9.v(56.0f, bm.M(56.0f), 1));
                int i7 = size3 / 5;
                if (x < i7 * 3) {
                    i3 = bm.M(8.0f);
                } else {
                    i3 = i7 << 1;
                    if (x < size3) {
                        i3 -= size3 - x;
                    }
                }
                if (wc9Var.getPaddingTop() != i3) {
                    ntaVar.m1 = true;
                    wc9Var.setPadding(0, i3, 0, bm.M(8.0f));
                    ntaVar.m1 = false;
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
                j3a j3aVar = (j3a) this.b;
                em0.d(j3aVar.h, j3aVar.s);
                ViewGroup viewGroup = j3aVar.E;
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
                ((quc) obj).U.onTouchEvent(motionEvent);
                return super.onTouchEvent(motionEvent);
            case 24:
                if (((nta) obj).I || !super.onTouchEvent(motionEvent)) {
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
                dg9 dg9Var = (dg9) obj;
                super.requestLayout();
                try {
                    measure(View.MeasureSpec.makeMeasureSpec(dg9Var.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(dg9Var.getMeasuredHeight(), 1073741824));
                    layout(0, 0, dg9Var.c1.getMeasuredWidth(), dg9Var.c1.getMeasuredHeight());
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 24:
                if (!((nta) obj).m1) {
                    super.requestLayout();
                    return;
                }
                return;
            case 29:
                if (!((peb) obj).W1) {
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
                ((zka) obj).q0();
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
                b3b b3bVar = ((s4b) obj).V1;
                if (b3bVar != null && b3bVar.getVisibility() == 0) {
                    b3bVar.invalidate();
                    return;
                }
                return;
            default:
                super.setTranslationY(f);
                return;
        }
    }

    public s86(tdb tdbVar, Context context) {
        super(context);
        this.a = (byte) 28;
        this.b = tdbVar;
        setWillNotDraw(false);
    }

    public s86(li8 li8Var, Context context) {
        super(context);
        this.a = (byte) 10;
        this.b = li8Var;
        setWillNotDraw(false);
    }

    public s86(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }

    private final void a(Configuration configuration) {
    }
}
