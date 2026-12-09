package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
import org.telegram.tgnet.TLRPC;
public final class cn1 implements zkc {
    public final byte a;
    public final kw1 b;

    public cn1(kw1 kw1Var, byte b) {
        this.a = b;
        this.b = kw1Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        m41 Y;
        byte b = this.a;
        kw1 kw1Var = this.b;
        switch (b) {
            case 0:
                Bitmap bitmap = (Bitmap) obj;
                r45 r45Var = kw1Var.R8;
                r45Var.b((Bitmap) obj2);
                dm0.d(r45Var, kw1Var.fragmentView);
                kw1Var.S8.d();
                return;
            case 1:
                kw1Var.T8 = (Bitmap) obj;
                Paint paint = new Paint(1);
                kw1Var.V8 = paint;
                Bitmap bitmap2 = kw1Var.T8;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap2, tileMode, tileMode);
                kw1Var.U8 = bitmapShader;
                paint.setShader(bitmapShader);
                kw1Var.W8 = new Matrix();
                r45 r45Var2 = kw1Var.R8;
                r45Var2.b((Bitmap) obj2);
                dm0.d(r45Var2, kw1Var.fragmentView);
                kw1Var.S8.d();
                return;
            case 2:
                Boolean bool = (Boolean) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                boolean z = false;
                kw1Var.Zc = false;
                if (!kw1Var.isFinished && m41.a(kw1Var)) {
                    z = true;
                }
                if (z) {
                    Y = m41.b0(kw1Var);
                } else {
                    Y = m41.Y();
                }
                if (bool.booleanValue()) {
                    Y.I(2131623990, kh6.M0(2131747789, null), kh6.M0(2131747790, null)).j();
                } else {
                    Y.Z(tL_error).j();
                }
                if (z) {
                    kw1Var.Bd(true);
                    return;
                }
                return;
            case 3:
                kw1Var.z8((Integer) obj, (Boolean) obj2);
                return;
            default:
                kw1Var.A8((Long) obj, (Boolean) obj2);
                return;
        }
    }
}
