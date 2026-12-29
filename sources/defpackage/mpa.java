package defpackage;

import java.util.Collections;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class mpa implements Runnable {
    public final byte a;
    public final nsa b;
    public final TLRPC.TL_error c;
    public final int d;
    public final int e;
    public final TLObject f;

    public mpa(nsa nsaVar, TLRPC.TL_error tL_error, int i, int i2, TLObject tLObject, byte b) {
        this.a = b;
        this.b = nsaVar;
        this.c = tL_error;
        this.d = i;
        this.e = i2;
        this.f = tLObject;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                nsa nsaVar = this.b;
                ex7.f(nsaVar.k1.getCurrentAccount()).d(new mpa(nsaVar, this.c, this.d, this.e, this.f, (byte) 1));
                return;
            default:
                nsa nsaVar2 = this.b;
                dsa[] dsaVarArr = nsaVar2.i1;
                if (this.c == null) {
                    int i = this.e;
                    dsa dsaVar = dsaVarArr[i];
                    if (this.d == dsaVar.p) {
                        ngd ngdVar = (ngd) this.f;
                        dsaVar.e.clear();
                        int size = ngdVar.positions.size();
                        int i2 = 0;
                        for (int i3 = 0; i3 < size; i3++) {
                            fpc fpcVar = ngdVar.positions.get(i3);
                            int i4 = fpcVar.date;
                            if (i4 != 0) {
                                ?? obj = new Object();
                                obj.c = i4;
                                obj.d = fpcVar.msg_id;
                                obj.b = fpcVar.offset;
                                obj.a = fj6.e0(i4, true);
                                dsaVarArr[i].e.add(obj);
                            }
                        }
                        Collections.sort(dsaVarArr[i].e, new k3a((byte) 11));
                        dsa dsaVar2 = dsaVarArr[i];
                        dsaVar2.f[0] = ngdVar.count;
                        dsaVar2.h = true;
                        if (!dsaVar2.e.isEmpty()) {
                            while (true) {
                                lra[] lraVarArr = nsaVar2.b0;
                                if (i2 < lraVarArr.length) {
                                    lra lraVar = lraVarArr[i2];
                                    if (lraVar.y == i) {
                                        lraVar.b = true;
                                        nsaVar2.I1(lraVar, true);
                                    }
                                    i2++;
                                }
                            }
                        }
                        nsaVar2.n.f();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
