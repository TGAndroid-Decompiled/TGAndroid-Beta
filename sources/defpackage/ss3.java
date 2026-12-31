package defpackage;

import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.RenderNode;
public final class ss3 {
    public final rs3 b;
    public final rs3 c;
    public long e;
    public final RenderNode a = yu1.k();
    public final Rect d = new Rect();

    public ss3(ts3 ts3Var) {
        boolean z = ts3Var.a;
        boolean z2 = ts3Var.c;
        if (z) {
            if (z2) {
                rs3 rs3Var = new rs3(ts3Var, "glass", 0, true);
                this.c = rs3Var;
                rs3Var.e = (byte) 4;
                rs3Var.f = (byte) 4;
                rs3Var.d(pm.O(6.0f), rz.o());
            } else {
                rs3 rs3Var2 = new rs3(ts3Var, "glass", 1, true);
                this.c = rs3Var2;
                rs3Var2.e = (byte) 4;
                rs3Var2.f = (byte) 4;
                rs3Var2.c(pm.O(6.0f));
                rs3Var2.e(rz.o());
            }
            rs3 rs3Var3 = new rs3(ts3Var, "blur", 0, false);
            this.b = rs3Var3;
            rs3Var3.e = (byte) 8;
            rs3Var3.f = (byte) 8;
            rs3Var3.c(pm.O(38.34f));
        } else if (z2) {
            rs3 rs3Var4 = new rs3(ts3Var, "blur", 0, false);
            this.b = rs3Var4;
            byte b = ts3Var.b ? (byte) 16 : (byte) 8;
            rs3Var4.e = b;
            rs3Var4.f = b;
            rs3Var4.d(pm.O(40.0f), rz.o());
            this.c = null;
        } else {
            rs3 rs3Var5 = new rs3(ts3Var, "blur", 1, false);
            this.b = rs3Var5;
            rs3Var5.e = (byte) 8;
            rs3Var5.f = (byte) 8;
            rs3Var5.c(pm.O(40.0f));
            rs3Var5.e(rz.o());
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
