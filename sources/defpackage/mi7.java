package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Wallet.c;
public final class mi7 implements nbf {
    public final byte a = 1;
    public final boolean b;
    public final long c;
    public final ax7 d;
    public final Object e;
    public final Object f;

    public mi7(mk7 mk7Var, long j, e eVar, qzd qzdVar, boolean z) {
        this.d = mk7Var;
        this.c = j;
        this.e = eVar;
        this.f = qzdVar;
        this.b = z;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        Object obj3 = this.f;
        boolean z = this.b;
        Object obj4 = this.e;
        ax7 ax7Var = this.d;
        switch (b) {
            case 0:
                mk7 mk7Var = (mk7) ax7Var;
                e eVar = (e) obj4;
                qzd qzdVar = (qzd) obj3;
                y1d y1dVar = (y1d) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error == null) {
                    mk7Var.getClass();
                    nm.i3(new ki7(mk7Var, this.c, (byte) 20), 1000L);
                    return;
                }
                qk.c0(mk7Var.currentAccount, tL_error, eVar, qzdVar, Boolean.valueOf(z));
                return;
            default:
                gvf gvfVar = (gvf) ax7Var;
                String str = (String) obj4;
                c cVar = (c) obj3;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                String str2 = (String) obj2;
                if (str2 != null) {
                    gvfVar.h0.setLoading(false);
                    v41.b0(gvfVar).f0(str2, false);
                    return;
                }
                wallettransaction.peer = c.i(gvfVar.f, gvfVar.h, gvfVar.n);
                wallettransaction.comment = str;
                wallettransaction.comment_encrypted = z;
                wallettransaction.date = gvfVar.getConnectionsManager().getCurrentTime();
                nm.x1(gvfVar.L);
                wrf.V0(gvfVar.getParentActivity(), gvfVar.getCurrentAccount(), wallettransaction, new yuf(gvfVar, cVar, this.c, (byte) 1), new wuf(gvfVar, (byte) 4), gvfVar.v0(), null, gvfVar.getResourceProvider());
                nm.i3(new uuf(gvfVar, (byte) 3), 1000L);
                return;
        }
    }

    public mi7(gvf gvfVar, String str, boolean z, c cVar, long j) {
        this.d = gvfVar;
        this.e = str;
        this.b = z;
        this.f = cVar;
        this.c = j;
    }
}
