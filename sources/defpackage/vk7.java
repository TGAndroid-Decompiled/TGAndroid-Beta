package defpackage;

import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
public final class vk7 {
    public final Paint a;
    public final wk7 b;
    public final wk7 c;
    public final wk7 d;
    public final uk7 e;
    public final uk7 f;
    public final float[] g;
    public byte h;
    public float i;

    public vk7() {
        Paint paint = new Paint();
        this.a = paint;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        this.b = new wk7(tileMode);
        this.c = new wk7(tileMode);
        this.d = new wk7(Shader.TileMode.REPEAT);
        this.e = new uk7(2131624359);
        this.f = new uk7(2131624358);
        this.g = new float[4];
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
    }

    public final Paint a(Bitmap bitmap, Bitmap bitmap2, Bitmap bitmap3, int i, int i2) {
        wk7 wk7Var = this.b;
        boolean b = wk7Var.b(bitmap);
        wk7 wk7Var2 = this.d;
        boolean b2 = b | wk7Var2.b(bitmap2);
        Paint paint = this.a;
        if (i2 >= 0) {
            wk7 wk7Var3 = this.c;
            if ((b2 | wk7Var3.b(bitmap3)) || this.h != 1) {
                this.h = (byte) 1;
                uk7 uk7Var = this.e;
                uk7Var.a.setInputBuffer("shaderPattern", wk7Var2.d);
                uk7Var.a.setInputBuffer("shaderGradient", wk7Var.d);
                uk7Var.a.setInputBuffer("shaderGradientSoftLight", wk7Var3.d);
                uk7Var.a.setFloatUniform("transformGradient", uk7Var.b);
                uk7Var.a.setFloatUniform("transformPattern", uk7Var.c);
                paint.setShader(uk7Var.a);
                return paint;
            }
        } else {
            float a = aze.a((i * (-i2)) / 25500.0f, 0.0f, 1.0f);
            if (b2 || this.i != a || this.h != 2) {
                this.h = (byte) 2;
                this.i = a;
                uk7 uk7Var2 = this.f;
                uk7Var2.a.setInputBuffer("shaderPattern", wk7Var2.d);
                uk7Var2.a.setInputBuffer("shaderGradient", wk7Var.d);
                uk7Var2.a.setFloatUniform("intensity", a);
                uk7Var2.a.setFloatUniform("transformGradient", uk7Var2.b);
                uk7Var2.a.setFloatUniform("transformPattern", uk7Var2.c);
                paint.setShader(uk7Var2.a);
                return paint;
            }
        }
        return paint;
    }
}
