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
public class kp4 extends View implements tie {
    public boolean H;
    public int I;
    public int J;
    public int K;
    public int L;
    public int M;
    public int N;
    public int O;
    public final wie P;
    public float[] Q;
    public Paint R;
    public int S;
    public int T;
    public float U;
    public kp4 V;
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

    public kp4(Context context, wie wieVar) {
        super(context);
        this.c = new Paint();
        this.d = new Paint();
        this.n = new RectF();
        this.x = true;
        this.L = aje.A8;
        this.M = aje.c6;
        this.N = -1;
        this.O = 1;
        this.P = wieVar;
        this.h = new Matrix();
    }

    public final float a(float f) {
        if (ki6.a0) {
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
        if (ki6.a0) {
            rectF.left = getMeasuredWidth() - rectF.left;
            rectF.right = getMeasuredWidth() - rectF.right;
        }
    }

    public final int c(int i) {
        int i2;
        int i3;
        switch (getViewType()) {
            case 1:
                return nm.M(78.0f) + 1;
            case 2:
                return nm.M(2.0f) + ((i - ((getColumnsCount() - 1) * nm.M(2.0f))) / getColumnsCount());
            case 3:
            case 4:
                return nm.M(56.0f);
            case 5:
                return nm.M(80.0f);
            case 6:
            case 18:
                return nm.M(64.0f);
            case 7:
                if (fna.l1) {
                    i2 = 78;
                } else {
                    i2 = 72;
                }
                return nm.M(i2 + 1);
            case 8:
                return nm.M(61.0f);
            case 9:
                return nm.M(66.0f);
            case 10:
                return nm.M(58.0f);
            case 11:
                return nm.M(36.0f);
            case 12:
                return nm.M(103.0f);
            case 13:
            case 14:
            case 17:
            case 20:
            case 27:
            default:
                return 0;
            case 15:
                return nm.M(107.0f);
            case 16:
            case 23:
                return nm.M(50.0f);
            case 19:
                return nm.M(58.0f);
            case 21:
                return nm.M(58.0f);
            case 22:
                return nm.M(60.0f);
            case 24:
                if (fna.l1) {
                    i3 = 76;
                } else {
                    i3 = 64;
                }
                return nm.M(i3 + 1);
            case 25:
                return nm.M(51.0f);
            case 26:
                return nm.M(50.0f) + 1;
            case 28:
                return nm.M(58.0f);
            case 29:
                return nm.M(60.0f) + 1;
            case 30:
                return nm.M(32.0f);
            case 31:
                return nm.M(48.0f) + 1;
            case 32:
                return nm.M(56.0f) + 1;
            case 33:
                return nm.M(58.0f);
            case 34:
                return nm.M(140.0f);
            case 35:
                return nm.M(112.0f);
            case 36:
                return nm.M(108.0f);
            case 37:
                return nm.M(73.0f);
            case 38:
                return nm.M(58.0f);
            case 39:
                return nm.M(99.0f);
        }
    }

    public final int d(int i) {
        return aje.u0(i, this.P);
    }

    public final void e(int i, int i2, int i3) {
        this.L = i;
        this.M = i2;
        this.N = i3;
        invalidate();
    }

    public final void f() {
        kp4 kp4Var = this.V;
        if (kp4Var != null) {
            kp4Var.f();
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
            i = Math.max(i, nm.q.x);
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
                kp4 kp4Var = this.V;
                int measuredWidth = view.getMeasuredWidth();
                int measuredHeight = view.getMeasuredHeight();
                kp4Var.S = measuredWidth;
                kp4Var.T = measuredHeight;
                kp4Var.U = -getX();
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
            int M20 = nm.M(32.0f) + i4;
            int i5 = this.N;
            Paint paint5 = this.d;
            if (i5 >= 0) {
                paint5.setColor(d(i5));
            }
            float measuredWidth2 = getMeasuredWidth();
            float M21 = nm.M(32.0f);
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
            if (ki6.a0) {
                canvas2.scale(-1.0f, 1.0f, getMeasuredWidth() / 2.0f, 0.0f);
            }
            int i7 = 0;
            while (i4 < getMeasuredHeight()) {
                canvas2.drawCircle(nm.M(22.0f), nm.M(18.0f) + i4, nm.M(f6), paint4);
                rectF.set(nm.M(36.0f), nm.M(12.0f) + i4, nm.M(128.0f), nm.M(24.0f) + i4);
                canvas2.drawRoundRect(rectF, nm.M(4.0f), nm.M(4.0f), paint4);
                rectF.set(getMeasuredWidth() - nm.M(83.0f), nm.M(10.0f) + i4, getMeasuredWidth() - nm.M(11.0f), nm.M(82.0f) + i4);
                canvas2.drawRoundRect(rectF, nm.M(f6), nm.M(f6), paint4);
                int i8 = 0;
                while (i8 < 3) {
                    float M22 = nm.M(14.0f);
                    int i9 = i8 * 18;
                    float M23 = nm.M(i9 + 33) + i4;
                    int measuredWidth3 = getMeasuredWidth();
                    if (i8 == 2) {
                        f5 = 136.0f;
                    } else {
                        f5 = 100.0f;
                    }
                    rectF.set(M22, M23, measuredWidth3 - nm.M(f5), nm.M(i9 + 45) + i4);
                    canvas2.drawRoundRect(rectF, nm.M(4.0f), nm.M(4.0f), paint4);
                    i8++;
                    f6 = f6;
                }
                float f8 = f6;
                i4 = rh4.i(this, i4);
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
                    canvas2.drawCircle(a(nm.M(10.0f) + M19), (c >> 1) + i4, nm.M(28.0f), paint4);
                    rectF.set(nm.M(76.0f), nm.M(16.0f) + i4, nm.M(148.0f), nm.M(24.0f) + i4);
                    b(rectF);
                    canvas2.drawRoundRect(rectF, nm.M(4.0f), nm.M(4.0f), paint4);
                    rectF.set(nm.M(76.0f), nm.M(38.0f) + i4, nm.M(268.0f), nm.M(46.0f) + i4);
                    b(rectF);
                    canvas2.drawRoundRect(rectF, nm.M(4.0f), nm.M(4.0f), paint4);
                    if (fna.l1) {
                        rectF.set(nm.M(76.0f), nm.M(54.0f) + i4, nm.M(220.0f), nm.M(62.0f) + i4);
                        b(rectF);
                        canvas2.drawRoundRect(rectF, nm.M(4.0f), nm.M(4.0f), paint4);
                    }
                    if (this.x) {
                        rectF.set(getMeasuredWidth() - nm.M(50.0f), nm.M(16.0f) + i4, getMeasuredWidth() - nm.M(12.0f), nm.M(24.0f) + i4);
                        b(rectF);
                        canvas2.drawRoundRect(rectF, nm.M(4.0f), nm.M(4.0f), paint4);
                    }
                    i4 = rh4.i(this, i4);
                    int i11 = i6 + 1;
                    if (this.H && i11 >= this.O) {
                        break;
                    }
                    i6 = i11;
                }
            } else if (getViewType() == 24) {
                while (i4 <= getMeasuredHeight()) {
                    canvas2.drawCircle(a(nm.M(10.0f) + M18), g59.v(10.0f, i4, M18), nm.M(14.0f), paint4);
                    canvas2.save();
                    canvas2.translate(0.0f, -nm.M(4.0f));
                    rectF.set(nm.M(50.0f), nm.M(16.0f) + i4, nm.M(148.0f), nm.M(24.0f) + i4);
                    b(rectF);
                    canvas2.drawRoundRect(rectF, nm.M(4.0f), nm.M(4.0f), paint4);
                    rectF.set(nm.M(50.0f), nm.M(38.0f) + i4, nm.M(268.0f), nm.M(46.0f) + i4);
                    b(rectF);
                    canvas2.drawRoundRect(rectF, nm.M(4.0f), nm.M(4.0f), paint4);
                    if (fna.l1) {
                        rectF.set(nm.M(50.0f), nm.M(54.0f) + i4, nm.M(220.0f), nm.M(62.0f) + i4);
                        b(rectF);
                        canvas2.drawRoundRect(rectF, nm.M(4.0f), nm.M(4.0f), paint4);
                    }
                    if (this.x) {
                        rectF.set(getMeasuredWidth() - nm.M(50.0f), nm.M(16.0f) + i4, getMeasuredWidth() - nm.M(12.0f), nm.M(24.0f) + i4);
                        b(rectF);
                        canvas2.drawRoundRect(rectF, nm.M(4.0f), nm.M(4.0f), paint4);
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
                    canvas2.drawCircle(a(g59.v(9.0f, this.K, M17)), nm.M(32.0f) + i13, nm.M(25.0f), paint4);
                    if (i6 % 2 == 0) {
                        i3 = 52;
                    } else {
                        i3 = 72;
                    }
                    rectF.set(nm.M(76.0f), nm.M(20.0f) + i13, nm.M(i3 + 76), nm.M(28.0f) + i13);
                    b(rectF);
                    canvas2.drawRoundRect(rectF, nm.M(4.0f), nm.M(4.0f), paint4);
                    rectF.set(nm.M(i3 + 84), nm.M(20.0f) + i13, nm.M(i3 + 168), nm.M(28.0f) + i13);
                    b(rectF);
                    canvas2.drawRoundRect(rectF, nm.M(4.0f), nm.M(4.0f), paint4);
                    rectF.set(nm.M(76.0f), nm.M(42.0f) + i13, nm.M(140.0f), nm.M(50.0f) + i13);
                    b(rectF);
                    canvas2.drawRoundRect(rectF, nm.M(4.0f), nm.M(4.0f), paint4);
                    Canvas canvas3 = canvas2;
                    Paint paint6 = paint4;
                    canvas3.drawLine(nm.M(76.0f), rh4.i(this, i13), getMeasuredWidth(), rh4.i(this, i13), paint6);
                    canvas2 = canvas3;
                    i13 = rh4.i(this, i13);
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
                            canvas2.drawCircle(a(g59.v(9.0f, this.K, M16)), nm.M(29.0f) + i15, nm.M(20.0f), paint7);
                            if (i6 % 2 == 0) {
                                i2 = 92;
                            } else {
                                i2 = 128;
                            }
                            rectF.set(nm.M(76.0f), nm.M(16.0f) + i15, nm.M(i2 + 76), nm.M(24.0f) + i15);
                            b(rectF);
                            canvas2.drawRoundRect(rectF, nm.M(4.0f), nm.M(4.0f), paint7);
                            rectF.set(nm.M(76.0f), nm.M(38.0f) + i15, nm.M(240.0f), nm.M(46.0f) + i15);
                            b(rectF);
                            canvas2.drawRoundRect(rectF, nm.M(4.0f), nm.M(4.0f), paint7);
                            Canvas canvas4 = canvas2;
                            Paint paint8 = paint7;
                            canvas4.drawLine(nm.M(76.0f), rh4.i(this, i15), getMeasuredWidth(), rh4.i(this, i15), paint8);
                            canvas2 = canvas4;
                            paint7 = paint8;
                            i15 = rh4.i(this, i15);
                            int i16 = i6 + 1;
                            if (this.H && i16 >= this.O) {
                                break;
                            }
                            i6 = i16;
                        }
                    } else if (getViewType() == 1) {
                        while (i4 <= getMeasuredHeight()) {
                            canvas2.drawCircle(a(nm.M(9.0f) + M15), (nm.M(78.0f) >> 1) + i4, nm.M(25.0f), paint7);
                            rectF.set(nm.M(68.0f), nm.M(20.0f) + i4, nm.M(140.0f), nm.M(28.0f) + i4);
                            b(rectF);
                            canvas2.drawRoundRect(rectF, nm.M(4.0f), nm.M(4.0f), paint7);
                            rectF.set(nm.M(68.0f), nm.M(42.0f) + i4, nm.M(260.0f), nm.M(50.0f) + i4);
                            b(rectF);
                            canvas2.drawRoundRect(rectF, nm.M(4.0f), nm.M(4.0f), paint7);
                            if (this.x) {
                                rectF.set(getMeasuredWidth() - nm.M(50.0f), nm.M(20.0f) + i4, getMeasuredWidth() - nm.M(12.0f), nm.M(28.0f) + i4);
                                b(rectF);
                                canvas2.drawRoundRect(rectF, nm.M(4.0f), nm.M(4.0f), paint7);
                            }
                            i4 = rh4.i(this, i4);
                            int i17 = i6 + 1;
                            if (this.H && i17 >= this.O) {
                                break;
                            }
                            i6 = i17;
                        }
                    } else if (getViewType() != 2 && getViewType() != 27) {
                        if (getViewType() == 3) {
                            while (i4 <= getMeasuredHeight()) {
                                rectF.set(nm.M(12.0f), nm.M(8.0f) + i4, nm.M(52.0f), nm.M(48.0f) + i4);
                                b(rectF);
                                canvas2.drawRoundRect(rectF, nm.M(4.0f), nm.M(4.0f), paint7);
                                rectF.set(nm.M(68.0f), nm.M(12.0f) + i4, nm.M(140.0f), nm.M(20.0f) + i4);
                                b(rectF);
                                canvas2.drawRoundRect(rectF, nm.M(4.0f), nm.M(4.0f), paint7);
                                rectF.set(nm.M(68.0f), nm.M(34.0f) + i4, nm.M(260.0f), nm.M(42.0f) + i4);
                                b(rectF);
                                canvas2.drawRoundRect(rectF, nm.M(4.0f), nm.M(4.0f), paint7);
                                if (this.x) {
                                    rectF.set(getMeasuredWidth() - nm.M(50.0f), nm.M(12.0f) + i4, getMeasuredWidth() - nm.M(12.0f), nm.M(20.0f) + i4);
                                    b(rectF);
                                    canvas2.drawRoundRect(rectF, nm.M(4.0f), nm.M(4.0f), paint7);
                                }
                                i4 = rh4.i(this, i4);
                                int i18 = i6 + 1;
                                if (this.H && i18 >= this.O) {
                                    break;
                                }
                                i6 = i18;
                            }
                        } else if (getViewType() == 4) {
                            while (i4 <= getMeasuredHeight()) {
                                canvas2.drawCircle(a(nm.M(12.0f) + M14), g59.v(6.0f, i4, M14), nm.M(44.0f) >> 1, paint7);
                                rectF.set(nm.M(68.0f), nm.M(12.0f) + i4, nm.M(140.0f), nm.M(20.0f) + i4);
                                b(rectF);
                                canvas2.drawRoundRect(rectF, nm.M(4.0f), nm.M(4.0f), paint7);
                                rectF.set(nm.M(68.0f), nm.M(34.0f) + i4, nm.M(260.0f), nm.M(42.0f) + i4);
                                b(rectF);
                                canvas2.drawRoundRect(rectF, nm.M(4.0f), nm.M(4.0f), paint7);
                                if (this.x) {
                                    rectF.set(getMeasuredWidth() - nm.M(50.0f), nm.M(12.0f) + i4, getMeasuredWidth() - nm.M(12.0f), nm.M(20.0f) + i4);
                                    b(rectF);
                                    canvas2.drawRoundRect(rectF, nm.M(4.0f), nm.M(4.0f), paint7);
                                }
                                i4 = rh4.i(this, i4);
                                int i19 = i6 + 1;
                                if (this.H && i19 >= this.O) {
                                    break;
                                }
                                i6 = i19;
                            }
                        } else if (getViewType() == 5) {
                            while (i4 <= getMeasuredHeight()) {
                                rectF.set(nm.M(10.0f), nm.M(11.0f) + i4, nm.M(62.0f), nm.M(63.0f) + i4);
                                b(rectF);
                                canvas2.drawRoundRect(rectF, nm.M(4.0f), nm.M(4.0f), paint7);
                                rectF.set(nm.M(68.0f), nm.M(12.0f) + i4, nm.M(140.0f), nm.M(20.0f) + i4);
                                b(rectF);
                                canvas2.drawRoundRect(rectF, nm.M(4.0f), nm.M(4.0f), paint7);
                                rectF.set(nm.M(68.0f), nm.M(34.0f) + i4, nm.M(268.0f), nm.M(42.0f) + i4);
                                b(rectF);
                                canvas2.drawRoundRect(rectF, nm.M(4.0f), nm.M(4.0f), paint7);
                                rectF.set(nm.M(68.0f), nm.M(54.0f) + i4, nm.M(188.0f), nm.M(62.0f) + i4);
                                b(rectF);
                                canvas2.drawRoundRect(rectF, nm.M(4.0f), nm.M(4.0f), paint7);
                                if (this.x) {
                                    rectF.set(getMeasuredWidth() - nm.M(50.0f), nm.M(12.0f) + i4, getMeasuredWidth() - nm.M(12.0f), nm.M(20.0f) + i4);
                                    b(rectF);
                                    canvas2.drawRoundRect(rectF, nm.M(4.0f), nm.M(4.0f), paint7);
                                }
                                i4 = rh4.i(this, i4);
                                int i20 = i6 + 1;
                                if (this.H && i20 >= this.O) {
                                    break;
                                }
                                i6 = i20;
                            }
                        } else if (getViewType() != 6 && getViewType() != 10) {
                            if (getViewType() == 29) {
                                while (i4 <= getMeasuredHeight()) {
                                    canvas2.drawCircle(a(g59.v(9.0f, this.K, M13)), (nm.M(64.0f) >> 1) + i4, nm.M(23.0f), paint7);
                                    rectF.set(nm.M(68.0f) + this.K, nm.M(17.0f) + i4, nm.M(260.0f) + this.K, nm.M(25.0f) + i4);
                                    b(rectF);
                                    canvas2.drawRoundRect(rectF, nm.M(4.0f), nm.M(4.0f), paint7);
                                    rectF.set(nm.M(68.0f) + this.K, nm.M(39.0f) + i4, nm.M(140.0f) + this.K, nm.M(47.0f) + i4);
                                    b(rectF);
                                    canvas2.drawRoundRect(rectF, nm.M(4.0f), nm.M(4.0f), paint7);
                                    i4 = rh4.i(this, i4);
                                    int i21 = i6 + 1;
                                    if (this.H && i21 >= this.O) {
                                        break;
                                    }
                                    i6 = i21;
                                }
                            } else if (getViewType() == 33) {
                                while (i4 <= getMeasuredHeight()) {
                                    canvas2.drawCircle(a(g59.v(13.0f, this.K, M12)), (nm.M(58.0f) >> 1) + i4, nm.M(23.0f), paint7);
                                    rectF.set(nm.M(72.0f) + this.K, nm.M(17.0f) + i4, nm.M(260.0f) + this.K, nm.M(25.0f) + i4);
                                    b(rectF);
                                    canvas2.drawRoundRect(rectF, nm.M(4.0f), nm.M(4.0f), paint7);
                                    rectF.set(nm.M(72.0f) + this.K, nm.M(39.0f) + i4, nm.M(140.0f) + this.K, nm.M(47.0f) + i4);
                                    b(rectF);
                                    canvas2.drawRoundRect(rectF, nm.M(4.0f), nm.M(4.0f), paint7);
                                    i4 = rh4.i(this, i4);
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
                                    canvas2.drawCircle(a(g59.v(11.0f, this.K, M11)), (nm.M(64.0f) >> 1) + i4, nm.M(23.0f), paint7);
                                    rectF.set(nm.M(68.0f) + this.K, nm.M(17.0f) + i4, nm.M(140.0f) + this.K, nm.M(25.0f) + i4);
                                    b(rectF);
                                    canvas2.drawRoundRect(rectF, nm.M(4.0f), nm.M(4.0f), paint7);
                                    rectF.set(nm.M(68.0f) + this.K, nm.M(39.0f) + i4, nm.M(260.0f) + this.K, nm.M(47.0f) + i4);
                                    b(rectF);
                                    canvas2.drawRoundRect(rectF, nm.M(4.0f), nm.M(4.0f), paint7);
                                    if (this.x) {
                                        rectF.set(getMeasuredWidth() - nm.M(50.0f), nm.M(20.0f) + i4, getMeasuredWidth() - nm.M(12.0f), nm.M(28.0f) + i4);
                                        b(rectF);
                                        canvas2.drawRoundRect(rectF, nm.M(4.0f), nm.M(4.0f), paint7);
                                    }
                                    i4 = rh4.i(this, i4);
                                    int i24 = i6 + 1;
                                    if (this.H && i24 >= this.O) {
                                        break;
                                    }
                                    i6 = i24;
                                }
                            } else if (getViewType() == 9) {
                                while (i4 <= getMeasuredHeight()) {
                                    canvas2.drawCircle(a(nm.M(35.0f)), (c(getMeasuredWidth()) >> 1) + i4, nm.M(32.0f) / 2, paint7);
                                    rectF.set(nm.M(72.0f), nm.M(16.0f) + i4, nm.M(268.0f), nm.M(24.0f) + i4);
                                    b(rectF);
                                    canvas2.drawRoundRect(rectF, nm.M(4.0f), nm.M(4.0f), paint7);
                                    rectF.set(nm.M(72.0f), nm.M(38.0f) + i4, nm.M(140.0f), nm.M(46.0f) + i4);
                                    b(rectF);
                                    canvas2.drawRoundRect(rectF, nm.M(4.0f), nm.M(4.0f), paint7);
                                    if (this.x) {
                                        rectF.set(getMeasuredWidth() - nm.M(50.0f), nm.M(16.0f) + i4, getMeasuredWidth() - nm.M(12.0f), nm.M(24.0f) + i4);
                                        b(rectF);
                                        canvas2.drawRoundRect(rectF, nm.M(4.0f), nm.M(4.0f), paint7);
                                    }
                                    i4 = rh4.i(this, i4);
                                    int i25 = i6 + 1;
                                    if (this.H && i25 >= this.O) {
                                        break;
                                    }
                                    i6 = i25;
                                }
                            } else if (getViewType() == 11) {
                                int i26 = 0;
                                while (i4 <= getMeasuredHeight()) {
                                    rectF.set(nm.M(18.0f), nm.M(14.0f), (getMeasuredWidth() * 0.5f) + nm.M(this.Q[0] * 40.0f), nm.M(8.0f) + nm.M(14.0f));
                                    b(rectF);
                                    canvas2.drawRoundRect(rectF, nm.M(4.0f), nm.M(4.0f), paint7);
                                    rectF.set(getMeasuredWidth() - nm.M(18.0f), nm.M(14.0f), (getMeasuredWidth() - (getMeasuredWidth() * 0.2f)) - nm.M(this.Q[0] * 20.0f), nm.M(8.0f) + nm.M(14.0f));
                                    b(rectF);
                                    canvas2.drawRoundRect(rectF, nm.M(4.0f), nm.M(4.0f), paint7);
                                    i4 = rh4.i(this, i4);
                                    i26++;
                                    if (this.H && i26 >= this.O) {
                                        break;
                                    }
                                }
                            } else if (getViewType() == 12) {
                                int M24 = nm.M(14.0f) + i4;
                                while (M24 <= getMeasuredHeight()) {
                                    int measuredWidth4 = getMeasuredWidth() / 4;
                                    for (int i27 = 0; i27 < 4; i27++) {
                                        float f12 = (measuredWidth4 / 2.0f) + (measuredWidth4 * i27);
                                        canvas2.drawCircle(f12, (nm.M(56.0f) / 2.0f) + nm.M(7.0f) + M24, nm.M(28.0f), paint7);
                                        float M25 = nm.M(16.0f) + nm.M(56.0f) + nm.M(7.0f) + M24;
                                        RectF rectF2 = nm.P;
                                        rectF2.set(f12 - nm.M(24.0f), M25 - nm.M(4.0f), f12 + nm.M(24.0f), M25 + nm.M(4.0f));
                                        canvas2.drawRoundRect(rectF2, nm.M(4.0f), nm.M(4.0f), paint7);
                                    }
                                    M24 = rh4.i(this, M24);
                                    if (this.H) {
                                        break;
                                    }
                                }
                            } else if (getViewType() == 13) {
                                float measuredHeight2 = getMeasuredHeight() / 2.0f;
                                RectF rectF3 = nm.P;
                                rectF3.set(nm.M(40.0f), measuredHeight2 - nm.M(4.0f), getMeasuredWidth() - nm.M(120.0f), nm.M(4.0f) + measuredHeight2);
                                canvas2.drawRoundRect(rectF3, nm.M(4.0f), nm.M(4.0f), paint7);
                                if (this.R == null) {
                                    Paint paint9 = new Paint(1);
                                    this.R = paint9;
                                    paint9.setColor(aje.t0(aje.A8));
                                }
                                for (int i28 = 0; i28 < 3; i28++) {
                                    canvas2.drawCircle(g59.x(12.0f, i28, nm.M(13.0f) + (getMeasuredWidth() - nm.M(56.0f))), measuredHeight2, nm.M(13.0f), this.R);
                                    canvas2.drawCircle(g59.x(12.0f, i28, nm.M(13.0f) + (getMeasuredWidth() - nm.M(56.0f))), measuredHeight2, nm.M(12.0f), paint7);
                                }
                            } else {
                                float f13 = 21.0f;
                                if (getViewType() != 14 && getViewType() != 17) {
                                    if (getViewType() == 15) {
                                        int M26 = nm.M(23.0f);
                                        int M27 = nm.M(4.0f);
                                        while (i4 <= getMeasuredHeight()) {
                                            canvas2.drawCircle(a(g59.v(12.0f, this.K, M26)), g59.v(f9, i4, M26), M26, paint7);
                                            rectF.set(nm.M(74.0f) + this.K, nm.M(12.0f) + i4, nm.M(260.0f) + this.K, nm.M(20.0f) + i4);
                                            b(rectF);
                                            float f14 = M27;
                                            canvas2.drawRoundRect(rectF, f14, f14, paint7);
                                            rectF.set(nm.M(74.0f) + this.K, nm.M(36.0f) + i4, nm.M(140.0f) + this.K, nm.M(42.0f) + i4);
                                            b(rectF);
                                            canvas2.drawRoundRect(rectF, f14, f14, paint7);
                                            if (this.a0 > 0.0f) {
                                                rectF.set(nm.M(73.0f) + this.K, nm.M(62.0f) + i4, nm.M(73.0f) + this.K + this.a0, nm.M(94.0f) + i4);
                                                b(rectF);
                                                canvas2.drawRoundRect(rectF, f14, f14, paint7);
                                            }
                                            i4 = rh4.i(this, i4);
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
                                                canvas2.drawCircle(a(nm.M(20.0f) + M10), (nm.M(58.0f) >> 1) + i4, nm.M(46.0f) >> 1, paint7);
                                                rectF.set(nm.M(74.0f), nm.M(16.0f) + i4, nm.M(140.0f), nm.M(24.0f) + i4);
                                                b(rectF);
                                                canvas2.drawRoundRect(rectF, nm.M(4.0f), nm.M(4.0f), paint7);
                                                rectF.set(nm.M(74.0f), nm.M(38.0f) + i4, nm.M(260.0f), nm.M(46.0f) + i4);
                                                b(rectF);
                                                canvas2.drawRoundRect(rectF, nm.M(4.0f), nm.M(4.0f), paint7);
                                                i4 = rh4.i(this, i4);
                                                int i31 = i6 + 1;
                                                if (this.H && i31 >= this.O) {
                                                    break;
                                                }
                                                i6 = i31;
                                            }
                                        } else if (i30 == 22) {
                                            while (i4 <= getMeasuredHeight()) {
                                                canvas2.drawCircle(a(nm.M(20.0f) + M9), g59.v(6.0f, i4, M9), nm.M(48.0f) >> 1, paint7);
                                                rectF.set(nm.M(76.0f), nm.M(16.0f) + i4, nm.M(140.0f), nm.M(24.0f) + i4);
                                                b(rectF);
                                                canvas2.drawRoundRect(rectF, nm.M(4.0f), nm.M(4.0f), paint7);
                                                rectF.set(nm.M(76.0f), nm.M(38.0f) + i4, nm.M(260.0f), nm.M(46.0f) + i4);
                                                b(rectF);
                                                canvas2.drawRoundRect(rectF, nm.M(4.0f), nm.M(4.0f), paint7);
                                                i4 = rh4.i(this, i4);
                                                int i32 = i6 + 1;
                                                if (this.H && i32 >= this.O) {
                                                    break;
                                                }
                                                i6 = i32;
                                            }
                                        } else if (i30 == 25) {
                                            while (i4 <= getMeasuredHeight()) {
                                                canvas2.drawCircle(nm.M(17.0f) + M8, g59.v(6.0f, i4, M8), nm.M(38.0f) >> 1, paint7);
                                                rectF.set(nm.M(76.0f), nm.M(21.0f) + i4, nm.M(220.0f), nm.M(29.0f) + i4);
                                                canvas2.drawRoundRect(rectF, nm.M(4.0f), nm.M(4.0f), paint7);
                                                i4 = rh4.i(this, i4);
                                                int i33 = i6 + 1;
                                                if (this.H && i33 >= this.O) {
                                                    break;
                                                }
                                                i6 = i33;
                                            }
                                        } else if (i30 == 26) {
                                            while (i4 <= getMeasuredHeight()) {
                                                int M28 = nm.M(21.0f) >> 1;
                                                if (ki6.a0) {
                                                    M7 = ss6.A(21.0f, getMeasuredWidth(), M28);
                                                } else {
                                                    M7 = nm.M(21.0f) + M28;
                                                }
                                                canvas2.drawCircle(M7, g59.v(16.0f, i4, M28), M28, paint7);
                                                rectF.set(nm.M(60.0f), nm.M(21.0f) + i4, nm.M(190.0f), nm.M(29.0f) + i4);
                                                b(rectF);
                                                canvas2.drawRoundRect(rectF, nm.M(4.0f), nm.M(4.0f), paint7);
                                                rectF.set(getMeasuredWidth() - nm.M(16.0f), nm.M(21.0f) + i4, getMeasuredWidth() - nm.M(62.0f), nm.M(29.0f) + i4);
                                                b(rectF);
                                                canvas2.drawRoundRect(rectF, nm.M(4.0f), nm.M(4.0f), paint7);
                                                i4 = rh4.i(this, i4);
                                                int i34 = i6 + 1;
                                                if (this.H && i34 >= this.O) {
                                                    break;
                                                }
                                                i6 = i34;
                                            }
                                        } else if (getViewType() == 28) {
                                            while (i4 <= getMeasuredHeight()) {
                                                canvas2.drawCircle(a(g59.v(f10, this.K, M6)), (nm.M(58.0f) >> 1) + i4, nm.M(24.0f), paint7);
                                                rectF.set(nm.M(68.0f) + this.K, nm.M(17.0f) + i4, nm.M(260.0f) + this.K, nm.M(25.0f) + i4);
                                                b(rectF);
                                                canvas2.drawRoundRect(rectF, nm.M(4.0f), nm.M(4.0f), paint7);
                                                rectF.set(nm.M(68.0f) + this.K, nm.M(39.0f) + i4, nm.M(140.0f) + this.K, nm.M(47.0f) + i4);
                                                b(rectF);
                                                canvas2.drawRoundRect(rectF, nm.M(4.0f), nm.M(4.0f), paint7);
                                                if (this.x) {
                                                    rectF.set(getMeasuredWidth() - nm.M(50.0f), nm.M(20.0f) + i4, getMeasuredWidth() - nm.M(12.0f), nm.M(28.0f) + i4);
                                                    b(rectF);
                                                    canvas2.drawRoundRect(rectF, nm.M(4.0f), nm.M(4.0f), paint7);
                                                }
                                                i4 = rh4.i(this, i4);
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
                                                rectF.set(nm.M(18.0f) + this.K, ((c2 - nm.M(22.0f)) / 2.0f) + f15, nm.M(40.0f) + this.K, ((nm.M(22.0f) + c2) / 2.0f) + f15);
                                                b(rectF);
                                                canvas2.drawRoundRect(rectF, nm.M(11.0f), nm.M(11.0f), paint7);
                                                rectF.set(nm.M(58.0f) + this.K, ((c2 - nm.M(8.0f)) / 2.0f) + f15, h50.z(19.0f, getMeasuredWidth(), nm.M(132.0f) + this.K), ((nm.M(8.0f) + c2) / 2.0f) + f15);
                                                b(rectF);
                                                canvas2.drawRoundRect(rectF, nm.M(4.0f), nm.M(4.0f), paint7);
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
                                                rectF.set(nm.M(10.0f) + this.K, ((c3 - nm.M(32.0f)) / 2.0f) + f16, nm.M(42.0f) + this.K, ((nm.M(32.0f) + c3) / 2.0f) + f16);
                                                b(rectF);
                                                canvas2.drawRoundRect(rectF, nm.M(6.0f), nm.M(6.0f), paint7);
                                                rectF.set(nm.M(64.0f) + this.K, (((c3 - nm.M(14.0f)) - nm.M(10.0f)) / 2.0f) + f16, h50.z(19.0f, getMeasuredWidth(), nm.M(118.0f) + this.K), ((nm.M(10.0f) + (c3 - nm.M(14.0f))) / 2.0f) + f16);
                                                b(rectF);
                                                canvas2.drawRoundRect(rectF, nm.M(4.0f), nm.M(4.0f), paint7);
                                                rectF.set(nm.M(64.0f) + this.K, (((nm.M(14.0f) + c3) - nm.M(8.0f)) / 2.0f) + f16, h50.z(19.0f, getMeasuredWidth(), nm.M(144.0f) + this.K), ((nm.M(8.0f) + (nm.M(14.0f) + c3)) / 2.0f) + f16);
                                                b(rectF);
                                                canvas2.drawRoundRect(rectF, nm.M(4.0f), nm.M(4.0f), paint7);
                                                i4 += c3;
                                                int i37 = i6 + 1;
                                                if (this.H && i37 >= this.O) {
                                                    break;
                                                }
                                                i6 = i37;
                                            }
                                        } else if (getViewType() == 34 || getViewType() == 35 || getViewType() == 36) {
                                            rectF.set(this.K, this.J, getMeasuredWidth() - this.K, getMeasuredHeight() - this.J);
                                            rectF.inset(nm.M(3.33f), nm.M(4.0f));
                                            canvas2.drawRoundRect(rectF, nm.M(11.0f), nm.M(11.0f), paint7);
                                        }
                                    } else {
                                        int i38 = 0;
                                        while (i4 <= getMeasuredHeight()) {
                                            canvas2.drawCircle(a(g59.v(8.0f, this.K, M4)), nm.M(24.0f) + i4, nm.M(18.0f), paint7);
                                            rectF.set(nm.M(58.0f) + this.K, nm.M(20.0f) + i4, getWidth() - nm.M(53.0f), nm.M(28.0f) + i4);
                                            b(rectF);
                                            canvas2.drawRoundRect(rectF, nm.M(8.0f), nm.M(8.0f), paint7);
                                            if (i38 < 4) {
                                                canvas2.drawCircle(a(ss6.A(12.0f, getWidth(), M5)), nm.M(24.0f) + i4, nm.M(12.0f), paint7);
                                            }
                                            i4 = rh4.i(this, i4);
                                            i38++;
                                            if (this.H && i38 >= this.O) {
                                                break;
                                            }
                                        }
                                        rectF.set(nm.M(8.0f) + this.K, nm.M(20.0f) + i4, getWidth() - nm.M(8.0f), nm.M(28.0f) + i4);
                                        b(rectF);
                                        canvas2.drawRoundRect(rectF, nm.M(8.0f), nm.M(8.0f), paint7);
                                        rectF.set(nm.M(8.0f) + this.K, nm.M(36.0f) + i4, getWidth() - nm.M(53.0f), nm.M(44.0f) + i4);
                                        b(rectF);
                                        canvas2.drawRoundRect(rectF, nm.M(8.0f), nm.M(8.0f), paint7);
                                    }
                                } else {
                                    int M29 = nm.M(12.0f);
                                    int M30 = nm.M(77.0f);
                                    int M31 = nm.M(4.0f);
                                    float M32 = nm.M(21.0f);
                                    float M33 = nm.M(41.0f);
                                    while (M29 < getMeasuredWidth()) {
                                        Paint paint10 = this.R;
                                        if (paint10 == null) {
                                            paint10 = new Paint(i10);
                                            this.R = paint10;
                                        }
                                        paint10.setColor(aje.u0(aje.b5, this.P));
                                        RectF rectF4 = nm.P;
                                        int i39 = M29 + M30;
                                        int i40 = i10;
                                        float f17 = f13;
                                        rectF4.set(nm.M(4.0f) + M29, nm.M(4.0f), i39 - nm.M(4.0f), getMeasuredHeight() - nm.M(4.0f));
                                        canvas2.drawRoundRect(rectF4, nm.M(f11), nm.M(f11), paint7);
                                        if (getViewType() == 14) {
                                            float M34 = nm.M(8.0f) + M31;
                                            float f18 = M29;
                                            float M35 = nm.M(22.0f) + M31 + f18;
                                            rectF.set(M35, M34, M35 + M33, M34 + M32);
                                            canvas2.drawRoundRect(rectF, rectF.height() * 0.5f, rectF.height() * 0.5f, this.R);
                                            float M36 = nm.M(4.0f) + M32 + M34;
                                            float M37 = f18 + nm.M(5.0f) + M31;
                                            rectF.set(M37, M36, M37 + M33, M36 + M32);
                                            canvas2.drawRoundRect(rectF, rectF.height() * 0.5f, rectF.height() * 0.5f, this.R);
                                        } else if (getViewType() == 17) {
                                            float M38 = nm.M(5.0f);
                                            float M39 = nm.M(32.0f);
                                            f4 = f11;
                                            float x = mq1.x(M30, M39, f7, M29);
                                            rectF4.set(x, nm.M(f17), M39 + x, nm.M(32.0f) + M3);
                                            canvas2.drawRoundRect(rectF4, M38, M38, this.R);
                                            canvas2.drawCircle((M30 / 2) + M29, getMeasuredHeight() - nm.M(20.0f), nm.M(8.0f), this.R);
                                            M29 = i39;
                                            i10 = i40;
                                            f13 = f17;
                                            f11 = f4;
                                            f7 = 2.0f;
                                        }
                                        f4 = f11;
                                        canvas2.drawCircle((M30 / 2) + M29, getMeasuredHeight() - nm.M(20.0f), nm.M(8.0f), this.R);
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
                                canvas2.drawCircle(a(g59.v(9.0f, this.K, M2)), (nm.M(64.0f) >> 1) + i4, nm.M(23.0f), paint7);
                                rectF.set(nm.M(68.0f) + this.K, nm.M(17.0f) + i4, nm.M(260.0f) + this.K, nm.M(25.0f) + i4);
                                b(rectF);
                                canvas2.drawRoundRect(rectF, nm.M(4.0f), nm.M(4.0f), paint7);
                                rectF.set(nm.M(68.0f) + this.K, nm.M(39.0f) + i4, nm.M(140.0f) + this.K, nm.M(47.0f) + i4);
                                b(rectF);
                                canvas2.drawRoundRect(rectF, nm.M(4.0f), nm.M(4.0f), paint7);
                                if (this.x) {
                                    rectF.set(getMeasuredWidth() - nm.M(50.0f), nm.M(20.0f) + i4, getMeasuredWidth() - nm.M(12.0f), nm.M(28.0f) + i4);
                                    b(rectF);
                                    canvas2.drawRoundRect(rectF, nm.M(4.0f), nm.M(4.0f), paint7);
                                }
                                i4 = rh4.i(this, i4);
                                int i41 = i6 + 1;
                                if (this.H && i41 >= this.O) {
                                    break;
                                }
                                i6 = i41;
                            }
                        }
                    } else {
                        int i42 = 2;
                        int measuredWidth5 = (getMeasuredWidth() - ((getColumnsCount() - 1) * nm.M(2.0f))) / getColumnsCount();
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
                                    canvas.drawRect((nm.M(2.0f) + measuredWidth5) * i45, i43, M + measuredWidth5, i43 + i, paint2);
                                }
                                i45++;
                                paint7 = paint2;
                            }
                            Paint paint11 = paint7;
                            i43 = g59.v(2.0f, i, i43);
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
                            canvas2.drawCircle(nm.M(36.0f) + i47, nm.M(35.0f) + i4, nm.M(23.0f), paint7);
                        } else {
                            rectF.set(nm.M(15.0f) + i47, nm.M(6.0f) + i4, nm.M(61.0f) + this.K, nm.M(52.0f) + i4);
                            canvas2.drawRoundRect(rectF, nm.M(8.0f), nm.M(8.0f), paint7);
                        }
                        float M40 = nm.M(71.0f) + this.K;
                        int measuredWidth6 = getMeasuredWidth();
                        if (z) {
                            f = 76.0f;
                        } else {
                            f = 20.0f;
                        }
                        float max = Math.max(M40, measuredWidth6 - nm.M(f));
                        rectF.set(M40, nm.M(14.0f) + i4, Math.min(nm.M(100.0f) + M40, max), nm.M(22.0f) + i4);
                        canvas2.drawRoundRect(rectF, nm.M(4.0f), nm.M(4.0f), paint7);
                        if (z) {
                            f2 = 33.0f;
                        } else {
                            f2 = 36.0f;
                        }
                        float M41 = nm.M(f2) + i4;
                        float min = Math.min(nm.M(140.0f) + M40, max);
                        if (z) {
                            f3 = 41.0f;
                        } else {
                            f3 = 44.0f;
                        }
                        rectF.set(M40, M41, min, nm.M(f3) + i4);
                        canvas2.drawRoundRect(rectF, nm.M(4.0f), nm.M(4.0f), paint7);
                        if (z) {
                            rectF.set(M40, nm.M(51.0f) + i4, Math.min(nm.M(80.0f) + M40, max), nm.M(59.0f) + i4);
                            canvas2.drawRoundRect(rectF, nm.M(4.0f), nm.M(4.0f), paint7);
                            if (getMeasuredWidth() - nm.M(68.0f) >= M40) {
                                rectF.set(getMeasuredWidth() - nm.M(68.0f), nm.M(15.0f) + i4, getMeasuredWidth() - nm.M(20.0f), nm.M(23.0f) + i4);
                                canvas2.drawRoundRect(rectF, nm.M(4.0f), nm.M(4.0f), paint7);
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

    public void setGlobalGradientView(kp4 kp4Var) {
        this.V = kp4Var;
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
        textPaint.setTypeface(nm.o());
        textPaint.setTextSize(nm.M(14.0f));
        float M = nm.M(34.0f);
        if (z) {
            i = 2131754371;
        } else {
            i = 2131754366;
        }
        this.a0 = textPaint.measureText(ki6.M0(i, null)) + M;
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
        kp4 kp4Var = this.V;
        if (kp4Var != null) {
            kp4Var.updateColors();
            return;
        }
        int i2 = this.L;
        wie wieVar = this.P;
        int u0 = aje.u0(i2, wieVar);
        int u02 = aje.u0(this.M, wieVar);
        if (this.s == u02 && this.r == u0) {
            return;
        }
        this.r = u0;
        this.s = u02;
        int i3 = this.I;
        if (i3 != 34 && i3 != 35 && i3 != 36) {
            if (!this.H && i3 != 13 && i3 != 14 && i3 != 17) {
                this.a = nm.M(600.0f);
            } else {
                this.a = nm.M(200.0f);
            }
        } else {
            this.a = nm.q.x;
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

    public kp4(Context context) {
        this(context, null);
    }
}
