package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
public final class sb2 implements qm4, wq5 {
    public final hc2 a;

    public sb2(hc2 hc2Var) {
        this.a = hc2Var;
    }

    @Override
    public final void g(Canvas canvas, Bitmap bitmap, BitmapShader bitmapShader, int i, float f, int i2, int i3) {
        this.a.g3(canvas, bitmap, bitmapShader, i, f, i2, i3);
    }

    @Override
    public final boolean run() {
        fac facVar;
        yg5 yg5Var;
        hc2 hc2Var = this.a;
        z77 z77Var = hc2Var.W5;
        if (z77Var != null && (facVar = z77Var.k) != null) {
            if (z77Var.D != 29 || ((yg5Var = hc2Var.d6) != null && yg5Var.i)) {
                if ((facVar.noforwards && !z77.q3(facVar)) || hc2Var.W5.g5() || hc2Var.W5.J2()) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }
}
