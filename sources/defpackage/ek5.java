package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class ek5 implements Runnable {
    public final byte a;
    public final fk5 b;
    public final String c;
    public final int d;

    public ek5(fk5 fk5Var, String str, int i, byte b) {
        this.a = b;
        this.b = fk5Var;
        this.c = str;
        this.d = i;
    }

    @Override
    public final void run() {
        long j;
        ArrayList arrayList = null;
        switch (this.a) {
            case 0:
                fk5 fk5Var = this.b;
                String str = this.c;
                int i = this.d;
                if (fk5Var.e != null) {
                    fk5Var.e = null;
                    nm.h3(new ek5(fk5Var, str, i, (byte) 1));
                    return;
                }
                return;
            default:
                fk5 fk5Var2 = this.b;
                String str2 = this.c;
                int i2 = this.d;
                fk5Var2.e = null;
                if (!pe2.T(fk5Var2.x.O1) && fk5Var2.x.P1 != null) {
                    arrayList = new ArrayList(fk5Var2.x.P1.participants.participants);
                }
                ArrayList arrayList2 = arrayList;
                if (arrayList2 != null) {
                    Utilities.g.b(new qv6(fk5Var2, str2, i2, arrayList2, (byte) 27));
                } else {
                    fk5Var2.h = false;
                }
                v3a v3aVar = fk5Var2.d;
                boolean w = pe2.w(3, fk5Var2.x.O1);
                if (pe2.T(fk5Var2.x.O1)) {
                    j = fk5Var2.x.O1.id;
                } else {
                    j = 0;
                }
                v3aVar.g(str2, w, false, true, false, j, false, 2, i2);
                return;
        }
    }
}
