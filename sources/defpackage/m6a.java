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
public final class m6a extends od2 {
    public boolean Ke;
    public final RectF Le;
    public final RectF Me;
    public final RectF Ne;
    public RadialGradient Oe;
    public Paint Pe;
    public Matrix Qe;
    private Path Re;
    public Paint Se;
    public final Paint Te;
    public zne Ue;
    public final sn Ve;
    public final int We;
    public final int Xe;
    public final n6a Ye;

    public m6a(n6a n6aVar, Context context, int i, wie wieVar, int i2, int i3) {
        super(context, i, false, null, wieVar);
        this.Ye = n6aVar;
        this.We = i2;
        this.Xe = i3;
        this.Ke = false;
        this.Le = new RectF();
        this.Me = new RectF();
        this.Ne = new RectF();
        this.Re = new Path();
        this.Te = new Paint(1);
        this.Ve = new sn(0.0f, this, 0L, 120L, new LinearInterpolator());
    }

    @Override
    public final void C1(float f, Canvas canvas, boolean z) {
        canvas.save();
        n6a n6aVar = this.Ye;
        if (n6aVar.W) {
            int i = this.V9;
            xa7 xa7Var = n6aVar.Q;
            int i2 = 0;
            if (xa7Var != null && xa7Var.b4()) {
                xa7 xa7Var2 = n6aVar.Q;
                if (xa7Var2 != null && xa7Var2.D == 19) {
                    i2 = 4;
                }
                i2 += 20;
            }
            canvas.translate(((this.Me.right - (nm.M(8 + i2) + i)) - this.X9) * n6aVar.s, 0.0f);
        }
        super.C1(f, canvas, z);
        canvas.restore();
    }

    @Override
    public final void O0(Canvas canvas) {
        Paint paint = this.Pe;
        n6a n6aVar = this.Ye;
        if (paint != null) {
            float f = n6aVar.s;
            RectF rectF = n6aVar.V;
            if (f > 0.0f) {
                if (n6aVar.U) {
                    if (this.rd) {
                        Bitmap bitmap = n6aVar.T.getBitmap();
                        if (bitmap != null) {
                            canvas.save();
                            this.Re.rewind();
                            this.Re.addCircle(rectF.centerX(), rectF.centerY(), rectF.width() / 2.0f, Path.Direction.CW);
                            canvas.clipPath(this.Re);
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
                        if (this.Se == null) {
                            Paint paint2 = new Paint(1);
                            this.Se = paint2;
                            paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        }
                        canvas.drawCircle(centerX, centerY, width, this.Se);
                    }
                    getPhotoImage().setAlpha(Math.max(1.0f - this.Ve.e(n6aVar.U), 1.0f - n6aVar.s));
                    getPhotoImage().g(canvas);
                } else {
                    getPhotoImage().g(canvas);
                }
            }
            this.Qe.reset();
            float width2 = (rectF.width() / 76.8f) * n6aVar.w;
            this.Qe.postScale(width2, width2);
            this.Qe.postTranslate(rectF.centerX(), rectF.centerY());
            this.Oe.setLocalMatrix(this.Qe);
            canvas.saveLayerAlpha(rectF, 255, 31);
            super.O0(canvas);
            canvas.save();
            canvas.drawRect(rectF, this.Pe);
            canvas.restore();
            canvas.restore();
        } else {
            super.O0(canvas);
        }
        canvas.saveLayerAlpha(n6aVar.V, (int) (n6aVar.w * 178.0f), 31);
        Paint.Style style = Paint.Style.STROKE;
        Paint paint3 = this.Te;
        paint3.setStyle(style);
        paint3.setStrokeWidth(nm.M(3.33f));
        paint3.setColor(-1);
        paint3.setStrokeCap(Paint.Cap.ROUND);
        RectF rectF2 = nm.P;
        rectF2.set(n6aVar.V);
        rectF2.inset(nm.M(7.0f), nm.M(7.0f));
        canvas.drawArc(rectF2, -90.0f, (1.0f - n6aVar.f0) * (-360.0f), false, paint3);
        if (this.Ue == null) {
            zne zneVar = new zne(120);
            this.Ue = zneVar;
            zneVar.b = true;
        }
        paint3.setStrokeWidth(nm.M(2.8f));
        this.Ue.a((1.0f - n6aVar.f0) * (-360.0f), 1.0f, canvas, paint3, rectF2);
        canvas.restore();
    }

    @Override
    public final void P0(Canvas canvas) {
        float f = this.Ye.w;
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
        n6a n6aVar = this.Ye;
        boolean z = n6aVar.W;
        RectF rectF = n6aVar.V;
        if (z) {
            boolean z2 = this.Ke;
            RectF rectF2 = this.Me;
            RectF rectF3 = this.Le;
            if (!z2) {
                rectF3.set(getPhotoImage().O0, getPhotoImage().P0, getPhotoImage().v(), getPhotoImage().w());
                float min = Math.min(getMeasuredWidth(), getMeasuredHeight()) * 0.92f;
                rectF2.set((getMeasuredWidth() - min) / 2.0f, (getMeasuredHeight() - min) / 2.0f, (getMeasuredWidth() + min) / 2.0f, (getMeasuredHeight() + min) / 2.0f);
                this.Ke = true;
                this.Oe = new RadialGradient(0.0f, 0.0f, 48.0f, new int[]{-1, -1, 0}, new float[]{0.0f, 0.8f, 1.0f}, Shader.TileMode.CLAMP);
                Paint paint = new Paint(1);
                this.Pe = paint;
                paint.setShader(this.Oe);
                this.Pe.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
                this.Qe = new Matrix();
            }
            nm.Z1(n6aVar.s, rectF3, rectF2, rectF);
            RectF rectF4 = this.Ne;
            if (!rectF4.equals(rectF)) {
                rectF4.set(rectF);
                n6aVar.c.invalidate();
            }
            K3(rectF.left, rectF.top, rectF.width(), rectF.height());
            getPhotoImage().o0((int) rectF.width());
            if (n6aVar.s > 0.0f && n6aVar.U) {
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), 255, 31);
            } else {
                canvas2 = canvas;
            }
            this.he = 1.0f - n6aVar.s;
        } else {
            canvas2 = canvas;
        }
        f1(canvas2);
        if (n6aVar.W && n6aVar.s > 0.0f && n6aVar.U) {
            canvas2.restore();
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(this.We, this.Xe);
    }

    @Override
    public final void s1(Canvas canvas, float f, Integer num) {
        canvas.save();
        jd9 jd9Var = this.R;
        n6a n6aVar = this.Ye;
        canvas.translate(nm.Y1(n6aVar.s, 0, -jd9Var.b), nm.Y1(n6aVar.s, n6aVar.S.getBackgroundDrawableBottom() - getBackgroundDrawableBottom(), jd9Var.n));
        super.s1(canvas, (1.0f - n6aVar.s) * f, num);
        canvas.restore();
    }

    @Override
    public final void setVisibility(int i) {
        super.setVisibility(i);
        TextureView textureView = this.Ye.T;
        if (textureView != null && i == 8) {
            textureView.setVisibility(i);
        }
    }

    @Override
    public final void setPressed(boolean z) {
    }
}
