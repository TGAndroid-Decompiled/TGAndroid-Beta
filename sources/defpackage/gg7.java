package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Wallet.c;
public final class gg7 implements qkc {
    public final byte a = 0;
    public final boolean b;
    public final long c;
    public final nu7 d;
    public final Object e;
    public final Object f;

    public gg7(li7 li7Var, long j, e eVar, TLRPC.TL_messages_editChatDefaultBannedRights tL_messages_editChatDefaultBannedRights, boolean z) {
        this.d = li7Var;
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
        nu7 nu7Var = this.d;
        switch (b) {
            case 0:
                li7 li7Var = (li7) nu7Var;
                e eVar = (e) obj4;
                TLRPC.TL_messages_editChatDefaultBannedRights tL_messages_editChatDefaultBannedRights = (TLRPC.TL_messages_editChatDefaultBannedRights) obj3;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error == null) {
                    li7Var.getClass();
                    am.g3(new id7(li7Var, this.c, (byte) 20), 1000L);
                    return;
                }
                ck.c0(li7Var.currentAccount, tL_error, eVar, tL_messages_editChatDefaultBannedRights, Boolean.valueOf(z));
                return;
            default:
                p2d p2dVar = (p2d) nu7Var;
                String str = (String) obj4;
                c cVar = (c) obj3;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                String str2 = (String) obj2;
                if (str2 != null) {
                    p2dVar.e0.setLoading(false);
                    m41.b0(p2dVar).f0(str2, false);
                    return;
                }
                wallettransaction.peer = c.h(p2dVar.f, p2dVar.h, p2dVar.n);
                wallettransaction.comment = str;
                wallettransaction.comment_encrypted = z;
                wallettransaction.date = p2dVar.getConnectionsManager().getCurrentTime();
                am.w1(p2dVar.I);
                hzc.M0(p2dVar.getParentActivity(), p2dVar.getCurrentAccount(), wallettransaction, new g2d(p2dVar, cVar, this.c, (byte) 1), new e2d(p2dVar, (byte) 4), p2dVar.o0(), null, p2dVar.getResourceProvider());
                am.g3(new c2d(p2dVar, (byte) 3), 1000L);
                return;
        }
    }

    public gg7(p2d p2dVar, String str, boolean z, c cVar, long j) {
        this.d = p2dVar;
        this.e = str;
        this.b = z;
        this.f = cVar;
        this.c = j;
    }
}
