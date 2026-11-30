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
public final class u0a extends ec2 {
    public boolean Md;
    public final RectF Nd;
    public final RectF Od;
    public RadialGradient Pd;
    public Paint Qd;
    public Matrix Rd;
    private Path Sd;
    public Paint Td;
    public final Paint Ud;
    public jvb Vd;
    public final lm Wd;
    public final int Xd;
    public final int Yd;
    public final v0a Zd;

    public u0a(v0a v0aVar, Context context, int i, kqb kqbVar, int i2, int i3) {
        super(context, i, false, null, kqbVar);
        this.Zd = v0aVar;
        this.Xd = i2;
        this.Yd = i3;
        this.Md = false;
        this.Nd = new RectF();
        this.Od = new RectF();
        this.Sd = new Path();
        this.Ud = new Paint(1);
        this.Wd = new lm(0.0f, this, 0L, 120L, new LinearInterpolator());
    }

    @Override
    public final void A1(float f, Canvas canvas, boolean z) {
        canvas.save();
        v0a v0aVar = this.Zd;
        if (v0aVar.T) {
            int i = this.N9;
            y57 y57Var = v0aVar.N;
            int i2 = 0;
            if (y57Var != null && y57Var.O3()) {
                y57 y57Var2 = v0aVar.N;
                if (y57Var2 != null && y57Var2.D == 19) {
                    i2 = 4;
                }
                i2 += 20;
            }
            canvas.translate(((this.Od.right - (gl.M(8 + i2) + i)) - this.P9) * v0aVar.s, 0.0f);
        }
        super.A1(f, canvas, z);
        canvas.restore();
    }

    @Override
    public final void N0(Canvas canvas) {
        Paint paint = this.Qd;
        v0a v0aVar = this.Zd;
        if (paint != null) {
            float f = v0aVar.s;
            RectF rectF = v0aVar.S;
            if (f > 0.0f) {
                if (v0aVar.R) {
                    if (this.Uc) {
                        Bitmap bitmap = v0aVar.Q.getBitmap();
                        if (bitmap != null) {
                            canvas.save();
                            this.Sd.rewind();
                            this.Sd.addCircle(rectF.centerX(), rectF.centerY(), rectF.width() / 2.0f, Path.Direction.CW);
                            canvas.clipPath(this.Sd);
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
                        if (this.Td == null) {
                            Paint paint2 = new Paint(1);
                            this.Td = paint2;
                            paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        }
                        canvas.drawCircle(centerX, centerY, width, this.Td);
                    }
                    getPhotoImage().setAlpha(Math.max(1.0f - this.Wd.d(v0aVar.R), 1.0f - v0aVar.s));
                    getPhotoImage().h(canvas, null);
                } else {
                    getPhotoImage().h(canvas, null);
                }
            }
            this.Rd.reset();
            float width2 = (rectF.width() / 76.8f) * v0aVar.w;
            this.Rd.postScale(width2, width2);
            this.Rd.postTranslate(rectF.centerX(), rectF.centerY());
            this.Pd.setLocalMatrix(this.Rd);
            canvas.saveLayerAlpha(rectF, 255, 31);
            super.N0(canvas);
            canvas.save();
            canvas.drawRect(rectF, this.Qd);
            canvas.restore();
            canvas.restore();
        } else {
            super.N0(canvas);
        }
        canvas.saveLayerAlpha(v0aVar.S, (int) (v0aVar.w * 178.0f), 31);
        Paint.Style style = Paint.Style.STROKE;
        Paint paint3 = this.Ud;
        paint3.setStyle(style);
        paint3.setStrokeWidth(gl.M(3.33f));
        paint3.setColor(-1);
        paint3.setStrokeCap(Paint.Cap.ROUND);
        RectF rectF2 = gl.P;
        rectF2.set(v0aVar.S);
        rectF2.inset(gl.M(7.0f), gl.M(7.0f));
        canvas.drawArc(rectF2, -90.0f, (1.0f - v0aVar.b0) * (-360.0f), false, paint3);
        if (this.Vd == null) {
            jvb jvbVar = new jvb(120);
            this.Vd = jvbVar;
            jvbVar.b = true;
        }
        paint3.setStrokeWidth(gl.M(2.8f));
        this.Vd.a((1.0f - v0aVar.b0) * (-360.0f), 1.0f, canvas, paint3, rectF2);
        canvas.restore();
    }

    @Override
    public final void O0(Canvas canvas) {
        float f = this.Zd.w;
        Typeface typeface = gl.a;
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
        v0a v0aVar = this.Zd;
        boolean z = v0aVar.T;
        RectF rectF = v0aVar.S;
        if (z) {
            boolean z2 = this.Md;
            RectF rectF2 = this.Od;
            RectF rectF3 = this.Nd;
            if (!z2) {
                rectF3.set(getPhotoImage().L0, getPhotoImage().M0, getPhotoImage().w(), getPhotoImage().x());
                float min = Math.min(getMeasuredWidth(), getMeasuredHeight()) * 0.92f;
                rectF2.set((getMeasuredWidth() - min) / 2.0f, (getMeasuredHeight() - min) / 2.0f, (getMeasuredWidth() + min) / 2.0f, (getMeasuredHeight() + min) / 2.0f);
                this.Md = true;
                this.Pd = new RadialGradient(0.0f, 0.0f, 48.0f, new int[]{-1, -1, 0}, new float[]{0.0f, 0.8f, 1.0f}, Shader.TileMode.CLAMP);
                Paint paint = new Paint(1);
                this.Qd = paint;
                paint.setShader(this.Pd);
                this.Qd.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
                this.Rd = new Matrix();
            }
            gl.W1(v0aVar.s, rectF3, rectF2, rectF);
            x3(rectF.left, rectF.top, rectF.width(), rectF.height());
            getPhotoImage().q0((int) rectF.width());
            if (v0aVar.s > 0.0f && v0aVar.R) {
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), 255, 31);
            } else {
                canvas2 = canvas;
            }
            this.td = 1.0f - v0aVar.s;
        } else {
            canvas2 = canvas;
        }
        d1(canvas2);
        if (v0aVar.T && v0aVar.s > 0.0f && v0aVar.R) {
            canvas2.restore();
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(this.Xd, this.Yd);
    }

    @Override
    public final void q1(Canvas canvas, float f, Integer num) {
        canvas.save();
        f79 f79Var = this.O;
        v0a v0aVar = this.Zd;
        canvas.translate(gl.V1(v0aVar.s, 0, -f79Var.b), gl.V1(v0aVar.s, v0aVar.P.getBackgroundDrawableBottom() - getBackgroundDrawableBottom(), f79Var.n));
        super.q1(canvas, (1.0f - v0aVar.s) * f, num);
        canvas.restore();
    }

    @Override
    public final void setVisibility(int i) {
        super.setVisibility(i);
        TextureView textureView = this.Zd.Q;
        if (textureView != null && i == 8) {
            textureView.setVisibility(i);
        }
    }

    @Override
    public final void setPressed(boolean z) {
    }
}
