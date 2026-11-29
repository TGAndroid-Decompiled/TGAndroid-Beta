package defpackage;

import android.text.TextUtils;
public final class e07 implements m07 {
    public final byte a;
    public final n07 b;
    public final Object c;

    public e07(n07 n07Var, Object obj, byte b) {
        this.a = b;
        this.b = n07Var;
        this.c = obj;
    }

    @Override
    public final void a(uy6 uy6Var) {
        byte b = this.a;
        Object obj = this.c;
        n07 n07Var = this.b;
        switch (b) {
            case 0:
                vz6 vz6Var = n07Var.j;
                vz6Var.t();
                ((io2) obj).e(vz6Var.t);
                return;
            default:
                String str = ((lu6) obj).a;
                if (TextUtils.isEmpty(str)) {
                    rid.f("MediaSessionLegacyStub", "onRemoveQueueItem(): Media ID shouldn't be null");
                    return;
                }
                vz6 vz6Var2 = n07Var.j;
                vz6Var2.t();
                zi8 zi8Var = vz6Var2.t;
                if (!zi8Var.m0(17)) {
                    rid.f("MediaSessionLegacyStub", "Can't remove item by ID without COMMAND_GET_TIMELINE being available");
                    return;
                }
                cvb y0 = zi8Var.y0();
                bvb bvbVar = new bvb();
                for (int i = 0; i < y0.o(); i++) {
                    if (TextUtils.equals(y0.m(i, bvbVar, 0L).b.a, str)) {
                        zi8Var.O(i);
                        return;
                    }
                }
                return;
        }
    }
}
