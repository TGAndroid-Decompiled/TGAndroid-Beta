package defpackage;

import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.RenderNode;
public final class st3 {
    public final rt3 b;
    public final rt3 c;
    public long e;
    public final RenderNode a = iw1.k();
    public final Rect d = new Rect();

    public st3(tt3 tt3Var) {
        boolean z = tt3Var.a;
        boolean z2 = tt3Var.c;
        if (z) {
            if (z2) {
                rt3 rt3Var = new rt3(tt3Var, "glass", 0, true);
                this.c = rt3Var;
                rt3Var.e = (byte) 4;
                rt3Var.f = (byte) 4;
                rt3Var.d(bm.O(6.0f), fz.o());
            } else {
                rt3 rt3Var2 = new rt3(tt3Var, "glass", 1, true);
                this.c = rt3Var2;
                rt3Var2.e = (byte) 4;
                rt3Var2.f = (byte) 4;
                rt3Var2.c(bm.O(6.0f));
                rt3Var2.e(fz.o());
            }
            rt3 rt3Var3 = new rt3(tt3Var, "blur", 0, false);
            this.b = rt3Var3;
            rt3Var3.e = (byte) 8;
            rt3Var3.f = (byte) 8;
            rt3Var3.c(bm.O(38.34f));
        } else if (z2) {
            rt3 rt3Var4 = new rt3(tt3Var, "blur", 0, false);
            this.b = rt3Var4;
            byte b = tt3Var.b ? (byte) 16 : (byte) 8;
            rt3Var4.e = b;
            rt3Var4.f = b;
            rt3Var4.d(bm.O(40.0f), fz.o());
            this.c = null;
        } else {
            rt3 rt3Var5 = new rt3(tt3Var, "blur", 1, false);
            this.b = rt3Var5;
            rt3Var5.e = (byte) 8;
            rt3Var5.f = (byte) 8;
            rt3Var5.c(bm.O(40.0f));
            rt3Var5.e(fz.o());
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
