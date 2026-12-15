package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class t6a implements Runnable {
    public final byte a;
    public final v6a b;
    public final ArrayList c;

    public t6a(v6a v6aVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = v6aVar;
        this.c = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        v6a v6aVar = this.b;
        switch (b) {
            case 0:
                for (int i = 0; i < arrayList.size(); i++) {
                    db7 db7Var = new db7(v6aVar.currentAccount, (TLRPC.Message) arrayList.get(i), false, true);
                    db7Var.C0 = true;
                    v6aVar.getSendMessagesHelper().j0(0L, db7Var, true);
                }
                return;
            default:
                v6aVar.getClass();
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    db7 db7Var2 = (db7) v6aVar.getMessagesController().V.f(((Long) arrayList.get(i2)).longValue());
                    if (db7Var2 != null) {
                        db7Var2.Z = true;
                    }
                }
                return;
        }
    }
}
