package defpackage;

import android.text.TextUtils;
import android.widget.ImageView;
import org.json.JSONObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.b;
import org.telegram.ui.Wallet.c;
public final class mp1 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public mp1(e eVar, TLRPC.TL_error tL_error, d21 d21Var, ze zeVar) {
        this.a = (byte) 21;
        this.c = eVar;
        this.d = tL_error;
        this.b = d21Var;
        this.e = zeVar;
    }

    private final void a() {
        ((lm1) this.d).J0(((i15) this.c).a, (TLRPC.TL_premiumGiftOption) this.e, (String) this.b);
    }

    private final void b() {
        e eVar = (e) this.c;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
        d21 d21Var = (d21) this.b;
        ze zeVar = (ze) this.e;
        if (eVar != null && tL_error != null) {
            u41.b0(eVar).g0(tL_error, false);
        }
        if ((eVar instanceof yv1) && tL_error == null) {
            ((yv1) eVar).Tc();
        }
        d21Var.c(false);
        zeVar.dismiss();
    }

    private final void c() {
        TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) this.e;
        b bVar = (b) this.b;
        ((oa5) this.d).close();
        c.V("disable backup: fail!");
        wallettransaction.pending = false;
        wallettransaction.failed = true;
        bVar.l();
        bVar.j();
        bVar.h();
        ((c) this.c).g0();
    }

    private final void d() {
        ja5 ja5Var;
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
        d8f d8fVar = (d8f) cVar.q.remove(wallettransaction);
        if (d8fVar != null) {
            d8fVar.a(Boolean.FALSE);
        }
        if (nftitem != null && (ja5Var = cVar.o) != null) {
            ja5Var.i(wallettransaction);
        }
        bVar.l();
        bVar.j();
        bVar.h();
        cVar.g0();
    }

    private final void e() {
        byte[] bArr = (byte[]) this.c;
        aa5 aa5Var = (aa5) this.d;
        String str = (String) this.e;
        kc5 kc5Var = (kc5) this.b;
        if (bArr == null) {
            aa5Var.a(str);
        } else {
            kc5Var.a(bArr);
        }
    }

    private final void f() {
        String h;
        JSONObject jSONObject;
        sc5 sc5Var = (sc5) this.c;
        oa5 oa5Var = (oa5) this.d;
        pc5 pc5Var = (pc5) this.e;
        aa5 aa5Var = (aa5) this.b;
        try {
            jSONObject = WalletEngine2.signData(oa5Var, pc5Var.a, pc5Var.h, pc5Var.g, twh.c(pc5Var.k), sc5.n(pc5Var.a.manifest.url), sc5Var.f.getCurrentTime());
            h = null;
        } catch (Exception e) {
            h = sc5.h("sign data", e);
            jSONObject = null;
        }
        nm.h3(new jf7(sc5Var, pc5Var, oa5Var, aa5Var, jSONObject, h, (byte) 15));
    }

    private final void g() {
        ((sc5) this.c).l((ssc) this.d, (String) this.e, (z72) this.b);
    }

    private final void h() {
        byte[] bArr;
        sc5 sc5Var = (sc5) this.c;
        oc5 oc5Var = (oc5) this.d;
        en3 en3Var = (en3) this.e;
        ssc sscVar = (ssc) this.b;
        c cVar = sc5Var.b;
        String A = cVar.A();
        byte[] G = cVar.G();
        if (G == null) {
            bArr = null;
        } else {
            bArr = (byte[]) G.clone();
        }
        byte[] bArr2 = bArr;
        aa5 aa5Var = new aa5(oc5Var, en3Var, (byte) 4);
        if (A != null && bArr2 != null) {
            cVar.H(true, false, false, new pb5(sc5Var, aa5Var, sscVar, A, bArr2, oc5Var, (byte) 0));
        } else {
            aa5Var.a("Wallet is not ready");
        }
    }

    private final void i() {
        int i;
        boolean z;
        int i2;
        fd5 fd5Var = (fd5) this.c;
        v61 v61Var = (v61) this.d;
        int[] iArr = (int[]) this.e;
        v61 v61Var2 = (v61) this.b;
        boolean a = fd5Var.a();
        boolean z2 = false;
        if (iArr[0] == 2) {
            i = 2131742350;
        } else {
            i = 2131742611;
        }
        v61Var.setText(ki6.M0(i, null));
        if (!a && !fd5Var.d && ((i2 = iArr[0]) == 1 || i2 == 2)) {
            z = true;
        } else {
            z = false;
        }
        v61Var.setEnabled(z);
        if (!a && !fd5Var.d) {
            z2 = true;
        }
        v61Var2.setEnabled(z2);
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mp1.run():void");
    }

    public mp1(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = obj4;
    }

    public mp1(long[] jArr, boolean[] zArr, ImageView imageView, ImageView imageView2) {
        this.a = (byte) 1;
        this.c = jArr;
        this.b = zArr;
        this.d = imageView;
        this.e = imageView2;
    }
}
