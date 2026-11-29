package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
import org.telegram.tgnet.TLRPC;
public final class pm1 implements kfc {
    public final byte a;
    public final zv1 b;

    public pm1(zv1 zv1Var, byte b) {
        this.a = b;
        this.b = zv1Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        d41 Y;
        byte b = this.a;
        zv1 zv1Var = this.b;
        switch (b) {
            case 0:
                Bitmap bitmap = (Bitmap) obj;
                g15 g15Var = zv1Var.Q8;
                g15Var.a((Bitmap) obj2);
                ul0.c(g15Var, zv1Var.fragmentView);
                zv1Var.R8.d();
                return;
            case 1:
                zv1Var.S8 = (Bitmap) obj;
                Paint paint = new Paint(1);
                zv1Var.U8 = paint;
                Bitmap bitmap2 = zv1Var.S8;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap2, tileMode, tileMode);
                zv1Var.T8 = bitmapShader;
                paint.setShader(bitmapShader);
                zv1Var.V8 = new Matrix();
                g15 g15Var2 = zv1Var.Q8;
                g15Var2.a((Bitmap) obj2);
                ul0.c(g15Var2, zv1Var.fragmentView);
                zv1Var.R8.d();
                return;
            case 2:
                Boolean bool = (Boolean) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                boolean z = false;
                zv1Var.Tc = false;
                if (!zv1Var.isFinished && d41.a(zv1Var)) {
                    z = true;
                }
                if (z) {
                    Y = d41.b0(zv1Var);
                } else {
                    Y = d41.Y();
                }
                if (bool.booleanValue()) {
                    Y.I(2131623990, nd6.M0(2131747818, null), nd6.M0(2131747819, null)).j();
                } else {
                    Y.Z(tL_error).j();
                }
                if (z) {
                    zv1Var.Ad(true);
                    return;
                }
                return;
            case 3:
                zv1Var.A8((Integer) obj, (Boolean) obj2);
                return;
            default:
                zv1Var.B8((Long) obj, (Boolean) obj2);
                return;
        }
    }
}
