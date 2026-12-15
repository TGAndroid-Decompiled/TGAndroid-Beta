package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Wallet.c;
public final class hh7 implements smc {
    public final byte a = 0;
    public final boolean b;
    public final long c;
    public final ov7 d;
    public final Object e;
    public final Object f;

    public hh7(mj7 mj7Var, long j, e eVar, TLRPC.TL_messages_editChatDefaultBannedRights tL_messages_editChatDefaultBannedRights, boolean z) {
        this.d = mj7Var;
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
        ov7 ov7Var = this.d;
        switch (b) {
            case 0:
                mj7 mj7Var = (mj7) ov7Var;
                e eVar = (e) obj4;
                TLRPC.TL_messages_editChatDefaultBannedRights tL_messages_editChatDefaultBannedRights = (TLRPC.TL_messages_editChatDefaultBannedRights) obj3;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error == null) {
                    mj7Var.getClass();
                    bm.g3(new je7(mj7Var, this.c, (byte) 20), 1000L);
                    return;
                }
                dk.c0(mj7Var.currentAccount, tL_error, eVar, tL_messages_editChatDefaultBannedRights, Boolean.valueOf(z));
                return;
            default:
                v4d v4dVar = (v4d) ov7Var;
                String str = (String) obj4;
                c cVar = (c) obj3;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                String str2 = (String) obj2;
                if (str2 != null) {
                    v4dVar.e0.setLoading(false);
                    m41.b0(v4dVar).f0(str2, false);
                    return;
                }
                wallettransaction.peer = c.h(v4dVar.f, v4dVar.h, v4dVar.n);
                wallettransaction.comment = str;
                wallettransaction.comment_encrypted = z;
                wallettransaction.date = v4dVar.getConnectionsManager().getCurrentTime();
                bm.w1(v4dVar.I);
                k1d.M0(v4dVar.getParentActivity(), v4dVar.getCurrentAccount(), wallettransaction, new n4d(v4dVar, cVar, this.c, (byte) 1), new l4d(v4dVar, (byte) 4), v4dVar.o0(), null, v4dVar.getResourceProvider());
                bm.g3(new j4d(v4dVar, (byte) 3), 1000L);
                return;
        }
    }

    public hh7(v4d v4dVar, String str, boolean z, c cVar, long j) {
        this.d = v4dVar;
        this.e = str;
        this.b = z;
        this.f = cVar;
        this.c = j;
    }
}
