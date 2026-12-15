package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.text.TextPaint;
import android.view.MotionEvent;
import android.view.View;
import java.util.Locale;
public final class kh8 extends View {
    public int a;
    public boolean b;
    public boolean c;
    public float d;
    public final bf9 e;
    public final Paint f;
    public final Paint h;
    public final Paint n;
    public final TextPaint r;
    private Path s;
    public jh8 w;
    public final ry4 x;

    public kh8(Context context, ry4 ry4Var) {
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
        this.x = ry4Var;
        paint.setColor(-1711276033);
        paint.setStrokeWidth(bm.M(1.0f));
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint2.setColor(-1711276033);
        paint2.setStrokeWidth(bm.M(2.0f));
        paint2.setStyle(style);
        paint3.setColor(-1);
        paint3.setStrokeWidth(bm.M(2.0f));
        paint3.setStyle(style);
        textPaint.setColor(-4210753);
        textPaint.setTextSize(bm.M(13.0f));
    }

    public final void a(int i, MotionEvent motionEvent) {
        ph8 ph8Var;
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
            ry4 ry4Var = this.x;
            int i2 = ry4Var.a;
            if (i2 != 0) {
                if (i2 != 1) {
                    if (i2 != 2) {
                        if (i2 != 3) {
                            ph8Var = null;
                        } else {
                            ph8Var = (ph8) ry4Var.e;
                        }
                    } else {
                        ph8Var = (ph8) ry4Var.d;
                    }
                } else {
                    ph8Var = (ph8) ry4Var.c;
                }
            } else {
                ph8Var = (ph8) ry4Var.b;
            }
            int i3 = this.a;
            if (i3 != 1) {
                if (i3 != 2) {
                    if (i3 != 3) {
                        if (i3 != 4) {
                            if (i3 == 5) {
                                ph8Var.e = qs9.y(ph8Var.e, min, 100.0f, 0.0f);
                            }
                        } else {
                            ph8Var.d = qs9.y(ph8Var.d, min, 100.0f, 0.0f);
                        }
                    } else {
                        ph8Var.c = qs9.y(ph8Var.c, min, 100.0f, 0.0f);
                    }
                } else {
                    ph8Var.b = qs9.y(ph8Var.b, min, 100.0f, 0.0f);
                }
            } else {
                ph8Var.a = qs9.y(ph8Var.a, min, 100.0f, 0.0f);
            }
            invalidate();
            jh8 jh8Var = this.w;
            if (jh8Var != null) {
                sh8 sh8Var = ((lh8) jh8Var).a;
                sh8Var.d();
                sj4 sj4Var = sh8Var.m0;
                if (sj4Var != null) {
                    sj4Var.b(false, false, false);
                }
            }
            this.d = y;
        } else if (this.a != 0) {
        } else {
            bf9 bf9Var = this.e;
            this.a = (int) Math.floor(ds1.y(x, bf9Var.a, bf9Var.c / 5.0f, 1.0f));
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        ph8 ph8Var;
        String format;
        bf9 bf9Var = this.e;
        float f2 = bf9Var.c / 5.0f;
        int i = 0;
        int i2 = 0;
        while (true) {
            f = bf9Var.a;
            if (i2 >= 4) {
                break;
            }
            float f3 = f + f2 + (i2 * f2);
            float f4 = bf9Var.b;
            canvas.drawLine(f3, f4, f3, f4 + bf9Var.d, this.f);
            i2++;
        }
        float f5 = bf9Var.b;
        canvas.drawLine(f, f5 + bf9Var.d, f + bf9Var.c, f5, this.h);
        ry4 ry4Var = this.x;
        int i3 = ry4Var.a;
        int i4 = 3;
        Paint paint = this.n;
        if (i3 != 0) {
            if (i3 != 1) {
                if (i3 != 2) {
                    if (i3 != 3) {
                        ph8Var = null;
                    } else {
                        paint.setColor(-13404165);
                        ph8Var = (ph8) ry4Var.e;
                    }
                } else {
                    paint.setColor(-15667555);
                    ph8Var = (ph8) ry4Var.d;
                }
            } else {
                paint.setColor(-1229492);
                ph8Var = (ph8) ry4Var.c;
            }
        } else {
            paint.setColor(-1);
            ph8Var = (ph8) ry4Var.b;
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
                                format = String.format(Locale.US, "%.2f", Float.valueOf(ph8Var.e / 100.0f));
                            }
                        } else {
                            format = String.format(Locale.US, "%.2f", Float.valueOf(ph8Var.d / 100.0f));
                        }
                    } else {
                        format = String.format(Locale.US, "%.2f", Float.valueOf(ph8Var.c / 100.0f));
                    }
                } else {
                    format = String.format(Locale.US, "%.2f", Float.valueOf(ph8Var.b / 100.0f));
                }
            } else {
                format = String.format(Locale.US, "%.2f", Float.valueOf(ph8Var.a / 100.0f));
            }
            TextPaint textPaint = this.r;
            canvas.drawText(format, (i5 * f2) + ds1.y(f2, textPaint.measureText(format), 2.0f, bf9Var.a), (bf9Var.b + bf9Var.d) - bm.M(4.0f), textPaint);
            i5++;
            i4 = 3;
        }
        float[] a = ph8Var.a();
        invalidate();
        this.s.reset();
        while (true) {
            int length = a.length / 2;
            Path path = this.s;
            if (i < length) {
                float f6 = bf9Var.a;
                int i6 = i << 1;
                if (i == 0) {
                    path.moveTo((a[i6] * bf9Var.c) + f6, ((1.0f - a[i6 + 1]) * bf9Var.d) + bf9Var.b);
                } else {
                    path.lineTo((a[i6] * bf9Var.c) + f6, ((1.0f - a[i6 + 1]) * bf9Var.d) + bf9Var.b);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kh8.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setDelegate(jh8 jh8Var) {
        this.w = jh8Var;
    }
}
