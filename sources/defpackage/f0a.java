package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class f0a implements Runnable {
    public final byte a;
    public final h0a b;
    public final ArrayList c;

    public f0a(h0a h0aVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = h0aVar;
        this.c = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        h0a h0aVar = this.b;
        switch (b) {
            case 0:
                for (int i = 0; i < arrayList.size(); i++) {
                    y57 y57Var = new y57(h0aVar.currentAccount, (TLRPC.Message) arrayList.get(i), false, true);
                    y57Var.C0 = true;
                    h0aVar.getSendMessagesHelper().j0(0L, y57Var, true);
                }
                return;
            default:
                h0aVar.getClass();
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    y57 y57Var2 = (y57) h0aVar.getMessagesController().T.f(((Long) arrayList.get(i2)).longValue());
                    if (y57Var2 != null) {
                        y57Var2.Z = true;
                    }
                }
                return;
        }
    }
}
