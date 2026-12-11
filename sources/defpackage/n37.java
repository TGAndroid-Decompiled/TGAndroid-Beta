package defpackage;

import android.text.TextUtils;
public final class n37 implements v37 {
    public final byte a;
    public final w37 b;
    public final Object c;

    public n37(w37 w37Var, Object obj, byte b) {
        this.a = b;
        this.b = w37Var;
        this.c = obj;
    }

    @Override
    public final void a(d27 d27Var) {
        byte b = this.a;
        Object obj = this.c;
        w37 w37Var = this.b;
        switch (b) {
            case 0:
                e37 e37Var = w37Var.j;
                e37Var.t();
                ((bp2) obj).e(e37Var.t);
                return;
            default:
                String str = ((ux6) obj).a;
                if (TextUtils.isEmpty(str)) {
                    hod.f("MediaSessionLegacyStub", "onRemoveQueueItem(): Media ID shouldn't be null");
                    return;
                }
                e37 e37Var2 = w37Var.j;
                e37Var2.t();
                fo8 fo8Var = e37Var2.t;
                if (!fo8Var.m0(17)) {
                    hod.f("MediaSessionLegacyStub", "Can't remove item by ID without COMMAND_GET_TIMELINE being available");
                    return;
                }
                j0c y0 = fo8Var.y0();
                i0c i0cVar = new i0c();
                for (int i = 0; i < y0.o(); i++) {
                    if (TextUtils.equals(y0.m(i, i0cVar, 0L).b.a, str)) {
                        fo8Var.O(i);
                        return;
                    }
                }
                return;
        }
    }
}
