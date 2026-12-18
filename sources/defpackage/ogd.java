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
public final class ogd extends View {
    public float H;
    public ObjectAnimator I;
    public final View J;
    public int[] K;
    public final m30 L;
    public final Paint M;
    public float N;
    public final f6c a;
    public final xpa b;
    public final Paint c;
    public final Paint d;
    public final TextPaint e;
    public final Paint f;
    public String h;
    public int n;
    public int r;
    public final RectF s;
    public boolean w;
    public final Canvas x;
    public final Bitmap y;

    public ogd(Context context, boolean z, View view, f6c f6cVar) {
        super(context);
        this.K = new int[4];
        this.L = new m30(this);
        this.M = new Paint(1);
        this.a = f6cVar;
        this.b = new xpa(f6cVar);
        this.s = new RectF();
        if (z) {
            Bitmap createBitmap = Bitmap.createBitmap(cm.M(18.0f), cm.M(18.0f), Bitmap.Config.ARGB_4444);
            this.y = createBitmap;
            this.x = new Canvas(createBitmap);
        }
        this.J = view;
        TextPaint textPaint = new TextPaint(1);
        this.e = textPaint;
        textPaint.setTextSize(cm.M(14.0f));
        textPaint.setTypeface(cm.o());
        Paint paint = new Paint(1);
        this.d = paint;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(cm.M(2.0f));
        paint.setColor(0);
        paint.setStrokeCap(Paint.Cap.ROUND);
        PorterDuff.Mode mode = PorterDuff.Mode.CLEAR;
        paint.setXfermode(new PorterDuffXfermode(mode));
        Paint paint2 = new Paint(1);
        this.c = paint2;
        paint2.setColor(0);
        paint2.setXfermode(new PorterDuffXfermode(mode));
        this.f = new Paint(1);
    }

    private void setProgress(float f) {
        if (this.H == f) {
            return;
        }
        this.H = f;
        invalidate();
    }

    public final void a(boolean z, boolean z2) {
        if (z == this.w) {
            return;
        }
        this.w = z;
        float f = 0.0f;
        if (z2) {
            if (z) {
                f = 1.0f;
            }
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, this.L, f);
            this.I = ofFloat;
            ofFloat.setDuration(300L);
            this.I.start();
            return;
        }
        ObjectAnimator objectAnimator = this.I;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        if (z) {
            f = 1.0f;
        }
        this.H = f;
        invalidate();
    }

    public final void b(int i, int i2) {
        int[] iArr = this.K;
        if (iArr == null) {
            iArr = new int[4];
            this.K = iArr;
        }
        iArr[i] = i2;
        invalidate();
    }

    public TextPaint getTextPaint() {
        return this.e;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        float f2;
        float f3;
        Canvas canvas2 = canvas;
        RectF rectF = this.s;
        rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        View view = this.J;
        xpa xpaVar = this.b;
        j6c.G1(this, view, xpaVar);
        canvas2.drawRoundRect(rectF, getMeasuredHeight() / 2, getMeasuredHeight() / 2, xpaVar.b(1.0f, 1));
        if (this.N > 0.0f) {
            canvas2.drawRoundRect(rectF, getMeasuredHeight() / 2, getMeasuredHeight() / 2, this.M);
        }
        int i = j6c.Tc;
        f6c f6cVar = this.a;
        int u0 = j6c.u0(i, f6cVar);
        TextPaint textPaint = this.e;
        textPaint.setColor(u0);
        int E = wz8.E(28.0f, getMeasuredWidth() - this.n, 2);
        canvas2.drawText(this.h, cm.M(28.0f) + E, cm.M(21.0f), textPaint);
        canvas2.save();
        canvas2.translate(E, cm.M(7.0f));
        Bitmap bitmap = this.y;
        int i2 = 0;
        Paint paint = this.f;
        if (bitmap != null) {
            float f4 = this.H;
            int i3 = (f4 > 0.5f ? 1 : (f4 == 0.5f ? 0 : -1));
            float f5 = f4 / 0.5f;
            if (i3 <= 0) {
                f = f5;
                f2 = 1.0f;
            } else {
                f5 = 2.0f - f5;
                f = 1.0f;
                f2 = 1.0f;
            }
            float M = cm.M(f2) * f5;
            rectF.set(M, M, cm.M(18.0f) - M, cm.M(18.0f) - M);
            bitmap.eraseColor(0);
            paint.setColor(j6c.u0(i, f6cVar));
            Canvas canvas3 = this.x;
            canvas3.drawRoundRect(rectF, rectF.width() / 2.0f, rectF.height() / 2.0f, paint);
            if (f != f2) {
                float min = Math.min(cm.M(7.0f), (cm.M(7.0f) * f) + M);
                rectF.set(cm.M(2.0f) + min, cm.M(2.0f) + min, cm.M(16.0f) - min, cm.M(16.0f) - min);
                canvas3.drawRoundRect(rectF, rectF.width() / 2.0f, rectF.height() / 2.0f, this.c);
            }
            if (this.H > 0.5f) {
                Paint paint2 = this.d;
                canvas3.drawLine(cm.M(7.3f), cm.M(13.0f), (int) (cm.M(7.3f) - (cm.M(2.5f) * f3)), (int) (cm.M(13.0f) - (cm.M(2.5f) * (f2 - f5))), paint2);
                canvas3.drawLine(cm.M(7.3f), cm.M(13.0f), (int) ((cm.M(6.0f) * f3) + cm.M(7.3f)), (int) (cm.M(13.0f) - (cm.M(6.0f) * f3)), paint2);
            }
            canvas2.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
        } else {
            rectF.set(0.0f, 0.0f, cm.M(18.0f), cm.M(18.0f));
            int[] iArr = this.K;
            if (iArr[3] != 0) {
                while (i2 < 4) {
                    paint.setColor(this.K[i2]);
                    RectF rectF2 = rectF;
                    canvas2.drawArc(rectF2, (i2 * 90) - 90, 90.0f, true, paint);
                    i2++;
                    rectF = rectF2;
                    canvas2 = canvas;
                }
            } else {
                RectF rectF3 = rectF;
                if (iArr[2] != 0) {
                    while (i2 < 3) {
                        paint.setColor(this.K[i2]);
                        RectF rectF4 = rectF3;
                        canvas.drawArc(rectF4, (i2 * 120) - 90, 120.0f, true, paint);
                        rectF3 = rectF4;
                        i2++;
                    }
                } else if (iArr[1] != 0) {
                    while (i2 < 2) {
                        paint.setColor(this.K[i2]);
                        RectF rectF5 = rectF3;
                        canvas.drawArc(rectF5, (i2 * 180) - 90, 180.0f, true, paint);
                        i2++;
                        rectF3 = rectF5;
                    }
                } else {
                    canvas2 = canvas;
                    paint.setColor(iArr[0]);
                    canvas2.drawRoundRect(rectF3, rectF3.width() / 2.0f, rectF3.height() / 2.0f, paint);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(cm.M(56.0f) + this.r, 1073741824), View.MeasureSpec.makeMeasureSpec(cm.M(32.0f), 1073741824));
    }

    public void setDimAmount(float f) {
        this.N = f;
        this.M.setColor(lq2.o(-16777216, (int) (f * 255.0f)));
        invalidate();
    }
}
