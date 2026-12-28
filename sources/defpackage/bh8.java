package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.text.TextPaint;
import android.view.MotionEvent;
import android.view.View;
import java.util.Locale;
public final class bh8 extends View {
    public int a;
    public boolean b;
    public boolean c;
    public float d;
    public final ie9 e;
    public final Paint f;
    public final Paint h;
    public final Paint n;
    public final TextPaint r;
    private Path s;
    public ah8 w;
    public final sz4 x;

    public bh8(Context context, sz4 sz4Var) {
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
        this.x = sz4Var;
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
        gh8 gh8Var;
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
            sz4 sz4Var = this.x;
            int i2 = sz4Var.a;
            if (i2 != 0) {
                if (i2 != 1) {
                    if (i2 != 2) {
                        if (i2 != 3) {
                            gh8Var = null;
                        } else {
                            gh8Var = (gh8) sz4Var.e;
                        }
                    } else {
                        gh8Var = (gh8) sz4Var.d;
                    }
                } else {
                    gh8Var = (gh8) sz4Var.c;
                }
            } else {
                gh8Var = (gh8) sz4Var.b;
            }
            int i3 = this.a;
            if (i3 != 1) {
                if (i3 != 2) {
                    if (i3 != 3) {
                        if (i3 != 4) {
                            if (i3 == 5) {
                                gh8Var.e = emb.y(gh8Var.e, min, 100.0f, 0.0f);
                            }
                        } else {
                            gh8Var.d = emb.y(gh8Var.d, min, 100.0f, 0.0f);
                        }
                    } else {
                        gh8Var.c = emb.y(gh8Var.c, min, 100.0f, 0.0f);
                    }
                } else {
                    gh8Var.b = emb.y(gh8Var.b, min, 100.0f, 0.0f);
                }
            } else {
                gh8Var.a = emb.y(gh8Var.a, min, 100.0f, 0.0f);
            }
            invalidate();
            ah8 ah8Var = this.w;
            if (ah8Var != null) {
                kh8 kh8Var = ((ch8) ah8Var).a;
                kh8Var.d();
                lk4 lk4Var = kh8Var.p0;
                if (lk4Var != null) {
                    lk4Var.b(false, false, false);
                }
            }
            this.d = y;
        } else if (this.a != 0) {
        } else {
            ie9 ie9Var = this.e;
            this.a = (int) Math.floor(mq1.x(x, ie9Var.a, ie9Var.c / 5.0f, 1.0f));
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        gh8 gh8Var;
        String format;
        ie9 ie9Var = this.e;
        float f2 = ie9Var.c / 5.0f;
        int i = 0;
        int i2 = 0;
        while (true) {
            f = ie9Var.a;
            if (i2 >= 4) {
                break;
            }
            float f3 = f + f2 + (i2 * f2);
            float f4 = ie9Var.b;
            canvas.drawLine(f3, f4, f3, f4 + ie9Var.d, this.f);
            i2++;
        }
        float f5 = ie9Var.b;
        canvas.drawLine(f, f5 + ie9Var.d, f + ie9Var.c, f5, this.h);
        sz4 sz4Var = this.x;
        int i3 = sz4Var.a;
        int i4 = 3;
        Paint paint = this.n;
        if (i3 != 0) {
            if (i3 != 1) {
                if (i3 != 2) {
                    if (i3 != 3) {
                        gh8Var = null;
                    } else {
                        paint.setColor(-13404165);
                        gh8Var = (gh8) sz4Var.e;
                    }
                } else {
                    paint.setColor(-15667555);
                    gh8Var = (gh8) sz4Var.d;
                }
            } else {
                paint.setColor(-1229492);
                gh8Var = (gh8) sz4Var.c;
            }
        } else {
            paint.setColor(-1);
            gh8Var = (gh8) sz4Var.b;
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
                                format = String.format(Locale.US, "%.2f", Float.valueOf(gh8Var.e / 100.0f));
                            }
                        } else {
                            format = String.format(Locale.US, "%.2f", Float.valueOf(gh8Var.d / 100.0f));
                        }
                    } else {
                        format = String.format(Locale.US, "%.2f", Float.valueOf(gh8Var.c / 100.0f));
                    }
                } else {
                    format = String.format(Locale.US, "%.2f", Float.valueOf(gh8Var.b / 100.0f));
                }
            } else {
                format = String.format(Locale.US, "%.2f", Float.valueOf(gh8Var.a / 100.0f));
            }
            TextPaint textPaint = this.r;
            canvas.drawText(format, (i5 * f2) + mq1.x(f2, textPaint.measureText(format), 2.0f, ie9Var.a), (ie9Var.b + ie9Var.d) - nm.M(4.0f), textPaint);
            i5++;
            i4 = 3;
        }
        float[] a = gh8Var.a();
        invalidate();
        this.s.reset();
        while (true) {
            int length = a.length / 2;
            Path path = this.s;
            if (i < length) {
                float f6 = ie9Var.a;
                int i6 = i << 1;
                if (i == 0) {
                    path.moveTo((a[i6] * ie9Var.c) + f6, ((1.0f - a[i6 + 1]) * ie9Var.d) + ie9Var.b);
                } else {
                    path.lineTo((a[i6] * ie9Var.c) + f6, ((1.0f - a[i6 + 1]) * ie9Var.d) + ie9Var.b);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bh8.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setDelegate(ah8 ah8Var) {
        this.w = ah8Var;
    }
}
