package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Wallet.c;
public final class nf7 implements fkc {
    public final byte a = 1;
    public final boolean b;
    public final long c;
    public final ut7 d;
    public final Object e;
    public final Object f;

    public nf7(qh7 qh7Var, long j, e eVar, TLRPC.TL_messages_editChatDefaultBannedRights tL_messages_editChatDefaultBannedRights, boolean z) {
        this.d = qh7Var;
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
        ut7 ut7Var = this.d;
        switch (b) {
            case 0:
                qh7 qh7Var = (qh7) ut7Var;
                e eVar = (e) obj4;
                TLRPC.TL_messages_editChatDefaultBannedRights tL_messages_editChatDefaultBannedRights = (TLRPC.TL_messages_editChatDefaultBannedRights) obj3;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error == null) {
                    qh7Var.getClass();
                    ul.f3(new pc7(qh7Var, this.c, (byte) 20), 1000L);
                    return;
                }
                xj.c0(qh7Var.currentAccount, tL_error, eVar, tL_messages_editChatDefaultBannedRights, Boolean.valueOf(z));
                return;
            default:
                e2d e2dVar = (e2d) ut7Var;
                String str = (String) obj4;
                c cVar = (c) obj3;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                String str2 = (String) obj2;
                if (str2 != null) {
                    e2dVar.e0.setLoading(false);
                    h41.b0(e2dVar).f0(str2, false);
                    return;
                }
                wallettransaction.peer = c.h(e2dVar.f, e2dVar.h, e2dVar.n);
                wallettransaction.comment = str;
                wallettransaction.comment_encrypted = z;
                wallettransaction.date = e2dVar.getConnectionsManager().getCurrentTime();
                ul.v1(e2dVar.I);
                wyc.L0(e2dVar.getParentActivity(), e2dVar.getCurrentAccount(), wallettransaction, new w1d(e2dVar, cVar, this.c, (byte) 1), new u1d(e2dVar, (byte) 4), e2dVar.n0(), null, e2dVar.getResourceProvider());
                ul.f3(new s1d(e2dVar, (byte) 3), 1000L);
                return;
        }
    }

    public nf7(e2d e2dVar, String str, boolean z, c cVar, long j) {
        this.d = e2dVar;
        this.e = str;
        this.b = z;
        this.f = cVar;
        this.c = j;
    }
}
