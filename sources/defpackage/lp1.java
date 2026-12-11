package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.json.JSONObject;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.b;
import org.telegram.ui.Wallet.c;
public final class lp1 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public lp1(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    private final void a() {
        xq4 xq4Var = (xq4) this.b;
        TLObject tLObject = (TLObject) this.c;
        xkc xkcVar = (xkc) this.e;
        int i = -1;
        xq4Var.q2 = -1;
        e eVar = xq4Var.n1;
        yi4.y0((TLRPC.TL_error) this.d, eVar, m41.b0(eVar));
        int i2 = 0;
        if (tLObject != null) {
            if (tLObject instanceof TLRPC.Updates) {
                TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                ArrayList<TLRPC.Update> arrayList = updates.updates;
                if (arrayList.isEmpty()) {
                    TLRPC.Update update = updates.update;
                    if (update instanceof TL_update.TL_updateDialogFilter) {
                        i = ((TL_update.TL_updateDialogFilter) update).id;
                    }
                } else {
                    while (true) {
                        if (i2 >= arrayList.size()) {
                            break;
                        } else if (arrayList.get(i2) instanceof TL_update.TL_updateDialogFilter) {
                            i = ((TL_update.TL_updateDialogFilter) arrayList.get(i2)).id;
                            break;
                        } else {
                            i2++;
                        }
                    }
                }
            }
            if (xq4Var.Q1 instanceof TL_chatlists.TL_chatlists_chatlistInvite) {
                eVar.getMessagesController().k3(true, new r71(xq4Var, xkcVar, i, (byte) 2));
                return;
            }
            if (xq4Var.R1 != null) {
                eVar.getMessagesController().F(xq4Var.P1, true);
            }
            xq4Var.r2 = true;
            xq4Var.dismiss();
            xkcVar.a(Integer.valueOf(i));
            return;
        }
        xq4Var.c2.a(false);
    }

    private final void b() {
        e eVar = (e) this.b;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
        u11 u11Var = (u11) this.c;
        ce ceVar = (ce) this.e;
        if (eVar != null && tL_error != null) {
            m41.b0(eVar).g0(tL_error, false);
        }
        if ((eVar instanceof hw1) && tL_error == null) {
            ((hw1) eVar).Fc();
        }
        u11Var.c(false);
        ceVar.dismiss();
    }

    private final void c() {
        b85 b85Var;
        c cVar = (c) this.b;
        TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) this.c;
        TL_wallet.nftItem nftitem = (TL_wallet.nftItem) this.d;
        b bVar = (b) this.e;
        if (!wallettransaction.pending && !wallettransaction.failed && !TextUtils.isEmpty(wallettransaction.id)) {
            return;
        }
        wallettransaction.pending = false;
        wallettransaction.failed = true;
        cVar.r.remove(wallettransaction);
        xkc xkcVar = (xkc) cVar.q.remove(wallettransaction);
        if (xkcVar != null) {
            xkcVar.a(Boolean.FALSE);
        }
        if (nftitem != null && (b85Var = cVar.o) != null) {
            b85Var.h(wallettransaction);
        }
        bVar.l();
        bVar.j();
        bVar.h();
        cVar.d0();
    }

    private final void d() {
        byte[] bArr = (byte[]) this.b;
        t75 t75Var = (t75) this.c;
        String str = (String) this.d;
        da5 da5Var = (da5) this.e;
        if (bArr == null) {
            t75Var.a(str);
        } else {
            da5Var.a(bArr);
        }
    }

    private final void e() {
        String h;
        JSONObject jSONObject;
        la5 la5Var = (la5) this.b;
        g85 g85Var = (g85) this.c;
        ha5 ha5Var = (ha5) this.d;
        t75 t75Var = (t75) this.e;
        try {
            jSONObject = WalletEngine2.signData(g85Var, ha5Var.a, ha5Var.h, ha5Var.g, new JSONObject(ha5Var.k), la5.n(ha5Var.a.manifest.url), la5Var.f.getCurrentTime());
            h = null;
        } catch (Exception e) {
            h = la5.h("sign data", e);
            jSONObject = null;
        }
        am.f3(new ze7(la5Var, ha5Var, g85Var, t75Var, jSONObject, h, (byte) 15));
    }

    private final void f() {
        ((la5) this.b).l((TL_wallet.tonConnectSession) this.c, (String) this.d, (g82) this.e);
    }

    private final void g() {
        byte[] bArr;
        la5 la5Var = (la5) this.b;
        ga5 ga5Var = (ga5) this.c;
        fm3 fm3Var = (fm3) this.d;
        TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) this.e;
        c cVar = la5Var.b;
        String y = cVar.y();
        byte[] E = cVar.E();
        if (E == null) {
            bArr = null;
        } else {
            bArr = (byte[]) E.clone();
        }
        byte[] bArr2 = bArr;
        t75 t75Var = new t75(ga5Var, fm3Var, (byte) 3);
        if (y != null && bArr2 != null) {
            cVar.F(true, false, false, new l95(la5Var, (Object) t75Var, (TLObject) tonconnectsession, y, bArr2, (Object) ga5Var, (byte) 1));
        } else {
            t75Var.a("Wallet is not ready");
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lp1.run():void");
    }

    public lp1(Object obj, Object obj2, Object obj3, Object obj4, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = obj3;
        this.e = obj4;
    }
}
