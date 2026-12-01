package defpackage;

import android.content.Context;
public final class i71 extends l61 {
    public final j71 f0;

    public i71(j71 j71Var, Context context) {
        super(context, 11, l61.a0, 0, l61.b0);
        this.f0 = j71Var;
    }

    @Override
    public final void c(int i, boolean z) {
        l71 l71Var = (l71) this.f0.f;
        if (!z) {
            l71Var.b.s1();
            return;
        }
        int i2 = -1;
        if (i == 8) {
            i = -1;
        }
        int i3 = 0;
        while (true) {
            if (i3 < l71Var.g0.size()) {
                h71 h71Var = (h71) l71Var.g0.get(i3);
                if (h71Var != null && h71Var.a == 11 && h71Var.f == i) {
                    i2 = i3;
                    break;
                }
                i3++;
            } else {
                break;
            }
        }
        if (i2 >= 0) {
            l71Var.b.j1(new xd(i2, (byte) 2), 0, true);
        } else {
            l71Var.b.s1();
        }
    }
}
