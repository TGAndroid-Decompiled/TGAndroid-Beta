package defpackage;

import java.util.Collections;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class jya implements Runnable {
    public final byte a;
    public final a2b b;
    public final TLRPC.TL_error c;
    public final int d;
    public final int e;
    public final TLObject f;

    public jya(a2b a2bVar, TLRPC.TL_error tL_error, int i, int i2, TLObject tLObject, byte b) {
        this.a = b;
        this.b = a2bVar;
        this.c = tL_error;
        this.d = i;
        this.e = i2;
        this.f = tLObject;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                a2b a2bVar = this.b;
                j38.f(a2bVar.k1.getCurrentAccount()).d(new jya(a2bVar, this.c, this.d, this.e, this.f, (byte) 1));
                return;
            default:
                a2b a2bVar2 = this.b;
                p1b[] p1bVarArr = a2bVar2.i1;
                if (this.c == null) {
                    int i = this.e;
                    p1b p1bVar = p1bVarArr[i];
                    if (this.d == p1bVar.p) {
                        TLRPC.TL_messages_searchResultsPositions tL_messages_searchResultsPositions = (TLRPC.TL_messages_searchResultsPositions) this.f;
                        p1bVar.e.clear();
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
                                obj.a = xo6.e0(i4, true);
                                p1bVarArr[i].e.add(obj);
                            }
                        }
                        Collections.sort(p1bVarArr[i].e, new zfa((byte) 7));
                        p1b p1bVar2 = p1bVarArr[i];
                        p1bVar2.f[0] = tL_messages_searchResultsPositions.count;
                        p1bVar2.h = true;
                        if (!p1bVar2.e.isEmpty()) {
                            while (true) {
                                w0b[] w0bVarArr = a2bVar2.b0;
                                if (i2 < w0bVarArr.length) {
                                    w0b w0bVar = w0bVarArr[i2];
                                    if (w0bVar.y == i) {
                                        w0bVar.b = true;
                                        a2bVar2.H1(w0bVar, true);
                                    }
                                    i2++;
                                }
                            }
                        }
                        a2bVar2.n.f();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
