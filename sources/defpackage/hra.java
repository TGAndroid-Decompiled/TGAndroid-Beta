package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class hra implements Runnable {
    public final byte a;
    public final ira b;
    public final String c;

    public hra(ira iraVar, String str, byte b) {
        this.a = b;
        this.b = iraVar;
        this.c = str;
    }

    @Override
    public final void run() {
        long j;
        switch (this.a) {
            case 0:
                ira iraVar = this.b;
                String str = this.c;
                iraVar.getClass();
                bm.f3(new hra(iraVar, str, (byte) 1));
                return;
            default:
                ira iraVar2 = this.b;
                String str2 = this.c;
                ArrayList arrayList = null;
                iraVar2.f = null;
                if (!bf2.T(iraVar2.n) && iraVar2.s.g1 != null) {
                    arrayList = new ArrayList(iraVar2.s.g1.participants.participants);
                }
                iraVar2.r = 2;
                if (arrayList != null) {
                    Utilities.g.b(new eq9(iraVar2, str2, arrayList, (byte) 26));
                } else {
                    iraVar2.r = 1;
                }
                p4a p4aVar = iraVar2.e;
                if (bf2.T(iraVar2.n)) {
                    j = iraVar2.n.id;
                } else {
                    j = 0;
                }
                p4aVar.g(str2, false, false, true, false, j, false, 2, 1);
                return;
        }
    }
}
