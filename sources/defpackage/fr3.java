package defpackage;

import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.RenderNode;
public final class fr3 {
    public final er3 b;
    public final er3 c;
    public long e;
    public final RenderNode a = xk1.k();
    public final Rect d = new Rect();

    public fr3(gr3 gr3Var) {
        boolean z = gr3Var.a;
        boolean z2 = gr3Var.c;
        if (z) {
            if (z2) {
                er3 er3Var = new er3(gr3Var, "glass", 0, true);
                this.c = er3Var;
                er3Var.e = (byte) 4;
                er3Var.f = (byte) 4;
                er3Var.d(hl.O(6.0f), yz.m());
            } else {
                er3 er3Var2 = new er3(gr3Var, "glass", 1, true);
                this.c = er3Var2;
                er3Var2.e = (byte) 4;
                er3Var2.f = (byte) 4;
                er3Var2.c(hl.O(6.0f));
                er3Var2.e(yz.m());
            }
            er3 er3Var3 = new er3(gr3Var, "blur", 0, false);
            this.b = er3Var3;
            er3Var3.e = (byte) 8;
            er3Var3.f = (byte) 8;
            er3Var3.c(hl.O(38.34f));
        } else if (z2) {
            er3 er3Var4 = new er3(gr3Var, "blur", 0, false);
            this.b = er3Var4;
            byte b = gr3Var.b ? (byte) 16 : (byte) 8;
            er3Var4.e = b;
            er3Var4.f = b;
            er3Var4.d(hl.O(40.0f), yz.m());
            this.c = null;
        } else {
            er3 er3Var5 = new er3(gr3Var, "blur", 1, false);
            this.b = er3Var5;
            er3Var5.e = (byte) 8;
            er3Var5.f = (byte) 8;
            er3Var5.c(hl.O(40.0f));
            er3Var5.e(yz.m());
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
