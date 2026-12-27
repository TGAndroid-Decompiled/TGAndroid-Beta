package defpackage;

import java.util.Collections;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class aya implements Runnable {
    public final byte a;
    public final s1b b;
    public final TLRPC.TL_error c;
    public final int d;
    public final int e;
    public final TLObject f;

    public aya(s1b s1bVar, TLRPC.TL_error tL_error, int i, int i2, TLObject tLObject, byte b) {
        this.a = b;
        this.b = s1bVar;
        this.c = tL_error;
        this.d = i;
        this.e = i2;
        this.f = tLObject;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                s1b s1bVar = this.b;
                e38.f(s1bVar.k1.getCurrentAccount()).d(new aya(s1bVar, this.c, this.d, this.e, this.f, (byte) 1));
                return;
            default:
                s1b s1bVar2 = this.b;
                h1b[] h1bVarArr = s1bVar2.i1;
                if (this.c == null) {
                    int i = this.e;
                    h1b h1bVar = h1bVarArr[i];
                    if (this.d == h1bVar.p) {
                        inc incVar = (inc) this.f;
                        h1bVar.e.clear();
                        int size = incVar.positions.size();
                        int i2 = 0;
                        for (int i3 = 0; i3 < size; i3++) {
                            t7c t7cVar = incVar.positions.get(i3);
                            int i4 = t7cVar.date;
                            if (i4 != 0) {
                                ?? obj = new Object();
                                obj.c = i4;
                                obj.d = t7cVar.msg_id;
                                obj.b = t7cVar.offset;
                                obj.a = qo6.e0(i4, true);
                                h1bVarArr[i].e.add(obj);
                            }
                        }
                        Collections.sort(h1bVarArr[i].e, new rfa((byte) 7));
                        h1b h1bVar2 = h1bVarArr[i];
                        h1bVar2.f[0] = incVar.count;
                        h1bVar2.h = true;
                        if (!h1bVar2.e.isEmpty()) {
                            while (true) {
                                o0b[] o0bVarArr = s1bVar2.b0;
                                if (i2 < o0bVarArr.length) {
                                    o0b o0bVar = o0bVarArr[i2];
                                    if (o0bVar.y == i) {
                                        o0bVar.b = true;
                                        s1bVar2.H1(o0bVar, true);
                                    }
                                    i2++;
                                }
                            }
                        }
                        s1bVar2.n.f();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
