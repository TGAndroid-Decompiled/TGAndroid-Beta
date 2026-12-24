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
public final class k1c extends FrameLayout implements h0c {
    public ValueAnimator E;
    public final Paint F;
    public final Paint G;
    public int H;
    public final ThemeActivity I;
    public final p3c a;
    public final q9a b;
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

    public k1c(ThemeActivity themeActivity, Context context) {
        super(context);
        tr5 tr5Var;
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
        q9a q9aVar = new q9a(context);
        this.b = q9aVar;
        q9aVar.setReportChanges(true);
        q9aVar.setSeparatorsCount(19);
        q9aVar.setDelegate(new hm8(this, (byte) 25));
        q9aVar.setImportantForAccessibility(2);
        addView(q9aVar, o6f.d(-1, 38.0f, 51, 5.0f, 5.0f, 39.0f, 0.0f));
        tr5Var = ((e) themeActivity).parentLayout;
        p3c p3cVar = new p3c(context, tr5Var, 0);
        this.a = p3cVar;
        p3cVar.setImportantForAccessibility(4);
        addView(p3cVar, o6f.d(-1, -2.0f, 51, 0.0f, 53.0f, 0.0f, 0.0f));
    }

    public final void a(float f, kx0 kx0Var) {
        final k1c k1cVar;
        final kx0 kx0Var2;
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
        p3c p3cVar = this.a;
        if (valueAnimator2 != null) {
            this.h = null;
            valueAnimator2.cancel();
            if (p3cVar.G != null) {
                p3cVar.G = null;
                gf0 gf0Var = p3cVar.b;
                if (gf0Var != null) {
                    gf0Var.dispose();
                    p3cVar.b = null;
                }
                p3cVar.d = null;
                p3cVar.h = false;
                p3cVar.invalidate();
            }
            if (this.w >= 0) {
                this.w = -1;
                requestLayout();
            }
        }
        Activity parentActivity = this.I.getParentActivity();
        int width = p3cVar.getWidth();
        final int height = p3cVar.getHeight();
        int i = Build.VERSION.SDK_INT;
        if (i >= 29 && isHardwareAccelerated() && width > 0 && height > 0 && hqa.o() != 0 && pk7.e1().getBoolean("view_animations", true)) {
            p3cVar.getLocationInWindow(new int[2]);
            float f2 = f - iArr[0];
            if (p3cVar.G != null) {
                p3cVar.G = null;
                gf0 gf0Var2 = p3cVar.b;
                if (gf0Var2 != null) {
                    gf0Var2.dispose();
                    p3cVar.b = null;
                }
                p3cVar.d = null;
                p3cVar.h = false;
                p3cVar.invalidate();
            }
            if (i >= 29 && p3cVar.isHardwareAccelerated() && p3cVar.getWidth() > 0) {
                o3c o3cVar = new o3c(p3cVar);
                o3cVar.c = f2;
                int i2 = 0;
                boolean z = false;
                while (true) {
                    yd2[] yd2VarArr = o3cVar.q.r;
                    if (i2 >= yd2VarArr.length) {
                        break;
                    }
                    yd2 yd2Var = yd2VarArr[i2];
                    if (yd2Var != null && yd2Var.N6 != null && yd2Var.getMessageObject() != null && yd2Var.getWidth() > 0 && yd2Var.Q1(false) != null) {
                        n3c n3cVar = new n3c(o3cVar);
                        o3cVar.d[i2] = n3cVar;
                        n3cVar.a(yd2Var);
                        o3cVar.e[i2] = new n3c(o3cVar);
                        z = true;
                    }
                    i2++;
                }
                int i3 = Build.VERSION.SDK_INT;
                if (i3 >= 33) {
                    o3cVar.j = gc.f();
                    Paint paint = new Paint();
                    o3cVar.k = paint;
                    paint.setShader(o3cVar.j);
                    o3cVar.k.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
                    Paint paint2 = new Paint();
                    o3cVar.l = paint2;
                    paint2.setShader(o3cVar.j);
                }
                if (!z) {
                    i = i3;
                } else {
                    p3cVar.G = o3cVar;
                    this.w = height;
                    this.x = 0.0f;
                    kx0Var.run();
                    b();
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    this.h = ofFloat;
                    ofFloat.setDuration(500L);
                    this.h.setInterpolator(re7.M);
                    this.h.addUpdateListener(new i1c(this, (byte) 0));
                    this.h.addListener(new j1c(this, (byte) 1));
                    this.h.start();
                    return;
                }
            }
        }
        if (i >= 26 && parentActivity != null && parentActivity.getWindow() != null && isAttachedToWindow() && width > 0 && height > 0 && pk7.e1().getBoolean("view_animations", true)) {
            int[] iArr2 = new int[2];
            p3cVar.getLocationInWindow(iArr2);
            View decorView = parentActivity.getWindow().getDecorView();
            int i4 = iArr2[0];
            int i5 = iArr2[1];
            Rect rect = new Rect(i4, i5, width + i4, i5 + height);
            if (!rect.intersect(0, 0, decorView.getWidth(), decorView.getHeight())) {
                kx0Var.run();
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
                k1cVar = this;
                kx0Var2 = kx0Var;
            } catch (Exception e) {
                e = e;
                k1cVar = this;
                kx0Var2 = kx0Var;
            }
            try {
                PixelCopy.request(parentActivity.getWindow(), rect, createBitmap, new PixelCopy.OnPixelCopyFinishedListener() {
                    @Override
                    public final void onPixelCopyFinished(int i10) {
                        k1c k1cVar2 = k1c.this;
                        Bitmap bitmap2 = createBitmap;
                        Rect rect3 = rect2;
                        int i11 = height;
                        kx0 kx0Var3 = kx0Var2;
                        if (i10 == 0 && k1cVar2.isAttachedToWindow()) {
                            k1cVar2.n = bitmap2;
                            k1cVar2.r.set(rect3);
                            k1cVar2.y = p0c.v0(null, p0c.oa, false);
                            k1cVar2.w = i11;
                            k1cVar2.x = 0.0f;
                            k1cVar2.a.n = true;
                            k1cVar2.s = 0.0f;
                            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                            k1cVar2.E = ofFloat2;
                            ofFloat2.setDuration(420L);
                            k1cVar2.E.setInterpolator(re7.M);
                            k1cVar2.E.addUpdateListener(new i1c(k1cVar2, (byte) 1));
                            k1cVar2.E.addListener(new j1c(k1cVar2, (byte) 0));
                            k1cVar2.E.start();
                        } else {
                            bitmap2.recycle();
                        }
                        kx0Var3.run();
                        k1cVar2.b();
                    }
                }, new Handler(Looper.getMainLooper()));
                return;
            } catch (Exception e2) {
                e = e2;
                zf4.g(e, true);
                createBitmap.recycle();
                kx0Var2.run();
                k1cVar.b();
                return;
            }
        }
        kx0Var.run();
        b();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(p0c.Ej));
    }

    public final void b() {
        yd2[] cells;
        p3c p3cVar = this.a;
        for (yd2 yd2Var : p3cVar.getCells()) {
            yd2Var.getMessageObject().S1 = false;
            yd2Var.K1();
            yd2Var.requestLayout();
        }
        p3cVar.invalidate();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        super.dispatchDraw(canvas);
        if (this.n != null) {
            p3c p3cVar = this.a;
            float height = p3cVar.getHeight();
            int i = (int) ((1.0f - this.s) * 255.0f);
            if (i <= 0) {
                return;
            }
            canvas.save();
            canvas.clipRect(p3cVar.getLeft(), p3cVar.getTop(), p3cVar.getRight(), p3cVar.getTop() + height);
            int left = p3cVar.getLeft();
            Rect rect = this.r;
            canvas.translate(left + rect.left, p3cVar.getTop() + rect.top);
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
            p3c p3cVar = this.a;
            if (p3cVar.G != null) {
                p3cVar.G = null;
                gf0 gf0Var = p3cVar.b;
                if (gf0Var != null) {
                    gf0Var.dispose();
                    p3cVar.b = null;
                }
                p3cVar.d = null;
                p3cVar.h = false;
                p3cVar.invalidate();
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
        int v0 = p0c.v0(null, p0c.C6, false);
        TextPaint textPaint = this.e;
        textPaint.setColor(v0);
        canvas.drawText(String.valueOf(hqa.T0), getMeasuredWidth() - bm.M(39.0f), bm.M(28.0f), textPaint);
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
            int i3 = hqa.T0;
            byte b = this.c;
            this.b.setProgress((i3 - b) / (this.d - b));
            this.f = size;
        }
        if (this.w >= 0) {
            p3c p3cVar = this.a;
            int measuredHeight = p3cVar.getMeasuredHeight();
            int round = Math.round(bm.Y1(this.x, this.w, measuredHeight));
            if (round != measuredHeight) {
                p3cVar.measure(View.MeasureSpec.makeMeasureSpec(p3cVar.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(round, 1073741824));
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
        q9a q9aVar = this.b;
        if (q9aVar == null) {
            return;
        }
        try {
            int v0 = p0c.v0(null, p0c.Ej, false);
            if (v0 != this.H) {
                this.H = v0;
                q9aVar.setOuterColor(v0);
            }
            invalidate();
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }
}
