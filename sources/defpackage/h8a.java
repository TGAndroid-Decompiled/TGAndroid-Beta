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
public final class h8a extends pd2 {
    public boolean Ye;
    public final RectF Ze;
    public final RectF af;
    public final RectF bf;
    public RadialGradient cf;
    public Paint df;
    public Matrix ef;
    private Path ff;
    public Paint gf;
    public final Paint hf;
    public are jf;
    public final sn kf;
    public final int lf;
    public final int mf;
    public final i8a nf;

    public h8a(i8a i8aVar, Context context, int i, ule uleVar, int i2, int i3) {
        super(context, i, false, null, uleVar);
        this.nf = i8aVar;
        this.lf = i2;
        this.mf = i3;
        this.Ye = false;
        this.Ze = new RectF();
        this.af = new RectF();
        this.bf = new RectF();
        this.ff = new Path();
        this.hf = new Paint(1);
        this.kf = new sn(0.0f, this, 0L, 120L, new LinearInterpolator());
    }

    @Override
    public final void D1(float f, Canvas canvas, boolean z) {
        canvas.save();
        i8a i8aVar = this.nf;
        if (i8aVar.W) {
            int i = this.ia;
            dc7 dc7Var = i8aVar.Q;
            int i2 = 0;
            if (dc7Var != null && dc7Var.c4()) {
                dc7 dc7Var2 = i8aVar.Q;
                if (dc7Var2 != null && dc7Var2.D == 19) {
                    i2 = 4;
                }
                i2 += 20;
            }
            canvas.translate(((this.af.right - (nm.M(8 + i2) + i)) - this.ka) * i8aVar.s, 0.0f);
        }
        super.D1(f, canvas, z);
        canvas.restore();
    }

    @Override
    public final void O0(Canvas canvas) {
        Paint paint = this.df;
        i8a i8aVar = this.nf;
        if (paint != null) {
            float f = i8aVar.s;
            RectF rectF = i8aVar.V;
            if (f > 0.0f) {
                if (i8aVar.U) {
                    if (this.Fd) {
                        Bitmap bitmap = i8aVar.T.getBitmap();
                        if (bitmap != null) {
                            canvas.save();
                            this.ff.rewind();
                            this.ff.addCircle(rectF.centerX(), rectF.centerY(), rectF.width() / 2.0f, Path.Direction.CW);
                            canvas.clipPath(this.ff);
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
                        if (this.gf == null) {
                            Paint paint2 = new Paint(1);
                            this.gf = paint2;
                            paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        }
                        canvas.drawCircle(centerX, centerY, width, this.gf);
                    }
                    getPhotoImage().setAlpha(Math.max(1.0f - this.kf.e(i8aVar.U), 1.0f - i8aVar.s));
                    getPhotoImage().g(canvas);
                } else {
                    getPhotoImage().g(canvas);
                }
            }
            this.ef.reset();
            float width2 = (rectF.width() / 76.8f) * i8aVar.w;
            this.ef.postScale(width2, width2);
            this.ef.postTranslate(rectF.centerX(), rectF.centerY());
            this.cf.setLocalMatrix(this.ef);
            canvas.saveLayerAlpha(rectF, 255, 31);
            super.O0(canvas);
            canvas.save();
            canvas.drawRect(rectF, this.df);
            canvas.restore();
            canvas.restore();
        } else {
            super.O0(canvas);
        }
        canvas.saveLayerAlpha(i8aVar.V, (int) (i8aVar.w * 178.0f), 31);
        Paint.Style style = Paint.Style.STROKE;
        Paint paint3 = this.hf;
        paint3.setStyle(style);
        paint3.setStrokeWidth(nm.M(3.33f));
        paint3.setColor(-1);
        paint3.setStrokeCap(Paint.Cap.ROUND);
        RectF rectF2 = nm.P;
        rectF2.set(i8aVar.V);
        rectF2.inset(nm.M(7.0f), nm.M(7.0f));
        canvas.drawArc(rectF2, -90.0f, (1.0f - i8aVar.f0) * (-360.0f), false, paint3);
        if (this.jf == null) {
            are areVar = new are(120);
            this.jf = areVar;
            areVar.b = true;
        }
        paint3.setStrokeWidth(nm.M(2.8f));
        this.jf.a((1.0f - i8aVar.f0) * (-360.0f), 1.0f, canvas, paint3, rectF2);
        canvas.restore();
    }

    @Override
    public final void P0(Canvas canvas) {
        float f = this.nf.w;
        Typeface typeface = nm.a;
        super.P0(canvas);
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
        i8a i8aVar = this.nf;
        boolean z = i8aVar.W;
        RectF rectF = i8aVar.V;
        if (z) {
            boolean z2 = this.Ye;
            RectF rectF2 = this.af;
            RectF rectF3 = this.Ze;
            if (!z2) {
                rectF3.set(getPhotoImage().O0, getPhotoImage().P0, getPhotoImage().v(), getPhotoImage().w());
                float min = Math.min(getMeasuredWidth(), getMeasuredHeight()) * 0.92f;
                rectF2.set((getMeasuredWidth() - min) / 2.0f, (getMeasuredHeight() - min) / 2.0f, (getMeasuredWidth() + min) / 2.0f, (getMeasuredHeight() + min) / 2.0f);
                this.Ye = true;
                this.cf = new RadialGradient(0.0f, 0.0f, 48.0f, new int[]{-1, -1, 0}, new float[]{0.0f, 0.8f, 1.0f}, Shader.TileMode.CLAMP);
                Paint paint = new Paint(1);
                this.df = paint;
                paint.setShader(this.cf);
                this.df.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
                this.ef = new Matrix();
            }
            nm.Z1(i8aVar.s, rectF3, rectF2, rectF);
            RectF rectF4 = this.bf;
            if (!rectF4.equals(rectF)) {
                rectF4.set(rectF);
                i8aVar.c.invalidate();
            }
            M3(rectF.left, rectF.top, rectF.width(), rectF.height());
            getPhotoImage().o0((int) rectF.width());
            if (i8aVar.s > 0.0f && i8aVar.U) {
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), 255, 31);
            } else {
                canvas2 = canvas;
            }
            this.ve = 1.0f - i8aVar.s;
        } else {
            canvas2 = canvas;
        }
        f1(canvas2);
        if (i8aVar.W && i8aVar.s > 0.0f && i8aVar.U) {
            canvas2.restore();
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(this.lf, this.mf);
    }

    @Override
    public final void s1(Canvas canvas, float f, Integer num) {
        canvas.save();
        bf9 bf9Var = this.R;
        i8a i8aVar = this.nf;
        canvas.translate(nm.Y1(i8aVar.s, 0, -bf9Var.b), nm.Y1(i8aVar.s, i8aVar.S.getBackgroundDrawableBottom() - getBackgroundDrawableBottom(), bf9Var.n));
        super.s1(canvas, (1.0f - i8aVar.s) * f, num);
        canvas.restore();
    }

    @Override
    public final void setVisibility(int i) {
        super.setVisibility(i);
        TextureView textureView = this.nf.T;
        if (textureView != null && i == 8) {
            textureView.setVisibility(i);
        }
    }

    @Override
    public final void setPressed(boolean z) {
    }
}
