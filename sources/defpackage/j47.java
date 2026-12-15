package defpackage;

import android.text.TextUtils;
public final class j47 implements q47 {
    public final byte a;
    public final r47 b;
    public final Object c;

    public j47(r47 r47Var, Object obj, byte b) {
        this.a = b;
        this.b = r47Var;
        this.c = obj;
    }

    @Override
    public final void a(x27 x27Var) {
        byte b = this.a;
        Object obj = this.c;
        r47 r47Var = this.b;
        switch (b) {
            case 0:
                a47 a47Var = r47Var.j;
                a47Var.t();
                ((np2) obj).e(a47Var.t);
                return;
            default:
                String str = ((py6) obj).a;
                if (TextUtils.isEmpty(str)) {
                    zpd.f("MediaSessionLegacyStub", "onRemoveQueueItem(): Media ID shouldn't be null");
                    return;
                }
                a47 a47Var2 = r47Var.j;
                a47Var2.t();
                fp8 fp8Var = a47Var2.t;
                if (!fp8Var.m0(17)) {
                    zpd.f("MediaSessionLegacyStub", "Can't remove item by ID without COMMAND_GET_TIMELINE being available");
                    return;
                }
                a2c y0 = fp8Var.y0();
                z1c z1cVar = new z1c();
                for (int i = 0; i < y0.o(); i++) {
                    if (TextUtils.equals(y0.m(i, z1cVar, 0L).b.a, str)) {
                        fp8Var.O(i);
                        return;
                    }
                }
                return;
        }
    }
}
