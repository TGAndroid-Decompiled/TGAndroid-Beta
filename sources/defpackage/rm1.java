package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
import org.telegram.tgnet.TLRPC;
public final class rm1 implements yjc {
    public final byte a;
    public final bw1 b;

    public rm1(bw1 bw1Var, byte b) {
        this.a = b;
        this.b = bw1Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        c41 Y;
        byte b = this.a;
        bw1 bw1Var = this.b;
        switch (b) {
            case 0:
                Bitmap bitmap = (Bitmap) obj;
                g35 g35Var = bw1Var.R8;
                g35Var.a((Bitmap) obj2);
                sl0.d(g35Var, bw1Var.fragmentView);
                bw1Var.S8.d();
                return;
            case 1:
                bw1Var.T8 = (Bitmap) obj;
                Paint paint = new Paint(1);
                bw1Var.V8 = paint;
                Bitmap bitmap2 = bw1Var.T8;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap2, tileMode, tileMode);
                bw1Var.U8 = bitmapShader;
                paint.setShader(bitmapShader);
                bw1Var.W8 = new Matrix();
                g35 g35Var2 = bw1Var.R8;
                g35Var2.a((Bitmap) obj2);
                sl0.d(g35Var2, bw1Var.fragmentView);
                bw1Var.S8.d();
                return;
            case 2:
                Boolean bool = (Boolean) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                boolean z = false;
                bw1Var.Zc = false;
                if (!bw1Var.isFinished && c41.a(bw1Var)) {
                    z = true;
                }
                if (z) {
                    Y = c41.b0(bw1Var);
                } else {
                    Y = c41.Y();
                }
                if (bool.booleanValue()) {
                    Y.I(2131623990, ag6.M0(2131747797, null), ag6.M0(2131747798, null)).j();
                } else {
                    Y.Z(tL_error).j();
                }
                if (z) {
                    bw1Var.Ad(true);
                    return;
                }
                return;
            case 3:
                bw1Var.z8((Integer) obj, (Boolean) obj2);
                return;
            default:
                bw1Var.A8((Long) obj, (Boolean) obj2);
                return;
        }
    }
}
