package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class tza implements Runnable {
    public final byte a;
    public final uza b;
    public final String c;

    public tza(uza uzaVar, String str, byte b) {
        this.a = b;
        this.b = uzaVar;
        this.c = str;
    }

    @Override
    public final void run() {
        long j;
        switch (this.a) {
            case 0:
                uza uzaVar = this.b;
                String str = this.c;
                uzaVar.getClass();
                cn.g3(new tza(uzaVar, str, (byte) 1));
                return;
            default:
                uza uzaVar2 = this.b;
                String str2 = this.c;
                ArrayList arrayList = null;
                uzaVar2.f = null;
                if (!fh2.T(uzaVar2.n) && uzaVar2.s.W0 != null) {
                    arrayList = new ArrayList(uzaVar2.s.W0.participants.participants);
                }
                uzaVar2.r = 2;
                if (arrayList != null) {
                    Utilities.g.b(new pxa(uzaVar2, str2, arrayList, (byte) 3));
                } else {
                    uzaVar2.r = 1;
                }
                wca wcaVar = uzaVar2.e;
                if (fh2.T(uzaVar2.n)) {
                    j = uzaVar2.n.id;
                } else {
                    j = 0;
                }
                wcaVar.g(str2, false, false, true, false, j, false, 2, 1);
                return;
        }
    }
}
