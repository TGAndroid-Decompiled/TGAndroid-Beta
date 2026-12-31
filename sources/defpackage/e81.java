package defpackage;

import android.content.Context;
public final class e81 extends h71 {
    public final f81 i0;

    public e81(f81 f81Var, Context context) {
        super(context, 11, h71.d0, 0, h71.e0);
        this.i0 = f81Var;
    }

    @Override
    public final void c(int i, boolean z) {
        h81 h81Var = (h81) this.i0.f;
        if (!z) {
            h81Var.b.u1();
            return;
        }
        int i2 = -1;
        if (i == 8) {
            i = -1;
        }
        int i3 = 0;
        while (true) {
            if (i3 < h81Var.j0.size()) {
                c81 c81Var = (c81) h81Var.j0.get(i3);
                if (c81Var != null && c81Var.a == 11 && c81Var.f == i) {
                    i2 = i3;
                    break;
                }
                i3++;
            } else {
                break;
            }
        }
        if (i2 >= 0) {
            h81Var.b.l1(new zf(i2, (byte) 3), 0, true);
        } else {
            h81Var.b.u1();
        }
    }
}
