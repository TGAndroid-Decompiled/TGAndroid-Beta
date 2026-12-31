package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.ui.Wallet.c;
public final class p95 implements rjf {
    public final byte a;
    public final aa5 b;
    public final long c;
    public final int d;
    public final Object e;

    public p95(aa5 aa5Var, Object obj, long j, int i, byte b) {
        this.a = b;
        this.b = aa5Var;
        this.e = obj;
        this.c = j;
        this.d = i;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        long j;
        int i;
        t1d t1dVar;
        u1d u1dVar;
        byte b = this.a;
        Object obj3 = this.e;
        switch (b) {
            case 0:
                g95 g95Var = (g95) obj3;
                fvd fvdVar = (fvd) obj;
                jxb jxbVar = (jxb) obj2;
                aa5 aa5Var = this.b;
                c cVar = aa5Var.b;
                byte[] bArr = null;
                if (jxbVar == null && fvdVar != null) {
                    ArrayList<t1d> arrayList = fvdVar.requests;
                    int size = arrayList.size();
                    int i2 = 0;
                    while (true) {
                        j = this.c;
                        i = this.d;
                        if (i2 < size) {
                            t1d t1dVar2 = arrayList.get(i2);
                            i2++;
                            t1d t1dVar3 = t1dVar2;
                            if (t1dVar3.session_id == j && t1dVar3.msg_id == i) {
                                t1dVar = t1dVar3;
                            }
                        } else {
                            t1dVar = null;
                        }
                    }
                    if (t1dVar != null && (u1dVar = fvdVar.session) != null && u1dVar.id == j && t1dVar.expires > aa5Var.f.getCurrentTime()) {
                        String A = cVar.A();
                        if (cVar.G() != null) {
                            bArr = (byte[]) cVar.G().clone();
                        }
                        cVar.H(true, false, false, new q95(aa5Var, g95Var, fvdVar, t1dVar, A, bArr, j, i));
                        return;
                    }
                    aa5Var.h = false;
                    g95Var.a(null, "This request has expired or has already been answered");
                    return;
                }
                aa5Var.h = false;
                g95Var.a(null, aa5.z(jxbVar, "getPending"));
                return;
            default:
                yjf yjfVar = (yjf) obj3;
                TLEnumObject tLEnumObject = (TLEnumObject) obj;
                jxb jxbVar2 = (jxb) obj2;
                if (jxbVar2 == null && loa.d(flb.boolTrue, tLEnumObject)) {
                    this.b.d(this.d, this.c, yjfVar);
                    return;
                } else {
                    yjfVar.a(aa5.z(jxbVar2, "closeSession"));
                    return;
                }
        }
    }
}
