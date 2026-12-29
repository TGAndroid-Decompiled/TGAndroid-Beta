package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Shader;
import android.view.View;
public final class ko8 extends View {
    public float H;
    public ValueAnimator I;
    public final Paint J;
    public final Paint K;
    public final Paint L;
    public final Paint M;
    public int N;
    public int O;
    public final ule P;
    public boolean Q;
    public int a;
    public int b;
    public int c;
    public float d;
    public int e;
    public int f;
    public boolean h;
    public boolean n;
    public float r;
    public float s;
    public int w;
    public int x;
    public final RectF y;

    public ko8(Activity activity, ule uleVar) {
        super(activity);
        this.a = -1;
        this.b = 0;
        this.y = new RectF();
        Paint paint = new Paint(1);
        this.L = paint;
        Paint paint2 = new Paint(1);
        this.M = paint2;
        this.N = -1;
        this.P = uleVar;
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        Paint.Cap cap = Paint.Cap.ROUND;
        paint.setStrokeCap(cap);
        paint2.setStyle(style);
        paint2.setStrokeCap(cap);
        Paint paint3 = new Paint();
        this.J = paint3;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        paint3.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, nm.M(6.0f), new int[]{-1, 0}, new float[]{0.0f, 1.0f}, tileMode));
        PorterDuff.Mode mode = PorterDuff.Mode.DST_OUT;
        paint3.setXfermode(new PorterDuffXfermode(mode));
        Paint paint4 = new Paint();
        this.K = paint4;
        paint4.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, nm.M(6.0f), new int[]{0, -1}, new float[]{0.0f, 1.0f}, tileMode));
        paint4.setXfermode(new PorterDuffXfermode(mode));
        d();
    }

    public final void a() {
        int i;
        boolean z;
        if (this.n) {
            i = Math.max(this.e, this.f);
        } else {
            i = this.b;
        }
        int i2 = 0;
        if (i > 3) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            i2 = 2;
        }
        if (getLayerType() != i2) {
            setLayerType(i2, null);
            invalidate();
        }
        this.Q = z;
    }

    public final void b(int i) {
        if (this.n) {
            this.N = i;
            return;
        }
        if (this.h) {
            if (this.c != i) {
                ValueAnimator valueAnimator = this.I;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                float f = this.d;
                float f2 = this.H;
                this.d = (this.c * f2) + ((1.0f - f2) * f);
            } else {
                return;
            }
        } else {
            this.d = this.a;
        }
        if (i != this.a) {
            this.c = i;
            this.h = true;
            this.H = 0.0f;
            invalidate();
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.I = ofFloat;
            ofFloat.addUpdateListener(new io8(this, (byte) 1));
            this.I.addListener(new jo8(this, (byte) 0));
            this.I.setInterpolator(i63.f);
            this.I.setDuration(220L);
            this.I.start();
        }
    }

    public final void c(int i, int i2, boolean z) {
        int M;
        int i3;
        int i4;
        int i5 = this.a;
        if (i5 < 0 || i2 == 0 || this.b == 0) {
            z = false;
        }
        if (!z) {
            ValueAnimator valueAnimator = this.I;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.a = i;
            this.b = i2;
            invalidate();
        } else if (this.b == i2 && (Math.abs(i5 - i) <= 2 || this.h || this.n)) {
            b(i);
        } else {
            ValueAnimator valueAnimator2 = this.I;
            if (valueAnimator2 != null) {
                this.N = 0;
                valueAnimator2.cancel();
            }
            int M2 = nm.M(8.0f) << 1;
            this.w = (getMeasuredHeight() - M2) / Math.min(this.b, 3);
            this.x = (getMeasuredHeight() - M2) / Math.min(i2, 3);
            float f = (this.a - 1) * this.w;
            this.r = f;
            if (f < 0.0f) {
                this.r = 0.0f;
            } else {
                int i6 = this.w;
                if (oq1.i(this.b, 1, i3, M) - f < (getMeasuredHeight() - M) - i6) {
                    this.r = oq1.i(this.b, 1, i6, M) - ((getMeasuredHeight() - M) - this.w);
                }
            }
            float f2 = (i - 1) * this.x;
            this.s = f2;
            if (f2 < 0.0f) {
                this.s = 0.0f;
            } else {
                int i7 = i2 - 1;
                int i8 = this.x;
                if (((i4 * i7) + M) - f2 < (getMeasuredHeight() - M) - i8) {
                    this.s = ((i7 * i8) + M) - ((getMeasuredHeight() - M) - this.x);
                }
            }
            this.d = this.a;
            this.c = i;
            this.a = i;
            this.e = this.b;
            this.f = i2;
            this.b = i2;
            this.n = true;
            this.h = true;
            this.H = 0.0f;
            invalidate();
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.I = ofFloat;
            ofFloat.addUpdateListener(new io8(this, (byte) 0));
            this.I.addListener(new jo8(this, (byte) 1));
            this.I.setInterpolator(i63.f);
            this.I.setDuration(220L);
            this.I.start();
        }
        a();
    }

    public final void d() {
        int u0 = yle.u0(yle.Pe, this.P);
        this.O = u0;
        this.L.setColor(so2.p(u0, (int) ((Color.alpha(u0) / 255.0f) * 112.0f)));
        this.M.setColor(this.O);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float measuredHeight;
        float f;
        int i;
        RectF rectF;
        float f2;
        int i2;
        int i3;
        int i4;
        int i5;
        super.onDraw(canvas);
        if (this.a >= 0 && this.b != 0) {
            int M = nm.M(8.0f);
            float f3 = 1.0f;
            if (this.n) {
                float f4 = this.H;
                measuredHeight = (this.x * f4) + ((1.0f - f4) * this.w);
            } else if (this.b != 0) {
                measuredHeight = (getMeasuredHeight() - (M << 1)) / Math.min(this.b, 3);
            } else {
                return;
            }
            if (measuredHeight != 0.0f) {
                float O = nm.O(0.7f);
                if (this.n) {
                    float f5 = this.r;
                    float f6 = this.H;
                    f = (this.s * f6) + ((1.0f - f6) * f5);
                } else {
                    if (this.h) {
                        float f7 = this.H;
                        f = ((this.c - 1) * measuredHeight * f7) + ((1.0f - f7) * (this.d - 1.0f) * measuredHeight);
                    } else {
                        f = (this.a - 1) * measuredHeight;
                    }
                    if (f < 0.0f) {
                        f = 0.0f;
                    } else {
                        float f8 = M;
                        if ((((this.b - 1) * measuredHeight) + f8) - f < (getMeasuredHeight() - M) - measuredHeight) {
                            f = (((this.b - 1) * measuredHeight) + f8) - ((getMeasuredHeight() - M) - measuredHeight);
                        }
                    }
                }
                float measuredWidth = getMeasuredWidth() / 2.0f;
                float f9 = M;
                int max = Math.max(0, (int) (((f9 + f) / measuredHeight) - 1.0f));
                int i6 = max + 6;
                if (this.n) {
                    i = Math.max(this.e, this.f);
                } else {
                    i = this.b;
                }
                int min = Math.min(i6, i);
                while (true) {
                    rectF = this.y;
                    if (max >= min) {
                        break;
                    }
                    float f10 = ((max * measuredHeight) + f9) - f;
                    float f11 = f10 + measuredHeight;
                    if (f11 >= 0.0f && f10 <= getMeasuredHeight()) {
                        rectF.set(0.0f, f10 + O, getMeasuredWidth(), f11 - O);
                        boolean z = this.n;
                        Paint paint = this.L;
                        if (z) {
                            if (max >= this.f) {
                                f2 = f3;
                                paint.setColor(so2.p(this.O, (int) ((f2 - this.H) * (Color.alpha(i4) / 255.0f) * 76.0f)));
                                canvas.drawRoundRect(rectF, measuredWidth, measuredWidth, paint);
                                paint.setColor(so2.p(this.O, (int) ((Color.alpha(i5) / 255.0f) * 76.0f)));
                            } else {
                                f2 = f3;
                                if (max >= this.e) {
                                    paint.setColor(so2.p(this.O, (int) ((Color.alpha(i2) / 255.0f) * 76.0f * this.H)));
                                    canvas.drawRoundRect(rectF, measuredWidth, measuredWidth, paint);
                                    paint.setColor(so2.p(this.O, (int) ((Color.alpha(i3) / 255.0f) * 76.0f)));
                                }
                            }
                        } else {
                            f2 = f3;
                        }
                        canvas.drawRoundRect(rectF, measuredWidth, measuredWidth, paint);
                    } else {
                        f2 = f3;
                    }
                    max++;
                    f3 = f2;
                }
                float f12 = f3;
                boolean z2 = this.h;
                Paint paint2 = this.M;
                if (z2) {
                    float f13 = this.d;
                    float f14 = this.H;
                    float f15 = ((((this.c * f14) + ((f12 - f14) * f13)) * measuredHeight) + f9) - f;
                    rectF.set(0.0f, f15 + O, getMeasuredWidth(), (f15 + measuredHeight) - O);
                    canvas.drawRoundRect(rectF, measuredWidth, measuredWidth, paint2);
                } else {
                    float f16 = ((this.a * measuredHeight) + f9) - f;
                    rectF.set(0.0f, f16 + O, getMeasuredWidth(), (f16 + measuredHeight) - O);
                    canvas.drawRoundRect(rectF, measuredWidth, measuredWidth, paint2);
                }
                if (this.Q) {
                    Paint paint3 = this.J;
                    canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), nm.M(6.0f), paint3);
                    canvas.drawRect(0.0f, getMeasuredHeight() - nm.M(6.0f), getMeasuredWidth(), getMeasuredHeight(), paint3);
                    canvas.translate(0.0f, getMeasuredHeight() - nm.M(6.0f));
                    canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), nm.M(6.0f), this.K);
                }
            }
        }
    }
}
