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
public final class jsd extends FrameLayout implements hrd {
    public ValueAnimator H;
    public final Paint I;
    public final Paint J;
    public int K;
    public final ThemeActivity L;
    public final oud a;
    public final vga b;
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

    public jsd(ThemeActivity themeActivity, Context context) {
        super(context);
        yw5 yw5Var;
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
        textPaint.setTextSize(an.M(16.0f));
        vga vgaVar = new vga(context);
        this.b = vgaVar;
        vgaVar.setReportChanges(true);
        vgaVar.setSeparatorsCount(19);
        vgaVar.setDelegate(new c89(this, (byte) 22));
        vgaVar.setImportantForAccessibility(2);
        addView(vgaVar, tzg.d(-1, 38.0f, 51, 5.0f, 5.0f, 39.0f, 0.0f));
        yw5Var = ((e) themeActivity).parentLayout;
        oud oudVar = new oud(context, yw5Var, 0);
        this.a = oudVar;
        oudVar.setImportantForAccessibility(4);
        addView(oudVar, tzg.d(-1, -2.0f, 51, 0.0f, 53.0f, 0.0f, 0.0f));
    }

    public final void a(float f, wy0 wy0Var) {
        final jsd jsdVar;
        final wy0 wy0Var2;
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
        oud oudVar = this.a;
        if (valueAnimator2 != null) {
            this.h = null;
            valueAnimator2.cancel();
            if (oudVar.J != null) {
                oudVar.J = null;
                og0 og0Var = oudVar.b;
                if (og0Var != null) {
                    og0Var.dispose();
                    oudVar.b = null;
                }
                oudVar.d = null;
                oudVar.h = false;
                oudVar.invalidate();
            }
            if (this.w >= 0) {
                this.w = -1;
                requestLayout();
            }
        }
        Activity parentActivity = this.L.getParentActivity();
        int width = oudVar.getWidth();
        final int height = oudVar.getHeight();
        int i = Build.VERSION.SDK_INT;
        if (i >= 29 && isHardwareAccelerated() && width > 0 && height > 0 && pxa.o() != 0 && kq7.g1().getBoolean("view_animations", true)) {
            oudVar.getLocationInWindow(new int[2]);
            float f2 = f - iArr[0];
            if (oudVar.J != null) {
                oudVar.J = null;
                og0 og0Var2 = oudVar.b;
                if (og0Var2 != null) {
                    og0Var2.dispose();
                    oudVar.b = null;
                }
                oudVar.d = null;
                oudVar.h = false;
                oudVar.invalidate();
            }
            if (i >= 29 && oudVar.isHardwareAccelerated() && oudVar.getWidth() > 0) {
                nud nudVar = new nud(oudVar);
                nudVar.c = f2;
                int i2 = 0;
                boolean z = false;
                while (true) {
                    wf2[] wf2VarArr = nudVar.q.r;
                    if (i2 >= wf2VarArr.length) {
                        break;
                    }
                    wf2 wf2Var = wf2VarArr[i2];
                    if (wf2Var != null && wf2Var.Q6 != null && wf2Var.getMessageObject() != null && wf2Var.getWidth() > 0 && wf2Var.S1(false) != null) {
                        mud mudVar = new mud(nudVar);
                        nudVar.d[i2] = mudVar;
                        mudVar.a(wf2Var);
                        nudVar.e[i2] = new mud(nudVar);
                        z = true;
                    }
                    i2++;
                }
                int i3 = Build.VERSION.SDK_INT;
                if (i3 >= 33) {
                    nudVar.j = id.f();
                    Paint paint = new Paint();
                    nudVar.k = paint;
                    paint.setShader(nudVar.j);
                    nudVar.k.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
                    Paint paint2 = new Paint();
                    nudVar.l = paint2;
                    paint2.setShader(nudVar.j);
                }
                if (!z) {
                    i = i3;
                } else {
                    oudVar.J = nudVar;
                    this.w = height;
                    this.x = 0.0f;
                    wy0Var.run();
                    b();
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    this.h = ofFloat;
                    ofFloat.setDuration(500L);
                    this.h.setInterpolator(ik7.O);
                    this.h.addUpdateListener(new hsd(this, (byte) 0));
                    this.h.addListener(new isd(this, (byte) 1));
                    this.h.start();
                    return;
                }
            }
        }
        if (i >= 26 && parentActivity != null && parentActivity.getWindow() != null && isAttachedToWindow() && width > 0 && height > 0 && kq7.g1().getBoolean("view_animations", true)) {
            int[] iArr2 = new int[2];
            oudVar.getLocationInWindow(iArr2);
            View decorView = parentActivity.getWindow().getDecorView();
            int i4 = iArr2[0];
            int i5 = iArr2[1];
            Rect rect = new Rect(i4, i5, width + i4, i5 + height);
            if (!rect.intersect(0, 0, decorView.getWidth(), decorView.getHeight())) {
                wy0Var.run();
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
                jsdVar = this;
                wy0Var2 = wy0Var;
            } catch (Exception e) {
                e = e;
                jsdVar = this;
                wy0Var2 = wy0Var;
            }
            try {
                PixelCopy.request(parentActivity.getWindow(), rect, createBitmap, new PixelCopy.OnPixelCopyFinishedListener() {
                    @Override
                    public final void onPixelCopyFinished(int i10) {
                        jsd jsdVar2 = jsd.this;
                        Bitmap bitmap2 = createBitmap;
                        Rect rect3 = rect2;
                        int i11 = height;
                        wy0 wy0Var3 = wy0Var2;
                        if (i10 == 0 && jsdVar2.isAttachedToWindow()) {
                            jsdVar2.n = bitmap2;
                            jsdVar2.r.set(rect3);
                            jsdVar2.y = ord.v0(null, ord.oa, false);
                            jsdVar2.w = i11;
                            jsdVar2.x = 0.0f;
                            jsdVar2.a.n = true;
                            jsdVar2.s = 0.0f;
                            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                            jsdVar2.H = ofFloat2;
                            ofFloat2.setDuration(420L);
                            jsdVar2.H.setInterpolator(ik7.O);
                            jsdVar2.H.addUpdateListener(new hsd(jsdVar2, (byte) 1));
                            jsdVar2.H.addListener(new isd(jsdVar2, (byte) 0));
                            jsdVar2.H.start();
                        } else {
                            bitmap2.recycle();
                        }
                        wy0Var3.run();
                        jsdVar2.b();
                    }
                }, new Handler(Looper.getMainLooper()));
                return;
            } catch (Exception e2) {
                e = e2;
                mk4.g(e, true);
                createBitmap.recycle();
                wy0Var2.run();
                jsdVar.b();
                return;
            }
        }
        wy0Var.run();
        b();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ord.Ej));
    }

    public final void b() {
        wf2[] cells;
        oud oudVar = this.a;
        for (wf2 wf2Var : oudVar.getCells()) {
            wf2Var.getMessageObject().S1 = false;
            wf2Var.N1();
            wf2Var.requestLayout();
        }
        oudVar.invalidate();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        super.dispatchDraw(canvas);
        if (this.n != null) {
            oud oudVar = this.a;
            float height = oudVar.getHeight();
            int i = (int) ((1.0f - this.s) * 255.0f);
            if (i <= 0) {
                return;
            }
            canvas.save();
            canvas.clipRect(oudVar.getLeft(), oudVar.getTop(), oudVar.getRight(), oudVar.getTop() + height);
            int left = oudVar.getLeft();
            Rect rect = this.r;
            canvas.translate(left + rect.left, oudVar.getTop() + rect.top);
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
            oud oudVar = this.a;
            if (oudVar.J != null) {
                oudVar.J = null;
                og0 og0Var = oudVar.b;
                if (og0Var != null) {
                    og0Var.dispose();
                    oudVar.b = null;
                }
                oudVar.d = null;
                oudVar.h = false;
                oudVar.invalidate();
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
        int v0 = ord.v0(null, ord.C6, false);
        TextPaint textPaint = this.e;
        textPaint.setColor(v0);
        canvas.drawText(String.valueOf(pxa.S0), getMeasuredWidth() - an.M(39.0f), an.M(28.0f), textPaint);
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
            int i3 = pxa.S0;
            byte b = this.c;
            this.b.setProgress((i3 - b) / (this.d - b));
            this.f = size;
        }
        if (this.w >= 0) {
            oud oudVar = this.a;
            int measuredHeight = oudVar.getMeasuredHeight();
            int round = Math.round(an.Y1(this.x, this.w, measuredHeight));
            if (round != measuredHeight) {
                oudVar.measure(View.MeasureSpec.makeMeasureSpec(oudVar.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(round, 1073741824));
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
        vga vgaVar = this.b;
        if (vgaVar == null) {
            return;
        }
        try {
            int v0 = ord.v0(null, ord.Ej, false);
            if (v0 != this.K) {
                this.K = v0;
                vgaVar.setOuterColor(v0);
            }
            invalidate();
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }
}
