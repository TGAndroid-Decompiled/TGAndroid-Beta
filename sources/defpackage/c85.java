package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.ui.ActionBar.e;
public final class c85 implements RequestDelegate {
    public final byte a = 0;
    public final long b;
    public final boolean c;
    public final kp7 d;
    public final Object e;
    public final Object f;
    public final TLObject g;

    public c85(db5 db5Var, long j, ie[] ieVarArr, TLRPC.User user, boolean z, TL_phone.inviteToGroupCall invitetogroupcall) {
        this.d = db5Var;
        this.b = j;
        this.e = ieVarArr;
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
        kp7 kp7Var = this.d;
        switch (b) {
            case 0:
                db5 db5Var = (db5) kp7Var;
                ie[] ieVarArr = (ie[]) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                TL_phone.inviteToGroupCall invitetogroupcall = (TL_phone.inviteToGroupCall) tLObject2;
                long j = this.b;
                if (tLObject != null) {
                    ye7.t1(db5Var.n1.a).Z3((TLRPC.Updates) tLObject, false);
                    hm.c3(new gc7(db5Var, j, ieVarArr, user, (byte) 11));
                    return;
                }
                hm.c3(new vt0(db5Var, ieVarArr, this.c, tL_error, j, invitetogroupcall));
                return;
            default:
                ye7 ye7Var = (ye7) kp7Var;
                z31 z31Var = (z31) obj2;
                e eVar = (e) obj;
                TLRPC.TL_channels_editBanned tL_channels_editBanned = (TLRPC.TL_channels_editBanned) tLObject2;
                if (tL_error == null) {
                    ye7Var.Z3((TLRPC.Updates) tLObject, false);
                    hm.d3(new w97(ye7Var, this.b, (byte) 17), 1000L);
                    if (z31Var != null) {
                        hm.c3(z31Var);
                        return;
                    }
                    return;
                }
                hm.c3(new zc7(ye7Var, tL_error, eVar, tL_channels_editBanned, this.c, (byte) 0));
                return;
        }
    }

    public c85(ye7 ye7Var, long j, z31 z31Var, e eVar, TLRPC.TL_channels_editBanned tL_channels_editBanned, boolean z) {
        this.d = ye7Var;
        this.b = j;
        this.e = z31Var;
        this.f = eVar;
        this.g = tL_channels_editBanned;
        this.c = z;
    }
}
