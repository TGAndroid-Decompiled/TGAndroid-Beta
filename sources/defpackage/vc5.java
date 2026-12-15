package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.ui.ActionBar.e;
public final class vc5 implements RequestDelegate {
    public final byte a = 1;
    public final long b;
    public final boolean c;
    public final ov7 d;
    public final Object e;
    public final Object f;
    public final TLObject g;

    public vc5(vf5 vf5Var, long j, de[] deVarArr, TLRPC.User user, boolean z, TL_phone.inviteToGroupCall invitetogroupcall) {
        this.d = vf5Var;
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
        ov7 ov7Var = this.d;
        switch (b) {
            case 0:
                vf5 vf5Var = (vf5) ov7Var;
                de[] deVarArr = (de[]) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                TL_phone.inviteToGroupCall invitetogroupcall = (TL_phone.inviteToGroupCall) tLObject2;
                long j = this.b;
                if (tLObject != null) {
                    mj7.s1(vf5Var.j1.a).Z3((TLRPC.Updates) tLObject, false);
                    bm.f3(new sg7(vf5Var, j, deVarArr, user, (byte) 11));
                    return;
                }
                bm.f3(new du0(vf5Var, deVarArr, this.c, tL_error, j, invitetogroupcall));
                return;
            default:
                mj7 mj7Var = (mj7) ov7Var;
                i41 i41Var = (i41) obj2;
                e eVar = (e) obj;
                TLRPC.TL_channels_editBanned tL_channels_editBanned = (TLRPC.TL_channels_editBanned) tLObject2;
                if (tL_error == null) {
                    mj7Var.Z3((TLRPC.Updates) tLObject, false);
                    bm.g3(new je7(mj7Var, this.b, (byte) 16), 1000L);
                    if (i41Var != null) {
                        bm.f3(i41Var);
                        return;
                    }
                    return;
                }
                bm.f3(new jh7(mj7Var, tL_error, eVar, tL_channels_editBanned, this.c, (byte) 0));
                return;
        }
    }

    public vc5(mj7 mj7Var, long j, i41 i41Var, e eVar, TLRPC.TL_channels_editBanned tL_channels_editBanned, boolean z) {
        this.d = mj7Var;
        this.b = j;
        this.e = i41Var;
        this.f = eVar;
        this.g = tL_channels_editBanned;
        this.c = z;
    }
}
