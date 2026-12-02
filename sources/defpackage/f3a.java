package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class f3a implements Runnable {
    public final byte a;
    public final h3a b;
    public final ArrayList c;

    public f3a(h3a h3aVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = h3aVar;
        this.c = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        h3a h3aVar = this.b;
        switch (b) {
            case 0:
                for (int i = 0; i < arrayList.size(); i++) {
                    t87 t87Var = new t87(h3aVar.currentAccount, (TLRPC.Message) arrayList.get(i), false, true);
                    t87Var.C0 = true;
                    h3aVar.getSendMessagesHelper().j0(0L, t87Var, true);
                }
                return;
            default:
                h3aVar.getClass();
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    t87 t87Var2 = (t87) h3aVar.getMessagesController().T.f(((Long) arrayList.get(i2)).longValue());
                    if (t87Var2 != null) {
                        t87Var2.Z = true;
                    }
                }
                return;
        }
    }
}
