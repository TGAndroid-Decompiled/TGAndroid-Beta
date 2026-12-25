package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.text.TextPaint;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import org.telegram.ui.f0;
public final class dk7 extends View {
    public static final k93 O = new k93(0.25d, 0.1d, 0.25d, 1.0d);
    public static final float[][] P = {new float[]{0.17f, 0.56f, 0.37f}, new float[]{0.14f, 0.52f, 0.36f}};
    public static final boolean[][] Q = {new boolean[]{true, true}, new boolean[]{false, false}};
    public static final float[][] R = {new float[]{0.275f, 0.715f}, new float[]{0.3f, 0.7f}};
    public float H;
    public float I;
    public float J;
    public float K;
    public float L;
    public ValueAnimator M;
    public int N;
    public ck7 a;
    public final Paint b;
    public final Paint c;
    public final Paint d;
    public final TextPaint e;
    private final Path f;
    public final RectF h;
    public final RectF[] n;
    public final String[] r;
    public final float[] s;
    public int w;
    public final float[] x;
    public final float[] y;

    public dk7(Context context) {
        super(context);
        this.b = new Paint(1);
        this.c = new Paint(1);
        this.d = new Paint(1);
        this.e = new TextPaint(1);
        this.f = new Path();
        this.h = new RectF();
        this.n = new RectF[2];
        this.r = new String[2];
        this.s = new float[2];
        this.x = new float[2];
        this.y = new float[2];
        this.L = 1.0f;
        this.N = -1;
        for (int i = 0; i < 2; i++) {
            this.n[i] = new RectF();
        }
        this.e.setTextSize(cn.M(14.0f));
        this.e.setTypeface(cn.o());
        Paint paint = this.c;
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        this.c.setStrokeCap(Paint.Cap.ROUND);
        this.d.setStyle(style);
        this.d.setStrokeWidth(cn.M(2.0f));
        this.r[0] = uo6.M0(2131748109, null);
        this.r[1] = uo6.M0(2131748107, null);
        boolean z = xwa.B0;
        this.w = z ? 1 : 0;
        this.x[z ? 1 : 0] = 1.0f;
        this.H = -1.0f;
        setFocusable(true);
    }

    public static float b(float f, long j, long j2) {
        return jz6.y(f - ((float) j), (float) j2, 1.0f, 0.0f);
    }

    public final int a(float f) {
        for (int i = 0; i < 2; i++) {
            float M = cn.M(6.0f);
            RectF rectF = this.n[i];
            if (f >= rectF.left - M && f <= rectF.right + M) {
                return i;
            }
        }
        return -1;
    }

    public final void c(int i) {
        int[] iArr;
        if (i != this.w) {
            try {
                performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
            if (i >= 0 && i < 2 && i != this.w) {
                ValueAnimator valueAnimator = this.M;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    this.M = null;
                }
                this.w = i;
                int i2 = (this.H > 0.0f ? 1 : (this.H == 0.0f ? 0 : -1));
                float[] fArr = this.x;
                if (i2 < 0) {
                    int i3 = 0;
                    while (true) {
                        float f = 1.0f;
                        if (i3 >= 2) {
                            break;
                        }
                        if (i3 != i) {
                            f = 0.0f;
                        }
                        fArr[i3] = f;
                        i3++;
                    }
                    this.L = 1.0f;
                    this.H = -1.0f;
                    invalidate();
                } else {
                    System.arraycopy(fArr, 0, this.y, 0, 2);
                    this.J = this.H;
                    this.K = this.I;
                    this.L = 0.0f;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    this.M = ofFloat;
                    ofFloat.setDuration(500L);
                    this.M.setInterpolator(null);
                    this.M.addUpdateListener(new qg6(this, (byte) 8));
                    this.M.start();
                }
            }
            ck7 ck7Var = this.a;
            if (ck7Var != null) {
                float centerX = this.n[i].centerX();
                l8a l8aVar = (l8a) ck7Var;
                ((dk7) l8aVar.c).getLocationInWindow(new int[2]);
                ((f0) l8aVar.b).e.K0(iArr[0] + centerX, i);
            }
        }
    }

    @Override
    public final void onDraw(android.graphics.Canvas r49) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dk7.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.Button");
        accessibilityNodeInfo.setClickable(true);
        accessibilityNodeInfo.setText(uo6.M0(2131748110, null) + ", " + this.r[this.w]);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        float width = ((getWidth() - (cn.M(14.0f) << 1)) - cn.M(12.0f)) / 2.0f;
        float round = Math.round(0.5f * width);
        for (int i5 = 0; i5 < 2; i5++) {
            float f = bxb.f(width, cn.M(12.0f), i5, cn.M(14.0f));
            this.n[i5].set(f, cn.M(10.0f), f + width, cn.M(10.0f) + round);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        setMeasuredDimension(size, (int) (Math.round((((size - (cn.M(14.0f) << 1)) - cn.M(12.0f)) / 2.0f) * 0.5f) + cn.M(10.0f) + cn.M(12.0f) + cn.M(28.0f) + cn.M(14.0f)));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            int a = a(motionEvent.getX());
            this.N = a;
            if (a < 0) {
                return false;
            }
            return true;
        } else if (actionMasked == 1) {
            int a2 = a(motionEvent.getX());
            if (a2 >= 0 && a2 == this.N) {
                c(a2);
            }
            this.N = -1;
            return true;
        } else {
            if (actionMasked == 3) {
                this.N = -1;
            }
            if (this.N < 0) {
                return false;
            }
            return true;
        }
    }

    @Override
    public final boolean performClick() {
        super.performClick();
        c((this.w + 1) % 2);
        return true;
    }

    public void setDelegate(ck7 ck7Var) {
        this.a = ck7Var;
    }
}
