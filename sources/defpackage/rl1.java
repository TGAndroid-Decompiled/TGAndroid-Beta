package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
import org.telegram.tgnet.TLRPC;
public final class rl1 implements zec {
    public final byte a;
    public final cv1 b;

    public rl1(cv1 cv1Var, byte b) {
        this.a = b;
        this.b = cv1Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        e31 Y;
        byte b = this.a;
        cv1 cv1Var = this.b;
        switch (b) {
            case 0:
                Bitmap bitmap = (Bitmap) obj;
                k05 k05Var = cv1Var.Q8;
                k05Var.a((Bitmap) obj2);
                uk0.c(k05Var, cv1Var.fragmentView);
                cv1Var.R8.d();
                return;
            case 1:
                cv1Var.S8 = (Bitmap) obj;
                Paint paint = new Paint(1);
                cv1Var.U8 = paint;
                Bitmap bitmap2 = cv1Var.S8;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap2, tileMode, tileMode);
                cv1Var.T8 = bitmapShader;
                paint.setShader(bitmapShader);
                cv1Var.V8 = new Matrix();
                k05 k05Var2 = cv1Var.Q8;
                k05Var2.a((Bitmap) obj2);
                uk0.c(k05Var2, cv1Var.fragmentView);
                cv1Var.R8.d();
                return;
            case 2:
                Boolean bool = (Boolean) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                boolean z = false;
                cv1Var.Rc = false;
                if (!cv1Var.isFinished && e31.a(cv1Var)) {
                    z = true;
                }
                if (z) {
                    Y = e31.b0(cv1Var);
                } else {
                    Y = e31.Y();
                }
                if (bool.booleanValue()) {
                    Y.I(2131623990, sc6.M0(2131747842, null), sc6.M0(2131747843, null)).j();
                } else {
                    Y.Z(tL_error).j();
                }
                if (z) {
                    cv1Var.yd(true);
                    return;
                }
                return;
            case 3:
                cv1Var.z8((Integer) obj, (Boolean) obj2);
                return;
            default:
                cv1Var.A8((Long) obj, (Boolean) obj2);
                return;
        }
    }
}
