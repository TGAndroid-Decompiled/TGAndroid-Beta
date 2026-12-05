package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.text.TextPaint;
import android.view.MotionEvent;
import android.view.View;
import java.util.Locale;
public final class cf8 extends View {
    public int a;
    public boolean b;
    public boolean c;
    public float d;
    public final rc9 e;
    public final Paint f;
    public final Paint h;
    public final Paint n;
    public final TextPaint r;
    private Path s;
    public bf8 w;
    public final sx4 x;

    public cf8(Context context, sx4 sx4Var) {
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
        this.x = sx4Var;
        paint.setColor(-1711276033);
        paint.setStrokeWidth(pl.M(1.0f));
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint2.setColor(-1711276033);
        paint2.setStrokeWidth(pl.M(2.0f));
        paint2.setStyle(style);
        paint3.setColor(-1);
        paint3.setStrokeWidth(pl.M(2.0f));
        paint3.setStyle(style);
        textPaint.setColor(-4210753);
        textPaint.setTextSize(pl.M(13.0f));
    }

    public final void a(int i, MotionEvent motionEvent) {
        hf8 hf8Var;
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
            sx4 sx4Var = this.x;
            int i2 = sx4Var.a;
            if (i2 != 0) {
                if (i2 != 1) {
                    if (i2 != 2) {
                        if (i2 != 3) {
                            hf8Var = null;
                        } else {
                            hf8Var = (hf8) sx4Var.e;
                        }
                    } else {
                        hf8Var = (hf8) sx4Var.d;
                    }
                } else {
                    hf8Var = (hf8) sx4Var.c;
                }
            } else {
                hf8Var = (hf8) sx4Var.b;
            }
            int i3 = this.a;
            if (i3 != 1) {
                if (i3 != 2) {
                    if (i3 != 3) {
                        if (i3 != 4) {
                            if (i3 == 5) {
                                hf8Var.e = wub.f(hf8Var.e, min, 100.0f, 0.0f);
                            }
                        } else {
                            hf8Var.d = wub.f(hf8Var.d, min, 100.0f, 0.0f);
                        }
                    } else {
                        hf8Var.c = wub.f(hf8Var.c, min, 100.0f, 0.0f);
                    }
                } else {
                    hf8Var.b = wub.f(hf8Var.b, min, 100.0f, 0.0f);
                }
            } else {
                hf8Var.a = wub.f(hf8Var.a, min, 100.0f, 0.0f);
            }
            invalidate();
            bf8 bf8Var = this.w;
            if (bf8Var != null) {
                kf8 kf8Var = ((df8) bf8Var).a;
                kf8Var.d();
                vi4 vi4Var = kf8Var.m0;
                if (vi4Var != null) {
                    vi4Var.b(false, false, false);
                }
            }
            this.d = y;
        } else if (this.a != 0) {
        } else {
            rc9 rc9Var = this.e;
            this.a = (int) Math.floor(cq1.y(x, rc9Var.a, rc9Var.c / 5.0f, 1.0f));
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        hf8 hf8Var;
        String format;
        rc9 rc9Var = this.e;
        float f2 = rc9Var.c / 5.0f;
        int i = 0;
        int i2 = 0;
        while (true) {
            f = rc9Var.a;
            if (i2 >= 4) {
                break;
            }
            float f3 = f + f2 + (i2 * f2);
            float f4 = rc9Var.b;
            canvas.drawLine(f3, f4, f3, f4 + rc9Var.d, this.f);
            i2++;
        }
        float f5 = rc9Var.b;
        canvas.drawLine(f, f5 + rc9Var.d, f + rc9Var.c, f5, this.h);
        sx4 sx4Var = this.x;
        int i3 = sx4Var.a;
        int i4 = 3;
        Paint paint = this.n;
        if (i3 != 0) {
            if (i3 != 1) {
                if (i3 != 2) {
                    if (i3 != 3) {
                        hf8Var = null;
                    } else {
                        paint.setColor(-13404165);
                        hf8Var = (hf8) sx4Var.e;
                    }
                } else {
                    paint.setColor(-15667555);
                    hf8Var = (hf8) sx4Var.d;
                }
            } else {
                paint.setColor(-1229492);
                hf8Var = (hf8) sx4Var.c;
            }
        } else {
            paint.setColor(-1);
            hf8Var = (hf8) sx4Var.b;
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
                                format = String.format(Locale.US, "%.2f", Float.valueOf(hf8Var.e / 100.0f));
                            }
                        } else {
                            format = String.format(Locale.US, "%.2f", Float.valueOf(hf8Var.d / 100.0f));
                        }
                    } else {
                        format = String.format(Locale.US, "%.2f", Float.valueOf(hf8Var.c / 100.0f));
                    }
                } else {
                    format = String.format(Locale.US, "%.2f", Float.valueOf(hf8Var.b / 100.0f));
                }
            } else {
                format = String.format(Locale.US, "%.2f", Float.valueOf(hf8Var.a / 100.0f));
            }
            TextPaint textPaint = this.r;
            canvas.drawText(format, (i5 * f2) + cq1.y(f2, textPaint.measureText(format), 2.0f, rc9Var.a), (rc9Var.b + rc9Var.d) - pl.M(4.0f), textPaint);
            i5++;
            i4 = 3;
        }
        float[] a = hf8Var.a();
        invalidate();
        this.s.reset();
        while (true) {
            int length = a.length / 2;
            Path path = this.s;
            if (i < length) {
                float f6 = rc9Var.a;
                int i6 = i << 1;
                if (i == 0) {
                    path.moveTo((a[i6] * rc9Var.c) + f6, ((1.0f - a[i6 + 1]) * rc9Var.d) + rc9Var.b);
                } else {
                    path.lineTo((a[i6] * rc9Var.c) + f6, ((1.0f - a[i6 + 1]) * rc9Var.d) + rc9Var.b);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cf8.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setDelegate(bf8 bf8Var) {
        this.w = bf8Var;
    }
}
