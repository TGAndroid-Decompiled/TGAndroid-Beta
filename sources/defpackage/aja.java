package defpackage;

import java.util.Collections;
import org.telegram.tgnet.TLObject;
public final class aja implements Runnable {
    public final byte a;
    public final tla b;
    public final jxb c;
    public final int d;
    public final int e;
    public final TLObject f;

    public aja(tla tlaVar, jxb jxbVar, int i, int i2, TLObject tLObject, byte b) {
        this.a = b;
        this.b = tlaVar;
        this.c = jxbVar;
        this.d = i;
        this.e = i2;
        this.f = tLObject;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                tla tlaVar = this.b;
                ws7.f(tlaVar.k1.getCurrentAccount()).d(new aja(tlaVar, this.c, this.d, this.e, this.f, (byte) 1));
                return;
            default:
                tla tlaVar2 = this.b;
                kla[] klaVarArr = tlaVar2.i1;
                if (this.c == null) {
                    int i = this.e;
                    kla klaVar = klaVarArr[i];
                    if (this.d == klaVar.p) {
                        wod wodVar = (wod) this.f;
                        klaVar.e.clear();
                        int size = wodVar.positions.size();
                        int i2 = 0;
                        for (int i3 = 0; i3 < size; i3++) {
                            otc otcVar = wodVar.positions.get(i3);
                            int i4 = otcVar.date;
                            if (i4 != 0) {
                                ?? obj = new Object();
                                obj.c = i4;
                                obj.d = otcVar.msg_id;
                                obj.b = otcVar.offset;
                                obj.a = rf6.e0(i4, true);
                                klaVarArr[i].e.add(obj);
                            }
                        }
                        Collections.sort(klaVarArr[i].e, new mx9((byte) 11));
                        kla klaVar2 = klaVarArr[i];
                        klaVar2.f[0] = wodVar.count;
                        klaVar2.h = true;
                        if (!klaVar2.e.isEmpty()) {
                            while (true) {
                                wka[] wkaVarArr = tlaVar2.b0;
                                if (i2 < wkaVarArr.length) {
                                    wka wkaVar = wkaVarArr[i2];
                                    if (wkaVar.y == i) {
                                        wkaVar.b = true;
                                        tlaVar2.I1(wkaVar, true);
                                    }
                                    i2++;
                                }
                            }
                        }
                        tlaVar2.n.f();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
