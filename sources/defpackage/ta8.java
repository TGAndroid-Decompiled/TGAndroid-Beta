package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.text.TextPaint;
import android.view.MotionEvent;
import android.view.View;
import java.util.Locale;
public final class ta8 extends View {
    public int a;
    public boolean b;
    public boolean c;
    public float d;
    public final i89 e;
    public final Paint f;
    public final Paint h;
    public final Paint n;
    public final TextPaint r;
    private Path s;
    public sa8 w;
    public final ko x;

    public ta8(Context context, ko koVar) {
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
        this.x = koVar;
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
        ya8 ya8Var;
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
            ko koVar = this.x;
            int i2 = koVar.a;
            if (i2 != 0) {
                if (i2 != 1) {
                    if (i2 != 2) {
                        if (i2 != 3) {
                            ya8Var = null;
                        } else {
                            ya8Var = (ya8) koVar.e;
                        }
                    } else {
                        ya8Var = (ya8) koVar.d;
                    }
                } else {
                    ya8Var = (ya8) koVar.c;
                }
            } else {
                ya8Var = (ya8) koVar.b;
            }
            int i3 = this.a;
            if (i3 != 1) {
                if (i3 != 2) {
                    if (i3 != 3) {
                        if (i3 != 4) {
                            if (i3 == 5) {
                                ya8Var.e = mqb.f(ya8Var.e, min, 100.0f, 0.0f);
                            }
                        } else {
                            ya8Var.d = mqb.f(ya8Var.d, min, 100.0f, 0.0f);
                        }
                    } else {
                        ya8Var.c = mqb.f(ya8Var.c, min, 100.0f, 0.0f);
                    }
                } else {
                    ya8Var.b = mqb.f(ya8Var.b, min, 100.0f, 0.0f);
                }
            } else {
                ya8Var.a = mqb.f(ya8Var.a, min, 100.0f, 0.0f);
            }
            invalidate();
            sa8 sa8Var = this.w;
            if (sa8Var != null) {
                ab8 ab8Var = ((ua8) sa8Var).a;
                ab8Var.d();
                og4 og4Var = ab8Var.m0;
                if (og4Var != null) {
                    og4Var.b(false, false, false);
                }
            }
            this.d = y;
        } else if (this.a != 0) {
        } else {
            i89 i89Var = this.e;
            this.a = (int) Math.floor(dp1.z(x, i89Var.a, i89Var.c / 5.0f, 1.0f));
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        ya8 ya8Var;
        String format;
        i89 i89Var = this.e;
        float f2 = i89Var.c / 5.0f;
        int i = 0;
        int i2 = 0;
        while (true) {
            f = i89Var.a;
            if (i2 >= 4) {
                break;
            }
            float f3 = f + f2 + (i2 * f2);
            float f4 = i89Var.b;
            canvas.drawLine(f3, f4, f3, f4 + i89Var.d, this.f);
            i2++;
        }
        float f5 = i89Var.b;
        canvas.drawLine(f, f5 + i89Var.d, f + i89Var.c, f5, this.h);
        ko koVar = this.x;
        int i3 = koVar.a;
        int i4 = 3;
        Paint paint = this.n;
        if (i3 != 0) {
            if (i3 != 1) {
                if (i3 != 2) {
                    if (i3 != 3) {
                        ya8Var = null;
                    } else {
                        paint.setColor(-13404165);
                        ya8Var = (ya8) koVar.e;
                    }
                } else {
                    paint.setColor(-15667555);
                    ya8Var = (ya8) koVar.d;
                }
            } else {
                paint.setColor(-1229492);
                ya8Var = (ya8) koVar.c;
            }
        } else {
            paint.setColor(-1);
            ya8Var = (ya8) koVar.b;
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
                                format = String.format(Locale.US, "%.2f", Float.valueOf(ya8Var.e / 100.0f));
                            }
                        } else {
                            format = String.format(Locale.US, "%.2f", Float.valueOf(ya8Var.d / 100.0f));
                        }
                    } else {
                        format = String.format(Locale.US, "%.2f", Float.valueOf(ya8Var.c / 100.0f));
                    }
                } else {
                    format = String.format(Locale.US, "%.2f", Float.valueOf(ya8Var.b / 100.0f));
                }
            } else {
                format = String.format(Locale.US, "%.2f", Float.valueOf(ya8Var.a / 100.0f));
            }
            TextPaint textPaint = this.r;
            canvas.drawText(format, (i5 * f2) + dp1.z(f2, textPaint.measureText(format), 2.0f, i89Var.a), (i89Var.b + i89Var.d) - gl.M(4.0f), textPaint);
            i5++;
            i4 = 3;
        }
        float[] a = ya8Var.a();
        invalidate();
        this.s.reset();
        while (true) {
            int length = a.length / 2;
            Path path = this.s;
            if (i < length) {
                float f6 = i89Var.a;
                int i6 = i << 1;
                if (i == 0) {
                    path.moveTo((a[i6] * i89Var.c) + f6, ((1.0f - a[i6 + 1]) * i89Var.d) + i89Var.b);
                } else {
                    path.lineTo((a[i6] * i89Var.c) + f6, ((1.0f - a[i6 + 1]) * i89Var.d) + i89Var.b);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ta8.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setDelegate(sa8 sa8Var) {
        this.w = sa8Var;
    }
}
