package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class lna implements Runnable {
    public final byte a;
    public final mna b;
    public final String c;

    public lna(mna mnaVar, String str, byte b) {
        this.a = b;
        this.b = mnaVar;
        this.c = str;
    }

    @Override
    public final void run() {
        long j;
        switch (this.a) {
            case 0:
                mna mnaVar = this.b;
                String str = this.c;
                mnaVar.getClass();
                ol.d3(new lna(mnaVar, str, (byte) 1));
                return;
            default:
                mna mnaVar2 = this.b;
                String str2 = this.c;
                ArrayList arrayList = null;
                mnaVar2.f = null;
                if (!ne2.T(mnaVar2.n) && mnaVar2.s.g1 != null) {
                    arrayList = new ArrayList(mnaVar2.s.g1.participants.participants);
                }
                mnaVar2.r = 2;
                if (arrayList != null) {
                    Utilities.g.c(new is9(mnaVar2, str2, arrayList, (byte) 22));
                } else {
                    mnaVar2.r = 1;
                }
                c1a c1aVar = mnaVar2.e;
                if (ne2.T(mnaVar2.n)) {
                    j = mnaVar2.n.id;
                } else {
                    j = 0;
                }
                c1aVar.g(str2, false, false, true, false, j, false, 2, 1);
                return;
        }
    }
}
