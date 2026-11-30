package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class kka implements Runnable {
    public final byte a;
    public final lka b;
    public final String c;

    public kka(lka lkaVar, String str, byte b) {
        this.a = b;
        this.b = lkaVar;
        this.c = str;
    }

    @Override
    public final void run() {
        long j;
        switch (this.a) {
            case 0:
                lka lkaVar = this.b;
                String str = this.c;
                lkaVar.getClass();
                gl.d3(new kka(lkaVar, str, (byte) 1));
                return;
            default:
                lka lkaVar2 = this.b;
                String str2 = this.c;
                ArrayList arrayList = null;
                lkaVar2.f = null;
                if (!fd2.T(lkaVar2.n) && lkaVar2.s.g1 != null) {
                    arrayList = new ArrayList(lkaVar2.s.g1.participants.participants);
                }
                lkaVar2.r = 2;
                if (arrayList != null) {
                    Utilities.g.c(new hp9(lkaVar2, str2, arrayList, (byte) 22));
                } else {
                    lkaVar2.r = 1;
                }
                cy9 cy9Var = lkaVar2.e;
                if (fd2.T(lkaVar2.n)) {
                    j = lkaVar2.n.id;
                } else {
                    j = 0;
                }
                cy9Var.g(str2, false, false, true, false, j, false, 2, 1);
                return;
        }
    }
}
