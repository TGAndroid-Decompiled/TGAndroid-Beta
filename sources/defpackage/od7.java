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
public final class od7 extends View {
    public static final f73 M = new f73(0.25d, 0.1d, 0.25d, 1.0d);
    public static final float[][] N = {new float[]{0.17f, 0.56f, 0.37f}, new float[]{0.14f, 0.52f, 0.36f}};
    public static final boolean[][] O = {new boolean[]{true, false}, new boolean[]{false, false}, new boolean[]{true, true}};
    public static final float[][] P = {new float[]{0.255f, 0.745f}, new float[]{0.3f, 0.7f}, new float[]{0.275f, 0.715f}};
    public final float[] E;
    public float F;
    public float G;
    public float H;
    public float I;
    public float J;
    public ValueAnimator K;
    public int L;
    public nd7 a;
    public final Paint b;
    public final Paint c;
    public final Paint d;
    public final TextPaint e;
    private final Path f;
    public final RectF h;
    public final RectF[] n;
    public final float[] r;
    public final String[] s;
    public final float[] w;
    public int x;
    public final float[] y;

    public od7(Context context) {
        super(context);
        this.b = new Paint(1);
        this.c = new Paint(1);
        this.d = new Paint(1);
        this.e = new TextPaint(1);
        this.f = new Path();
        this.h = new RectF();
        this.n = new RectF[3];
        this.r = new float[8];
        this.s = new String[3];
        this.w = new float[3];
        this.y = new float[3];
        this.E = new float[3];
        this.J = 1.0f;
        this.L = -1;
        int i = 0;
        for (int i2 = 0; i2 < 3; i2++) {
            this.n[i2] = new RectF();
        }
        this.e.setTextSize(bm.M(14.0f));
        this.e.setTypeface(bm.o());
        Paint paint = this.c;
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        this.c.setStrokeCap(Paint.Cap.ROUND);
        this.d.setStyle(style);
        this.d.setStrokeWidth(bm.M(2.0f));
        this.s[0] = ii6.M0(2131748188, null);
        this.s[1] = ii6.M0(2131748184, null);
        this.s[2] = ii6.M0(2131748186, null);
        if (hoa.C0) {
            i = 1;
        } else if (hoa.D0) {
            i = 2;
        }
        this.x = i;
        this.y[i] = 1.0f;
        this.F = -1.0f;
        setFocusable(true);
    }

    public static float b(float f, long j, long j2) {
        return e37.d(f - ((float) j), (float) j2, 1.0f, 0.0f);
    }

    public final int a(float f) {
        for (int i = 0; i < 3; i++) {
            float M2 = bm.M(6.0f);
            RectF rectF = this.n[i];
            if (f >= rectF.left - M2 && f <= rectF.right + M2) {
                return i;
            }
        }
        return -1;
    }

    public final void c(int i) {
        int[] iArr;
        if (i != this.x) {
            try {
                performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
            if (i >= 0 && i < 3 && i != this.x) {
                ValueAnimator valueAnimator = this.K;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    this.K = null;
                }
                this.x = i;
                int i2 = (this.F > 0.0f ? 1 : (this.F == 0.0f ? 0 : -1));
                float[] fArr = this.y;
                if (i2 < 0) {
                    int i3 = 0;
                    while (true) {
                        float f = 1.0f;
                        if (i3 >= 3) {
                            break;
                        }
                        if (i3 != i) {
                            f = 0.0f;
                        }
                        fArr[i3] = f;
                        i3++;
                    }
                    this.J = 1.0f;
                    this.F = -1.0f;
                    invalidate();
                } else {
                    System.arraycopy(fArr, 0, this.E, 0, 3);
                    this.H = this.F;
                    this.I = this.G;
                    this.J = 0.0f;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    this.K = ofFloat;
                    ofFloat.setDuration(500L);
                    this.K.setInterpolator(null);
                    this.K.addUpdateListener(new tf6(this, (byte) 5));
                    this.K.start();
                }
            }
            nd7 nd7Var = this.a;
            if (nd7Var != null) {
                float centerX = this.n[i].centerX();
                y0a y0aVar = (y0a) nd7Var;
                ((od7) y0aVar.c).getLocationInWindow(new int[2]);
                ((f0) y0aVar.b).e.D0(iArr[0] + centerX, i);
            }
        }
    }

    @Override
    public final void onDraw(android.graphics.Canvas r50) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.od7.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.Button");
        accessibilityNodeInfo.setClickable(true);
        accessibilityNodeInfo.setText(ii6.M0(2131748189, null) + ", " + this.s[this.x]);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        float width = ((getWidth() - (bm.M(14.0f) << 1)) - (bm.M(12.0f) << 1)) / 3.0f;
        float round = Math.round(0.66f * width);
        for (int i5 = 0; i5 < 3; i5++) {
            float u = qs9.u(width, bm.M(12.0f), i5, bm.M(14.0f));
            this.n[i5].set(u, bm.M(10.0f), u + width, bm.M(10.0f) + round);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        setMeasuredDimension(size, (int) (Math.round((((size - (bm.M(14.0f) << 1)) - (bm.M(12.0f) << 1)) / 3.0f) * 0.66f) + bm.M(10.0f) + bm.M(12.0f) + bm.M(28.0f) + bm.M(14.0f)));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            int a = a(motionEvent.getX());
            this.L = a;
            if (a < 0) {
                return false;
            }
            return true;
        } else if (actionMasked == 1) {
            int a2 = a(motionEvent.getX());
            if (a2 >= 0 && a2 == this.L) {
                c(a2);
            }
            this.L = -1;
            return true;
        } else {
            if (actionMasked == 3) {
                this.L = -1;
            }
            if (this.L < 0) {
                return false;
            }
            return true;
        }
    }

    @Override
    public final boolean performClick() {
        super.performClick();
        c((this.x + 1) % 3);
        return true;
    }

    public void setDelegate(nd7 nd7Var) {
        this.a = nd7Var;
    }
}
