package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.text.TextPaint;
import android.view.MotionEvent;
import android.view.View;
import java.util.Locale;
public final class oo8 extends View {
    public int a;
    public boolean b;
    public boolean c;
    public float d;
    public final sm9 e;
    public final Paint f;
    public final Paint h;
    public final Paint n;
    public final TextPaint r;
    private Path s;
    public no8 w;
    public final w35 x;

    public oo8(Context context, w35 w35Var) {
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
        this.x = w35Var;
        paint.setColor(-1711276033);
        paint.setStrokeWidth(cn.M(1.0f));
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint2.setColor(-1711276033);
        paint2.setStrokeWidth(cn.M(2.0f));
        paint2.setStyle(style);
        paint3.setColor(-1);
        paint3.setStrokeWidth(cn.M(2.0f));
        paint3.setStyle(style);
        textPaint.setColor(-4210753);
        textPaint.setTextSize(cn.M(13.0f));
    }

    public final void a(int i, MotionEvent motionEvent) {
        to8 to8Var;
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
            w35 w35Var = this.x;
            int i2 = w35Var.a;
            if (i2 != 0) {
                if (i2 != 1) {
                    if (i2 != 2) {
                        if (i2 != 3) {
                            to8Var = null;
                        } else {
                            to8Var = (to8) w35Var.e;
                        }
                    } else {
                        to8Var = (to8) w35Var.d;
                    }
                } else {
                    to8Var = (to8) w35Var.c;
                }
            } else {
                to8Var = (to8) w35Var.b;
            }
            int i3 = this.a;
            if (i3 != 1) {
                if (i3 != 2) {
                    if (i3 != 3) {
                        if (i3 != 4) {
                            if (i3 == 5) {
                                to8Var.e = bxb.y(to8Var.e, min, 100.0f, 0.0f);
                            }
                        } else {
                            to8Var.d = bxb.y(to8Var.d, min, 100.0f, 0.0f);
                        }
                    } else {
                        to8Var.c = bxb.y(to8Var.c, min, 100.0f, 0.0f);
                    }
                } else {
                    to8Var.b = bxb.y(to8Var.b, min, 100.0f, 0.0f);
                }
            } else {
                to8Var.a = bxb.y(to8Var.a, min, 100.0f, 0.0f);
            }
            invalidate();
            no8 no8Var = this.w;
            if (no8Var != null) {
                xo8 xo8Var = ((po8) no8Var).a;
                xo8Var.d();
                io4 io4Var = xo8Var.p0;
                if (io4Var != null) {
                    io4Var.b(false, false, false);
                }
            }
            this.d = y;
        } else if (this.a != 0) {
        } else {
            sm9 sm9Var = this.e;
            this.a = (int) Math.floor(bs1.x(x, sm9Var.a, sm9Var.c / 5.0f, 1.0f));
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        to8 to8Var;
        String format;
        sm9 sm9Var = this.e;
        float f2 = sm9Var.c / 5.0f;
        int i = 0;
        int i2 = 0;
        while (true) {
            f = sm9Var.a;
            if (i2 >= 4) {
                break;
            }
            float f3 = f + f2 + (i2 * f2);
            float f4 = sm9Var.b;
            canvas.drawLine(f3, f4, f3, f4 + sm9Var.d, this.f);
            i2++;
        }
        float f5 = sm9Var.b;
        canvas.drawLine(f, f5 + sm9Var.d, f + sm9Var.c, f5, this.h);
        w35 w35Var = this.x;
        int i3 = w35Var.a;
        int i4 = 3;
        Paint paint = this.n;
        if (i3 != 0) {
            if (i3 != 1) {
                if (i3 != 2) {
                    if (i3 != 3) {
                        to8Var = null;
                    } else {
                        paint.setColor(-13404165);
                        to8Var = (to8) w35Var.e;
                    }
                } else {
                    paint.setColor(-15667555);
                    to8Var = (to8) w35Var.d;
                }
            } else {
                paint.setColor(-1229492);
                to8Var = (to8) w35Var.c;
            }
        } else {
            paint.setColor(-1);
            to8Var = (to8) w35Var.b;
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
                                format = String.format(Locale.US, "%.2f", Float.valueOf(to8Var.e / 100.0f));
                            }
                        } else {
                            format = String.format(Locale.US, "%.2f", Float.valueOf(to8Var.d / 100.0f));
                        }
                    } else {
                        format = String.format(Locale.US, "%.2f", Float.valueOf(to8Var.c / 100.0f));
                    }
                } else {
                    format = String.format(Locale.US, "%.2f", Float.valueOf(to8Var.b / 100.0f));
                }
            } else {
                format = String.format(Locale.US, "%.2f", Float.valueOf(to8Var.a / 100.0f));
            }
            TextPaint textPaint = this.r;
            canvas.drawText(format, (i5 * f2) + bs1.x(f2, textPaint.measureText(format), 2.0f, sm9Var.a), (sm9Var.b + sm9Var.d) - cn.M(4.0f), textPaint);
            i5++;
            i4 = 3;
        }
        float[] a = to8Var.a();
        invalidate();
        this.s.reset();
        while (true) {
            int length = a.length / 2;
            Path path = this.s;
            if (i < length) {
                float f6 = sm9Var.a;
                int i6 = i << 1;
                if (i == 0) {
                    path.moveTo((a[i6] * sm9Var.c) + f6, ((1.0f - a[i6 + 1]) * sm9Var.d) + sm9Var.b);
                } else {
                    path.lineTo((a[i6] * sm9Var.c) + f6, ((1.0f - a[i6 + 1]) * sm9Var.d) + sm9Var.b);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oo8.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setDelegate(no8 no8Var) {
        this.w = no8Var;
    }
}
