package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Wallet.c;
public final class dh7 implements jmc {
    public final byte a = 0;
    public final boolean b;
    public final long c;
    public final kv7 d;
    public final Object e;
    public final Object f;

    public dh7(ij7 ij7Var, long j, e eVar, TLRPC.TL_messages_editChatDefaultBannedRights tL_messages_editChatDefaultBannedRights, boolean z) {
        this.d = ij7Var;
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
        kv7 kv7Var = this.d;
        switch (b) {
            case 0:
                ij7 ij7Var = (ij7) kv7Var;
                e eVar = (e) obj4;
                TLRPC.TL_messages_editChatDefaultBannedRights tL_messages_editChatDefaultBannedRights = (TLRPC.TL_messages_editChatDefaultBannedRights) obj3;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error == null) {
                    ij7Var.getClass();
                    bm.g3(new fe7(ij7Var, this.c, (byte) 20), 1000L);
                    return;
                }
                dk.c0(ij7Var.currentAccount, tL_error, eVar, tL_messages_editChatDefaultBannedRights, Boolean.valueOf(z));
                return;
            default:
                j4d j4dVar = (j4d) kv7Var;
                String str = (String) obj4;
                c cVar = (c) obj3;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                String str2 = (String) obj2;
                if (str2 != null) {
                    j4dVar.e0.setLoading(false);
                    m41.b0(j4dVar).f0(str2, false);
                    return;
                }
                wallettransaction.peer = c.h(j4dVar.f, j4dVar.h, j4dVar.n);
                wallettransaction.comment = str;
                wallettransaction.comment_encrypted = z;
                wallettransaction.date = j4dVar.getConnectionsManager().getCurrentTime();
                bm.w1(j4dVar.I);
                z0d.M0(j4dVar.getParentActivity(), j4dVar.getCurrentAccount(), wallettransaction, new b4d(j4dVar, cVar, this.c, (byte) 1), new z3d(j4dVar, (byte) 4), j4dVar.o0(), null, j4dVar.getResourceProvider());
                bm.g3(new x3d(j4dVar, (byte) 3), 1000L);
                return;
        }
    }

    public dh7(j4d j4dVar, String str, boolean z, c cVar, long j) {
        this.d = j4dVar;
        this.e = str;
        this.b = z;
        this.f = cVar;
        this.c = j;
    }
}
