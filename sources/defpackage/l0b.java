package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class l0b implements Runnable {
    public final byte a;
    public final m0b b;
    public final String c;

    public l0b(m0b m0bVar, String str, byte b) {
        this.a = b;
        this.b = m0bVar;
        this.c = str;
    }

    @Override
    public final void run() {
        long j;
        switch (this.a) {
            case 0:
                m0b m0bVar = this.b;
                String str = this.c;
                m0bVar.getClass();
                an.h3(new l0b(m0bVar, str, (byte) 1));
                return;
            default:
                m0b m0bVar2 = this.b;
                String str2 = this.c;
                ArrayList arrayList = null;
                m0bVar2.f = null;
                if (!yg2.T(m0bVar2.n) && m0bVar2.s.W0 != null) {
                    arrayList = new ArrayList(m0bVar2.s.W0.participants.participants);
                }
                m0bVar2.r = 2;
                if (arrayList != null) {
                    Utilities.g.b(new kta(m0bVar2, str2, arrayList, (byte) 4));
                } else {
                    m0bVar2.r = 1;
                }
                oda odaVar = m0bVar2.e;
                if (yg2.T(m0bVar2.n)) {
                    j = m0bVar2.n.id;
                } else {
                    j = 0;
                }
                odaVar.g(str2, false, false, true, false, j, false, 2, 1);
                return;
        }
    }
}
