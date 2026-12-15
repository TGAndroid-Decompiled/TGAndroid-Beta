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
public final class bzb extends FrameLayout implements zxb {
    public ValueAnimator E;
    public final Paint F;
    public final Paint G;
    public int H;
    public final ThemeActivity I;
    public final f1c a;
    public final v7a b;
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

    public bzb(ThemeActivity themeActivity, Context context) {
        super(context);
        ir5 ir5Var;
        this.I = themeActivity;
        this.c = (byte) 12;
        this.d = (byte) 30;
        this.r = new Rect();
        this.w = -1;
        this.F = new Paint(2);
        this.G = new Paint();
        setWillNotDraw(false);
        TextPaint textPaint = new TextPaint(1);
        this.e = textPaint;
        textPaint.setTextSize(bm.M(16.0f));
        v7a v7aVar = new v7a(context);
        this.b = v7aVar;
        v7aVar.setReportChanges(true);
        v7aVar.setSeparatorsCount(19);
        v7aVar.setDelegate(new lv8(this, (byte) 22));
        v7aVar.setImportantForAccessibility(2);
        addView(v7aVar, l3f.d(-1, 38.0f, 51, 5.0f, 5.0f, 39.0f, 0.0f));
        ir5Var = ((e) themeActivity).parentLayout;
        f1c f1cVar = new f1c(context, ir5Var, 0);
        this.a = f1cVar;
        f1cVar.setImportantForAccessibility(4);
        addView(f1cVar, l3f.d(-1, -2.0f, 51, 0.0f, 53.0f, 0.0f, 0.0f));
    }

    public final void a(float f, ox0 ox0Var) {
        final bzb bzbVar;
        final ox0 ox0Var2;
        int[] iArr;
        ValueAnimator valueAnimator = this.E;
        if (valueAnimator != null) {
            this.E = null;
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
        f1c f1cVar = this.a;
        if (valueAnimator2 != null) {
            this.h = null;
            valueAnimator2.cancel();
            if (f1cVar.G != null) {
                f1cVar.G = null;
                gf0 gf0Var = f1cVar.b;
                if (gf0Var != null) {
                    gf0Var.dispose();
                    f1cVar.b = null;
                }
                f1cVar.d = null;
                f1cVar.h = false;
                f1cVar.invalidate();
            }
            if (this.w >= 0) {
                this.w = -1;
                requestLayout();
            }
        }
        Activity parentActivity = this.I.getParentActivity();
        int width = f1cVar.getWidth();
        final int height = f1cVar.getHeight();
        int i = Build.VERSION.SDK_INT;
        if (i >= 29 && isHardwareAccelerated() && width > 0 && height > 0 && joa.o() != 0 && oj7.e1().getBoolean("view_animations", true)) {
            f1cVar.getLocationInWindow(new int[2]);
            float f2 = f - iArr[0];
            if (f1cVar.G != null) {
                f1cVar.G = null;
                gf0 gf0Var2 = f1cVar.b;
                if (gf0Var2 != null) {
                    gf0Var2.dispose();
                    f1cVar.b = null;
                }
                f1cVar.d = null;
                f1cVar.h = false;
                f1cVar.invalidate();
            }
            if (i >= 29 && f1cVar.isHardwareAccelerated() && f1cVar.getWidth() > 0) {
                e1c e1cVar = new e1c(f1cVar);
                e1cVar.c = f2;
                int i2 = 0;
                boolean z = false;
                while (true) {
                    yd2[] yd2VarArr = e1cVar.m.r;
                    if (i2 >= yd2VarArr.length) {
                        break;
                    }
                    yd2 yd2Var = yd2VarArr[i2];
                    if (yd2Var != null && yd2Var.N6 != null && yd2Var.getMessageObject() != null && yd2Var.getWidth() > 0 && yd2Var.N1(false) != null) {
                        d1c d1cVar = new d1c(e1cVar);
                        e1cVar.d[i2] = d1cVar;
                        d1cVar.a(yd2Var);
                        e1cVar.e[i2] = new d1c(e1cVar);
                        z = true;
                    }
                    i2++;
                }
                int i3 = Build.VERSION.SDK_INT;
                if (i3 >= 33) {
                    e1cVar.j = gc.f();
                    Paint paint = new Paint();
                    e1cVar.k = paint;
                    paint.setShader(e1cVar.j);
                    e1cVar.k.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
                    Paint paint2 = new Paint();
                    e1cVar.l = paint2;
                    paint2.setShader(e1cVar.j);
                }
                if (!z) {
                    i = i3;
                } else {
                    f1cVar.G = e1cVar;
                    this.w = height;
                    this.x = 0.0f;
                    ox0Var.run();
                    b();
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    this.h = ofFloat;
                    ofFloat.setDuration(500L);
                    this.h.setInterpolator(qd7.M);
                    this.h.addUpdateListener(new zyb(this, (byte) 0));
                    this.h.addListener(new azb(this, (byte) 1));
                    this.h.start();
                    return;
                }
            }
        }
        if (i >= 26 && parentActivity != null && parentActivity.getWindow() != null && isAttachedToWindow() && width > 0 && height > 0 && oj7.e1().getBoolean("view_animations", true)) {
            int[] iArr2 = new int[2];
            f1cVar.getLocationInWindow(iArr2);
            View decorView = parentActivity.getWindow().getDecorView();
            int i4 = iArr2[0];
            int i5 = iArr2[1];
            Rect rect = new Rect(i4, i5, width + i4, i5 + height);
            if (!rect.intersect(0, 0, decorView.getWidth(), decorView.getHeight())) {
                ox0Var.run();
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
                bzbVar = this;
                ox0Var2 = ox0Var;
            } catch (Exception e) {
                e = e;
                bzbVar = this;
                ox0Var2 = ox0Var;
            }
            try {
                PixelCopy.request(parentActivity.getWindow(), rect, createBitmap, new PixelCopy.OnPixelCopyFinishedListener() {
                    @Override
                    public final void onPixelCopyFinished(int i10) {
                        bzb bzbVar2 = bzb.this;
                        Bitmap bitmap2 = createBitmap;
                        Rect rect3 = rect2;
                        int i11 = height;
                        ox0 ox0Var3 = ox0Var2;
                        if (i10 == 0 && bzbVar2.isAttachedToWindow()) {
                            bzbVar2.n = bitmap2;
                            bzbVar2.r.set(rect3);
                            bzbVar2.y = gyb.v0(null, gyb.oa, false);
                            bzbVar2.w = i11;
                            bzbVar2.x = 0.0f;
                            bzbVar2.a.n = true;
                            bzbVar2.s = 0.0f;
                            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                            bzbVar2.E = ofFloat2;
                            ofFloat2.setDuration(420L);
                            bzbVar2.E.setInterpolator(qd7.M);
                            bzbVar2.E.addUpdateListener(new zyb(bzbVar2, (byte) 1));
                            bzbVar2.E.addListener(new azb(bzbVar2, (byte) 0));
                            bzbVar2.E.start();
                        } else {
                            bitmap2.recycle();
                        }
                        ox0Var3.run();
                        bzbVar2.b();
                    }
                }, new Handler(Looper.getMainLooper()));
                return;
            } catch (Exception e2) {
                e = e2;
                cg4.g(e, true);
                createBitmap.recycle();
                ox0Var2.run();
                bzbVar.b();
                return;
            }
        }
        ox0Var.run();
        b();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(gyb.Ej));
    }

