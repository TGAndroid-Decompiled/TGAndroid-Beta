package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
import org.telegram.tgnet.TLRPC;
public final class dm1 implements ohc {
    public final byte a;
    public final ov1 b;

    public dm1(ov1 ov1Var, byte b) {
        this.a = b;
        this.b = ov1Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        p31 Y;
        byte b = this.a;
        ov1 ov1Var = this.b;
        switch (b) {
            case 0:
                Bitmap bitmap = (Bitmap) obj;
                c25 c25Var = ov1Var.R8;
                c25Var.a((Bitmap) obj2);
                fl0.d(c25Var, ov1Var.fragmentView);
                ov1Var.S8.d();
                return;
            case 1:
                ov1Var.T8 = (Bitmap) obj;
                Paint paint = new Paint(1);
                ov1Var.V8 = paint;
                Bitmap bitmap2 = ov1Var.T8;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap2, tileMode, tileMode);
                ov1Var.U8 = bitmapShader;
                paint.setShader(bitmapShader);
                ov1Var.W8 = new Matrix();
                c25 c25Var2 = ov1Var.R8;
                c25Var2.a((Bitmap) obj2);
                fl0.d(c25Var2, ov1Var.fragmentView);
                ov1Var.S8.d();
                return;
            case 2:
                Boolean bool = (Boolean) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                boolean z = false;
                ov1Var.Uc = false;
                if (!ov1Var.isFinished && p31.a(ov1Var)) {
                    z = true;
                }
                if (z) {
                    Y = p31.b0(ov1Var);
                } else {
                    Y = p31.Y();
                }
                if (bool.booleanValue()) {
                    Y.I(2131623990, ue6.M0(2131747840, null), ue6.M0(2131747841, null)).j();
                } else {
                    Y.Z(tL_error).j();
                }
                if (z) {
                    ov1Var.yd(true);
                    return;
                }
                return;
            case 3:
                ov1Var.z8((Integer) obj, (Boolean) obj2);
                return;
            default:
                ov1Var.A8((Long) obj, (Boolean) obj2);
                return;
        }
    }
}
