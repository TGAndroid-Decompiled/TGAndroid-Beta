package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class gpa implements Runnable {
    public final byte a;
    public final hpa b;
    public final String c;

    public gpa(hpa hpaVar, String str, byte b) {
        this.a = b;
        this.b = hpaVar;
        this.c = str;
    }

    @Override
    public final void run() {
        long j;
        switch (this.a) {
            case 0:
                hpa hpaVar = this.b;
                String str = this.c;
                hpaVar.getClass();
                ul.e3(new gpa(hpaVar, str, (byte) 1));
                return;
            default:
                hpa hpaVar2 = this.b;
                String str2 = this.c;
                ArrayList arrayList = null;
                hpaVar2.f = null;
                if (!se2.T(hpaVar2.n) && hpaVar2.s.g1 != null) {
                    arrayList = new ArrayList(hpaVar2.s.g1.participants.participants);
                }
                hpaVar2.r = 2;
                if (arrayList != null) {
                    Utilities.g.b(new et9(hpaVar2, str2, arrayList, (byte) 23));
                } else {
                    hpaVar2.r = 1;
                }
                u2a u2aVar = hpaVar2.e;
                if (se2.T(hpaVar2.n)) {
                    j = hpaVar2.n.id;
                } else {
                    j = 0;
                }
                u2aVar.g(str2, false, false, true, false, j, false, 2, 1);
                return;
        }
    }
}
