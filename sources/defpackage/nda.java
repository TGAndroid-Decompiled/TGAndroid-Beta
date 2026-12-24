package defpackage;

import android.util.Pair;
import java.util.ArrayList;
import java.util.List;
public final class nda implements cqc {
    public final byte a;
    public final pda b;
    public final boolean c;

    public nda(pda pdaVar, boolean z, byte b) {
        this.a = b;
        this.b = pdaVar;
        this.c = z;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        boolean z = this.c;
        pda pdaVar = this.b;
        switch (b) {
            case 0:
                List list = (List) obj;
                ArrayList arrayList = pdaVar.X1;
                if (z) {
                    pdaVar.Y1.addAll(list);
                }
                if (pdaVar.i2 == 1) {
                    arrayList.clear();
                    arrayList.addAll(list);
                    pdaVar.e1(true, true);
                    pdaVar.a1(true);
                    return;
                }
                return;
            default:
                pdaVar.V0(z, (Pair) obj);
                return;
        }
    }
}
