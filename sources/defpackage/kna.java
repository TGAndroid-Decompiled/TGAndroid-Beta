package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class kna implements Runnable {
    public final byte a;
    public final lna b;
    public final String c;

    public kna(lna lnaVar, String str, byte b) {
        this.a = b;
        this.b = lnaVar;
        this.c = str;
    }

    @Override
    public final void run() {
        long j;
        switch (this.a) {
            case 0:
                lna lnaVar = this.b;
                String str = this.c;
                lnaVar.getClass();
                ol.d3(new kna(lnaVar, str, (byte) 1));
                return;
            default:
                lna lnaVar2 = this.b;
                String str2 = this.c;
                ArrayList arrayList = null;
                lnaVar2.f = null;
                if (!ne2.T(lnaVar2.n) && lnaVar2.s.g1 != null) {
                    arrayList = new ArrayList(lnaVar2.s.g1.participants.participants);
                }
                lnaVar2.r = 2;
                if (arrayList != null) {
                    Utilities.g.c(new hs9(lnaVar2, str2, arrayList, (byte) 22));
                } else {
                    lnaVar2.r = 1;
                }
                b1a b1aVar = lnaVar2.e;
                if (ne2.T(lnaVar2.n)) {
                    j = lnaVar2.n.id;
                } else {
                    j = 0;
                }
                b1aVar.g(str2, false, false, true, false, j, false, 2, 1);
                return;
        }
    }
}
