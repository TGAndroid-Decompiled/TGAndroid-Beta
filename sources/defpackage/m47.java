package defpackage;

import android.text.TextUtils;
public final class m47 implements t47 {
    public final byte a;
    public final u47 b;
    public final Object c;

    public m47(u47 u47Var, Object obj, byte b) {
        this.a = b;
        this.b = u47Var;
        this.c = obj;
    }

    @Override
    public final void a(a37 a37Var) {
        byte b = this.a;
        Object obj = this.c;
        u47 u47Var = this.b;
        switch (b) {
            case 0:
                d47 d47Var = u47Var.j;
                d47Var.t();
                ((np2) obj).e(d47Var.t);
                return;
            default:
                String str = ((sy6) obj).a;
                if (TextUtils.isEmpty(str)) {
                    jqd.f("MediaSessionLegacyStub", "onRemoveQueueItem(): Media ID shouldn't be null");
                    return;
                }
                d47 d47Var2 = u47Var.j;
                d47Var2.t();
                ip8 ip8Var = d47Var2.t;
                if (!ip8Var.m0(17)) {
                    jqd.f("MediaSessionLegacyStub", "Can't remove item by ID without COMMAND_GET_TIMELINE being available");
                    return;
                }
                h2c y0 = ip8Var.y0();
                g2c g2cVar = new g2c();
                for (int i = 0; i < y0.o(); i++) {
                    if (TextUtils.equals(y0.m(i, g2cVar, 0L).b.a, str)) {
                        ip8Var.O(i);
                        return;
                    }
                }
                return;
        }
    }
}
