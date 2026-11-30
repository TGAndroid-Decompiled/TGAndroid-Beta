package defpackage;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.text.TextPaint;
import android.view.View;
public final class ayc extends View {
    public ObjectAnimator E;
    public final View F;
    public int[] G;
    public final v10 H;
    public final Paint I;
    public float J;
    public final kqb a;
    public final Paint b;
    public final Paint c;
    public final TextPaint d;
    public final Paint e;
    public String f;
    public int h;
    public int n;
    public final RectF r;
    public boolean s;
    public final Canvas w;
    public final Bitmap x;
    public float y;

    public ayc(Context context, boolean z, View view, kqb kqbVar) {
        super(context);
        this.G = new int[4];
        this.H = new v10(this);
        this.I = new Paint(1);
        this.a = kqbVar;
        this.r = new RectF();
        if (z) {
            Bitmap createBitmap = Bitmap.createBitmap(gl.M(18.0f), gl.M(18.0f), Bitmap.Config.ARGB_4444);
            this.x = createBitmap;
            this.w = new Canvas(createBitmap);
        }
        this.F = view;
        TextPaint textPaint = new TextPaint(1);
        this.d = textPaint;
        textPaint.setTextSize(gl.M(14.0f));
        textPaint.setTypeface(gl.o());
        Paint paint = new Paint(1);
        this.c = paint;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(gl.M(2.0f));
        paint.setColor(0);
        paint.setStrokeCap(Paint.Cap.ROUND);
        PorterDuff.Mode mode = PorterDuff.Mode.CLEAR;
        paint.setXfermode(new PorterDuffXfermode(mode));
        Paint paint2 = new Paint(1);
        this.b = paint2;
        paint2.setColor(0);
        paint2.setXfermode(new PorterDuffXfermode(mode));
        this.e = new Paint(1);
    }

    private void setProgress(float f) {
        if (this.y == f) {
            return;
        }
        this.y = f;
        invalidate();
    }

