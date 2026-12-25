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
public final class pfa extends dg2 {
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
    public jcc Ue;
    public final io Ve;
    public final int We;
    public final int Xe;
    public final qfa Ye;

    public pfa(qfa qfaVar, Context context, int i, z6c z6cVar, int i2, int i3) {
        super(context, i, false, null, z6cVar);
        this.Ye = qfaVar;
        this.We = i2;
        this.Xe = i3;
        this.Ke = false;
        this.Le = new RectF();
        this.Me = new RectF();
        this.Ne = new RectF();
        this.Re = new Path();
        this.Te = new Paint(1);
        this.Ve = new io(0.0f, this, 0L, 120L, new LinearInterpolator());
    }

    @Override
    public final void B1(float f, Canvas canvas, boolean z) {
        canvas.save();
        qfa qfaVar = this.Ye;
        if (qfaVar.W) {
            int i = this.V9;
            qh7 qh7Var = qfaVar.Q;
            int i2 = 0;
            if (qh7Var != null && qh7Var.a4()) {
                qh7 qh7Var2 = qfaVar.Q;
                if (qh7Var2 != null && qh7Var2.D == 19) {
                    i2 = 4;
                }
                i2 += 20;
            }
            canvas.translate(((this.Me.right - (cn.M(8 + i2) + i)) - this.X9) * qfaVar.s, 0.0f);
        }
        super.B1(f, canvas, z);
        canvas.restore();
    }

    @Override
    public final void O0(Canvas canvas) {
        Paint paint = this.Pe;
        qfa qfaVar = this.Ye;
        if (paint != null) {
            float f = qfaVar.s;
            RectF rectF = qfaVar.V;
            if (f > 0.0f) {
                if (qfaVar.U) {
                    if (this.rd) {
                        Bitmap bitmap = qfaVar.T.getBitmap();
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
                    getPhotoImage().setAlpha(Math.max(1.0f - this.Ve.e(qfaVar.U), 1.0f - qfaVar.s));
                    getPhotoImage().g(canvas);
                } else {
                    getPhotoImage().g(canvas);
                }
            }
            this.Qe.reset();
            float width2 = (rectF.width() / 76.8f) * qfaVar.w;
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
        canvas.saveLayerAlpha(qfaVar.V, (int) (qfaVar.w * 178.0f), 31);
        Paint.Style style = Paint.Style.STROKE;
        Paint paint3 = this.Te;
        paint3.setStyle(style);
        paint3.setStrokeWidth(cn.M(3.33f));
        paint3.setColor(-1);
        paint3.setStrokeCap(Paint.Cap.ROUND);
        RectF rectF2 = cn.P;
        rectF2.set(qfaVar.V);
        rectF2.inset(cn.M(7.0f), cn.M(7.0f));
        canvas.drawArc(rectF2, -90.0f, (1.0f - qfaVar.f0) * (-360.0f), false, paint3);
        if (this.Ue == null) {
            jcc jccVar = new jcc(120);
            this.Ue = jccVar;
            jccVar.b = true;
        }
        paint3.setStrokeWidth(cn.M(2.8f));
        this.Ue.a((1.0f - qfaVar.f0) * (-360.0f), 1.0f, canvas, paint3, rectF2);
        canvas.restore();
    }

    @Override
    public final void P0(Canvas canvas) {
        float f = this.Ye.w;
        Typeface typeface = cn.a;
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
        qfa qfaVar = this.Ye;
        boolean z = qfaVar.W;
        RectF rectF = qfaVar.V;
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
            cn.Z1(qfaVar.s, rectF3, rectF2, rectF);
            RectF rectF4 = this.Ne;
            if (!rectF4.equals(rectF)) {
                rectF4.set(rectF);
                qfaVar.c.invalidate();
            }
            J3(rectF.left, rectF.top, rectF.width(), rectF.height());
            getPhotoImage().p0((int) rectF.width());
            if (qfaVar.s > 0.0f && qfaVar.U) {
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), 255, 31);
            } else {
                canvas2 = canvas;
            }
            this.he = 1.0f - qfaVar.s;
        } else {
            canvas2 = canvas;
        }
        e1(canvas2);
        if (qfaVar.W && qfaVar.s > 0.0f && qfaVar.U) {
            canvas2.restore();
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(this.We, this.Xe);
    }

    @Override
    public final void r1(Canvas canvas, float f, Integer num) {
        canvas.save();
        ql9 ql9Var = this.R;
        qfa qfaVar = this.Ye;
        canvas.translate(cn.Y1(qfaVar.s, 0, -ql9Var.b), cn.Y1(qfaVar.s, qfaVar.S.getBackgroundDrawableBottom() - getBackgroundDrawableBottom(), ql9Var.n));
        super.r1(canvas, (1.0f - qfaVar.s) * f, num);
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
