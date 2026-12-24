package defpackage;

import android.text.TextUtils;
public final class r57 implements y57 {
    public final byte a;
    public final z57 b;
    public final Object c;

    public r57(z57 z57Var, Object obj, byte b) {
        this.a = b;
        this.b = z57Var;
        this.c = obj;
    }

    @Override
    public final void a(g47 g47Var) {
        byte b = this.a;
        Object obj = this.c;
        z57 z57Var = this.b;
        switch (b) {
            case 0:
                i57 i57Var = z57Var.j;
                i57Var.t();
                ((lp2) obj).e(i57Var.t);
                return;
            default:
                String str = ((xz6) obj).a;
                if (TextUtils.isEmpty(str)) {
                    rtd.f("MediaSessionLegacyStub", "onRemoveQueueItem(): Media ID shouldn't be null");
                    return;
                }
                i57 i57Var2 = z57Var.j;
                i57Var2.t();
                br8 br8Var = i57Var2.t;
                if (!br8Var.m0(17)) {
                    rtd.f("MediaSessionLegacyStub", "Can't remove item by ID without COMMAND_GET_TIMELINE being available");
                    return;
                }
                y4c y0 = br8Var.y0();
                x4c x4cVar = new x4c();
                for (int i = 0; i < y0.o(); i++) {
                    if (TextUtils.equals(y0.m(i, x4cVar, 0L).b.a, str)) {
                        br8Var.O(i);
                        return;
                    }
                }
                return;
        }
    }
}
