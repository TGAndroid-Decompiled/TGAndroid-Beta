package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.view.TextureView;
import android.view.animation.LinearInterpolator;
public final class c5a extends ld2 {
    public boolean Pd;
    public final RectF Qd;
    public final RectF Rd;
    public final RectF Sd;
    public RadialGradient Td;
    public Paint Ud;
    public Matrix Vd;
    private Path Wd;
    public Paint Xd;
    public final Paint Yd;
    public g0c Zd;
    public final um ae;
    public final int be;
    public final int ce;
    public final d5a de;

    public c5a(d5a d5aVar, Context context, int i, hvb hvbVar, int i2, int i3) {
        super(context, i, false, null, hvbVar);
        this.de = d5aVar;
        this.be = i2;
        this.ce = i3;
        this.Pd = false;
        this.Qd = new RectF();
        this.Rd = new RectF();
        this.Sd = new RectF();
        this.Wd = new Path();
        this.Yd = new Paint(1);
        this.ae = new um(0.0f, this, 0L, 120L, new LinearInterpolator());
    }

    @Override
    public final void A1(float f, Canvas canvas, boolean z) {
        canvas.save();
        d5a d5aVar = this.de;
        if (d5aVar.T) {
            int i = this.Q9;
            e97 e97Var = d5aVar.N;
            int i2 = 0;
            if (e97Var != null && e97Var.P3()) {
                e97 e97Var2 = d5aVar.N;
                if (e97Var2 != null && e97Var2.D == 19) {
                    i2 = 4;
                }
                i2 += 20;
            }
            canvas.translate(((this.Rd.right - (pl.M(8 + i2) + i)) - this.S9) * d5aVar.s, 0.0f);
        }
        super.A1(f, canvas, z);
        canvas.restore();
    }

    @Override
    public final void N0(Canvas canvas) {
        Paint paint = this.Ud;
        d5a d5aVar = this.de;
        if (paint != null) {
            float f = d5aVar.s;
            RectF rectF = d5aVar.S;
            if (f > 0.0f) {
                if (d5aVar.R) {
                    if (this.Xc) {
                        Bitmap bitmap = d5aVar.Q.getBitmap();
                        if (bitmap != null) {
                            canvas.save();
                            this.Wd.rewind();
                            this.Wd.addCircle(rectF.centerX(), rectF.centerY(), rectF.width() / 2.0f, Path.Direction.CW);
                            canvas.clipPath(this.Wd);
                            canvas.scale(rectF.width() / bitmap.getWidth(), rectF.height() / bitmap.getHeight());
                            canvas.translate(rectF.left, rectF.top);
                            canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
                            canvas.restore();
                            bitmap.recycle();
                        }
                    } else {
                        float centerX = rectF.centerX();
                        float centerY = rectF.centerY();
                        float width = rectF.width() / 2.0f;
                        if (this.Xd == null) {
                            Paint paint2 = new Paint(1);
                            this.Xd = paint2;
                            paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        }
                        canvas.drawCircle(centerX, centerY, width, this.Xd);
                    }
                    getPhotoImage().setAlpha(Math.max(1.0f - this.ae.d(d5aVar.R), 1.0f - d5aVar.s));
                    getPhotoImage().h(canvas, null);
                } else {
                    getPhotoImage().h(canvas, null);
                }
            }
            this.Vd.reset();
            float width2 = (rectF.width() / 76.8f) * d5aVar.w;
            this.Vd.postScale(width2, width2);
            this.Vd.postTranslate(rectF.centerX(), rectF.centerY());
            this.Td.setLocalMatrix(this.Vd);
            canvas.saveLayerAlpha(rectF, 255, 31);
            super.N0(canvas);
            canvas.save();
            canvas.drawRect(rectF, this.Ud);
            canvas.restore();
            canvas.restore();
        } else {
            super.N0(canvas);
        }
        canvas.saveLayerAlpha(d5aVar.S, (int) (d5aVar.w * 178.0f), 31);
        Paint.Style style = Paint.Style.STROKE;
        Paint paint3 = this.Yd;
        paint3.setStyle(style);
        paint3.setStrokeWidth(pl.M(3.33f));
        paint3.setColor(-1);
        paint3.setStrokeCap(Paint.Cap.ROUND);
        RectF rectF2 = pl.P;
        rectF2.set(d5aVar.S);
        rectF2.inset(pl.M(7.0f), pl.M(7.0f));
        canvas.drawArc(rectF2, -90.0f, (1.0f - d5aVar.b0) * (-360.0f), false, paint3);
        if (this.Zd == null) {
            g0c g0cVar = new g0c(120);
            this.Zd = g0cVar;
            g0cVar.b = true;
        }
        paint3.setStrokeWidth(pl.M(2.8f));
        this.Zd.a((1.0f - d5aVar.b0) * (-360.0f), 1.0f, canvas, paint3, rectF2);
        canvas.restore();
    }

