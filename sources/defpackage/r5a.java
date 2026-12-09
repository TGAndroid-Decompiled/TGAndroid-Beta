package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class r5a implements Runnable {
    public final byte a;
    public final t5a b;
    public final ArrayList c;

    public r5a(t5a t5aVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = t5aVar;
        this.c = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        t5a t5aVar = this.b;
        switch (b) {
            case 0:
                for (int i = 0; i < arrayList.size(); i++) {
                    pa7 pa7Var = new pa7(t5aVar.currentAccount, (TLRPC.Message) arrayList.get(i), false, true);
                    pa7Var.C0 = true;
                    t5aVar.getSendMessagesHelper().j0(0L, pa7Var, true);
                }
                return;
            default:
                t5aVar.getClass();
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    pa7 pa7Var2 = (pa7) t5aVar.getMessagesController().V.f(((Long) arrayList.get(i2)).longValue());
                    if (pa7Var2 != null) {
                        pa7Var2.Z = true;
                    }
                }
                return;
        }
    }
}
