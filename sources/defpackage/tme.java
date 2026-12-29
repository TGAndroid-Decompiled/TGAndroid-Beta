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
public final class tme extends FrameLayout implements rle {
    public ValueAnimator H;
    public final Paint I;
    public final Paint J;
    public int K;
    public final ThemeActivity L;
    public final toe a;
    public final w8a b;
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

    public tme(ThemeActivity themeActivity, Context context) {
        super(context);
        lr5 lr5Var;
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
        textPaint.setTextSize(nm.M(16.0f));
        w8a w8aVar = new w8a(context);
        this.b = w8aVar;
        w8aVar.setReportChanges(true);
        w8aVar.setSeparatorsCount(19);
        w8aVar.setDelegate(new hj8(this, (byte) 25));
        w8aVar.setImportantForAccessibility(2);
        addView(w8aVar, euh.d(-1, 38.0f, 51, 5.0f, 5.0f, 39.0f, 0.0f));
        lr5Var = ((e) themeActivity).parentLayout;
        toe toeVar = new toe(context, lr5Var, 0);
        this.a = toeVar;
        toeVar.setImportantForAccessibility(4);
        addView(toeVar, euh.d(-1, -2.0f, 51, 0.0f, 53.0f, 0.0f, 0.0f));
    }

    public final void a(float f, wx0 wx0Var) {
        final tme tmeVar;
        final wx0 wx0Var2;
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
        toe toeVar = this.a;
        if (valueAnimator2 != null) {
            this.h = null;
            valueAnimator2.cancel();
            if (toeVar.J != null) {
                toeVar.J = null;
                vf0 vf0Var = toeVar.b;
                if (vf0Var != null) {
                    vf0Var.dispose();
                    toeVar.b = null;
                }
                toeVar.d = null;
                toeVar.h = false;
                toeVar.invalidate();
            }
            if (this.w >= 0) {
                this.w = -1;
                requestLayout();
            }
        }
        Activity parentActivity = this.L.getParentActivity();
        int width = toeVar.getWidth();
        final int height = toeVar.getHeight();
        int i = Build.VERSION.SDK_INT;
        if (i >= 29 && isHardwareAccelerated() && width > 0 && height > 0 && apa.o() != 0 && mk7.g1().getBoolean("view_animations", true)) {
            toeVar.getLocationInWindow(new int[2]);
            float f2 = f - iArr[0];
            if (toeVar.J != null) {
                toeVar.J = null;
                vf0 vf0Var2 = toeVar.b;
                if (vf0Var2 != null) {
                    vf0Var2.dispose();
                    toeVar.b = null;
                }
                toeVar.d = null;
                toeVar.h = false;
                toeVar.invalidate();
            }
            if (i >= 29 && toeVar.isHardwareAccelerated() && toeVar.getWidth() > 0) {
                soe soeVar = new soe(toeVar);
                soeVar.c = f2;
                int i2 = 0;
                boolean z = false;
                while (true) {
                    pd2[] pd2VarArr = soeVar.q.r;
                    if (i2 >= pd2VarArr.length) {
                        break;
                    }
                    pd2 pd2Var = pd2VarArr[i2];
                    if (pd2Var != null && pd2Var.Q6 != null && pd2Var.getMessageObject() != null && pd2Var.getWidth() > 0 && pd2Var.U1(false) != null) {
                        roe roeVar = new roe(soeVar);
                        soeVar.d[i2] = roeVar;
                        roeVar.a(pd2Var);
                        soeVar.e[i2] = new roe(soeVar);
                        z = true;
                    }
                    i2++;
                }
                int i3 = Build.VERSION.SDK_INT;
                if (i3 >= 33) {
                    soeVar.j = ed.f();
                    Paint paint = new Paint();
                    soeVar.k = paint;
                    paint.setShader(soeVar.j);
                    soeVar.k.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
                    Paint paint2 = new Paint();
                    soeVar.l = paint2;
                    paint2.setShader(soeVar.j);
                }
                if (!z) {
                    i = i3;
                } else {
                    toeVar.J = soeVar;
                    this.w = height;
                    this.x = 0.0f;
                    wx0Var.run();
                    b();
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    this.h = ofFloat;
                    ofFloat.setDuration(500L);
                    this.h.setInterpolator(le7.O);
                    this.h.addUpdateListener(new rme(this, (byte) 0));
                    this.h.addListener(new sme(this, (byte) 1));
                    this.h.start();
                    return;
                }
            }
        }
        if (i >= 26 && parentActivity != null && parentActivity.getWindow() != null && isAttachedToWindow() && width > 0 && height > 0 && mk7.g1().getBoolean("view_animations", true)) {
            int[] iArr2 = new int[2];
            toeVar.getLocationInWindow(iArr2);
            View decorView = parentActivity.getWindow().getDecorView();
            int i4 = iArr2[0];
            int i5 = iArr2[1];
            Rect rect = new Rect(i4, i5, width + i4, i5 + height);
            if (!rect.intersect(0, 0, decorView.getWidth(), decorView.getHeight())) {
                wx0Var.run();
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
                tmeVar = this;
                wx0Var2 = wx0Var;
            } catch (Exception e) {
                e = e;
                tmeVar = this;
                wx0Var2 = wx0Var;
            }
            try {
                PixelCopy.request(parentActivity.getWindow(), rect, createBitmap, new PixelCopy.OnPixelCopyFinishedListener() {
                    @Override
                    public final void onPixelCopyFinished(int i10) {
                        tme tmeVar2 = tme.this;
                        Bitmap bitmap2 = createBitmap;
                        Rect rect3 = rect2;
                        int i11 = height;
                        wx0 wx0Var3 = wx0Var2;
                        if (i10 == 0 && tmeVar2.isAttachedToWindow()) {
                            tmeVar2.n = bitmap2;
                            tmeVar2.r.set(rect3);
                            tmeVar2.y = yle.v0(null, yle.oa, false);
                            tmeVar2.w = i11;
                            tmeVar2.x = 0.0f;
                            tmeVar2.a.n = true;
                            tmeVar2.s = 0.0f;
                            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                            tmeVar2.H = ofFloat2;
                            ofFloat2.setDuration(420L);
                            tmeVar2.H.setInterpolator(le7.O);
                            tmeVar2.H.addUpdateListener(new rme(tmeVar2, (byte) 1));
                            tmeVar2.H.addListener(new sme(tmeVar2, (byte) 0));
                            tmeVar2.H.start();
                        } else {
                            bitmap2.recycle();
                        }
                        wx0Var3.run();
                        tmeVar2.b();
                    }
                }, new Handler(Looper.getMainLooper()));
                return;
            } catch (Exception e2) {
                e = e2;
                ug4.g(e, true);
                createBitmap.recycle();
                wx0Var2.run();
                tmeVar.b();
                return;
            }
        }
        wx0Var.run();
        b();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(yle.Ej));
    }

    public final void b() {
        pd2[] cells;
        toe toeVar = this.a;
        for (pd2 pd2Var : toeVar.getCells()) {
            pd2Var.getMessageObject().S1 = false;
            pd2Var.P1();
            pd2Var.requestLayout();
        }
        toeVar.invalidate();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        super.dispatchDraw(canvas);
        if (this.n != null) {
            toe toeVar = this.a;
            float height = toeVar.getHeight();
            int i = (int) ((1.0f - this.s) * 255.0f);
            if (i <= 0) {
                return;
            }
            canvas.save();
            canvas.clipRect(toeVar.getLeft(), toeVar.getTop(), toeVar.getRight(), toeVar.getTop() + height);
            int left = toeVar.getLeft();
            Rect rect = this.r;
            canvas.translate(left + rect.left, toeVar.getTop() + rect.top);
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
            toe toeVar = this.a;
            if (toeVar.J != null) {
                toeVar.J = null;
                vf0 vf0Var = toeVar.b;
                if (vf0Var != null) {
                    vf0Var.dispose();
                    toeVar.b = null;
                }
                toeVar.d = null;
                toeVar.h = false;
                toeVar.invalidate();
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
        int v0 = yle.v0(null, yle.C6, false);
        TextPaint textPaint = this.e;
        textPaint.setColor(v0);
        canvas.drawText(String.valueOf(apa.S0), getMeasuredWidth() - nm.M(39.0f), nm.M(28.0f), textPaint);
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
            int i3 = apa.S0;
            byte b = this.c;
            this.b.setProgress((i3 - b) / (this.d - b));
            this.f = size;
        }
        if (this.w >= 0) {
            toe toeVar = this.a;
            int measuredHeight = toeVar.getMeasuredHeight();
            int round = Math.round(nm.Y1(this.x, this.w, measuredHeight));
            if (round != measuredHeight) {
                toeVar.measure(View.MeasureSpec.makeMeasureSpec(toeVar.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(round, 1073741824));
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
        w8a w8aVar = this.b;
        if (w8aVar == null) {
            return;
        }
        try {
            int v0 = yle.v0(null, yle.Ej, false);
            if (v0 != this.K) {
                this.K = v0;
                w8aVar.setOuterColor(v0);
            }
            invalidate();
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }
}
