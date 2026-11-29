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
public final class o77 extends Drawable {
    public final byte a;
    public boolean b;
    public Object c;
    public Object d;
    public Object e;

    public o77(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.c = new Paint(1);
                Paint paint = new Paint(1);
                this.d = paint;
                this.e = new Matrix();
                paint.setStyle(Paint.Style.STROKE);
                paint.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, hm.L(28.0f), new int[]{1308622847, 0, 452984831}, new float[]{0.0f, 0.5f, 1.0f}, Shader.TileMode.CLAMP));
                return;
            default:
                return;
        }
    }

    public final void b(int i, int i2) {
        ((Paint) this.c).setShader(new LinearGradient(0.0f, 0.0f, 0.0f, hm.L(28.0f), new int[]{i, i2}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
    }

    @Override
    public final void draw(Canvas canvas) {
        q49 q49Var;
        switch (this.a) {
            case 0:
                q49 q49Var2 = (q49) this.d;
                q49 q49Var3 = (q49) this.c;
                Rect rect = hm.Q;
                rect.set(getBounds().centerX() - hm.L(12.0f), getBounds().centerY() - hm.L(12.0f), hm.L(12.0f) + getBounds().centerX(), hm.L(12.0f) + getBounds().centerY());
                if (((q49) this.e).v()) {
                    q49 q49Var4 = (q49) this.e;
                    boolean z = this.b;
                    if (z) {
                        q49Var = q49Var3;
                    } else {
                        q49Var = q49Var2;
                    }
                    if (q49Var4 != q49Var) {
                        if (z) {
                            q49Var2 = q49Var3;
                        }
                        this.e = q49Var2;
                        q49Var2.H(q49Var2.e[0] - 1);
                    }
                }
                ((q49) this.e).setBounds(rect);
                ((q49) this.e).draw(canvas);
                return;
            default:
                Paint paint = (Paint) this.d;
                float L = hm.L(10.0f);
                RectF rectF = hm.P;
                rectF.set(getBounds());
                Matrix matrix = (Matrix) this.e;
                matrix.reset();
                matrix.postTranslate(rectF.left, rectF.top);
                canvas.drawRoundRect(rectF, L, L, (Paint) this.c);
                if (this.b) {
                    float L2 = hm.L(1.0f);
                    paint.setStrokeWidth(L2);
                    matrix.reset();
                    matrix.postTranslate(rectF.left, rectF.top);
                    float f = L2 / 2.0f;
                    rectF.inset(f, f);
                    canvas.drawRoundRect(rectF, L, L, paint);
                    return;
                }
                return;
        }
    }

    @Override
    public final int getIntrinsicHeight() {
        switch (this.a) {
            case 0:
                return hm.L(24.0f);
            default:
                return super.getIntrinsicHeight();
        }
    }

    @Override
    public final int getIntrinsicWidth() {
        switch (this.a) {
            case 0:
                return hm.L(24.0f);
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
                ((q49) this.c).setAlpha(i);
                ((q49) this.d).setAlpha(i);
                return;
            default:
                return;
        }
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
        switch (this.a) {
            case 0:
                ((q49) this.c).setColorFilter(colorFilter);
                ((q49) this.d).setColorFilter(colorFilter);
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
