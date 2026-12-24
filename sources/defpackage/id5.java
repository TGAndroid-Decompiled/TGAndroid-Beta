package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_channels_editBanned;
import org.telegram.tlgen.TLMethod_phone_inviteToGroupCall;
import org.telegram.ui.ActionBar.e;
public final class id5 implements RequestDelegate {
    public final byte a = 0;
    public final long b;
    public final boolean c;
    public final tw7 d;
    public final Object e;
    public final Object f;
    public final TLMethod g;

    public id5(jg5 jg5Var, long j, de[] deVarArr, TLRPC.User user, boolean z, TLMethod_phone_inviteToGroupCall tLMethod_phone_inviteToGroupCall) {
        this.d = jg5Var;
        this.b = j;
        this.e = deVarArr;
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
        tw7 tw7Var = this.d;
        switch (b) {
            case 0:
                jg5 jg5Var = (jg5) tw7Var;
                de[] deVarArr = (de[]) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                TLMethod_phone_inviteToGroupCall tLMethod_phone_inviteToGroupCall = (TLMethod_phone_inviteToGroupCall) tLMethod;
                long j = this.b;
                if (tLObject != null) {
                    pk7.u1(jg5Var.j1.a).b4((TLRPC.Updates) tLObject, false);
                    bm.g3(new ph7(jg5Var, j, deVarArr, user, (byte) 11));
                    return;
                }
                bm.g3(new zt0(jg5Var, deVarArr, this.c, tL_error, j, tLMethod_phone_inviteToGroupCall));
                return;
            default:
                pk7 pk7Var = (pk7) tw7Var;
                f41 f41Var = (f41) obj2;
                e eVar = (e) obj;
                TLMethod_channels_editBanned tLMethod_channels_editBanned = (TLMethod_channels_editBanned) tLMethod;
                if (tL_error == null) {
                    pk7Var.b4((TLRPC.Updates) tLObject, false);
                    bm.h3(new mf7(pk7Var, this.b, (byte) 17), 1000L);
                    if (f41Var != null) {
                        bm.g3(f41Var);
                        return;
                    }
                    return;
                }
                bm.g3(new oi7(pk7Var, tL_error, eVar, tLMethod_channels_editBanned, this.c, (byte) 0));
                return;
        }
    }

    public id5(pk7 pk7Var, long j, f41 f41Var, e eVar, TLMethod_channels_editBanned tLMethod_channels_editBanned, boolean z) {
        this.d = pk7Var;
        this.b = j;
        this.e = f41Var;
        this.f = eVar;
        this.g = tLMethod_channels_editBanned;
        this.c = z;
    }
}