    public final void b() {
        yd2[] cells;
        f1c f1cVar = this.a;
        for (yd2 yd2Var : f1cVar.getCells()) {
            yd2Var.getMessageObject().S1 = false;
            yd2Var.I1();
            yd2Var.requestLayout();
        }
        f1cVar.invalidate();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        super.dispatchDraw(canvas);
        if (this.n != null) {
            f1c f1cVar = this.a;
            float height = f1cVar.getHeight();
            int i = (int) ((1.0f - this.s) * 255.0f);
            if (i <= 0) {
                return;
            }
            canvas.save();
            canvas.clipRect(f1cVar.getLeft(), f1cVar.getTop(), f1cVar.getRight(), f1cVar.getTop() + height);
            int left = f1cVar.getLeft();
            Rect rect = this.r;
            canvas.translate(left + rect.left, f1cVar.getTop() + rect.top);
            Paint paint = this.F;
            paint.setAlpha(i);
            canvas.drawBitmap(this.n, 0.0f, 0.0f, paint);
            int height2 = this.n.getHeight();
            if (rect.top + height2 < height) {
                int i2 = this.y;
                Paint paint2 = this.G;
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
            f1c f1cVar = this.a;
            if (f1cVar.G != null) {
                f1cVar.G = null;
                gf0 gf0Var = f1cVar.b;
                if (gf0Var != null) {
                    gf0Var.dispose();
                    f1cVar.b = null;
                }
                f1cVar.d = null;
                f1cVar.h = false;
                f1cVar.invalidate();
            }
            if (this.w >= 0) {
                this.w = -1;
                requestLayout();
            }
        }
        ValueAnimator valueAnimator2 = this.E;
        if (valueAnimator2 != null) {
            this.E = null;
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
        int v0 = gyb.v0(null, gyb.C6, false);
        TextPaint textPaint = this.e;
        textPaint.setColor(v0);
        canvas.drawText(String.valueOf(joa.S0), getMeasuredWidth() - bm.M(39.0f), bm.M(28.0f), textPaint);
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
            int i3 = joa.S0;
            byte b = this.c;
            this.b.setProgress((i3 - b) / (this.d - b));
            this.f = size;
        }
        if (this.w >= 0) {
            f1c f1cVar = this.a;
            int measuredHeight = f1cVar.getMeasuredHeight();
            int round = Math.round(bm.X1(this.x, this.w, measuredHeight));
            if (round != measuredHeight) {
                f1cVar.measure(View.MeasureSpec.makeMeasureSpec(f1cVar.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(round, 1073741824));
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
        v7a v7aVar = this.b;
        if (v7aVar == null) {
            return;
        }
        try {
            int v0 = gyb.v0(null, gyb.Ej, false);
            if (v0 != this.H) {
                this.H = v0;
                v7aVar.setOuterColor(v0);
            }
            invalidate();
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }
}
