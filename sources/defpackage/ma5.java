package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.ui.ActionBar.e;
public final class ma5 implements RequestDelegate {
    public final byte a = 1;
    public final long b;
    public final boolean c;
    public final nt7 d;
    public final Object e;
    public final Object f;
    public final TLObject g;

    public ma5(nd5 nd5Var, long j, qd[] qdVarArr, TLRPC.User user, boolean z, TL_phone.inviteToGroupCall invitetogroupcall) {
        this.d = nd5Var;
        this.b = j;
        this.e = qdVarArr;
        this.f = user;
        this.c = z;
        this.g = invitetogroupcall;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        TLObject tLObject2 = this.g;
        Object obj = this.f;
        Object obj2 = this.e;
        nt7 nt7Var = this.d;
        switch (b) {
            case 0:
                nd5 nd5Var = (nd5) nt7Var;
                qd[] qdVarArr = (qd[]) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                TL_phone.inviteToGroupCall invitetogroupcall = (TL_phone.inviteToGroupCall) tLObject2;
                long j = this.b;
                if (tLObject != null) {
                    kh7.s1(nd5Var.j1.a).Z3((TLRPC.Updates) tLObject, false);
                    pl.e3(new ke7(nd5Var, j, qdVarArr, user, (byte) 11));
                    return;
                }
                pl.e3(new tt0(nd5Var, qdVarArr, this.c, tL_error, j, invitetogroupcall));
                return;
            default:
                kh7 kh7Var = (kh7) nt7Var;
                y31 y31Var = (y31) obj2;
                e eVar = (e) obj;
                TLRPC.TL_channels_editBanned tL_channels_editBanned = (TLRPC.TL_channels_editBanned) tLObject2;
                if (tL_error == null) {
                    kh7Var.Z3((TLRPC.Updates) tLObject, false);
                    pl.f3(new hc7(kh7Var, this.b, (byte) 17), 1000L);
                    if (y31Var != null) {
                        pl.e3(y31Var);
                        return;
                    }
                    return;
                }
                pl.e3(new kf7(kh7Var, tL_error, eVar, tL_channels_editBanned, this.c, (byte) 0));
                return;
        }
    }

    public ma5(kh7 kh7Var, long j, y31 y31Var, e eVar, TLRPC.TL_channels_editBanned tL_channels_editBanned, boolean z) {
        this.d = kh7Var;
        this.b = j;
        this.e = y31Var;
        this.f = eVar;
        this.g = tL_channels_editBanned;
        this.c = z;
    }
}
