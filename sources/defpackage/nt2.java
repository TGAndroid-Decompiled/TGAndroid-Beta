package defpackage;

import org.telegram.tgnet.TLRPC;
public final class nt2 implements jhe {
    public final byte a;
    public final qt2 b;

    public nt2(qt2 qt2Var, byte b) {
        this.a = b;
        this.b = qt2Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        boolean z = false;
        qt2 qt2Var = this.b;
        switch (b) {
            case 0:
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                qt2Var.q.dismiss();
                qt2Var.q = null;
                qt2Var.r = 0;
                if (tL_error != null) {
                    qt2Var.c.g0(tL_error, false);
                    return;
                }
                pt2 pt2Var = qt2Var.h;
                if (pt2Var != null) {
                    pt2Var.close();
                    return;
                }
                return;
            case 1:
                zic zicVar = (zic) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                qt2Var.m = false;
                if (zicVar != null) {
                    qt2Var.j.addAll(zicVar.requests);
                    String str = zicVar.next_offset;
                    qt2Var.k = str;
                    qt2Var.l = zicVar.total_count;
                    if (str == null) {
                        z = true;
                    }
                    qt2Var.n = z;
                    qt2Var.a();
                    pt2 pt2Var2 = qt2Var.h;
                    if (pt2Var2 != null) {
                        pt2Var2.T();
                        return;
                    }
                    return;
                }
                return;
            default:
                TLRPC.Bool bool2 = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (tL_error3 != null) {
                    qt2Var.c.g0(tL_error3, false);
                    return;
                }
                return;
        }
    }
}
