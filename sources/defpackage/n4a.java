package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class n4a implements Runnable {
    public final byte a;
    public final p4a b;
    public final ArrayList c;

    public n4a(p4a p4aVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = p4aVar;
        this.c = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        p4a p4aVar = this.b;
        switch (b) {
            case 0:
                for (int i = 0; i < arrayList.size(); i++) {
                    e97 e97Var = new e97(p4aVar.currentAccount, (TLRPC.Message) arrayList.get(i), false, true);
                    e97Var.C0 = true;
                    p4aVar.getSendMessagesHelper().j0(0L, e97Var, true);
                }
                return;
            default:
                p4aVar.getClass();
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    e97 e97Var2 = (e97) p4aVar.getMessagesController().V.f(((Long) arrayList.get(i2)).longValue());
                    if (e97Var2 != null) {
                        e97Var2.Z = true;
                    }
                }
                return;
        }
    }
}
