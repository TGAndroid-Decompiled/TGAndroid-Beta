package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.text.TextPaint;
import android.view.MotionEvent;
import android.view.View;
import java.util.Locale;
public final class ed8 extends View {
    public int a;
    public boolean b;
    public boolean c;
    public float d;
    public final ra9 e;
    public final Paint f;
    public final Paint h;
    public final Paint n;
    public final TextPaint r;
    private Path s;
    public dd8 w;
    public final ow4 x;

    public ed8(Context context, ow4 ow4Var) {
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
        this.x = ow4Var;
        paint.setColor(-1711276033);
        paint.setStrokeWidth(gl.M(1.0f));
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint2.setColor(-1711276033);
        paint2.setStrokeWidth(gl.M(2.0f));
        paint2.setStyle(style);
        paint3.setColor(-1);
        paint3.setStrokeWidth(gl.M(2.0f));
        paint3.setStyle(style);
        textPaint.setColor(-4210753);
        textPaint.setTextSize(gl.M(13.0f));
    }

    public final void a(int i, MotionEvent motionEvent) {
        jd8 jd8Var;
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
            ow4 ow4Var = this.x;
            int i2 = ow4Var.a;
            if (i2 != 0) {
                if (i2 != 1) {
                    if (i2 != 2) {
                        if (i2 != 3) {
                            jd8Var = null;
                        } else {
                            jd8Var = (jd8) ow4Var.e;
                        }
                    } else {
                        jd8Var = (jd8) ow4Var.d;
                    }
                } else {
                    jd8Var = (jd8) ow4Var.c;
                }
            } else {
                jd8Var = (jd8) ow4Var.b;
            }
            int i3 = this.a;
            if (i3 != 1) {
                if (i3 != 2) {
                    if (i3 != 3) {
                        if (i3 != 4) {
                            if (i3 == 5) {
                                jd8Var.e = psb.f(jd8Var.e, min, 100.0f, 0.0f);
                            }
                        } else {
                            jd8Var.d = psb.f(jd8Var.d, min, 100.0f, 0.0f);
                        }
                    } else {
                        jd8Var.c = psb.f(jd8Var.c, min, 100.0f, 0.0f);
                    }
                } else {
                    jd8Var.b = psb.f(jd8Var.b, min, 100.0f, 0.0f);
                }
            } else {
                jd8Var.a = psb.f(jd8Var.a, min, 100.0f, 0.0f);
            }
            invalidate();
            dd8 dd8Var = this.w;
            if (dd8Var != null) {
                md8 md8Var = ((fd8) dd8Var).a;
                md8Var.d();
                qh4 qh4Var = md8Var.m0;
                if (qh4Var != null) {
                    qh4Var.b(false, false, false);
                }
            }
            this.d = y;
        } else if (this.a != 0) {
        } else {
            ra9 ra9Var = this.e;
            this.a = (int) Math.floor(pp1.z(x, ra9Var.a, ra9Var.c / 5.0f, 1.0f));
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        jd8 jd8Var;
        String format;
        ra9 ra9Var = this.e;
        float f2 = ra9Var.c / 5.0f;
        int i = 0;
        int i2 = 0;
        while (true) {
            f = ra9Var.a;
            if (i2 >= 4) {
                break;
            }
            float f3 = f + f2 + (i2 * f2);
            float f4 = ra9Var.b;
            canvas.drawLine(f3, f4, f3, f4 + ra9Var.d, this.f);
            i2++;
        }
        float f5 = ra9Var.b;
        canvas.drawLine(f, f5 + ra9Var.d, f + ra9Var.c, f5, this.h);
        ow4 ow4Var = this.x;
        int i3 = ow4Var.a;
        int i4 = 3;
        Paint paint = this.n;
        if (i3 != 0) {
            if (i3 != 1) {
                if (i3 != 2) {
                    if (i3 != 3) {
                        jd8Var = null;
                    } else {
                        paint.setColor(-13404165);
                        jd8Var = (jd8) ow4Var.e;
                    }
                } else {
                    paint.setColor(-15667555);
                    jd8Var = (jd8) ow4Var.d;
                }
            } else {
                paint.setColor(-1229492);
                jd8Var = (jd8) ow4Var.c;
            }
        } else {
            paint.setColor(-1);
            jd8Var = (jd8) ow4Var.b;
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
                                format = String.format(Locale.US, "%.2f", Float.valueOf(jd8Var.e / 100.0f));
                            }
                        } else {
                            format = String.format(Locale.US, "%.2f", Float.valueOf(jd8Var.d / 100.0f));
                        }
                    } else {
                        format = String.format(Locale.US, "%.2f", Float.valueOf(jd8Var.c / 100.0f));
                    }
                } else {
                    format = String.format(Locale.US, "%.2f", Float.valueOf(jd8Var.b / 100.0f));
                }
            } else {
                format = String.format(Locale.US, "%.2f", Float.valueOf(jd8Var.a / 100.0f));
            }
            TextPaint textPaint = this.r;
            canvas.drawText(format, (i5 * f2) + pp1.z(f2, textPaint.measureText(format), 2.0f, ra9Var.a), (ra9Var.b + ra9Var.d) - gl.M(4.0f), textPaint);
            i5++;
            i4 = 3;
        }
        float[] a = jd8Var.a();
        invalidate();
        this.s.reset();
        while (true) {
            int length = a.length / 2;
            Path path = this.s;
            if (i < length) {
                float f6 = ra9Var.a;
                int i6 = i << 1;
                if (i == 0) {
                    path.moveTo((a[i6] * ra9Var.c) + f6, ((1.0f - a[i6 + 1]) * ra9Var.d) + ra9Var.b);
                } else {
                    path.lineTo((a[i6] * ra9Var.c) + f6, ((1.0f - a[i6 + 1]) * ra9Var.d) + ra9Var.b);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ed8.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setDelegate(dd8 dd8Var) {
        this.w = dd8Var;
    }
}
