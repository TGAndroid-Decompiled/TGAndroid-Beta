package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextPaint;
import android.view.PixelCopy;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ThemeActivity;
public final class uve extends FrameLayout implements tue {
    public ValueAnimator H;
    public final Paint I;
    public final Paint J;
    public int K;
    public final ThemeActivity L;
    public final pxe a;
    public final v2a b;
    public final byte c;
    public final byte d;
    public final TextPaint e;
    public int f;
    public ValueAnimator h;
    public Bitmap n;
    public final Rect r;
    public float s;
    public int w;
    public float x;
    public int y;

    public uve(ThemeActivity themeActivity, Context context) {
        super(context);
        fo5 fo5Var;
        this.L = themeActivity;
        this.c = (byte) 12;
        this.d = (byte) 30;
        this.r = new Rect();
        this.w = -1;
        this.I = new Paint(2);
        this.J = new Paint();
        setWillNotDraw(false);
        TextPaint textPaint = new TextPaint(1);
        this.e = textPaint;
        textPaint.setTextSize(pm.M(16.0f));
        v2a v2aVar = new v2a(context);
        this.b = v2aVar;
        v2aVar.setReportChanges(true);
        v2aVar.setSeparatorsCount(19);
        v2aVar.setDelegate(new je8(this, (byte) 25));
        v2aVar.setImportantForAccessibility(2);
        addView(v2aVar, g2i.d(-1, 38.0f, 51, 5.0f, 5.0f, 39.0f, 0.0f));
        fo5Var = ((e) themeActivity).parentLayout;
        pxe pxeVar = new pxe(context, fo5Var, 0);
        this.a = pxeVar;
        pxeVar.setImportantForAccessibility(4);
        addView(pxeVar, g2i.d(-1, -2.0f, 51, 0.0f, 53.0f, 0.0f, 0.0f));
    }

