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
public final class c7a extends yd2 {
    public boolean je;
    public final RectF ke;
    public final RectF le;
    public final RectF me;
    public RadialGradient ne;
    public Paint oe;
    public Matrix pe;
    private Path qe;
    public Paint re;
    public final Paint se;
    public t2c te;
    public final gn ue;
    public final int ve;
    public final int we;
    public final d7a xe;

    public c7a(d7a d7aVar, Context context, int i, rxb rxbVar, int i2, int i3) {
        super(context, i, false, null, rxbVar);
        this.xe = d7aVar;
        this.ve = i2;
        this.we = i3;
        this.je = false;
        this.ke = new RectF();
        this.le = new RectF();
        this.me = new RectF();
        this.qe = new Path();
        this.se = new Paint(1);
        this.ue = new gn(0.0f, this, 0L, 120L, new LinearInterpolator());
    }

    @Override
    public final void M0(Canvas canvas) {
        Paint paint = this.oe;
        d7a d7aVar = this.xe;
        if (paint != null) {
            float f = d7aVar.s;
            RectF rectF = d7aVar.S;
            if (f > 0.0f) {
                if (d7aVar.R) {
                    if (this.bd) {
                        Bitmap bitmap = d7aVar.Q.getBitmap();
                        if (bitmap != null) {
                            canvas.save();
                            this.qe.rewind();
                            this.qe.addCircle(rectF.centerX(), rectF.centerY(), rectF.width() / 2.0f, Path.Direction.CW);
                            canvas.clipPath(this.qe);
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
                        if (this.re == null) {
                            Paint paint2 = new Paint(1);
                            this.re = paint2;
                            paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        }
                        canvas.drawCircle(centerX, centerY, width, this.re);
                    }
                    getPhotoImage().setAlpha(Math.max(1.0f - this.ue.d(d7aVar.R), 1.0f - d7aVar.s));
                    getPhotoImage().h(canvas, null);
                } else {
                    getPhotoImage().h(canvas, null);
                }
            }
            this.pe.reset();
            float width2 = (rectF.width() / 76.8f) * d7aVar.w;
            this.pe.postScale(width2, width2);
            this.pe.postTranslate(rectF.centerX(), rectF.centerY());
            this.ne.setLocalMatrix(this.pe);
            canvas.saveLayerAlpha(rectF, 255, 31);
            super.M0(canvas);
            canvas.save();
            canvas.drawRect(rectF, this.oe);
            canvas.restore();
            canvas.restore();
        } else {
            super.M0(canvas);
        }
        canvas.saveLayerAlpha(d7aVar.S, (int) (d7aVar.w * 178.0f), 31);
        Paint.Style style = Paint.Style.STROKE;
        Paint paint3 = this.se;
        paint3.setStyle(style);
        paint3.setStrokeWidth(bm.M(3.33f));
        paint3.setColor(-1);
        paint3.setStrokeCap(Paint.Cap.ROUND);
        RectF rectF2 = bm.P;
        rectF2.set(d7aVar.S);
        rectF2.inset(bm.M(7.0f), bm.M(7.0f));
        canvas.drawArc(rectF2, -90.0f, (1.0f - d7aVar.b0) * (-360.0f), false, paint3);
        if (this.te == null) {
            t2c t2cVar = new t2c(120);
            this.te = t2cVar;
            t2cVar.b = true;
        }
        paint3.setStrokeWidth(bm.M(2.8f));
        this.te.a((1.0f - d7aVar.b0) * (-360.0f), 1.0f, canvas, paint3, rectF2);
        canvas.restore();
    }

    @Override
    public final void N0(Canvas canvas) {
        float f = this.xe.w;
        Typeface typeface = bm.a;
        super.N0(canvas);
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
        d7a d7aVar = this.xe;
        boolean z = d7aVar.T;
        RectF rectF = d7aVar.S;
        if (z) {
            boolean z2 = this.je;
            RectF rectF2 = this.le;
            RectF rectF3 = this.ke;
            if (!z2) {
                rectF3.set(getPhotoImage().L0, getPhotoImage().M0, getPhotoImage().w(), getPhotoImage().x());
                float min = Math.min(getMeasuredWidth(), getMeasuredHeight()) * 0.92f;
                rectF2.set((getMeasuredWidth() - min) / 2.0f, (getMeasuredHeight() - min) / 2.0f, (getMeasuredWidth() + min) / 2.0f, (getMeasuredHeight() + min) / 2.0f);
                this.je = true;
                this.ne = new RadialGradient(0.0f, 0.0f, 48.0f, new int[]{-1, -1, 0}, new float[]{0.0f, 0.8f, 1.0f}, Shader.TileMode.CLAMP);
                Paint paint = new Paint(1);
                this.oe = paint;
                paint.setShader(this.ne);
                this.oe.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
                this.pe = new Matrix();
            }
            bm.Y1(d7aVar.s, rectF3, rectF2, rectF);
            RectF rectF4 = this.me;
            if (!rectF4.equals(rectF)) {
                rectF4.set(rectF);
                d7aVar.c.invalidate();
            }
            y3(rectF.left, rectF.top, rectF.width(), rectF.height());
            getPhotoImage().q0((int) rectF.width());
            if (d7aVar.s > 0.0f && d7aVar.R) {
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), 255, 31);
            } else {
                canvas2 = canvas;
            }
            this.Qd = 1.0f - d7aVar.s;
        } else {
            canvas2 = canvas;
        }
        c1(canvas2);
        if (d7aVar.T && d7aVar.s > 0.0f && d7aVar.R) {
            canvas2.restore();
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(this.ve, this.we);
    }

    @Override
    public final void p1(Canvas canvas, float f, Integer num) {
        canvas.save();
        vd9 vd9Var = this.O;
        d7a d7aVar = this.xe;
        canvas.translate(bm.X1(d7aVar.s, 0, -vd9Var.b), bm.X1(d7aVar.s, d7aVar.P.getBackgroundDrawableBottom() - getBackgroundDrawableBottom(), vd9Var.n));
        super.p1(canvas, (1.0f - d7aVar.s) * f, num);
        canvas.restore();
    }

    @Override
    public final void setVisibility(int i) {
        super.setVisibility(i);
        TextureView textureView = this.xe.Q;
        if (textureView != null && i == 8) {
            textureView.setVisibility(i);
        }
    }

    @Override
    public final void y1(float f, Canvas canvas, boolean z) {
        canvas.save();
        d7a d7aVar = this.xe;
        if (d7aVar.T) {
            int i = this.S9;
            xa7 xa7Var = d7aVar.N;
            int i2 = 0;
            if (xa7Var != null && xa7Var.Q3()) {
                xa7 xa7Var2 = d7aVar.N;
                if (xa7Var2 != null && xa7Var2.D == 19) {
                    i2 = 4;
                }
                i2 += 20;
            }
            canvas.translate(((this.le.right - (bm.M(8 + i2) + i)) - this.U9) * d7aVar.s, 0.0f);
        }
        super.y1(f, canvas, z);
        canvas.restore();
    }

    @Override
    public final void setPressed(boolean z) {
    }
}
