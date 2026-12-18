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
public final class f7c extends FrameLayout implements c6c {
    public ValueAnimator H;
    public final Paint I;
    public final Paint J;
    public int K;
    public final ThemeActivity L;
    public final k9c a;
    public final nfa b;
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

    public f7c(ThemeActivity themeActivity, Context context) {
        super(context);
        aw5 aw5Var;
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
        textPaint.setTextSize(cm.M(16.0f));
        nfa nfaVar = new nfa(context);
        this.b = nfaVar;
        nfaVar.setReportChanges(true);
        nfaVar.setSeparatorsCount(19);
        nfaVar.setDelegate(new it8(this, (byte) 24));
        nfaVar.setImportantForAccessibility(2);
        addView(nfaVar, zdf.d(-1, 38.0f, 51, 5.0f, 5.0f, 39.0f, 0.0f));
        aw5Var = ((e) themeActivity).parentLayout;
        k9c k9cVar = new k9c(context, aw5Var, 0);
        this.a = k9cVar;
        k9cVar.setImportantForAccessibility(4);
        addView(k9cVar, zdf.d(-1, -2.0f, 51, 0.0f, 53.0f, 0.0f, 0.0f));
    }

    public final void a(float f, cy0 cy0Var) {
        final f7c f7cVar;
        final cy0 cy0Var2;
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
        k9c k9cVar = this.a;
        if (valueAnimator2 != null) {
            this.h = null;
            valueAnimator2.cancel();
            if (k9cVar.J != null) {
                k9cVar.J = null;
                rf0 rf0Var = k9cVar.b;
                if (rf0Var != null) {
                    rf0Var.dispose();
                    k9cVar.b = null;
                }
                k9cVar.d = null;
                k9cVar.h = false;
                k9cVar.invalidate();
            }
            if (this.w >= 0) {
                this.w = -1;
                requestLayout();
            }
        }
        Activity parentActivity = this.L.getParentActivity();
        int width = k9cVar.getWidth();
        final int height = k9cVar.getHeight();
        int i = Build.VERSION.SDK_INT;
        if (i >= 29 && isHardwareAccelerated() && width > 0 && height > 0 && hwa.o() != 0 && ep7.e1().getBoolean("view_animations", true)) {
            k9cVar.getLocationInWindow(new int[2]);
            float f2 = f - iArr[0];
            if (k9cVar.J != null) {
                k9cVar.J = null;
                rf0 rf0Var2 = k9cVar.b;
                if (rf0Var2 != null) {
                    rf0Var2.dispose();
                    k9cVar.b = null;
                }
                k9cVar.d = null;
                k9cVar.h = false;
                k9cVar.invalidate();
            }
            if (i >= 29 && k9cVar.isHardwareAccelerated() && k9cVar.getWidth() > 0) {
                j9c j9cVar = new j9c(k9cVar);
                j9cVar.c = f2;
                int i2 = 0;
                boolean z = false;
                while (true) {
                    bf2[] bf2VarArr = j9cVar.m.r;
                    if (i2 >= bf2VarArr.length) {
                        break;
                    }
                    bf2 bf2Var = bf2VarArr[i2];
                    if (bf2Var != null && bf2Var.Q6 != null && bf2Var.getMessageObject() != null && bf2Var.getWidth() > 0 && bf2Var.O1(false) != null) {
                        i9c i9cVar = new i9c(j9cVar);
                        j9cVar.d[i2] = i9cVar;
                        i9cVar.a(bf2Var);
                        j9cVar.e[i2] = new i9c(j9cVar);
                        z = true;
                    }
                    i2++;
                }
                int i3 = Build.VERSION.SDK_INT;
                if (i3 >= 33) {
                    j9cVar.j = gc.f();
                    Paint paint = new Paint();
                    j9cVar.k = paint;
                    paint.setShader(j9cVar.j);
                    j9cVar.k.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
                    Paint paint2 = new Paint();
                    j9cVar.l = paint2;
                    paint2.setShader(j9cVar.j);
                }
                if (!z) {
                    i = i3;
                } else {
                    k9cVar.J = j9cVar;
                    this.w = height;
                    this.x = 0.0f;
                    cy0Var.run();
                    b();
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    this.h = ofFloat;
                    ofFloat.setDuration(500L);
                    this.h.setInterpolator(gj7.P);
                    this.h.addUpdateListener(new d7c(this, (byte) 0));
                    this.h.addListener(new e7c(this, (byte) 1));
                    this.h.start();
                    return;
                }
            }
        }
        if (i >= 26 && parentActivity != null && parentActivity.getWindow() != null && isAttachedToWindow() && width > 0 && height > 0 && ep7.e1().getBoolean("view_animations", true)) {
            int[] iArr2 = new int[2];
            k9cVar.getLocationInWindow(iArr2);
            View decorView = parentActivity.getWindow().getDecorView();
            int i4 = iArr2[0];
            int i5 = iArr2[1];
            Rect rect = new Rect(i4, i5, width + i4, i5 + height);
            if (!rect.intersect(0, 0, decorView.getWidth(), decorView.getHeight())) {
                cy0Var.run();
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
                f7cVar = this;
                cy0Var2 = cy0Var;
            } catch (Exception e) {
                e = e;
                f7cVar = this;
                cy0Var2 = cy0Var;
            }
            try {
                PixelCopy.request(parentActivity.getWindow(), rect, createBitmap, new PixelCopy.OnPixelCopyFinishedListener() {
                    @Override
                    public final void onPixelCopyFinished(int i10) {
                        f7c f7cVar2 = f7c.this;
                        Bitmap bitmap2 = createBitmap;
                        Rect rect3 = rect2;
                        int i11 = height;
                        cy0 cy0Var3 = cy0Var2;
                        if (i10 == 0 && f7cVar2.isAttachedToWindow()) {
                            f7cVar2.n = bitmap2;
                            f7cVar2.r.set(rect3);
                            f7cVar2.y = j6c.v0(null, j6c.oa, false);
                            f7cVar2.w = i11;
                            f7cVar2.x = 0.0f;
                            f7cVar2.a.n = true;
                            f7cVar2.s = 0.0f;
                            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                            f7cVar2.H = ofFloat2;
                            ofFloat2.setDuration(420L);
                            f7cVar2.H.setInterpolator(gj7.P);
                            f7cVar2.H.addUpdateListener(new d7c(f7cVar2, (byte) 1));
                            f7cVar2.H.addListener(new e7c(f7cVar2, (byte) 0));
                            f7cVar2.H.start();
                        } else {
                            bitmap2.recycle();
                        }
                        cy0Var3.run();
                        f7cVar2.b();
                    }
                }, new Handler(Looper.getMainLooper()));
                return;
            } catch (Exception e2) {
                e = e2;
                pj4.g(e, true);
                createBitmap.recycle();
                cy0Var2.run();
                f7cVar.b();
                return;
            }
        }
        cy0Var.run();
        b();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(j6c.Ej));
    }

    public final void b() {
        bf2[] cells;
        k9c k9cVar = this.a;
        for (bf2 bf2Var : k9cVar.getCells()) {
            bf2Var.getMessageObject().S1 = false;
            bf2Var.J1();
            bf2Var.requestLayout();
        }
        k9cVar.invalidate();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        super.dispatchDraw(canvas);
        if (this.n != null) {
            k9c k9cVar = this.a;
            float height = k9cVar.getHeight();
            int i = (int) ((1.0f - this.s) * 255.0f);
            if (i <= 0) {
                return;
            }
            canvas.save();
            canvas.clipRect(k9cVar.getLeft(), k9cVar.getTop(), k9cVar.getRight(), k9cVar.getTop() + height);
            int left = k9cVar.getLeft();
            Rect rect = this.r;
            canvas.translate(left + rect.left, k9cVar.getTop() + rect.top);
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
            k9c k9cVar = this.a;
            if (k9cVar.J != null) {
                k9cVar.J = null;
                rf0 rf0Var = k9cVar.b;
                if (rf0Var != null) {
                    rf0Var.dispose();
                    k9cVar.b = null;
                }
                k9cVar.d = null;
                k9cVar.h = false;
                k9cVar.invalidate();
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
        int v0 = j6c.v0(null, j6c.C6, false);
        TextPaint textPaint = this.e;
        textPaint.setColor(v0);
        canvas.drawText(String.valueOf(hwa.S0), getMeasuredWidth() - cm.M(39.0f), cm.M(28.0f), textPaint);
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
            int i3 = hwa.S0;
            byte b = this.c;
            this.b.setProgress((i3 - b) / (this.d - b));
            this.f = size;
        }
        if (this.w >= 0) {
            k9c k9cVar = this.a;
            int measuredHeight = k9cVar.getMeasuredHeight();
            int round = Math.round(cm.X1(this.x, this.w, measuredHeight));
            if (round != measuredHeight) {
                k9cVar.measure(View.MeasureSpec.makeMeasureSpec(k9cVar.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(round, 1073741824));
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
        nfa nfaVar = this.b;
        if (nfaVar == null) {
            return;
        }
        try {
            int v0 = j6c.v0(null, j6c.Ej, false);
            if (v0 != this.K) {
                this.K = v0;
                nfaVar.setOuterColor(v0);
            }
            invalidate();
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }
}
