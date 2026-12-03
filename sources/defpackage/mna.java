package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class mna implements Runnable {
    public final byte a;
    public final nna b;
    public final String c;

    public mna(nna nnaVar, String str, byte b) {
        this.a = b;
        this.b = nnaVar;
        this.c = str;
    }

    @Override
    public final void run() {
        long j;
        switch (this.a) {
            case 0:
                nna nnaVar = this.b;
                String str = this.c;
                nnaVar.getClass();
                pl.e3(new mna(nnaVar, str, (byte) 1));
                return;
            default:
                nna nnaVar2 = this.b;
                String str2 = this.c;
                ArrayList arrayList = null;
                nnaVar2.f = null;
                if (!oe2.T(nnaVar2.n) && nnaVar2.s.g1 != null) {
                    arrayList = new ArrayList(nnaVar2.s.g1.participants.participants);
                }
                nnaVar2.r = 2;
                if (arrayList != null) {
                    Utilities.g.b(new is9(nnaVar2, str2, arrayList, (byte) 22));
                } else {
                    nnaVar2.r = 1;
                }
                c1a c1aVar = nnaVar2.e;
                if (oe2.T(nnaVar2.n)) {
                    j = nnaVar2.n.id;
                } else {
                    j = 0;
                }
                c1aVar.g(str2, false, false, true, false, j, false, 2, 1);
                return;
        }
    }
}
