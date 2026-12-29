package defpackage;

import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class t5a implements Runnable {
    public final byte a;
    public final z5a b;

    public t5a(z5a z5aVar, byte b) {
        this.a = b;
        this.b = z5aVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        z5a z5aVar = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                int i = z5aVar.d;
                pg4.I(i).A(arrayList);
                pg4.I(i).S(arrayList2);
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    pg4.I(i);
                    if (pg4.P(((dc7) arrayList.get(i2)).k, false, true).exists()) {
                        arrayList3.add((dc7) arrayList.get(i2));
                    }
                }
                for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                    pg4.I(i);
                    if (!pg4.P(((dc7) arrayList2.get(i3)).k, false, true).exists()) {
                        arrayList4.add((dc7) arrayList2.get(i3));
                    }
                }
                nm.h3(new e49(z5aVar, arrayList3, arrayList4, (byte) 22));
                return;
            default:
                e eVar = z5aVar.K;
                eVar.showDialog(new dv8(eVar, 2, false));
                return;
        }
    }
}
