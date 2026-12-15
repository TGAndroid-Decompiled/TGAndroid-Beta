package defpackage;

import java.util.Collections;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ooa implements Runnable {
    public final byte a;
    public final nsa b;
    public final TLRPC.TL_error c;
    public final int d;
    public final int e;
    public final TLObject f;

    public ooa(nsa nsaVar, TLRPC.TL_error tL_error, int i, int i2, TLObject tLObject, byte b) {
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
                ov7.f(nsaVar.y1.getCurrentAccount()).d(new ooa(nsaVar, this.c, this.d, this.e, this.f, (byte) 1));
                return;
            default:
                nsa nsaVar2 = this.b;
                csa[] csaVarArr = nsaVar2.w1;
                if (this.c == null) {
                    int i = this.e;
                    csa csaVar = csaVarArr[i];
                    if (this.d == csaVar.p) {
                        TLRPC.TL_messages_searchResultsPositions tL_messages_searchResultsPositions = (TLRPC.TL_messages_searchResultsPositions) this.f;
                        csaVar.e.clear();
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
                                obj.a = fi6.e0(i4, true);
                                csaVarArr[i].e.add(obj);
                            }
                        }
                        Collections.sort(csaVarArr[i].e, new kna((byte) 2));
                        csa csaVar2 = csaVarArr[i];
                        csaVar2.f[0] = tL_messages_searchResultsPositions.count;
                        csaVar2.h = true;
                        if (!csaVar2.e.isEmpty()) {
                            while (true) {
                                gra[] graVarArr = nsaVar2.n0;
                                if (i2 < graVarArr.length) {
                                    gra graVar = graVarArr[i2];
                                    if (graVar.F == i) {
                                        graVar.b = true;
                                        nsaVar2.I1(graVar, true);
                                    }
                                    i2++;
                                }
                            }
                        }
                        nsaVar2.K.f();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
