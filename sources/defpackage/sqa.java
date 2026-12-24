package defpackage;

import java.util.Collections;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class sqa implements Runnable {
    public final byte a;
    public final kua b;
    public final TLRPC.TL_error c;
    public final int d;
    public final int e;
    public final TLObject f;

    public sqa(kua kuaVar, TLRPC.TL_error tL_error, int i, int i2, TLObject tLObject, byte b) {
        this.a = b;
        this.b = kuaVar;
        this.c = tL_error;
        this.d = i;
        this.e = i2;
        this.f = tLObject;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                kua kuaVar = this.b;
                xw7.f(kuaVar.h1.getCurrentAccount()).d(new sqa(kuaVar, this.c, this.d, this.e, this.f, (byte) 1));
                return;
            default:
                kua kuaVar2 = this.b;
                zta[] ztaVarArr = kuaVar2.f1;
                if (this.c == null) {
                    int i = this.e;
                    zta ztaVar = ztaVarArr[i];
                    if (this.d == ztaVar.p) {
                        TLRPC.TL_messages_searchResultsPositions tL_messages_searchResultsPositions = (TLRPC.TL_messages_searchResultsPositions) this.f;
                        ztaVar.e.clear();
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
                                obj.a = wi6.e0(i4, true);
                                ztaVarArr[i].e.add(obj);
                            }
                        }
                        Collections.sort(ztaVarArr[i].e, new jla((byte) 4));
                        zta ztaVar2 = ztaVarArr[i];
                        ztaVar2.f[0] = tL_messages_searchResultsPositions.count;
                        ztaVar2.h = true;
                        if (!ztaVar2.e.isEmpty()) {
                            while (true) {
                                gta[] gtaVarArr = kuaVar2.V;
                                if (i2 < gtaVarArr.length) {
                                    gta gtaVar = gtaVarArr[i2];
                                    if (gtaVar.y == i) {
                                        gtaVar.b = true;
                                        kuaVar2.H1(gtaVar, true);
                                    }
                                    i2++;
                                }
                            }
                        }
                        kuaVar2.n.f();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
