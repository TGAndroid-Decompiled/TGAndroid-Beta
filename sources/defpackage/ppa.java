package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class ppa implements Runnable {
    public final byte a;
    public final qpa b;
    public final String c;

    public ppa(qpa qpaVar, String str, byte b) {
        this.a = b;
        this.b = qpaVar;
        this.c = str;
    }

    @Override
    public final void run() {
        long j;
        switch (this.a) {
            case 0:
                qpa qpaVar = this.b;
                String str = this.c;
                qpaVar.getClass();
                nm.h3(new ppa(qpaVar, str, (byte) 1));
                return;
            default:
                qpa qpaVar2 = this.b;
                String str2 = this.c;
                ArrayList arrayList = null;
                qpaVar2.f = null;
                if (!pe2.T(qpaVar2.n) && qpaVar2.s.W0 != null) {
                    arrayList = new ArrayList(qpaVar2.s.W0.participants.participants);
                }
                qpaVar2.r = 2;
                if (arrayList != null) {
                    Utilities.g.b(new xna(qpaVar2, str2, arrayList, (byte) 3));
                } else {
                    qpaVar2.r = 1;
                }
                v3a v3aVar = qpaVar2.e;
                if (pe2.T(qpaVar2.n)) {
                    j = qpaVar2.n.id;
                } else {
                    j = 0;
                }
                v3aVar.g(str2, false, false, true, false, j, false, 2, 1);
                return;
        }
    }
}
