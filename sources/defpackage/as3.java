package defpackage;

import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.RenderNode;
public final class as3 {
    public final zr3 b;
    public final zr3 c;
    public long e;
    public final RenderNode a = jl1.k();
    public final Rect d = new Rect();

    public as3(bs3 bs3Var) {
        boolean z = bs3Var.a;
        boolean z2 = bs3Var.c;
        if (z) {
            if (z2) {
                zr3 zr3Var = new zr3(bs3Var, "glass", 0, true);
                this.c = zr3Var;
                zr3Var.e = (byte) 4;
                zr3Var.f = (byte) 4;
                zr3Var.d(gl.O(6.0f), hy.o());
            } else {
                zr3 zr3Var2 = new zr3(bs3Var, "glass", 1, true);
                this.c = zr3Var2;
                zr3Var2.e = (byte) 4;
                zr3Var2.f = (byte) 4;
                zr3Var2.c(gl.O(6.0f));
                zr3Var2.e(hy.o());
            }
            zr3 zr3Var3 = new zr3(bs3Var, "blur", 0, false);
            this.b = zr3Var3;
            zr3Var3.e = (byte) 8;
            zr3Var3.f = (byte) 8;
            zr3Var3.c(gl.O(38.34f));
        } else if (z2) {
            zr3 zr3Var4 = new zr3(bs3Var, "blur", 0, false);
            this.b = zr3Var4;
            byte b = bs3Var.b ? (byte) 16 : (byte) 8;
            zr3Var4.e = b;
            zr3Var4.f = b;
            zr3Var4.d(gl.O(40.0f), hy.o());
            this.c = null;
        } else {
            zr3 zr3Var5 = new zr3(bs3Var, "blur", 1, false);
            this.b = zr3Var5;
            zr3Var5.e = (byte) 8;
            zr3Var5.f = (byte) 8;
            zr3Var5.c(gl.O(40.0f));
            zr3Var5.e(hy.o());
            this.c = null;
        }
    }

    public final void a(RectF rectF) {
        float f = rectF.left;
        int round = Math.round(f - (f % 16.0f));
        Rect rect = this.d;
        rect.left = round;
        float f2 = rectF.top;
        rect.top = Math.round(f2 - (f2 % 16.0f));
        float f3 = rectF.right;
        rect.right = Math.round((16.0f - (f3 % 16.0f)) + f3);
        float f4 = rectF.bottom;
        rect.bottom = Math.round((16.0f - (f4 % 16.0f)) + f4);
    }
}
