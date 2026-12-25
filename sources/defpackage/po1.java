package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
import org.telegram.tgnet.TLRPC;
public final class po1 implements vwc {
    public final byte a;
    public final wx1 b;

    public po1(wx1 wx1Var, byte b) {
        this.a = b;
        this.b = wx1Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        b61 Y;
        byte b = this.a;
        wx1 wx1Var = this.b;
        switch (b) {
            case 0:
                Bitmap bitmap = (Bitmap) obj;
                eb5 eb5Var = wx1Var.X8;
                eb5Var.b((Bitmap) obj2);
                un0.d(eb5Var, wx1Var.fragmentView);
                wx1Var.Y8.d();
                return;
            case 1:
                wx1Var.Z8 = (Bitmap) obj;
                Paint paint = new Paint(1);
                wx1Var.b9 = paint;
                Bitmap bitmap2 = wx1Var.Z8;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap2, tileMode, tileMode);
                wx1Var.a9 = bitmapShader;
                paint.setShader(bitmapShader);
                wx1Var.c9 = new Matrix();
                eb5 eb5Var2 = wx1Var.X8;
                eb5Var2.b((Bitmap) obj2);
                un0.d(eb5Var2, wx1Var.fragmentView);
                wx1Var.Y8.d();
                return;
            case 2:
                Boolean bool = (Boolean) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                boolean z = false;
                wx1Var.kd = false;
                if (!wx1Var.isFinished && b61.a(wx1Var)) {
                    z = true;
                }
                if (z) {
                    Y = b61.b0(wx1Var);
                } else {
                    Y = b61.Y();
                }
                if (bool.booleanValue()) {
                    Y.I(2131623990, uo6.M0(2131747688, null), uo6.M0(2131747689, null)).j();
                } else {
                    Y.Z(tL_error).j();
                }
                if (z) {
                    wx1Var.Od(true);
                    return;
                }
                return;
            case 3:
                wx1Var.H8((Integer) obj, (Boolean) obj2);
                return;
            default:
                wx1Var.I8((Long) obj, (Boolean) obj2);
                return;
        }
    }
}
