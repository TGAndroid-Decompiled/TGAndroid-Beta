package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class ot9 implements Runnable {
    public final byte a;
    public final uu9 b;
    public final d65 c;

    public ot9(uu9 uu9Var, d65 d65Var, byte b) {
        this.a = b;
        this.b = uu9Var;
        this.c = d65Var;
    }

    @Override
    public final void run() {
        int intValue;
        byte b = this.a;
        d65 d65Var = this.c;
        uu9 uu9Var = this.b;
        switch (b) {
            case 0:
                uu9Var.getClass();
                ArrayList arrayList = new ArrayList();
                ju9 ju9Var = uu9Var.d;
                ArrayList arrayList2 = ju9Var.h;
                int size = arrayList2.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList2.get(i);
                    i++;
                    TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj;
                    TLRPC.Document document = stargiftattributemodel.document;
                    if (document != null) {
                        z55 z55Var = new z55();
                        long j = document.id;
                        z55Var.a = j;
                        z55Var.b = stargiftattributemodel.name;
                        z55Var.e = document;
                        Integer num = (Integer) ju9Var.o.get(Long.valueOf(j));
                        if (num == null) {
                            intValue = -1;
                        } else {
                            intValue = num.intValue();
                        }
                        z55Var.c = intValue;
                        Integer[] numArr = new Integer[1];
                        z55Var.g = geb.y1(stargiftattributemodel.rarity, numArr);
                        z55Var.h = numArr[0];
                        arrayList.add(z55Var);
                    }
                }
                d65Var.D0(arrayList);
                return;
            default:
                d65Var.D0(uu9Var.k0());
                return;
        }
    }
}
