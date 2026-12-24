package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
import org.telegram.tgnet.TLRPC;
public final class um1 implements vpc {
    public final byte a;
    public final zv1 b;

    public um1(zv1 zv1Var, byte b) {
        this.a = b;
        this.b = zv1Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        j41 Y;
        byte b = this.a;
        zv1 zv1Var = this.b;
        switch (b) {
            case 0:
                Bitmap bitmap = (Bitmap) obj;
                t55 t55Var = zv1Var.T8;
                t55Var.b((Bitmap) obj2);
                dm0.d(t55Var, zv1Var.fragmentView);
                zv1Var.U8.d();
                return;
            case 1:
                zv1Var.V8 = (Bitmap) obj;
                Paint paint = new Paint(1);
                zv1Var.X8 = paint;
                Bitmap bitmap2 = zv1Var.V8;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap2, tileMode, tileMode);
                zv1Var.W8 = bitmapShader;
                paint.setShader(bitmapShader);
                zv1Var.Y8 = new Matrix();
                t55 t55Var2 = zv1Var.T8;
                t55Var2.b((Bitmap) obj2);
                dm0.d(t55Var2, zv1Var.fragmentView);
                zv1Var.U8.d();
                return;
            case 2:
                Boolean bool = (Boolean) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                boolean z = false;
                zv1Var.fd = false;
                if (!zv1Var.isFinished && j41.a(zv1Var)) {
                    z = true;
                }
                if (z) {
                    Y = j41.b0(zv1Var);
                } else {
                    Y = j41.Y();
                }
                if (bool.booleanValue()) {
                    Y.I(2131623990, wi6.M0(2131747716, null), wi6.M0(2131747717, null)).j();
                } else {
                    Y.Z(tL_error).j();
                }
                if (z) {
                    zv1Var.Ed(true);
                    return;
                }
                return;
            case 3:
                zv1Var.y8((Integer) obj, (Boolean) obj2);
                return;
            default:
                zv1Var.z8((Long) obj, (Boolean) obj2);
                return;
        }
    }
}
