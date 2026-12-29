package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class r7a implements Runnable {
    public final byte a;
    public final t7a b;
    public final ArrayList c;

    public r7a(t7a t7aVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = t7aVar;
        this.c = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        t7a t7aVar = this.b;
        switch (b) {
            case 0:
                for (int i = 0; i < arrayList.size(); i++) {
                    dc7 dc7Var = new dc7(t7aVar.currentAccount, (TLRPC.Message) arrayList.get(i), false, true);
                    dc7Var.C0 = true;
                    t7aVar.getSendMessagesHelper().j0(0L, dc7Var, true);
                }
                return;
            default:
                t7aVar.getClass();
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    dc7 dc7Var2 = (dc7) t7aVar.getMessagesController().Y.f(((Long) arrayList.get(i2)).longValue());
                    if (dc7Var2 != null) {
                        dc7Var2.Z = true;
                    }
                }
                return;
        }
    }
}
