package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.SystemClock;
import android.text.TextPaint;
import android.view.View;
import java.util.HashSet;
import java.util.Random;
public class js4 extends View implements c6c {
    public boolean H;
    public int I;
    public int J;
    public int K;
    public int L;
    public int M;
    public int N;
    public int O;
    public final f6c P;
    public float[] Q;
    public Paint R;
    public int S;
    public int T;
    public float U;
    public js4 V;
    public boolean W;
    public int a;
    public float a0;
    public LinearGradient b;
    public final Paint c;
    public final Paint d;
    public long e;
    public int f;
    public final Matrix h;
    public final RectF n;
    public int r;
    public int s;
    public int w;
    public boolean x;
    public boolean y;

    public js4(Context context, f6c f6cVar) {
        super(context);
        this.c = new Paint();
        this.d = new Paint();
        this.n = new RectF();
        this.x = true;
        this.L = j6c.A8;
        this.M = j6c.c6;
        this.N = -1;
        this.O = 1;
        this.P = f6cVar;
        this.h = new Matrix();
    }

    public final float a(float f) {
        if (on6.a0) {
            return getMeasuredWidth() - f;
        }
        return f;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(this.L));
        hashSet.add(Integer.valueOf(this.M));
    }

    public final void b(RectF rectF) {
        if (on6.a0) {
            rectF.left = getMeasuredWidth() - rectF.left;
            rectF.right = getMeasuredWidth() - rectF.right;
        }
    }

    public final int c(int i) {
        int i2;
        int i3;
        switch (getViewType()) {
            case 1:
                return cm.M(78.0f) + 1;
            case 2:
                return cm.M(2.0f) + ((i - ((getColumnsCount() - 1) * cm.M(2.0f))) / getColumnsCount());
            case 3:
            case 4:
                return cm.M(56.0f);
            case 5:
                return cm.M(80.0f);
            case 6:
            case 18:
                return cm.M(64.0f);
            case 7:
                if (hwa.l1) {
                    i2 = 78;
                } else {
                    i2 = 72;
                }
                return cm.M(i2 + 1);
            case 8:
                return cm.M(61.0f);
            case 9:
                return cm.M(66.0f);
            case 10:
                return cm.M(58.0f);
            case 11:
                return cm.M(36.0f);
            case 12:
                return cm.M(103.0f);
            case 13:
            case 14:
            case 17:
            case 20:
            case 27:
            default:
                return 0;
            case 15:
                return cm.M(107.0f);
            case 16:
            case 23:
                return cm.M(50.0f);
            case 19:
                return cm.M(58.0f);
            case 21:
                return cm.M(58.0f);
            case 22:
                return cm.M(60.0f);
            case 24:
                if (hwa.l1) {
                    i3 = 76;
                } else {
                    i3 = 64;
                }
                return cm.M(i3 + 1);
            case 25:
                return cm.M(51.0f);
            case 26:
                return cm.M(50.0f) + 1;
            case 28:
                return cm.M(58.0f);
            case 29:
                return cm.M(60.0f) + 1;
            case 30:
                return cm.M(32.0f);
            case 31:
                return cm.M(48.0f) + 1;
            case 32:
                return cm.M(56.0f) + 1;
            case 33:
                return cm.M(58.0f);
            case 34:
                return cm.M(140.0f);
            case 35:
                return cm.M(112.0f);
            case 36:
                return cm.M(108.0f);
            case 37:
                return cm.M(73.0f);
            case 38:
                return cm.M(58.0f);
            case 39:
                return cm.M(99.0f);
        }
    }

    public final int d(int i) {
        return j6c.u0(i, this.P);
    }

    public final void e(int i, int i2, int i3) {
        this.L = i;
        this.M = i2;
        this.N = i3;
        invalidate();
    }

    public final void f() {
        js4 js4Var = this.V;
        if (js4Var != null) {
            js4Var.f();
            return;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long abs = Math.abs(this.e - elapsedRealtime);
        if (abs > 17) {
            abs = 16;
        }
        if (abs < 4) {
            abs = 0;
        }
        int i = this.S;
        if (i == 0) {
            i = getMeasuredWidth();
        }
        int i2 = this.I;
        if (i2 == 34 || i2 == 35 || i2 == 36) {
            i = Math.max(i, cm.q.x);
        }
        int i3 = this.T;
        if (i3 == 0) {
            i3 = getMeasuredHeight();
        }
        this.e = elapsedRealtime;
        boolean z = this.H;
        Matrix matrix = this.h;
        if (!z && this.I != 13 && getViewType() != 14 && getViewType() != 17) {
            int i4 = (int) ((((float) (abs * i3)) / 400.0f) + this.f);
            this.f = i4;
            if (i4 >= (i3 << 1)) {
                i4 = (-this.a) << 1;
                this.f = i4;
            }
            matrix.setTranslate(this.U, i4);
        } else {
            int i5 = (int) ((((float) (abs * i)) / 400.0f) + this.f);
            this.f = i5;
            if (i5 >= (i << 1)) {
                i5 = (-this.a) << 1;
                this.f = i5;
            }
            matrix.setTranslate(i5 + this.U, 0.0f);
        }
        LinearGradient linearGradient = this.b;
        if (linearGradient != null) {
            linearGradient.setLocalMatrix(matrix);
        }
    }

    public int getAdditionalHeight() {
        return 0;
    }

    public int getColumnsCount() {
        return 2;
    }

    public Paint getPaint() {
        return this.c;
    }

    public int getViewType() {
        return this.I;
    }

    @Override
    public void onDraw(Canvas canvas) {
        Paint paint;
        Canvas canvas2;
        boolean z;
        float f;
        float f2;
        float f3;
        int i;
        int M;
        Paint paint2;
        int M2;
        float f4;
        int M3;
        int M4;
        int M5;
        int M6;
        int M7;
        int M8;
        int M9;
        int M10;
        int M11;
        int M12;
        int M13;
        int M14;
        int M15;
        int M16;
        int i2;
        int M17;
        int i3;
        int M18;
        int M19;
        float f5;
        Paint paint3;
        if (this.V != null) {
            if (getParent() != null) {
                View view = (View) getParent();
                js4 js4Var = this.V;
                int measuredWidth = view.getMeasuredWidth();
                int measuredHeight = view.getMeasuredHeight();
                js4Var.S = measuredWidth;
                js4Var.T = measuredHeight;
                js4Var.U = -getX();
            }
            paint = this.V.c;
        } else {
            paint = this.c;
        }
        Paint paint4 = paint;
        if (getViewType() == 34 || getViewType() == 35 || getViewType() == 36) {
            this.U = -getX();
        }
        updateColors();
        f();
        int i4 = this.J;
        if (this.y) {
            int M20 = cm.M(32.0f) + i4;
            int i5 = this.N;
            Paint paint5 = this.d;
            if (i5 >= 0) {
                paint5.setColor(d(i5));
            }
            float measuredWidth2 = getMeasuredWidth();
            float M21 = cm.M(32.0f);
            if (this.N >= 0) {
                paint3 = paint5;
            } else {
                paint3 = paint4;
            }
            canvas.drawRect(0.0f, 0.0f, measuredWidth2, M21, paint3);
            canvas2 = canvas;
            i4 = M20;
        } else {
            canvas2 = canvas;
        }
        int viewType = getViewType();
        float f6 = 8.0f;
        float f7 = 2.0f;
        int i6 = 0;
        RectF rectF = this.n;
        if (viewType == 39) {
            canvas2.save();
            if (on6.a0) {
                canvas2.scale(-1.0f, 1.0f, getMeasuredWidth() / 2.0f, 0.0f);
            }
            int i7 = 0;
            while (i4 < getMeasuredHeight()) {
                canvas2.drawCircle(cm.M(22.0f), cm.M(18.0f) + i4, cm.M(f6), paint4);
                rectF.set(cm.M(36.0f), cm.M(12.0f) + i4, cm.M(128.0f), cm.M(24.0f) + i4);
                canvas2.drawRoundRect(rectF, cm.M(4.0f), cm.M(4.0f), paint4);
                rectF.set(getMeasuredWidth() - cm.M(83.0f), cm.M(10.0f) + i4, getMeasuredWidth() - cm.M(11.0f), cm.M(82.0f) + i4);
                canvas2.drawRoundRect(rectF, cm.M(f6), cm.M(f6), paint4);
                int i8 = 0;
                while (i8 < 3) {
                    float M22 = cm.M(14.0f);
                    int i9 = i8 * 18;
                    float M23 = cm.M(i9 + 33) + i4;
                    int measuredWidth3 = getMeasuredWidth();
                    if (i8 == 2) {
                        f5 = 136.0f;
                    } else {
                        f5 = 100.0f;
                    }
                    rectF.set(M22, M23, measuredWidth3 - cm.M(f5), cm.M(i9 + 45) + i4);
                    canvas2.drawRoundRect(rectF, cm.M(4.0f), cm.M(4.0f), paint4);
                    i8++;
                    f6 = f6;
                }
                float f8 = f6;
                i4 = nk4.i(this, i4);
                if (this.H && (i7 = i7 + 1) >= this.O) {
                    break;
                }
                f6 = f8;
            }
            canvas2.restore();
        } else {
            float f9 = 8.0f;
            int i10 = 1;
            if (getViewType() == 7) {
                while (i4 <= getMeasuredHeight()) {
                    int c = c(getMeasuredWidth());
                    canvas2.drawCircle(a(cm.M(10.0f) + M19), (c >> 1) + i4, cm.M(28.0f), paint4);
                    rectF.set(cm.M(76.0f), cm.M(16.0f) + i4, cm.M(148.0f), cm.M(24.0f) + i4);
                    b(rectF);
                    canvas2.drawRoundRect(rectF, cm.M(4.0f), cm.M(4.0f), paint4);
                    rectF.set(cm.M(76.0f), cm.M(38.0f) + i4, cm.M(268.0f), cm.M(46.0f) + i4);
                    b(rectF);
                    canvas2.drawRoundRect(rectF, cm.M(4.0f), cm.M(4.0f), paint4);
                    if (hwa.l1) {
                        rectF.set(cm.M(76.0f), cm.M(54.0f) + i4, cm.M(220.0f), cm.M(62.0f) + i4);
                        b(rectF);
                        canvas2.drawRoundRect(rectF, cm.M(4.0f), cm.M(4.0f), paint4);
                    }
                    if (this.x) {
                        rectF.set(getMeasuredWidth() - cm.M(50.0f), cm.M(16.0f) + i4, getMeasuredWidth() - cm.M(12.0f), cm.M(24.0f) + i4);
                        b(rectF);
                        canvas2.drawRoundRect(rectF, cm.M(4.0f), cm.M(4.0f), paint4);
                    }
                    i4 = nk4.i(this, i4);
                    int i11 = i6 + 1;
                    if (this.H && i11 >= this.O) {
                        break;
                    }
                    i6 = i11;
                }
            } else if (getViewType() == 24) {
                while (i4 <= getMeasuredHeight()) {
                    canvas2.drawCircle(a(cm.M(10.0f) + M18), le9.w(10.0f, i4, M18), cm.M(14.0f), paint4);
                    canvas2.save();
                    canvas2.translate(0.0f, -cm.M(4.0f));
                    rectF.set(cm.M(50.0f), cm.M(16.0f) + i4, cm.M(148.0f), cm.M(24.0f) + i4);
                    b(rectF);
                    canvas2.drawRoundRect(rectF, cm.M(4.0f), cm.M(4.0f), paint4);
                    rectF.set(cm.M(50.0f), cm.M(38.0f) + i4, cm.M(268.0f), cm.M(46.0f) + i4);
                    b(rectF);
                    canvas2.drawRoundRect(rectF, cm.M(4.0f), cm.M(4.0f), paint4);
                    if (hwa.l1) {
                        rectF.set(cm.M(50.0f), cm.M(54.0f) + i4, cm.M(220.0f), cm.M(62.0f) + i4);
                        b(rectF);
                        canvas2.drawRoundRect(rectF, cm.M(4.0f), cm.M(4.0f), paint4);
                    }
                    if (this.x) {
                        rectF.set(getMeasuredWidth() - cm.M(50.0f), cm.M(16.0f) + i4, getMeasuredWidth() - cm.M(12.0f), cm.M(24.0f) + i4);
                        b(rectF);
                        canvas2.drawRoundRect(rectF, cm.M(4.0f), cm.M(4.0f), paint4);
                    }
                    canvas2.restore();
                    i4 += c(getMeasuredWidth());
                    int i12 = i6 + 1;
                    if (this.H && i12 >= this.O) {
                        break;
                    }
                    i6 = i12;
                }
            } else if (getViewType() == 18) {
                int i13 = i4;
                while (i13 <= getMeasuredHeight()) {
                    canvas2.drawCircle(a(le9.w(9.0f, this.K, M17)), cm.M(32.0f) + i13, cm.M(25.0f), paint4);
                    if (i6 % 2 == 0) {
                        i3 = 52;
                    } else {
                        i3 = 72;
                    }
                    rectF.set(cm.M(76.0f), cm.M(20.0f) + i13, cm.M(i3 + 76), cm.M(28.0f) + i13);
                    b(rectF);
                    canvas2.drawRoundRect(rectF, cm.M(4.0f), cm.M(4.0f), paint4);
                    rectF.set(cm.M(i3 + 84), cm.M(20.0f) + i13, cm.M(i3 + 168), cm.M(28.0f) + i13);
                    b(rectF);
                    canvas2.drawRoundRect(rectF, cm.M(4.0f), cm.M(4.0f), paint4);
                    rectF.set(cm.M(76.0f), cm.M(42.0f) + i13, cm.M(140.0f), cm.M(50.0f) + i13);
                    b(rectF);
                    canvas2.drawRoundRect(rectF, cm.M(4.0f), cm.M(4.0f), paint4);
                    Canvas canvas3 = canvas2;
                    Paint paint6 = paint4;
                    canvas3.drawLine(cm.M(76.0f), nk4.i(this, i13), getMeasuredWidth(), nk4.i(this, i13), paint6);
                    canvas2 = canvas3;
                    i13 = nk4.i(this, i13);
                    int i14 = i6 + 1;
                    if (this.H && i14 >= this.O) {
                        break;
                    }
                    i6 = i14;
                    paint4 = paint6;
                }
            } else {
                Paint paint7 = paint4;
                float f10 = 10.0f;
                float f11 = 6.0f;
                if (getViewType() != 37 && getViewType() != 38) {
                    if (getViewType() == 19) {
                        int i15 = i4;
                        while (i15 <= getMeasuredHeight()) {
                            canvas2.drawCircle(a(le9.w(9.0f, this.K, M16)), cm.M(29.0f) + i15, cm.M(20.0f), paint7);
                            if (i6 % 2 == 0) {
                                i2 = 92;
                            } else {
                                i2 = 128;
                            }
                            rectF.set(cm.M(76.0f), cm.M(16.0f) + i15, cm.M(i2 + 76), cm.M(24.0f) + i15);
                            b(rectF);
                            canvas2.drawRoundRect(rectF, cm.M(4.0f), cm.M(4.0f), paint7);
                            rectF.set(cm.M(76.0f), cm.M(38.0f) + i15, cm.M(240.0f), cm.M(46.0f) + i15);
                            b(rectF);
                            canvas2.drawRoundRect(rectF, cm.M(4.0f), cm.M(4.0f), paint7);
                            Canvas canvas4 = canvas2;
                            Paint paint8 = paint7;
                            canvas4.drawLine(cm.M(76.0f), nk4.i(this, i15), getMeasuredWidth(), nk4.i(this, i15), paint8);
                            canvas2 = canvas4;
                            paint7 = paint8;
                            i15 = nk4.i(this, i15);
                            int i16 = i6 + 1;
                            if (this.H && i16 >= this.O) {
                                break;
                            }
                            i6 = i16;
                        }
                    } else if (getViewType() == 1) {
                        while (i4 <= getMeasuredHeight()) {
                            canvas2.drawCircle(a(cm.M(9.0f) + M15), (cm.M(78.0f) >> 1) + i4, cm.M(25.0f), paint7);
                            rectF.set(cm.M(68.0f), cm.M(20.0f) + i4, cm.M(140.0f), cm.M(28.0f) + i4);
                            b(rectF);
                            canvas2.drawRoundRect(rectF, cm.M(4.0f), cm.M(4.0f), paint7);
                            rectF.set(cm.M(68.0f), cm.M(42.0f) + i4, cm.M(260.0f), cm.M(50.0f) + i4);
                            b(rectF);
                            canvas2.drawRoundRect(rectF, cm.M(4.0f), cm.M(4.0f), paint7);
                            if (this.x) {
                                rectF.set(getMeasuredWidth() - cm.M(50.0f), cm.M(20.0f) + i4, getMeasuredWidth() - cm.M(12.0f), cm.M(28.0f) + i4);
                                b(rectF);
                                canvas2.drawRoundRect(rectF, cm.M(4.0f), cm.M(4.0f), paint7);
                            }
                            i4 = nk4.i(this, i4);
                            int i17 = i6 + 1;
                            if (this.H && i17 >= this.O) {
                                break;
                            }
                            i6 = i17;
                        }
                    } else if (getViewType() != 2 && getViewType() != 27) {
                        if (getViewType() == 3) {
                            while (i4 <= getMeasuredHeight()) {
                                rectF.set(cm.M(12.0f), cm.M(8.0f) + i4, cm.M(52.0f), cm.M(48.0f) + i4);
                                b(rectF);
                                canvas2.drawRoundRect(rectF, cm.M(4.0f), cm.M(4.0f), paint7);
                                rectF.set(cm.M(68.0f), cm.M(12.0f) + i4, cm.M(140.0f), cm.M(20.0f) + i4);
                                b(rectF);
                                canvas2.drawRoundRect(rectF, cm.M(4.0f), cm.M(4.0f), paint7);
                                rectF.set(cm.M(68.0f), cm.M(34.0f) + i4, cm.M(260.0f), cm.M(42.0f) + i4);
                                b(rectF);
                                canvas2.drawRoundRect(rectF, cm.M(4.0f), cm.M(4.0f), paint7);
                                if (this.x) {
                                    rectF.set(getMeasuredWidth() - cm.M(50.0f), cm.M(12.0f) + i4, getMeasuredWidth() - cm.M(12.0f), cm.M(20.0f) + i4);
                                    b(rectF);
                                    canvas2.drawRoundRect(rectF, cm.M(4.0f), cm.M(4.0f), paint7);
                                }
                                i4 = nk4.i(this, i4);
                                int i18 = i6 + 1;
                                if (this.H && i18 >= this.O) {
                                    break;
                                }
                                i6 = i18;
                            }
                        } else if (getViewType() == 4) {
                            while (i4 <= getMeasuredHeight()) {
                                canvas2.drawCircle(a(cm.M(12.0f) + M14), le9.w(6.0f, i4, M14), cm.M(44.0f) >> 1, paint7);
                                rectF.set(cm.M(68.0f), cm.M(12.0f) + i4, cm.M(140.0f), cm.M(20.0f) + i4);
                                b(rectF);
                                canvas2.drawRoundRect(rectF, cm.M(4.0f), cm.M(4.0f), paint7);
                                rectF.set(cm.M(68.0f), cm.M(34.0f) + i4, cm.M(260.0f), cm.M(42.0f) + i4);
                                b(rectF);
                                canvas2.drawRoundRect(rectF, cm.M(4.0f), cm.M(4.0f), paint7);
                                if (this.x) {
                                    rectF.set(getMeasuredWidth() - cm.M(50.0f), cm.M(12.0f) + i4, getMeasuredWidth() - cm.M(12.0f), cm.M(20.0f) + i4);
                                    b(rectF);
                                    canvas2.drawRoundRect(rectF, cm.M(4.0f), cm.M(4.0f), paint7);
                                }
                                i4 = nk4.i(this, i4);
                                int i19 = i6 + 1;
                                if (this.H && i19 >= this.O) {
                                    break;
                                }
                                i6 = i19;
                            }
                        } else if (getViewType() == 5) {
                            while (i4 <= getMeasuredHeight()) {
                                rectF.set(cm.M(10.0f), cm.M(11.0f) + i4, cm.M(62.0f), cm.M(63.0f) + i4);
                                b(rectF);
                                canvas2.drawRoundRect(rectF, cm.M(4.0f), cm.M(4.0f), paint7);
                                rectF.set(cm.M(68.0f), cm.M(12.0f) + i4, cm.M(140.0f), cm.M(20.0f) + i4);
                                b(rectF);
                                canvas2.drawRoundRect(rectF, cm.M(4.0f), cm.M(4.0f), paint7);
                                rectF.set(cm.M(68.0f), cm.M(34.0f) + i4, cm.M(268.0f), cm.M(42.0f) + i4);
                                b(rectF);
                                canvas2.drawRoundRect(rectF, cm.M(4.0f), cm.M(4.0f), paint7);
                                rectF.set(cm.M(68.0f), cm.M(54.0f) + i4, cm.M(188.0f), cm.M(62.0f) + i4);
                                b(rectF);
                                canvas2.drawRoundRect(rectF, cm.M(4.0f), cm.M(4.0f), paint7);
                                if (this.x) {
                                    rectF.set(getMeasuredWidth() - cm.M(50.0f), cm.M(12.0f) + i4, getMeasuredWidth() - cm.M(12.0f), cm.M(20.0f) + i4);
                                    b(rectF);
                                    canvas2.drawRoundRect(rectF, cm.M(4.0f), cm.M(4.0f), paint7);
                                }
                                i4 = nk4.i(this, i4);
                                int i20 = i6 + 1;
                                if (this.H && i20 >= this.O) {
                                    break;
                                }
                                i6 = i20;
                            }
                        } else if (getViewType() != 6 && getViewType() != 10) {
                            if (getViewType() == 29) {
                                while (i4 <= getMeasuredHeight()) {
                                    canvas2.drawCircle(a(le9.w(9.0f, this.K, M13)), (cm.M(64.0f) >> 1) + i4, cm.M(23.0f), paint7);
                                    rectF.set(cm.M(68.0f) + this.K, cm.M(17.0f) + i4, cm.M(260.0f) + this.K, cm.M(25.0f) + i4);
                                    b(rectF);
                                    canvas2.drawRoundRect(rectF, cm.M(4.0f), cm.M(4.0f), paint7);
                                    rectF.set(cm.M(68.0f) + this.K, cm.M(39.0f) + i4, cm.M(140.0f) + this.K, cm.M(47.0f) + i4);
                                    b(rectF);
                                    canvas2.drawRoundRect(rectF, cm.M(4.0f), cm.M(4.0f), paint7);
                                    i4 = nk4.i(this, i4);
                                    int i21 = i6 + 1;
                                    if (this.H && i21 >= this.O) {
                                        break;
                                    }
                                    i6 = i21;
                                }
                            } else if (getViewType() == 33) {
                                while (i4 <= getMeasuredHeight()) {
                                    canvas2.drawCircle(a(le9.w(13.0f, this.K, M12)), (cm.M(58.0f) >> 1) + i4, cm.M(23.0f), paint7);
                                    rectF.set(cm.M(72.0f) + this.K, cm.M(17.0f) + i4, cm.M(260.0f) + this.K, cm.M(25.0f) + i4);
                                    b(rectF);
                                    canvas2.drawRoundRect(rectF, cm.M(4.0f), cm.M(4.0f), paint7);
                                    rectF.set(cm.M(72.0f) + this.K, cm.M(39.0f) + i4, cm.M(140.0f) + this.K, cm.M(47.0f) + i4);
                                    b(rectF);
                                    canvas2.drawRoundRect(rectF, cm.M(4.0f), cm.M(4.0f), paint7);
                                    i4 = nk4.i(this, i4);
                                    int i22 = i6 + 1;
                                    if (this.H && i22 >= this.O) {
                                        break;
                                    }
                                    i6 = i22;
                                }
                            } else if (getViewType() == 30) {
                                while (i4 <= getMeasuredHeight()) {
                                    i4 += c(getMeasuredWidth());
                                    rectF.set(0.0f, i4, getMeasuredWidth(), i4);
                                    b(rectF);
                                    canvas2.drawRect(rectF, paint7);
                                    int i23 = i6 + 1;
                                    if (this.H && i23 >= this.O) {
                                        break;
                                    }
                                    i6 = i23;
                                }
                            } else if (getViewType() == 8) {
                                while (i4 <= getMeasuredHeight()) {
                                    canvas2.drawCircle(a(le9.w(11.0f, this.K, M11)), (cm.M(64.0f) >> 1) + i4, cm.M(23.0f), paint7);
                                    rectF.set(cm.M(68.0f) + this.K, cm.M(17.0f) + i4, cm.M(140.0f) + this.K, cm.M(25.0f) + i4);
                                    b(rectF);
                                    canvas2.drawRoundRect(rectF, cm.M(4.0f), cm.M(4.0f), paint7);
                                    rectF.set(cm.M(68.0f) + this.K, cm.M(39.0f) + i4, cm.M(260.0f) + this.K, cm.M(47.0f) + i4);
                                    b(rectF);
                                    canvas2.drawRoundRect(rectF, cm.M(4.0f), cm.M(4.0f), paint7);
                                    if (this.x) {
                                        rectF.set(getMeasuredWidth() - cm.M(50.0f), cm.M(20.0f) + i4, getMeasuredWidth() - cm.M(12.0f), cm.M(28.0f) + i4);
                                        b(rectF);
                                        canvas2.drawRoundRect(rectF, cm.M(4.0f), cm.M(4.0f), paint7);
                                    }
                                    i4 = nk4.i(this, i4);
                                    int i24 = i6 + 1;
                                    if (this.H && i24 >= this.O) {
                                        break;
                                    }
                                    i6 = i24;
                                }
                            } else if (getViewType() == 9) {
                                while (i4 <= getMeasuredHeight()) {
                                    canvas2.drawCircle(a(cm.M(35.0f)), (c(getMeasuredWidth()) >> 1) + i4, cm.M(32.0f) / 2, paint7);
                                    rectF.set(cm.M(72.0f), cm.M(16.0f) + i4, cm.M(268.0f), cm.M(24.0f) + i4);
                                    b(rectF);
                                    canvas2.drawRoundRect(rectF, cm.M(4.0f), cm.M(4.0f), paint7);
                                    rectF.set(cm.M(72.0f), cm.M(38.0f) + i4, cm.M(140.0f), cm.M(46.0f) + i4);
                                    b(rectF);
                                    canvas2.drawRoundRect(rectF, cm.M(4.0f), cm.M(4.0f), paint7);
                                    if (this.x) {
                                        rectF.set(getMeasuredWidth() - cm.M(50.0f), cm.M(16.0f) + i4, getMeasuredWidth() - cm.M(12.0f), cm.M(24.0f) + i4);
                                        b(rectF);
                                        canvas2.drawRoundRect(rectF, cm.M(4.0f), cm.M(4.0f), paint7);
                                    }
                                    i4 = nk4.i(this, i4);
                                    int i25 = i6 + 1;
                                    if (this.H && i25 >= this.O) {
                                        break;
                                    }
                                    i6 = i25;
                                }
                            } else if (getViewType() == 11) {
                                int i26 = 0;
                                while (i4 <= getMeasuredHeight()) {
                                    rectF.set(cm.M(18.0f), cm.M(14.0f), (getMeasuredWidth() * 0.5f) + cm.M(this.Q[0] * 40.0f), cm.M(8.0f) + cm.M(14.0f));
                                    b(rectF);
                                    canvas2.drawRoundRect(rectF, cm.M(4.0f), cm.M(4.0f), paint7);
                                    rectF.set(getMeasuredWidth() - cm.M(18.0f), cm.M(14.0f), (getMeasuredWidth() - (getMeasuredWidth() * 0.2f)) - cm.M(this.Q[0] * 20.0f), cm.M(8.0f) + cm.M(14.0f));
                                    b(rectF);
                                    canvas2.drawRoundRect(rectF, cm.M(4.0f), cm.M(4.0f), paint7);
                                    i4 = nk4.i(this, i4);
                                    i26++;
                                    if (this.H && i26 >= this.O) {
                                        break;
                                    }
                                }
                            } else if (getViewType() == 12) {
                                int M24 = cm.M(14.0f) + i4;
                                while (M24 <= getMeasuredHeight()) {
                                    int measuredWidth4 = getMeasuredWidth() / 4;
                                    for (int i27 = 0; i27 < 4; i27++) {
                                        float f12 = (measuredWidth4 / 2.0f) + (measuredWidth4 * i27);
                                        canvas2.drawCircle(f12, (cm.M(56.0f) / 2.0f) + cm.M(7.0f) + M24, cm.M(28.0f), paint7);
                                        float M25 = cm.M(16.0f) + cm.M(56.0f) + cm.M(7.0f) + M24;
                                        RectF rectF2 = cm.P;
                                        rectF2.set(f12 - cm.M(24.0f), M25 - cm.M(4.0f), f12 + cm.M(24.0f), M25 + cm.M(4.0f));
                                        canvas2.drawRoundRect(rectF2, cm.M(4.0f), cm.M(4.0f), paint7);
                                    }
                                    M24 = nk4.i(this, M24);
                                    if (this.H) {
                                        break;
                                    }
                                }
                            } else if (getViewType() == 13) {
                                float measuredHeight2 = getMeasuredHeight() / 2.0f;
                                RectF rectF3 = cm.P;
                                rectF3.set(cm.M(40.0f), measuredHeight2 - cm.M(4.0f), getMeasuredWidth() - cm.M(120.0f), cm.M(4.0f) + measuredHeight2);
                                canvas2.drawRoundRect(rectF3, cm.M(4.0f), cm.M(4.0f), paint7);
                                if (this.R == null) {
                                    Paint paint9 = new Paint(1);
                                    this.R = paint9;
                                    paint9.setColor(j6c.t0(j6c.A8));
                                }
                                for (int i28 = 0; i28 < 3; i28++) {
                                    canvas2.drawCircle(le9.y(12.0f, i28, cm.M(13.0f) + (getMeasuredWidth() - cm.M(56.0f))), measuredHeight2, cm.M(13.0f), this.R);
                                    canvas2.drawCircle(le9.y(12.0f, i28, cm.M(13.0f) + (getMeasuredWidth() - cm.M(56.0f))), measuredHeight2, cm.M(12.0f), paint7);
                                }
                            } else {
                                float f13 = 21.0f;
                                if (getViewType() != 14 && getViewType() != 17) {
                                    if (getViewType() == 15) {
                                        int M26 = cm.M(23.0f);
                                        int M27 = cm.M(4.0f);
                                        while (i4 <= getMeasuredHeight()) {
                                            canvas2.drawCircle(a(le9.w(12.0f, this.K, M26)), le9.w(f9, i4, M26), M26, paint7);
                                            rectF.set(cm.M(74.0f) + this.K, cm.M(12.0f) + i4, cm.M(260.0f) + this.K, cm.M(20.0f) + i4);
                                            b(rectF);
                                            float f14 = M27;
                                            canvas2.drawRoundRect(rectF, f14, f14, paint7);
                                            rectF.set(cm.M(74.0f) + this.K, cm.M(36.0f) + i4, cm.M(140.0f) + this.K, cm.M(42.0f) + i4);
                                            b(rectF);
                                            canvas2.drawRoundRect(rectF, f14, f14, paint7);
                                            if (this.a0 > 0.0f) {
                                                rectF.set(cm.M(73.0f) + this.K, cm.M(62.0f) + i4, cm.M(73.0f) + this.K + this.a0, cm.M(94.0f) + i4);
                                                b(rectF);
                                                canvas2.drawRoundRect(rectF, f14, f14, paint7);
                                            }
                                            i4 = nk4.i(this, i4);
                                            int i29 = i6 + 1;
                                            if (this.H && i29 >= this.O) {
                                                break;
                                            }
                                            i6 = i29;
                                            f9 = 8.0f;
                                        }
                                    } else if (getViewType() != 16 && getViewType() != 23) {
                                        int i30 = this.I;
                                        if (i30 == 21) {
                                            while (i4 <= getMeasuredHeight()) {
                                                canvas2.drawCircle(a(cm.M(20.0f) + M10), (cm.M(58.0f) >> 1) + i4, cm.M(46.0f) >> 1, paint7);
                                                rectF.set(cm.M(74.0f), cm.M(16.0f) + i4, cm.M(140.0f), cm.M(24.0f) + i4);
                                                b(rectF);
                                                canvas2.drawRoundRect(rectF, cm.M(4.0f), cm.M(4.0f), paint7);
                                                rectF.set(cm.M(74.0f), cm.M(38.0f) + i4, cm.M(260.0f), cm.M(46.0f) + i4);
                                                b(rectF);
                                                canvas2.drawRoundRect(rectF, cm.M(4.0f), cm.M(4.0f), paint7);
                                                i4 = nk4.i(this, i4);
                                                int i31 = i6 + 1;
                                                if (this.H && i31 >= this.O) {
                                                    break;
                                                }
                                                i6 = i31;
                                            }
                                        } else if (i30 == 22) {
                                            while (i4 <= getMeasuredHeight()) {
                                                canvas2.drawCircle(a(cm.M(20.0f) + M9), le9.w(6.0f, i4, M9), cm.M(48.0f) >> 1, paint7);
                                                rectF.set(cm.M(76.0f), cm.M(16.0f) + i4, cm.M(140.0f), cm.M(24.0f) + i4);
                                                b(rectF);
                                                canvas2.drawRoundRect(rectF, cm.M(4.0f), cm.M(4.0f), paint7);
                                                rectF.set(cm.M(76.0f), cm.M(38.0f) + i4, cm.M(260.0f), cm.M(46.0f) + i4);
                                                b(rectF);
                                                canvas2.drawRoundRect(rectF, cm.M(4.0f), cm.M(4.0f), paint7);
                                                i4 = nk4.i(this, i4);
                                                int i32 = i6 + 1;
                                                if (this.H && i32 >= this.O) {
                                                    break;
                                                }
                                                i6 = i32;
                                            }
                                        } else if (i30 == 25) {
                                            while (i4 <= getMeasuredHeight()) {
                                                canvas2.drawCircle(cm.M(17.0f) + M8, le9.w(6.0f, i4, M8), cm.M(38.0f) >> 1, paint7);
                                                rectF.set(cm.M(76.0f), cm.M(21.0f) + i4, cm.M(220.0f), cm.M(29.0f) + i4);
                                                canvas2.drawRoundRect(rectF, cm.M(4.0f), cm.M(4.0f), paint7);
                                                i4 = nk4.i(this, i4);
                                                int i33 = i6 + 1;
                                                if (this.H && i33 >= this.O) {
                                                    break;
                                                }
                                                i6 = i33;
                                            }
                                        } else if (i30 == 26) {
                                            while (i4 <= getMeasuredHeight()) {
                                                int M28 = cm.M(21.0f) >> 1;
                                                if (on6.a0) {
                                                    M7 = ny6.y(21.0f, getMeasuredWidth(), M28);
                                                } else {
                                                    M7 = cm.M(21.0f) + M28;
                                                }
                                                canvas2.drawCircle(M7, le9.w(16.0f, i4, M28), M28, paint7);
                                                rectF.set(cm.M(60.0f), cm.M(21.0f) + i4, cm.M(190.0f), cm.M(29.0f) + i4);
                                                b(rectF);
                                                canvas2.drawRoundRect(rectF, cm.M(4.0f), cm.M(4.0f), paint7);
                                                rectF.set(getMeasuredWidth() - cm.M(16.0f), cm.M(21.0f) + i4, getMeasuredWidth() - cm.M(62.0f), cm.M(29.0f) + i4);
                                                b(rectF);
                                                canvas2.drawRoundRect(rectF, cm.M(4.0f), cm.M(4.0f), paint7);
                                                i4 = nk4.i(this, i4);
                                                int i34 = i6 + 1;
                                                if (this.H && i34 >= this.O) {
                                                    break;
                                                }
                                                i6 = i34;
                                            }
                                        } else if (getViewType() == 28) {
                                            while (i4 <= getMeasuredHeight()) {
                                                canvas2.drawCircle(a(le9.w(f10, this.K, M6)), (cm.M(58.0f) >> 1) + i4, cm.M(24.0f), paint7);
                                                rectF.set(cm.M(68.0f) + this.K, cm.M(17.0f) + i4, cm.M(260.0f) + this.K, cm.M(25.0f) + i4);
                                                b(rectF);
                                                canvas2.drawRoundRect(rectF, cm.M(4.0f), cm.M(4.0f), paint7);
                                                rectF.set(cm.M(68.0f) + this.K, cm.M(39.0f) + i4, cm.M(140.0f) + this.K, cm.M(47.0f) + i4);
                                                b(rectF);
                                                canvas2.drawRoundRect(rectF, cm.M(4.0f), cm.M(4.0f), paint7);
                                                if (this.x) {
                                                    rectF.set(getMeasuredWidth() - cm.M(50.0f), cm.M(20.0f) + i4, getMeasuredWidth() - cm.M(12.0f), cm.M(28.0f) + i4);
                                                    b(rectF);
                                                    canvas2.drawRoundRect(rectF, cm.M(4.0f), cm.M(4.0f), paint7);
                                                }
                                                i4 = nk4.i(this, i4);
                                                int i35 = i6 + 1;
                                                if (this.H && i35 >= this.O) {
                                                    break;
                                                }
                                                i6 = i35;
                                                f10 = 10.0f;
                                            }
                                        } else if (getViewType() == 31) {
                                            while (i4 <= getMeasuredHeight()) {
                                                int c2 = c(getMeasuredWidth());
                                                float f15 = i4;
                                                rectF.set(cm.M(18.0f) + this.K, ((c2 - cm.M(22.0f)) / 2.0f) + f15, cm.M(40.0f) + this.K, ((cm.M(22.0f) + c2) / 2.0f) + f15);
                                                b(rectF);
                                                canvas2.drawRoundRect(rectF, cm.M(11.0f), cm.M(11.0f), paint7);
                                                rectF.set(cm.M(58.0f) + this.K, ((c2 - cm.M(8.0f)) / 2.0f) + f15, y40.z(19.0f, getMeasuredWidth(), cm.M(132.0f) + this.K), ((cm.M(8.0f) + c2) / 2.0f) + f15);
                                                b(rectF);
                                                canvas2.drawRoundRect(rectF, cm.M(4.0f), cm.M(4.0f), paint7);
                                                i4 += c2;
                                                int i36 = i6 + 1;
                                                if (this.H && i36 >= this.O) {
                                                    break;
                                                }
                                                i6 = i36;
                                            }
                                        } else if (getViewType() == 32) {
                                            while (i4 <= getMeasuredHeight()) {
                                                int c3 = c(getMeasuredWidth());
                                                float f16 = i4;
                                                rectF.set(cm.M(10.0f) + this.K, ((c3 - cm.M(32.0f)) / 2.0f) + f16, cm.M(42.0f) + this.K, ((cm.M(32.0f) + c3) / 2.0f) + f16);
                                                b(rectF);
                                                canvas2.drawRoundRect(rectF, cm.M(6.0f), cm.M(6.0f), paint7);
                                                rectF.set(cm.M(64.0f) + this.K, (((c3 - cm.M(14.0f)) - cm.M(10.0f)) / 2.0f) + f16, y40.z(19.0f, getMeasuredWidth(), cm.M(118.0f) + this.K), ((cm.M(10.0f) + (c3 - cm.M(14.0f))) / 2.0f) + f16);
                                                b(rectF);
                                                canvas2.drawRoundRect(rectF, cm.M(4.0f), cm.M(4.0f), paint7);
                                                rectF.set(cm.M(64.0f) + this.K, (((cm.M(14.0f) + c3) - cm.M(8.0f)) / 2.0f) + f16, y40.z(19.0f, getMeasuredWidth(), cm.M(144.0f) + this.K), ((cm.M(8.0f) + (cm.M(14.0f) + c3)) / 2.0f) + f16);
                                                b(rectF);
                                                canvas2.drawRoundRect(rectF, cm.M(4.0f), cm.M(4.0f), paint7);
                                                i4 += c3;
                                                int i37 = i6 + 1;
                                                if (this.H && i37 >= this.O) {
                                                    break;
                                                }
                                                i6 = i37;
                                            }
                                        } else if (getViewType() == 34 || getViewType() == 35 || getViewType() == 36) {
                                            rectF.set(this.K, this.J, getMeasuredWidth() - this.K, getMeasuredHeight() - this.J);
                                            rectF.inset(cm.M(3.33f), cm.M(4.0f));
                                            canvas2.drawRoundRect(rectF, cm.M(11.0f), cm.M(11.0f), paint7);
                                        }
                                    } else {
                                        int i38 = 0;
                                        while (i4 <= getMeasuredHeight()) {
                                            canvas2.drawCircle(a(le9.w(8.0f, this.K, M4)), cm.M(24.0f) + i4, cm.M(18.0f), paint7);
                                            rectF.set(cm.M(58.0f) + this.K, cm.M(20.0f) + i4, getWidth() - cm.M(53.0f), cm.M(28.0f) + i4);
                                            b(rectF);
                                            canvas2.drawRoundRect(rectF, cm.M(8.0f), cm.M(8.0f), paint7);
                                            if (i38 < 4) {
                                                canvas2.drawCircle(a(ny6.y(12.0f, getWidth(), M5)), cm.M(24.0f) + i4, cm.M(12.0f), paint7);
                                            }
                                            i4 = nk4.i(this, i4);
                                            i38++;
                                            if (this.H && i38 >= this.O) {
                                                break;
                                            }
                                        }
                                        rectF.set(cm.M(8.0f) + this.K, cm.M(20.0f) + i4, getWidth() - cm.M(8.0f), cm.M(28.0f) + i4);
                                        b(rectF);
                                        canvas2.drawRoundRect(rectF, cm.M(8.0f), cm.M(8.0f), paint7);
                                        rectF.set(cm.M(8.0f) + this.K, cm.M(36.0f) + i4, getWidth() - cm.M(53.0f), cm.M(44.0f) + i4);
                                        b(rectF);
                                        canvas2.drawRoundRect(rectF, cm.M(8.0f), cm.M(8.0f), paint7);
                                    }
                                } else {
                                    int M29 = cm.M(12.0f);
                                    int M30 = cm.M(77.0f);
                                    int M31 = cm.M(4.0f);
                                    float M32 = cm.M(21.0f);
                                    float M33 = cm.M(41.0f);
                                    while (M29 < getMeasuredWidth()) {
                                        Paint paint10 = this.R;
                                        if (paint10 == null) {
                                            paint10 = new Paint(i10);
                                            this.R = paint10;
                                        }
                                        paint10.setColor(j6c.u0(j6c.b5, this.P));
                                        RectF rectF4 = cm.P;
                                        int i39 = M29 + M30;
                                        int i40 = i10;
                                        float f17 = f13;
                                        rectF4.set(cm.M(4.0f) + M29, cm.M(4.0f), i39 - cm.M(4.0f), getMeasuredHeight() - cm.M(4.0f));
                                        canvas2.drawRoundRect(rectF4, cm.M(f11), cm.M(f11), paint7);
                                        if (getViewType() == 14) {
                                            float M34 = cm.M(8.0f) + M31;
                                            float f18 = M29;
                                            float M35 = cm.M(22.0f) + M31 + f18;
                                            rectF.set(M35, M34, M35 + M33, M34 + M32);
                                            canvas2.drawRoundRect(rectF, rectF.height() * 0.5f, rectF.height() * 0.5f, this.R);
                                            float M36 = cm.M(4.0f) + M32 + M34;
                                            float M37 = f18 + cm.M(5.0f) + M31;
                                            rectF.set(M37, M36, M37 + M33, M36 + M32);
                                            canvas2.drawRoundRect(rectF, rectF.height() * 0.5f, rectF.height() * 0.5f, this.R);
                                        } else if (getViewType() == 17) {
                                            float M38 = cm.M(5.0f);
                                            float M39 = cm.M(32.0f);
                                            f4 = f11;
                                            float x = fr1.x(M30, M39, f7, M29);
                                            rectF4.set(x, cm.M(f17), M39 + x, cm.M(32.0f) + M3);
                                            canvas2.drawRoundRect(rectF4, M38, M38, this.R);
                                            canvas2.drawCircle((M30 / 2) + M29, getMeasuredHeight() - cm.M(20.0f), cm.M(8.0f), this.R);
                                            M29 = i39;
                                            i10 = i40;
                                            f13 = f17;
                                            f11 = f4;
                                            f7 = 2.0f;
                                        }
                                        f4 = f11;
                                        canvas2.drawCircle((M30 / 2) + M29, getMeasuredHeight() - cm.M(20.0f), cm.M(8.0f), this.R);
                                        M29 = i39;
                                        i10 = i40;
                                        f13 = f17;
                                        f11 = f4;
                                        f7 = 2.0f;
                                    }
                                }
                            }
                        } else {
                            while (i4 <= getMeasuredHeight()) {
                                canvas2.drawCircle(a(le9.w(9.0f, this.K, M2)), (cm.M(64.0f) >> 1) + i4, cm.M(23.0f), paint7);
                                rectF.set(cm.M(68.0f) + this.K, cm.M(17.0f) + i4, cm.M(260.0f) + this.K, cm.M(25.0f) + i4);
                                b(rectF);
                                canvas2.drawRoundRect(rectF, cm.M(4.0f), cm.M(4.0f), paint7);
                                rectF.set(cm.M(68.0f) + this.K, cm.M(39.0f) + i4, cm.M(140.0f) + this.K, cm.M(47.0f) + i4);
                                b(rectF);
                                canvas2.drawRoundRect(rectF, cm.M(4.0f), cm.M(4.0f), paint7);
                                if (this.x) {
                                    rectF.set(getMeasuredWidth() - cm.M(50.0f), cm.M(20.0f) + i4, getMeasuredWidth() - cm.M(12.0f), cm.M(28.0f) + i4);
                                    b(rectF);
                                    canvas2.drawRoundRect(rectF, cm.M(4.0f), cm.M(4.0f), paint7);
                                }
                                i4 = nk4.i(this, i4);
                                int i41 = i6 + 1;
                                if (this.H && i41 >= this.O) {
                                    break;
                                }
                                i6 = i41;
                            }
                        }
                    } else {
                        int i42 = 2;
                        int measuredWidth5 = (getMeasuredWidth() - ((getColumnsCount() - 1) * cm.M(2.0f))) / getColumnsCount();
                        if (getViewType() == 27) {
                            i = (int) (measuredWidth5 * 1.25f);
                        } else {
                            i = measuredWidth5;
                        }
                        int i43 = i4;
                        int i44 = 0;
                        while (true) {
                            if (i43 >= getMeasuredHeight() && !this.H) {
                                break;
                            }
                            int i45 = 0;
                            while (i45 < getColumnsCount()) {
                                if (i44 == 0 && i45 < this.w) {
                                    paint2 = paint7;
                                } else {
                                    paint2 = paint7;
                                    canvas.drawRect((cm.M(2.0f) + measuredWidth5) * i45, i43, M + measuredWidth5, i43 + i, paint2);
                                }
                                i45++;
                                paint7 = paint2;
                            }
                            Paint paint11 = paint7;
                            i43 = le9.w(2.0f, i, i43);
                            i44++;
                            int i46 = i42;
                            if (this.H && i44 >= i46) {
                                break;
                            }
                            i42 = i46;
                            paint7 = paint11;
                        }
                    }
                } else {
                    if (getViewType() == 37) {
                        z = true;
                    } else {
                        z = false;
                    }
                    int c4 = c(getMeasuredWidth());
                    while (i4 <= getMeasuredHeight()) {
                        int i47 = this.K;
                        if (z) {
                            canvas2.drawCircle(cm.M(36.0f) + i47, cm.M(35.0f) + i4, cm.M(23.0f), paint7);
                        } else {
                            rectF.set(cm.M(15.0f) + i47, cm.M(6.0f) + i4, cm.M(61.0f) + this.K, cm.M(52.0f) + i4);
                            canvas2.drawRoundRect(rectF, cm.M(8.0f), cm.M(8.0f), paint7);
                        }
                        float M40 = cm.M(71.0f) + this.K;
                        int measuredWidth6 = getMeasuredWidth();
                        if (z) {
                            f = 76.0f;
                        } else {
                            f = 20.0f;
                        }
                        float max = Math.max(M40, measuredWidth6 - cm.M(f));
                        rectF.set(M40, cm.M(14.0f) + i4, Math.min(cm.M(100.0f) + M40, max), cm.M(22.0f) + i4);
                        canvas2.drawRoundRect(rectF, cm.M(4.0f), cm.M(4.0f), paint7);
                        if (z) {
                            f2 = 33.0f;
                        } else {
                            f2 = 36.0f;
                        }
                        float M41 = cm.M(f2) + i4;
                        float min = Math.min(cm.M(140.0f) + M40, max);
                        if (z) {
                            f3 = 41.0f;
                        } else {
                            f3 = 44.0f;
                        }
                        rectF.set(M40, M41, min, cm.M(f3) + i4);
                        canvas2.drawRoundRect(rectF, cm.M(4.0f), cm.M(4.0f), paint7);
                        if (z) {
                            rectF.set(M40, cm.M(51.0f) + i4, Math.min(cm.M(80.0f) + M40, max), cm.M(59.0f) + i4);
                            canvas2.drawRoundRect(rectF, cm.M(4.0f), cm.M(4.0f), paint7);
                            if (getMeasuredWidth() - cm.M(68.0f) >= M40) {
                                rectF.set(getMeasuredWidth() - cm.M(68.0f), cm.M(15.0f) + i4, getMeasuredWidth() - cm.M(20.0f), cm.M(23.0f) + i4);
                                canvas2.drawRoundRect(rectF, cm.M(4.0f), cm.M(4.0f), paint7);
                            }
                        }
                        i4 += c4;
                        int i48 = i6 + 1;
                        if (this.H && i48 >= this.O) {
                            break;
                        }
                        i6 = i48;
                    }
                }
            }
        }
        invalidate();
    }

    @Override
    public void onMeasure(int i, int i2) {
        if (this.H) {
            int i3 = this.O;
            if (i3 > 1 && this.W) {
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(getAdditionalHeight() + (c(View.MeasureSpec.getSize(i)) * this.O), 1073741824));
                return;
            } else if (i3 > 1 && View.MeasureSpec.getSize(i2) > 0) {
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(getAdditionalHeight() + Math.min(View.MeasureSpec.getSize(i2), c(View.MeasureSpec.getSize(i)) * this.O), 1073741824));
                return;
            } else {
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(getAdditionalHeight() + c(View.MeasureSpec.getSize(i)), 1073741824));
                return;
            }
        }
        super.onMeasure(i, i2);
    }

    public void setGlobalGradientView(js4 js4Var) {
        this.V = js4Var;
    }

    public void setIgnoreHeightCheck(boolean z) {
        this.W = z;
    }

    public void setIsSingleCell(boolean z) {
        this.H = z;
    }

    public void setItemsCount(int i) {
        this.O = i;
    }

    public void setMemberRequestButton(boolean z) {
        int i;
        TextPaint textPaint = new TextPaint(1);
        textPaint.setTypeface(cm.o());
        textPaint.setTextSize(cm.M(14.0f));
        float M = cm.M(34.0f);
        if (z) {
            i = 2131754371;
        } else {
            i = 2131754366;
        }
        this.a0 = textPaint.measureText(on6.M0(i, null)) + M;
    }

    public void setPaddingLeft(int i) {
        this.K = i;
        invalidate();
    }

    public void setPaddingTop(int i) {
        this.J = i;
        invalidate();
    }

    public void setUseHeaderOffset(boolean z) {
        this.y = z;
    }

    public void setViewType(int i) {
        this.I = i;
        if (i == 11) {
            Random random = new Random();
            this.Q = new float[2];
            for (int i2 = 0; i2 < 2; i2++) {
                this.Q[i2] = Math.abs(random.nextInt() % 1000) / 1000.0f;
            }
        }
        invalidate();
    }

    @Override
    public final void updateColors() {
        LinearGradient linearGradient;
        int i;
        js4 js4Var = this.V;
        if (js4Var != null) {
            js4Var.updateColors();
            return;
        }
        int i2 = this.L;
        f6c f6cVar = this.P;
        int u0 = j6c.u0(i2, f6cVar);
        int u02 = j6c.u0(this.M, f6cVar);
        if (this.s == u02 && this.r == u0) {
            return;
        }
        this.r = u0;
        this.s = u02;
        int i3 = this.I;
        if (i3 != 34 && i3 != 35 && i3 != 36) {
            if (!this.H && i3 != 13 && i3 != 14 && i3 != 17) {
                this.a = cm.M(600.0f);
            } else {
                this.a = cm.M(200.0f);
            }
        } else {
            this.a = cm.q.x;
        }
        if (!this.H && (i = this.I) != 13 && i != 14 && i != 17) {
            linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, this.a, new int[]{u02, u0, u0, u02}, new float[]{0.0f, 0.4f, 0.6f, 1.0f}, Shader.TileMode.CLAMP);
            this.b = linearGradient;
        } else {
            LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, this.a, 0.0f, new int[]{u02, u0, u0, u02}, new float[]{0.0f, 0.4f, 0.6f, 1.0f}, Shader.TileMode.CLAMP);
            this.b = linearGradient2;
            linearGradient = linearGradient2;
        }
        this.c.setShader(linearGradient);
    }

    public js4(Context context) {
        this(context, null);
    }
}
