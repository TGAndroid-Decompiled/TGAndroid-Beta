package defpackage;

import android.view.View;
import android.widget.FrameLayout;
public final class r78 implements uv7, ed {
    public final byte a;
    public final q88 b;

    public r78(q88 q88Var, byte b) {
        this.a = b;
        this.b = q88Var;
    }

    @Override
    public final e8d q0(View view, e8d e8dVar) {
        lt5 I0 = gl.I0(e8dVar, false);
        q88 q88Var = this.b;
        q88Var.c0 = I0;
        z78 z78Var = q88Var.h.b;
        int i = I0.a;
        int paddingTop = z78Var.getPaddingTop();
        lt5 lt5Var = q88Var.c0;
        z78Var.setPadding(i, paddingTop, lt5Var.c, gl.M(72.0f) + lt5Var.d);
        z78 z78Var2 = q88Var.n.b;
        int i2 = q88Var.c0.a;
        int paddingTop2 = z78Var2.getPaddingTop();
        lt5 lt5Var2 = q88Var.c0;
        z78Var2.setPadding(i2, paddingTop2, lt5Var2.c, gl.M(72.0f) + lt5Var2.d);
        FrameLayout frameLayout = q88Var.Q;
        lt5 lt5Var3 = q88Var.c0;
        frameLayout.setPadding(lt5Var3.a, 0, lt5Var3.c, lt5Var3.d);
        return e8d.b;
    }

    @Override
    public final void r(hd hdVar, int i) {
        byte b = this.a;
        q88 q88Var = this.b;
        switch (b) {
            case 1:
                q88Var.finishFragment();
                return;
            default:
                q88Var.A0();
                return;
        }
    }
}
