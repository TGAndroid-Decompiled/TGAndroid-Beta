package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Wallet.c;
public final class ed7 implements ggc {
    public final byte a = 0;
    public final boolean b;
    public final long c;
    public final hq7 d;
    public final Object e;
    public final Object f;

    public ed7(ef7 ef7Var, long j, e eVar, TLRPC.TL_messages_editChatDefaultBannedRights tL_messages_editChatDefaultBannedRights, boolean z) {
        this.d = ef7Var;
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
        hq7 hq7Var = this.d;
        switch (b) {
            case 0:
                ef7 ef7Var = (ef7) hq7Var;
                e eVar = (e) obj4;
                TLRPC.TL_messages_editChatDefaultBannedRights tL_messages_editChatDefaultBannedRights = (TLRPC.TL_messages_editChatDefaultBannedRights) obj3;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error == null) {
                    ef7Var.getClass();
                    hl.e3(new ca7(ef7Var, this.c, (byte) 18), 1000L);
                    return;
                }
                jj.c0(ef7Var.currentAccount, tL_error, eVar, tL_messages_editChatDefaultBannedRights, Boolean.valueOf(z));
                return;
            default:
                kyc kycVar = (kyc) hq7Var;
                String str = (String) obj4;
                c cVar = (c) obj3;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                String str2 = (String) obj2;
                if (str2 != null) {
                    kycVar.e0.setLoading(false);
                    e31.b0(kycVar).f0(str2, false);
                    return;
                }
                wallettransaction.peer = c.h(kycVar.f, kycVar.h, kycVar.n);
                wallettransaction.comment = str;
                wallettransaction.comment_encrypted = z;
                wallettransaction.date = kycVar.getConnectionsManager().getCurrentTime();
                hl.u1(kycVar.I);
                zuc.K0(kycVar.getParentActivity(), kycVar.getCurrentAccount(), wallettransaction, new ayc(kycVar, cVar, this.c, (byte) 1), new yxc(kycVar, (byte) 4), kycVar.m0(), null, kycVar.getResourceProvider());
                hl.e3(new wxc(kycVar, (byte) 3), 1000L);
                return;
        }
    }

    public ed7(kyc kycVar, String str, boolean z, c cVar, long j) {
        this.d = kycVar;
        this.e = str;
        this.b = z;
        this.f = cVar;
        this.c = j;
    }
}
