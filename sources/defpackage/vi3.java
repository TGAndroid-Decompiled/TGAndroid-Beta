package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Wallet.WalletEngine2;
public final class vi3 implements Runnable {
    public final byte a;
    public final long b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;
    public final Object r;

    public vi3(jl3 jl3Var, bf bfVar, TLObject tLObject, s8d s8dVar, iqb iqbVar, long j, jxb jxbVar, o7e o7eVar) {
        this.a = (byte) 0;
        this.c = jl3Var;
        this.d = bfVar;
        this.e = tLObject;
        this.f = s8dVar;
        this.h = iqbVar;
        this.b = j;
        this.n = jxbVar;
        this.r = o7eVar;
    }

    @Override
    public final void run() {
        boolean z;
        byte b = this.a;
        Object obj = this.r;
        Object obj2 = this.n;
        Object obj3 = this.h;
        Object obj4 = this.f;
        Object obj5 = this.e;
        Object obj6 = this.d;
        Object obj7 = this.c;
        switch (b) {
            case 0:
                ((jl3) obj7).a4((bf) obj6, (TLObject) obj5, (s8d) obj4, (iqb) obj3, this.b, (jxb) obj2, (o7e) obj);
                return;
            case 1:
                Context context = (Context) obj6;
                wue wueVar = (wue) obj5;
                bg9 bg9Var = new bg9(context, wueVar, this.b, (byte[]) obj4);
                bg9Var.E0((nhd) obj7);
                bg9Var.t1 = new hm2((Runnable) obj3, (j41) obj2, context, wueVar, (Runnable) obj, (byte) 14);
                bg9Var.show();
                return;
            case 2:
                zxa zxaVar = (zxa) obj7;
                nxc nxcVar = (nxc) obj3;
                jxb jxbVar = (jxb) obj2;
                CharSequence charSequence = (CharSequence) obj;
                zxaVar.getClass();
                ((t11) obj4).c(false);
                ((bf) obj6).dismiss();
                if (((TLObject) obj5) instanceof pqd) {
                    int i = 0;
                    while (i < nxcVar.attributes.size()) {
                        if (nxcVar.attributes.get(i) instanceof xwc) {
                            nxcVar.attributes.remove(i);
                            i--;
                        }
                        i++;
                    }
                    etc etcVar = zxaVar.C2;
                    if (etcVar != null) {
                        z = etcVar.refunded;
                    } else {
                        z = false;
                    }
                    zxaVar.o2(nxcVar, z, null, null);
                    pm.h3(new jua(zxaVar, nxcVar, (byte) 0));
                    return;
                } else if (jxbVar != null) {
                    if ("BALANCE_TOO_LOW".equalsIgnoreCase(jxbVar.text)) {
                        new c2b(zxaVar.getContext(), zxaVar.K0, this.b, 16, null, new jua(zxaVar, charSequence, (byte) 3), 0L).show();
                        return;
                    }
                    zxaVar.j().f0(jxbVar, false);
                    return;
                } else {
                    return;
                }
            case 3:
                ecf ecfVar = (ecf) obj7;
                z77 z77Var = (z77) obj6;
                d31 d31Var = (d31) obj2;
                ecfVar.getClass();
                fac facVar = z77Var.k;
                facVar.translatedToLanguage = (String) obj5;
                facVar.translatedText = paf.L0((TLRPC.TL_textWithEntities) obj4, (TLRPC.TL_textWithEntities) obj3);
                ecfVar.getMessagesStorage().e2(d31Var.a, z77Var.k);
                ecfVar.V.remove(d31Var);
                pm.i3((uf8) obj, Math.max(0L, 400 - (System.currentTimeMillis() - this.b)));
                return;
            default:
                ((WalletEngine2) obj7).lambda$prepareSend$53((byte[]) obj6, (String) obj5, this.b, (byte[]) obj4, (byte[]) obj3, (String) obj2, (tjf) obj);
                return;
        }
    }

    public vi3(zxa zxaVar, t11 t11Var, bf bfVar, TLObject tLObject, nxc nxcVar, jxb jxbVar, long j, CharSequence charSequence) {
        this.a = (byte) 2;
        this.c = zxaVar;
        this.f = t11Var;
        this.d = bfVar;
        this.e = tLObject;
        this.h = nxcVar;
        this.n = jxbVar;
        this.b = j;
        this.r = charSequence;
    }

    public vi3(ecf ecfVar, z77 z77Var, String str, TLRPC.TL_textWithEntities tL_textWithEntities, TLRPC.TL_textWithEntities tL_textWithEntities2, d31 d31Var, uf8 uf8Var, long j) {
        this.a = (byte) 3;
        this.c = ecfVar;
        this.d = z77Var;
        this.e = str;
        this.f = tL_textWithEntities;
        this.h = tL_textWithEntities2;
        this.n = d31Var;
        this.r = uf8Var;
        this.b = j;
    }

    public vi3(Object obj, Object obj2, Object obj3, long j, byte[] bArr, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = j;
        this.f = bArr;
        this.h = obj4;
        this.n = obj5;
        this.r = obj6;
    }
}
