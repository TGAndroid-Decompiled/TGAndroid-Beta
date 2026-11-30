package defpackage;

import java.util.Collections;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class uha implements Runnable {
    public final byte a;
    public final sla b;
    public final TLRPC.TL_error c;
    public final int d;
    public final int e;
    public final TLObject f;

    public uha(sla slaVar, TLRPC.TL_error tL_error, int i, int i2, TLObject tLObject, byte b) {
        this.a = b;
        this.b = slaVar;
        this.c = tL_error;
        this.d = i;
        this.e = i2;
        this.f = tLObject;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                sla slaVar = this.b;
                ep7.f(slaVar.y1.getCurrentAccount()).d(new uha(slaVar, this.c, this.d, this.e, this.f, (byte) 1));
                return;
            default:
                sla slaVar2 = this.b;
                hla[] hlaVarArr = slaVar2.w1;
                if (this.c == null) {
                    int i = this.e;
                    hla hlaVar = hlaVarArr[i];
                    if (this.d == hlaVar.p) {
                        TLRPC.TL_messages_searchResultsPositions tL_messages_searchResultsPositions = (TLRPC.TL_messages_searchResultsPositions) this.f;
                        hlaVar.e.clear();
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
                                obj.a = sc6.e0(i4, true);
                                hlaVarArr[i].e.add(obj);
                            }
                        }
                        Collections.sort(hlaVarArr[i].e, new sn7((byte) 29));
                        hla hlaVar2 = hlaVarArr[i];
                        hlaVar2.f[0] = tL_messages_searchResultsPositions.count;
                        hlaVar2.h = true;
                        if (!hlaVar2.e.isEmpty()) {
                            while (true) {
                                nka[] nkaVarArr = slaVar2.n0;
                                if (i2 < nkaVarArr.length) {
                                    nka nkaVar = nkaVarArr[i2];
                                    if (nkaVar.F == i) {
                                        nkaVar.b = true;
                                        slaVar2.D1(nkaVar, true);
                                    }
                                    i2++;
                                }
                            }
                        }
                        slaVar2.K.f();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
