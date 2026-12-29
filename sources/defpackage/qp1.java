package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.json.JSONObject;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.b;
import org.telegram.ui.Wallet.c;
public final class qp1 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public qp1(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    private final void a() {
        js4 js4Var = (js4) this.b;
        TLObject tLObject = (TLObject) this.c;
        ubf ubfVar = (ubf) this.e;
        int i = -1;
        js4Var.t2 = -1;
        e eVar = js4Var.q1;
        ik4.F0((TLRPC.TL_error) this.d, eVar, v41.b0(eVar));
        int i2 = 0;
        if (tLObject != null) {
            if (tLObject instanceof y1d) {
                y1d y1dVar = (y1d) tLObject;
                ArrayList<rvc> arrayList = y1dVar.updates;
                if (arrayList.isEmpty()) {
                    rvc rvcVar = y1dVar.update;
                    if (rvcVar instanceof gxc) {
                        i = ((gxc) rvcVar).id;
                    }
                } else {
                    while (true) {
                        if (i2 >= arrayList.size()) {
                            break;
                        } else if (arrayList.get(i2) instanceof gxc) {
                            i = ((gxc) arrayList.get(i2)).id;
                            break;
                        } else {
                            i2++;
                        }
                    }
                }
            }
            if (js4Var.T1 instanceof o9d) {
                eVar.getMessagesController().n3(true, new b81(js4Var, ubfVar, i, (byte) 2));
                return;
            }
            if (js4Var.U1 != null) {
                eVar.getMessagesController().F(js4Var.S1, true);
            }
            js4Var.u2 = true;
            js4Var.dismiss();
            ubfVar.a(Integer.valueOf(i));
            return;
        }
        js4Var.f2.a(false);
    }

    private final void b() {
        e eVar = (e) this.b;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
        e21 e21Var = (e21) this.c;
        ze zeVar = (ze) this.e;
        if (eVar != null && tL_error != null) {
            v41.b0(eVar).g0(tL_error, false);
        }
        if ((eVar instanceof yv1) && tL_error == null) {
            ((yv1) eVar).Vc();
        }
        e21Var.c(false);
        zeVar.dismiss();
    }

    private final void c() {
        ka5 ka5Var;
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
        ubf ubfVar = (ubf) cVar.q.remove(wallettransaction);
        if (ubfVar != null) {
            ubfVar.a(Boolean.FALSE);
        }
        if (nftitem != null && (ka5Var = cVar.o) != null) {
            ka5Var.i(wallettransaction);
        }
        bVar.l();
        bVar.j();
        bVar.h();
        cVar.g0();
    }

    private final void d() {
        byte[] bArr = (byte[]) this.b;
        ca5 ca5Var = (ca5) this.c;
        String str = (String) this.d;
        mc5 mc5Var = (mc5) this.e;
        if (bArr == null) {
            ca5Var.a(str);
        } else {
            mc5Var.a(bArr);
        }
    }

    private final void e() {
        String h;
        JSONObject jSONObject;
        uc5 uc5Var = (uc5) this.b;
        pa5 pa5Var = (pa5) this.c;
        rc5 rc5Var = (rc5) this.d;
        ca5 ca5Var = (ca5) this.e;
        try {
            jSONObject = WalletEngine2.signData(pa5Var, rc5Var.a, rc5Var.h, rc5Var.g, j0i.c(rc5Var.k), uc5.n(rc5Var.a.manifest.url), uc5Var.f.getCurrentTime());
            h = null;
        } catch (Exception e) {
            h = uc5.h("sign data", e);
            jSONObject = null;
        }
        nm.h3(new qg7(uc5Var, rc5Var, pa5Var, ca5Var, jSONObject, h, (byte) 15));
    }

    private final void f() {
        ((uc5) this.b).l((lvc) this.c, (String) this.d, (a82) this.e);
    }

    private final void g() {
        byte[] bArr;
        uc5 uc5Var = (uc5) this.b;
        qc5 qc5Var = (qc5) this.c;
        fn3 fn3Var = (fn3) this.d;
        lvc lvcVar = (lvc) this.e;
        c cVar = uc5Var.b;
        String A = cVar.A();
        byte[] G = cVar.G();
        if (G == null) {
            bArr = null;
        } else {
            bArr = (byte[]) G.clone();
        }
        byte[] bArr2 = bArr;
        ca5 ca5Var = new ca5(qc5Var, fn3Var, (byte) 3);
        if (A != null && bArr2 != null) {
            cVar.H(true, false, false, new rb5(uc5Var, ca5Var, lvcVar, A, bArr2, qc5Var, (byte) 0));
        } else {
            ca5Var.a("Wallet is not ready");
        }
    }

    private final void h() {
        int i;
        boolean z;
        int i2;
        hd5 hd5Var = (hd5) this.b;
        w61 w61Var = (w61) this.c;
        int[] iArr = (int[]) this.d;
        w61 w61Var2 = (w61) this.e;
        boolean a = hd5Var.a();
        boolean z2 = false;
        if (iArr[0] == 2) {
            i = 2131742315;
        } else {
            i = 2131742576;
        }
        w61Var.setText(fj6.M0(i, null));
        if (!a && !hd5Var.d && ((i2 = iArr[0]) == 1 || i2 == 2)) {
            z = true;
        } else {
            z = false;
        }
        w61Var.setEnabled(z);
        if (!a && !hd5Var.d) {
            z2 = true;
        }
        w61Var2.setEnabled(z2);
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qp1.run():void");
    }

    public qp1(Object obj, Object obj2, Object obj3, Object obj4, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = obj3;
        this.e = obj4;
    }
}
