package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class tma implements Runnable {
    public final byte a;
    public final uma b;
    public final String c;

    public tma(uma umaVar, String str, byte b) {
        this.a = b;
        this.b = umaVar;
        this.c = str;
    }

    @Override
    public final void run() {
        long j;
        switch (this.a) {
            case 0:
                uma umaVar = this.b;
                String str = this.c;
                umaVar.getClass();
                gl.d3(new tma(umaVar, str, (byte) 1));
                return;
            default:
                uma umaVar2 = this.b;
                String str2 = this.c;
                ArrayList arrayList = null;
                umaVar2.f = null;
                if (!ae2.T(umaVar2.n) && umaVar2.s.g1 != null) {
                    arrayList = new ArrayList(umaVar2.s.g1.participants.participants);
                }
                umaVar2.r = 2;
                if (arrayList != null) {
                    Utilities.g.c(new ls9(umaVar2, str2, arrayList, (byte) 21));
                } else {
                    umaVar2.r = 1;
                }
                i0a i0aVar = umaVar2.e;
                if (ae2.T(umaVar2.n)) {
                    j = umaVar2.n.id;
                } else {
                    j = 0;
                }
                i0aVar.g(str2, false, false, true, false, j, false, 2, 1);
                return;
        }
    }
}
