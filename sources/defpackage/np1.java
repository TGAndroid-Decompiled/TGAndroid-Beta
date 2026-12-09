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
public final class np1 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public np1(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    private final void a() {
        zq4 zq4Var = (zq4) this.b;
        TLObject tLObject = (TLObject) this.c;
        glc glcVar = (glc) this.e;
        int i = -1;
        zq4Var.q2 = -1;
        e eVar = zq4Var.n1;
        zi4.x0((TLRPC.TL_error) this.d, eVar, m41.b0(eVar));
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
            if (zq4Var.Q1 instanceof TL_chatlists.TL_chatlists_chatlistInvite) {
                eVar.getMessagesController().k3(true, new r71(zq4Var, glcVar, i, (byte) 2));
                return;
            }
            if (zq4Var.R1 != null) {
                eVar.getMessagesController().F(zq4Var.P1, true);
            }
            zq4Var.r2 = true;
            zq4Var.dismiss();
            glcVar.a(Integer.valueOf(i));
            return;
        }
        zq4Var.c2.a(false);
    }

    private final void b() {
        e eVar = (e) this.b;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
        u11 u11Var = (u11) this.c;
        de deVar = (de) this.e;
        if (eVar != null && tL_error != null) {
            m41.b0(eVar).g0(tL_error, false);
        }
        if ((eVar instanceof kw1) && tL_error == null) {
            ((kw1) eVar).Ec();
        }
        u11Var.c(false);
        deVar.dismiss();
    }

    private final void c() {
        c85 c85Var;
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
        glc glcVar = (glc) cVar.q.remove(wallettransaction);
        if (glcVar != null) {
            glcVar.a(Boolean.FALSE);
        }
        if (nftitem != null && (c85Var = cVar.o) != null) {
            c85Var.h(wallettransaction);
        }
        bVar.l();
        bVar.j();
        bVar.h();
        cVar.d0();
    }

    private final void d() {
        byte[] bArr = (byte[]) this.b;
        u75 u75Var = (u75) this.c;
        String str = (String) this.d;
        ea5 ea5Var = (ea5) this.e;
        if (bArr == null) {
            u75Var.a(str);
        } else {
            ea5Var.a(bArr);
        }
    }

    private final void e() {
        String h;
        JSONObject jSONObject;
        ma5 ma5Var = (ma5) this.b;
        h85 h85Var = (h85) this.c;
        ia5 ia5Var = (ia5) this.d;
        u75 u75Var = (u75) this.e;
        try {
            jSONObject = WalletEngine2.signData(h85Var, ia5Var.a, ia5Var.h, ia5Var.g, new JSONObject(ia5Var.k), ma5.n(ia5Var.a.manifest.url), ma5Var.f.getCurrentTime());
            h = null;
        } catch (Exception e) {
            h = ma5.h("sign data", e);
            jSONObject = null;
        }
        bm.f3(new lf7(ma5Var, ia5Var, h85Var, u75Var, jSONObject, h, (byte) 15));
    }

    private final void f() {
        ((ma5) this.b).l((TL_wallet.tonConnectSession) this.c, (String) this.d, (j82) this.e);
    }

    private final void g() {
        byte[] bArr;
        ma5 ma5Var = (ma5) this.b;
        ha5 ha5Var = (ha5) this.c;
        gm3 gm3Var = (gm3) this.d;
        TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) this.e;
        c cVar = ma5Var.b;
        String y = cVar.y();
        byte[] E = cVar.E();
        if (E == null) {
            bArr = null;
        } else {
            bArr = (byte[]) E.clone();
        }
        byte[] bArr2 = bArr;
        u75 u75Var = new u75(ha5Var, gm3Var, (byte) 3);
        if (y != null && bArr2 != null) {
            cVar.F(true, false, false, new m95(ma5Var, (Object) u75Var, (TLObject) tonconnectsession, y, bArr2, (Object) ha5Var, (byte) 1));
        } else {
            u75Var.a("Wallet is not ready");
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.np1.run():void");
    }

    public np1(Object obj, Object obj2, Object obj3, Object obj4, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = obj3;
        this.e = obj4;
    }
}
