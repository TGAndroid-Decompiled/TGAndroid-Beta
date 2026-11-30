package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.ui.ActionBar.e;
public final class l85 implements RequestDelegate {
    public final byte a = 1;
    public final long b;
    public final boolean c;
    public final hq7 d;
    public final Object e;
    public final Object f;
    public final TLObject g;

    public l85(lb5 lb5Var, long j, id[] idVarArr, TLRPC.User user, boolean z, TL_phone.inviteToGroupCall invitetogroupcall) {
        this.d = lb5Var;
        this.b = j;
        this.e = idVarArr;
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
        hq7 hq7Var = this.d;
        switch (b) {
            case 0:
                lb5 lb5Var = (lb5) hq7Var;
                id[] idVarArr = (id[]) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                TL_phone.inviteToGroupCall invitetogroupcall = (TL_phone.inviteToGroupCall) tLObject2;
                long j = this.b;
                if (tLObject != null) {
                    ef7.s1(lb5Var.n1.a).Y3((TLRPC.Updates) tLObject, false);
                    hl.d3(new lc7(lb5Var, j, idVarArr, user, (byte) 11));
                    return;
                }
                hl.d3(new us0(lb5Var, idVarArr, this.c, tL_error, j, invitetogroupcall));
                return;
            default:
                ef7 ef7Var = (ef7) hq7Var;
                a31 a31Var = (a31) obj2;
                e eVar = (e) obj;
                TLRPC.TL_channels_editBanned tL_channels_editBanned = (TLRPC.TL_channels_editBanned) tLObject2;
                if (tL_error == null) {
                    ef7Var.Y3((TLRPC.Updates) tLObject, false);
                    hl.e3(new ca7(ef7Var, this.b, (byte) 17), 1000L);
                    if (a31Var != null) {
                        hl.d3(a31Var);
                        return;
                    }
                    return;
                }
                hl.d3(new fd7(ef7Var, tL_error, eVar, tL_channels_editBanned, this.c, (byte) 0));
                return;
        }
    }

    public l85(ef7 ef7Var, long j, a31 a31Var, e eVar, TLRPC.TL_channels_editBanned tL_channels_editBanned, boolean z) {
        this.d = ef7Var;
        this.b = j;
        this.e = a31Var;
        this.f = eVar;
        this.g = tL_channels_editBanned;
        this.c = z;
    }
}
