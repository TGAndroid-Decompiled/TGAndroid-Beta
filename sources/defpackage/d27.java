package defpackage;

import android.text.TextUtils;
public final class d27 implements l27 {
    public final byte a;
    public final m27 b;
    public final Object c;

    public d27(m27 m27Var, Object obj, byte b) {
        this.a = b;
        this.b = m27Var;
        this.c = obj;
    }

    @Override
    public final void a(t07 t07Var) {
        byte b = this.a;
        Object obj = this.c;
        m27 m27Var = this.b;
        switch (b) {
            case 0:
                u17 u17Var = m27Var.j;
                u17Var.t();
                ((ro2) obj).e(u17Var.t);
                return;
            default:
                String str = ((jw6) obj).a;
                if (TextUtils.isEmpty(str)) {
                    amd.f("MediaSessionLegacyStub", "onRemoveQueueItem(): Media ID shouldn't be null");
                    return;
                }
                u17 u17Var2 = m27Var.j;
                u17Var2.t();
                tl8 tl8Var = u17Var2.t;
                if (!tl8Var.m0(17)) {
                    amd.f("MediaSessionLegacyStub", "Can't remove item by ID without COMMAND_GET_TIMELINE being available");
                    return;
                }
                wxb y0 = tl8Var.y0();
                vxb vxbVar = new vxb();
                for (int i = 0; i < y0.o(); i++) {
                    if (TextUtils.equals(y0.m(i, vxbVar, 0L).b.a, str)) {
                        tl8Var.O(i);
                        return;
                    }
                }
                return;
        }
    }
}
