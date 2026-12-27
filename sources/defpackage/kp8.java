package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.text.TextPaint;
import android.view.MotionEvent;
import android.view.View;
import java.util.Locale;
public final class kp8 extends View {
    public int a;
    public boolean b;
    public boolean c;
    public float d;
    public final mn9 e;
    public final Paint f;
    public final Paint h;
    public final Paint n;
    public final TextPaint r;
    private Path s;
    public jp8 w;
    public final t35 x;

    public kp8(Context context, t35 t35Var) {
        super(context);
        this.a = 0;
        this.c = true;
        this.e = new Object();
        Paint paint = new Paint(1);
        this.f = paint;
        Paint paint2 = new Paint(1);
        this.h = paint2;
        Paint paint3 = new Paint(1);
        this.n = paint3;
        TextPaint textPaint = new TextPaint(1);
        this.r = textPaint;
        this.s = new Path();
        setWillNotDraw(false);
        this.x = t35Var;
        paint.setColor(-1711276033);
        paint.setStrokeWidth(an.M(1.0f));
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint2.setColor(-1711276033);
        paint2.setStrokeWidth(an.M(2.0f));
        paint2.setStyle(style);
        paint3.setColor(-1);
        paint3.setStrokeWidth(an.M(2.0f));
        paint3.setStyle(style);
        textPaint.setColor(-4210753);
        textPaint.setTextSize(an.M(13.0f));
    }

    public final void a(int i, MotionEvent motionEvent) {
        pp8 pp8Var;
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        if (i != 1) {
            if (i != 2) {
                if ((i == 3 || i == 4 || i == 5) && this.a != 0) {
                    this.a = 0;
                    return;
                }
                return;
            }
            float min = Math.min(2.0f, (this.d - y) / 8.0f);
            t35 t35Var = this.x;
            int i2 = t35Var.a;
            if (i2 != 0) {
                if (i2 != 1) {
                    if (i2 != 2) {
                        if (i2 != 3) {
                            pp8Var = null;
                        } else {
                            pp8Var = (pp8) t35Var.e;
                        }
                    } else {
                        pp8Var = (pp8) t35Var.d;
                    }
                } else {
                    pp8Var = (pp8) t35Var.c;
                }
            } else {
                pp8Var = (pp8) t35Var.b;
            }
            int i3 = this.a;
            if (i3 != 1) {
                if (i3 != 2) {
                    if (i3 != 3) {
                        if (i3 != 4) {
                            if (i3 == 5) {
                                pp8Var.e = ayb.y(pp8Var.e, min, 100.0f, 0.0f);
                            }
                        } else {
                            pp8Var.d = ayb.y(pp8Var.d, min, 100.0f, 0.0f);
                        }
                    } else {
                        pp8Var.c = ayb.y(pp8Var.c, min, 100.0f, 0.0f);
                    }
                } else {
                    pp8Var.b = ayb.y(pp8Var.b, min, 100.0f, 0.0f);
                }
            } else {
                pp8Var.a = ayb.y(pp8Var.a, min, 100.0f, 0.0f);
            }
            invalidate();
            jp8 jp8Var = this.w;
            if (jp8Var != null) {
                sp8 sp8Var = ((lp8) jp8Var).a;
                sp8Var.d();
                do4 do4Var = sp8Var.p0;
                if (do4Var != null) {
                    do4Var.b(false, false, false);
                }
            }
            this.d = y;
        } else if (this.a != 0) {
        } else {
            mn9 mn9Var = this.e;
            this.a = (int) Math.floor(xr1.x(x, mn9Var.a, mn9Var.c / 5.0f, 1.0f));
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        pp8 pp8Var;
        String format;
        mn9 mn9Var = this.e;
        float f2 = mn9Var.c / 5.0f;
        int i = 0;
        int i2 = 0;
        while (true) {
            f = mn9Var.a;
            if (i2 >= 4) {
                break;
            }
            float f3 = f + f2 + (i2 * f2);
            float f4 = mn9Var.b;
            canvas.drawLine(f3, f4, f3, f4 + mn9Var.d, this.f);
            i2++;
        }
        float f5 = mn9Var.b;
        canvas.drawLine(f, f5 + mn9Var.d, f + mn9Var.c, f5, this.h);
        t35 t35Var = this.x;
        int i3 = t35Var.a;
        int i4 = 3;
        Paint paint = this.n;
        if (i3 != 0) {
            if (i3 != 1) {
                if (i3 != 2) {
                    if (i3 != 3) {
                        pp8Var = null;
                    } else {
                        paint.setColor(-13404165);
                        pp8Var = (pp8) t35Var.e;
                    }
                } else {
                    paint.setColor(-15667555);
                    pp8Var = (pp8) t35Var.d;
                }
            } else {
                paint.setColor(-1229492);
                pp8Var = (pp8) t35Var.c;
            }
        } else {
            paint.setColor(-1);
            pp8Var = (pp8) t35Var.b;
        }
        int i5 = 0;
        while (i5 < 5) {
            if (i5 != 0) {
                if (i5 != 1) {
                    if (i5 != 2) {
                        if (i5 != i4) {
                            if (i5 != 4) {
                                format = "";
                            } else {
                                format = String.format(Locale.US, "%.2f", Float.valueOf(pp8Var.e / 100.0f));
                            }
                        } else {
                            format = String.format(Locale.US, "%.2f", Float.valueOf(pp8Var.d / 100.0f));
                        }
                    } else {
                        format = String.format(Locale.US, "%.2f", Float.valueOf(pp8Var.c / 100.0f));
                    }
                } else {
                    format = String.format(Locale.US, "%.2f", Float.valueOf(pp8Var.b / 100.0f));
                }
            } else {
                format = String.format(Locale.US, "%.2f", Float.valueOf(pp8Var.a / 100.0f));
            }
            TextPaint textPaint = this.r;
            canvas.drawText(format, (i5 * f2) + xr1.x(f2, textPaint.measureText(format), 2.0f, mn9Var.a), (mn9Var.b + mn9Var.d) - an.M(4.0f), textPaint);
            i5++;
            i4 = 3;
        }
        float[] a = pp8Var.a();
        invalidate();
        this.s.reset();
        while (true) {
            int length = a.length / 2;
            Path path = this.s;
            if (i < length) {
                float f6 = mn9Var.a;
                int i6 = i << 1;
                if (i == 0) {
                    path.moveTo((a[i6] * mn9Var.c) + f6, ((1.0f - a[i6 + 1]) * mn9Var.d) + mn9Var.b);
                } else {
                    path.lineTo((a[i6] * mn9Var.c) + f6, ((1.0f - a[i6 + 1]) * mn9Var.d) + mn9Var.b);
                }
                i++;
            } else {
                canvas.drawPath(path, paint);
                return;
            }
        }
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kp8.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setDelegate(jp8 jp8Var) {
        this.w = jp8Var;
    }
}
