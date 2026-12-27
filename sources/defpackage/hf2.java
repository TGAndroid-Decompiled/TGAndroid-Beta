package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import org.telegram.tgnet.TLRPC;
public final class hf2 implements zs4, rz5 {
    public final wf2 a;

    public hf2(wf2 wf2Var) {
        this.a = wf2Var;
    }

    @Override
    public final void f(Canvas canvas, Bitmap bitmap, BitmapShader bitmapShader, int i, float f, int i2, int i3) {
        this.a.e3(canvas, bitmap, bitmapShader, i, f, i2, i3);
    }

    @Override
    public final boolean run() {
        TLRPC.Message message;
        jp5 jp5Var;
        wf2 wf2Var = this.a;
        vh7 vh7Var = wf2Var.W5;
        if (vh7Var != null && (message = vh7Var.k) != null) {
            if (vh7Var.D != 29 || ((jp5Var = wf2Var.d6) != null && jp5Var.i)) {
                if ((message.noforwards && !vh7.o3(message)) || wf2Var.W5.e5() || wf2Var.W5.H2()) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }
}
