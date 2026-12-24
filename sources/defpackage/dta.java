package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class dta implements Runnable {
    public final byte a;
    public final eta b;
    public final String c;

    public dta(eta etaVar, String str, byte b) {
        this.a = b;
        this.b = etaVar;
        this.c = str;
    }

    @Override
    public final void run() {
        long j;
        switch (this.a) {
            case 0:
                eta etaVar = this.b;
                String str = this.c;
                etaVar.getClass();
                bm.g3(new dta(etaVar, str, (byte) 1));
                return;
            default:
                eta etaVar2 = this.b;
                String str2 = this.c;
                ArrayList arrayList = null;
                etaVar2.f = null;
                if (!bf2.T(etaVar2.n) && etaVar2.s.T0 != null) {
                    arrayList = new ArrayList(etaVar2.s.T0.participants.participants);
                }
                etaVar2.r = 2;
                if (arrayList != null) {
                    Utilities.g.b(new dra(etaVar2, str2, arrayList, (byte) 2));
                } else {
                    etaVar2.r = 1;
                }
                m6a m6aVar = etaVar2.e;
                if (bf2.T(etaVar2.n)) {
                    j = etaVar2.n.id;
                } else {
                    j = 0;
                }
                m6aVar.g(str2, false, false, true, false, j, false, 2, 1);
                return;
        }
    }
}
