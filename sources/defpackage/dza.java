package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class dza implements Runnable {
    public final byte a;
    public final fza b;
    public final String c;

    public dza(fza fzaVar, String str, byte b) {
        this.a = b;
        this.b = fzaVar;
        this.c = str;
    }

    @Override
    public final void run() {
        long j;
        switch (this.a) {
            case 0:
                fza fzaVar = this.b;
                String str = this.c;
                fzaVar.getClass();
                cm.f3(new dza(fzaVar, str, (byte) 1));
                return;
            default:
                fza fzaVar2 = this.b;
                String str2 = this.c;
                ArrayList arrayList = null;
                fzaVar2.f = null;
                if (!dg2.T(fzaVar2.n) && fzaVar2.s.U0 != null) {
                    arrayList = new ArrayList(fzaVar2.s.U0.participants.participants);
                }
                fzaVar2.r = 2;
                if (arrayList != null) {
                    Utilities.g.b(new es9(fzaVar2, str2, arrayList, (byte) 29));
                } else {
                    fzaVar2.r = 1;
                }
                ica icaVar = fzaVar2.e;
                if (dg2.T(fzaVar2.n)) {
                    j = fzaVar2.n.id;
                } else {
                    j = 0;
                }
                icaVar.g(str2, false, false, true, false, j, false, 2, 1);
                return;
        }
    }
}
