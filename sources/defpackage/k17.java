package defpackage;

import android.text.TextUtils;
public final class k17 implements s17 {
    public final byte a;
    public final t17 b;
    public final Object c;

    public k17(t17 t17Var, Object obj, byte b) {
        this.a = b;
        this.b = t17Var;
        this.c = obj;
    }

    @Override
    public final void a(a07 a07Var) {
        byte b = this.a;
        Object obj = this.c;
        t17 t17Var = this.b;
        switch (b) {
            case 0:
                b17 b17Var = t17Var.j;
                b17Var.t();
                ((eo2) obj).e(b17Var.t);
                return;
            default:
                String str = ((qv6) obj).a;
                if (TextUtils.isEmpty(str)) {
                    xkd.f("MediaSessionLegacyStub", "onRemoveQueueItem(): Media ID shouldn't be null");
                    return;
                }
                b17 b17Var2 = t17Var.j;
                b17Var2.t();
                al8 al8Var = b17Var2.t;
                if (!al8Var.m0(17)) {
                    xkd.f("MediaSessionLegacyStub", "Can't remove item by ID without COMMAND_GET_TIMELINE being available");
                    return;
                }
                zwb y0 = al8Var.y0();
                ywb ywbVar = new ywb();
                for (int i = 0; i < y0.o(); i++) {
                    if (TextUtils.equals(y0.m(i, ywbVar, 0L).b.a, str)) {
                        al8Var.O(i);
                        return;
                    }
                }
                return;
        }
    }
}
