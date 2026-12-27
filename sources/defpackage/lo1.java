package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
import org.telegram.tgnet.TLRPC;
public final class lo1 implements jhe {
    public final byte a;
    public final rx1 b;

    public lo1(rx1 rx1Var, byte b) {
        this.a = b;
        this.b = rx1Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        x51 Y;
        byte b = this.a;
        rx1 rx1Var = this.b;
        switch (b) {
            case 0:
                Bitmap bitmap = (Bitmap) obj;
                ab5 ab5Var = rx1Var.Y8;
                ab5Var.b((Bitmap) obj2);
                rn0.d(ab5Var, rx1Var.fragmentView);
                rx1Var.Z8.d();
                return;
            case 1:
                rx1Var.a9 = (Bitmap) obj;
                Paint paint = new Paint(1);
                rx1Var.c9 = paint;
                Bitmap bitmap2 = rx1Var.a9;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap2, tileMode, tileMode);
                rx1Var.b9 = bitmapShader;
                paint.setShader(bitmapShader);
                rx1Var.d9 = new Matrix();
                ab5 ab5Var2 = rx1Var.Y8;
                ab5Var2.b((Bitmap) obj2);
                rn0.d(ab5Var2, rx1Var.fragmentView);
                rx1Var.Z8.d();
                return;
            case 2:
                Boolean bool = (Boolean) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                boolean z = false;
                rx1Var.ld = false;
                if (!rx1Var.isFinished && x51.a(rx1Var)) {
                    z = true;
                }
                if (z) {
                    Y = x51.b0(rx1Var);
                } else {
                    Y = x51.Y();
                }
                if (bool.booleanValue()) {
                    Y.I(2131623990, qo6.M0(2131747688, null), qo6.M0(2131747689, null)).j();
                } else {
                    Y.Z(tL_error).j();
                }
                if (z) {
                    rx1Var.Sd(true);
                    return;
                }
                return;
            case 3:
                rx1Var.K8((Integer) obj, (Boolean) obj2);
                return;
            default:
                rx1Var.L8((Long) obj, (Boolean) obj2);
                return;
        }
    }
}
