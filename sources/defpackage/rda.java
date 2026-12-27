package defpackage;

import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class rda implements Runnable {
    public final byte a;
    public final yda b;

    public rda(yda ydaVar, byte b) {
        this.a = b;
        this.b = ydaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yda ydaVar = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                int i = ydaVar.d;
                hk4.I(i).A(arrayList);
                hk4.I(i).S(arrayList2);
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    hk4.I(i);
                    if (hk4.P(((vh7) arrayList.get(i2)).k, false, true).exists()) {
                        arrayList3.add((vh7) arrayList.get(i2));
                    }
                }
                for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                    hk4.I(i);
                    if (!hk4.P(((vh7) arrayList2.get(i3)).k, false, true).exists()) {
                        arrayList4.add((vh7) arrayList2.get(i3));
                    }
                }
                an.h3(new zc9(ydaVar, arrayList3, arrayList4, (byte) 21));
                return;
            default:
                e eVar = ydaVar.K;
                eVar.showDialog(new w19(eVar, 2, false));
                return;
        }
    }
}
