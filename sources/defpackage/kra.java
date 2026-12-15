package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class kra implements Runnable {
    public final byte a;
    public final lra b;
    public final String c;

    public kra(lra lraVar, String str, byte b) {
        this.a = b;
        this.b = lraVar;
        this.c = str;
    }

    @Override
    public final void run() {
        long j;
        switch (this.a) {
            case 0:
                lra lraVar = this.b;
                String str = this.c;
                lraVar.getClass();
                bm.f3(new kra(lraVar, str, (byte) 1));
                return;
            default:
                lra lraVar2 = this.b;
                String str2 = this.c;
                ArrayList arrayList = null;
                lraVar2.f = null;
                if (!bf2.T(lraVar2.n) && lraVar2.s.g1 != null) {
                    arrayList = new ArrayList(lraVar2.s.g1.participants.participants);
                }
                lraVar2.r = 2;
                if (arrayList != null) {
                    Utilities.g.b(new hq9(lraVar2, str2, arrayList, (byte) 26));
                } else {
                    lraVar2.r = 1;
                }
                s4a s4aVar = lraVar2.e;
                if (bf2.T(lraVar2.n)) {
                    j = lraVar2.n.id;
                } else {
                    j = 0;
                }
                s4aVar.g(str2, false, false, true, false, j, false, 2, 1);
                return;
        }
    }
}
