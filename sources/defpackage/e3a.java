package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class e3a implements Runnable {
    public final byte a;
    public final g3a b;
    public final ArrayList c;

    public e3a(g3a g3aVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = g3aVar;
        this.c = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        g3a g3aVar = this.b;
        switch (b) {
            case 0:
                for (int i = 0; i < arrayList.size(); i++) {
                    s87 s87Var = new s87(g3aVar.currentAccount, (TLRPC.Message) arrayList.get(i), false, true);
                    s87Var.C0 = true;
                    g3aVar.getSendMessagesHelper().j0(0L, s87Var, true);
                }
                return;
            default:
                g3aVar.getClass();
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    s87 s87Var2 = (s87) g3aVar.getMessagesController().T.f(((Long) arrayList.get(i2)).longValue());
                    if (s87Var2 != null) {
                        s87Var2.Z = true;
                    }
                }
                return;
        }
    }
}
