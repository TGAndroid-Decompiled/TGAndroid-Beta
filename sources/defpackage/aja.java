package defpackage;

import java.util.Collections;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class aja implements Runnable {
    public final byte a;
    public final yma b;
    public final TLRPC.TL_error c;
    public final int d;
    public final int e;
    public final TLObject f;

    public aja(yma ymaVar, TLRPC.TL_error tL_error, int i, int i2, TLObject tLObject, byte b) {
        this.a = b;
        this.b = ymaVar;
        this.c = tL_error;
        this.d = i;
        this.e = i2;
        this.f = tLObject;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                yma ymaVar = this.b;
                lq7.f(ymaVar.y1.getCurrentAccount()).d(new aja(ymaVar, this.c, this.d, this.e, this.f, (byte) 1));
                return;
            default:
                yma ymaVar2 = this.b;
                nma[] nmaVarArr = ymaVar2.w1;
                if (this.c == null) {
                    int i = this.e;
                    nma nmaVar = nmaVarArr[i];
                    if (this.d == nmaVar.p) {
                        TLRPC.TL_messages_searchResultsPositions tL_messages_searchResultsPositions = (TLRPC.TL_messages_searchResultsPositions) this.f;
                        nmaVar.e.clear();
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
                                obj.a = xd6.e0(i4, true);
                                nmaVarArr[i].e.add(obj);
                            }
                        }
                        Collections.sort(nmaVarArr[i].e, new xo7((byte) 29));
                        nma nmaVar2 = nmaVarArr[i];
                        nmaVar2.f[0] = tL_messages_searchResultsPositions.count;
                        nmaVar2.h = true;
                        if (!nmaVar2.e.isEmpty()) {
                            while (true) {
                                tla[] tlaVarArr = ymaVar2.n0;
                                if (i2 < tlaVarArr.length) {
                                    tla tlaVar = tlaVarArr[i2];
                                    if (tlaVar.F == i) {
                                        tlaVar.b = true;
                                        ymaVar2.D1(tlaVar, true);
                                    }
                                    i2++;
                                }
                            }
                        }
                        ymaVar2.K.f();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
