package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class tka implements Runnable {
    public final byte a;
    public final uka b;
    public final String c;

    public tka(uka ukaVar, String str, byte b) {
        this.a = b;
        this.b = ukaVar;
        this.c = str;
    }

    @Override
    public final void run() {
        long j;
        switch (this.a) {
            case 0:
                uka ukaVar = this.b;
                String str = this.c;
                ukaVar.getClass();
                pm.h3(new tka(ukaVar, str, (byte) 1));
                return;
            default:
                uka ukaVar2 = this.b;
                String str2 = this.c;
                ArrayList arrayList = null;
                ukaVar2.f = null;
                if (!gd2.T(ukaVar2.n) && ukaVar2.s.W0 != null) {
                    arrayList = new ArrayList(ukaVar2.s.W0.participants.participants);
                }
                ukaVar2.r = 2;
                if (arrayList != null) {
                    Utilities.g.b(new lea(ukaVar2, str2, arrayList, (byte) 5));
                } else {
                    ukaVar2.r = 1;
                }
                sz9 sz9Var = ukaVar2.e;
                if (gd2.T(ukaVar2.n)) {
                    j = ukaVar2.n.id;
                } else {
                    j = 0;
                }
                sz9Var.g(str2, false, false, true, false, j, false, 2, 1);
                return;
        }
    }
}