    public final void a(boolean z, boolean z2) {
        if (z == this.s) {
            return;
        }
        this.s = z;
        float f = 0.0f;
        if (z2) {
            if (z) {
                f = 1.0f;
            }
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, this.H, f);
            this.E = ofFloat;
            ofFloat.setDuration(300L);
            this.E.start();
            return;
        }
        ObjectAnimator objectAnimator = this.E;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        if (z) {
            f = 1.0f;
        }
        this.y = f;
        invalidate();
    }

    public final void b(int i, int i2) {
        int[] iArr = this.G;
        if (iArr == null) {
            iArr = new int[4];
            this.G = iArr;
        }
        iArr[i] = i2;
        invalidate();
    }

    public TextPaint getTextPaint() {
        return this.d;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        Paint paint;
        boolean g;
        float f;
        float f2;
        Paint paint2;
        Canvas canvas2 = canvas;
        RectF rectF = this.r;
        rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        View view = this.F;
        kqb kqbVar = this.a;
        pqb.s(this, view, kqbVar);
        float measuredHeight = getMeasuredHeight() / 2;
        float measuredHeight2 = getMeasuredHeight() / 2;
        if (kqbVar != null) {
            paint = kqbVar.d("paintChatActionBackground");
        } else {
            paint = null;
        }
        if (paint == null) {
            paint = pqb.T0("paintChatActionBackground");
        }
        canvas2.drawRoundRect(rectF, measuredHeight, measuredHeight2, paint);
        if (kqbVar == null) {
            g = pqb.b1();
        } else {
            g = kqbVar.g();
        }
        if (g) {
            float measuredHeight3 = getMeasuredHeight() / 2;
            float measuredHeight4 = getMeasuredHeight() / 2;
            if (kqbVar != null) {
                paint2 = kqbVar.d("paintChatActionBackgroundDarken");
            } else {
                paint2 = null;
            }
            if (paint2 == null) {
                paint2 = pqb.T0("paintChatActionBackgroundDarken");
            }
            canvas2.drawRoundRect(rectF, measuredHeight3, measuredHeight4, paint2);
        }
        if (this.J > 0.0f) {
            canvas2.drawRoundRect(rectF, getMeasuredHeight() / 2, getMeasuredHeight() / 2, this.I);
        }
        int i = pqb.Zc;
        int v0 = pqb.v0(i, kqbVar);
        TextPaint textPaint = this.d;
        textPaint.setColor(v0);
        int D = km8.D(28.0f, getMeasuredWidth() - this.h, 2);
        canvas2.drawText(this.f, gl.M(28.0f) + D, gl.M(21.0f), textPaint);
        canvas2.save();
        canvas2.translate(D, gl.M(7.0f));
        Bitmap bitmap = this.x;
        int i2 = 0;
        Paint paint3 = this.e;
        if (bitmap != null) {
            float f3 = this.y;
            int i3 = (f3 > 0.5f ? 1 : (f3 == 0.5f ? 0 : -1));
            float f4 = f3 / 0.5f;
            if (i3 <= 0) {
                f = f4;
            } else {
                f4 = 2.0f - f4;
                f = 1.0f;
            }
            float M = gl.M(1.0f) * f4;
            rectF.set(M, M, gl.M(18.0f) - M, gl.M(18.0f) - M);
            bitmap.eraseColor(0);
            paint3.setColor(pqb.v0(i, kqbVar));
            Canvas canvas3 = this.w;
            canvas3.drawRoundRect(rectF, rectF.width() / 2.0f, rectF.height() / 2.0f, paint3);
            if (f != 1.0f) {
                float min = Math.min(gl.M(7.0f), (gl.M(7.0f) * f) + M);
                rectF.set(gl.M(2.0f) + min, gl.M(2.0f) + min, gl.M(16.0f) - min, gl.M(16.0f) - min);
                canvas3.drawRoundRect(rectF, rectF.width() / 2.0f, rectF.height() / 2.0f, this.b);
            }
            if (this.y > 0.5f) {
                Paint paint4 = this.c;
                canvas3.drawLine(gl.M(7.3f), gl.M(13.0f), (int) (gl.M(7.3f) - (gl.M(2.5f) * f2)), (int) (gl.M(13.0f) - (gl.M(2.5f) * (1.0f - f4))), paint4);
                canvas3.drawLine(gl.M(7.3f), gl.M(13.0f), (int) ((gl.M(6.0f) * f2) + gl.M(7.3f)), (int) (gl.M(13.0f) - (gl.M(6.0f) * f2)), paint4);
            }
            canvas2.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
        } else {
            rectF.set(0.0f, 0.0f, gl.M(18.0f), gl.M(18.0f));
            int[] iArr = this.G;
            if (iArr[3] != 0) {
                while (i2 < 4) {
                    paint3.setColor(this.G[i2]);
                    RectF rectF2 = rectF;
                    canvas2.drawArc(rectF2, (i2 * 90) - 90, 90.0f, true, paint3);
                    i2++;
                    rectF = rectF2;
                    canvas2 = canvas;
                }
            } else {
                RectF rectF3 = rectF;
                if (iArr[2] != 0) {
                    while (i2 < 3) {
                        paint3.setColor(this.G[i2]);
                        RectF rectF4 = rectF3;
                        canvas.drawArc(rectF4, (i2 * 120) - 90, 120.0f, true, paint3);
                        rectF3 = rectF4;
                        i2++;
                    }
                } else if (iArr[1] != 0) {
                    while (i2 < 2) {
                        paint3.setColor(this.G[i2]);
                        RectF rectF5 = rectF3;
                        canvas.drawArc(rectF5, (i2 * 180) - 90, 180.0f, true, paint3);
                        i2++;
                        rectF3 = rectF5;
                    }
                } else {
                    canvas2 = canvas;
                    paint3.setColor(iArr[0]);
                    canvas2.drawRoundRect(rectF3, rectF3.width() / 2.0f, rectF3.height() / 2.0f, paint3);
                }
            }
            canvas2 = canvas;
        }
        canvas2.restore();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(km8.E(56.0f, this.n, 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(32.0f), 1073741824));
    }

    public void setDimAmount(float f) {
        this.J = f;
        this.I.setColor(en2.o(-16777216, (int) (f * 255.0f)));
        invalidate();
    }
}
