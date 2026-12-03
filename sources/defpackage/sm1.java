package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
import org.telegram.tgnet.TLRPC;
public final class sm1 implements jic {
    public final byte a;
    public final cw1 b;

    public sm1(cw1 cw1Var, byte b) {
        this.a = b;
        this.b = cw1Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        c41 Y;
        byte b = this.a;
        cw1 cw1Var = this.b;
        switch (b) {
            case 0:
                Bitmap bitmap = (Bitmap) obj;
                y25 y25Var = cw1Var.R8;
                y25Var.a((Bitmap) obj2);
                sl0.d(y25Var, cw1Var.fragmentView);
                cw1Var.S8.d();
                return;
            case 1:
                cw1Var.T8 = (Bitmap) obj;
                Paint paint = new Paint(1);
                cw1Var.V8 = paint;
                Bitmap bitmap2 = cw1Var.T8;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap2, tileMode, tileMode);
                cw1Var.U8 = bitmapShader;
                paint.setShader(bitmapShader);
                cw1Var.W8 = new Matrix();
                y25 y25Var2 = cw1Var.R8;
                y25Var2.a((Bitmap) obj2);
                sl0.d(y25Var2, cw1Var.fragmentView);
                cw1Var.S8.d();
                return;
            case 2:
                Boolean bool = (Boolean) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                boolean z = false;
                cw1Var.Uc = false;
                if (!cw1Var.isFinished && c41.a(cw1Var)) {
                    z = true;
                }
                if (z) {
                    Y = c41.b0(cw1Var);
                } else {
                    Y = c41.Y();
                }
                if (bool.booleanValue()) {
                    Y.I(2131623990, qf6.M0(2131747837, null), qf6.M0(2131747838, null)).j();
                } else {
                    Y.Z(tL_error).j();
                }
                if (z) {
                    cw1Var.zd(true);
                    return;
                }
                return;
            case 3:
                cw1Var.z8((Integer) obj, (Boolean) obj2);
                return;
            default:
                cw1Var.A8((Long) obj, (Boolean) obj2);
                return;
        }
    }
}
