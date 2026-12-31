package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.ComposeShader;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.os.Build;
import java.util.HashSet;
public final class ln0 extends Drawable implements tue {
    public final Paint H;
    public int I;
    public boolean J;
    public int K;
    public final Paint a;
    public final cn0 b;
    public final Matrix c;
    public LinearGradient d;
    public final Matrix e;
    public LinearGradient f;
    public BitmapShader h;
    public ComposeShader n;
    public final Matrix r;
    public final Paint s;
    public Bitmap w;
    public int x;
    public boolean y;

    public ln0(cn0 cn0Var) {
        Paint paint = new Paint(1);
        this.a = paint;
        this.c = new Matrix();
        this.e = new Matrix();
        this.r = new Matrix();
        Paint paint2 = new Paint(1);
        this.s = paint2;
        yo yoVar = new yo(this, (byte) 1);
        this.H = new Paint(1);
        this.K = 255;
        this.b = cn0Var;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        paint2.setFilterBitmap(true);
        b(pm.M(40.0f), false);
        cn0Var.setCallback(yoVar);
    }

    public static LinearGradient a(int i, boolean z) {
        int alpha = Color.alpha(i);
        if (z) {
            return new LinearGradient(0.0f, 0.0f, 0.0f, 1.0f, new int[]{en2.p(i, 0), en2.p(i, (alpha * 96) / 285), en2.p(i, (alpha * 176) / 285), en2.p(i, (alpha * 232) / 285)}, (float[]) null, Shader.TileMode.CLAMP);
        }
        return new LinearGradient(0.0f, 0.0f, 0.0f, 1.0f, new int[]{en2.p(i, 0), en2.p(i, (alpha * 96) / 255), en2.p(i, (alpha * 176) / 255), en2.p(i, (alpha * 232) / 255), en2.p(i, (alpha * 255) / 255)}, (float[]) null, Shader.TileMode.CLAMP);
    }

    public final void b(int i, boolean z) {
        if (this.x == i && this.y == z) {
            return;
        }
        this.x = i;
        this.y = z;
        LinearGradient a = a(-16777216, z);
        this.d = a;
        this.a.setShader(a);
        this.H.setShader(null);
        Matrix matrix = this.c;
        matrix.reset();
        matrix.setScale(1.0f, i);
        if (i < 0) {
            matrix.postTranslate(0.0f, -i);
        }
        this.d.setLocalMatrix(matrix);
    }

    @Override
    public final void draw(Canvas canvas) {
        int i;
        boolean z;
        Rect bounds = getBounds();
        if (!bounds.isEmpty() && this.K != 0) {
            cn0 cn0Var = this.b;
            b45 w = cn0.w(cn0Var.r);
            int i2 = 0;
            if (!this.J) {
                boolean z2 = w instanceof g45;
                Matrix matrix = this.c;
                Matrix matrix2 = this.e;
                if (z2) {
                    int i3 = ((g45) w).b;
                    int i4 = this.I;
                    Paint paint = this.H;
                    if (i4 != i3 || this.f == null) {
                        LinearGradient a = a(i3, this.y);
                        this.f = a;
                        this.I = i3;
                        paint.setShader(a);
                    }
                    if (this.x < 0) {
                        i2 = bounds.height() + this.x;
                    }
                    matrix2.set(matrix);
                    matrix2.postTranslate(bounds.left, bounds.top + i2);
                    this.f.setLocalMatrix(matrix2);
                    paint.setAlpha(this.K);
                    canvas.drawRect(bounds, paint);
                    return;
                } else if ((w instanceof f45) && (i = Build.VERSION.SDK_INT) >= 28) {
                    f45 f45Var = (f45) w;
                    Bitmap bitmap = f45Var.f;
                    if (bitmap != null) {
                        boolean z3 = true;
                        if (this.I == -16777216 && this.f != null) {
                            z = false;
                        } else {
                            this.f = a(-16777216, this.y);
                            this.I = -16777216;
                            z = true;
                        }
                        if (this.h != null && this.w == bitmap) {
                            z3 = z;
                        } else {
                            this.w = bitmap;
                            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                            BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
                            this.h = bitmapShader;
                            if (i >= 33) {
                                bitmapShader.setFilterMode(2);
                            }
                        }
                        Paint paint2 = this.s;
                        if (z3 || this.n == null) {
                            ComposeShader composeShader = new ComposeShader(this.h, this.f, PorterDuff.Mode.DST_IN);
                            this.n = composeShader;
                            paint2.setShader(composeShader);
                        }
                        if (this.x < 0) {
                            i2 = bounds.height() + this.x;
                        }
                        matrix2.set(matrix);
                        matrix2.postTranslate(bounds.left, bounds.top + i2);
                        this.f.setLocalMatrix(matrix2);
                        Matrix a2 = f45Var.a();
                        Matrix matrix3 = this.r;
                        matrix3.set(a2);
                        matrix3.postTranslate(-cn0Var.d, -cn0Var.e);
                        this.h.setLocalMatrix(matrix3);
                        paint2.setAlpha(this.K);
                        canvas.drawRect(bounds, paint2);
                        return;
                    }
                    return;
                }
            }
            int saveLayerAlpha = canvas.saveLayerAlpha(bounds.left, bounds.top, bounds.right, bounds.bottom, this.K);
            if (this.x < 0) {
                i2 = bounds.height() + this.x;
            }
            cn0Var.draw(canvas);
            canvas.translate(bounds.left, bounds.top + i2);
            canvas.drawRect(0.0f, -i2, bounds.width(), bounds.height() - i2, this.a);
            canvas.restoreToCount(saveLayerAlpha);
        }
    }

    @Override
    public final int getAlpha() {
        return this.K;
    }

    @Override
    public final int getOpacity() {
        return 0;
    }

    @Override
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.b.setBounds(rect);
    }

    @Override
    public final void setAlpha(int i) {
        this.K = i;
    }

    @Override
    public final void updateColors() {
        try {
            this.b.updateColors();
            invalidateSelf();
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
