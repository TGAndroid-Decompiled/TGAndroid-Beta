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
public final class g9c extends FrameLayout implements e8c {
    public ValueAnimator H;
    public final Paint I;
    public final Paint J;
    public int K;
    public final ThemeActivity L;
    public final mbc a;
    public final dha b;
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

    public g9c(ThemeActivity themeActivity, Context context) {
        super(context);
        hx5 hx5Var;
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
        textPaint.setTextSize(cn.M(16.0f));
        dha dhaVar = new dha(context);
        this.b = dhaVar;
        dhaVar.setReportChanges(true);
        dhaVar.setSeparatorsCount(19);
        dhaVar.setDelegate(new dw8(this, (byte) 25));
        dhaVar.setImportantForAccessibility(2);
        addView(dhaVar, mgf.d(-1, 38.0f, 51, 5.0f, 5.0f, 39.0f, 0.0f));
        hx5Var = ((e) themeActivity).parentLayout;
        mbc mbcVar = new mbc(context, hx5Var, 0);
        this.a = mbcVar;
        mbcVar.setImportantForAccessibility(4);
        addView(mbcVar, mgf.d(-1, -2.0f, 51, 0.0f, 53.0f, 0.0f, 0.0f));
    }

    public final void a(float f, bz0 bz0Var) {
        final g9c g9cVar;
        final bz0 bz0Var2;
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
        mbc mbcVar = this.a;
        if (valueAnimator2 != null) {
            this.h = null;
            valueAnimator2.cancel();
            if (mbcVar.J != null) {
                mbcVar.J = null;
                rg0 rg0Var = mbcVar.b;
                if (rg0Var != null) {
                    rg0Var.dispose();
                    mbcVar.b = null;
                }
                mbcVar.d = null;
                mbcVar.h = false;
                mbcVar.invalidate();
            }
            if (this.w >= 0) {
                this.w = -1;
                requestLayout();
            }
        }
        Activity parentActivity = this.L.getParentActivity();
        int width = mbcVar.getWidth();
        final int height = mbcVar.getHeight();
        int i = Build.VERSION.SDK_INT;
        if (i >= 29 && isHardwareAccelerated() && width > 0 && height > 0 && yxa.o() != 0 && pq7.f1().getBoolean("view_animations", true)) {
            mbcVar.getLocationInWindow(new int[2]);
            float f2 = f - iArr[0];
            if (mbcVar.J != null) {
                mbcVar.J = null;
                rg0 rg0Var2 = mbcVar.b;
                if (rg0Var2 != null) {
                    rg0Var2.dispose();
                    mbcVar.b = null;
                }
                mbcVar.d = null;
                mbcVar.h = false;
                mbcVar.invalidate();
            }
            if (i >= 29 && mbcVar.isHardwareAccelerated() && mbcVar.getWidth() > 0) {
                lbc lbcVar = new lbc(mbcVar);
                lbcVar.c = f2;
                int i2 = 0;
                boolean z = false;
                while (true) {
                    eg2[] eg2VarArr = lbcVar.q.r;
                    if (i2 >= eg2VarArr.length) {
                        break;
                    }
                    eg2 eg2Var = eg2VarArr[i2];
                    if (eg2Var != null && eg2Var.Q6 != null && eg2Var.getMessageObject() != null && eg2Var.getWidth() > 0 && eg2Var.R1(false) != null) {
                        kbc kbcVar = new kbc(lbcVar);
                        lbcVar.d[i2] = kbcVar;
                        kbcVar.a(eg2Var);
                        lbcVar.e[i2] = new kbc(lbcVar);
                        z = true;
                    }
                    i2++;
                }
                int i3 = Build.VERSION.SDK_INT;
                if (i3 >= 33) {
                    lbcVar.j = id.f();
                    Paint paint = new Paint();
                    lbcVar.k = paint;
                    paint.setShader(lbcVar.j);
                    lbcVar.k.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
                    Paint paint2 = new Paint();
                    lbcVar.l = paint2;
                    paint2.setShader(lbcVar.j);
                }
                if (!z) {
                    i = i3;
                } else {
                    mbcVar.J = lbcVar;
                    this.w = height;
                    this.x = 0.0f;
                    bz0Var.run();
                    b();
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    this.h = ofFloat;
                    ofFloat.setDuration(500L);
                    this.h.setInterpolator(sk7.O);
                    this.h.addUpdateListener(new e9c(this, (byte) 0));
                    this.h.addListener(new f9c(this, (byte) 1));
                    this.h.start();
                    return;
                }
            }
        }
        if (i >= 26 && parentActivity != null && parentActivity.getWindow() != null && isAttachedToWindow() && width > 0 && height > 0 && pq7.f1().getBoolean("view_animations", true)) {
            int[] iArr2 = new int[2];
            mbcVar.getLocationInWindow(iArr2);
            View decorView = parentActivity.getWindow().getDecorView();
            int i4 = iArr2[0];
            int i5 = iArr2[1];
            Rect rect = new Rect(i4, i5, width + i4, i5 + height);
            if (!rect.intersect(0, 0, decorView.getWidth(), decorView.getHeight())) {
                bz0Var.run();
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
                g9cVar = this;
                bz0Var2 = bz0Var;
            } catch (Exception e) {
                e = e;
                g9cVar = this;
                bz0Var2 = bz0Var;
            }
            try {
                PixelCopy.request(parentActivity.getWindow(), rect, createBitmap, new PixelCopy.OnPixelCopyFinishedListener() {
                    @Override
                    public final void onPixelCopyFinished(int i10) {
                        g9c g9cVar2 = g9c.this;
                        Bitmap bitmap2 = createBitmap;
                        Rect rect3 = rect2;
                        int i11 = height;
                        bz0 bz0Var3 = bz0Var2;
                        if (i10 == 0 && g9cVar2.isAttachedToWindow()) {
                            g9cVar2.n = bitmap2;
                            g9cVar2.r.set(rect3);
                            g9cVar2.y = l8c.v0(null, l8c.oa, false);
                            g9cVar2.w = i11;
                            g9cVar2.x = 0.0f;
                            g9cVar2.a.n = true;
                            g9cVar2.s = 0.0f;
                            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                            g9cVar2.H = ofFloat2;
                            ofFloat2.setDuration(420L);
                            g9cVar2.H.setInterpolator(sk7.O);
                            g9cVar2.H.addUpdateListener(new e9c(g9cVar2, (byte) 1));
                            g9cVar2.H.addListener(new f9c(g9cVar2, (byte) 0));
                            g9cVar2.H.start();
                        } else {
                            bitmap2.recycle();
                        }
                        bz0Var3.run();
                        g9cVar2.b();
                    }
                }, new Handler(Looper.getMainLooper()));
                return;
            } catch (Exception e2) {
                e = e2;
                tk4.g(e, true);
                createBitmap.recycle();
                bz0Var2.run();
                g9cVar.b();
                return;
            }
        }
        bz0Var.run();
        b();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(l8c.Ej));
    }

    public final void b() {
        eg2[] cells;
        mbc mbcVar = this.a;
        for (eg2 eg2Var : mbcVar.getCells()) {
            eg2Var.getMessageObject().S1 = false;
            eg2Var.M1();
            eg2Var.requestLayout();
        }
        mbcVar.invalidate();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        super.dispatchDraw(canvas);
        if (this.n != null) {
            mbc mbcVar = this.a;
            float height = mbcVar.getHeight();
            int i = (int) ((1.0f - this.s) * 255.0f);
            if (i <= 0) {
                return;
            }
            canvas.save();
            canvas.clipRect(mbcVar.getLeft(), mbcVar.getTop(), mbcVar.getRight(), mbcVar.getTop() + height);
            int left = mbcVar.getLeft();
            Rect rect = this.r;
            canvas.translate(left + rect.left, mbcVar.getTop() + rect.top);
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
            mbc mbcVar = this.a;
            if (mbcVar.J != null) {
                mbcVar.J = null;
                rg0 rg0Var = mbcVar.b;
                if (rg0Var != null) {
                    rg0Var.dispose();
                    mbcVar.b = null;
                }
                mbcVar.d = null;
                mbcVar.h = false;
                mbcVar.invalidate();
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
        int v0 = l8c.v0(null, l8c.C6, false);
        TextPaint textPaint = this.e;
        textPaint.setColor(v0);
        canvas.drawText(String.valueOf(yxa.S0), getMeasuredWidth() - cn.M(39.0f), cn.M(28.0f), textPaint);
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
            int i3 = yxa.S0;
            byte b = this.c;
            this.b.setProgress((i3 - b) / (this.d - b));
            this.f = size;
        }
        if (this.w >= 0) {
            mbc mbcVar = this.a;
            int measuredHeight = mbcVar.getMeasuredHeight();
            int round = Math.round(cn.Y1(this.x, this.w, measuredHeight));
            if (round != measuredHeight) {
                mbcVar.measure(View.MeasureSpec.makeMeasureSpec(mbcVar.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(round, 1073741824));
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
        dha dhaVar = this.b;
        if (dhaVar == null) {
            return;
        }
        try {
            int v0 = l8c.v0(null, l8c.Ej, false);
            if (v0 != this.K) {
                this.K = v0;
                dhaVar.setOuterColor(v0);
            }
            invalidate();
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }
}
