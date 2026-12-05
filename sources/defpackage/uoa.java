package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class uoa implements Runnable {
    public final byte a;
    public final voa b;
    public final String c;

    public uoa(voa voaVar, String str, byte b) {
        this.a = b;
        this.b = voaVar;
        this.c = str;
    }

    @Override
    public final void run() {
        long j;
        switch (this.a) {
            case 0:
                voa voaVar = this.b;
                String str = this.c;
                voaVar.getClass();
                pl.e3(new uoa(voaVar, str, (byte) 1));
                return;
            default:
                voa voaVar2 = this.b;
                String str2 = this.c;
                ArrayList arrayList = null;
                voaVar2.f = null;
                if (!ne2.T(voaVar2.n) && voaVar2.s.g1 != null) {
                    arrayList = new ArrayList(voaVar2.s.g1.participants.participants);
                }
                voaVar2.r = 2;
                if (arrayList != null) {
                    Utilities.g.b(new ts9(voaVar2, str2, arrayList, (byte) 23));
                } else {
                    voaVar2.r = 1;
                }
                j2a j2aVar = voaVar2.e;
                if (ne2.T(voaVar2.n)) {
                    j = voaVar2.n.id;
                } else {
                    j = 0;
                }
                j2aVar.g(str2, false, false, true, false, j, false, 2, 1);
                return;
        }
    }
}
