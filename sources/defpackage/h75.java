package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.ui.ActionBar.e;
public final class h75 implements RequestDelegate {
    public final byte a = 1;
    public final long b;
    public final boolean c;
    public final ap7 d;
    public final Object e;
    public final Object f;
    public final TLObject g;

    public h75(ha5 ha5Var, long j, hd[] hdVarArr, TLRPC.User user, boolean z, TL_phone.inviteToGroupCall invitetogroupcall) {
        this.d = ha5Var;
        this.b = j;
        this.e = hdVarArr;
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
        ap7 ap7Var = this.d;
        switch (b) {
            case 0:
                ha5 ha5Var = (ha5) ap7Var;
                hd[] hdVarArr = (hd[]) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                TL_phone.inviteToGroupCall invitetogroupcall = (TL_phone.inviteToGroupCall) tLObject2;
                long j = this.b;
                if (tLObject != null) {
                    ce7.s1(ha5Var.n1.a).Y3((TLRPC.Updates) tLObject, false);
                    gl.d3(new jb7(ha5Var, j, hdVarArr, user, (byte) 11));
                    return;
                }
                gl.d3(new us0(ha5Var, hdVarArr, this.c, tL_error, j, invitetogroupcall));
                return;
            default:
                ce7 ce7Var = (ce7) ap7Var;
                a31 a31Var = (a31) obj2;
                e eVar = (e) obj;
                TLRPC.TL_channels_editBanned tL_channels_editBanned = (TLRPC.TL_channels_editBanned) tLObject2;
                if (tL_error == null) {
                    ce7Var.Y3((TLRPC.Updates) tLObject, false);
                    gl.e3(new a97(ce7Var, this.b, (byte) 17), 1000L);
                    if (a31Var != null) {
                        gl.d3(a31Var);
                        return;
                    }
                    return;
                }
                gl.d3(new dc7(ce7Var, tL_error, eVar, tL_channels_editBanned, this.c, (byte) 0));
                return;
        }
    }

    public h75(ce7 ce7Var, long j, a31 a31Var, e eVar, TLRPC.TL_channels_editBanned tL_channels_editBanned, boolean z) {
        this.d = ce7Var;
        this.b = j;
        this.e = a31Var;
        this.f = eVar;
        this.g = tL_channels_editBanned;
        this.c = z;
    }
}
