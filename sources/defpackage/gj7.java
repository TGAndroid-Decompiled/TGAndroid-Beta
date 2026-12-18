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
public final class gj7 extends View {
    public static final i83 P = new i83(0.25d, 0.1d, 0.25d, 1.0d);
    public static final float[][] Q = {new float[]{0.17f, 0.56f, 0.37f}, new float[]{0.14f, 0.52f, 0.36f}};
    public static final boolean[][] R = {new boolean[]{true, false}, new boolean[]{false, false}, new boolean[]{true, true}};
    public static final float[][] S = {new float[]{0.255f, 0.745f}, new float[]{0.3f, 0.7f}, new float[]{0.275f, 0.715f}};
    public final float[] H;
    public float I;
    public float J;
    public float K;
    public float L;
    public float M;
    public ValueAnimator N;
    public int O;
    public fj7 a;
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

    public gj7(Context context) {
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
        this.H = new float[3];
        this.M = 1.0f;
        this.O = -1;
        int i = 0;
        for (int i2 = 0; i2 < 3; i2++) {
            this.n[i2] = new RectF();
        }
        this.e.setTextSize(cm.M(14.0f));
        this.e.setTypeface(cm.o());
        Paint paint = this.c;
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        this.c.setStrokeCap(Paint.Cap.ROUND);
        this.d.setStyle(style);
        this.d.setStrokeWidth(cm.M(2.0f));
        this.s[0] = on6.M0(2131748152, null);
        this.s[1] = on6.M0(2131748148, null);
        this.s[2] = on6.M0(2131748150, null);
        if (hwa.C0) {
            i = 1;
        } else if (hwa.D0) {
            i = 2;
        }
        this.x = i;
        this.y[i] = 1.0f;
        this.I = -1.0f;
        setFocusable(true);
    }

    public static float b(float f, long j, long j2) {
        return ny6.x(f - ((float) j), (float) j2, 1.0f, 0.0f);
    }

    public final int a(float f) {
        for (int i = 0; i < 3; i++) {
            float M = cm.M(6.0f);
            RectF rectF = this.n[i];
            if (f >= rectF.left - M && f <= rectF.right + M) {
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
                ValueAnimator valueAnimator = this.N;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    this.N = null;
                }
                this.x = i;
                int i2 = (this.I > 0.0f ? 1 : (this.I == 0.0f ? 0 : -1));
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
                    this.M = 1.0f;
                    this.I = -1.0f;
                    invalidate();
                } else {
                    System.arraycopy(fArr, 0, this.H, 0, 3);
                    this.K = this.I;
                    this.L = this.J;
                    this.M = 0.0f;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    this.N = ofFloat;
                    ofFloat.setDuration(500L);
                    this.N.setInterpolator(null);
                    this.N.addUpdateListener(new yk6(this, (byte) 6));
                    this.N.start();
                }
            }
            fj7 fj7Var = this.a;
            if (fj7Var != null) {
                float centerX = this.n[i].centerX();
                g8a g8aVar = (g8a) fj7Var;
                ((gj7) g8aVar.c).getLocationInWindow(new int[2]);
                ((f0) g8aVar.b).e.K0(iArr[0] + centerX, i);
            }
        }
    }

    @Override
    public final void onDraw(android.graphics.Canvas r50) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gj7.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.Button");
        accessibilityNodeInfo.setClickable(true);
        accessibilityNodeInfo.setText(on6.M0(2131748153, null) + ", " + this.s[this.x]);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        float width = ((getWidth() - (cm.M(14.0f) << 1)) - (cm.M(12.0f) << 1)) / 3.0f;
        float round = Math.round(0.66f * width);
        for (int i5 = 0; i5 < 3; i5++) {
            float e = cyb.e(width, cm.M(12.0f), i5, cm.M(14.0f));
            this.n[i5].set(e, cm.M(10.0f), e + width, cm.M(10.0f) + round);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        setMeasuredDimension(size, (int) (Math.round((((size - (cm.M(14.0f) << 1)) - (cm.M(12.0f) << 1)) / 3.0f) * 0.66f) + cm.M(10.0f) + cm.M(12.0f) + cm.M(28.0f) + cm.M(14.0f)));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            int a = a(motionEvent.getX());
            this.O = a;
            if (a < 0) {
                return false;
            }
            return true;
        } else if (actionMasked == 1) {
            int a2 = a(motionEvent.getX());
            if (a2 >= 0 && a2 == this.O) {
                c(a2);
            }
            this.O = -1;
            return true;
        } else {
            if (actionMasked == 3) {
                this.O = -1;
            }
            if (this.O < 0) {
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

    public void setDelegate(fj7 fj7Var) {
        this.a = fj7Var;
    }
}