    public final void a(float f, lx0 lx0Var) {
        final uve uveVar;
        final lx0 lx0Var2;
        int[] iArr;
        ValueAnimator valueAnimator = this.H;
        if (valueAnimator != null) {
            this.H = null;
            valueAnimator.cancel();
        }
        Bitmap bitmap = this.n;
        if (bitmap != null) {
            bitmap.recycle();
            this.n = null;
        }
        if (this.w >= 0) {
            this.w = -1;
            requestLayout();
        }
        invalidate();
        ValueAnimator valueAnimator2 = this.h;
        pxe pxeVar = this.a;
        if (valueAnimator2 != null) {
            this.h = null;
            valueAnimator2.cancel();
            if (pxeVar.J != null) {
                pxeVar.J = null;
                pf0 pf0Var = pxeVar.b;
                if (pf0Var != null) {
                    pf0Var.dispose();
                    pxeVar.b = null;
                }
                pxeVar.d = null;
                pxeVar.h = false;
                pxeVar.invalidate();
            }
            if (this.w >= 0) {
                this.w = -1;
                requestLayout();
            }
        }
        Activity parentActivity = this.L.getParentActivity();
        int width = pxeVar.getWidth();
        final int height = pxeVar.getHeight();
        int i = Build.VERSION.SDK_INT;
        if (i >= 29 && isHardwareAccelerated() && width > 0 && height > 0 && oia.o() != 0 && gg7.g1().getBoolean("view_animations", true)) {
            pxeVar.getLocationInWindow(new int[2]);
            float f2 = f - iArr[0];
            if (pxeVar.J != null) {
                pxeVar.J = null;
                pf0 pf0Var2 = pxeVar.b;
                if (pf0Var2 != null) {
                    pf0Var2.dispose();
                    pxeVar.b = null;
                }
                pxeVar.d = null;
                pxeVar.h = false;
                pxeVar.invalidate();
            }
            if (i >= 29 && pxeVar.isHardwareAccelerated() && pxeVar.getWidth() > 0) {
                oxe oxeVar = new oxe(pxeVar);
                oxeVar.c = f2;
                int i2 = 0;
                boolean z = false;
                while (true) {
                    hc2[] hc2VarArr = oxeVar.q.r;
                    if (i2 >= hc2VarArr.length) {
                        break;
                    }
                    hc2 hc2Var = hc2VarArr[i2];
                    if (hc2Var != null && hc2Var.Q6 != null && hc2Var.getMessageObject() != null && hc2Var.getWidth() > 0 && hc2Var.U1(false) != null) {
                        nxe nxeVar = new nxe(oxeVar);
                        oxeVar.d[i2] = nxeVar;
                        nxeVar.a(hc2Var);
                        oxeVar.e[i2] = new nxe(oxeVar);
                        z = true;
                    }
                    i2++;
                }
                int i3 = Build.VERSION.SDK_INT;
                if (i3 >= 33) {
                    oxeVar.j = gd.f();
                    Paint paint = new Paint();
                    oxeVar.k = paint;
                    paint.setShader(oxeVar.j);
                    oxeVar.k.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
                    Paint paint2 = new Paint();
                    oxeVar.l = paint2;
                    paint2.setShader(oxeVar.j);
                }
                if (!z) {
                    i = i3;
                } else {
                    pxeVar.J = oxeVar;
                    this.w = height;
                    this.x = 0.0f;
                    lx0Var.run();
                    b();
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    this.h = ofFloat;
                    ofFloat.setDuration(500L);
                    this.h.setInterpolator(fa7.O);
                    this.h.addUpdateListener(new sve(this, (byte) 0));
                    this.h.addListener(new tve(this, (byte) 1));
                    this.h.start();
                    return;
                }
            }
        }
        if (i >= 26 && parentActivity != null && parentActivity.getWindow() != null && isAttachedToWindow() && width > 0 && height > 0 && gg7.g1().getBoolean("view_animations", true)) {
            int[] iArr2 = new int[2];
            pxeVar.getLocationInWindow(iArr2);
            View decorView = parentActivity.getWindow().getDecorView();
            int i4 = iArr2[0];
            int i5 = iArr2[1];
            Rect rect = new Rect(i4, i5, width + i4, i5 + height);
            if (!rect.intersect(0, 0, decorView.getWidth(), decorView.getHeight())) {
                lx0Var.run();
                b();
                return;
            }
            int i6 = rect.left;
            int i7 = iArr2[0];
            int i8 = rect.top;
            int i9 = iArr2[1];
            final Rect rect2 = new Rect(i6 - i7, i8 - i9, rect.right - i7, rect.bottom - i9);
            final Bitmap createBitmap = Bitmap.createBitmap(rect.width(), rect.height(), Bitmap.Config.ARGB_8888);
            try {
                uveVar = this;
                lx0Var2 = lx0Var;
            } catch (Exception e) {
                e = e;
                uveVar = this;
                lx0Var2 = lx0Var;
            }
            try {
                PixelCopy.request(parentActivity.getWindow(), rect, createBitmap, new PixelCopy.OnPixelCopyFinishedListener() {
                    @Override
                    public final void onPixelCopyFinished(int i10) {
                        uve uveVar2 = uve.this;
                        Bitmap bitmap2 = createBitmap;
                        Rect rect3 = rect2;
                        int i11 = height;
                        lx0 lx0Var3 = lx0Var2;
                        if (i10 == 0 && uveVar2.isAttachedToWindow()) {
                            uveVar2.n = bitmap2;
                            uveVar2.r.set(rect3);
                            uveVar2.y = ave.v0(null, ave.oa, false);
                            uveVar2.w = i11;
                            uveVar2.x = 0.0f;
                            uveVar2.a.n = true;
                            uveVar2.s = 0.0f;
                            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                            uveVar2.H = ofFloat2;
                            ofFloat2.setDuration(420L);
                            uveVar2.H.setInterpolator(fa7.O);
                            uveVar2.H.addUpdateListener(new sve(uveVar2, (byte) 1));
                            uveVar2.H.addListener(new tve(uveVar2, (byte) 0));
                            uveVar2.H.start();
                        } else {
                            bitmap2.recycle();
                        }
                        lx0Var3.run();
                        uveVar2.b();
                    }
                }, new Handler(Looper.getMainLooper()));
                return;
            } catch (Exception e2) {
                e = e2;
                qe4.g(e, true);
                createBitmap.recycle();
                lx0Var2.run();
                uveVar.b();
                return;
            }
        }
        lx0Var.run();
        b();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ave.Ej));
    }

    public final void b() {
        hc2[] cells;
        pxe pxeVar = this.a;
        for (hc2 hc2Var : pxeVar.getCells()) {
            hc2Var.getMessageObject().S1 = false;
            hc2Var.P1();
            hc2Var.requestLayout();
        }
        pxeVar.invalidate();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        super.dispatchDraw(canvas);
        if (this.n != null) {
            pxe pxeVar = this.a;
            float height = pxeVar.getHeight();
            int i = (int) ((1.0f - this.s) * 255.0f);
            if (i <= 0) {
                return;
            }
            canvas.save();
            canvas.clipRect(pxeVar.getLeft(), pxeVar.getTop(), pxeVar.getRight(), pxeVar.getTop() + height);
            int left = pxeVar.getLeft();
            Rect rect = this.r;
            canvas.translate(left + rect.left, pxeVar.getTop() + rect.top);
            Paint paint = this.I;
            paint.setAlpha(i);
            canvas.drawBitmap(this.n, 0.0f, 0.0f, paint);
            int height2 = this.n.getHeight();
            if (rect.top + height2 < height) {
                int i2 = this.y;
                Paint paint2 = this.J;
                paint2.setColor(i2);
                paint2.setAlpha((int) ((1.0f - this.s) * Color.alpha(this.y)));
                canvas2 = canvas;
                canvas2.drawRect(0.0f, height2, this.n.getWidth(), height - rect.top, paint2);
            } else {
                canvas2 = canvas;
            }
            canvas2.restore();
        }
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        this.a.invalidate();
        this.b.invalidate();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ValueAnimator valueAnimator = this.h;
        if (valueAnimator != null) {
            this.h = null;
            valueAnimator.cancel();
            pxe pxeVar = this.a;
            if (pxeVar.J != null) {
                pxeVar.J = null;
                pf0 pf0Var = pxeVar.b;
                if (pf0Var != null) {
                    pf0Var.dispose();
                    pxeVar.b = null;
                }
                pxeVar.d = null;
                pxeVar.h = false;
                pxeVar.invalidate();
            }
            if (this.w >= 0) {
                this.w = -1;
                requestLayout();
            }
        }
        ValueAnimator valueAnimator2 = this.H;
        if (valueAnimator2 != null) {
            this.H = null;
            valueAnimator2.cancel();
        }
        Bitmap bitmap = this.n;
        if (bitmap != null) {
            bitmap.recycle();
            this.n = null;
        }
        if (this.w >= 0) {
            this.w = -1;
            requestLayout();
        }
        invalidate();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int v0 = ave.v0(null, ave.C6, false);
        TextPaint textPaint = this.e;
        textPaint.setColor(v0);
        canvas.drawText(String.valueOf(oia.S0), getMeasuredWidth() - pm.M(39.0f), pm.M(28.0f), textPaint);
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        this.b.getSeekBarAccessibilityDelegate().e(this, accessibilityNodeInfo);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int size = View.MeasureSpec.getSize(i);
        if (this.f != size) {
            int i3 = oia.S0;
            byte b = this.c;
            this.b.setProgress((i3 - b) / (this.d - b));
            this.f = size;
        }
        if (this.w >= 0) {
            pxe pxeVar = this.a;
            int measuredHeight = pxeVar.getMeasuredHeight();
            int round = Math.round(pm.Y1(this.x, this.w, measuredHeight));
            if (round != measuredHeight) {
                pxeVar.measure(View.MeasureSpec.makeMeasureSpec(pxeVar.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(round, 1073741824));
                setMeasuredDimension(getMeasuredWidth(), (getMeasuredHeight() - measuredHeight) + round);
            }
        }
    }

    @Override
    public final boolean performAccessibilityAction(int i, Bundle bundle) {
        if (!super.performAccessibilityAction(i, bundle) && !this.b.getSeekBarAccessibilityDelegate().g(this, i, bundle)) {
            return false;
        }
        return true;
    }

    @Override
    public final void updateColors() {
        v2a v2aVar = this.b;
        if (v2aVar == null) {
            return;
        }
        try {
            int v0 = ave.v0(null, ave.Ej, false);
            if (v0 != this.K) {
                this.K = v0;
                v2aVar.setOuterColor(v0);
            }
            invalidate();
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }
}
