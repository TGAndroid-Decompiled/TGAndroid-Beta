package defpackage;

import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.RenderNode;
public final class vs3 {
    public final us3 b;
    public final us3 c;
    public long e;
    public final RenderNode a = wl1.k();
    public final Rect d = new Rect();

    public vs3(ws3 ws3Var) {
        boolean z = ws3Var.a;
        boolean z2 = ws3Var.c;
        if (z) {
            if (z2) {
                us3 us3Var = new us3(ws3Var, "glass", 0, true);
                this.c = us3Var;
                us3Var.e = (byte) 4;
                us3Var.f = (byte) 4;
                us3Var.d(pl.O(6.0f), vy.o());
            } else {
                us3 us3Var2 = new us3(ws3Var, "glass", 1, true);
                this.c = us3Var2;
                us3Var2.e = (byte) 4;
                us3Var2.f = (byte) 4;
                us3Var2.c(pl.O(6.0f));
                us3Var2.e(vy.o());
            }
            us3 us3Var3 = new us3(ws3Var, "blur", 0, false);
            this.b = us3Var3;
            us3Var3.e = (byte) 8;
            us3Var3.f = (byte) 8;
            us3Var3.c(pl.O(38.34f));
        } else if (z2) {
            us3 us3Var4 = new us3(ws3Var, "blur", 0, false);
            this.b = us3Var4;
            byte b = ws3Var.b ? (byte) 16 : (byte) 8;
            us3Var4.e = b;
            us3Var4.f = b;
            us3Var4.d(pl.O(40.0f), vy.o());
            this.c = null;
        } else {
            us3 us3Var5 = new us3(ws3Var, "blur", 1, false);
            this.b = us3Var5;
            us3Var5.e = (byte) 8;
            us3Var5.f = (byte) 8;
            us3Var5.c(pl.O(40.0f));
            us3Var5.e(vy.o());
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
