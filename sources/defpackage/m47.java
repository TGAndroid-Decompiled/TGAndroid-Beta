package defpackage;

import android.text.TextUtils;
public final class m47 implements u47 {
    public final byte a;
    public final v47 b;
    public final Object c;

    public m47(v47 v47Var, Object obj, byte b) {
        this.a = b;
        this.b = v47Var;
        this.c = obj;
    }

    @Override
    public final void a(c37 c37Var) {
        byte b = this.a;
        Object obj = this.c;
        v47 v47Var = this.b;
        switch (b) {
            case 0:
                d47 d47Var = v47Var.j;
                d47Var.t();
                ((xo2) obj).e(d47Var.t);
                return;
            default:
                String str = ((vy6) obj).a;
                if (TextUtils.isEmpty(str)) {
                    cdg.g("MediaSessionLegacyStub", "onRemoveQueueItem(): Media ID shouldn't be null");
                    return;
                }
                d47 d47Var2 = v47Var.j;
                d47Var2.t();
                ap8 ap8Var = d47Var2.t;
                if (!ap8Var.m0(17)) {
                    cdg.g("MediaSessionLegacyStub", "Can't remove item by ID without COMMAND_GET_TIMELINE being available");
                    return;
                }
                cne y0 = ap8Var.y0();
                bne bneVar = new bne();
                for (int i = 0; i < y0.o(); i++) {
                    if (TextUtils.equals(y0.m(i, bneVar, 0L).b.a, str)) {
                        ap8Var.O(i);
                        return;
                    }
                }
                return;
        }
    }
}
