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
public final class ep1 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public ep1(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    private final void a() {
        jq4 jq4Var = (jq4) this.b;
        TLObject tLObject = (TLObject) this.c;
        qic qicVar = (qic) this.e;
        int i = -1;
        jq4Var.q2 = -1;
        e eVar = jq4Var.n1;
        hi4.x0((TLRPC.TL_error) this.d, eVar, c41.b0(eVar));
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
            if (jq4Var.Q1 instanceof TL_chatlists.TL_chatlists_chatlistInvite) {
                eVar.getMessagesController().k3(true, new h71(jq4Var, qicVar, i, (byte) 2));
                return;
            }
            if (jq4Var.R1 != null) {
                eVar.getMessagesController().F(jq4Var.P1, true);
            }
            jq4Var.r2 = true;
            jq4Var.dismiss();
            qicVar.a(Integer.valueOf(i));
            return;
        }
        jq4Var.c2.a(false);
    }

    private final void b() {
        TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) this.d;
        b bVar = (b) this.e;
        ((n65) this.c).close();
        c.S("disable backup: fail!");
        wallettransaction.pending = false;
        wallettransaction.failed = true;
        bVar.l();
        bVar.j();
        bVar.h();
        ((c) this.b).d0();
    }

    private final void c() {
        i65 i65Var;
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
        qic qicVar = (qic) cVar.q.remove(wallettransaction);
        if (qicVar != null) {
            qicVar.a(Boolean.FALSE);
        }
        if (nftitem != null && (i65Var = cVar.o) != null) {
            i65Var.h(wallettransaction);
        }
        bVar.l();
        bVar.j();
        bVar.h();
        cVar.d0();
    }

    private final void d() {
        byte[] bArr = (byte[]) this.b;
        v65 v65Var = (v65) this.c;
        String str = (String) this.d;
        l85 l85Var = (l85) this.e;
        if (bArr == null) {
            v65Var.a(str);
        } else {
            l85Var.a(bArr);
        }
    }

    private final void e() {
        String h;
        JSONObject jSONObject;
        t85 t85Var = (t85) this.b;
        n65 n65Var = (n65) this.c;
        p85 p85Var = (p85) this.d;
        v65 v65Var = (v65) this.e;
        try {
            jSONObject = WalletEngine2.signData(n65Var, p85Var.a, p85Var.h, p85Var.g, new JSONObject(p85Var.k), t85.n(p85Var.a.manifest.url), t85Var.f.getCurrentTime());
            h = null;
        } catch (Exception e) {
            h = t85.h("sign data", e);
            jSONObject = null;
        }
        pl.e3(new yc7(t85Var, p85Var, n65Var, v65Var, jSONObject, h, (byte) 15));
    }

    private final void f() {
        ((t85) this.b).l((TL_wallet.tonConnectSession) this.c, (String) this.d, (b82) this.e);
    }

    private final void g() {
        byte[] bArr;
        t85 t85Var = (t85) this.b;
        o85 o85Var = (o85) this.c;
        xl3 xl3Var = (xl3) this.d;
        TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) this.e;
        c cVar = t85Var.b;
        String y = cVar.y();
        byte[] E = cVar.E();
        if (E == null) {
            bArr = null;
        } else {
            bArr = (byte[]) E.clone();
        }
        byte[] bArr2 = bArr;
        v65 v65Var = new v65(o85Var, xl3Var, (byte) 2);
        if (y != null && bArr2 != null) {
            cVar.F(true, false, false, new t75(t85Var, (Object) v65Var, (TLObject) tonconnectsession, y, bArr2, (Object) o85Var, (byte) 1));
        } else {
            v65Var.a("Wallet is not ready");
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ep1.run():void");
    }

    public ep1(Object obj, Object obj2, Object obj3, Object obj4, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = obj3;
        this.e = obj4;
    }
}
