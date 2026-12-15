package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.ui.ActionBar.e;
public final class sc5 implements RequestDelegate {
    public final byte a = 1;
    public final long b;
    public final boolean c;
    public final kv7 d;
    public final Object e;
    public final Object f;
    public final TLObject g;

    public sc5(sf5 sf5Var, long j, de[] deVarArr, TLRPC.User user, boolean z, TL_phone.inviteToGroupCall invitetogroupcall) {
        this.d = sf5Var;
        this.b = j;
        this.e = deVarArr;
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
        kv7 kv7Var = this.d;
        switch (b) {
            case 0:
                sf5 sf5Var = (sf5) kv7Var;
                de[] deVarArr = (de[]) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                TL_phone.inviteToGroupCall invitetogroupcall = (TL_phone.inviteToGroupCall) tLObject2;
                long j = this.b;
                if (tLObject != null) {
                    ij7.s1(sf5Var.j1.a).Z3((TLRPC.Updates) tLObject, false);
                    bm.f3(new og7(sf5Var, j, deVarArr, user, (byte) 11));
                    return;
                }
                bm.f3(new du0(sf5Var, deVarArr, this.c, tL_error, j, invitetogroupcall));
                return;
            default:
                ij7 ij7Var = (ij7) kv7Var;
                i41 i41Var = (i41) obj2;
                e eVar = (e) obj;
                TLRPC.TL_channels_editBanned tL_channels_editBanned = (TLRPC.TL_channels_editBanned) tLObject2;
                if (tL_error == null) {
                    ij7Var.Z3((TLRPC.Updates) tLObject, false);
                    bm.g3(new fe7(ij7Var, this.b, (byte) 16), 1000L);
                    if (i41Var != null) {
                        bm.f3(i41Var);
                        return;
                    }
                    return;
                }
                bm.f3(new fh7(ij7Var, tL_error, eVar, tL_channels_editBanned, this.c, (byte) 0));
                return;
        }
    }

    public sc5(ij7 ij7Var, long j, i41 i41Var, e eVar, TLRPC.TL_channels_editBanned tL_channels_editBanned, boolean z) {
        this.d = ij7Var;
        this.b = j;
        this.e = i41Var;
        this.f = eVar;
        this.g = tL_channels_editBanned;
        this.c = z;
    }
}
