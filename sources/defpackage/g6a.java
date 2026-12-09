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
public final class g6a extends vd2 {
    public boolean Nd;
    public final RectF Od;
    public final RectF Pd;
    public final RectF Qd;
    public RadialGradient Rd;
    public Paint Sd;
    public Matrix Td;
    private Path Ud;
    public Paint Vd;
    public final Paint Wd;
    public h1c Xd;
    public final gn Yd;
    public final int Zd;
    public final int ae;
    public final h6a be;

    public g6a(h6a h6aVar, Context context, int i, iwb iwbVar, int i2, int i3) {
        super(context, i, false, null, iwbVar);
        this.be = h6aVar;
        this.Zd = i2;
        this.ae = i3;
        this.Nd = false;
        this.Od = new RectF();
        this.Pd = new RectF();
        this.Qd = new RectF();
        this.Ud = new Path();
        this.Wd = new Paint(1);
        this.Yd = new gn(0.0f, this, 0L, 120L, new LinearInterpolator());
    }

    @Override
    public final void M0(Canvas canvas) {
        Paint paint = this.Sd;
        h6a h6aVar = this.be;
        if (paint != null) {
            float f = h6aVar.s;
            RectF rectF = h6aVar.S;
            if (f > 0.0f) {
                if (h6aVar.R) {
                    if (this.Vc) {
                        Bitmap bitmap = h6aVar.Q.getBitmap();
                        if (bitmap != null) {
                            canvas.save();
                            this.Ud.rewind();
                            this.Ud.addCircle(rectF.centerX(), rectF.centerY(), rectF.width() / 2.0f, Path.Direction.CW);
                            canvas.clipPath(this.Ud);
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
                        if (this.Vd == null) {
                            Paint paint2 = new Paint(1);
                            this.Vd = paint2;
                            paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        }
                        canvas.drawCircle(centerX, centerY, width, this.Vd);
                    }
                    getPhotoImage().setAlpha(Math.max(1.0f - this.Yd.d(h6aVar.R), 1.0f - h6aVar.s));
                    getPhotoImage().h(canvas, null);
                } else {
                    getPhotoImage().h(canvas, null);
                }
            }
            this.Td.reset();
            float width2 = (rectF.width() / 76.8f) * h6aVar.w;
            this.Td.postScale(width2, width2);
            this.Td.postTranslate(rectF.centerX(), rectF.centerY());
            this.Rd.setLocalMatrix(this.Td);
            canvas.saveLayerAlpha(rectF, 255, 31);
            super.M0(canvas);
            canvas.save();
            canvas.drawRect(rectF, this.Sd);
            canvas.restore();
            canvas.restore();
        } else {
            super.M0(canvas);
        }
        canvas.saveLayerAlpha(h6aVar.S, (int) (h6aVar.w * 178.0f), 31);
        Paint.Style style = Paint.Style.STROKE;
        Paint paint3 = this.Wd;
        paint3.setStyle(style);
        paint3.setStrokeWidth(bm.M(3.33f));
        paint3.setColor(-1);
        paint3.setStrokeCap(Paint.Cap.ROUND);
        RectF rectF2 = bm.P;
        rectF2.set(h6aVar.S);
        rectF2.inset(bm.M(7.0f), bm.M(7.0f));
        canvas.drawArc(rectF2, -90.0f, (1.0f - h6aVar.b0) * (-360.0f), false, paint3);
        if (this.Xd == null) {
            h1c h1cVar = new h1c(120);
            this.Xd = h1cVar;
            h1cVar.b = true;
        }
        paint3.setStrokeWidth(bm.M(2.8f));
        this.Xd.a((1.0f - h6aVar.b0) * (-360.0f), 1.0f, canvas, paint3, rectF2);
        canvas.restore();
    }

    @Override
    public final void N0(Canvas canvas) {
        float f = this.be.w;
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
        h6a h6aVar = this.be;
        boolean z = h6aVar.T;
        RectF rectF = h6aVar.S;
        if (z) {
            boolean z2 = this.Nd;
            RectF rectF2 = this.Pd;
            RectF rectF3 = this.Od;
            if (!z2) {
                rectF3.set(getPhotoImage().L0, getPhotoImage().M0, getPhotoImage().w(), getPhotoImage().x());
                float min = Math.min(getMeasuredWidth(), getMeasuredHeight()) * 0.92f;
                rectF2.set((getMeasuredWidth() - min) / 2.0f, (getMeasuredHeight() - min) / 2.0f, (getMeasuredWidth() + min) / 2.0f, (getMeasuredHeight() + min) / 2.0f);
                this.Nd = true;
                this.Rd = new RadialGradient(0.0f, 0.0f, 48.0f, new int[]{-1, -1, 0}, new float[]{0.0f, 0.8f, 1.0f}, Shader.TileMode.CLAMP);
                Paint paint = new Paint(1);
                this.Sd = paint;
                paint.setShader(this.Rd);
                this.Sd.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
                this.Td = new Matrix();
            }
            bm.Y1(h6aVar.s, rectF3, rectF2, rectF);
            RectF rectF4 = this.Qd;
            if (!rectF4.equals(rectF)) {
                rectF4.set(rectF);
                h6aVar.c.invalidate();
            }
            u3(rectF.left, rectF.top, rectF.width(), rectF.height());
            getPhotoImage().q0((int) rectF.width());
            if (h6aVar.s > 0.0f && h6aVar.R) {
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), 255, 31);
            } else {
                canvas2 = canvas;
            }
            this.ud = 1.0f - h6aVar.s;
        } else {
            canvas2 = canvas;
        }
        c1(canvas2);
        if (h6aVar.T && h6aVar.s > 0.0f && h6aVar.R) {
            canvas2.restore();
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(this.Zd, this.ae);
    }

    @Override
    public final void p1(Canvas canvas, float f, Integer num) {
        canvas.save();
        cd9 cd9Var = this.N;
        h6a h6aVar = this.be;
        canvas.translate(bm.X1(h6aVar.s, 0, -cd9Var.b), bm.X1(h6aVar.s, h6aVar.P.getBackgroundDrawableBottom() - getBackgroundDrawableBottom(), cd9Var.n));
        super.p1(canvas, (1.0f - h6aVar.s) * f, num);
        canvas.restore();
    }

    @Override
    public final void setVisibility(int i) {
        super.setVisibility(i);
        TextureView textureView = this.be.Q;
        if (textureView != null && i == 8) {
            textureView.setVisibility(i);
        }
    }

    @Override
    public final void z1(float f, Canvas canvas, boolean z) {
        canvas.save();
        h6a h6aVar = this.be;
        if (h6aVar.T) {
            int i = this.P9;
            pa7 pa7Var = h6aVar.N;
            int i2 = 0;
            if (pa7Var != null && pa7Var.P3()) {
                pa7 pa7Var2 = h6aVar.N;
                if (pa7Var2 != null && pa7Var2.D == 19) {
                    i2 = 4;
                }
                i2 += 20;
            }
            canvas.translate(((this.Pd.right - (bm.M(8 + i2) + i)) - this.R9) * h6aVar.s, 0.0f);
        }
        super.z1(f, canvas, z);
        canvas.restore();
    }

    @Override
    public final void setPressed(boolean z) {
    }
}
