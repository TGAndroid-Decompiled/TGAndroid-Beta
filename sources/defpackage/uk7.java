package defpackage;

import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
public final class uk7 {
    public final Paint a;
    public final vk7 b;
    public final vk7 c;
    public final vk7 d;
    public final tk7 e;
    public final tk7 f;
    public final float[] g;
    public byte h;
    public float i;

    public uk7() {
        Paint paint = new Paint();
        this.a = paint;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        this.b = new vk7(tileMode);
        this.c = new vk7(tileMode);
        this.d = new vk7(Shader.TileMode.REPEAT);
        this.e = new tk7(2131624359);
        this.f = new tk7(2131624358);
        this.g = new float[4];
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
    }

    public final Paint a(Bitmap bitmap, Bitmap bitmap2, Bitmap bitmap3, int i, int i2) {
        vk7 vk7Var = this.b;
        boolean b = vk7Var.b(bitmap);
        vk7 vk7Var2 = this.d;
        boolean b2 = b | vk7Var2.b(bitmap2);
        Paint paint = this.a;
        if (i2 >= 0) {
            vk7 vk7Var3 = this.c;
            if ((b2 | vk7Var3.b(bitmap3)) || this.h != 1) {
                this.h = (byte) 1;
                tk7 tk7Var = this.e;
                tk7Var.a.setInputBuffer("shaderPattern", vk7Var2.d);
                tk7Var.a.setInputBuffer("shaderGradient", vk7Var.d);
                tk7Var.a.setInputBuffer("shaderGradientSoftLight", vk7Var3.d);
                tk7Var.a.setFloatUniform("transformGradient", tk7Var.b);
                tk7Var.a.setFloatUniform("transformPattern", tk7Var.c);
                paint.setShader(tk7Var.a);
                return paint;
            }
        } else {
            float a = xye.a((i * (-i2)) / 25500.0f, 0.0f, 1.0f);
            if (b2 || this.i != a || this.h != 2) {
                this.h = (byte) 2;
                this.i = a;
                tk7 tk7Var2 = this.f;
                tk7Var2.a.setInputBuffer("shaderPattern", vk7Var2.d);
                tk7Var2.a.setInputBuffer("shaderGradient", vk7Var.d);
                tk7Var2.a.setFloatUniform("intensity", a);
                tk7Var2.a.setFloatUniform("transformGradient", tk7Var2.b);
                tk7Var2.a.setFloatUniform("transformPattern", tk7Var2.c);
                paint.setShader(tk7Var2.a);
                return paint;
            }
        }
        return paint;
    }
}
