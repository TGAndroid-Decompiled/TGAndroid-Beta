package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.ui.ActionBar.e;
public final class i95 implements RequestDelegate {
    public final byte a = 1;
    public final long b;
    public final boolean c;
    public final gr7 d;
    public final Object e;
    public final Object f;
    public final TLObject g;

    public i95(jc5 jc5Var, long j, hd[] hdVarArr, TLRPC.User user, boolean z, TL_phone.inviteToGroupCall invitetogroupcall) {
        this.d = jc5Var;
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
        gr7 gr7Var = this.d;
        switch (b) {
            case 0:
                jc5 jc5Var = (jc5) gr7Var;
                hd[] hdVarArr = (hd[]) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                TL_phone.inviteToGroupCall invitetogroupcall = (TL_phone.inviteToGroupCall) tLObject2;
                long j = this.b;
                if (tLObject != null) {
                    fg7.s1(jc5Var.j1.a).Y3((TLRPC.Updates) tLObject, false);
                    gl.d3(new md7(jc5Var, j, hdVarArr, user, (byte) 11));
                    return;
                }
                gl.d3(new gt0(jc5Var, hdVarArr, this.c, tL_error, j, invitetogroupcall));
                return;
            default:
                fg7 fg7Var = (fg7) gr7Var;
                l31 l31Var = (l31) obj2;
                e eVar = (e) obj;
                TLRPC.TL_channels_editBanned tL_channels_editBanned = (TLRPC.TL_channels_editBanned) tLObject2;
                if (tL_error == null) {
                    fg7Var.Y3((TLRPC.Updates) tLObject, false);
                    gl.e3(new db7(fg7Var, this.b, (byte) 17), 1000L);
                    if (l31Var != null) {
                        gl.d3(l31Var);
                        return;
                    }
                    return;
                }
                gl.d3(new ge7(fg7Var, tL_error, eVar, tL_channels_editBanned, this.c, (byte) 0));
                return;
        }
    }

    public i95(fg7 fg7Var, long j, l31 l31Var, e eVar, TLRPC.TL_channels_editBanned tL_channels_editBanned, boolean z) {
        this.d = fg7Var;
        this.b = j;
        this.e = l31Var;
        this.f = eVar;
        this.g = tL_channels_editBanned;
        this.c = z;
    }
}
