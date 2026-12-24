package defpackage;

import android.text.TextUtils;
public final class rb7 implements zb7 {
    public final byte a;
    public final ac7 b;
    public final Object c;

    public rb7(ac7 ac7Var, Object obj, byte b) {
        this.a = b;
        this.b = ac7Var;
        this.c = obj;
    }

    @Override
    public final void a(ha7 ha7Var) {
        byte b = this.a;
        Object obj = this.c;
        ac7 ac7Var = this.b;
        switch (b) {
            case 0:
                ib7 ib7Var = ac7Var.j;
                ib7Var.t();
                ((ur2) obj).e(ib7Var.t);
                return;
            default:
                String str = ((a67) obj).a;
                if (TextUtils.isEmpty(str)) {
                    j3e.g("MediaSessionLegacyStub", "onRemoveQueueItem(): Media ID shouldn't be null");
                    return;
                }
                ib7 ib7Var2 = ac7Var.j;
                ib7Var2.t();
                px8 px8Var = ib7Var2.t;
                if (!px8Var.m0(17)) {
                    j3e.g("MediaSessionLegacyStub", "Can't remove item by ID without COMMAND_GET_TIMELINE being available");
                    return;
                }
                wcc y0 = px8Var.y0();
                vcc vccVar = new vcc();
                for (int i = 0; i < y0.o(); i++) {
                    if (TextUtils.equals(y0.m(i, vccVar, 0L).b.a, str)) {
                        px8Var.O(i);
                        return;
                    }
                }
                return;
        }
    }
}
