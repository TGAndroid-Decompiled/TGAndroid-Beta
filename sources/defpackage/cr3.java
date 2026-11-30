package defpackage;

import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.RenderNode;
public final class cr3 {
    public final br3 b;
    public final br3 c;
    public long e;
    public final RenderNode a = xk1.k();
    public final Rect d = new Rect();

    public cr3(dr3 dr3Var) {
        boolean z = dr3Var.a;
        boolean z2 = dr3Var.c;
        if (z) {
            if (z2) {
                br3 br3Var = new br3(dr3Var, "glass", 0, true);
                this.c = br3Var;
                br3Var.e = (byte) 4;
                br3Var.f = (byte) 4;
                br3Var.d(gl.O(6.0f), yz.m());
            } else {
                br3 br3Var2 = new br3(dr3Var, "glass", 1, true);
                this.c = br3Var2;
                br3Var2.e = (byte) 4;
                br3Var2.f = (byte) 4;
                br3Var2.c(gl.O(6.0f));
                br3Var2.e(yz.m());
            }
            br3 br3Var3 = new br3(dr3Var, "blur", 0, false);
            this.b = br3Var3;
            br3Var3.e = (byte) 8;
            br3Var3.f = (byte) 8;
            br3Var3.c(gl.O(38.34f));
        } else if (z2) {
            br3 br3Var4 = new br3(dr3Var, "blur", 0, false);
            this.b = br3Var4;
            byte b = dr3Var.b ? (byte) 16 : (byte) 8;
            br3Var4.e = b;
            br3Var4.f = b;
            br3Var4.d(gl.O(40.0f), yz.m());
            this.c = null;
        } else {
            br3 br3Var5 = new br3(dr3Var, "blur", 1, false);
            this.b = br3Var5;
            br3Var5.e = (byte) 8;
            br3Var5.f = (byte) 8;
            br3Var5.c(gl.O(40.0f));
            br3Var5.e(yz.m());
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
