package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
import org.telegram.tgnet.TLRPC;
public final class an1 implements w7f {
    public final byte a;
    public final yv1 b;

    public an1(yv1 yv1Var, byte b) {
        this.a = b;
        this.b = yv1Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        u41 Y;
        byte b = this.a;
        yv1 yv1Var = this.b;
        switch (b) {
            case 0:
                Bitmap bitmap = (Bitmap) obj;
                y65 y65Var = yv1Var.Y8;
                y65Var.b((Bitmap) obj2);
                vm0.d(y65Var, yv1Var.fragmentView);
                yv1Var.Z8.d();
                return;
            case 1:
                yv1Var.a9 = (Bitmap) obj;
                Paint paint = new Paint(1);
                yv1Var.c9 = paint;
                Bitmap bitmap2 = yv1Var.a9;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap2, tileMode, tileMode);
                yv1Var.b9 = bitmapShader;
                paint.setShader(bitmapShader);
                yv1Var.d9 = new Matrix();
                y65 y65Var2 = yv1Var.Y8;
                y65Var2.b((Bitmap) obj2);
                vm0.d(y65Var2, yv1Var.fragmentView);
                yv1Var.Z8.d();
                return;
            case 2:
                Boolean bool = (Boolean) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                boolean z = false;
                yv1Var.ld = false;
                if (!yv1Var.isFinished && u41.a(yv1Var)) {
                    z = true;
                }
                if (z) {
                    Y = u41.b0(yv1Var);
                } else {
                    Y = u41.Y();
                }
                if (bool.booleanValue()) {
                    Y.I(2131623990, ki6.M0(2131747688, null), ki6.M0(2131747689, null)).j();
                } else {
                    Y.Z(tL_error).j();
                }
                if (z) {
                    yv1Var.Sd(true);
                    return;
                }
                return;
            case 3:
                yv1Var.K8((Integer) obj, (Boolean) obj2);
                return;
            default:
                yv1Var.L8((Long) obj, (Boolean) obj2);
                return;
        }
    }
}
