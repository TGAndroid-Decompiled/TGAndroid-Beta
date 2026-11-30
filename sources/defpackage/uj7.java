package defpackage;

import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
public final class uj7 {
    public final Paint a;
    public final vj7 b;
    public final vj7 c;
    public final vj7 d;
    public final tj7 e;
    public final tj7 f;
    public final float[] g;
    public byte h;
    public float i;

    public uj7() {
        Paint paint = new Paint();
        this.a = paint;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        this.b = new vj7(tileMode);
        this.c = new vj7(tileMode);
        this.d = new vj7(Shader.TileMode.REPEAT);
        this.e = new tj7(2131624359);
        this.f = new tj7(2131624358);
        this.g = new float[4];
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
    }

    public final Paint a(Bitmap bitmap, Bitmap bitmap2, Bitmap bitmap3, int i, int i2) {
        vj7 vj7Var = this.b;
        boolean b = vj7Var.b(bitmap);
        vj7 vj7Var2 = this.d;
        boolean b2 = b | vj7Var2.b(bitmap2);
        Paint paint = this.a;
        if (i2 >= 0) {
            vj7 vj7Var3 = this.c;
            if ((b2 | vj7Var3.b(bitmap3)) || this.h != 1) {
                this.h = (byte) 1;
                tj7 tj7Var = this.e;
                tj7Var.a.setInputBuffer("shaderPattern", vj7Var2.d);
                tj7Var.a.setInputBuffer("shaderGradient", vj7Var.d);
                tj7Var.a.setInputBuffer("shaderGradientSoftLight", vj7Var3.d);
                tj7Var.a.setFloatUniform("transformGradient", tj7Var.b);
                tj7Var.a.setFloatUniform("transformPattern", tj7Var.c);
                paint.setShader(tj7Var.a);
                return paint;
            }
        } else {
            float a = xxe.a((i * (-i2)) / 25500.0f, 0.0f, 1.0f);
            if (b2 || this.i != a || this.h != 2) {
                this.h = (byte) 2;
                this.i = a;
                tj7 tj7Var2 = this.f;
                tj7Var2.a.setInputBuffer("shaderPattern", vj7Var2.d);
                tj7Var2.a.setInputBuffer("shaderGradient", vj7Var.d);
                tj7Var2.a.setFloatUniform("intensity", a);
                tj7Var2.a.setFloatUniform("transformGradient", tj7Var2.b);
                tj7Var2.a.setFloatUniform("transformPattern", tj7Var2.c);
                paint.setShader(tj7Var2.a);
                return paint;
            }
        }
        return paint;
    }
}
