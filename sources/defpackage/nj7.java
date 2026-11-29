package defpackage;

import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
public final class nj7 {
    public final Paint a;
    public final oj7 b;
    public final oj7 c;
    public final oj7 d;
    public final mj7 e;
    public final mj7 f;
    public final float[] g;
    public byte h;
    public float i;

    public nj7() {
        Paint paint = new Paint();
        this.a = paint;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        this.b = new oj7(tileMode);
        this.c = new oj7(tileMode);
        this.d = new oj7(Shader.TileMode.REPEAT);
        this.e = new mj7(2131624357);
        this.f = new mj7(2131624356);
        this.g = new float[4];
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
    }

    public final Paint a(Bitmap bitmap, Bitmap bitmap2, Bitmap bitmap3, int i, int i2) {
        oj7 oj7Var = this.b;
        boolean b = oj7Var.b(bitmap);
        oj7 oj7Var2 = this.d;
        boolean b2 = b | oj7Var2.b(bitmap2);
        Paint paint = this.a;
        if (i2 >= 0) {
            oj7 oj7Var3 = this.c;
            if ((b2 | oj7Var3.b(bitmap3)) || this.h != 1) {
                this.h = (byte) 1;
                mj7 mj7Var = this.e;
                mj7Var.a.setInputBuffer("shaderPattern", oj7Var2.d);
                mj7Var.a.setInputBuffer("shaderGradient", oj7Var.d);
                mj7Var.a.setInputBuffer("shaderGradientSoftLight", oj7Var3.d);
                mj7Var.a.setFloatUniform("transformGradient", mj7Var.b);
                mj7Var.a.setFloatUniform("transformPattern", mj7Var.c);
                paint.setShader(mj7Var.a);
                return paint;
            }
        } else {
            float a = owe.a((i * (-i2)) / 25500.0f, 0.0f, 1.0f);
            if (b2 || this.i != a || this.h != 2) {
                this.h = (byte) 2;
                this.i = a;
                mj7 mj7Var2 = this.f;
                mj7Var2.a.setInputBuffer("shaderPattern", oj7Var2.d);
                mj7Var2.a.setInputBuffer("shaderGradient", oj7Var.d);
                mj7Var2.a.setFloatUniform("intensity", a);
                mj7Var2.a.setFloatUniform("transformGradient", mj7Var2.b);
                mj7Var2.a.setFloatUniform("transformPattern", mj7Var2.c);
                paint.setShader(mj7Var2.a);
                return paint;
            }
        }
        return paint;
    }
}
