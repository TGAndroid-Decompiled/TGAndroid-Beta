package defpackage;

import java.util.Collections;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class soa implements Runnable {
    public final byte a;
    public final rsa b;
    public final TLRPC.TL_error c;
    public final int d;
    public final int e;
    public final TLObject f;

    public soa(rsa rsaVar, TLRPC.TL_error tL_error, int i, int i2, TLObject tLObject, byte b) {
        this.a = b;
        this.b = rsaVar;
        this.c = tL_error;
        this.d = i;
        this.e = i2;
        this.f = tLObject;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                rsa rsaVar = this.b;
                sv7.f(rsaVar.y1.getCurrentAccount()).d(new soa(rsaVar, this.c, this.d, this.e, this.f, (byte) 1));
                return;
            default:
                rsa rsaVar2 = this.b;
                gsa[] gsaVarArr = rsaVar2.w1;
                if (this.c == null) {
                    int i = this.e;
                    gsa gsaVar = gsaVarArr[i];
                    if (this.d == gsaVar.p) {
                        TLRPC.TL_messages_searchResultsPositions tL_messages_searchResultsPositions = (TLRPC.TL_messages_searchResultsPositions) this.f;
                        gsaVar.e.clear();
                        int size = tL_messages_searchResultsPositions.positions.size();
                        int i2 = 0;
                        for (int i3 = 0; i3 < size; i3++) {
                            TLRPC.TL_searchResultPosition tL_searchResultPosition = tL_messages_searchResultsPositions.positions.get(i3);
                            int i4 = tL_searchResultPosition.date;
                            if (i4 != 0) {
                                ?? obj = new Object();
                                obj.c = i4;
                                obj.d = tL_searchResultPosition.msg_id;
                                obj.b = tL_searchResultPosition.offset;
                                obj.a = ii6.e0(i4, true);
                                gsaVarArr[i].e.add(obj);
                            }
                        }
                        Collections.sort(gsaVarArr[i].e, new ona((byte) 2));
                        gsa gsaVar2 = gsaVarArr[i];
                        gsaVar2.f[0] = tL_messages_searchResultsPositions.count;
                        gsaVar2.h = true;
                        if (!gsaVar2.e.isEmpty()) {
                            while (true) {
                                lra[] lraVarArr = rsaVar2.n0;
                                if (i2 < lraVarArr.length) {
                                    lra lraVar = lraVarArr[i2];
                                    if (lraVar.F == i) {
                                        lraVar.b = true;
                                        rsaVar2.I1(lraVar, true);
                                    }
                                    i2++;
                                }
                            }
                        }
                        rsaVar2.K.f();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
