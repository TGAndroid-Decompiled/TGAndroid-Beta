package defpackage;

import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.RenderNode;
public final class us3 {
    public final ts3 b;
    public final ts3 c;
    public long e;
    public final RenderNode a = xl1.k();
    public final Rect d = new Rect();

    public us3(vs3 vs3Var) {
        boolean z = vs3Var.a;
        boolean z2 = vs3Var.c;
        if (z) {
            if (z2) {
                ts3 ts3Var = new ts3(vs3Var, "glass", 0, true);
                this.c = ts3Var;
                ts3Var.e = (byte) 4;
                ts3Var.f = (byte) 4;
                ts3Var.d(pl.O(6.0f), vy.o());
            } else {
                ts3 ts3Var2 = new ts3(vs3Var, "glass", 1, true);
                this.c = ts3Var2;
                ts3Var2.e = (byte) 4;
                ts3Var2.f = (byte) 4;
                ts3Var2.c(pl.O(6.0f));
                ts3Var2.e(vy.o());
            }
            ts3 ts3Var3 = new ts3(vs3Var, "blur", 0, false);
            this.b = ts3Var3;
            ts3Var3.e = (byte) 8;
            ts3Var3.f = (byte) 8;
            ts3Var3.c(pl.O(38.34f));
        } else if (z2) {
            ts3 ts3Var4 = new ts3(vs3Var, "blur", 0, false);
            this.b = ts3Var4;
            byte b = vs3Var.b ? (byte) 16 : (byte) 8;
            ts3Var4.e = b;
            ts3Var4.f = b;
            ts3Var4.d(pl.O(40.0f), vy.o());
            this.c = null;
        } else {
            ts3 ts3Var5 = new ts3(vs3Var, "blur", 1, false);
            this.b = ts3Var5;
            ts3Var5.e = (byte) 8;
            ts3Var5.f = (byte) 8;
            ts3Var5.c(pl.O(40.0f));
            ts3Var5.e(vy.o());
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
