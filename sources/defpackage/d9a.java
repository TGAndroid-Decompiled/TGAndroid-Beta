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
public final class d9a extends yd2 {
    public final RectF Ae;
    public final RectF Be;
    public final RectF Ce;
    public RadialGradient De;
    public Paint Ee;
    public Matrix Fe;
    private Path Ge;
    public Paint He;
    public final Paint Ie;
    public v5c Je;
    public final gn Ke;
    public final int Le;
    public final int Me;
    public final e9a Ne;
    public boolean ze;

    public d9a(e9a e9aVar, Context context, int i, k0c k0cVar, int i2, int i3) {
        super(context, i, false, null, k0cVar);
        this.Ne = e9aVar;
        this.Le = i2;
        this.Me = i3;
        this.ze = false;
        this.Ae = new RectF();
        this.Be = new RectF();
        this.Ce = new RectF();
        this.Ge = new Path();
        this.Ie = new Paint(1);
        this.Ke = new gn(0.0f, this, 0L, 120L, new LinearInterpolator());
    }

    @Override
    public final void N0(Canvas canvas) {
        Paint paint = this.Ee;
        e9a e9aVar = this.Ne;
        if (paint != null) {
            float f = e9aVar.s;
            RectF rectF = e9aVar.S;
            if (f > 0.0f) {
                if (e9aVar.R) {
                    if (this.id) {
                        Bitmap bitmap = e9aVar.Q.getBitmap();
                        if (bitmap != null) {
                            canvas.save();
                            this.Ge.rewind();
                            this.Ge.addCircle(rectF.centerX(), rectF.centerY(), rectF.width() / 2.0f, Path.Direction.CW);
                            canvas.clipPath(this.Ge);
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
                        if (this.He == null) {
                            Paint paint2 = new Paint(1);
                            this.He = paint2;
                            paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        }
                        canvas.drawCircle(centerX, centerY, width, this.He);
                    }
                    getPhotoImage().setAlpha(Math.max(1.0f - this.Ke.e(e9aVar.R), 1.0f - e9aVar.s));
                    getPhotoImage().g(canvas);
                } else {
                    getPhotoImage().g(canvas);
                }
            }
            this.Fe.reset();
            float width2 = (rectF.width() / 76.8f) * e9aVar.w;
            this.Fe.postScale(width2, width2);
            this.Fe.postTranslate(rectF.centerX(), rectF.centerY());
            this.De.setLocalMatrix(this.Fe);
            canvas.saveLayerAlpha(rectF, 255, 31);
            super.N0(canvas);
            canvas.save();
            canvas.drawRect(rectF, this.Ee);
            canvas.restore();
            canvas.restore();
        } else {
            super.N0(canvas);
        }
        canvas.saveLayerAlpha(e9aVar.S, (int) (e9aVar.w * 178.0f), 31);
        Paint.Style style = Paint.Style.STROKE;
        Paint paint3 = this.Ie;
        paint3.setStyle(style);
        paint3.setStrokeWidth(bm.M(3.33f));
        paint3.setColor(-1);
        paint3.setStrokeCap(Paint.Cap.ROUND);
        RectF rectF2 = bm.P;
        rectF2.set(e9aVar.S);
        rectF2.inset(bm.M(7.0f), bm.M(7.0f));
        canvas.drawArc(rectF2, -90.0f, (1.0f - e9aVar.b0) * (-360.0f), false, paint3);
        if (this.Je == null) {
            v5c v5cVar = new v5c(120);
            this.Je = v5cVar;
            v5cVar.b = true;
        }
        paint3.setStrokeWidth(bm.M(2.8f));
        this.Je.a((1.0f - e9aVar.b0) * (-360.0f), 1.0f, canvas, paint3, rectF2);
        canvas.restore();
    }

    @Override
    public final void O0(Canvas canvas) {
        float f = this.Ne.w;
        Typeface typeface = bm.a;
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
        e9a e9aVar = this.Ne;
        boolean z = e9aVar.T;
        RectF rectF = e9aVar.S;
        if (z) {
            boolean z2 = this.ze;
            RectF rectF2 = this.Be;
            RectF rectF3 = this.Ae;
            if (!z2) {
                rectF3.set(getPhotoImage().L0, getPhotoImage().M0, getPhotoImage().v(), getPhotoImage().w());
                float min = Math.min(getMeasuredWidth(), getMeasuredHeight()) * 0.92f;
                rectF2.set((getMeasuredWidth() - min) / 2.0f, (getMeasuredHeight() - min) / 2.0f, (getMeasuredWidth() + min) / 2.0f, (getMeasuredHeight() + min) / 2.0f);
                this.ze = true;
                this.De = new RadialGradient(0.0f, 0.0f, 48.0f, new int[]{-1, -1, 0}, new float[]{0.0f, 0.8f, 1.0f}, Shader.TileMode.CLAMP);
                Paint paint = new Paint(1);
                this.Ee = paint;
                paint.setShader(this.De);
                this.Ee.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
                this.Fe = new Matrix();
            }
            bm.Z1(e9aVar.s, rectF3, rectF2, rectF);
            RectF rectF4 = this.Ce;
            if (!rectF4.equals(rectF)) {
                rectF4.set(rectF);
                e9aVar.c.invalidate();
            }
            I3(rectF.left, rectF.top, rectF.width(), rectF.height());
            getPhotoImage().o0((int) rectF.width());
            if (e9aVar.s > 0.0f && e9aVar.R) {
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), 255, 31);
            } else {
                canvas2 = canvas;
            }
            this.Yd = 1.0f - e9aVar.s;
        } else {
            canvas2 = canvas;
        }
        d1(canvas2);
        if (e9aVar.T && e9aVar.s > 0.0f && e9aVar.R) {
            canvas2.restore();
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(this.Le, this.Me);
    }

    @Override
    public final void q1(Canvas canvas, float f, Integer num) {
        canvas.save();
        wf9 wf9Var = this.O;
        e9a e9aVar = this.Ne;
        canvas.translate(bm.Y1(e9aVar.s, 0, -wf9Var.b), bm.Y1(e9aVar.s, e9aVar.P.getBackgroundDrawableBottom() - getBackgroundDrawableBottom(), wf9Var.n));
        super.q1(canvas, (1.0f - e9aVar.s) * f, num);
        canvas.restore();
    }

    @Override
    public final void setVisibility(int i) {
        super.setVisibility(i);
        TextureView textureView = this.Ne.Q;
        if (textureView != null && i == 8) {
            textureView.setVisibility(i);
        }
    }

    @Override
    public final void z1(float f, Canvas canvas, boolean z) {
        canvas.save();
        e9a e9aVar = this.Ne;
        if (e9aVar.T) {
            int i = this.S9;
            fc7 fc7Var = e9aVar.N;
            int i2 = 0;
            if (fc7Var != null && fc7Var.Y3()) {
                fc7 fc7Var2 = e9aVar.N;
                if (fc7Var2 != null && fc7Var2.D == 19) {
                    i2 = 4;
                }
                i2 += 20;
            }
            canvas.translate(((this.Be.right - (bm.M(8 + i2) + i)) - this.U9) * e9aVar.s, 0.0f);
        }
        super.z1(f, canvas, z);
        canvas.restore();
    }

    @Override
    public final void setPressed(boolean z) {
    }
}
