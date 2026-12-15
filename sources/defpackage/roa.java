package defpackage;

import java.util.Collections;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class roa implements Runnable {
    public final byte a;
    public final qsa b;
    public final TLRPC.TL_error c;
    public final int d;
    public final int e;
    public final TLObject f;

    public roa(qsa qsaVar, TLRPC.TL_error tL_error, int i, int i2, TLObject tLObject, byte b) {
        this.a = b;
        this.b = qsaVar;
        this.c = tL_error;
        this.d = i;
        this.e = i2;
        this.f = tLObject;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                qsa qsaVar = this.b;
                rv7.f(qsaVar.y1.getCurrentAccount()).d(new roa(qsaVar, this.c, this.d, this.e, this.f, (byte) 1));
                return;
            default:
                qsa qsaVar2 = this.b;
                fsa[] fsaVarArr = qsaVar2.w1;
                if (this.c == null) {
                    int i = this.e;
                    fsa fsaVar = fsaVarArr[i];
                    if (this.d == fsaVar.p) {
                        TLRPC.TL_messages_searchResultsPositions tL_messages_searchResultsPositions = (TLRPC.TL_messages_searchResultsPositions) this.f;
                        fsaVar.e.clear();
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
                                obj.a = hi6.e0(i4, true);
                                fsaVarArr[i].e.add(obj);
                            }
                        }
                        Collections.sort(fsaVarArr[i].e, new nna((byte) 2));
                        fsa fsaVar2 = fsaVarArr[i];
                        fsaVar2.f[0] = tL_messages_searchResultsPositions.count;
                        fsaVar2.h = true;
                        if (!fsaVar2.e.isEmpty()) {
                            while (true) {
                                kra[] kraVarArr = qsaVar2.n0;
                                if (i2 < kraVarArr.length) {
                                    kra kraVar = kraVarArr[i2];
                                    if (kraVar.F == i) {
                                        kraVar.b = true;
                                        qsaVar2.I1(kraVar, true);
                                    }
                                    i2++;
                                }
                            }
                        }
                        qsaVar2.K.f();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
