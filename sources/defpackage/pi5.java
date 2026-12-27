package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class pi5 implements RequestDelegate {
    public final byte a = 1;
    public final long b;
    public final boolean c;
    public final a38 d;
    public final Object e;
    public final Object f;
    public final TLMethod g;

    public pi5(pl5 pl5Var, long j, df[] dfVarArr, TLRPC.User user, boolean z, igd igdVar) {
        this.d = pl5Var;
        this.b = j;
        this.e = dfVarArr;
        this.f = user;
        this.c = z;
        this.g = igdVar;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        TLMethod tLMethod = this.g;
        Object obj = this.f;
        Object obj2 = this.e;
        a38 a38Var = this.d;
        switch (b) {
            case 0:
                pl5 pl5Var = (pl5) a38Var;
                df[] dfVarArr = (df[]) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                igd igdVar = (igd) tLMethod;
                long j = this.b;
                if (tLObject != null) {
                    kq7.w1(pl5Var.m1.a).f4((TLRPC.Updates) tLObject, false);
                    an.h3(new sn7(pl5Var, j, dfVarArr, user, (byte) 11));
                    return;
                }
                an.h3(new mv0(pl5Var, dfVarArr, this.c, tL_error, j, igdVar));
                return;
            default:
                kq7 kq7Var = (kq7) a38Var;
                b31 b31Var = (b31) obj2;
                e eVar = (e) obj;
                hyc hycVar = (hyc) tLMethod;
                if (tL_error == null) {
                    kq7Var.f4((TLRPC.Updates) tLObject, false);
                    an.i3(new bl7(kq7Var, this.b, (byte) 17), 1000L);
                    if (b31Var != null) {
                        an.h3(b31Var);
                        return;
                    }
                    return;
                }
                an.h3(new io7(kq7Var, tL_error, eVar, hycVar, this.c, (byte) 0));
                return;
        }
    }

    public pi5(kq7 kq7Var, long j, b31 b31Var, e eVar, hyc hycVar, boolean z) {
        this.d = kq7Var;
        this.b = j;
        this.e = b31Var;
        this.f = eVar;
        this.g = hycVar;
        this.c = z;
    }
}
