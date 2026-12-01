package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
public final class f89 extends n54 {
    public final byte n;
    public RectF r;

    public f89(fu9 fu9Var, Context context) {
        super(fu9Var, context);
        this.n = (byte) 1;
        this.r = new RectF();
    }

    @Override
    public final int a(float f, float f2) {
        float measuredWidth;
        float measuredWidth2;
        float measuredWidth3;
        switch (this.n) {
            case 0:
                float M = gl.M(19.5f);
                float M2 = gl.M(1.0f) + M;
                float f3 = M2 * 2.0f;
                float z = pp1.z(getMeasuredHeight(), f3, 2.0f, M2);
                if (f > M2 - M && f2 > z - M && f < M2 + M && f2 < z + M) {
                    return 1;
                }
                if (f > ((getMeasuredWidth() - f3) + M2) - M && f2 > z - M && f < (getMeasuredWidth() - f3) + M2 + M && f2 < z + M) {
                    return 2;
                }
                if (Math.pow(f2 - measuredWidth, 2.0d) + Math.pow(f - measuredWidth, 2.0d) < Math.pow(getMeasuredWidth() / 2.0f, 2.0d)) {
                    return 3;
                }
                return 0;
            case 1:
                float M3 = gl.M(19.5f);
                float M4 = gl.M(1.0f) + M3;
                float f4 = M4 * 2.0f;
                float z2 = pp1.z(getMeasuredHeight(), f4, 2.0f, M4);
                if (f > M4 - M3 && f2 > z2 - M3 && f < M4 + M3 && f2 < z2 + M3) {
                    return 1;
                }
                if (f > ((getMeasuredWidth() - f4) + M4) - M3 && f2 > z2 - M3 && f < (getMeasuredWidth() - f4) + M4 + M3 && f2 < z2 + M3) {
                    return 2;
                }
                if (Math.pow(f2 - measuredWidth2, 2.0d) + Math.pow(f - measuredWidth2, 2.0d) < Math.pow(getMeasuredWidth() / 2.0f, 2.0d)) {
                    return 3;
                }
                return 0;
            default:
                float M5 = gl.M(19.5f);
                float M6 = gl.M(1.0f) + M5;
                float f5 = M6 * 2.0f;
                float z3 = pp1.z(getMeasuredHeight(), f5, 2.0f, M6);
                if (f > M6 - M5 && f2 > z3 - M5 && f < M6 + M5 && f2 < z3 + M5) {
                    return 1;
                }
                if (f > ((getMeasuredWidth() - f5) + M6) - M5 && f2 > z3 - M5 && f < (getMeasuredWidth() - f5) + M6 + M5 && f2 < z3 + M5) {
                    return 2;
                }
                if (Math.pow(f2 - measuredWidth3, 2.0d) + Math.pow(f - measuredWidth3, 2.0d) < Math.pow(getMeasuredWidth() / 2.0f, 2.0d)) {
                    return 3;
                }
                return 0;
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        byte b = this.n;
        Paint paint = this.c;
        Paint paint2 = this.b;
        switch (b) {
            case 0:
                RectF rectF = this.r;
                super.onDraw(canvas);
                int saveCount = canvas.getSaveCount();
                float showAlpha = getShowAlpha();
                if (showAlpha > 0.0f) {
                    if (showAlpha < 1.0f) {
                        canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (showAlpha * 255.0f), 31);
                    }
                    float O = gl.O(5.66f);
                    float M = gl.M(1.0f) + O + gl.M(15.0f);
                    float measuredWidth = (getMeasuredWidth() / 2) - M;
                    float f = (2.0f * measuredWidth) + M;
                    rectF.set(M, M, f, f);
                    Paint paint3 = this.a;
                    canvas.drawArc(rectF, 0.0f, 180.0f, false, paint3);
                    canvas.drawArc(rectF, 180.0f, 180.0f, false, paint3);
                    float f2 = measuredWidth + M;
                    canvas.drawCircle(M, f2, O, paint);
                    canvas.drawCircle(M, f2, O - gl.M(1.0f), paint2);
                    canvas.drawCircle(f, f2, O, paint);
                    canvas.drawCircle(f, f2, O - gl.M(1.0f), paint2);
                    canvas.restoreToCount(saveCount);
                    return;
                }
                return;
            case 1:
                RectF rectF2 = this.r;
                super.onDraw(canvas);
                int saveCount2 = canvas.getSaveCount();
                float showAlpha2 = getShowAlpha();
                if (showAlpha2 > 0.0f) {
                    if (showAlpha2 < 1.0f) {
                        canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (showAlpha2 * 255.0f), 31);
                    }
                    float O2 = gl.O(5.66f);
                    float M2 = gl.M(1.0f) + O2 + gl.M(15.0f);
                    float measuredWidth2 = (getMeasuredWidth() / 2.0f) - M2;
                    float f3 = (2.0f * measuredWidth2) + M2;
                    rectF2.set(M2, M2, f3, f3);
                    Paint paint4 = this.a;
                    canvas.drawArc(rectF2, 0.0f, 180.0f, false, paint4);
                    canvas.drawArc(rectF2, 180.0f, 180.0f, false, paint4);
                    float f4 = measuredWidth2 + M2;
                    canvas.drawCircle(M2, f4, O2, paint);
                    canvas.drawCircle(M2, f4, O2 - gl.M(1.0f), paint2);
                    canvas.drawCircle(f3, f4, O2, paint);
                    canvas.drawCircle(f3, f4, O2 - gl.M(1.0f), paint2);
                    canvas.restoreToCount(saveCount2);
                    return;
                }
                return;
            default:
                RectF rectF3 = this.r;
                super.onDraw(canvas);
                int saveCount3 = canvas.getSaveCount();
                float showAlpha3 = getShowAlpha();
                if (showAlpha3 > 0.0f) {
                    if (showAlpha3 < 1.0f) {
                        canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (showAlpha3 * 255.0f), 31);
                    }
                    float O3 = gl.O(5.66f);
                    float M3 = gl.M(1.0f) + O3 + gl.M(15.0f);
                    float measuredWidth3 = (getMeasuredWidth() / 2) - M3;
                    float f5 = (2.0f * measuredWidth3) + M3;
                    rectF3.set(M3, M3, f5, f5);
                    Paint paint5 = this.a;
                    canvas.drawArc(rectF3, 0.0f, 180.0f, false, paint5);
                    canvas.drawArc(rectF3, 180.0f, 180.0f, false, paint5);
                    float f6 = measuredWidth3 + M3;
                    canvas.drawCircle(M3, f6, O3, paint);
                    canvas.drawCircle(M3, f6, O3 - gl.M(1.0f), paint2);
                    canvas.drawCircle(f5, f6, O3, paint);
                    canvas.drawCircle(f5, f6, O3 - gl.M(1.0f), paint2);
                    canvas.restoreToCount(saveCount3);
                    return;
                }
                return;
        }
    }

    public f89(o54 o54Var, Context context, byte b) {
        super(o54Var, context);
        this.n = b;
    }
}
