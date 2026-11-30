package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class m1a implements Runnable {
    public final byte a;
    public final o1a b;
    public final ArrayList c;

    public m1a(o1a o1aVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = o1aVar;
        this.c = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        o1a o1aVar = this.b;
        switch (b) {
            case 0:
                for (int i = 0; i < arrayList.size(); i++) {
                    a77 a77Var = new a77(o1aVar.currentAccount, (TLRPC.Message) arrayList.get(i), false, true);
                    a77Var.C0 = true;
                    o1aVar.getSendMessagesHelper().j0(0L, a77Var, true);
                }
                return;
            default:
                o1aVar.getClass();
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    a77 a77Var2 = (a77) o1aVar.getMessagesController().T.f(((Long) arrayList.get(i2)).longValue());
                    if (a77Var2 != null) {
                        a77Var2.Z = true;
                    }
                }
                return;
        }
    }
}
