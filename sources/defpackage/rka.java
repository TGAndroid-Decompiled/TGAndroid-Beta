package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class rka implements Runnable {
    public final byte a;
    public final ska b;
    public final String c;

    public rka(ska skaVar, String str, byte b) {
        this.a = b;
        this.b = skaVar;
        this.c = str;
    }

    @Override
    public final void run() {
        long j;
        switch (this.a) {
            case 0:
                ska skaVar = this.b;
                String str = this.c;
                skaVar.getClass();
                hm.c3(new rka(skaVar, str, (byte) 1));
                return;
            default:
                ska skaVar2 = this.b;
                String str2 = this.c;
                ArrayList arrayList = null;
                skaVar2.f = null;
                if (!de2.T(skaVar2.n) && skaVar2.s.g1 != null) {
                    arrayList = new ArrayList(skaVar2.s.g1.participants.participants);
                }
                skaVar2.r = 2;
                if (arrayList != null) {
                    Utilities.g.c(new cu9(skaVar2, str2, arrayList, (byte) 16));
                } else {
                    skaVar2.r = 1;
                }
                ky9 ky9Var = skaVar2.e;
                if (de2.T(skaVar2.n)) {
                    j = skaVar2.n.id;
                } else {
                    j = 0;
                }
                ky9Var.g(str2, false, false, true, false, j, false, 2, 1);
                return;
        }
    }
}
