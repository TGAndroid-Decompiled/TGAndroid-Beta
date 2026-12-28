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
public final class vje extends FrameLayout implements tie {
    public ValueAnimator H;
    public final Paint I;
    public final Paint J;
    public int K;
    public final ThemeActivity L;
    public final ule a;
    public final a7a b;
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

    public vje(ThemeActivity themeActivity, Context context) {
        super(context);
        jr5 jr5Var;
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
        a7a a7aVar = new a7a(context);
        this.b = a7aVar;
        a7aVar.setReportChanges(true);
        a7aVar.setSeparatorsCount(19);
        a7aVar.setDelegate(new ph8(this, (byte) 25));
        a7aVar.setImportantForAccessibility(2);
        addView(a7aVar, nqh.d(-1, 38.0f, 51, 5.0f, 5.0f, 39.0f, 0.0f));
        jr5Var = ((e) themeActivity).parentLayout;
        ule uleVar = new ule(context, jr5Var, 0);
        this.a = uleVar;
        uleVar.setImportantForAccessibility(4);
        addView(uleVar, nqh.d(-1, -2.0f, 51, 0.0f, 53.0f, 0.0f, 0.0f));
    }

    public final void a(float f, wx0 wx0Var) {
        final vje vjeVar;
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
        ule uleVar = this.a;
        if (valueAnimator2 != null) {
            this.h = null;
            valueAnimator2.cancel();
            if (uleVar.J != null) {
                uleVar.J = null;
                vf0 vf0Var = uleVar.b;
                if (vf0Var != null) {
                    vf0Var.dispose();
                    uleVar.b = null;
                }
                uleVar.d = null;
                uleVar.h = false;
                uleVar.invalidate();
            }
            if (this.w >= 0) {
                this.w = -1;
                requestLayout();
            }
        }
        Activity parentActivity = this.L.getParentActivity();
        int width = uleVar.getWidth();
        final int height = uleVar.getHeight();
        int i = Build.VERSION.SDK_INT;
        if (i >= 29 && isHardwareAccelerated() && width > 0 && height > 0 && fna.o() != 0 && gj7.g1().getBoolean("view_animations", true)) {
            uleVar.getLocationInWindow(new int[2]);
            float f2 = f - iArr[0];
            if (uleVar.J != null) {
                uleVar.J = null;
                vf0 vf0Var2 = uleVar.b;
                if (vf0Var2 != null) {
                    vf0Var2.dispose();
                    uleVar.b = null;
                }
                uleVar.d = null;
                uleVar.h = false;
                uleVar.invalidate();
            }
            if (i >= 29 && uleVar.isHardwareAccelerated() && uleVar.getWidth() > 0) {
                tle tleVar = new tle(uleVar);
                tleVar.c = f2;
                int i2 = 0;
                boolean z = false;
                while (true) {
                    od2[] od2VarArr = tleVar.q.r;
                    if (i2 >= od2VarArr.length) {
                        break;
                    }
                    od2 od2Var = od2VarArr[i2];
                    if (od2Var != null && od2Var.Q6 != null && od2Var.getMessageObject() != null && od2Var.getWidth() > 0 && od2Var.S1(false) != null) {
                        sle sleVar = new sle(tleVar);
                        tleVar.d[i2] = sleVar;
                        sleVar.a(od2Var);
                        tleVar.e[i2] = new sle(tleVar);
                        z = true;
                    }
                    i2++;
                }
                int i3 = Build.VERSION.SDK_INT;
                if (i3 >= 33) {
                    tleVar.j = ed.f();
                    Paint paint = new Paint();
                    tleVar.k = paint;
                    paint.setShader(tleVar.j);
                    tleVar.k.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
                    Paint paint2 = new Paint();
                    tleVar.l = paint2;
                    paint2.setShader(tleVar.j);
                }
                if (!z) {
                    i = i3;
                } else {
                    uleVar.J = tleVar;
                    this.w = height;
                    this.x = 0.0f;
                    wx0Var.run();
                    b();
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    this.h = ofFloat;
                    ofFloat.setDuration(500L);
                    this.h.setInterpolator(fd7.O);
                    this.h.addUpdateListener(new tje(this, (byte) 0));
                    this.h.addListener(new uje(this, (byte) 1));
                    this.h.start();
                    return;
                }
            }
        }
        if (i >= 26 && parentActivity != null && parentActivity.getWindow() != null && isAttachedToWindow() && width > 0 && height > 0 && gj7.g1().getBoolean("view_animations", true)) {
            int[] iArr2 = new int[2];
            uleVar.getLocationInWindow(iArr2);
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
                vjeVar = this;
                wx0Var2 = wx0Var;
            } catch (Exception e) {
                e = e;
                vjeVar = this;
                wx0Var2 = wx0Var;
            }
            try {
                PixelCopy.request(parentActivity.getWindow(), rect, createBitmap, new PixelCopy.OnPixelCopyFinishedListener() {
                    @Override
                    public final void onPixelCopyFinished(int i10) {
                        vje vjeVar2 = vje.this;
                        Bitmap bitmap2 = createBitmap;
                        Rect rect3 = rect2;
                        int i11 = height;
                        wx0 wx0Var3 = wx0Var2;
                        if (i10 == 0 && vjeVar2.isAttachedToWindow()) {
                            vjeVar2.n = bitmap2;
                            vjeVar2.r.set(rect3);
                            vjeVar2.y = aje.v0(null, aje.oa, false);
                            vjeVar2.w = i11;
                            vjeVar2.x = 0.0f;
                            vjeVar2.a.n = true;
                            vjeVar2.s = 0.0f;
                            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                            vjeVar2.H = ofFloat2;
                            ofFloat2.setDuration(420L);
                            vjeVar2.H.setInterpolator(fd7.O);
                            vjeVar2.H.addUpdateListener(new tje(vjeVar2, (byte) 1));
                            vjeVar2.H.addListener(new uje(vjeVar2, (byte) 0));
                            vjeVar2.H.start();
                        } else {
                            bitmap2.recycle();
                        }
                        wx0Var3.run();
                        vjeVar2.b();
                    }
                }, new Handler(Looper.getMainLooper()));
                return;
            } catch (Exception e2) {
                e = e2;
                tg4.g(e, true);
                createBitmap.recycle();
                wx0Var2.run();
                vjeVar.b();
                return;
            }
        }
        wx0Var.run();
        b();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(aje.Ej));
    }

    public final void b() {
        od2[] cells;
        ule uleVar = this.a;
        for (od2 od2Var : uleVar.getCells()) {
            od2Var.getMessageObject().S1 = false;
            od2Var.N1();
            od2Var.requestLayout();
        }
        uleVar.invalidate();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        super.dispatchDraw(canvas);
        if (this.n != null) {
            ule uleVar = this.a;
            float height = uleVar.getHeight();
            int i = (int) ((1.0f - this.s) * 255.0f);
            if (i <= 0) {
                return;
            }
            canvas.save();
            canvas.clipRect(uleVar.getLeft(), uleVar.getTop(), uleVar.getRight(), uleVar.getTop() + height);
            int left = uleVar.getLeft();
            Rect rect = this.r;
            canvas.translate(left + rect.left, uleVar.getTop() + rect.top);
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
            ule uleVar = this.a;
            if (uleVar.J != null) {
                uleVar.J = null;
                vf0 vf0Var = uleVar.b;
                if (vf0Var != null) {
                    vf0Var.dispose();
                    uleVar.b = null;
                }
                uleVar.d = null;
                uleVar.h = false;
                uleVar.invalidate();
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
        int v0 = aje.v0(null, aje.C6, false);
        TextPaint textPaint = this.e;
        textPaint.setColor(v0);
        canvas.drawText(String.valueOf(fna.S0), getMeasuredWidth() - nm.M(39.0f), nm.M(28.0f), textPaint);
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
            int i3 = fna.S0;
            byte b = this.c;
            this.b.setProgress((i3 - b) / (this.d - b));
            this.f = size;
        }
        if (this.w >= 0) {
            ule uleVar = this.a;
            int measuredHeight = uleVar.getMeasuredHeight();
            int round = Math.round(nm.Y1(this.x, this.w, measuredHeight));
            if (round != measuredHeight) {
                uleVar.measure(View.MeasureSpec.makeMeasureSpec(uleVar.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(round, 1073741824));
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
        a7a a7aVar = this.b;
        if (a7aVar == null) {
            return;
        }
        try {
            int v0 = aje.v0(null, aje.Ej, false);
            if (v0 != this.K) {
                this.K = v0;
                a7aVar.setOuterColor(v0);
            }
            invalidate();
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }
}
