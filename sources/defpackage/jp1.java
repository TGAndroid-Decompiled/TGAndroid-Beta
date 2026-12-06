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
public final class jp1 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public jp1(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    private final void a() {
        tq4 tq4Var = (tq4) this.b;
        TLObject tLObject = (TLObject) this.c;
        mkc mkcVar = (mkc) this.e;
        int i = -1;
        tq4Var.q2 = -1;
        e eVar = tq4Var.n1;
        vi4.x0((TLRPC.TL_error) this.d, eVar, h41.b0(eVar));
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
            if (tq4Var.Q1 instanceof TL_chatlists.TL_chatlists_chatlistInvite) {
                eVar.getMessagesController().k3(true, new m71(tq4Var, mkcVar, i, (byte) 2));
                return;
            }
            if (tq4Var.R1 != null) {
                eVar.getMessagesController().F(tq4Var.P1, true);
            }
            tq4Var.r2 = true;
            tq4Var.dismiss();
            mkcVar.a(Integer.valueOf(i));
            return;
        }
        tq4Var.c2.a(false);
    }

    private final void b() {
        e eVar = (e) this.b;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
        p11 p11Var = (p11) this.c;
        wd wdVar = (wd) this.e;
        if (eVar != null && tL_error != null) {
            h41.b0(eVar).g0(tL_error, false);
        }
        if ((eVar instanceof gw1) && tL_error == null) {
            ((gw1) eVar).Ec();
        }
        p11Var.c(false);
        wdVar.dismiss();
    }

    private final void c() {
        w65 w65Var;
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
        mkc mkcVar = (mkc) cVar.q.remove(wallettransaction);
        if (mkcVar != null) {
            mkcVar.a(Boolean.FALSE);
        }
        if (nftitem != null && (w65Var = cVar.o) != null) {
            w65Var.h(wallettransaction);
        }
        bVar.l();
        bVar.j();
        bVar.h();
        cVar.d0();
    }

    private final void d() {
        byte[] bArr = (byte[]) this.b;
        j75 j75Var = (j75) this.c;
        String str = (String) this.d;
        z85 z85Var = (z85) this.e;
        if (bArr == null) {
            j75Var.a(str);
        } else {
            z85Var.a(bArr);
        }
    }

    private final void e() {
        String h;
        JSONObject jSONObject;
        h95 h95Var = (h95) this.b;
        b75 b75Var = (b75) this.c;
        d95 d95Var = (d95) this.d;
        j75 j75Var = (j75) this.e;
        try {
            jSONObject = WalletEngine2.signData(b75Var, d95Var.a, d95Var.h, d95Var.g, new JSONObject(d95Var.k), h95.n(d95Var.a.manifest.url), h95Var.f.getCurrentTime());
            h = null;
        } catch (Exception e) {
            h = h95.h("sign data", e);
            jSONObject = null;
        }
        ul.e3(new ge7(h95Var, d95Var, b75Var, j75Var, jSONObject, h, (byte) 15));
    }

    private final void f() {
        ((h95) this.b).l((TL_wallet.tonConnectSession) this.c, (String) this.d, (f82) this.e);
    }

    private final void g() {
        byte[] bArr;
        h95 h95Var = (h95) this.b;
        c95 c95Var = (c95) this.c;
        cm3 cm3Var = (cm3) this.d;
        TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) this.e;
        c cVar = h95Var.b;
        String y = cVar.y();
        byte[] E = cVar.E();
        if (E == null) {
            bArr = null;
        } else {
            bArr = (byte[]) E.clone();
        }
        byte[] bArr2 = bArr;
        j75 j75Var = new j75(c95Var, cm3Var, (byte) 2);
        if (y != null && bArr2 != null) {
            cVar.F(true, false, false, new h85(h95Var, (Object) j75Var, (TLObject) tonconnectsession, y, bArr2, (Object) c95Var, (byte) 1));
        } else {
            j75Var.a("Wallet is not ready");
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jp1.run():void");
    }

    public jp1(Object obj, Object obj2, Object obj3, Object obj4, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = obj3;
        this.e = obj4;
    }
}
