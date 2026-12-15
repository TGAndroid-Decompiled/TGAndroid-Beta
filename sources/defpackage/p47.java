package defpackage;

import android.text.TextUtils;
public final class p47 implements w47 {
    public final byte a;
    public final x47 b;
    public final Object c;

    public p47(x47 x47Var, Object obj, byte b) {
        this.a = b;
        this.b = x47Var;
        this.c = obj;
    }

    @Override
    public final void a(d37 d37Var) {
        byte b = this.a;
        Object obj = this.c;
        x47 x47Var = this.b;
        switch (b) {
            case 0:
                g47 g47Var = x47Var.j;
                g47Var.t();
                ((np2) obj).e(g47Var.t);
                return;
            default:
                String str = ((vy6) obj).a;
                if (TextUtils.isEmpty(str)) {
                    nqd.f("MediaSessionLegacyStub", "onRemoveQueueItem(): Media ID shouldn't be null");
                    return;
                }
                g47 g47Var2 = x47Var.j;
                g47Var2.t();
                lp8 lp8Var = g47Var2.t;
                if (!lp8Var.m0(17)) {
                    nqd.f("MediaSessionLegacyStub", "Can't remove item by ID without COMMAND_GET_TIMELINE being available");
                    return;
                }
                l2c y0 = lp8Var.y0();
                k2c k2cVar = new k2c();
                for (int i = 0; i < y0.o(); i++) {
                    if (TextUtils.equals(y0.m(i, k2cVar, 0L).b.a, str)) {
                        lp8Var.O(i);
                        return;
                    }
                }
                return;
        }
    }
}
