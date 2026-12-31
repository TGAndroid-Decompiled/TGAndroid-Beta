package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
public final class im1 implements rjf {
    public final byte a;
    public final wu1 b;

    public im1(wu1 wu1Var, byte b) {
        this.a = b;
        this.b = wu1Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        j41 Y;
        byte b = this.a;
        wu1 wu1Var = this.b;
        switch (b) {
            case 0:
                Bitmap bitmap = (Bitmap) obj;
                f45 f45Var = wu1Var.Y8;
                f45Var.b((Bitmap) obj2);
                pm0.d(f45Var, wu1Var.fragmentView);
                wu1Var.Z8.d();
                return;
            case 1:
                wu1Var.a9 = (Bitmap) obj;
                Paint paint = new Paint(1);
                wu1Var.c9 = paint;
                Bitmap bitmap2 = wu1Var.a9;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap2, tileMode, tileMode);
                wu1Var.b9 = bitmapShader;
                paint.setShader(bitmapShader);
                wu1Var.d9 = new Matrix();
                f45 f45Var2 = wu1Var.Y8;
                f45Var2.b((Bitmap) obj2);
                pm0.d(f45Var2, wu1Var.fragmentView);
                wu1Var.Z8.d();
                return;
            case 2:
                Boolean bool = (Boolean) obj;
                jxb jxbVar = (jxb) obj2;
                boolean z = false;
                wu1Var.ld = false;
                if (!wu1Var.isFinished && j41.a(wu1Var)) {
                    z = true;
                }
                if (z) {
                    Y = j41.b0(wu1Var);
                } else {
                    Y = j41.Y();
                }
                if (bool.booleanValue()) {
                    Y.I(2131623990, rf6.M0(2131747655, null), rf6.M0(2131747656, null)).j();
                } else {
                    Y.Z(jxbVar).j();
                }
                if (z) {
                    wu1Var.Ud(true);
                    return;
                }
                return;
            case 3:
                wu1Var.K8((Integer) obj, (Boolean) obj2);
                return;
            default:
                wu1Var.L8((Long) obj, (Boolean) obj2);
                return;
        }
    }
}
