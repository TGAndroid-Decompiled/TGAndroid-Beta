package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.text.TextPaint;
import android.view.MotionEvent;
import android.view.View;
import java.util.Locale;
public final class td8 extends View {
    public int a;
    public boolean b;
    public boolean c;
    public float d;
    public final ib9 e;
    public final Paint f;
    public final Paint h;
    public final Paint n;
    public final TextPaint r;
    private Path s;
    public sd8 w;
    public final ix4 x;

    public td8(Context context, ix4 ix4Var) {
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
        this.x = ix4Var;
        paint.setColor(-1711276033);
        paint.setStrokeWidth(ol.M(1.0f));
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint2.setColor(-1711276033);
        paint2.setStrokeWidth(ol.M(2.0f));
        paint2.setStyle(style);
        paint3.setColor(-1);
        paint3.setStrokeWidth(ol.M(2.0f));
        paint3.setStyle(style);
        textPaint.setColor(-4210753);
        textPaint.setTextSize(ol.M(13.0f));
    }

    public final void a(int i, MotionEvent motionEvent) {
        yd8 yd8Var;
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
            ix4 ix4Var = this.x;
            int i2 = ix4Var.a;
            if (i2 != 0) {
                if (i2 != 1) {
                    if (i2 != 2) {
                        if (i2 != 3) {
                            yd8Var = null;
                        } else {
                            yd8Var = (yd8) ix4Var.e;
                        }
                    } else {
                        yd8Var = (yd8) ix4Var.d;
                    }
                } else {
                    yd8Var = (yd8) ix4Var.c;
                }
            } else {
                yd8Var = (yd8) ix4Var.b;
            }
            int i3 = this.a;
            if (i3 != 1) {
                if (i3 != 2) {
                    if (i3 != 3) {
                        if (i3 != 4) {
                            if (i3 == 5) {
                                yd8Var.e = ttb.f(yd8Var.e, min, 100.0f, 0.0f);
                            }
                        } else {
                            yd8Var.d = ttb.f(yd8Var.d, min, 100.0f, 0.0f);
                        }
                    } else {
                        yd8Var.c = ttb.f(yd8Var.c, min, 100.0f, 0.0f);
                    }
                } else {
                    yd8Var.b = ttb.f(yd8Var.b, min, 100.0f, 0.0f);
                }
            } else {
                yd8Var.a = ttb.f(yd8Var.a, min, 100.0f, 0.0f);
            }
            invalidate();
            sd8 sd8Var = this.w;
            if (sd8Var != null) {
                be8 be8Var = ((ud8) sd8Var).a;
                be8Var.d();
                li4 li4Var = be8Var.m0;
                if (li4Var != null) {
                    li4Var.b(false, false, false);
                }
            }
            this.d = y;
        } else if (this.a != 0) {
        } else {
            ib9 ib9Var = this.e;
            this.a = (int) Math.floor(cq1.z(x, ib9Var.a, ib9Var.c / 5.0f, 1.0f));
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        yd8 yd8Var;
        String format;
        ib9 ib9Var = this.e;
        float f2 = ib9Var.c / 5.0f;
        int i = 0;
        int i2 = 0;
        while (true) {
            f = ib9Var.a;
            if (i2 >= 4) {
                break;
            }
            float f3 = f + f2 + (i2 * f2);
            float f4 = ib9Var.b;
            canvas.drawLine(f3, f4, f3, f4 + ib9Var.d, this.f);
            i2++;
        }
        float f5 = ib9Var.b;
        canvas.drawLine(f, f5 + ib9Var.d, f + ib9Var.c, f5, this.h);
        ix4 ix4Var = this.x;
        int i3 = ix4Var.a;
        int i4 = 3;
        Paint paint = this.n;
        if (i3 != 0) {
            if (i3 != 1) {
                if (i3 != 2) {
                    if (i3 != 3) {
                        yd8Var = null;
                    } else {
                        paint.setColor(-13404165);
                        yd8Var = (yd8) ix4Var.e;
                    }
                } else {
                    paint.setColor(-15667555);
                    yd8Var = (yd8) ix4Var.d;
                }
            } else {
                paint.setColor(-1229492);
                yd8Var = (yd8) ix4Var.c;
            }
        } else {
            paint.setColor(-1);
            yd8Var = (yd8) ix4Var.b;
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
                                format = String.format(Locale.US, "%.2f", Float.valueOf(yd8Var.e / 100.0f));
                            }
                        } else {
                            format = String.format(Locale.US, "%.2f", Float.valueOf(yd8Var.d / 100.0f));
                        }
                    } else {
                        format = String.format(Locale.US, "%.2f", Float.valueOf(yd8Var.c / 100.0f));
                    }
                } else {
                    format = String.format(Locale.US, "%.2f", Float.valueOf(yd8Var.b / 100.0f));
                }
            } else {
                format = String.format(Locale.US, "%.2f", Float.valueOf(yd8Var.a / 100.0f));
            }
            TextPaint textPaint = this.r;
            canvas.drawText(format, (i5 * f2) + cq1.z(f2, textPaint.measureText(format), 2.0f, ib9Var.a), (ib9Var.b + ib9Var.d) - ol.M(4.0f), textPaint);
            i5++;
            i4 = 3;
        }
        float[] a = yd8Var.a();
        invalidate();
        this.s.reset();
        while (true) {
            int length = a.length / 2;
            Path path = this.s;
            if (i < length) {
                float f6 = ib9Var.a;
                int i6 = i << 1;
                if (i == 0) {
                    path.moveTo((a[i6] * ib9Var.c) + f6, ((1.0f - a[i6 + 1]) * ib9Var.d) + ib9Var.b);
                } else {
                    path.lineTo((a[i6] * ib9Var.c) + f6, ((1.0f - a[i6 + 1]) * ib9Var.d) + ib9Var.b);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.td8.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setDelegate(sd8 sd8Var) {
        this.w = sd8Var;
    }
}
