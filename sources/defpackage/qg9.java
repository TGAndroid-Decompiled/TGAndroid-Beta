package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class qg9 implements Runnable {
    public final byte a;
    public final uh9 b;
    public final nz4 c;

    public qg9(uh9 uh9Var, nz4 nz4Var, byte b) {
        this.a = b;
        this.b = uh9Var;
        this.c = nz4Var;
    }

    @Override
    public final void run() {
        int intValue;
        byte b = this.a;
        nz4 nz4Var = this.c;
        uh9 uh9Var = this.b;
        switch (b) {
            case 0:
                uh9Var.getClass();
                ArrayList arrayList = new ArrayList();
                kh9 kh9Var = uh9Var.d;
                ArrayList arrayList2 = kh9Var.h;
                int size = arrayList2.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList2.get(i);
                    i++;
                    vwc vwcVar = (vwc) obj;
                    TLRPC.Document document = vwcVar.document;
                    if (document != null) {
                        kz4 kz4Var = new kz4();
                        long j = document.id;
                        kz4Var.a = j;
                        kz4Var.b = vwcVar.name;
                        kz4Var.e = document;
                        Integer num = (Integer) kh9Var.p.get(Long.valueOf(j));
                        if (num == null) {
                            intValue = -1;
                        } else {
                            intValue = num.intValue();
                        }
                        kz4Var.c = intValue;
                        Integer[] numArr = new Integer[1];
                        kz4Var.g = zxa.z1(vwcVar.rarity, numArr);
                        kz4Var.h = numArr[0];
                        arrayList.add(kz4Var);
                    }
                }
                nz4Var.C0(arrayList);
                return;
            default:
                nz4Var.C0(uh9Var.i0());
                return;
        }
    }
}
