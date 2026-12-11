package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class vpa implements Runnable {
    public final byte a;
    public final wpa b;
    public final String c;

    public vpa(wpa wpaVar, String str, byte b) {
        this.a = b;
        this.b = wpaVar;
        this.c = str;
    }

    @Override
    public final void run() {
        long j;
        switch (this.a) {
            case 0:
                wpa wpaVar = this.b;
                String str = this.c;
                wpaVar.getClass();
                am.f3(new vpa(wpaVar, str, (byte) 1));
                return;
            default:
                wpa wpaVar2 = this.b;
                String str2 = this.c;
                ArrayList arrayList = null;
                wpaVar2.f = null;
                if (!ve2.T(wpaVar2.n) && wpaVar2.s.g1 != null) {
                    arrayList = new ArrayList(wpaVar2.s.g1.participants.participants);
                }
                wpaVar2.r = 2;
                if (arrayList != null) {
                    Utilities.g.b(new ep9((Object) wpaVar2, str2, (Object) arrayList, (byte) 24));
                } else {
                    wpaVar2.r = 1;
                }
                g3a g3aVar = wpaVar2.e;
                if (ve2.T(wpaVar2.n)) {
                    j = wpaVar2.n.id;
                } else {
                    j = 0;
                }
                g3aVar.g(str2, false, false, true, false, j, false, 2, 1);
                return;
        }
    }
}
