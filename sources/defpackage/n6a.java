package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class n6a implements Runnable {
    public final byte a;
    public final p6a b;
    public final ArrayList c;

    public n6a(p6a p6aVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = p6aVar;
        this.c = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        p6a p6aVar = this.b;
        switch (b) {
            case 0:
                for (int i = 0; i < arrayList.size(); i++) {
                    xa7 xa7Var = new xa7(p6aVar.currentAccount, (TLRPC.Message) arrayList.get(i), false, true);
                    xa7Var.C0 = true;
                    p6aVar.getSendMessagesHelper().j0(0L, xa7Var, true);
                }
                return;
            default:
                p6aVar.getClass();
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    xa7 xa7Var2 = (xa7) p6aVar.getMessagesController().V.f(((Long) arrayList.get(i2)).longValue());
                    if (xa7Var2 != null) {
                        xa7Var2.Z = true;
                    }
                }
                return;
        }
    }
}
