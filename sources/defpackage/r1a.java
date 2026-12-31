package defpackage;

import java.util.ArrayList;
public final class r1a implements Runnable {
    public final byte a;
    public final t1a b;
    public final ArrayList c;

    public r1a(t1a t1aVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = t1aVar;
        this.c = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        t1a t1aVar = this.b;
        switch (b) {
            case 0:
                for (int i = 0; i < arrayList.size(); i++) {
                    z77 z77Var = new z77(t1aVar.currentAccount, (fac) arrayList.get(i), false, true);
                    z77Var.C0 = true;
                    t1aVar.getSendMessagesHelper().j0(0L, z77Var, true);
                }
                return;
            default:
                t1aVar.getClass();
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    z77 z77Var2 = (z77) t1aVar.getMessagesController().Y.f(((Long) arrayList.get(i2)).longValue());
                    if (z77Var2 != null) {
                        z77Var2.Z = true;
                    }
                }
                return;
        }
    }
}
