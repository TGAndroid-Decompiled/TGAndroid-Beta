package defpackage;

import android.text.TextUtils;
public final class e27 implements m27 {
    public final byte a;
    public final n27 b;
    public final Object c;

    public e27(n27 n27Var, Object obj, byte b) {
        this.a = b;
        this.b = n27Var;
        this.c = obj;
    }

    @Override
    public final void a(u07 u07Var) {
        byte b = this.a;
        Object obj = this.c;
        n27 n27Var = this.b;
        switch (b) {
            case 0:
                v17 v17Var = n27Var.j;
                v17Var.t();
                ((ro2) obj).e(v17Var.t);
                return;
            default:
                String str = ((kw6) obj).a;
                if (TextUtils.isEmpty(str)) {
                    bmd.f("MediaSessionLegacyStub", "onRemoveQueueItem(): Media ID shouldn't be null");
                    return;
                }
                v17 v17Var2 = n27Var.j;
                v17Var2.t();
                ul8 ul8Var = v17Var2.t;
                if (!ul8Var.m0(17)) {
                    bmd.f("MediaSessionLegacyStub", "Can't remove item by ID without COMMAND_GET_TIMELINE being available");
                    return;
                }
                xxb y0 = ul8Var.y0();
                wxb wxbVar = new wxb();
                for (int i = 0; i < y0.o(); i++) {
                    if (TextUtils.equals(y0.m(i, wxbVar, 0L).b.a, str)) {
                        ul8Var.O(i);
                        return;
                    }
                }
                return;
        }
    }
}
