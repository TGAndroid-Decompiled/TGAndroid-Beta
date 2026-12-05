package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Wallet.c;
public final class jf7 implements yjc {
    public final byte a = 0;
    public final boolean b;
    public final long c;
    public final nt7 d;
    public final Object e;
    public final Object f;

    public jf7(kh7 kh7Var, long j, e eVar, TLRPC.TL_messages_editChatDefaultBannedRights tL_messages_editChatDefaultBannedRights, boolean z) {
        this.d = kh7Var;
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
        nt7 nt7Var = this.d;
        switch (b) {
            case 0:
                kh7 kh7Var = (kh7) nt7Var;
                e eVar = (e) obj4;
                TLRPC.TL_messages_editChatDefaultBannedRights tL_messages_editChatDefaultBannedRights = (TLRPC.TL_messages_editChatDefaultBannedRights) obj3;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error == null) {
                    kh7Var.getClass();
                    pl.f3(new hc7(kh7Var, this.c, (byte) 19), 1000L);
                    return;
                }
                rj.c0(kh7Var.currentAccount, tL_error, eVar, tL_messages_editChatDefaultBannedRights, Boolean.valueOf(z));
                return;
            default:
                x1d x1dVar = (x1d) nt7Var;
                String str = (String) obj4;
                c cVar = (c) obj3;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                String str2 = (String) obj2;
                if (str2 != null) {
                    x1dVar.e0.setLoading(false);
                    c41.b0(x1dVar).f0(str2, false);
                    return;
                }
                wallettransaction.peer = c.h(x1dVar.f, x1dVar.h, x1dVar.n);
                wallettransaction.comment = str;
                wallettransaction.comment_encrypted = z;
                wallettransaction.date = x1dVar.getConnectionsManager().getCurrentTime();
                pl.v1(x1dVar.I);
                pyc.L0(x1dVar.getParentActivity(), x1dVar.getCurrentAccount(), wallettransaction, new p1d(x1dVar, cVar, this.c, (byte) 1), new n1d(x1dVar, (byte) 4), x1dVar.n0(), null, x1dVar.getResourceProvider());
                pl.f3(new l1d(x1dVar, (byte) 3), 1000L);
                return;
        }
    }

    public jf7(x1d x1dVar, String str, boolean z, c cVar, long j) {
        this.d = x1dVar;
        this.e = str;
        this.b = z;
        this.f = cVar;
        this.c = j;
    }
}
