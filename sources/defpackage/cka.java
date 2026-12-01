package defpackage;

import java.util.Collections;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class cka implements Runnable {
    public final byte a;
    public final coa b;
    public final TLRPC.TL_error c;
    public final int d;
    public final int e;
    public final TLObject f;

    public cka(coa coaVar, TLRPC.TL_error tL_error, int i, int i2, TLObject tLObject, byte b) {
        this.a = b;
        this.b = coaVar;
        this.c = tL_error;
        this.d = i;
        this.e = i2;
        this.f = tLObject;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                coa coaVar = this.b;
                kr7.f(coaVar.y1.getCurrentAccount()).d(new cka(coaVar, this.c, this.d, this.e, this.f, (byte) 1));
                return;
            default:
                coa coaVar2 = this.b;
                rna[] rnaVarArr = coaVar2.w1;
                if (this.c == null) {
                    int i = this.e;
                    rna rnaVar = rnaVarArr[i];
                    if (this.d == rnaVar.p) {
                        TLRPC.TL_messages_searchResultsPositions tL_messages_searchResultsPositions = (TLRPC.TL_messages_searchResultsPositions) this.f;
                        rnaVar.e.clear();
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
                                obj.a = ue6.e0(i4, true);
                                rnaVarArr[i].e.add(obj);
                            }
                        }
                        Collections.sort(rnaVarArr[i].e, new wp7((byte) 29));
                        rna rnaVar2 = rnaVarArr[i];
                        rnaVar2.f[0] = tL_messages_searchResultsPositions.count;
                        rnaVar2.h = true;
                        if (!rnaVar2.e.isEmpty()) {
                            while (true) {
                                wma[] wmaVarArr = coaVar2.n0;
                                if (i2 < wmaVarArr.length) {
                                    wma wmaVar = wmaVarArr[i2];
                                    if (wmaVar.F == i) {
                                        wmaVar.b = true;
                                        coaVar2.D1(wmaVar, true);
                                    }
                                    i2++;
                                }
                            }
                        }
                        coaVar2.K.f();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
