package defpackage;

import android.text.TextUtils;
import java.io.Serializable;
import org.json.JSONObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.b;
import org.telegram.ui.Wallet.c;
public final class eq1 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public eq1(e eVar, TLRPC.TL_error tL_error, k21 k21Var, ee eeVar) {
        this.a = (byte) 23;
        this.c = eVar;
        this.d = tL_error;
        this.b = k21Var;
        this.e = eeVar;
    }

    private final void a() {
        e eVar = (e) this.c;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
        k21 k21Var = (k21) this.b;
        ee eeVar = (ee) this.e;
        if (eVar != null && tL_error != null) {
            d51.b0(eVar).g0(tL_error, false);
        }
        if ((eVar instanceof zw1) && tL_error == null) {
            ((zw1) eVar).Jc();
        }
        k21Var.c(false);
        eeVar.dismiss();
    }

    private final void b() {
        TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) this.e;
        b bVar = (b) this.b;
        ((pd5) this.d).close();
        c.S("disable backup: fail!");
        wallettransaction.pending = false;
        wallettransaction.failed = true;
        bVar.l();
        bVar.j();
        bVar.h();
        ((c) this.c).d0();
    }

    private final void c() {
        kd5 kd5Var;
        c cVar = (c) this.c;
        TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) this.d;
        TL_wallet.nftItem nftitem = (TL_wallet.nftItem) this.e;
        b bVar = (b) this.b;
        if (!wallettransaction.pending && !wallettransaction.failed && !TextUtils.isEmpty(wallettransaction.id)) {
            return;
        }
        wallettransaction.pending = false;
        wallettransaction.failed = true;
        cVar.r.remove(wallettransaction);
        yvc yvcVar = (yvc) cVar.q.remove(wallettransaction);
        if (yvcVar != null) {
            yvcVar.a(Boolean.FALSE);
        }
        if (nftitem != null && (kd5Var = cVar.o) != null) {
            kd5Var.h(wallettransaction);
        }
        bVar.l();
        bVar.j();
        bVar.h();
        cVar.d0();
    }

    private final void d() {
        byte[] bArr = (byte[]) this.c;
        cd5 cd5Var = (cd5) this.d;
        String str = (String) this.e;
        of5 of5Var = (of5) this.b;
        if (bArr == null) {
            cd5Var.a(str);
        } else {
            of5Var.a(bArr);
        }
    }

    private final void e() {
        String h;
        JSONObject jSONObject;
        wf5 wf5Var = (wf5) this.c;
        pd5 pd5Var = (pd5) this.d;
        sf5 sf5Var = (sf5) this.e;
        cd5 cd5Var = (cd5) this.b;
        try {
            jSONObject = WalletEngine2.signData(pd5Var, sf5Var.a, sf5Var.h, sf5Var.g, new JSONObject(sf5Var.k), wf5.n(sf5Var.a.manifest.url), wf5Var.f.getCurrentTime());
            h = null;
        } catch (Exception e) {
            h = wf5.h("sign data", e);
            jSONObject = null;
        }
        cm.f3(new rl7(wf5Var, sf5Var, pd5Var, cd5Var, jSONObject, h, (byte) 15));
    }

    private final void f() {
        ((wf5) this.c).l((TL_wallet.tonConnectSession) this.d, (String) this.e, (j92) this.b);
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eq1.run():void");
    }

    public eq1(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = obj4;
    }

    public eq1(Serializable serializable, boolean[] zArr, Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = serializable;
        this.b = zArr;
        this.d = obj;
        this.e = obj2;
    }
}
