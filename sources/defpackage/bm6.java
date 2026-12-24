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
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PopupNotificationActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.SecretMediaViewer;
public final class bm6 extends FrameLayout {
    public final byte a;
    public final Object b;

    public bm6(bwa bwaVar, Context context) {
        super(context);
        this.a = (byte) 24;
        this.b = bwaVar;
        setClipChildren(false);
        setClipToPadding(false);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        Canvas canvas2;
        yd2 yd2Var;
        ImageReceiver imageReceiver;
        float f2;
        float max;
        byte b = this.a;
        float f3 = 1.0f;
        Object obj = this.b;
        switch (b) {
            case 1:
                qq6 qq6Var = (qq6) obj;
                int i = p0c.U6;
                int themedColor = qq6Var.getThemedColor(i);
                int i2 = p0c.X5;
                int themedColor2 = qq6Var.getThemedColor(i2);
                awc awcVar = qq6Var.c;
                if (awcVar != null) {
                    f = awcVar.q(qq6Var.w ? 1 : 0);
                } else {
                    f = 1.0f;
                }
                int f4 = fp2.f(f, themedColor, themedColor2);
                int i3 = qq6Var.Q;
                if (i3 != 0) {
                    canvas.drawRect(0.0f, 0.0f, i3, getHeight(), p0c.k0(f4));
                }
                if (qq6Var.R != 0) {
                    canvas.drawRect(getWidth() - qq6Var.R, 0.0f, getWidth(), getHeight(), p0c.k0(f4));
                }
                super.dispatchDraw(canvas);
                qq6Var.d0();
                u55 u55Var = qq6Var.W;
                int themedColor3 = qq6Var.getThemedColor(i);
                int themedColor4 = qq6Var.getThemedColor(i2);
                awc awcVar2 = qq6Var.c;
                if (awcVar2 != null) {
                    f3 = awcVar2.q(qq6Var.w ? 1 : 0);
                }
                u55Var.a(fp2.f(f3, themedColor3, themedColor4));
                nq6 nq6Var = qq6Var.L;
                if (nq6Var != null) {
                    nq6Var.invalidate();
                    return;
                }
                return;
            case 17:
                g5a g5aVar = (g5a) obj;
                if (g5aVar.r > 0.0f && g5aVar.e != null) {
                    g5aVar.f.reset();
                    float width = getWidth() / g5aVar.c.getWidth();
                    g5aVar.f.postScale(width, width);
                    g5aVar.d.setLocalMatrix(g5aVar.f);
                    g5aVar.e.setAlpha((int) (g5aVar.r * 255.0f));
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), g5aVar.e);
                } else {
                    canvas2 = canvas;
                }
                super.dispatchDraw(canvas);
                Drawable drawable = g5aVar.F;
                if (drawable != null) {
                    drawable.setAlpha((int) (g5aVar.r * 255.0f));
                    canvas2.save();
                    float f5 = g5aVar.I;
                    float f6 = g5aVar.H;
                    float f7 = g5aVar.r;
                    canvas2.translate((f6 * f7) + f5, (0.0f * f7) + g5aVar.J);
                    float V1 = bm.V1(bm.V1(Math.min(g5aVar.K, g5aVar.L), Math.max(g5aVar.K, g5aVar.L), 0.75f), 1.0f, g5aVar.r);
                    canvas2.scale(V1, V1, ((g5aVar.F.getBounds().width() / 2.0f) * g5aVar.K) + (-g5aVar.I) + g5aVar.F.getBounds().left, ((g5aVar.F.getBounds().height() / 2.0f) * g5aVar.L) + (-g5aVar.J) + g5aVar.F.getBounds().top);
                    qm0 qm0Var = g5aVar.G;
                    if (qm0Var != null) {
                        qm0Var.setAlpha((int) (g5aVar.r * 255.0f));
                        g5aVar.G.draw(canvas2);
                    }
                    g5aVar.F.draw(canvas2);
                    canvas2.restore();
                    return;
                }
                return;
            case 19:
                e9a e9aVar = (e9a) obj;
                if (e9aVar.s > 0.0f && e9aVar.n != null) {
                    e9aVar.r.reset();
                    float width2 = getWidth() / e9aVar.f.getWidth();
                    e9aVar.r.postScale(width2, width2);
                    e9aVar.h.setLocalMatrix(e9aVar.r);
                    e9aVar.n.setAlpha((int) (e9aVar.s * 255.0f));
                    canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), e9aVar.n);
                }
                if (e9aVar.X && (yd2Var = e9aVar.P) != null) {
                    yd2Var.setVisibility(4);
                    e9aVar.X = false;
                }
                super.dispatchDraw(canvas);
                return;
            case 20:
                Canvas canvas3 = canvas;
                yaa yaaVar = (yaa) obj;
                ImageReceiver imageReceiver2 = yaaVar.b;
                Rect rect = yaaVar.e;
                jca jcaVar = yaaVar.Q;
                sba sbaVar = yaaVar.a;
                if (yaaVar.n != null && yaaVar.r != null) {
                    canvas3.save();
                    canvas3.scale(12.0f, 12.0f);
                    yaaVar.r.setAlpha((int) (yaaVar.J * 255.0f));
                    canvas3.drawBitmap(yaaVar.n, 0.0f, 0.0f, yaaVar.r);
                    canvas3.restore();
                }
                super.dispatchDraw(canvas);
                if (sbaVar != null) {
                    Drawable drawable2 = sbaVar.E;
                    if (drawable2 != null) {
                        if (yaaVar.y) {
                            f2 = 2.0f;
                            drawable2.setColorFilter(new PorterDuffColorFilter(fp2.f(yaaVar.J, jcaVar.o1, jcaVar.g1), PorterDuff.Mode.MULTIPLY));
                        } else {
                            f2 = 2.0f;
                            drawable2.setColorFilter(jcaVar.l1);
                        }
                        drawable2.setAlpha((int) ((1.0f - yaaVar.J) * 255.0f));
                        RectF rectF = bm.P;
                        rectF.set(rect);
                        float f8 = sbaVar.M;
                        if (f8 == 0.0f && sbaVar.R <= 0.0f) {
                            max = 1.0f;
                        } else {
                            max = (((1.0f - Math.max(sbaVar.R * 0.8f, f8)) * 0.2f) + 0.8f) * 1.0f;
                        }
                        Rect rect2 = bm.Q;
                        rect2.set((int) (rectF.centerX() - ((rectF.width() / f2) * max)), (int) (rectF.centerY() - ((rectF.height() / f2) * max)), (int) (((rectF.width() / f2) * max) + rectF.centerX()), (int) (((rectF.height() / f2) * max) + rectF.centerY()));
                        float f9 = 1.0f - ((1.0f - yaaVar.J) * (1.0f - sbaVar.N));
                        canvas3.save();
                        if (f9 < 1.0f) {
                            canvas3.translate(rect2.left, rect2.top);
                            canvas3.scale(1.0f, f9, 0.0f, 0.0f);
                            canvas3.skew((1.0f - f9) * (1.0f - ((sbaVar.O * f2) / 8.0f)), 0.0f);
                            canvas3.translate(-rect2.left, -rect2.top);
                        }
                        canvas3.clipRect(0.0f, 0.0f, getWidth(), (yaaVar.J * bm.M(45.0f)) + yaaVar.G);
                        drawable2.setBounds(rect2);
                        drawable2.draw(canvas3);
                        canvas3.restore();
                        int i4 = sbaVar.O;
                        if (i4 == 0) {
                            rect2.offset(bm.M(f9 * 8.0f), 0);
                        } else if (i4 == 1) {
                            rect2.offset(bm.M(f9 * 4.0f), 0);
                        } else if (i4 == 6) {
                            rect2.offset(-bm.M(f9 * (-4.0f)), 0);
                        } else if (i4 == 7) {
                            rect2.offset(bm.M(f9 * (-8.0f)), 0);
                        }
                        canvas3.saveLayerAlpha(rect2.left, rect2.top, rect2.right, rect2.bottom, (int) ((1.0f - yaaVar.J) * 255.0f), 31);
                        canvas3 = canvas3;
                        canvas3.clipRect(rect2);
                        canvas3.translate((int) (jcaVar.b0.getX() + jcaVar.p0.getX() + yaaVar.E), jcaVar.b0.getY() + ((int) jcaVar.p0.getY()) + yaaVar.F);
                        jcaVar.p0.draw(canvas3);
                        canvas3.restore();
                    } else if (sbaVar.r && (imageReceiver = sbaVar.f) != null) {
                        imageReceiver.setAlpha(1.0f - yaaVar.J);
                        sbaVar.f.h0(rect);
                        sbaVar.f.g(canvas3);
                    }
                }
                if (imageReceiver2 != null) {
                    imageReceiver2.setAlpha(yaaVar.J);
                    imageReceiver2.h0(rect);
                    imageReceiver2.g(canvas3);
                    return;
                }
                return;
            case 29:
                pkb pkbVar = (pkb) obj;
                if (pkbVar.E > 0.0f && pkbVar.s != null) {
                    pkbVar.w.reset();
                    float width3 = getWidth() / pkbVar.n.getWidth();
                    pkbVar.w.postScale(width3, width3);
                    pkbVar.r.setLocalMatrix(pkbVar.w);
                    pkbVar.s.setAlpha((int) (pkbVar.E * 255.0f));
                    canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), pkbVar.s);
                }
                super.dispatchDraw(canvas);
                return;
            default:
                super.dispatchDraw(canvas);
                return;
        }
    }

    @Override
    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 4:
                if (motionEvent.getActionMasked() == 8) {
                    for (ae4 ae4Var : ((su7) this.b).Z) {
                        ae4Var.a.e();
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
            case 4:
                for (ae4 ae4Var : ((su7) obj).Z) {
                    ae4Var.a.e();
                }
                return super.dispatchKeyEvent(keyEvent);
            case 21:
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
            case 17:
                if (keyEvent != null && keyEvent.getKeyCode() == 4 && keyEvent.getAction() == 1) {
                    ((g5a) obj).onBackPressed();
                    return true;
                }
                return super.dispatchKeyEventPreIme(keyEvent);
            case 19:
                if (keyEvent != null && keyEvent.getKeyCode() == 4 && keyEvent.getAction() == 1) {
                    ((e9a) obj).dismiss();
                    return true;
                }
                return super.dispatchKeyEventPreIme(keyEvent);
            case 29:
                if (keyEvent != null && keyEvent.getKeyCode() == 4 && keyEvent.getAction() == 1) {
                    ((pkb) obj).onBackPressed();
                    return true;
                }
                return super.dispatchKeyEventPreIme(keyEvent);
            default:
                return super.dispatchKeyEventPreIme(keyEvent);
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 3:
                bu6 bu6Var = (bu6) obj;
                au6 au6Var = bu6Var.S;
                if (au6Var != null && au6Var.t0()) {
                    return bu6Var.S.K(motionEvent);
                }
                return super.dispatchTouchEvent(motionEvent);
            case 4:
                su7 su7Var = (su7) obj;
                for (ae4 ae4Var : su7Var.Z) {
                    ae4Var.a.e();
                }
                su7Var.b0.d(motionEvent.getDownTime());
                return super.dispatchTouchEvent(motionEvent);
            case 24:
                bwa bwaVar = (bwa) obj;
                if (motionEvent.getActionMasked() == 0 && (bwaVar.e0 || motionEvent.getY() >= bwaVar.b0)) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            case 26:
                if (((fbb) obj).u0) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override
    public final boolean drawChild(android.graphics.Canvas r10, android.view.View r11, long r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bm6.drawChild(android.graphics.Canvas, android.view.View, long):boolean");
    }

    @Override
    public final void onAttachedToWindow() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 2:
                super.onAttachedToWindow();
                bm.h3(((or6) obj).r0, 500L);
                return;
            case 20:
                super.onAttachedToWindow();
                ImageReceiver imageReceiver = ((yaa) obj).b;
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
            case 20:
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
            case 2:
                super.onDetachedFromWindow();
                bm.r(((or6) obj).r0);
                return;
            case 20:
                super.onDetachedFromWindow();
                ImageReceiver imageReceiver = ((yaa) obj).b;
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
        bm6 bm6Var;
        ov6 ov6Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 9:
                dk8 dk8Var = (dk8) obj;
                Rect rect = dk8Var.G0;
                Rect rect2 = dk8Var.F0;
                Paint paint = dk8Var.H0;
                jya jyaVar = dk8Var.x0;
                Bitmap bitmap = dk8Var.C0;
                if (dk8Var.B0 != null) {
                    canvas.save();
                    float e = dk8Var.w0.e(dk8Var.v0);
                    canvas.scale(1.0f - (e * 2.0f), 1.0f, jyaVar.a / 2.0f, 0.0f);
                    canvas.skew(0.0f, ho4.f(1.0f, e, e * 4.0f, 0.25f));
                    float e2 = dk8Var.A0.e(dk8Var.z0);
                    if (!dk8Var.z0) {
                        canvas.save();
                        paint.setAlpha((int) ((1.0f - e2) * 255.0f));
                        if (bitmap != null) {
                            canvas.translate(bm6Var.getWidth() / 2.0f, bm6Var.getHeight() / 2.0f);
                            canvas.rotate(dk8Var.y0);
                            float max = Math.max(jyaVar.a / bitmap.getWidth(), jyaVar.b / bitmap.getHeight());
                            canvas.scale(max, max);
                            if (dk8Var.J0 != null) {
                                canvas.rotate(-dk8Var.getOrientation());
                                int contentWidth = dk8Var.getContentWidth();
                                int contentHeight = dk8Var.getContentHeight();
                                if (((dk8Var.getOrientation() + dk8Var.J0.k) / 90) % 2 == 1) {
                                    contentWidth = dk8Var.getContentHeight();
                                    contentHeight = dk8Var.getContentWidth();
                                }
                                ov6 ov6Var2 = dk8Var.J0;
                                float f = ov6Var2.e;
                                float f2 = ov6Var2.f;
                                float f3 = contentWidth;
                                float f4 = contentHeight;
                                canvas.clipRect(((-contentWidth) * f) / 2.0f, ((-contentHeight) * f2) / 2.0f, (f * f3) / 2.0f, (f2 * f4) / 2.0f);
                                float f5 = dk8Var.J0.c;
                                canvas.scale(f5, f5);
                                ov6 ov6Var3 = dk8Var.J0;
                                canvas.translate(ov6Var3.a * f3, ov6Var3.b * f4);
                                canvas.rotate(dk8Var.J0.d + ov6Var.k);
                                if (dk8Var.J0.l) {
                                    canvas.scale(-1.0f, 1.0f);
                                }
                                canvas.rotate(dk8Var.getOrientation());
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
            case 23:
                hva hvaVar = (hva) obj;
                Drawable drawable = hvaVar.j1;
                drawable.setBounds(0, hvaVar.l1 - hvaVar.r0, getMeasuredWidth(), getMeasuredHeight());
                drawable.draw(canvas);
                return;
            case 27:
                rfb rfbVar = (rfb) obj;
                ImageReceiver imageReceiver = rfbVar.z0;
                jya jyaVar2 = rfbVar.x0;
                if (rfbVar.y0 != null) {
                    canvas.save();
                    float e3 = rfbVar.w0.e(rfbVar.v0);
                    canvas.scale(1.0f - (e3 * 2.0f), 1.0f, jyaVar2.a / 2.0f, 0.0f);
                    canvas.skew(0.0f, ho4.f(1.0f, e3, 4.0f * e3, 0.25f));
                    imageReceiver.g0(0.0f, 0.0f, (int) jyaVar2.a, (int) jyaVar2.b);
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
            case 6:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                accessibilityNodeInfo.setText(wi6.G(((ei8) obj).b.size(), "AccDescrSendPhotos", new Object[0]));
                accessibilityNodeInfo.setClassName(Button.class.getName());
                accessibilityNodeInfo.setLongClickable(true);
                accessibilityNodeInfo.setClickable(true);
                return;
            case 7:
            default:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                return;
            case 8:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                accessibilityNodeInfo.setText(wi6.G(((rj8) obj).b.size(), "AccDescrSendPhotos", new Object[0]));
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
            case 11:
                if (((PopupNotificationActivity) obj).c() || ((PopupNotificationActivity) getContext()).j(motionEvent)) {
                    return true;
                }
                return false;
            case 23:
                hva hvaVar = (hva) obj;
                if (motionEvent.getAction() == 0 && hvaVar.l1 != 0 && motionEvent.getY() < hvaVar.l1) {
                    hvaVar.dismiss();
                    return true;
                }
                return super.onInterceptTouchEvent(motionEvent);
            default:
                return super.onInterceptTouchEvent(motionEvent);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        uya[] uyaVarArr;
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
            case 0:
                super.onLayout(z, i, i2, i3, i4);
                cp6 cp6Var = (cp6) obj;
                for (uya uyaVar : cp6Var.b) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) uyaVar.getLayoutParams();
                    int M2 = bm.M(16.0f) + getHeight();
                    if (!uyaVar.a() && cp6Var.c.getVisibility() == 0) {
                        M2 += bm.M(230.0f);
                    }
                    uyaVar.layout(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, getWidth() - marginLayoutParams.rightMargin, M2);
                }
                return;
            case 1:
                super.onLayout(z, i, i2, i3, i4);
                qq6 qq6Var = (qq6) obj;
                qq6Var.l0();
                qq6Var.j0();
                qq6Var.f0();
                return;
            case 17:
                super.onLayout(z, i, i2, i3, i4);
                g5a g5aVar = (g5a) obj;
                bm6 bm6Var = g5aVar.s;
                oya oyaVar = g5aVar.w;
                Drawable drawable = g5aVar.F;
                if (drawable != null) {
                    Rect bounds = drawable.getBounds();
                    if (g5aVar.y != null) {
                        float f2 = g5aVar.I;
                        float f3 = bounds.left + f2;
                        float f4 = bounds.right + f2;
                        float f5 = g5aVar.J;
                        float f6 = bounds.top + f5;
                        float f7 = bounds.bottom + f5;
                        if (!g5aVar.M) {
                            int i7 = ((f4 - frameLayout.getMeasuredWidth()) > bm.M(8.0f) ? 1 : ((f4 - frameLayout.getMeasuredWidth()) == bm.M(8.0f) ? 0 : -1));
                            ViewGroup viewGroup = g5aVar.E;
                            if (i7 < 0) {
                                viewGroup.setPivotX(bm.M(6.0f));
                                g5aVar.y.setX(Math.min(oyaVar.getWidth() - g5aVar.y.getWidth(), f3 - bm.M(10.0f)) - oyaVar.getX());
                                z2 = false;
                                f = 16.0f;
                            } else {
                                viewGroup.setPivotX(viewGroup.getMeasuredWidth() - bm.M(6.0f));
                                f = 16.0f;
                                g5aVar.y.setX(Math.max(bm.M(8.0f), (bm.M(4.0f) + f4) - g5aVar.y.getMeasuredWidth()) - oyaVar.getX());
                                z2 = true;
                            }
                            float x = g5aVar.y.getX();
                            if (z2) {
                                M = ((x + g5aVar.y.getWidth()) - bm.M(6.0f)) - f4;
                            } else {
                                M = (x + bm.M(10.0f)) - f3;
                            }
                            g5aVar.H = M;
                        } else {
                            f = 16.0f;
                            z2 = false;
                        }
                        if (g5aVar.G != null) {
                            i5 = bm.M(21.0f);
                        } else {
                            i5 = 0;
                        }
                        float f8 = f7 + i5;
                        int i8 = ((g5aVar.y.getMeasuredHeight() + f8) > (bm6Var.getMeasuredHeight() - bm.M(f)) ? 1 : ((g5aVar.y.getMeasuredHeight() + f8) == (bm6Var.getMeasuredHeight() - bm.M(f)) ? 0 : -1));
                        ViewGroup viewGroup2 = g5aVar.E;
                        if (i8 > 0) {
                            viewGroup2.setPivotY(viewGroup2.getMeasuredHeight() - bm.M(6.0f));
                            g5aVar.y.setY(((f6 - bm.M(4.0f)) - g5aVar.y.getMeasuredHeight()) - oyaVar.getY());
                            z3 = true;
                        } else {
                            viewGroup2.setPivotY(bm.M(6.0f));
                            g5aVar.y.setY(Math.min((bm6Var.getHeight() - g5aVar.y.getMeasuredHeight()) - bm.M(f), f8) - oyaVar.getY());
                        }
                        g16 g16Var = g5aVar.x;
                        g16Var.O = true;
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = g16Var.K;
                        actionBarPopupWindow$ActionBarPopupWindowLayout.c = z2;
                        actionBarPopupWindow$ActionBarPopupWindowLayout.d = z3;
                        return;
                    }
                    return;
                }
                return;
            case 18:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) obj;
                WindowInsets windowInsets = secretMediaViewer.f0;
                if (windowInsets != null) {
                    i6 = windowInsets.getSystemWindowInsetLeft();
                } else {
                    i6 = 0;
                }
                k9a k9aVar = secretMediaViewer.e;
                k9aVar.layout(i6, 0, k9aVar.getMeasuredWidth() + i6, secretMediaViewer.e.getMeasuredHeight());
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
            case 19:
                super.onLayout(z, i, i2, i3, i4);
                ((e9a) obj).d();
                return;
            case 20:
                super.onLayout(z, i, i2, i3, i4);
                yaa yaaVar = (yaa) obj;
                Context context = yaaVar.getContext();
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
                    Bitmap bitmap = yaaVar.n;
                    if (bitmap == null || bitmap.getWidth() != decorView.getMeasuredWidth() || yaaVar.n.getHeight() != decorView.getMeasuredHeight()) {
                        yaaVar.f();
                        return;
                    }
                    return;
                }
                return;
            case 23:
                super.onLayout(z, i, i2, i3, i4);
                ((hva) obj).A0();
                return;
            default:
                super.onLayout(z, i, i2, i3, i4);
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        uya[] uyaVarArr;
        int K0;
        float f;
        float top;
        int measuredHeight;
        yb ybVar;
        int i3;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                super.onMeasure(i, i2);
                int measuredWidth = getMeasuredWidth();
                int measuredHeight2 = getMeasuredHeight();
                cp6 cp6Var = (cp6) obj;
                for (uya uyaVar : cp6Var.b) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) uyaVar.getLayoutParams();
                    int M = bm.M(16.0f) + (measuredHeight2 - marginLayoutParams.topMargin);
                    if (!uyaVar.a() && cp6Var.c.getVisibility() == 0) {
                        M += bm.M(230.0f);
                    }
                    uyaVar.measure(View.MeasureSpec.makeMeasureSpec((measuredWidth - marginLayoutParams.rightMargin) - marginLayoutParams.leftMargin, 1073741824), View.MeasureSpec.makeMeasureSpec(M, 1073741824));
                }
                return;
            case 4:
                su7 su7Var = (su7) obj;
                int K02 = su7Var.K0();
                int i4 = 0;
                while (true) {
                    ou7[] ou7VarArr = su7Var.b;
                    if (i4 < ou7VarArr.length) {
                        ou7 ou7Var = ou7VarArr[i4];
                        if (i4 == 2) {
                            K0 = su7Var.N0();
                        } else {
                            K0 = su7Var.K0() - bm.M(9.0f);
                        }
                        int M2 = bm.M(48.0f) + K0;
                        nu7 nu7Var = ou7Var.h;
                        if (nu7Var != null && nu7Var.getPaddingTop() != M2) {
                            nu7 nu7Var2 = ou7Var.h;
                            nu7Var2.setPadding(0, M2, 0, nu7Var2.getPaddingBottom());
                        }
                        hu7 hu7Var = ou7Var.j;
                        if (hu7Var != null) {
                            hu7Var.setIndicatorTop(M2);
                        }
                        i4++;
                    } else {
                        su7Var.f2();
                        iu7 iu7Var = su7Var.L;
                        if (iu7Var != null && iu7Var.getLayoutParams().height != bm.M(8.0f) + K02) {
                            su7Var.L.getLayoutParams().height = bm.M(8.0f) + K02;
                            su7Var.L.requestLayout();
                        }
                        super.onMeasure(i, i2);
                        return;
                    }
                }
                break;
            case 5:
                oe8 oe8Var = (oe8) obj;
                FrameLayout frameLayout = oe8Var.M;
                if (frameLayout != null) {
                    ((ViewGroup.MarginLayoutParams) frameLayout.getLayoutParams()).height = a.getCurrentActionBarHeight();
                    ((ViewGroup.MarginLayoutParams) oe8Var.M.getLayoutParams()).topMargin = bm.m;
                }
                super.onMeasure(i, i2);
                return;
            case 12:
                lv8 lv8Var = (lv8) obj;
                if (lv8Var.I0) {
                    lv8Var.p1 = View.MeasureSpec.getSize(i);
                } else {
                    lv8Var.p1 = (int) (Math.min(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2)) * 0.8f);
                }
                super.onMeasure(i, i2);
                return;
            case 13:
                super.onMeasure(i, i2);
                yv8 yv8Var = (yv8) ((sy0) obj).d;
                dc4 dc4Var = yv8Var.i2;
                if (dc4Var != null) {
                    top = dc4Var.getTop();
                    measuredHeight = yv8Var.i2.getMeasuredHeight();
                } else {
                    View view = yv8Var.s2;
                    if (view != null) {
                        top = view.getTop();
                        measuredHeight = yv8Var.s2.getMeasuredHeight();
                    } else {
                        f = 0.0f;
                        yv8Var.h2.setTranslationY(f - (ybVar.getMeasuredHeight() / 2.0f));
                        return;
                    }
                }
                f = (measuredHeight / 2.0f) + top;
                yv8Var.h2.setTranslationY(f - (ybVar.getMeasuredHeight() / 2.0f));
                return;
            case 15:
                super.onMeasure(i, i2);
                RectF rectF = ProfileActivity.g7;
                ((ProfileActivity) obj).e4();
                return;
            case 18:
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
            case 20:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 1073741824));
                return;
            case 23:
                hva hvaVar = (hva) obj;
                r6a r6aVar = hvaVar.h1;
                int size3 = View.MeasureSpec.getSize(i2) - bm.m;
                getMeasuredWidth();
                int y = nu9.y(54.0f, qk6.g(), nu9.w(56.0f, bm.M(56.0f), 1));
                int i7 = size3 / 5;
                if (y < i7 * 3) {
                    i3 = bm.M(8.0f);
                } else {
                    i3 = i7 << 1;
                    if (y < size3) {
                        i3 -= size3 - y;
                    }
                }
                if (r6aVar.getPaddingTop() != i3) {
                    hvaVar.m1 = true;
                    r6aVar.setPadding(0, i3, 0, bm.M(8.0f));
                    hvaVar.m1 = false;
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
            case 17:
                super.onSizeChanged(i, i2, i3, i4);
                g5a g5aVar = (g5a) this.b;
                dm0.d(g5aVar.h, g5aVar.s);
                ViewGroup viewGroup = g5aVar.E;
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
            case 11:
                if (!((PopupNotificationActivity) obj).c() && !((PopupNotificationActivity) getContext()).j(motionEvent)) {
                    return false;
                }
                return true;
            case 14:
                ((byc) obj).U.onTouchEvent(motionEvent);
                return super.onTouchEvent(motionEvent);
            case 23:
                if (((hva) obj).I || !super.onTouchEvent(motionEvent)) {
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
            case 11:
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
            case 16:
                bi9 bi9Var = (bi9) obj;
                super.requestLayout();
                try {
                    measure(View.MeasureSpec.makeMeasureSpec(bi9Var.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(bi9Var.getMeasuredHeight(), 1073741824));
                    layout(0, 0, bi9Var.c1.getMeasuredWidth(), bi9Var.c1.getMeasuredHeight());
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 23:
                if (!((hva) obj).m1) {
                    super.requestLayout();
                    return;
                }
                return;
            case 28:
                if (!((ngb) obj).W1) {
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
            case 15:
                super.setScaleX(f);
                RectF rectF = ProfileActivity.g7;
                ((ProfileActivity) obj).e4();
                return;
            case 22:
                super.setScaleX(f);
                ((bna) obj).q0();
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
            case 10:
                super.setTranslationY(f);
                Drawable[] drawableArr = PhotoViewer.f9;
                ((PhotoViewer) obj).I0();
                return;
            case 25:
                super.setTranslationY(f);
                y4b y4bVar = ((o6b) obj).V1;
                if (y4bVar != null && y4bVar.getVisibility() == 0) {
                    y4bVar.invalidate();
                    return;
                }
                return;
            default:
                super.setTranslationY(f);
                return;
        }
    }

    public bm6(rfb rfbVar, Context context) {
        super(context);
        this.a = (byte) 27;
        this.b = rfbVar;
        setWillNotDraw(false);
    }

    public bm6(dk8 dk8Var, Context context) {
        super(context);
        this.a = (byte) 9;
        this.b = dk8Var;
        setWillNotDraw(false);
    }

    public bm6(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }

    private final void a(Configuration configuration) {
    }
}
