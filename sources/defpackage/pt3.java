package defpackage;

import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.RenderNode;
public final class pt3 {
    public final ot3 b;
    public final ot3 c;
    public long e;
    public final RenderNode a = iw1.k();
    public final Rect d = new Rect();

    public pt3(qt3 qt3Var) {
        boolean z = qt3Var.a;
        boolean z2 = qt3Var.c;
        if (z) {
            if (z2) {
                ot3 ot3Var = new ot3(qt3Var, "glass", 0, true);
                this.c = ot3Var;
                ot3Var.e = (byte) 4;
                ot3Var.f = (byte) 4;
                ot3Var.d(bm.O(6.0f), fz.o());
            } else {
                ot3 ot3Var2 = new ot3(qt3Var, "glass", 1, true);
                this.c = ot3Var2;
                ot3Var2.e = (byte) 4;
                ot3Var2.f = (byte) 4;
                ot3Var2.c(bm.O(6.0f));
                ot3Var2.e(fz.o());
            }
            ot3 ot3Var3 = new ot3(qt3Var, "blur", 0, false);
            this.b = ot3Var3;
            ot3Var3.e = (byte) 8;
            ot3Var3.f = (byte) 8;
            ot3Var3.c(bm.O(38.34f));
        } else if (z2) {
            ot3 ot3Var4 = new ot3(qt3Var, "blur", 0, false);
            this.b = ot3Var4;
            byte b = qt3Var.b ? (byte) 16 : (byte) 8;
            ot3Var4.e = b;
            ot3Var4.f = b;
            ot3Var4.d(bm.O(40.0f), fz.o());
            this.c = null;
        } else {
            ot3 ot3Var5 = new ot3(qt3Var, "blur", 1, false);
            this.b = ot3Var5;
            ot3Var5.e = (byte) 8;
            ot3Var5.f = (byte) 8;
            ot3Var5.c(bm.O(40.0f));
            ot3Var5.e(fz.o());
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
