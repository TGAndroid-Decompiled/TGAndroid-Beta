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
public final class qyb extends FrameLayout implements oxb {
    public ValueAnimator E;
    public final Paint F;
    public final Paint G;
    public int H;
    public final ThemeActivity I;
    public final u0c a;
    public final p7a b;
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

    public qyb(ThemeActivity themeActivity, Context context) {
        super(context);
        dr5 dr5Var;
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
        p7a p7aVar = new p7a(context);
        this.b = p7aVar;
        p7aVar.setReportChanges(true);
        p7aVar.setSeparatorsCount(19);
        p7aVar.setDelegate(new fv8(this, (byte) 22));
        p7aVar.setImportantForAccessibility(2);
        addView(p7aVar, x2f.d(-1, 38.0f, 51, 5.0f, 5.0f, 39.0f, 0.0f));
        dr5Var = ((e) themeActivity).parentLayout;
        u0c u0cVar = new u0c(context, dr5Var, 0);
        this.a = u0cVar;
        u0cVar.setImportantForAccessibility(4);
        addView(u0cVar, x2f.d(-1, -2.0f, 51, 0.0f, 53.0f, 0.0f, 0.0f));
    }

    public final void a(float f, ox0 ox0Var) {
        final qyb qybVar;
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
        u0c u0cVar = this.a;
        if (valueAnimator2 != null) {
            this.h = null;
            valueAnimator2.cancel();
            if (u0cVar.G != null) {
                u0cVar.G = null;
                gf0 gf0Var = u0cVar.b;
                if (gf0Var != null) {
                    gf0Var.dispose();
                    u0cVar.b = null;
                }
                u0cVar.d = null;
                u0cVar.h = false;
                u0cVar.invalidate();
            }
            if (this.w >= 0) {
                this.w = -1;
                requestLayout();
            }
        }
        Activity parentActivity = this.I.getParentActivity();
        int width = u0cVar.getWidth();
        final int height = u0cVar.getHeight();
        int i = Build.VERSION.SDK_INT;
        if (i >= 29 && isHardwareAccelerated() && width > 0 && height > 0 && doa.o() != 0 && ij7.e1().getBoolean("view_animations", true)) {
            u0cVar.getLocationInWindow(new int[2]);
            float f2 = f - iArr[0];
            if (u0cVar.G != null) {
                u0cVar.G = null;
                gf0 gf0Var2 = u0cVar.b;
                if (gf0Var2 != null) {
                    gf0Var2.dispose();
                    u0cVar.b = null;
                }
                u0cVar.d = null;
                u0cVar.h = false;
                u0cVar.invalidate();
            }
            if (i >= 29 && u0cVar.isHardwareAccelerated() && u0cVar.getWidth() > 0) {
                t0c t0cVar = new t0c(u0cVar);
                t0cVar.c = f2;
                int i2 = 0;
                boolean z = false;
                while (true) {
                    yd2[] yd2VarArr = t0cVar.m.r;
                    if (i2 >= yd2VarArr.length) {
                        break;
                    }
                    yd2 yd2Var = yd2VarArr[i2];
                    if (yd2Var != null && yd2Var.N6 != null && yd2Var.getMessageObject() != null && yd2Var.getWidth() > 0 && yd2Var.N1(false) != null) {
                        s0c s0cVar = new s0c(t0cVar);
                        t0cVar.d[i2] = s0cVar;
                        s0cVar.a(yd2Var);
                        t0cVar.e[i2] = new s0c(t0cVar);
                        z = true;
                    }
                    i2++;
                }
                int i3 = Build.VERSION.SDK_INT;
                if (i3 >= 33) {
                    t0cVar.j = gc.f();
                    Paint paint = new Paint();
                    t0cVar.k = paint;
                    paint.setShader(t0cVar.j);
                    t0cVar.k.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
                    Paint paint2 = new Paint();
                    t0cVar.l = paint2;
                    paint2.setShader(t0cVar.j);
                }
                if (!z) {
                    i = i3;
                } else {
                    u0cVar.G = t0cVar;
                    this.w = height;
                    this.x = 0.0f;
                    ox0Var.run();
                    b();
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    this.h = ofFloat;
                    ofFloat.setDuration(500L);
                    this.h.setInterpolator(kd7.M);
                    this.h.addUpdateListener(new oyb(this, (byte) 0));
                    this.h.addListener(new pyb(this, (byte) 1));
                    this.h.start();
                    return;
                }
            }
        }
        if (i >= 26 && parentActivity != null && parentActivity.getWindow() != null && isAttachedToWindow() && width > 0 && height > 0 && ij7.e1().getBoolean("view_animations", true)) {
            int[] iArr2 = new int[2];
            u0cVar.getLocationInWindow(iArr2);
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
                qybVar = this;
                ox0Var2 = ox0Var;
            } catch (Exception e) {
                e = e;
                qybVar = this;
                ox0Var2 = ox0Var;
            }
            try {
                PixelCopy.request(parentActivity.getWindow(), rect, createBitmap, new PixelCopy.OnPixelCopyFinishedListener() {
                    @Override
                    public final void onPixelCopyFinished(int i10) {
                        qyb qybVar2 = qyb.this;
                        Bitmap bitmap2 = createBitmap;
                        Rect rect3 = rect2;
                        int i11 = height;
                        ox0 ox0Var3 = ox0Var2;
                        if (i10 == 0 && qybVar2.isAttachedToWindow()) {
                            qybVar2.n = bitmap2;
                            qybVar2.r.set(rect3);
                            qybVar2.y = vxb.v0(null, vxb.oa, false);
                            qybVar2.w = i11;
                            qybVar2.x = 0.0f;
                            qybVar2.a.n = true;
                            qybVar2.s = 0.0f;
                            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                            qybVar2.E = ofFloat2;
                            ofFloat2.setDuration(420L);
                            qybVar2.E.setInterpolator(kd7.M);
                            qybVar2.E.addUpdateListener(new oyb(qybVar2, (byte) 1));
                            qybVar2.E.addListener(new pyb(qybVar2, (byte) 0));
                            qybVar2.E.start();
                        } else {
                            bitmap2.recycle();
                        }
                        ox0Var3.run();
                        qybVar2.b();
                    }
                }, new Handler(Looper.getMainLooper()));
                return;
            } catch (Exception e2) {
                e = e2;
                zf4.g(e, true);
                createBitmap.recycle();
                ox0Var2.run();
                qybVar.b();
                return;
            }
        }
        ox0Var.run();
        b();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(vxb.Ej));
    }

    public final void b() {
        yd2[] cells;
        u0c u0cVar = this.a;
        for (yd2 yd2Var : u0cVar.getCells()) {
            yd2Var.getMessageObject().S1 = false;
            yd2Var.I1();
            yd2Var.requestLayout();
        }
        u0cVar.invalidate();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        super.dispatchDraw(canvas);
        if (this.n != null) {
            u0c u0cVar = this.a;
            float height = u0cVar.getHeight();
            int i = (int) ((1.0f - this.s) * 255.0f);
            if (i <= 0) {
                return;
            }
            canvas.save();
            canvas.clipRect(u0cVar.getLeft(), u0cVar.getTop(), u0cVar.getRight(), u0cVar.getTop() + height);
            int left = u0cVar.getLeft();
            Rect rect = this.r;
            canvas.translate(left + rect.left, u0cVar.getTop() + rect.top);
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
            u0c u0cVar = this.a;
            if (u0cVar.G != null) {
                u0cVar.G = null;
                gf0 gf0Var = u0cVar.b;
                if (gf0Var != null) {
                    gf0Var.dispose();
                    u0cVar.b = null;
                }
                u0cVar.d = null;
                u0cVar.h = false;
                u0cVar.invalidate();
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
        int v0 = vxb.v0(null, vxb.C6, false);
        TextPaint textPaint = this.e;
        textPaint.setColor(v0);
        canvas.drawText(String.valueOf(doa.S0), getMeasuredWidth() - bm.M(39.0f), bm.M(28.0f), textPaint);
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
            int i3 = doa.S0;
            byte b = this.c;
            this.b.setProgress((i3 - b) / (this.d - b));
            this.f = size;
        }
        if (this.w >= 0) {
            u0c u0cVar = this.a;
            int measuredHeight = u0cVar.getMeasuredHeight();
            int round = Math.round(bm.X1(this.x, this.w, measuredHeight));
            if (round != measuredHeight) {
                u0cVar.measure(View.MeasureSpec.makeMeasureSpec(u0cVar.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(round, 1073741824));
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
        p7a p7aVar = this.b;
        if (p7aVar == null) {
            return;
        }
        try {
            int v0 = vxb.v0(null, vxb.Ej, false);
            if (v0 != this.H) {
                this.H = v0;
                p7aVar.setOuterColor(v0);
            }
            invalidate();
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }
}
