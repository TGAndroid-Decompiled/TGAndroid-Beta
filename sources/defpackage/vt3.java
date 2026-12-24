package defpackage;

import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.RenderNode;
public final class vt3 {
    public final ut3 b;
    public final ut3 c;
    public long e;
    public final RenderNode a = bw1.k();
    public final Rect d = new Rect();

    public vt3(wt3 wt3Var) {
        boolean z = wt3Var.a;
        boolean z2 = wt3Var.c;
        if (z) {
            if (z2) {
                ut3 ut3Var = new ut3(wt3Var, "glass", 0, true);
                this.c = ut3Var;
                ut3Var.e = (byte) 4;
                ut3Var.f = (byte) 4;
                ut3Var.d(bm.O(6.0f), fz.o());
            } else {
                ut3 ut3Var2 = new ut3(wt3Var, "glass", 1, true);
                this.c = ut3Var2;
                ut3Var2.e = (byte) 4;
                ut3Var2.f = (byte) 4;
                ut3Var2.c(bm.O(6.0f));
                ut3Var2.e(fz.o());
            }
            ut3 ut3Var3 = new ut3(wt3Var, "blur", 0, false);
            this.b = ut3Var3;
            ut3Var3.e = (byte) 8;
            ut3Var3.f = (byte) 8;
            ut3Var3.c(bm.O(38.34f));
        } else if (z2) {
            ut3 ut3Var4 = new ut3(wt3Var, "blur", 0, false);
            this.b = ut3Var4;
            byte b = wt3Var.b ? (byte) 16 : (byte) 8;
            ut3Var4.e = b;
            ut3Var4.f = b;
            ut3Var4.d(bm.O(40.0f), fz.o());
            this.c = null;
        } else {
            ut3 ut3Var5 = new ut3(wt3Var, "blur", 1, false);
            this.b = ut3Var5;
            ut3Var5.e = (byte) 8;
            ut3Var5.f = (byte) 8;
            ut3Var5.c(bm.O(40.0f));
            ut3Var5.e(fz.o());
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
