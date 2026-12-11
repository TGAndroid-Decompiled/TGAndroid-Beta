package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class j5a implements Runnable {
    public final byte a;
    public final l5a b;
    public final ArrayList c;

    public j5a(l5a l5aVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = l5aVar;
        this.c = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        l5a l5aVar = this.b;
        switch (b) {
            case 0:
                for (int i = 0; i < arrayList.size(); i++) {
                    ca7 ca7Var = new ca7(l5aVar.currentAccount, (TLRPC.Message) arrayList.get(i), false, true);
                    ca7Var.C0 = true;
                    l5aVar.getSendMessagesHelper().j0(0L, ca7Var, true);
                }
                return;
            default:
                l5aVar.getClass();
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    ca7 ca7Var2 = (ca7) l5aVar.getMessagesController().V.f(((Long) arrayList.get(i2)).longValue());
                    if (ca7Var2 != null) {
                        ca7Var2.Z = true;
                    }
                }
                return;
        }
    }
}
