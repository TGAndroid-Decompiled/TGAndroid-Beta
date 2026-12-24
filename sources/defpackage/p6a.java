package defpackage;

import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class p6a implements Runnable {
    public final byte a;
    public final w6a b;

    public p6a(w6a w6aVar, byte b) {
        this.a = b;
        this.b = w6aVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        w6a w6aVar = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                int i = w6aVar.d;
                uf4.I(i).A(arrayList);
                uf4.I(i).S(arrayList2);
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    uf4.I(i);
                    if (uf4.P(((fc7) arrayList.get(i2)).k, false, true).exists()) {
                        arrayList3.add((fc7) arrayList.get(i2));
                    }
                }
                for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                    uf4.I(i);
                    if (!uf4.P(((fc7) arrayList2.get(i3)).k, false, true).exists()) {
                        arrayList4.add((fc7) arrayList2.get(i3));
                    }
                }
                bm.g3(new za9(w6aVar, arrayList3, arrayList4, (byte) 19));
                return;
            default:
                e eVar = w6aVar.H;
                eVar.showDialog(new lv8(eVar, 2, false));
                return;
        }
    }
}
