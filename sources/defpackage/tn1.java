package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
import org.telegram.tgnet.TLRPC;
public final class tn1 implements rvc {
    public final byte a;
    public final zw1 b;

    public tn1(zw1 zw1Var, byte b) {
        this.a = b;
        this.b = zw1Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        d51 Y;
        byte b = this.a;
        zw1 zw1Var = this.b;
        switch (b) {
            case 0:
                Bitmap bitmap = (Bitmap) obj;
                x95 x95Var = zw1Var.V8;
                x95Var.c((Bitmap) obj2);
                um0.d(x95Var, zw1Var.fragmentView);
                zw1Var.W8.d();
                return;
            case 1:
                zw1Var.X8 = (Bitmap) obj;
                Paint paint = new Paint(1);
                zw1Var.Z8 = paint;
                Bitmap bitmap2 = zw1Var.X8;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap2, tileMode, tileMode);
                zw1Var.Y8 = bitmapShader;
                paint.setShader(bitmapShader);
                zw1Var.a9 = new Matrix();
                x95 x95Var2 = zw1Var.V8;
                x95Var2.c((Bitmap) obj2);
                um0.d(x95Var2, zw1Var.fragmentView);
                zw1Var.W8.d();
                return;
            case 2:
                Boolean bool = (Boolean) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                boolean z = false;
                zw1Var.gd = false;
                if (!zw1Var.isFinished && d51.a(zw1Var)) {
                    z = true;
                }
                if (z) {
                    Y = d51.b0(zw1Var);
                } else {
                    Y = d51.Y();
                }
                if (bool.booleanValue()) {
                    Y.I(2131623990, on6.M0(2131747729, null), on6.M0(2131747730, null)).j();
                } else {
                    Y.Z(tL_error).j();
                }
                if (z) {
                    zw1Var.Hd(true);
                    return;
                }
                return;
            case 3:
                zw1Var.D8((Integer) obj, (Boolean) obj2);
                return;
            default:
                zw1Var.E8((Long) obj, (Boolean) obj2);
                return;
        }
    }
}
