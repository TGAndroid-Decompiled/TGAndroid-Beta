package defpackage;

import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.RenderNode;
public final class bt3 {
    public final at3 b;
    public final at3 c;
    public long e;
    public final RenderNode a = em1.k();
    public final Rect d = new Rect();

    public bt3(ct3 ct3Var) {
        boolean z = ct3Var.a;
        boolean z2 = ct3Var.c;
        if (z) {
            if (z2) {
                at3 at3Var = new at3(ct3Var, "glass", 0, true);
                this.c = at3Var;
                at3Var.e = (byte) 4;
                at3Var.f = (byte) 4;
                at3Var.d(am.O(6.0f), ez.o());
            } else {
                at3 at3Var2 = new at3(ct3Var, "glass", 1, true);
                this.c = at3Var2;
                at3Var2.e = (byte) 4;
                at3Var2.f = (byte) 4;
                at3Var2.c(am.O(6.0f));
                at3Var2.e(ez.o());
            }
            at3 at3Var3 = new at3(ct3Var, "blur", 0, false);
            this.b = at3Var3;
            at3Var3.e = (byte) 8;
            at3Var3.f = (byte) 8;
            at3Var3.c(am.O(38.34f));
        } else if (z2) {
            at3 at3Var4 = new at3(ct3Var, "blur", 0, false);
            this.b = at3Var4;
            byte b = ct3Var.b ? (byte) 16 : (byte) 8;
            at3Var4.e = b;
            at3Var4.f = b;
            at3Var4.d(am.O(40.0f), ez.o());
            this.c = null;
        } else {
            at3 at3Var5 = new at3(ct3Var, "blur", 1, false);
            this.b = at3Var5;
            at3Var5.e = (byte) 8;
            at3Var5.f = (byte) 8;
            at3Var5.c(am.O(40.0f));
            at3Var5.e(ez.o());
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
