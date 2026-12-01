package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Wallet.c;
public final class fe7 implements ihc {
    public final byte a = 0;
    public final boolean b;
    public final long c;
    public final gr7 d;
    public final Object e;
    public final Object f;

    public fe7(fg7 fg7Var, long j, e eVar, TLRPC.TL_messages_editChatDefaultBannedRights tL_messages_editChatDefaultBannedRights, boolean z) {
        this.d = fg7Var;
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
        gr7 gr7Var = this.d;
        switch (b) {
            case 0:
                fg7 fg7Var = (fg7) gr7Var;
                e eVar = (e) obj4;
                TLRPC.TL_messages_editChatDefaultBannedRights tL_messages_editChatDefaultBannedRights = (TLRPC.TL_messages_editChatDefaultBannedRights) obj3;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error == null) {
                    fg7Var.getClass();
                    gl.e3(new db7(fg7Var, this.c, (byte) 18), 1000L);
                    return;
                }
                ij.c0(fg7Var.currentAccount, tL_error, eVar, tL_messages_editChatDefaultBannedRights, Boolean.valueOf(z));
                return;
            default:
                kzc kzcVar = (kzc) gr7Var;
                String str = (String) obj4;
                c cVar = (c) obj3;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                String str2 = (String) obj2;
                if (str2 != null) {
                    kzcVar.e0.setLoading(false);
                    p31.b0(kzcVar).f0(str2, false);
                    return;
                }
                wallettransaction.peer = c.h(kzcVar.f, kzcVar.h, kzcVar.n);
                wallettransaction.comment = str;
                wallettransaction.comment_encrypted = z;
                wallettransaction.date = kzcVar.getConnectionsManager().getCurrentTime();
                gl.u1(kzcVar.I);
                zvc.K0(kzcVar.getParentActivity(), kzcVar.getCurrentAccount(), wallettransaction, new bzc(kzcVar, cVar, this.c, (byte) 1), new zyc(kzcVar, (byte) 4), kzcVar.m0(), null, kzcVar.getResourceProvider());
                gl.e3(new xyc(kzcVar, (byte) 3), 1000L);
                return;
        }
    }

    public fe7(kzc kzcVar, String str, boolean z, c cVar, long j) {
        this.d = kzcVar;
        this.e = str;
        this.b = z;
        this.f = cVar;
        this.c = j;
    }
}
