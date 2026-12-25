package defpackage;

import android.text.TextUtils;
import android.widget.ImageView;
import org.json.JSONObject;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.b;
import org.telegram.ui.Wallet.c;
public final class br1 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public br1(e eVar, TLRPC.TL_error tL_error, j31 j31Var, ef efVar) {
        this.a = (byte) 21;
        this.c = eVar;
        this.d = tL_error;
        this.b = j31Var;
        this.e = efVar;
    }

    private final void a() {
        ((ao1) this.d).M0(((m55) this.c).a, (TLRPC.TL_premiumGiftOption) this.e, (String) this.b);
    }

    private final void b() {
        e eVar = (e) this.c;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
        j31 j31Var = (j31) this.b;
        ef efVar = (ef) this.e;
        if (eVar != null && tL_error != null) {
            b61.b0(eVar).g0(tL_error, false);
        }
        if ((eVar instanceof wx1) && tL_error == null) {
            ((wx1) eVar).Qc();
        }
        j31Var.c(false);
        efVar.dismiss();
    }

    private final void c() {
        TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) this.e;
        b bVar = (b) this.b;
        ((ue5) this.d).close();
        c.V("disable backup: fail!");
        wallettransaction.pending = false;
        wallettransaction.failed = true;
        bVar.l();
        bVar.j();
        bVar.h();
        ((c) this.c).g0();
    }

    private final void d() {
        pe5 pe5Var;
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
        cxc cxcVar = (cxc) cVar.q.remove(wallettransaction);
        if (cxcVar != null) {
            cxcVar.a(Boolean.FALSE);
        }
        if (nftitem != null && (pe5Var = cVar.o) != null) {
            pe5Var.i(wallettransaction);
        }
        bVar.l();
        bVar.j();
        bVar.h();
        cVar.g0();
    }

    private final void e() {
        String h;
        JSONObject jSONObject;
        bh5 bh5Var = (bh5) this.c;
        ue5 ue5Var = (ue5) this.d;
        xg5 xg5Var = (xg5) this.e;
        fe5 fe5Var = (fe5) this.b;
        try {
            jSONObject = WalletEngine2.signData(ue5Var, xg5Var.a, xg5Var.h, xg5Var.g, new JSONObject(xg5Var.k), bh5.n(xg5Var.a.manifest.url), bh5Var.f.getCurrentTime());
            h = null;
        } catch (Exception e) {
            h = bh5.h("sign data", e);
            jSONObject = null;
        }
        cn.g3(new ol7(bh5Var, xg5Var, ue5Var, fe5Var, jSONObject, h, (byte) 16));
    }

    private final void f() {
        ((bh5) this.c).l((TL_wallet.tonConnectSession) this.d, (String) this.e, (ea2) this.b);
    }

    private final void g() {
        byte[] bArr = (byte[]) this.c;
        fe5 fe5Var = (fe5) this.d;
        String str = (String) this.e;
        tg5 tg5Var = (tg5) this.b;
        if (bArr == null) {
            fe5Var.a(str);
        } else {
            tg5Var.a(bArr);
        }
    }

    private final void h() {
        byte[] bArr;
        bh5 bh5Var = (bh5) this.c;
        wg5 wg5Var = (wg5) this.d;
        jq3 jq3Var = (jq3) this.e;
        TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) this.b;
        c cVar = bh5Var.b;
        String A = cVar.A();
        byte[] G = cVar.G();
        if (G == null) {
            bArr = null;
        } else {
            bArr = (byte[]) G.clone();
        }
        byte[] bArr2 = bArr;
        fe5 fe5Var = new fe5(wg5Var, jq3Var, (byte) 5);
        if (A != null && bArr2 != null) {
            cVar.H(true, false, false, new bg5(bh5Var, (Object) fe5Var, (TLObject) tonconnectsession, A, bArr2, (Object) wg5Var, (byte) 1));
        } else {
            fe5Var.a("Wallet is not ready");
        }
    }

    private final void i() {
        int i;
        boolean z;
        int i2;
        oh5 oh5Var = (oh5) this.c;
        d81 d81Var = (d81) this.d;
        int[] iArr = (int[]) this.e;
        d81 d81Var2 = (d81) this.b;
        boolean a = oh5Var.a();
        boolean z2 = false;
        if (iArr[0] == 2) {
            i = 2131742350;
        } else {
            i = 2131742611;
        }
        d81Var.setText(uo6.M0(i, null));
        if (!a && !oh5Var.d && ((i2 = iArr[0]) == 1 || i2 == 2)) {
            z = true;
        } else {
            z = false;
        }
        d81Var.setEnabled(z);
        if (!a && !oh5Var.d) {
            z2 = true;
        }
        d81Var2.setEnabled(z2);
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.br1.run():void");
    }

    public br1(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = obj4;
    }

    public br1(long[] jArr, boolean[] zArr, ImageView imageView, ImageView imageView2) {
        this.a = (byte) 1;
        this.c = jArr;
        this.b = zArr;
        this.d = imageView;
        this.e = imageView2;
    }
}
