package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Wallet.c;
public final class cc7 implements zec {
    public final byte a = 0;
    public final boolean b;
    public final long c;
    public final ap7 d;
    public final Object e;
    public final Object f;

    public cc7(ce7 ce7Var, long j, e eVar, TLRPC.TL_messages_editChatDefaultBannedRights tL_messages_editChatDefaultBannedRights, boolean z) {
        this.d = ce7Var;
        this.c = j;
        this.e = eVar;
        this.f = tL_messages_editChatDefaultBannedRights;
        this.b = z;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        Object obj3 = this.f;
        boolean z = this.b;
        Object obj4 = this.e;
        ap7 ap7Var = this.d;
        switch (b) {
            case 0:
                ce7 ce7Var = (ce7) ap7Var;
                e eVar = (e) obj4;
                TLRPC.TL_messages_editChatDefaultBannedRights tL_messages_editChatDefaultBannedRights = (TLRPC.TL_messages_editChatDefaultBannedRights) obj3;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error == null) {
                    ce7Var.getClass();
                    gl.e3(new a97(ce7Var, this.c, (byte) 18), 1000L);
                    return;
                }
                ij.c0(ce7Var.currentAccount, tL_error, eVar, tL_messages_editChatDefaultBannedRights, Boolean.valueOf(z));
                return;
            default:
                zwc zwcVar = (zwc) ap7Var;
                String str = (String) obj4;
                c cVar = (c) obj3;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                String str2 = (String) obj2;
                if (str2 != null) {
                    zwcVar.e0.setLoading(false);
                    e31.b0(zwcVar).f0(str2, false);
                    return;
                }
                wallettransaction.peer = c.h(zwcVar.f, zwcVar.h, zwcVar.n);
                wallettransaction.comment = str;
                wallettransaction.comment_encrypted = z;
                wallettransaction.date = zwcVar.getConnectionsManager().getCurrentTime();
                gl.u1(zwcVar.I);
                otc.H0(zwcVar.getParentActivity(), zwcVar.getCurrentAccount(), wallettransaction, new pwc(zwcVar, cVar, this.c, (byte) 1), new nwc(zwcVar, (byte) 4), zwcVar.l0(), null, zwcVar.getResourceProvider());
                gl.e3(new lwc(zwcVar, (byte) 3), 1000L);
                return;
        }
    }

    public cc7(zwc zwcVar, String str, boolean z, c cVar, long j) {
        this.d = zwcVar;
        this.e = str;
        this.b = z;
        this.f = cVar;
        this.c = j;
    }
}
