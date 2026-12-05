package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
public final class ba7 extends Drawable {
    public final byte a;
    public boolean b;
    public Object c;
    public Object d;
    public Object e;

    public ba7(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.c = new Paint(1);
                Paint paint = new Paint(1);
                this.d = paint;
                this.e = new Matrix();
                paint.setStyle(Paint.Style.STROKE);
                paint.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, pl.M(28.0f), new int[]{1308622847, 0, 452984831}, new float[]{0.0f, 0.5f, 1.0f}, Shader.TileMode.CLAMP));
                return;
            default:
                return;
        }
    }

    public final void b(int i, int i2) {
        ((Paint) this.c).setShader(new LinearGradient(0.0f, 0.0f, 0.0f, pl.M(28.0f), new int[]{i, i2}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
    }

    @Override
    public final void draw(Canvas canvas) {
        u89 u89Var;
        switch (this.a) {
            case 0:
                u89 u89Var2 = (u89) this.d;
                u89 u89Var3 = (u89) this.c;
                Rect rect = pl.Q;
                rect.set(getBounds().centerX() - pl.M(12.0f), getBounds().centerY() - pl.M(12.0f), pl.M(12.0f) + getBounds().centerX(), pl.M(12.0f) + getBounds().centerY());
                if (((u89) this.e).w()) {
                    u89 u89Var4 = (u89) this.e;
                    boolean z = this.b;
                    if (z) {
                        u89Var = u89Var3;
                    } else {
                        u89Var = u89Var2;
                    }
                    if (u89Var4 != u89Var) {
                        if (z) {
                            u89Var2 = u89Var3;
                        }
                        this.e = u89Var2;
                        u89Var2.I(u89Var2.e[0] - 1);
                    }
                }
                ((u89) this.e).setBounds(rect);
                ((u89) this.e).draw(canvas);
                return;
            default:
                Paint paint = (Paint) this.d;
                float M = pl.M(10.0f);
                RectF rectF = pl.P;
                rectF.set(getBounds());
                Matrix matrix = (Matrix) this.e;
                matrix.reset();
                matrix.postTranslate(rectF.left, rectF.top);
                canvas.drawRoundRect(rectF, M, M, (Paint) this.c);
                if (this.b) {
                    float M2 = pl.M(1.0f);
                    paint.setStrokeWidth(M2);
                    matrix.reset();
                    matrix.postTranslate(rectF.left, rectF.top);
                    float f = M2 / 2.0f;
                    rectF.inset(f, f);
                    canvas.drawRoundRect(rectF, M, M, paint);
                    return;
                }
                return;
        }
    }

    @Override
    public final int getIntrinsicHeight() {
        switch (this.a) {
            case 0:
                return pl.M(24.0f);
            default:
                return super.getIntrinsicHeight();
        }
    }

    @Override
    public final int getIntrinsicWidth() {
        switch (this.a) {
            case 0:
                return pl.M(24.0f);
            default:
                return super.getIntrinsicWidth();
        }
    }

    @Override
    public final int getOpacity() {
        byte b = this.a;
        return -2;
    }

    @Override
    public final void setAlpha(int i) {
        switch (this.a) {
            case 0:
                ((u89) this.c).setAlpha(i);
                ((u89) this.d).setAlpha(i);
                return;
            default:
                return;
        }
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
        switch (this.a) {
            case 0:
                ((u89) this.c).setColorFilter(colorFilter);
                ((u89) this.d).setColorFilter(colorFilter);
                return;
            default:
                return;
        }
    }

    private final void a(int i) {
    }

    private final void c(ColorFilter colorFilter) {
    }
}
