package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class ira implements Runnable {
    public final byte a;
    public final jra b;
    public final String c;

    public ira(jra jraVar, String str, byte b) {
        this.a = b;
        this.b = jraVar;
        this.c = str;
    }

    @Override
    public final void run() {
        long j;
        switch (this.a) {
            case 0:
                jra jraVar = this.b;
                String str = this.c;
                jraVar.getClass();
                nm.h3(new ira(jraVar, str, (byte) 1));
                return;
            default:
                jra jraVar2 = this.b;
                String str2 = this.c;
                ArrayList arrayList = null;
                jraVar2.f = null;
                if (!qe2.T(jraVar2.n) && jraVar2.s.W0 != null) {
                    arrayList = new ArrayList(jraVar2.s.W0.participants.participants);
                }
                jraVar2.r = 2;
                if (arrayList != null) {
                    Utilities.g.b(new uka(jraVar2, str2, arrayList, (byte) 5));
                } else {
                    jraVar2.r = 1;
                }
                q5a q5aVar = jraVar2.e;
                if (qe2.T(jraVar2.n)) {
                    j = jraVar2.n.id;
                } else {
                    j = 0;
                }
                q5aVar.g(str2, false, false, true, false, j, false, 2, 1);
                return;
        }
    }
}