    @Override
    public final void O0(Canvas canvas) {
        float f = this.de.w;
        Typeface typeface = pl.a;
        super.O0(canvas);
    }

    @Override
    public final int getBoundsLeft() {
        return 0;
    }

    @Override
    public final int getBoundsRight() {
        return getWidth();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        d5a d5aVar = this.de;
        boolean z = d5aVar.T;
        RectF rectF = d5aVar.S;
        if (z) {
            boolean z2 = this.Pd;
            RectF rectF2 = this.Rd;
            RectF rectF3 = this.Qd;
            if (!z2) {
                rectF3.set(getPhotoImage().L0, getPhotoImage().M0, getPhotoImage().w(), getPhotoImage().x());
                float min = Math.min(getMeasuredWidth(), getMeasuredHeight()) * 0.92f;
                rectF2.set((getMeasuredWidth() - min) / 2.0f, (getMeasuredHeight() - min) / 2.0f, (getMeasuredWidth() + min) / 2.0f, (getMeasuredHeight() + min) / 2.0f);
                this.Pd = true;
                this.Td = new RadialGradient(0.0f, 0.0f, 48.0f, new int[]{-1, -1, 0}, new float[]{0.0f, 0.8f, 1.0f}, Shader.TileMode.CLAMP);
                Paint paint = new Paint(1);
                this.Ud = paint;
                paint.setShader(this.Td);
                this.Ud.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
                this.Vd = new Matrix();
            }
            pl.X1(d5aVar.s, rectF3, rectF2, rectF);
            RectF rectF4 = this.Sd;
            if (!rectF4.equals(rectF)) {
                rectF4.set(rectF);
                d5aVar.c.invalidate();
            }
            x3(rectF.left, rectF.top, rectF.width(), rectF.height());
            getPhotoImage().q0((int) rectF.width());
            if (d5aVar.s > 0.0f && d5aVar.R) {
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), 255, 31);
            } else {
                canvas2 = canvas;
            }
            this.wd = 1.0f - d5aVar.s;
        } else {
            canvas2 = canvas;
        }
        d1(canvas2);
        if (d5aVar.T && d5aVar.s > 0.0f && d5aVar.R) {
            canvas2.restore();
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(this.be, this.ce);
    }

    @Override
    public final void q1(Canvas canvas, float f, Integer num) {
        canvas.save();
        ob9 ob9Var = this.O;
        d5a d5aVar = this.de;
        canvas.translate(pl.W1(d5aVar.s, 0, -ob9Var.b), pl.W1(d5aVar.s, d5aVar.P.getBackgroundDrawableBottom() - getBackgroundDrawableBottom(), ob9Var.n));
        super.q1(canvas, (1.0f - d5aVar.s) * f, num);
        canvas.restore();
    }

    @Override
    public final void setVisibility(int i) {
        super.setVisibility(i);
        TextureView textureView = this.de.Q;
        if (textureView != null && i == 8) {
            textureView.setVisibility(i);
        }
    }

    @Override
    public final void setPressed(boolean z) {
    }
}
