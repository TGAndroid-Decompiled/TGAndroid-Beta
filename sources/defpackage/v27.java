package defpackage;

import android.text.TextUtils;
public final class v27 implements d37 {
    public final byte a;
    public final e37 b;
    public final Object c;

    public v27(e37 e37Var, Object obj, byte b) {
        this.a = b;
        this.b = e37Var;
        this.c = obj;
    }

    @Override
    public final void a(l17 l17Var) {
        byte b = this.a;
        Object obj = this.c;
        e37 e37Var = this.b;
        switch (b) {
            case 0:
                m27 m27Var = e37Var.j;
                m27Var.t();
                ((wo2) obj).e(m27Var.t);
                return;
            default:
                String str = ((bx6) obj).a;
                if (TextUtils.isEmpty(str)) {
                    vnd.f("MediaSessionLegacyStub", "onRemoveQueueItem(): Media ID shouldn't be null");
                    return;
                }
                m27 m27Var2 = e37Var.j;
                m27Var2.t();
                in8 in8Var = m27Var2.t;
                if (!in8Var.m0(17)) {
                    vnd.f("MediaSessionLegacyStub", "Can't remove item by ID without COMMAND_GET_TIMELINE being available");
                    return;
                }
                uzb y0 = in8Var.y0();
                tzb tzbVar = new tzb();
                for (int i = 0; i < y0.o(); i++) {
                    if (TextUtils.equals(y0.m(i, tzbVar, 0L).b.a, str)) {
                        in8Var.O(i);
                        return;
                    }
                }
                return;
        }
    }
}
