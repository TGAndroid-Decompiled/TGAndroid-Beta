package defpackage;

import java.util.Collections;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ixa implements Runnable {
    public final byte a;
    public final a1b b;
    public final TLRPC.TL_error c;
    public final int d;
    public final int e;
    public final TLObject f;

    public ixa(a1b a1bVar, TLRPC.TL_error tL_error, int i, int i2, TLObject tLObject, byte b) {
        this.a = b;
        this.b = a1bVar;
        this.c = tL_error;
        this.d = i;
        this.e = i2;
        this.f = tLObject;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                a1b a1bVar = this.b;
                v28.f(a1bVar.k1.getCurrentAccount()).d(new ixa(a1bVar, this.c, this.d, this.e, this.f, (byte) 1));
                return;
            default:
                a1b a1bVar2 = this.b;
                p0b[] p0bVarArr = a1bVar2.i1;
                if (this.c == null) {
                    int i = this.e;
                    p0b p0bVar = p0bVarArr[i];
                    if (this.d == p0bVar.p) {
                        TLRPC.TL_messages_searchResultsPositions tL_messages_searchResultsPositions = (TLRPC.TL_messages_searchResultsPositions) this.f;
                        p0bVar.e.clear();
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
                                obj.a = uo6.e0(i4, true);
                                p0bVarArr[i].e.add(obj);
                            }
                        }
                        Collections.sort(p0bVarArr[i].e, new zea((byte) 7));
                        p0b p0bVar2 = p0bVarArr[i];
                        p0bVar2.f[0] = tL_messages_searchResultsPositions.count;
                        p0bVar2.h = true;
                        if (!p0bVar2.e.isEmpty()) {
                            while (true) {
                                wza[] wzaVarArr = a1bVar2.b0;
                                if (i2 < wzaVarArr.length) {
                                    wza wzaVar = wzaVarArr[i2];
                                    if (wzaVar.y == i) {
                                        wzaVar.b = true;
                                        a1bVar2.H1(wzaVar, true);
                                    }
                                    i2++;
                                }
                            }
                        }
                        a1bVar2.n.f();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
