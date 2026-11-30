package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class qla implements Runnable {
    public final byte a;
    public final rla b;
    public final String c;

    public qla(rla rlaVar, String str, byte b) {
        this.a = b;
        this.b = rlaVar;
        this.c = str;
    }

    @Override
    public final void run() {
        long j;
        switch (this.a) {
            case 0:
                rla rlaVar = this.b;
                String str = this.c;
                rlaVar.getClass();
                hl.d3(new qla(rlaVar, str, (byte) 1));
                return;
            default:
                rla rlaVar2 = this.b;
                String str2 = this.c;
                ArrayList arrayList = null;
                rlaVar2.f = null;
                if (!gd2.T(rlaVar2.n) && rlaVar2.s.g1 != null) {
                    arrayList = new ArrayList(rlaVar2.s.g1.participants.participants);
                }
                rlaVar2.r = 2;
                if (arrayList != null) {
                    Utilities.g.c(new oq9(rlaVar2, str2, arrayList, (byte) 22));
                } else {
                    rlaVar2.r = 1;
                }
                jz9 jz9Var = rlaVar2.e;
                if (gd2.T(rlaVar2.n)) {
                    j = rlaVar2.n.id;
                } else {
                    j = 0;
                }
                jz9Var.g(str2, false, false, true, false, j, false, 2, 1);
                return;
        }
    }
}
