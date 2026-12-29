package defpackage;

import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.RenderNode;
public final class iu3 {
    public final hu3 b;
    public final hu3 c;
    public long e;
    public final RenderNode a = aw1.k();
    public final Rect d = new Rect();

    public iu3(ju3 ju3Var) {
        boolean z = ju3Var.a;
        boolean z2 = ju3Var.c;
        if (z) {
            if (z2) {
                hu3 hu3Var = new hu3(ju3Var, "glass", 0, true);
                this.c = hu3Var;
                hu3Var.e = (byte) 4;
                hu3Var.f = (byte) 4;
                hu3Var.d(nm.O(6.0f), vz.o());
            } else {
                hu3 hu3Var2 = new hu3(ju3Var, "glass", 1, true);
                this.c = hu3Var2;
                hu3Var2.e = (byte) 4;
                hu3Var2.f = (byte) 4;
                hu3Var2.c(nm.O(6.0f));
                hu3Var2.e(vz.o());
            }
            hu3 hu3Var3 = new hu3(ju3Var, "blur", 0, false);
            this.b = hu3Var3;
            hu3Var3.e = (byte) 8;
            hu3Var3.f = (byte) 8;
            hu3Var3.c(nm.O(38.34f));
        } else if (z2) {
            hu3 hu3Var4 = new hu3(ju3Var, "blur", 0, false);
            this.b = hu3Var4;
            byte b = ju3Var.b ? (byte) 16 : (byte) 8;
            hu3Var4.e = b;
            hu3Var4.f = b;
            hu3Var4.d(nm.O(40.0f), vz.o());
            this.c = null;
        } else {
            hu3 hu3Var5 = new hu3(ju3Var, "blur", 1, false);
            this.b = hu3Var5;
            hu3Var5.e = (byte) 8;
            hu3Var5.f = (byte) 8;
            hu3Var5.c(nm.O(40.0f));
            hu3Var5.e(vz.o());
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
