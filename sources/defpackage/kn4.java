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
public class kn4 extends View implements otb {
    public boolean E;
    public int F;
    public int G;
    public int H;
    public int I;
    public int J;
    public int K;
    public int L;
    public final rtb M;
    public float[] N;
    public Paint O;
    public int P;
    public int Q;
    public float R;
    public kn4 S;
    public boolean T;
    public float U;
    public int a;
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

    public kn4(Context context, rtb rtbVar) {
        super(context);
        this.c = new Paint();
        this.d = new Paint();
        this.n = new RectF();
        this.x = true;
        this.I = wtb.G8;
        this.J = wtb.i6;
        this.K = -1;
        this.L = 1;
        this.M = rtbVar;
        this.h = new Matrix();
    }

    public final float a(float f) {
        if (of6.a0) {
            return getMeasuredWidth() - f;
        }
        return f;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(this.I));
        hashSet.add(Integer.valueOf(this.J));
    }

    public final void b(RectF rectF) {
        if (of6.a0) {
            rectF.left = getMeasuredWidth() - rectF.left;
            rectF.right = getMeasuredWidth() - rectF.right;
        }
    }

    public final int c(int i) {
        int i2;
        int i3;
        switch (getViewType()) {
            case 1:
                return ol.M(78.0f) + 1;
            case 2:
                return ol.M(2.0f) + ((i - ((getColumnsCount() - 1) * ol.M(2.0f))) / getColumnsCount());
            case 3:
            case 4:
                return ol.M(56.0f);
            case 5:
                return ol.M(80.0f);
            case 6:
            case 18:
                return ol.M(64.0f);
            case 7:
                if (lka.k1) {
                    i2 = 78;
                } else {
                    i2 = 72;
                }
                return ol.M(i2 + 1);
            case 8:
                return ol.M(61.0f);
            case 9:
                return ol.M(66.0f);
            case 10:
                return ol.M(58.0f);
            case 11:
                return ol.M(36.0f);
            case 12:
                return ol.M(103.0f);
            case 13:
            case 14:
            case 17:
            case 20:
            case 27:
            default:
                return 0;
            case 15:
                return ol.M(107.0f);
            case 16:
            case 23:
                return ol.M(50.0f);
            case 19:
                return ol.M(58.0f);
            case 21:
                return ol.M(58.0f);
            case 22:
                return ol.M(60.0f);
            case 24:
                if (lka.k1) {
                    i3 = 76;
                } else {
                    i3 = 64;
                }
                return ol.M(i3 + 1);
            case 25:
                return ol.M(51.0f);
            case 26:
                return ol.M(50.0f) + 1;
            case 28:
                return ol.M(58.0f);
            case 29:
                return ol.M(60.0f) + 1;
            case 30:
                return ol.M(32.0f);
            case 31:
                return ol.M(48.0f) + 1;
            case 32:
                return ol.M(56.0f) + 1;
            case 33:
                return ol.M(58.0f);
            case 34:
                return ol.M(140.0f);
            case 35:
                return ol.M(112.0f);
            case 36:
                return ol.M(108.0f);
            case 37:
                return ol.M(73.0f);
            case 38:
                return ol.M(58.0f);
            case 39:
                return ol.M(99.0f);
        }
    }

    public final int d(int i) {
        return wtb.v0(i, this.M);
    }

    public final void e(int i, int i2, int i3) {
        this.I = i;
        this.J = i2;
        this.K = i3;
        invalidate();
    }

    public final void f() {
        kn4 kn4Var = this.S;
        if (kn4Var != null) {
            kn4Var.f();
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
        int i = this.P;
        if (i == 0) {
            i = getMeasuredWidth();
        }
        int i2 = this.F;
        if (i2 == 34 || i2 == 35 || i2 == 36) {
            i = Math.max(i, ol.q.x);
        }
        int i3 = this.Q;
        if (i3 == 0) {
            i3 = getMeasuredHeight();
        }
        this.e = elapsedRealtime;
        boolean z = this.E;
        Matrix matrix = this.h;
        if (!z && this.F != 13 && getViewType() != 14 && getViewType() != 17) {
            int i4 = (int) ((((float) (abs * i3)) / 400.0f) + this.f);
            this.f = i4;
            if (i4 >= (i3 << 1)) {
                i4 = (-this.a) << 1;
                this.f = i4;
            }
            matrix.setTranslate(this.R, i4);
        } else {
            int i5 = (int) ((((float) (abs * i)) / 400.0f) + this.f);
            this.f = i5;
            if (i5 >= (i << 1)) {
                i5 = (-this.a) << 1;
                this.f = i5;
            }
            matrix.setTranslate(i5 + this.R, 0.0f);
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
        return this.F;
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
        if (this.S != null) {
            if (getParent() != null) {
                View view = (View) getParent();
                kn4 kn4Var = this.S;
                int measuredWidth = view.getMeasuredWidth();
                int measuredHeight = view.getMeasuredHeight();
                kn4Var.P = measuredWidth;
                kn4Var.Q = measuredHeight;
                kn4Var.R = -getX();
            }
            paint = this.S.c;
        } else {
            paint = this.c;
        }
        Paint paint4 = paint;
        if (getViewType() == 34 || getViewType() == 35 || getViewType() == 36) {
            this.R = -getX();
        }
        updateColors();
        f();
        int i4 = this.G;
        if (this.y) {
            int M20 = ol.M(32.0f) + i4;
            int i5 = this.K;
            Paint paint5 = this.d;
            if (i5 >= 0) {
                paint5.setColor(d(i5));
            }
            float measuredWidth2 = getMeasuredWidth();
            float M21 = ol.M(32.0f);
            if (this.K >= 0) {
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
            if (of6.a0) {
                canvas2.scale(-1.0f, 1.0f, getMeasuredWidth() / 2.0f, 0.0f);
            }
            int i7 = 0;
            while (i4 < getMeasuredHeight()) {
                canvas2.drawCircle(ol.M(22.0f), ol.M(18.0f) + i4, ol.M(f6), paint4);
                rectF.set(ol.M(36.0f), ol.M(12.0f) + i4, ol.M(128.0f), ol.M(24.0f) + i4);
                canvas2.drawRoundRect(rectF, ol.M(4.0f), ol.M(4.0f), paint4);
                rectF.set(getMeasuredWidth() - ol.M(83.0f), ol.M(10.0f) + i4, getMeasuredWidth() - ol.M(11.0f), ol.M(82.0f) + i4);
                canvas2.drawRoundRect(rectF, ol.M(f6), ol.M(f6), paint4);
                int i8 = 0;
                while (i8 < 3) {
                    float M22 = ol.M(14.0f);
                    int i9 = i8 * 18;
                    float M23 = ol.M(i9 + 33) + i4;
                    int measuredWidth3 = getMeasuredWidth();
                    if (i8 == 2) {
                        f5 = 136.0f;
                    } else {
                        f5 = 100.0f;
                    }
                    rectF.set(M22, M23, measuredWidth3 - ol.M(f5), ol.M(i9 + 45) + i4);
                    canvas2.drawRoundRect(rectF, ol.M(4.0f), ol.M(4.0f), paint4);
                    i8++;
                    f6 = f6;
                }
                float f8 = f6;
                i4 = ig4.h(this, i4);
                if (this.E && (i7 = i7 + 1) >= this.L) {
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
                    canvas2.drawCircle(a(ol.M(10.0f) + M19), (c >> 1) + i4, ol.M(28.0f), paint4);
                    rectF.set(ol.M(76.0f), ol.M(16.0f) + i4, ol.M(148.0f), ol.M(24.0f) + i4);
                    b(rectF);
                    canvas2.drawRoundRect(rectF, ol.M(4.0f), ol.M(4.0f), paint4);
                    rectF.set(ol.M(76.0f), ol.M(38.0f) + i4, ol.M(268.0f), ol.M(46.0f) + i4);
                    b(rectF);
                    canvas2.drawRoundRect(rectF, ol.M(4.0f), ol.M(4.0f), paint4);
                    if (lka.k1) {
                        rectF.set(ol.M(76.0f), ol.M(54.0f) + i4, ol.M(220.0f), ol.M(62.0f) + i4);
                        b(rectF);
                        canvas2.drawRoundRect(rectF, ol.M(4.0f), ol.M(4.0f), paint4);
                    }
                    if (this.x) {
                        rectF.set(getMeasuredWidth() - ol.M(50.0f), ol.M(16.0f) + i4, getMeasuredWidth() - ol.M(12.0f), ol.M(24.0f) + i4);
                        b(rectF);
                        canvas2.drawRoundRect(rectF, ol.M(4.0f), ol.M(4.0f), paint4);
                    }
                    i4 = ig4.h(this, i4);
                    int i11 = i6 + 1;
                    if (this.E && i11 >= this.L) {
                        break;
                    }
                    i6 = i11;
                }
            } else if (getViewType() == 24) {
                while (i4 <= getMeasuredHeight()) {
                    canvas2.drawCircle(a(ol.M(10.0f) + M18), cn9.w(10.0f, i4, M18), ol.M(14.0f), paint4);
                    canvas2.save();
                    canvas2.translate(0.0f, -ol.M(4.0f));
                    rectF.set(ol.M(50.0f), ol.M(16.0f) + i4, ol.M(148.0f), ol.M(24.0f) + i4);
                    b(rectF);
                    canvas2.drawRoundRect(rectF, ol.M(4.0f), ol.M(4.0f), paint4);
                    rectF.set(ol.M(50.0f), ol.M(38.0f) + i4, ol.M(268.0f), ol.M(46.0f) + i4);
                    b(rectF);
                    canvas2.drawRoundRect(rectF, ol.M(4.0f), ol.M(4.0f), paint4);
                    if (lka.k1) {
                        rectF.set(ol.M(50.0f), ol.M(54.0f) + i4, ol.M(220.0f), ol.M(62.0f) + i4);
                        b(rectF);
                        canvas2.drawRoundRect(rectF, ol.M(4.0f), ol.M(4.0f), paint4);
                    }
                    if (this.x) {
                        rectF.set(getMeasuredWidth() - ol.M(50.0f), ol.M(16.0f) + i4, getMeasuredWidth() - ol.M(12.0f), ol.M(24.0f) + i4);
                        b(rectF);
                        canvas2.drawRoundRect(rectF, ol.M(4.0f), ol.M(4.0f), paint4);
                    }
                    canvas2.restore();
                    i4 += c(getMeasuredWidth());
                    int i12 = i6 + 1;
                    if (this.E && i12 >= this.L) {
                        break;
                    }
                    i6 = i12;
                }
            } else if (getViewType() == 18) {
                int i13 = i4;
                while (i13 <= getMeasuredHeight()) {
                    canvas2.drawCircle(a(cn9.w(9.0f, this.H, M17)), ol.M(32.0f) + i13, ol.M(25.0f), paint4);
                    if (i6 % 2 == 0) {
                        i3 = 52;
                    } else {
                        i3 = 72;
                    }
                    rectF.set(ol.M(76.0f), ol.M(20.0f) + i13, ol.M(i3 + 76), ol.M(28.0f) + i13);
                    b(rectF);
                    canvas2.drawRoundRect(rectF, ol.M(4.0f), ol.M(4.0f), paint4);
                    rectF.set(ol.M(i3 + 84), ol.M(20.0f) + i13, ol.M(i3 + 168), ol.M(28.0f) + i13);
                    b(rectF);
                    canvas2.drawRoundRect(rectF, ol.M(4.0f), ol.M(4.0f), paint4);
                    rectF.set(ol.M(76.0f), ol.M(42.0f) + i13, ol.M(140.0f), ol.M(50.0f) + i13);
                    b(rectF);
                    canvas2.drawRoundRect(rectF, ol.M(4.0f), ol.M(4.0f), paint4);
                    Canvas canvas3 = canvas2;
                    Paint paint6 = paint4;
                    canvas3.drawLine(ol.M(76.0f), ig4.h(this, i13), getMeasuredWidth(), ig4.h(this, i13), paint6);
                    canvas2 = canvas3;
                    i13 = ig4.h(this, i13);
                    int i14 = i6 + 1;
                    if (this.E && i14 >= this.L) {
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
                            canvas2.drawCircle(a(cn9.w(9.0f, this.H, M16)), ol.M(29.0f) + i15, ol.M(20.0f), paint7);
                            if (i6 % 2 == 0) {
                                i2 = 92;
                            } else {
                                i2 = 128;
                            }
                            rectF.set(ol.M(76.0f), ol.M(16.0f) + i15, ol.M(i2 + 76), ol.M(24.0f) + i15);
                            b(rectF);
                            canvas2.drawRoundRect(rectF, ol.M(4.0f), ol.M(4.0f), paint7);
                            rectF.set(ol.M(76.0f), ol.M(38.0f) + i15, ol.M(240.0f), ol.M(46.0f) + i15);
                            b(rectF);
                            canvas2.drawRoundRect(rectF, ol.M(4.0f), ol.M(4.0f), paint7);
                            Canvas canvas4 = canvas2;
                            Paint paint8 = paint7;
                            canvas4.drawLine(ol.M(76.0f), ig4.h(this, i15), getMeasuredWidth(), ig4.h(this, i15), paint8);
                            canvas2 = canvas4;
                            paint7 = paint8;
                            i15 = ig4.h(this, i15);
                            int i16 = i6 + 1;
                            if (this.E && i16 >= this.L) {
                                break;
                            }
                            i6 = i16;
                        }
                    } else if (getViewType() == 1) {
                        while (i4 <= getMeasuredHeight()) {
                            canvas2.drawCircle(a(ol.M(9.0f) + M15), (ol.M(78.0f) >> 1) + i4, ol.M(25.0f), paint7);
                            rectF.set(ol.M(68.0f), ol.M(20.0f) + i4, ol.M(140.0f), ol.M(28.0f) + i4);
                            b(rectF);
                            canvas2.drawRoundRect(rectF, ol.M(4.0f), ol.M(4.0f), paint7);
                            rectF.set(ol.M(68.0f), ol.M(42.0f) + i4, ol.M(260.0f), ol.M(50.0f) + i4);
                            b(rectF);
                            canvas2.drawRoundRect(rectF, ol.M(4.0f), ol.M(4.0f), paint7);
                            if (this.x) {
                                rectF.set(getMeasuredWidth() - ol.M(50.0f), ol.M(20.0f) + i4, getMeasuredWidth() - ol.M(12.0f), ol.M(28.0f) + i4);
                                b(rectF);
                                canvas2.drawRoundRect(rectF, ol.M(4.0f), ol.M(4.0f), paint7);
                            }
                            i4 = ig4.h(this, i4);
                            int i17 = i6 + 1;
                            if (this.E && i17 >= this.L) {
                                break;
                            }
                            i6 = i17;
                        }
                    } else if (getViewType() != 2 && getViewType() != 27) {
                        if (getViewType() == 3) {
                            while (i4 <= getMeasuredHeight()) {
                                rectF.set(ol.M(12.0f), ol.M(8.0f) + i4, ol.M(52.0f), ol.M(48.0f) + i4);
                                b(rectF);
                                canvas2.drawRoundRect(rectF, ol.M(4.0f), ol.M(4.0f), paint7);
                                rectF.set(ol.M(68.0f), ol.M(12.0f) + i4, ol.M(140.0f), ol.M(20.0f) + i4);
                                b(rectF);
                                canvas2.drawRoundRect(rectF, ol.M(4.0f), ol.M(4.0f), paint7);
                                rectF.set(ol.M(68.0f), ol.M(34.0f) + i4, ol.M(260.0f), ol.M(42.0f) + i4);
                                b(rectF);
                                canvas2.drawRoundRect(rectF, ol.M(4.0f), ol.M(4.0f), paint7);
                                if (this.x) {
                                    rectF.set(getMeasuredWidth() - ol.M(50.0f), ol.M(12.0f) + i4, getMeasuredWidth() - ol.M(12.0f), ol.M(20.0f) + i4);
                                    b(rectF);
                                    canvas2.drawRoundRect(rectF, ol.M(4.0f), ol.M(4.0f), paint7);
                                }
                                i4 = ig4.h(this, i4);
                                int i18 = i6 + 1;
                                if (this.E && i18 >= this.L) {
                                    break;
                                }
                                i6 = i18;
                            }
                        } else if (getViewType() == 4) {
                            while (i4 <= getMeasuredHeight()) {
                                canvas2.drawCircle(a(ol.M(12.0f) + M14), cn9.w(6.0f, i4, M14), ol.M(44.0f) >> 1, paint7);
                                rectF.set(ol.M(68.0f), ol.M(12.0f) + i4, ol.M(140.0f), ol.M(20.0f) + i4);
                                b(rectF);
                                canvas2.drawRoundRect(rectF, ol.M(4.0f), ol.M(4.0f), paint7);
                                rectF.set(ol.M(68.0f), ol.M(34.0f) + i4, ol.M(260.0f), ol.M(42.0f) + i4);
                                b(rectF);
                                canvas2.drawRoundRect(rectF, ol.M(4.0f), ol.M(4.0f), paint7);
                                if (this.x) {
                                    rectF.set(getMeasuredWidth() - ol.M(50.0f), ol.M(12.0f) + i4, getMeasuredWidth() - ol.M(12.0f), ol.M(20.0f) + i4);
                                    b(rectF);
                                    canvas2.drawRoundRect(rectF, ol.M(4.0f), ol.M(4.0f), paint7);
                                }
                                i4 = ig4.h(this, i4);
                                int i19 = i6 + 1;
                                if (this.E && i19 >= this.L) {
                                    break;
                                }
                                i6 = i19;
                            }
                        } else if (getViewType() == 5) {
                            while (i4 <= getMeasuredHeight()) {
                                rectF.set(ol.M(10.0f), ol.M(11.0f) + i4, ol.M(62.0f), ol.M(63.0f) + i4);
                                b(rectF);
                                canvas2.drawRoundRect(rectF, ol.M(4.0f), ol.M(4.0f), paint7);
                                rectF.set(ol.M(68.0f), ol.M(12.0f) + i4, ol.M(140.0f), ol.M(20.0f) + i4);
                                b(rectF);
                                canvas2.drawRoundRect(rectF, ol.M(4.0f), ol.M(4.0f), paint7);
                                rectF.set(ol.M(68.0f), ol.M(34.0f) + i4, ol.M(268.0f), ol.M(42.0f) + i4);
                                b(rectF);
                                canvas2.drawRoundRect(rectF, ol.M(4.0f), ol.M(4.0f), paint7);
                                rectF.set(ol.M(68.0f), ol.M(54.0f) + i4, ol.M(188.0f), ol.M(62.0f) + i4);
                                b(rectF);
                                canvas2.drawRoundRect(rectF, ol.M(4.0f), ol.M(4.0f), paint7);
                                if (this.x) {
                                    rectF.set(getMeasuredWidth() - ol.M(50.0f), ol.M(12.0f) + i4, getMeasuredWidth() - ol.M(12.0f), ol.M(20.0f) + i4);
                                    b(rectF);
                                    canvas2.drawRoundRect(rectF, ol.M(4.0f), ol.M(4.0f), paint7);
                                }
                                i4 = ig4.h(this, i4);
                                int i20 = i6 + 1;
                                if (this.E && i20 >= this.L) {
                                    break;
                                }
                                i6 = i20;
                            }
                        } else if (getViewType() != 6 && getViewType() != 10) {
                            if (getViewType() == 29) {
                                while (i4 <= getMeasuredHeight()) {
                                    canvas2.drawCircle(a(cn9.w(9.0f, this.H, M13)), (ol.M(64.0f) >> 1) + i4, ol.M(23.0f), paint7);
                                    rectF.set(ol.M(68.0f) + this.H, ol.M(17.0f) + i4, ol.M(260.0f) + this.H, ol.M(25.0f) + i4);
                                    b(rectF);
                                    canvas2.drawRoundRect(rectF, ol.M(4.0f), ol.M(4.0f), paint7);
                                    rectF.set(ol.M(68.0f) + this.H, ol.M(39.0f) + i4, ol.M(140.0f) + this.H, ol.M(47.0f) + i4);
                                    b(rectF);
                                    canvas2.drawRoundRect(rectF, ol.M(4.0f), ol.M(4.0f), paint7);
                                    i4 = ig4.h(this, i4);
                                    int i21 = i6 + 1;
                                    if (this.E && i21 >= this.L) {
                                        break;
                                    }
                                    i6 = i21;
                                }
                            } else if (getViewType() == 33) {
                                while (i4 <= getMeasuredHeight()) {
                                    canvas2.drawCircle(a(cn9.w(13.0f, this.H, M12)), (ol.M(58.0f) >> 1) + i4, ol.M(23.0f), paint7);
                                    rectF.set(ol.M(72.0f) + this.H, ol.M(17.0f) + i4, ol.M(260.0f) + this.H, ol.M(25.0f) + i4);
                                    b(rectF);
                                    canvas2.drawRoundRect(rectF, ol.M(4.0f), ol.M(4.0f), paint7);
                                    rectF.set(ol.M(72.0f) + this.H, ol.M(39.0f) + i4, ol.M(140.0f) + this.H, ol.M(47.0f) + i4);
                                    b(rectF);
                                    canvas2.drawRoundRect(rectF, ol.M(4.0f), ol.M(4.0f), paint7);
                                    i4 = ig4.h(this, i4);
                                    int i22 = i6 + 1;
                                    if (this.E && i22 >= this.L) {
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
                                    if (this.E && i23 >= this.L) {
                                        break;
                                    }
                                    i6 = i23;
                                }
                            } else if (getViewType() == 8) {
                                while (i4 <= getMeasuredHeight()) {
                                    canvas2.drawCircle(a(cn9.w(11.0f, this.H, M11)), (ol.M(64.0f) >> 1) + i4, ol.M(23.0f), paint7);
                                    rectF.set(ol.M(68.0f) + this.H, ol.M(17.0f) + i4, ol.M(140.0f) + this.H, ol.M(25.0f) + i4);
                                    b(rectF);
                                    canvas2.drawRoundRect(rectF, ol.M(4.0f), ol.M(4.0f), paint7);
                                    rectF.set(ol.M(68.0f) + this.H, ol.M(39.0f) + i4, ol.M(260.0f) + this.H, ol.M(47.0f) + i4);
                                    b(rectF);
                                    canvas2.drawRoundRect(rectF, ol.M(4.0f), ol.M(4.0f), paint7);
                                    if (this.x) {
                                        rectF.set(getMeasuredWidth() - ol.M(50.0f), ol.M(20.0f) + i4, getMeasuredWidth() - ol.M(12.0f), ol.M(28.0f) + i4);
                                        b(rectF);
                                        canvas2.drawRoundRect(rectF, ol.M(4.0f), ol.M(4.0f), paint7);
                                    }
                                    i4 = ig4.h(this, i4);
                                    int i24 = i6 + 1;
                                    if (this.E && i24 >= this.L) {
                                        break;
                                    }
                                    i6 = i24;
                                }
                            } else if (getViewType() == 9) {
                                while (i4 <= getMeasuredHeight()) {
                                    canvas2.drawCircle(a(ol.M(35.0f)), (c(getMeasuredWidth()) >> 1) + i4, ol.M(32.0f) / 2, paint7);
                                    rectF.set(ol.M(72.0f), ol.M(16.0f) + i4, ol.M(268.0f), ol.M(24.0f) + i4);
                                    b(rectF);
                                    canvas2.drawRoundRect(rectF, ol.M(4.0f), ol.M(4.0f), paint7);
                                    rectF.set(ol.M(72.0f), ol.M(38.0f) + i4, ol.M(140.0f), ol.M(46.0f) + i4);
                                    b(rectF);
                                    canvas2.drawRoundRect(rectF, ol.M(4.0f), ol.M(4.0f), paint7);
                                    if (this.x) {
                                        rectF.set(getMeasuredWidth() - ol.M(50.0f), ol.M(16.0f) + i4, getMeasuredWidth() - ol.M(12.0f), ol.M(24.0f) + i4);
                                        b(rectF);
                                        canvas2.drawRoundRect(rectF, ol.M(4.0f), ol.M(4.0f), paint7);
                                    }
                                    i4 = ig4.h(this, i4);
                                    int i25 = i6 + 1;
                                    if (this.E && i25 >= this.L) {
                                        break;
                                    }
                                    i6 = i25;
                                }
                            } else if (getViewType() == 11) {
                                int i26 = 0;
                                while (i4 <= getMeasuredHeight()) {
                                    rectF.set(ol.M(18.0f), ol.M(14.0f), (getMeasuredWidth() * 0.5f) + ol.M(this.N[0] * 40.0f), ol.M(8.0f) + ol.M(14.0f));
                                    b(rectF);
                                    canvas2.drawRoundRect(rectF, ol.M(4.0f), ol.M(4.0f), paint7);
                                    rectF.set(getMeasuredWidth() - ol.M(18.0f), ol.M(14.0f), (getMeasuredWidth() - (getMeasuredWidth() * 0.2f)) - ol.M(this.N[0] * 20.0f), ol.M(8.0f) + ol.M(14.0f));
                                    b(rectF);
                                    canvas2.drawRoundRect(rectF, ol.M(4.0f), ol.M(4.0f), paint7);
                                    i4 = ig4.h(this, i4);
                                    i26++;
                                    if (this.E && i26 >= this.L) {
                                        break;
                                    }
                                }
                            } else if (getViewType() == 12) {
                                int M24 = ol.M(14.0f) + i4;
                                while (M24 <= getMeasuredHeight()) {
                                    int measuredWidth4 = getMeasuredWidth() / 4;
                                    for (int i27 = 0; i27 < 4; i27++) {
                                        float f12 = (measuredWidth4 / 2.0f) + (measuredWidth4 * i27);
                                        canvas2.drawCircle(f12, (ol.M(56.0f) / 2.0f) + ol.M(7.0f) + M24, ol.M(28.0f), paint7);
                                        float M25 = ol.M(16.0f) + ol.M(56.0f) + ol.M(7.0f) + M24;
                                        RectF rectF2 = ol.P;
                                        rectF2.set(f12 - ol.M(24.0f), M25 - ol.M(4.0f), f12 + ol.M(24.0f), M25 + ol.M(4.0f));
                                        canvas2.drawRoundRect(rectF2, ol.M(4.0f), ol.M(4.0f), paint7);
                                    }
                                    M24 = ig4.h(this, M24);
                                    if (this.E) {
                                        break;
                                    }
                                }
                            } else if (getViewType() == 13) {
                                float measuredHeight2 = getMeasuredHeight() / 2.0f;
                                RectF rectF3 = ol.P;
                                rectF3.set(ol.M(40.0f), measuredHeight2 - ol.M(4.0f), getMeasuredWidth() - ol.M(120.0f), ol.M(4.0f) + measuredHeight2);
                                canvas2.drawRoundRect(rectF3, ol.M(4.0f), ol.M(4.0f), paint7);
                                if (this.O == null) {
                                    Paint paint9 = new Paint(1);
                                    this.O = paint9;
                                    paint9.setColor(wtb.u0(wtb.G8));
                                }
                                for (int i28 = 0; i28 < 3; i28++) {
                                    canvas2.drawCircle(cn9.y(12.0f, i28, ol.M(13.0f) + (getMeasuredWidth() - ol.M(56.0f))), measuredHeight2, ol.M(13.0f), this.O);
                                    canvas2.drawCircle(cn9.y(12.0f, i28, ol.M(13.0f) + (getMeasuredWidth() - ol.M(56.0f))), measuredHeight2, ol.M(12.0f), paint7);
                                }
                            } else {
                                float f13 = 21.0f;
                                if (getViewType() != 14 && getViewType() != 17) {
                                    if (getViewType() == 15) {
                                        int M26 = ol.M(23.0f);
                                        int M27 = ol.M(4.0f);
                                        while (i4 <= getMeasuredHeight()) {
                                            canvas2.drawCircle(a(cn9.w(12.0f, this.H, M26)), cn9.w(f9, i4, M26), M26, paint7);
                                            rectF.set(ol.M(74.0f) + this.H, ol.M(12.0f) + i4, ol.M(260.0f) + this.H, ol.M(20.0f) + i4);
                                            b(rectF);
                                            float f14 = M27;
                                            canvas2.drawRoundRect(rectF, f14, f14, paint7);
                                            rectF.set(ol.M(74.0f) + this.H, ol.M(36.0f) + i4, ol.M(140.0f) + this.H, ol.M(42.0f) + i4);
                                            b(rectF);
                                            canvas2.drawRoundRect(rectF, f14, f14, paint7);
                                            if (this.U > 0.0f) {
                                                rectF.set(ol.M(73.0f) + this.H, ol.M(62.0f) + i4, ol.M(73.0f) + this.H + this.U, ol.M(94.0f) + i4);
                                                b(rectF);
                                                canvas2.drawRoundRect(rectF, f14, f14, paint7);
                                            }
                                            i4 = ig4.h(this, i4);
                                            int i29 = i6 + 1;
                                            if (this.E && i29 >= this.L) {
                                                break;
                                            }
                                            i6 = i29;
                                            f9 = 8.0f;
                                        }
                                    } else if (getViewType() != 16 && getViewType() != 23) {
                                        int i30 = this.F;
                                        if (i30 == 21) {
                                            while (i4 <= getMeasuredHeight()) {
                                                canvas2.drawCircle(a(ol.M(20.0f) + M10), (ol.M(58.0f) >> 1) + i4, ol.M(46.0f) >> 1, paint7);
                                                rectF.set(ol.M(74.0f), ol.M(16.0f) + i4, ol.M(140.0f), ol.M(24.0f) + i4);
                                                b(rectF);
                                                canvas2.drawRoundRect(rectF, ol.M(4.0f), ol.M(4.0f), paint7);
                                                rectF.set(ol.M(74.0f), ol.M(38.0f) + i4, ol.M(260.0f), ol.M(46.0f) + i4);
                                                b(rectF);
                                                canvas2.drawRoundRect(rectF, ol.M(4.0f), ol.M(4.0f), paint7);
                                                i4 = ig4.h(this, i4);
                                                int i31 = i6 + 1;
                                                if (this.E && i31 >= this.L) {
                                                    break;
                                                }
                                                i6 = i31;
                                            }
                                        } else if (i30 == 22) {
                                            while (i4 <= getMeasuredHeight()) {
                                                canvas2.drawCircle(a(ol.M(20.0f) + M9), cn9.w(6.0f, i4, M9), ol.M(48.0f) >> 1, paint7);
                                                rectF.set(ol.M(76.0f), ol.M(16.0f) + i4, ol.M(140.0f), ol.M(24.0f) + i4);
                                                b(rectF);
                                                canvas2.drawRoundRect(rectF, ol.M(4.0f), ol.M(4.0f), paint7);
                                                rectF.set(ol.M(76.0f), ol.M(38.0f) + i4, ol.M(260.0f), ol.M(46.0f) + i4);
                                                b(rectF);
                                                canvas2.drawRoundRect(rectF, ol.M(4.0f), ol.M(4.0f), paint7);
                                                i4 = ig4.h(this, i4);
                                                int i32 = i6 + 1;
                                                if (this.E && i32 >= this.L) {
                                                    break;
                                                }
                                                i6 = i32;
                                            }
                                        } else if (i30 == 25) {
                                            while (i4 <= getMeasuredHeight()) {
                                                canvas2.drawCircle(ol.M(17.0f) + M8, cn9.w(6.0f, i4, M8), ol.M(38.0f) >> 1, paint7);
                                                rectF.set(ol.M(76.0f), ol.M(21.0f) + i4, ol.M(220.0f), ol.M(29.0f) + i4);
                                                canvas2.drawRoundRect(rectF, ol.M(4.0f), ol.M(4.0f), paint7);
                                                i4 = ig4.h(this, i4);
                                                int i33 = i6 + 1;
                                                if (this.E && i33 >= this.L) {
                                                    break;
                                                }
                                                i6 = i33;
                                            }
                                        } else if (i30 == 26) {
                                            while (i4 <= getMeasuredHeight()) {
                                                int M28 = ol.M(21.0f) >> 1;
                                                if (of6.a0) {
                                                    M7 = my6.x(21.0f, getMeasuredWidth(), M28);
                                                } else {
                                                    M7 = ol.M(21.0f) + M28;
                                                }
                                                canvas2.drawCircle(M7, cn9.w(16.0f, i4, M28), M28, paint7);
                                                rectF.set(ol.M(60.0f), ol.M(21.0f) + i4, ol.M(190.0f), ol.M(29.0f) + i4);
                                                b(rectF);
                                                canvas2.drawRoundRect(rectF, ol.M(4.0f), ol.M(4.0f), paint7);
                                                rectF.set(getMeasuredWidth() - ol.M(16.0f), ol.M(21.0f) + i4, getMeasuredWidth() - ol.M(62.0f), ol.M(29.0f) + i4);
                                                b(rectF);
                                                canvas2.drawRoundRect(rectF, ol.M(4.0f), ol.M(4.0f), paint7);
                                                i4 = ig4.h(this, i4);
                                                int i34 = i6 + 1;
                                                if (this.E && i34 >= this.L) {
                                                    break;
                                                }
                                                i6 = i34;
                                            }
                                        } else if (getViewType() == 28) {
                                            while (i4 <= getMeasuredHeight()) {
                                                canvas2.drawCircle(a(cn9.w(f10, this.H, M6)), (ol.M(58.0f) >> 1) + i4, ol.M(24.0f), paint7);
                                                rectF.set(ol.M(68.0f) + this.H, ol.M(17.0f) + i4, ol.M(260.0f) + this.H, ol.M(25.0f) + i4);
                                                b(rectF);
                                                canvas2.drawRoundRect(rectF, ol.M(4.0f), ol.M(4.0f), paint7);
                                                rectF.set(ol.M(68.0f) + this.H, ol.M(39.0f) + i4, ol.M(140.0f) + this.H, ol.M(47.0f) + i4);
                                                b(rectF);
                                                canvas2.drawRoundRect(rectF, ol.M(4.0f), ol.M(4.0f), paint7);
                                                if (this.x) {
                                                    rectF.set(getMeasuredWidth() - ol.M(50.0f), ol.M(20.0f) + i4, getMeasuredWidth() - ol.M(12.0f), ol.M(28.0f) + i4);
                                                    b(rectF);
                                                    canvas2.drawRoundRect(rectF, ol.M(4.0f), ol.M(4.0f), paint7);
                                                }
                                                i4 = ig4.h(this, i4);
                                                int i35 = i6 + 1;
                                                if (this.E && i35 >= this.L) {
                                                    break;
                                                }
                                                i6 = i35;
                                                f10 = 10.0f;
                                            }
                                        } else if (getViewType() == 31) {
                                            while (i4 <= getMeasuredHeight()) {
                                                int c2 = c(getMeasuredWidth());
                                                float f15 = i4;
                                                rectF.set(ol.M(18.0f) + this.H, ((c2 - ol.M(22.0f)) / 2.0f) + f15, ol.M(40.0f) + this.H, ((ol.M(22.0f) + c2) / 2.0f) + f15);
                                                b(rectF);
                                                canvas2.drawRoundRect(rectF, ol.M(11.0f), ol.M(11.0f), paint7);
                                                rectF.set(ol.M(58.0f) + this.H, ((c2 - ol.M(8.0f)) / 2.0f) + f15, z00.y(19.0f, getMeasuredWidth(), ol.M(132.0f) + this.H), ((ol.M(8.0f) + c2) / 2.0f) + f15);
                                                b(rectF);
                                                canvas2.drawRoundRect(rectF, ol.M(4.0f), ol.M(4.0f), paint7);
                                                i4 += c2;
                                                int i36 = i6 + 1;
                                                if (this.E && i36 >= this.L) {
                                                    break;
                                                }
                                                i6 = i36;
                                            }
                                        } else if (getViewType() == 32) {
                                            while (i4 <= getMeasuredHeight()) {
                                                int c3 = c(getMeasuredWidth());
                                                float f16 = i4;
                                                rectF.set(ol.M(10.0f) + this.H, ((c3 - ol.M(32.0f)) / 2.0f) + f16, ol.M(42.0f) + this.H, ((ol.M(32.0f) + c3) / 2.0f) + f16);
                                                b(rectF);
                                                canvas2.drawRoundRect(rectF, ol.M(6.0f), ol.M(6.0f), paint7);
                                                rectF.set(ol.M(64.0f) + this.H, (((c3 - ol.M(14.0f)) - ol.M(10.0f)) / 2.0f) + f16, z00.y(19.0f, getMeasuredWidth(), ol.M(118.0f) + this.H), ((ol.M(10.0f) + (c3 - ol.M(14.0f))) / 2.0f) + f16);
                                                b(rectF);
                                                canvas2.drawRoundRect(rectF, ol.M(4.0f), ol.M(4.0f), paint7);
                                                rectF.set(ol.M(64.0f) + this.H, (((ol.M(14.0f) + c3) - ol.M(8.0f)) / 2.0f) + f16, z00.y(19.0f, getMeasuredWidth(), ol.M(144.0f) + this.H), ((ol.M(8.0f) + (ol.M(14.0f) + c3)) / 2.0f) + f16);
                                                b(rectF);
                                                canvas2.drawRoundRect(rectF, ol.M(4.0f), ol.M(4.0f), paint7);
                                                i4 += c3;
                                                int i37 = i6 + 1;
                                                if (this.E && i37 >= this.L) {
                                                    break;
                                                }
                                                i6 = i37;
                                            }
                                        } else if (getViewType() == 34 || getViewType() == 35 || getViewType() == 36) {
                                            rectF.set(this.H, this.G, getMeasuredWidth() - this.H, getMeasuredHeight() - this.G);
                                            rectF.inset(ol.M(3.33f), ol.M(4.0f));
                                            canvas2.drawRoundRect(rectF, ol.M(11.0f), ol.M(11.0f), paint7);
                                        }
                                    } else {
                                        int i38 = 0;
                                        while (i4 <= getMeasuredHeight()) {
                                            canvas2.drawCircle(a(cn9.w(8.0f, this.H, M4)), ol.M(24.0f) + i4, ol.M(18.0f), paint7);
                                            rectF.set(ol.M(58.0f) + this.H, ol.M(20.0f) + i4, getWidth() - ol.M(53.0f), ol.M(28.0f) + i4);
                                            b(rectF);
                                            canvas2.drawRoundRect(rectF, ol.M(8.0f), ol.M(8.0f), paint7);
                                            if (i38 < 4) {
                                                canvas2.drawCircle(a(my6.x(12.0f, getWidth(), M5)), ol.M(24.0f) + i4, ol.M(12.0f), paint7);
                                            }
                                            i4 = ig4.h(this, i4);
                                            i38++;
                                            if (this.E && i38 >= this.L) {
                                                break;
                                            }
                                        }
                                        rectF.set(ol.M(8.0f) + this.H, ol.M(20.0f) + i4, getWidth() - ol.M(8.0f), ol.M(28.0f) + i4);
                                        b(rectF);
                                        canvas2.drawRoundRect(rectF, ol.M(8.0f), ol.M(8.0f), paint7);
                                        rectF.set(ol.M(8.0f) + this.H, ol.M(36.0f) + i4, getWidth() - ol.M(53.0f), ol.M(44.0f) + i4);
                                        b(rectF);
                                        canvas2.drawRoundRect(rectF, ol.M(8.0f), ol.M(8.0f), paint7);
                                    }
                                } else {
                                    int M29 = ol.M(12.0f);
                                    int M30 = ol.M(77.0f);
                                    int M31 = ol.M(4.0f);
                                    float M32 = ol.M(21.0f);
                                    float M33 = ol.M(41.0f);
                                    while (M29 < getMeasuredWidth()) {
                                        Paint paint10 = this.O;
                                        if (paint10 == null) {
                                            paint10 = new Paint(i10);
                                            this.O = paint10;
                                        }
                                        paint10.setColor(wtb.v0(wtb.h5, this.M));
                                        RectF rectF4 = ol.P;
                                        int i39 = M29 + M30;
                                        int i40 = i10;
                                        float f17 = f13;
                                        rectF4.set(ol.M(4.0f) + M29, ol.M(4.0f), i39 - ol.M(4.0f), getMeasuredHeight() - ol.M(4.0f));
                                        canvas2.drawRoundRect(rectF4, ol.M(f11), ol.M(f11), paint7);
                                        if (getViewType() == 14) {
                                            float M34 = ol.M(8.0f) + M31;
                                            float f18 = M29;
                                            float M35 = ol.M(22.0f) + M31 + f18;
                                            rectF.set(M35, M34, M35 + M33, M34 + M32);
                                            canvas2.drawRoundRect(rectF, rectF.height() * 0.5f, rectF.height() * 0.5f, this.O);
                                            float M36 = ol.M(4.0f) + M32 + M34;
                                            float M37 = f18 + ol.M(5.0f) + M31;
                                            rectF.set(M37, M36, M37 + M33, M36 + M32);
                                            canvas2.drawRoundRect(rectF, rectF.height() * 0.5f, rectF.height() * 0.5f, this.O);
                                        } else if (getViewType() == 17) {
                                            float M38 = ol.M(5.0f);
                                            float M39 = ol.M(32.0f);
                                            f4 = f11;
                                            float z2 = cq1.z(M30, M39, f7, M29);
                                            rectF4.set(z2, ol.M(f17), M39 + z2, ol.M(32.0f) + M3);
                                            canvas2.drawRoundRect(rectF4, M38, M38, this.O);
                                            canvas2.drawCircle((M30 / 2) + M29, getMeasuredHeight() - ol.M(20.0f), ol.M(8.0f), this.O);
                                            M29 = i39;
                                            i10 = i40;
                                            f13 = f17;
                                            f11 = f4;
                                            f7 = 2.0f;
                                        }
                                        f4 = f11;
                                        canvas2.drawCircle((M30 / 2) + M29, getMeasuredHeight() - ol.M(20.0f), ol.M(8.0f), this.O);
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
                                canvas2.drawCircle(a(cn9.w(9.0f, this.H, M2)), (ol.M(64.0f) >> 1) + i4, ol.M(23.0f), paint7);
                                rectF.set(ol.M(68.0f) + this.H, ol.M(17.0f) + i4, ol.M(260.0f) + this.H, ol.M(25.0f) + i4);
                                b(rectF);
                                canvas2.drawRoundRect(rectF, ol.M(4.0f), ol.M(4.0f), paint7);
                                rectF.set(ol.M(68.0f) + this.H, ol.M(39.0f) + i4, ol.M(140.0f) + this.H, ol.M(47.0f) + i4);
                                b(rectF);
                                canvas2.drawRoundRect(rectF, ol.M(4.0f), ol.M(4.0f), paint7);
                                if (this.x) {
                                    rectF.set(getMeasuredWidth() - ol.M(50.0f), ol.M(20.0f) + i4, getMeasuredWidth() - ol.M(12.0f), ol.M(28.0f) + i4);
                                    b(rectF);
                                    canvas2.drawRoundRect(rectF, ol.M(4.0f), ol.M(4.0f), paint7);
                                }
                                i4 = ig4.h(this, i4);
                                int i41 = i6 + 1;
                                if (this.E && i41 >= this.L) {
                                    break;
                                }
                                i6 = i41;
                            }
                        }
                    } else {
                        int i42 = 2;
                        int measuredWidth5 = (getMeasuredWidth() - ((getColumnsCount() - 1) * ol.M(2.0f))) / getColumnsCount();
                        if (getViewType() == 27) {
                            i = (int) (measuredWidth5 * 1.25f);
                        } else {
                            i = measuredWidth5;
                        }
                        int i43 = i4;
                        int i44 = 0;
                        while (true) {
                            if (i43 >= getMeasuredHeight() && !this.E) {
                                break;
                            }
                            int i45 = 0;
                            while (i45 < getColumnsCount()) {
                                if (i44 == 0 && i45 < this.w) {
                                    paint2 = paint7;
                                } else {
                                    paint2 = paint7;
                                    canvas.drawRect((ol.M(2.0f) + measuredWidth5) * i45, i43, M + measuredWidth5, i43 + i, paint2);
                                }
                                i45++;
                                paint7 = paint2;
                            }
                            Paint paint11 = paint7;
                            i43 = cn9.w(2.0f, i, i43);
                            i44++;
                            int i46 = i42;
                            if (this.E && i44 >= i46) {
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
                        int i47 = this.H;
                        if (z) {
                            canvas2.drawCircle(ol.M(36.0f) + i47, ol.M(35.0f) + i4, ol.M(23.0f), paint7);
                        } else {
                            rectF.set(ol.M(15.0f) + i47, ol.M(6.0f) + i4, ol.M(61.0f) + this.H, ol.M(52.0f) + i4);
                            canvas2.drawRoundRect(rectF, ol.M(8.0f), ol.M(8.0f), paint7);
                        }
                        float M40 = ol.M(71.0f) + this.H;
                        int measuredWidth6 = getMeasuredWidth();
                        if (z) {
                            f = 76.0f;
                        } else {
                            f = 20.0f;
                        }
                        float max = Math.max(M40, measuredWidth6 - ol.M(f));
                        rectF.set(M40, ol.M(14.0f) + i4, Math.min(ol.M(100.0f) + M40, max), ol.M(22.0f) + i4);
                        canvas2.drawRoundRect(rectF, ol.M(4.0f), ol.M(4.0f), paint7);
                        if (z) {
                            f2 = 33.0f;
                        } else {
                            f2 = 36.0f;
                        }
                        float M41 = ol.M(f2) + i4;
                        float min = Math.min(ol.M(140.0f) + M40, max);
                        if (z) {
                            f3 = 41.0f;
                        } else {
                            f3 = 44.0f;
                        }
                        rectF.set(M40, M41, min, ol.M(f3) + i4);
                        canvas2.drawRoundRect(rectF, ol.M(4.0f), ol.M(4.0f), paint7);
                        if (z) {
                            rectF.set(M40, ol.M(51.0f) + i4, Math.min(ol.M(80.0f) + M40, max), ol.M(59.0f) + i4);
                            canvas2.drawRoundRect(rectF, ol.M(4.0f), ol.M(4.0f), paint7);
                            if (getMeasuredWidth() - ol.M(68.0f) >= M40) {
                                rectF.set(getMeasuredWidth() - ol.M(68.0f), ol.M(15.0f) + i4, getMeasuredWidth() - ol.M(20.0f), ol.M(23.0f) + i4);
                                canvas2.drawRoundRect(rectF, ol.M(4.0f), ol.M(4.0f), paint7);
                            }
                        }
                        i4 += c4;
                        int i48 = i6 + 1;
                        if (this.E && i48 >= this.L) {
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
        if (this.E) {
            int i3 = this.L;
            if (i3 > 1 && this.T) {
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(getAdditionalHeight() + (c(View.MeasureSpec.getSize(i)) * this.L), 1073741824));
                return;
            } else if (i3 > 1 && View.MeasureSpec.getSize(i2) > 0) {
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(getAdditionalHeight() + Math.min(View.MeasureSpec.getSize(i2), c(View.MeasureSpec.getSize(i)) * this.L), 1073741824));
                return;
            } else {
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(getAdditionalHeight() + c(View.MeasureSpec.getSize(i)), 1073741824));
                return;
            }
        }
        super.onMeasure(i, i2);
    }

    public void setGlobalGradientView(kn4 kn4Var) {
        this.S = kn4Var;
    }

    public void setIgnoreHeightCheck(boolean z) {
        this.T = z;
    }

    public void setIsSingleCell(boolean z) {
        this.E = z;
    }

    public void setItemsCount(int i) {
        this.L = i;
    }

    public void setMemberRequestButton(boolean z) {
        int i;
        TextPaint textPaint = new TextPaint(1);
        textPaint.setTypeface(ol.o());
        textPaint.setTextSize(ol.M(14.0f));
        float M = ol.M(34.0f);
        if (z) {
            i = 2131754371;
        } else {
            i = 2131754366;
        }
        this.U = textPaint.measureText(of6.M0(i, null)) + M;
    }

    public void setPaddingLeft(int i) {
        this.H = i;
        invalidate();
    }

    public void setPaddingTop(int i) {
        this.G = i;
        invalidate();
    }

    public void setUseHeaderOffset(boolean z) {
        this.y = z;
    }

    public void setViewType(int i) {
        this.F = i;
        if (i == 11) {
            Random random = new Random();
            this.N = new float[2];
            for (int i2 = 0; i2 < 2; i2++) {
                this.N[i2] = Math.abs(random.nextInt() % 1000) / 1000.0f;
            }
        }
        invalidate();
    }

    @Override
    public final void updateColors() {
        LinearGradient linearGradient;
        int i;
        kn4 kn4Var = this.S;
        if (kn4Var != null) {
            kn4Var.updateColors();
            return;
        }
        int i2 = this.I;
        rtb rtbVar = this.M;
        int v0 = wtb.v0(i2, rtbVar);
        int v02 = wtb.v0(this.J, rtbVar);
        if (this.s == v02 && this.r == v0) {
            return;
        }
        this.r = v0;
        this.s = v02;
        int i3 = this.F;
        if (i3 != 34 && i3 != 35 && i3 != 36) {
            if (!this.E && i3 != 13 && i3 != 14 && i3 != 17) {
                this.a = ol.M(600.0f);
            } else {
                this.a = ol.M(200.0f);
            }
        } else {
            this.a = ol.q.x;
        }
        if (!this.E && (i = this.F) != 13 && i != 14 && i != 17) {
            linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, this.a, new int[]{v02, v0, v0, v02}, new float[]{0.0f, 0.4f, 0.6f, 1.0f}, Shader.TileMode.CLAMP);
            this.b = linearGradient;
        } else {
            LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, this.a, 0.0f, new int[]{v02, v0, v0, v02}, new float[]{0.0f, 0.4f, 0.6f, 1.0f}, Shader.TileMode.CLAMP);
            this.b = linearGradient2;
            linearGradient = linearGradient2;
        }
        this.c.setShader(linearGradient);
    }

    public kn4(Context context) {
        this(context, null);
    }
}
