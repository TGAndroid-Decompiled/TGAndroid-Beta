package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
import org.telegram.tgnet.TLRPC;
public final class ro1 implements dyc {
    public final byte a;
    public final yx1 b;

    public ro1(yx1 yx1Var, byte b) {
        this.a = b;
        this.b = yx1Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        d61 Y;
        byte b = this.a;
        yx1 yx1Var = this.b;
        switch (b) {
            case 0:
                Bitmap bitmap = (Bitmap) obj;
                gb5 gb5Var = yx1Var.X8;
                gb5Var.b((Bitmap) obj2);
                vn0.d(gb5Var, yx1Var.fragmentView);
                yx1Var.Y8.d();
                return;
            case 1:
                yx1Var.Z8 = (Bitmap) obj;
                Paint paint = new Paint(1);
                yx1Var.b9 = paint;
                Bitmap bitmap2 = yx1Var.Z8;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap2, tileMode, tileMode);
                yx1Var.a9 = bitmapShader;
                paint.setShader(bitmapShader);
                yx1Var.c9 = new Matrix();
                gb5 gb5Var2 = yx1Var.X8;
                gb5Var2.b((Bitmap) obj2);
                vn0.d(gb5Var2, yx1Var.fragmentView);
                yx1Var.Y8.d();
                return;
            case 2:
                Boolean bool = (Boolean) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                boolean z = false;
                yx1Var.kd = false;
                if (!yx1Var.isFinished && d61.a(yx1Var)) {
                    z = true;
                }
                if (z) {
                    Y = d61.b0(yx1Var);
                } else {
                    Y = d61.Y();
                }
                if (bool.booleanValue()) {
                    Y.I(2131623990, xo6.M0(2131747685, null), xo6.M0(2131747686, null)).j();
                } else {
                    Y.Z(tL_error).j();
                }
                if (z) {
                    yx1Var.Nd(true);
                    return;
                }
                return;
            case 3:
                yx1Var.G8((Integer) obj, (Boolean) obj2);
                return;
            default:
                yx1Var.H8((Long) obj, (Boolean) obj2);
                return;
        }
    }
}
