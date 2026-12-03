package defpackage;

import android.text.TextUtils;
public final class f27 implements n27 {
    public final byte a;
    public final o27 b;
    public final Object c;

    public f27(o27 o27Var, Object obj, byte b) {
        this.a = b;
        this.b = o27Var;
        this.c = obj;
    }

    @Override
    public final void a(u07 u07Var) {
        byte b = this.a;
        Object obj = this.c;
        o27 o27Var = this.b;
        switch (b) {
            case 0:
                w17 w17Var = o27Var.j;
                w17Var.t();
                ((so2) obj).e(w17Var.t);
                return;
            default:
                String str = ((lw6) obj).a;
                if (TextUtils.isEmpty(str)) {
                    amd.f("MediaSessionLegacyStub", "onRemoveQueueItem(): Media ID shouldn't be null");
                    return;
                }
                w17 w17Var2 = o27Var.j;
                w17Var2.t();
                ul8 ul8Var = w17Var2.t;
                if (!ul8Var.m0(17)) {
                    amd.f("MediaSessionLegacyStub", "Can't remove item by ID without COMMAND_GET_TIMELINE being available");
                    return;
                }
                wxb y0 = ul8Var.y0();
                vxb vxbVar = new vxb();
                for (int i = 0; i < y0.o(); i++) {
                    if (TextUtils.equals(y0.m(i, vxbVar, 0L).b.a, str)) {
                        ul8Var.O(i);
                        return;
                    }
                }
                return;
        }
    }
}
