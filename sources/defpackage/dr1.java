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
public final class dr1 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public dr1(e eVar, TLRPC.TL_error tL_error, l31 l31Var, ef efVar) {
        this.a = (byte) 21;
        this.c = eVar;
        this.d = tL_error;
        this.b = l31Var;
        this.e = efVar;
    }

    private final void a() {
        ((co1) this.d).N0(((o55) this.c).a, (TLRPC.TL_premiumGiftOption) this.e, (String) this.b);
    }

    private final void b() {
        e eVar = (e) this.c;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
        l31 l31Var = (l31) this.b;
        ef efVar = (ef) this.e;
        if (eVar != null && tL_error != null) {
            d61.b0(eVar).g0(tL_error, false);
        }
        if ((eVar instanceof yx1) && tL_error == null) {
            ((yx1) eVar).Pc();
        }
        l31Var.c(false);
        efVar.dismiss();
    }

    private final void c() {
        TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) this.e;
        b bVar = (b) this.b;
        ((ye5) this.d).close();
        c.V("disable backup: fail!");
        wallettransaction.pending = false;
        wallettransaction.failed = true;
        bVar.l();
        bVar.j();
        bVar.h();
        ((c) this.c).g0();
    }

    private final void d() {
        te5 te5Var;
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
        kyc kycVar = (kyc) cVar.q.remove(wallettransaction);
        if (kycVar != null) {
            kycVar.a(Boolean.FALSE);
        }
        if (nftitem != null && (te5Var = cVar.o) != null) {
            te5Var.i(wallettransaction);
        }
        bVar.l();
        bVar.j();
        bVar.h();
        cVar.g0();
    }

    private final void e() {
        String h;
        JSONObject jSONObject;
        fh5 fh5Var = (fh5) this.c;
        ye5 ye5Var = (ye5) this.d;
        bh5 bh5Var = (bh5) this.e;
        je5 je5Var = (je5) this.b;
        try {
            jSONObject = WalletEngine2.signData(ye5Var, bh5Var.a, bh5Var.h, bh5Var.g, new JSONObject(bh5Var.k), fh5.n(bh5Var.a.manifest.url), fh5Var.f.getCurrentTime());
            h = null;
        } catch (Exception e) {
            h = fh5.h("sign data", e);
            jSONObject = null;
        }
        cn.g3(new gm7(fh5Var, bh5Var, ye5Var, je5Var, jSONObject, h, (byte) 16));
    }

    private final void f() {
        ((fh5) this.c).l((TL_wallet.tonConnectSession) this.d, (String) this.e, (ga2) this.b);
    }

    private final void g() {
        byte[] bArr = (byte[]) this.c;
        je5 je5Var = (je5) this.d;
        String str = (String) this.e;
        xg5 xg5Var = (xg5) this.b;
        if (bArr == null) {
            je5Var.a(str);
        } else {
            xg5Var.a(bArr);
        }
    }

    private final void h() {
        byte[] bArr;
        fh5 fh5Var = (fh5) this.c;
        ah5 ah5Var = (ah5) this.d;
        lq3 lq3Var = (lq3) this.e;
        TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) this.b;
        c cVar = fh5Var.b;
        String A = cVar.A();
        byte[] G = cVar.G();
        if (G == null) {
            bArr = null;
        } else {
            bArr = (byte[]) G.clone();
        }
        byte[] bArr2 = bArr;
        je5 je5Var = new je5(ah5Var, lq3Var, (byte) 5);
        if (A != null && bArr2 != null) {
            cVar.H(true, false, false, new fg5(fh5Var, (Object) je5Var, (TLObject) tonconnectsession, A, bArr2, (Object) ah5Var, (byte) 1));
        } else {
            je5Var.a("Wallet is not ready");
        }
    }

    private final void i() {
        int i;
        boolean z;
        int i2;
        sh5 sh5Var = (sh5) this.c;
        f81 f81Var = (f81) this.d;
        int[] iArr = (int[]) this.e;
        f81 f81Var2 = (f81) this.b;
        boolean a = sh5Var.a();
        boolean z2 = false;
        if (iArr[0] == 2) {
            i = 2131742347;
        } else {
            i = 2131742608;
        }
        f81Var.setText(xo6.M0(i, null));
        if (!a && !sh5Var.d && ((i2 = iArr[0]) == 1 || i2 == 2)) {
            z = true;
        } else {
            z = false;
        }
        f81Var.setEnabled(z);
        if (!a && !sh5Var.d) {
            z2 = true;
        }
        f81Var2.setEnabled(z2);
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dr1.run():void");
    }

    public dr1(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = obj4;
    }

    public dr1(long[] jArr, boolean[] zArr, ImageView imageView, ImageView imageView2) {
        this.a = (byte) 1;
        this.c = jArr;
        this.b = zArr;
        this.d = imageView;
        this.e = imageView2;
    }
}
