package defpackage;

import android.text.TextUtils;
public final class fa7 implements ma7 {
    public final byte a;
    public final na7 b;
    public final Object c;

    public fa7(na7 na7Var, Object obj, byte b) {
        this.a = b;
        this.b = na7Var;
        this.c = obj;
    }

    @Override
    public final void a(v87 v87Var) {
        byte b = this.a;
        Object obj = this.c;
        na7 na7Var = this.b;
        switch (b) {
            case 0:
                w97 w97Var = na7Var.j;
                w97Var.t();
                ((rq2) obj).e(w97Var.t);
                return;
            default:
                String str = ((o47) obj).a;
                if (TextUtils.isEmpty(str)) {
                    v0e.g("MediaSessionLegacyStub", "onRemoveQueueItem(): Media ID shouldn't be null");
                    return;
                }
                w97 w97Var2 = na7Var.j;
                w97Var2.t();
                cw8 cw8Var = w97Var2.t;
                if (!cw8Var.m0(17)) {
                    v0e.g("MediaSessionLegacyStub", "Can't remove item by ID without COMMAND_GET_TIMELINE being available");
                    return;
                }
                uac y0 = cw8Var.y0();
                tac tacVar = new tac();
                for (int i = 0; i < y0.o(); i++) {
                    if (TextUtils.equals(y0.m(i, tacVar, 0L).b.a, str)) {
                        cw8Var.O(i);
                        return;
                    }
                }
                return;
        }
    }
}
