package defpackage;

import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.RenderNode;
public final class hu3 {
    public final gu3 b;
    public final gu3 c;
    public long e;
    public final RenderNode a = aw1.k();
    public final Rect d = new Rect();

    public hu3(iu3 iu3Var) {
        boolean z = iu3Var.a;
        boolean z2 = iu3Var.c;
        if (z) {
            if (z2) {
                gu3 gu3Var = new gu3(iu3Var, "glass", 0, true);
                this.c = gu3Var;
                gu3Var.e = (byte) 4;
                gu3Var.f = (byte) 4;
                gu3Var.d(nm.O(6.0f), vz.o());
            } else {
                gu3 gu3Var2 = new gu3(iu3Var, "glass", 1, true);
                this.c = gu3Var2;
                gu3Var2.e = (byte) 4;
                gu3Var2.f = (byte) 4;
                gu3Var2.c(nm.O(6.0f));
                gu3Var2.e(vz.o());
            }
            gu3 gu3Var3 = new gu3(iu3Var, "blur", 0, false);
            this.b = gu3Var3;
            gu3Var3.e = (byte) 8;
            gu3Var3.f = (byte) 8;
            gu3Var3.c(nm.O(38.34f));
        } else if (z2) {
            gu3 gu3Var4 = new gu3(iu3Var, "blur", 0, false);
            this.b = gu3Var4;
            byte b = iu3Var.b ? (byte) 16 : (byte) 8;
            gu3Var4.e = b;
            gu3Var4.f = b;
            gu3Var4.d(nm.O(40.0f), vz.o());
            this.c = null;
        } else {
            gu3 gu3Var5 = new gu3(iu3Var, "blur", 1, false);
            this.b = gu3Var5;
            gu3Var5.e = (byte) 8;
            gu3Var5.f = (byte) 8;
            gu3Var5.c(nm.O(40.0f));
            gu3Var5.e(vz.o());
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
