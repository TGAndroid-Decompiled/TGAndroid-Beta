package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class t0b implements Runnable {
    public final byte a;
    public final u0b b;
    public final String c;

    public t0b(u0b u0bVar, String str, byte b) {
        this.a = b;
        this.b = u0bVar;
        this.c = str;
    }

    @Override
    public final void run() {
        long j;
        switch (this.a) {
            case 0:
                u0b u0bVar = this.b;
                String str = this.c;
                u0bVar.getClass();
                cn.g3(new t0b(u0bVar, str, (byte) 1));
                return;
            default:
                u0b u0bVar2 = this.b;
                String str2 = this.c;
                ArrayList arrayList = null;
                u0bVar2.f = null;
                if (!hh2.T(u0bVar2.n) && u0bVar2.s.W0 != null) {
                    arrayList = new ArrayList(u0bVar2.s.W0.participants.participants);
                }
                u0bVar2.r = 2;
                if (arrayList != null) {
                    Utilities.g.b(new sta(u0bVar2, str2, arrayList, (byte) 4));
                } else {
                    u0bVar2.r = 1;
                }
                wda wdaVar = u0bVar2.e;
                if (hh2.T(u0bVar2.n)) {
                    j = u0bVar2.n.id;
                } else {
                    j = 0;
                }
                wdaVar.g(str2, false, false, true, false, j, false, 2, 1);
                return;
        }
    }
}
