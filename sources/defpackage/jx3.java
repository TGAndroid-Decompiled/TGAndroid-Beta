package defpackage;

import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.RenderNode;
public final class jx3 {
    public final ix3 b;
    public final ix3 c;
    public long e;
    public final RenderNode a = tx1.k();
    public final Rect d = new Rect();

    public jx3(kx3 kx3Var) {
        boolean z = kx3Var.a;
        boolean z2 = kx3Var.c;
        if (z) {
            if (z2) {
                ix3 ix3Var = new ix3(kx3Var, "glass", 0, true);
                this.c = ix3Var;
                ix3Var.e = (byte) 4;
                ix3Var.f = (byte) 4;
                ix3Var.d(an.O(6.0f), k00.o());
            } else {
                ix3 ix3Var2 = new ix3(kx3Var, "glass", 1, true);
                this.c = ix3Var2;
                ix3Var2.e = (byte) 4;
                ix3Var2.f = (byte) 4;
                ix3Var2.c(an.O(6.0f));
                ix3Var2.e(k00.o());
            }
            ix3 ix3Var3 = new ix3(kx3Var, "blur", 0, false);
            this.b = ix3Var3;
            ix3Var3.e = (byte) 8;
            ix3Var3.f = (byte) 8;
            ix3Var3.c(an.O(38.34f));
        } else if (z2) {
            ix3 ix3Var4 = new ix3(kx3Var, "blur", 0, false);
            this.b = ix3Var4;
            byte b = kx3Var.b ? (byte) 16 : (byte) 8;
            ix3Var4.e = b;
            ix3Var4.f = b;
            ix3Var4.d(an.O(40.0f), k00.o());
            this.c = null;
        } else {
            ix3 ix3Var5 = new ix3(kx3Var, "blur", 1, false);
            this.b = ix3Var5;
            ix3Var5.e = (byte) 8;
            ix3Var5.f = (byte) 8;
            ix3Var5.c(an.O(40.0f));
            ix3Var5.e(k00.o());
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
