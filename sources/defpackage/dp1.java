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
public final class dp1 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public dp1(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    private final void a() {
        rq4 rq4Var = (rq4) this.b;
        TLObject tLObject = (TLObject) this.c;
        fkc fkcVar = (fkc) this.e;
        int i = -1;
        rq4Var.q2 = -1;
        e eVar = rq4Var.n1;
        ri4.x0((TLRPC.TL_error) this.d, eVar, c41.b0(eVar));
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
            if (rq4Var.Q1 instanceof TL_chatlists.TL_chatlists_chatlistInvite) {
                eVar.getMessagesController().k3(true, new h71(rq4Var, fkcVar, i, (byte) 2));
                return;
            }
            if (rq4Var.R1 != null) {
                eVar.getMessagesController().F(rq4Var.P1, true);
            }
            rq4Var.r2 = true;
            rq4Var.dismiss();
            fkcVar.a(Integer.valueOf(i));
            return;
        }
        rq4Var.c2.a(false);
    }

    private final void b() {
        e eVar = (e) this.b;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
        k11 k11Var = (k11) this.c;
        qd qdVar = (qd) this.e;
        if (eVar != null && tL_error != null) {
            c41.b0(eVar).g0(tL_error, false);
        }
        if ((eVar instanceof bw1) && tL_error == null) {
            ((bw1) eVar).Dc();
        }
        k11Var.c(false);
        qdVar.dismiss();
    }

    private final void c() {
        q65 q65Var;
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
        fkc fkcVar = (fkc) cVar.q.remove(wallettransaction);
        if (fkcVar != null) {
            fkcVar.a(Boolean.FALSE);
        }
        if (nftitem != null && (q65Var = cVar.o) != null) {
            q65Var.h(wallettransaction);
        }
        bVar.l();
        bVar.j();
        bVar.h();
        cVar.d0();
    }

    private final void d() {
        byte[] bArr = (byte[]) this.b;
        d75 d75Var = (d75) this.c;
        String str = (String) this.d;
        t85 t85Var = (t85) this.e;
        if (bArr == null) {
            d75Var.a(str);
        } else {
            t85Var.a(bArr);
        }
    }

    private final void e() {
        String h;
        JSONObject jSONObject;
        b95 b95Var = (b95) this.b;
        v65 v65Var = (v65) this.c;
        x85 x85Var = (x85) this.d;
        d75 d75Var = (d75) this.e;
        try {
            jSONObject = WalletEngine2.signData(v65Var, x85Var.a, x85Var.h, x85Var.g, new JSONObject(x85Var.k), b95.n(x85Var.a.manifest.url), b95Var.f.getCurrentTime());
            h = null;
        } catch (Exception e) {
            h = b95.h("sign data", e);
            jSONObject = null;
        }
        pl.e3(new nd7(b95Var, x85Var, v65Var, d75Var, jSONObject, h, (byte) 15));
    }

    private final void f() {
        ((b95) this.b).l((TL_wallet.tonConnectSession) this.c, (String) this.d, (a82) this.e);
    }

    private final void g() {
        byte[] bArr;
        b95 b95Var = (b95) this.b;
        w85 w85Var = (w85) this.c;
        wl3 wl3Var = (wl3) this.d;
        TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) this.e;
        c cVar = b95Var.b;
        String y = cVar.y();
        byte[] E = cVar.E();
        if (E == null) {
            bArr = null;
        } else {
            bArr = (byte[]) E.clone();
        }
        byte[] bArr2 = bArr;
        d75 d75Var = new d75(w85Var, wl3Var, (byte) 2);
        if (y != null && bArr2 != null) {
            cVar.F(true, false, false, new b85(b95Var, (Object) d75Var, (TLObject) tonconnectsession, y, bArr2, (Object) w85Var, (byte) 1));
        } else {
            d75Var.a("Wallet is not ready");
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dp1.run():void");
    }

    public dp1(Object obj, Object obj2, Object obj3, Object obj4, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = obj3;
        this.e = obj4;
    }
}
