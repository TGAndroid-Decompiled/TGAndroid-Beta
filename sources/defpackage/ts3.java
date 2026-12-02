package defpackage;

import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.RenderNode;
public final class ts3 {
    public final ss3 b;
    public final ss3 c;
    public long e;
    public final RenderNode a = wl1.k();
    public final Rect d = new Rect();

    public ts3(us3 us3Var) {
        boolean z = us3Var.a;
        boolean z2 = us3Var.c;
        if (z) {
            if (z2) {
                ss3 ss3Var = new ss3(us3Var, "glass", 0, true);
                this.c = ss3Var;
                ss3Var.e = (byte) 4;
                ss3Var.f = (byte) 4;
                ss3Var.d(ol.O(6.0f), uy.o());
            } else {
                ss3 ss3Var2 = new ss3(us3Var, "glass", 1, true);
                this.c = ss3Var2;
                ss3Var2.e = (byte) 4;
                ss3Var2.f = (byte) 4;
                ss3Var2.c(ol.O(6.0f));
                ss3Var2.e(uy.o());
            }
            ss3 ss3Var3 = new ss3(us3Var, "blur", 0, false);
            this.b = ss3Var3;
            ss3Var3.e = (byte) 8;
            ss3Var3.f = (byte) 8;
            ss3Var3.c(ol.O(38.34f));
        } else if (z2) {
            ss3 ss3Var4 = new ss3(us3Var, "blur", 0, false);
            this.b = ss3Var4;
            byte b = us3Var.b ? (byte) 16 : (byte) 8;
            ss3Var4.e = b;
            ss3Var4.f = b;
            ss3Var4.d(ol.O(40.0f), uy.o());
            this.c = null;
        } else {
            ss3 ss3Var5 = new ss3(us3Var, "blur", 1, false);
            this.b = ss3Var5;
            ss3Var5.e = (byte) 8;
            ss3Var5.f = (byte) 8;
            ss3Var5.c(ol.O(40.0f));
            ss3Var5.e(uy.o());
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
