package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class l2a implements Runnable {
    public final byte a;
    public final n2a b;
    public final ArrayList c;

    public l2a(n2a n2aVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = n2aVar;
        this.c = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        n2a n2aVar = this.b;
        switch (b) {
            case 0:
                for (int i = 0; i < arrayList.size(); i++) {
                    z77 z77Var = new z77(n2aVar.currentAccount, (TLRPC.Message) arrayList.get(i), false, true);
                    z77Var.C0 = true;
                    n2aVar.getSendMessagesHelper().j0(0L, z77Var, true);
                }
                return;
            default:
                n2aVar.getClass();
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    z77 z77Var2 = (z77) n2aVar.getMessagesController().T.f(((Long) arrayList.get(i2)).longValue());
                    if (z77Var2 != null) {
                        z77Var2.Z = true;
                    }
                }
                return;
        }
    }
}
