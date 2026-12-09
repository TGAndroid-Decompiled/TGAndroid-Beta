package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class bqa implements Runnable {
    public final byte a;
    public final cqa b;
    public final String c;

    public bqa(cqa cqaVar, String str, byte b) {
        this.a = b;
        this.b = cqaVar;
        this.c = str;
    }

    @Override
    public final void run() {
        long j;
        switch (this.a) {
            case 0:
                cqa cqaVar = this.b;
                String str = this.c;
                cqaVar.getClass();
                bm.f3(new bqa(cqaVar, str, (byte) 1));
                return;
            default:
                cqa cqaVar2 = this.b;
                String str2 = this.c;
                ArrayList arrayList = null;
                cqaVar2.f = null;
                if (!we2.T(cqaVar2.n) && cqaVar2.s.g1 != null) {
                    arrayList = new ArrayList(cqaVar2.s.g1.participants.participants);
                }
                cqaVar2.r = 2;
                if (arrayList != null) {
                    Utilities.g.b(new zt9(cqaVar2, str2, arrayList, (byte) 23));
                } else {
                    cqaVar2.r = 1;
                }
                p3a p3aVar = cqaVar2.e;
                if (we2.T(cqaVar2.n)) {
                    j = cqaVar2.n.id;
                } else {
                    j = 0;
                }
                p3aVar.g(str2, false, false, true, false, j, false, 2, 1);
                return;
        }
    }
}
