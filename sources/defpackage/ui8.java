package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.text.TextPaint;
import android.view.MotionEvent;
import android.view.View;
import java.util.Locale;
public final class ui8 extends View {
    public int a;
    public boolean b;
    public boolean c;
    public float d;
    public final ag9 e;
    public final Paint f;
    public final Paint h;
    public final Paint n;
    public final TextPaint r;
    private Path s;
    public ti8 w;
    public final tz4 x;

    public ui8(Context context, tz4 tz4Var) {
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
        this.x = tz4Var;
        paint.setColor(-1711276033);
        paint.setStrokeWidth(nm.M(1.0f));
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint2.setColor(-1711276033);
        paint2.setStrokeWidth(nm.M(2.0f));
        paint2.setStyle(style);
        paint3.setColor(-1);
        paint3.setStrokeWidth(nm.M(2.0f));
        paint3.setStyle(style);
        textPaint.setColor(-4210753);
        textPaint.setTextSize(nm.M(13.0f));
    }

    public final void a(int i, MotionEvent motionEvent) {
        zi8 zi8Var;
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
            tz4 tz4Var = this.x;
            int i2 = tz4Var.a;
            if (i2 != 0) {
                if (i2 != 1) {
                    if (i2 != 2) {
                        if (i2 != 3) {
                            zi8Var = null;
                        } else {
                            zi8Var = (zi8) tz4Var.e;
                        }
                    } else {
                        zi8Var = (zi8) tz4Var.d;
                    }
                } else {
                    zi8Var = (zi8) tz4Var.c;
                }
            } else {
                zi8Var = (zi8) tz4Var.b;
            }
            int i3 = this.a;
            if (i3 != 1) {
                if (i3 != 2) {
                    if (i3 != 3) {
                        if (i3 != 4) {
                            if (i3 == 5) {
                                zi8Var.e = mob.y(zi8Var.e, min, 100.0f, 0.0f);
                            }
                        } else {
                            zi8Var.d = mob.y(zi8Var.d, min, 100.0f, 0.0f);
                        }
                    } else {
                        zi8Var.c = mob.y(zi8Var.c, min, 100.0f, 0.0f);
                    }
                } else {
                    zi8Var.b = mob.y(zi8Var.b, min, 100.0f, 0.0f);
                }
            } else {
                zi8Var.a = mob.y(zi8Var.a, min, 100.0f, 0.0f);
            }
            invalidate();
            ti8 ti8Var = this.w;
            if (ti8Var != null) {
                cj8 cj8Var = ((vi8) ti8Var).a;
                cj8Var.d();
                mk4 mk4Var = cj8Var.p0;
                if (mk4Var != null) {
                    mk4Var.b(false, false, false);
                }
            }
            this.d = y;
        } else if (this.a != 0) {
        } else {
            ag9 ag9Var = this.e;
            this.a = (int) Math.floor(oq1.x(x, ag9Var.a, ag9Var.c / 5.0f, 1.0f));
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        zi8 zi8Var;
        String format;
        ag9 ag9Var = this.e;
        float f2 = ag9Var.c / 5.0f;
        int i = 0;
        int i2 = 0;
        while (true) {
            f = ag9Var.a;
            if (i2 >= 4) {
                break;
            }
            float f3 = f + f2 + (i2 * f2);
            float f4 = ag9Var.b;
            canvas.drawLine(f3, f4, f3, f4 + ag9Var.d, this.f);
            i2++;
        }
        float f5 = ag9Var.b;
        canvas.drawLine(f, f5 + ag9Var.d, f + ag9Var.c, f5, this.h);
        tz4 tz4Var = this.x;
        int i3 = tz4Var.a;
        int i4 = 3;
        Paint paint = this.n;
        if (i3 != 0) {
            if (i3 != 1) {
                if (i3 != 2) {
                    if (i3 != 3) {
                        zi8Var = null;
                    } else {
                        paint.setColor(-13404165);
                        zi8Var = (zi8) tz4Var.e;
                    }
                } else {
                    paint.setColor(-15667555);
                    zi8Var = (zi8) tz4Var.d;
                }
            } else {
                paint.setColor(-1229492);
                zi8Var = (zi8) tz4Var.c;
            }
        } else {
            paint.setColor(-1);
            zi8Var = (zi8) tz4Var.b;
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
                                format = String.format(Locale.US, "%.2f", Float.valueOf(zi8Var.e / 100.0f));
                            }
                        } else {
                            format = String.format(Locale.US, "%.2f", Float.valueOf(zi8Var.d / 100.0f));
                        }
                    } else {
                        format = String.format(Locale.US, "%.2f", Float.valueOf(zi8Var.c / 100.0f));
                    }
                } else {
                    format = String.format(Locale.US, "%.2f", Float.valueOf(zi8Var.b / 100.0f));
                }
            } else {
                format = String.format(Locale.US, "%.2f", Float.valueOf(zi8Var.a / 100.0f));
            }
            TextPaint textPaint = this.r;
            canvas.drawText(format, (i5 * f2) + oq1.x(f2, textPaint.measureText(format), 2.0f, ag9Var.a), (ag9Var.b + ag9Var.d) - nm.M(4.0f), textPaint);
            i5++;
            i4 = 3;
        }
        float[] a = zi8Var.a();
        invalidate();
        this.s.reset();
        while (true) {
            int length = a.length / 2;
            Path path = this.s;
            if (i < length) {
                float f6 = ag9Var.a;
                int i6 = i << 1;
                if (i == 0) {
                    path.moveTo((a[i6] * ag9Var.c) + f6, ((1.0f - a[i6 + 1]) * ag9Var.d) + ag9Var.b);
                } else {
                    path.lineTo((a[i6] * ag9Var.c) + f6, ((1.0f - a[i6 + 1]) * ag9Var.d) + ag9Var.b);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ui8.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setDelegate(ti8 ti8Var) {
        this.w = ti8Var;
    }
}
