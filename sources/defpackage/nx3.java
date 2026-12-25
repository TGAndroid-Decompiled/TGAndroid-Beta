package defpackage;

import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.RenderNode;
public final class nx3 {
    public final mx3 b;
    public final mx3 c;
    public long e;
    public final RenderNode a = yx1.k();
    public final Rect d = new Rect();

    public nx3(ox3 ox3Var) {
        boolean z = ox3Var.a;
        boolean z2 = ox3Var.c;
        if (z) {
            if (z2) {
                mx3 mx3Var = new mx3(ox3Var, "glass", 0, true);
                this.c = mx3Var;
                mx3Var.e = (byte) 4;
                mx3Var.f = (byte) 4;
                mx3Var.d(cn.O(6.0f), m00.o());
            } else {
                mx3 mx3Var2 = new mx3(ox3Var, "glass", 1, true);
                this.c = mx3Var2;
                mx3Var2.e = (byte) 4;
                mx3Var2.f = (byte) 4;
                mx3Var2.c(cn.O(6.0f));
                mx3Var2.e(m00.o());
            }
            mx3 mx3Var3 = new mx3(ox3Var, "blur", 0, false);
            this.b = mx3Var3;
            mx3Var3.e = (byte) 8;
            mx3Var3.f = (byte) 8;
            mx3Var3.c(cn.O(38.34f));
        } else if (z2) {
            mx3 mx3Var4 = new mx3(ox3Var, "blur", 0, false);
            this.b = mx3Var4;
            byte b = ox3Var.b ? (byte) 16 : (byte) 8;
            mx3Var4.e = b;
            mx3Var4.f = b;
            mx3Var4.d(cn.O(40.0f), m00.o());
            this.c = null;
        } else {
            mx3 mx3Var5 = new mx3(ox3Var, "blur", 1, false);
            this.b = mx3Var5;
            mx3Var5.e = (byte) 8;
            mx3Var5.f = (byte) 8;
            mx3Var5.c(cn.O(40.0f));
            mx3Var5.e(m00.o());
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
