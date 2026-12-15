package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class dra implements Runnable {
    public final byte a;
    public final era b;
    public final String c;

    public dra(era eraVar, String str, byte b) {
        this.a = b;
        this.b = eraVar;
        this.c = str;
    }

    @Override
    public final void run() {
        long j;
        switch (this.a) {
            case 0:
                era eraVar = this.b;
                String str = this.c;
                eraVar.getClass();
                bm.f3(new dra(eraVar, str, (byte) 1));
                return;
            default:
                era eraVar2 = this.b;
                String str2 = this.c;
                ArrayList arrayList = null;
                eraVar2.f = null;
                if (!bf2.T(eraVar2.n) && eraVar2.s.g1 != null) {
                    arrayList = new ArrayList(eraVar2.s.g1.participants.participants);
                }
                eraVar2.r = 2;
                if (arrayList != null) {
                    Utilities.g.b(new aq9(eraVar2, str2, arrayList, (byte) 26));
                } else {
                    eraVar2.r = 1;
                }
                m4a m4aVar = eraVar2.e;
                if (bf2.T(eraVar2.n)) {
                    j = eraVar2.n.id;
                } else {
                    j = 0;
                }
                m4aVar.g(str2, false, false, true, false, j, false, 2, 1);
                return;
        }
    }
}
