package defpackage;

import android.text.TextUtils;
public final class n47 implements u47 {
    public final byte a;
    public final v47 b;
    public final Object c;

    public n47(v47 v47Var, Object obj, byte b) {
        this.a = b;
        this.b = v47Var;
        this.c = obj;
    }

    @Override
    public final void a(b37 b37Var) {
        byte b = this.a;
        Object obj = this.c;
        v47 v47Var = this.b;
        switch (b) {
            case 0:
                e47 e47Var = v47Var.j;
                e47Var.t();
                ((np2) obj).e(e47Var.t);
                return;
            default:
                String str = ((ty6) obj).a;
                if (TextUtils.isEmpty(str)) {
                    lqd.f("MediaSessionLegacyStub", "onRemoveQueueItem(): Media ID shouldn't be null");
                    return;
                }
                e47 e47Var2 = v47Var.j;
                e47Var2.t();
                jp8 jp8Var = e47Var2.t;
                if (!jp8Var.m0(17)) {
                    lqd.f("MediaSessionLegacyStub", "Can't remove item by ID without COMMAND_GET_TIMELINE being available");
                    return;
                }
                j2c y0 = jp8Var.y0();
                i2c i2cVar = new i2c();
                for (int i = 0; i < y0.o(); i++) {
                    if (TextUtils.equals(y0.m(i, i2cVar, 0L).b.a, str)) {
                        jp8Var.O(i);
                        return;
                    }
                }
                return;
        }
    }
}
