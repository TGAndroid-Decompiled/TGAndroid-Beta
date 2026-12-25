package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_channels_editBanned;
import org.telegram.tlgen.TLMethod_phone_inviteToGroupCall;
import org.telegram.ui.ActionBar.e;
public final class ui5 implements RequestDelegate {
    public final byte a = 1;
    public final long b;
    public final boolean c;
    public final r28 d;
    public final Object e;
    public final Object f;
    public final TLMethod g;

    public ui5(ul5 ul5Var, long j, ef[] efVarArr, TLRPC.User user, boolean z, TLMethod_phone_inviteToGroupCall tLMethod_phone_inviteToGroupCall) {
        this.d = ul5Var;
        this.b = j;
        this.e = efVarArr;
        this.f = user;
        this.c = z;
        this.g = tLMethod_phone_inviteToGroupCall;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        TLMethod tLMethod = this.g;
        Object obj = this.f;
        Object obj2 = this.e;
        r28 r28Var = this.d;
        switch (b) {
            case 0:
                ul5 ul5Var = (ul5) r28Var;
                ef[] efVarArr = (ef[]) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                TLMethod_phone_inviteToGroupCall tLMethod_phone_inviteToGroupCall = (TLMethod_phone_inviteToGroupCall) tLMethod;
                long j = this.b;
                if (tLObject != null) {
                    cq7.w1(ul5Var.m1.a).e4((TLRPC.Updates) tLObject, false);
                    cn.g3(new bn7(ul5Var, j, efVarArr, user, (byte) 11));
                    return;
                }
                cn.g3(new qv0(ul5Var, efVarArr, this.c, tL_error, j, tLMethod_phone_inviteToGroupCall));
                return;
            default:
                cq7 cq7Var = (cq7) r28Var;
                f31 f31Var = (f31) obj2;
                e eVar = (e) obj;
                TLMethod_channels_editBanned tLMethod_channels_editBanned = (TLMethod_channels_editBanned) tLMethod;
                if (tL_error == null) {
                    cq7Var.e4((TLRPC.Updates) tLObject, false);
                    cn.h3(new xk7(cq7Var, this.b, (byte) 17), 1000L);
                    if (f31Var != null) {
                        cn.g3(f31Var);
                        return;
                    }
                    return;
                }
                cn.g3(new bo7(cq7Var, tL_error, eVar, tLMethod_channels_editBanned, this.c, (byte) 0));
                return;
        }
    }

    public ui5(cq7 cq7Var, long j, f31 f31Var, e eVar, TLMethod_channels_editBanned tLMethod_channels_editBanned, boolean z) {
        this.d = cq7Var;
        this.b = j;
        this.e = f31Var;
        this.f = eVar;
        this.g = tLMethod_channels_editBanned;
        this.c = z;
    }
}
