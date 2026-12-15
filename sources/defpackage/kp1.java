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
public final class kp1 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public kp1(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    private final void a() {
        nr4 nr4Var = (nr4) this.b;
        TLObject tLObject = (TLObject) this.c;
        cnc cncVar = (cnc) this.e;
        int i = -1;
        nr4Var.q2 = -1;
        e eVar = nr4Var.n1;
        nj4.y0((TLRPC.TL_error) this.d, eVar, m41.b0(eVar));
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
            if (nr4Var.Q1 instanceof TL_chatlists.TL_chatlists_chatlistInvite) {
                eVar.getMessagesController().k3(true, new u71(nr4Var, cncVar, i, (byte) 2));
                return;
            }
            if (nr4Var.R1 != null) {
                eVar.getMessagesController().F(nr4Var.P1, true);
            }
            nr4Var.r2 = true;
            nr4Var.dismiss();
            cncVar.a(Integer.valueOf(i));
            return;
        }
        nr4Var.c2.a(false);
    }

    private final void b() {
        TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) this.d;
        b bVar = (b) this.e;
        ((b95) this.c).close();
        c.S("disable backup: fail!");
        wallettransaction.pending = false;
        wallettransaction.failed = true;
        bVar.l();
        bVar.j();
        bVar.h();
        ((c) this.b).d0();
    }

    private final void c() {
        w85 w85Var;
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
        cnc cncVar = (cnc) cVar.q.remove(wallettransaction);
        if (cncVar != null) {
            cncVar.a(Boolean.FALSE);
        }
        if (nftitem != null && (w85Var = cVar.o) != null) {
            w85Var.h(wallettransaction);
        }
        bVar.l();
        bVar.j();
        bVar.h();
        cVar.d0();
    }

    private final void d() {
        byte[] bArr = (byte[]) this.b;
        o85 o85Var = (o85) this.c;
        String str = (String) this.d;
        ab5 ab5Var = (ab5) this.e;
        if (bArr == null) {
            o85Var.a(str);
        } else {
            ab5Var.a(bArr);
        }
    }

    private final void e() {
        String h;
        JSONObject jSONObject;
        ib5 ib5Var = (ib5) this.b;
        b95 b95Var = (b95) this.c;
        eb5 eb5Var = (eb5) this.d;
        o85 o85Var = (o85) this.e;
        try {
            jSONObject = WalletEngine2.signData(b95Var, eb5Var.a, eb5Var.h, eb5Var.g, new JSONObject(eb5Var.k), ib5.n(eb5Var.a.manifest.url), ib5Var.f.getCurrentTime());
            h = null;
        } catch (Exception e) {
            h = ib5.h("sign data", e);
            jSONObject = null;
        }
        bm.f3(new cg7(ib5Var, eb5Var, b95Var, o85Var, jSONObject, h, (byte) 15));
    }

    private final void f() {
        ((ib5) this.b).l((TL_wallet.tonConnectSession) this.c, (String) this.d, (g82) this.e);
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kp1.run():void");
    }

    public kp1(Object obj, Object obj2, Object obj3, Object obj4, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = obj3;
        this.e = obj4;
    }
}
