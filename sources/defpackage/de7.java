package defpackage;

import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Wallet.c;
public final class de7 implements rjf {
    public final byte a = 1;
    public final boolean b;
    public final long c;
    public final ss7 d;
    public final Object e;
    public final Object f;

    public de7(gg7 gg7Var, long j, e eVar, r8e r8eVar, boolean z) {
        this.d = gg7Var;
        this.c = j;
        this.e = eVar;
        this.f = r8eVar;
        this.b = z;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        Object obj3 = this.f;
        boolean z = this.b;
        Object obj4 = this.e;
        ss7 ss7Var = this.d;
        switch (b) {
            case 0:
                gg7 gg7Var = (gg7) ss7Var;
                e eVar = (e) obj4;
                r8e r8eVar = (r8e) obj3;
                g8d g8dVar = (g8d) obj;
                jxb jxbVar = (jxb) obj2;
                if (jxbVar == null) {
                    gg7Var.getClass();
                    pm.i3(new ce7(gg7Var, this.c, (byte) 21), 1000L);
                    return;
                }
                sk.c0(gg7Var.currentAccount, jxbVar, eVar, r8eVar, Boolean.valueOf(z));
                return;
            default:
                e3g e3gVar = (e3g) ss7Var;
                String str = (String) obj4;
                c cVar = (c) obj3;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                String str2 = (String) obj2;
                if (str2 != null) {
                    e3gVar.h0.setLoading(false);
                    j41.b0(e3gVar).g0(str2, false);
                    return;
                }
                wallettransaction.peer = c.i(e3gVar.f, e3gVar.h, e3gVar.n);
                wallettransaction.comment = str;
                wallettransaction.comment_encrypted = z;
                wallettransaction.date = e3gVar.getConnectionsManager().getCurrentTime();
                pm.x1(e3gVar.L);
                wzf.V0(e3gVar.getParentActivity(), e3gVar.getCurrentAccount(), wallettransaction, new w2g(e3gVar, cVar, this.c, (byte) 1), new u2g(e3gVar, (byte) 4), e3gVar.u0(), null, e3gVar.getResourceProvider());
                pm.i3(new s2g(e3gVar, (byte) 3), 1000L);
                return;
        }
    }

    public de7(e3g e3gVar, String str, boolean z, c cVar, long j) {
        this.d = e3gVar;
        this.e = str;
        this.b = z;
        this.f = cVar;
        this.c = j;
    }
}
