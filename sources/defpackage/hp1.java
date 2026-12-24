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
public final class hp1 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public hp1(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    private final void a() {
        mr4 mr4Var = (mr4) this.b;
        TLObject tLObject = (TLObject) this.c;
        cqc cqcVar = (cqc) this.e;
        int i = -1;
        mr4Var.q2 = -1;
        e eVar = mr4Var.n1;
        kj4.y0((TLRPC.TL_error) this.d, eVar, j41.b0(eVar));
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
            if (mr4Var.Q1 instanceof TL_chatlists.TL_chatlists_chatlistInvite) {
                eVar.getMessagesController().m3(true, new r71(mr4Var, cqcVar, i, (byte) 2));
                return;
            }
            if (mr4Var.R1 != null) {
                eVar.getMessagesController().F(mr4Var.P1, true);
            }
            mr4Var.r2 = true;
            mr4Var.dismiss();
            cqcVar.a(Integer.valueOf(i));
            return;
        }
        mr4Var.c2.a(false);
    }

    private final void b() {
        e eVar = (e) this.b;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
        r11 r11Var = (r11) this.c;
        de deVar = (de) this.e;
        if (eVar != null && tL_error != null) {
            j41.b0(eVar).g0(tL_error, false);
        }
        if ((eVar instanceof zv1) && tL_error == null) {
            ((zv1) eVar).Gc();
        }
        r11Var.c(false);
        deVar.dismiss();
    }

    private final void c() {
        e95 e95Var;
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
        cqc cqcVar = (cqc) cVar.q.remove(wallettransaction);
        if (cqcVar != null) {
            cqcVar.a(Boolean.FALSE);
        }
        if (nftitem != null && (e95Var = cVar.o) != null) {
            e95Var.i(wallettransaction);
        }
        bVar.l();
        bVar.j();
        bVar.h();
        cVar.g0();
    }

    private final void d() {
        String h;
        JSONObject jSONObject;
        pb5 pb5Var = (pb5) this.b;
        j95 j95Var = (j95) this.c;
        lb5 lb5Var = (lb5) this.d;
        w85 w85Var = (w85) this.e;
        try {
            jSONObject = WalletEngine2.signData(j95Var, lb5Var.a, lb5Var.h, lb5Var.g, new JSONObject(lb5Var.k), pb5.n(lb5Var.a.manifest.url), pb5Var.f.getCurrentTime());
            h = null;
        } catch (Exception e) {
            h = pb5.h("sign data", e);
            jSONObject = null;
        }
        bm.g3(new gg7(pb5Var, lb5Var, j95Var, w85Var, jSONObject, h, (byte) 16));
    }

    private final void e() {
        ((pb5) this.b).l((TL_wallet.tonConnectSession) this.c, (String) this.d, (b82) this.e);
    }

    private final void f() {
        byte[] bArr = (byte[]) this.b;
        w85 w85Var = (w85) this.c;
        String str = (String) this.d;
        hb5 hb5Var = (hb5) this.e;
        if (bArr == null) {
            w85Var.a(str);
        } else {
            hb5Var.a(bArr);
        }
    }

    private final void g() {
        byte[] bArr;
        pb5 pb5Var = (pb5) this.b;
        kb5 kb5Var = (kb5) this.c;
        zh3 zh3Var = (zh3) this.d;
        TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) this.e;
        c cVar = pb5Var.b;
        String A = cVar.A();
        byte[] G = cVar.G();
        if (G == null) {
            bArr = null;
        } else {
            bArr = (byte[]) G.clone();
        }
        byte[] bArr2 = bArr;
        w85 w85Var = new w85(kb5Var, zh3Var, (byte) 4);
        if (A != null && bArr2 != null) {
            cVar.H(true, false, false, new oa5(pb5Var, (Object) w85Var, (TLObject) tonconnectsession, A, bArr2, (Object) kb5Var, (byte) 1));
        } else {
            w85Var.a("Wallet is not ready");
        }
    }

    private final void h() {
        int i;
        boolean z;
        int i2;
        cc5 cc5Var = (cc5) this.b;
        l61 l61Var = (l61) this.c;
        int[] iArr = (int[]) this.d;
        l61 l61Var2 = (l61) this.e;
        boolean a = cc5Var.a();
        boolean z2 = false;
        if (iArr[0] == 2) {
            i = 2131742378;
        } else {
            i = 2131742639;
        }
        l61Var.setText(wi6.M0(i, null));
        if (!a && !cc5Var.d && ((i2 = iArr[0]) == 1 || i2 == 2)) {
            z = true;
        } else {
            z = false;
        }
        l61Var.setEnabled(z);
        if (!a && !cc5Var.d) {
            z2 = true;
        }
        l61Var2.setEnabled(z2);
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hp1.run():void");
    }

    public hp1(Object obj, Object obj2, Object obj3, Object obj4, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = obj3;
        this.e = obj4;
    }
}
