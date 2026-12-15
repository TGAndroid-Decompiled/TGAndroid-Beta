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
        zmc zmcVar = (zmc) this.e;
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
                eVar.getMessagesController().k3(true, new u71(nr4Var, zmcVar, i, (byte) 2));
                return;
            }
            if (nr4Var.R1 != null) {
                eVar.getMessagesController().F(nr4Var.P1, true);
            }
            nr4Var.r2 = true;
            nr4Var.dismiss();
            zmcVar.a(Integer.valueOf(i));
            return;
        }
        nr4Var.c2.a(false);
    }

    private final void b() {
        TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) this.d;
        b bVar = (b) this.e;
        ((z85) this.c).close();
        c.S("disable backup: fail!");
        wallettransaction.pending = false;
        wallettransaction.failed = true;
        bVar.l();
        bVar.j();
        bVar.h();
        ((c) this.b).d0();
    }

    private final void c() {
        u85 u85Var;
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
        zmc zmcVar = (zmc) cVar.q.remove(wallettransaction);
        if (zmcVar != null) {
            zmcVar.a(Boolean.FALSE);
        }
        if (nftitem != null && (u85Var = cVar.o) != null) {
            u85Var.h(wallettransaction);
        }
        bVar.l();
        bVar.j();
        bVar.h();
        cVar.d0();
    }

    private final void d() {
        byte[] bArr = (byte[]) this.b;
        m85 m85Var = (m85) this.c;
        String str = (String) this.d;
        xa5 xa5Var = (xa5) this.e;
        if (bArr == null) {
            m85Var.a(str);
        } else {
            xa5Var.a(bArr);
        }
    }

    private final void e() {
        String h;
        JSONObject jSONObject;
        fb5 fb5Var = (fb5) this.b;
        z85 z85Var = (z85) this.c;
        bb5 bb5Var = (bb5) this.d;
        m85 m85Var = (m85) this.e;
        try {
            jSONObject = WalletEngine2.signData(z85Var, bb5Var.a, bb5Var.h, bb5Var.g, new JSONObject(bb5Var.k), fb5.n(bb5Var.a.manifest.url), fb5Var.f.getCurrentTime());
            h = null;
        } catch (Exception e) {
            h = fb5.h("sign data", e);
            jSONObject = null;
        }
        bm.f3(new ag7(fb5Var, bb5Var, z85Var, m85Var, jSONObject, h, (byte) 15));
    }

    private final void f() {
        ((fb5) this.b).l((TL_wallet.tonConnectSession) this.c, (String) this.d, (g82) this.e);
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
