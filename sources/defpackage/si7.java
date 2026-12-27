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
public final class si7 extends Drawable {
    public final byte a;
    public boolean b;
    public Object c;
    public Object d;
    public Object e;

    public si7(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.c = new Paint(1);
                Paint paint = new Paint(1);
                this.d = paint;
                this.e = new Matrix();
                paint.setStyle(Paint.Style.STROKE);
                paint.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, an.M(28.0f), new int[]{1308622847, 0, 452984831}, new float[]{0.0f, 0.5f, 1.0f}, Shader.TileMode.CLAMP));
                return;
            default:
                return;
        }
    }

    public final void b(int i, int i2) {
        ((Paint) this.c).setShader(new LinearGradient(0.0f, 0.0f, 0.0f, an.M(28.0f), new int[]{i, i2}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
    }

    @Override
    public final void draw(Canvas canvas) {
        qj9 qj9Var;
        switch (this.a) {
            case 0:
                qj9 qj9Var2 = (qj9) this.d;
                qj9 qj9Var3 = (qj9) this.c;
                Rect rect = an.Q;
                rect.set(getBounds().centerX() - an.M(12.0f), getBounds().centerY() - an.M(12.0f), an.M(12.0f) + getBounds().centerX(), an.M(12.0f) + getBounds().centerY());
                if (((qj9) this.e).w()) {
                    qj9 qj9Var4 = (qj9) this.e;
                    boolean z = this.b;
                    if (z) {
                        qj9Var = qj9Var3;
                    } else {
                        qj9Var = qj9Var2;
                    }
                    if (qj9Var4 != qj9Var) {
                        if (z) {
                            qj9Var2 = qj9Var3;
                        }
                        this.e = qj9Var2;
                        qj9Var2.I(qj9Var2.e[0] - 1);
                    }
                }
                ((qj9) this.e).setBounds(rect);
                ((qj9) this.e).draw(canvas);
                return;
            default:
                Paint paint = (Paint) this.d;
                float M = an.M(10.0f);
                RectF rectF = an.P;
                rectF.set(getBounds());
                Matrix matrix = (Matrix) this.e;
                matrix.reset();
                matrix.postTranslate(rectF.left, rectF.top);
                canvas.drawRoundRect(rectF, M, M, (Paint) this.c);
                if (this.b) {
                    float M2 = an.M(1.0f);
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
                return an.M(24.0f);
            default:
                return super.getIntrinsicHeight();
        }
    }

    @Override
    public final int getIntrinsicWidth() {
        switch (this.a) {
            case 0:
                return an.M(24.0f);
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
                ((qj9) this.c).setAlpha(i);
                ((qj9) this.d).setAlpha(i);
                return;
            default:
                return;
        }
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
        switch (this.a) {
            case 0:
                ((qj9) this.c).setColorFilter(colorFilter);
                ((qj9) this.d).setColorFilter(colorFilter);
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
