package defpackage;

import java.util.Collections;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class rna implements Runnable {
    public final byte a;
    public final uqa b;
    public final TLRPC.TL_error c;
    public final int d;
    public final int e;
    public final TLObject f;

    public rna(uqa uqaVar, TLRPC.TL_error tL_error, int i, int i2, TLObject tLObject, byte b) {
        this.a = b;
        this.b = uqaVar;
        this.c = tL_error;
        this.d = i;
        this.e = i2;
        this.f = tLObject;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                uqa uqaVar = this.b;
                yv7.f(uqaVar.k1.getCurrentAccount()).d(new rna(uqaVar, this.c, this.d, this.e, this.f, (byte) 1));
                return;
            default:
                uqa uqaVar2 = this.b;
                kqa[] kqaVarArr = uqaVar2.i1;
                if (this.c == null) {
                    int i = this.e;
                    kqa kqaVar = kqaVarArr[i];
                    if (this.d == kqaVar.p) {
                        tdd tddVar = (tdd) this.f;
                        kqaVar.e.clear();
                        int size = tddVar.positions.size();
                        int i2 = 0;
                        for (int i3 = 0; i3 < size; i3++) {
                            nmc nmcVar = tddVar.positions.get(i3);
                            int i4 = nmcVar.date;
                            if (i4 != 0) {
                                ?? obj = new Object();
                                obj.c = i4;
                                obj.d = nmcVar.msg_id;
                                obj.b = nmcVar.offset;
                                obj.a = ki6.e0(i4, true);
                                kqaVarArr[i].e.add(obj);
                            }
                        }
                        Collections.sort(kqaVarArr[i].e, new v5a((byte) 8));
                        kqa kqaVar2 = kqaVarArr[i];
                        kqaVar2.f[0] = tddVar.count;
                        kqaVar2.h = true;
                        if (!kqaVar2.e.isEmpty()) {
                            while (true) {
                                spa[] spaVarArr = uqaVar2.b0;
                                if (i2 < spaVarArr.length) {
                                    spa spaVar = spaVarArr[i2];
                                    if (spaVar.y == i) {
                                        spaVar.b = true;
                                        uqaVar2.I1(spaVar, true);
                                    }
                                    i2++;
                                }
                            }
                        }
                        uqaVar2.n.f();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
